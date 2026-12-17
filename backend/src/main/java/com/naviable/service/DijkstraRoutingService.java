package com.naviable.service;

import com.naviable.dto.RouteRequest;
import com.naviable.dto.RouteResponse;
import com.naviable.dto.RouteStepDto;
import com.naviable.model.GraphEdge;
import com.naviable.model.GraphNode;
import com.naviable.model.NavigationHistory;
import com.naviable.model.Obstacle;
import com.naviable.repository.GraphEdgeRepository;
import com.naviable.repository.GraphNodeRepository;
import com.naviable.repository.NavigationHistoryRepository;
import com.naviable.repository.ObstacleRepository;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Computes obstacle-aware, step-free shortest indoor routes using Dijkstra's algorithm.
 */
@Service
public class DijkstraRoutingService {

    private final GraphNodeRepository nodeRepository;
    private final GraphEdgeRepository edgeRepository;
    private final ObstacleRepository obstacleRepository;
    private final NavigationHistoryRepository historyRepository;

    private record Neighbor(String to, double weight, int rawDistance, boolean hasStairs) {}
    private record QueueEntry(String nodeId, double cost) {}

    public DijkstraRoutingService(GraphNodeRepository nodeRepository,
                                  GraphEdgeRepository edgeRepository,
                                  ObstacleRepository obstacleRepository,
                                  NavigationHistoryRepository historyRepository) {
        this.nodeRepository = nodeRepository;
        this.edgeRepository = edgeRepository;
        this.obstacleRepository = obstacleRepository;
        this.historyRepository = historyRepository;
    }

    public List<GraphNode> getAllNodes() {
        return nodeRepository.findAll();
    }

    public RouteResponse findShortestRoute(RouteRequest request) {
        Map<String, GraphNode> nodeMap = new LinkedHashMap<>();
        for (GraphNode node : nodeRepository.findAll()) {
            nodeMap.put(node.getId(), node);
        }

        if (!nodeMap.containsKey(request.startNodeId()) || !nodeMap.containsKey(request.endNodeId())) {
            return null;
        }

        List<Obstacle> activeObstacles = obstacleRepository.findByBlockedTrue();
        Map<String, List<Neighbor>> adjacency = buildAdjacency(nodeMap.keySet(), activeObstacles, request);

        Map<String, Double> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        Map<String, Neighbor> usedEdgeMap = new HashMap<>();

        for (String nodeId : nodeMap.keySet()) {
            distances.put(nodeId, Double.POSITIVE_INFINITY);
        }
        distances.put(request.startNodeId(), 0.0);

        PriorityQueue<QueueEntry> queue = new PriorityQueue<>(Comparator.comparingDouble(QueueEntry::cost));
        queue.add(new QueueEntry(request.startNodeId(), 0.0));
        Set<String> visited = new HashSet<>();

        while (!queue.isEmpty()) {
            QueueEntry current = queue.poll();
            if (!visited.add(current.nodeId())) continue;
            if (current.nodeId().equals(request.endNodeId())) break;

            for (Neighbor neighbor : adjacency.getOrDefault(current.nodeId(), List.of())) {
                if (visited.contains(neighbor.to())) continue;
                double nextCost = current.cost() + neighbor.weight();
                if (nextCost < distances.get(neighbor.to())) {
                    distances.put(neighbor.to(), nextCost);
                    previous.put(neighbor.to(), current.nodeId());
                    usedEdgeMap.put(neighbor.to(), neighbor);
                    queue.add(new QueueEntry(neighbor.to(), nextCost));
                }
            }
        }

        if (Double.isInfinite(distances.get(request.endNodeId()))) {
            return null;
        }

        List<String> path = reconstructPath(previous, request.startNodeId(), request.endNodeId());
        int totalDistance = 0;
        boolean usedStairs = false;
        for (int i = 1; i < path.size(); i++) {
            Neighbor edge = usedEdgeMap.get(path.get(i));
            if (edge != null) {
                totalDistance += edge.rawDistance();
                if (edge.hasStairs()) usedStairs = true;
            }
        }

        double speedMetersPerMin = request.wheelchairMode() ? 45.0 : 65.0;
        String travelTime = String.format(Locale.US, "%.1f min", Math.max(0.5, totalDistance / speedMetersPerMin));
        boolean corridorBBlocked = activeObstacles.stream().anyMatch(o -> "corridor-b".equals(o.getCorridorId()));
        List<RouteStepDto> instructions = generateInstructions(path, nodeMap, request.wheelchairMode());

        if (request.saveToHistory()) {
            persistJourney(request, nodeMap, totalDistance, travelTime, corridorBBlocked);
        }

        return new RouteResponse(path, totalDistance, travelTime, instructions, !usedStairs, corridorBBlocked);
    }

    private Map<String, List<Neighbor>> buildAdjacency(Set<String> nodeIds,
                                                       List<Obstacle> activeObstacles,
                                                       RouteRequest request) {
        Map<String, List<Neighbor>> adj = new HashMap<>();
        for (String id : nodeIds) {
            adj.put(id, new ArrayList<>());
        }

        for (GraphEdge edge : edgeRepository.findAll()) {
            if (request.avoidObstacles() && isEdgeBlocked(edge, activeObstacles)) {
                continue;
            }
            if ((request.avoidStairs() || request.wheelchairMode()) && edge.isHasStairs()) {
                continue;
            }

            double weight = (request.wheelchairMode() && edge.isAccessible())
                    ? edge.getDistanceMeters() * 0.95
                    : edge.getDistanceMeters();

            adj.get(edge.getFromNodeId()).add(new Neighbor(edge.getToNodeId(), weight, edge.getDistanceMeters(), edge.isHasStairs()));
            adj.get(edge.getToNodeId()).add(new Neighbor(edge.getFromNodeId(), weight, edge.getDistanceMeters(), edge.isHasStairs()));
        }
        return adj;
    }

    private boolean isEdgeBlocked(GraphEdge edge, List<Obstacle> activeObstacles) {
        return activeObstacles.stream().anyMatch(obs ->
                (edge.getCorridorId() != null && edge.getCorridorId().equals(obs.getCorridorId()))
                        || edge.getFromNodeId().equals(obs.getCorridorId())
                        || edge.getToNodeId().equals(obs.getCorridorId())
                        || obs.getId().equals("obs-" + edge.getFromNodeId())
                        || obs.getId().equals("obs-" + edge.getToNodeId())
        );
    }

    private List<String> reconstructPath(Map<String, String> previous, String startId, String endId) {
        LinkedList<String> path = new LinkedList<>();
        String curr = endId;
        while (curr != null) {
            path.addFirst(curr);
            if (curr.equals(startId)) break;
            curr = previous.get(curr);
        }
        return path;
    }

    private static final Map<String, String> TAMIL_NODE_NAMES = Map.ofEntries(
            Map.entry("main-entrance", "மெயின் கேம்பஸ் நுழைவாயில்"),
            Map.entry("reception", "வரவேற்பு மையம்"),
            Map.entry("corridor-a-west", "நடைபாதை A மேற்கு"),
            Map.entry("corridor-a-center", "நடைபாதை A மையம்"),
            Map.entry("corridor-a-east", "நடைபாதை A கிழக்கு"),
            Map.entry("corridor-b-north", "நடைபாதை B வடக்கு"),
            Map.entry("corridor-b-south", "நடைபாதை B தெற்கு"),
            Map.entry("room-101", "அறை 101 விரிவுரை கூடம்"),
            Map.entry("room-102", "அறை 102 ஸ்மார்ட் வகுப்பறை"),
            Map.entry("room-103", "அறை 103 கருத்தரங்கு அறை"),
            Map.entry("comp-lab", "கணினி ஆய்வகம்"),
            Map.entry("library", "மத்திய டிஜிட்டல் நூலகம்"),
            Map.entry("seminar-hall", "பெரிய கருத்தரங்கக் கூடம்"),
            Map.entry("restroom", "சக்கர நாற்காலி கழிப்பறை"),
            Map.entry("elevator", "மின்தூக்கி A"),
            Map.entry("staircase", "மத்திய படிக்கட்டு"),
            Map.entry("terrace-ramp", "தெற்கு தோட்ட சரிவுப் பாதை")
    );

    private List<RouteStepDto> generateInstructions(List<String> path,
                                                    Map<String, GraphNode> nodeMap,
                                                    boolean wheelchairMode) {
        List<RouteStepDto> steps = new ArrayList<>();
        if (path.isEmpty()) return steps;

        GraphNode startNode = nodeMap.get(path.get(0));
        String startTa = TAMIL_NODE_NAMES.getOrDefault(startNode.getId(), startNode.getShortName());
        steps.add(new RouteStepDto(
                "map-pin",
                "Start at " + startNode.getName(),
                startTa + " இலிருந்து புறப்படவும்.",
                "Ensure your path is clear. " + (wheelchairMode ? "Wheelchair mode active." : "Pedestrian pace.")
        ));

        for (int i = 1; i < path.size(); i++) {
            GraphNode curr = nodeMap.get(path.get(i));
            String currTa = TAMIL_NODE_NAMES.getOrDefault(curr.getId(), curr.getShortName());
            boolean isLast = (i == path.size() - 1);

            if ("terrace-ramp".equals(curr.getId())) {
                steps.add(new RouteStepDto(
                        "trending-up",
                        "Proceed via South Garden Terrace Ramp.",
                        "தெற்கு தோட்ட சரிவுப் பாதை வழியாகச் செல்லவும்.",
                        "Bypassing central corridors. Smooth 1:12 accessible incline with handrails."
                ));
            } else if ("elevator".equals(curr.getId())) {
                steps.add(new RouteStepDto(
                        "arrow-up-circle",
                        "Use Elevator A (Central Atrium).",
                        "மத்திய ஏட்ரியம் மின்தூக்கி A வழியாகச் செல்லவும்.",
                        "Step-free access. Audio prompts will announce floor level."
                ));
            } else if ("staircase".equals(curr.getId())) {
                steps.add(new RouteStepDto(
                        "footprints",
                        "Take Central Pedestrian Staircase.",
                        "மத்திய படிக்கட்டு வழியாகச் செல்லவும். சக்கர நாற்காலிக்கு ஏற்றதல்ல.",
                        "Standard staircase connection."
                ));
            } else if ("Hallway".equals(curr.getCategory())) {
                steps.add(new RouteStepDto(
                        "arrow-right",
                        "Navigate along " + curr.getName() + ".",
                        currTa + " வழியாக நேராகச் செல்லவும்.",
                        "Follow the illuminated blue tactile floor guidance line."
                ));
            } else if (isLast) {
                steps.add(new RouteStepDto(
                        "check-circle",
                        "Arrive at " + curr.getName() + ".",
                        currTa + " வந்தடைந்துவிட்டீர்கள். பாதுகாப்பாக உள்ளே செல்லவும்.",
                        "Destination reached safely. Door clearance: 36 inches."
                ));
            } else {
                steps.add(new RouteStepDto(
                        "corner-down-right",
                        "Pass through " + curr.getShortName() + ".",
                        currTa + " கடந்து நேராகச் செல்லவும்.",
                        "Keep straight along the designated accessible lane."
                ));
            }
        }
        return steps;
    }

    private void persistJourney(RouteRequest request,
                                Map<String, GraphNode> nodeMap,
                                int totalDistance,
                                String travelTime,
                                boolean corridorBBlocked) {
        String fromName = nodeMap.get(request.startNodeId()).getShortName();
        String toName = nodeMap.get(request.endNodeId()).getShortName();
        String mode = request.wheelchairMode() ? "Wheelchair (Stair-Free)" : "Standard Walk";
        String status = corridorBBlocked ? "Rerouted (Obstacle Avoided)" : "Completed";
        String nowStr = "Today, " + LocalTime.now().format(DateTimeFormatter.ofPattern("h:mm a"));

        NavigationHistory entry = new NavigationHistory(
                request.userId(), fromName, toName, mode, totalDistance, travelTime, nowStr, status
        );
        historyRepository.save(entry);
    }
}
