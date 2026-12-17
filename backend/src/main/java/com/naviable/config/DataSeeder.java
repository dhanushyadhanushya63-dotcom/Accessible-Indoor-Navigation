package com.naviable.config;

import com.naviable.model.*;
import com.naviable.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.List;

/**
 * Seeds initial campus graph topology, obstacles, demo users, and history into MySQL.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final GraphNodeRepository nodeRepository;
    private final GraphEdgeRepository edgeRepository;
    private final ObstacleRepository obstacleRepository;
    private final NavigationHistoryRepository historyRepository;

    public DataSeeder(UserRepository userRepository,
                      GraphNodeRepository nodeRepository,
                      GraphEdgeRepository edgeRepository,
                      ObstacleRepository obstacleRepository,
                      NavigationHistoryRepository historyRepository) {
        this.userRepository = userRepository;
        this.nodeRepository = nodeRepository;
        this.edgeRepository = edgeRepository;
        this.obstacleRepository = obstacleRepository;
        this.historyRepository = historyRepository;
    }

    @Override
    public void run(String... args) {
        seedUsers();
        seedGraphNodes();
        seedGraphEdges();
        seedObstacles();
        seedHistory();
    }

    private void seedUsers() {
        if (userRepository.count() > 0) return;

        User dhanushya = new User();
        dhanushya.setFirstName("Dhanushya");
        dhanushya.setLastName("Muthumani");
        dhanushya.setEmail("dhanushya.muthumani@campus.edu");
        dhanushya.setPasswordHash(sha256("StudentSecure2026!"));
        dhanushya.setRole("STUDENT");
        dhanushya.setMobilityProfile("WHEELCHAIR");

        User sarah = new User();
        sarah.setFirstName("Sarah");
        sarah.setLastName("Miller");
        sarah.setEmail("sarah.mobility@campus.edu");
        sarah.setPasswordHash(sha256("WheelchairSafe2026!"));
        sarah.setRole("STUDENT");
        sarah.setMobilityProfile("WHEELCHAIR");

        User admin = new User();
        admin.setFirstName("Facilities");
        admin.setLastName("Admin");
        admin.setEmail("admin.facilities@campus.edu");
        admin.setPasswordHash(sha256("CampusAdmin2026!"));
        admin.setRole("ADMIN");
        admin.setMobilityProfile("STANDARD");
        admin.setWheelchairMode(false);
        admin.setAvoidStairs(false);

        userRepository.saveAll(List.of(dhanushya, sarah, admin));
    }

    private void seedGraphNodes() {
        if (nodeRepository.count() > 0) return;

        List<GraphNode> nodes = List.of(
            new GraphNode("main-entrance", "Main Campus Entrance", "Entrance", "Entrance / Exit",
                500, 560, 500, 520, 0, true, false, null,
                "Ground floor main access with automatic wide sliding doors and gentle tactile slope."),
            new GraphNode("reception", "Reception & Visitor Center", "Reception", "Information & Admin",
                370, 470, 400, 420, 0, true, false, null,
                "Central help desk, braille building directory, and audio assistance kiosk."),
            new GraphNode("corridor-a-west", "Corridor A (West Junction)", "Corridor A (West)", "Hallway",
                230, 330, null, null, 0, true, false, "corridor-a", null),
            new GraphNode("corridor-a-center", "Corridor A (Central Atrium)", "Corridor A (Center)", "Hallway",
                500, 330, null, null, 0, true, false, "corridor-a", null),
            new GraphNode("corridor-a-east", "Corridor A (East Junction)", "Corridor A (East)", "Hallway",
                740, 330, null, null, 0, true, false, "corridor-a", null),
            new GraphNode("corridor-b-north", "Corridor B (North Hallway)", "Corridor B (North)", "Hallway",
                740, 190, null, null, 0, true, false, "corridor-b", null),
            new GraphNode("corridor-b-south", "Corridor B (South Hallway)", "Corridor B (South)", "Hallway",
                740, 470, null, null, 0, true, false, "corridor-b", null),
            new GraphNode("room-101", "Room 101 - Lecture Theatre", "Room 101", "Academic Classroom",
                220, 180, 230, 270, 0, true, false, null,
                "Tiered seating with front-row level wheelchair bays, hearing loop installed."),
            new GraphNode("room-102", "Room 102 - Smart Classroom", "Room 102", "Academic Classroom",
                370, 180, 370, 270, 0, true, false, null,
                "Interactive digital classroom with height-adjustable accessible desks."),
            new GraphNode("room-103", "Room 103 - Seminar Room", "Room 103", "Academic Classroom",
                520, 180, 520, 270, 0, true, false, null,
                "Small group collaborative space with wide 36-inch clearance doorway."),
            new GraphNode("comp-lab", "Advanced Computing Lab", "Computer Lab", "Laboratory",
                670, 180, 710, 190, 0, true, false, null,
                "High-performance computing workstations with assistive technology software."),
            new GraphNode("library", "Central Digital Library", "Library", "Library & Resource Center",
                880, 190, 800, 190, 0, true, false, null,
                "Silent study zones, low-height checkout counters, and screen magnification stations."),
            new GraphNode("seminar-hall", "Grand Seminar & Conference Hall", "Seminar Hall", "Auditorium & Events",
                880, 470, 800, 470, 0, true, false, null,
                "250-seat multimedia hall with step-free stage ramp and companion seating."),
            new GraphNode("restroom", "Unisex Accessible Restroom", "Accessible Restroom", "Restroom Facility",
                630, 470, 610, 410, 0, true, false, null,
                "Fully ADA-compliant with grab bars, emergency pull cord, and motion sensors."),
            new GraphNode("elevator", "Elevator A (Central Atrium)", "Elevator A", "Vertical Transit",
                250, 470, 250, 410, 0, true, false, null,
                "High-speed elevator with voice floor announcements and low braille control buttons."),
            new GraphNode("staircase", "Central Pedestrian Staircase", "Staircase", "Pedestrian Stairs",
                630, 260, 630, 310, 0, false, true, null,
                "Standard 18-step concrete flight connecting Ground Floor to Level 1."),
            new GraphNode("terrace-ramp", "South Garden Terrace Ramp", "Garden Ramp", "Accessible Pathway",
                740, 560, 740, 560, 0, true, false, null,
                "Wide, smooth concrete ramp with 1:12 slope, non-slip texture, and dual handrails.")
        );
        nodeRepository.saveAll(nodes);
    }

    private void seedGraphEdges() {
        if (edgeRepository.count() > 0) return;

        List<GraphEdge> edges = List.of(
            new GraphEdge("main-entrance", "reception", 15, true, false, null),
            new GraphEdge("main-entrance", "restroom", 18, true, false, null),
            new GraphEdge("main-entrance", "terrace-ramp", 55, true, false, null),
            new GraphEdge("terrace-ramp", "seminar-hall", 60, true, false, null),
            new GraphEdge("reception", "elevator", 14, true, false, null),
            new GraphEdge("reception", "corridor-a-center", 18, true, false, null),
            new GraphEdge("elevator", "corridor-a-west", 18, true, false, null),
            new GraphEdge("corridor-a-west", "corridor-a-center", 28, true, false, "corridor-a"),
            new GraphEdge("corridor-a-center", "corridor-a-east", 22, true, false, "corridor-a"),
            new GraphEdge("corridor-a-west", "room-101", 15, true, false, null),
            new GraphEdge("corridor-a-center", "room-102", 15, true, false, null),
            new GraphEdge("corridor-a-center", "room-103", 16, true, false, null),
            new GraphEdge("room-103", "comp-lab", 15, true, false, null),
            new GraphEdge("corridor-a-center", "restroom", 18, true, false, null),
            new GraphEdge("corridor-a-center", "staircase", 12, false, true, null),
            new GraphEdge("staircase", "corridor-b-north", 14, false, true, null),
            new GraphEdge("corridor-a-east", "corridor-b-north", 18, true, false, null),
            new GraphEdge("corridor-a-east", "corridor-b-south", 16, true, false, "corridor-b"),
            new GraphEdge("corridor-b-north", "comp-lab", 12, true, false, null),
            new GraphEdge("corridor-b-north", "library", 16, true, false, null),
            new GraphEdge("corridor-b-south", "seminar-hall", 14, true, false, null)
        );
        edgeRepository.saveAll(edges);
    }

    private void seedObstacles() {
        if (obstacleRepository.count() > 0) return;

        List<Obstacle> obstacles = List.of(
            new Obstacle("obs-corridor-b", "Corridor B (Central Link)", "corridor-b",
                "Floor Maintenance & Wet Surface", "high", true, "10 mins ago",
                "Deep tile cleaning and buffing in progress. Slippery floor hazard."),
            new Obstacle("obs-staircase-north", "North Stairwell", "staircase",
                "Handrail Repair", "medium", false, "2 hours ago",
                "Scheduled mechanical handrail reinforcement."),
            new Obstacle("obs-west-ramp", "West Wing Ramp Entrance", "west-ramp",
                "Temporary Equipment Unloading", "low", false, "35 mins ago",
                "Audio-visual equipment delivery. Cleared for pedestrian traffic.")
        );
        obstacleRepository.saveAll(obstacles);
    }

    private void seedHistory() {
        if (historyRepository.count() > 0) return;

        Long defaultUserId = userRepository.findByEmailIgnoreCase("dhanushya.muthumani@campus.edu")
                .map(User::getId)
                .orElse(null);

        List<NavigationHistory> items = List.of(
            new NavigationHistory(defaultUserId, "Main Entrance", "Seminar Hall",
                "Wheelchair (Stair-Free)", 115, "2.5 min", "Today, 10:15 AM", "Rerouted (Obstacle Avoided)"),
            new NavigationHistory(defaultUserId, "Room 101", "Library",
                "Stair-Free / Elevator", 85, "1.8 min", "Yesterday, 3:40 PM", "Completed"),
            new NavigationHistory(defaultUserId, "Reception", "Computer Lab",
                "Standard Walk", 70, "1.4 min", "Yesterday, 11:20 AM", "Completed")
        );
        historyRepository.saveAll(items);
    }

    public static String sha256(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (Exception ex) {
            throw new IllegalStateException("SHA-256 hashing unavailable", ex);
        }
    }
}
