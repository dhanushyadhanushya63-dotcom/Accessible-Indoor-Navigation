package com.naviable.model;

import jakarta.persistence.*;

/**
 * Represents a room, hallway waypoint, ramp, elevator, or staircase node on the indoor graph.
 */
@Entity
@Table(name = "graph_nodes")
public class GraphNode {

    @Id
    @Column(length = 64)
    private String id;

    @Column(nullable = false, length = 160)
    private String name;

    @Column(name = "short_name", nullable = false, length = 80)
    private String shortName;

    @Column(nullable = false, length = 80)
    private String category;

    @Column(name = "coord_x", nullable = false)
    private int coordX;

    @Column(name = "coord_y", nullable = false)
    private int coordY;

    @Column(name = "door_x")
    private Integer doorX;

    @Column(name = "door_y")
    private Integer doorY;

    @Column(name = "floor_level", nullable = false)
    private int floorLevel = 0;

    @Column(nullable = false)
    private boolean accessible = true;

    @Column(name = "has_stairs", nullable = false)
    private boolean hasStairs = false;

    @Column(name = "corridor_id", length = 64)
    private String corridorId;

    @Column(length = 500)
    private String description;

    public GraphNode() {}

    public GraphNode(String id, String name, String shortName, String category,
                     int coordX, int coordY, Integer doorX, Integer doorY,
                     int floorLevel, boolean accessible, boolean hasStairs,
                     String corridorId, String description) {
        this.id = id;
        this.name = name;
        this.shortName = shortName;
        this.category = category;
        this.coordX = coordX;
        this.coordY = coordY;
        this.doorX = doorX;
        this.doorY = doorY;
        this.floorLevel = floorLevel;
        this.accessible = accessible;
        this.hasStairs = hasStairs;
        this.corridorId = corridorId;
        this.description = description;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getCoordX() { return coordX; }
    public void setCoordX(int coordX) { this.coordX = coordX; }

    public int getCoordY() { return coordY; }
    public void setCoordY(int coordY) { this.coordY = coordY; }

    public Integer getDoorX() { return doorX; }
    public void setDoorX(Integer doorX) { this.doorX = doorX; }

    public Integer getDoorY() { return doorY; }
    public void setDoorY(Integer doorY) { this.doorY = doorY; }

    public int getFloorLevel() { return floorLevel; }
    public void setFloorLevel(int floorLevel) { this.floorLevel = floorLevel; }

    public boolean isAccessible() { return accessible; }
    public void setAccessible(boolean accessible) { this.accessible = accessible; }

    public boolean isHasStairs() { return hasStairs; }
    public void setHasStairs(boolean hasStairs) { this.hasStairs = hasStairs; }

    public String getCorridorId() { return corridorId; }
    public void setCorridorId(String corridorId) { this.corridorId = corridorId; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
