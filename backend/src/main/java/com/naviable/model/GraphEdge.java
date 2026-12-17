package com.naviable.model;

import jakarta.persistence.*;

/**
 * Represents a bidirectional weighted pathway between two indoor graph nodes.
 */
@Entity
@Table(name = "graph_edges")
public class GraphEdge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "from_node_id", nullable = false, length = 64)
    private String fromNodeId;

    @Column(name = "to_node_id", nullable = false, length = 64)
    private String toNodeId;

    @Column(name = "distance_meters", nullable = false)
    private int distanceMeters;

    @Column(nullable = false)
    private boolean accessible = true;

    @Column(name = "has_stairs", nullable = false)
    private boolean hasStairs = false;

    @Column(name = "corridor_id", length = 64)
    private String corridorId;

    public GraphEdge() {}

    public GraphEdge(String fromNodeId, String toNodeId, int distanceMeters,
                     boolean accessible, boolean hasStairs, String corridorId) {
        this.fromNodeId = fromNodeId;
        this.toNodeId = toNodeId;
        this.distanceMeters = distanceMeters;
        this.accessible = accessible;
        this.hasStairs = hasStairs;
        this.corridorId = corridorId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFromNodeId() { return fromNodeId; }
    public void setFromNodeId(String fromNodeId) { this.fromNodeId = fromNodeId; }

    public String getToNodeId() { return toNodeId; }
    public void setToNodeId(String toNodeId) { this.toNodeId = toNodeId; }

    public int getDistanceMeters() { return distanceMeters; }
    public void setDistanceMeters(int distanceMeters) { this.distanceMeters = distanceMeters; }

    public boolean isAccessible() { return accessible; }
    public void setAccessible(boolean accessible) { this.accessible = accessible; }

    public boolean isHasStairs() { return hasStairs; }
    public void setHasStairs(boolean hasStairs) { this.hasStairs = hasStairs; }

    public String getCorridorId() { return corridorId; }
    public void setCorridorId(String corridorId) { this.corridorId = corridorId; }
}
