-- ============================================================================
-- NaviAble: Accessible Indoor Navigation & Obstacle-Aware Route Planner
-- MySQL 8.4 Schema & Seed Script
-- ============================================================================

CREATE DATABASE IF NOT EXISTS accessible_navigation
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE accessible_navigation;

-- 1. Users & Personal Accessibility Profiles
CREATE TABLE IF NOT EXISTS users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  first_name VARCHAR(80) NOT NULL,
  last_name VARCHAR(80) NOT NULL,
  email VARCHAR(160) NOT NULL UNIQUE,
  password_hash VARCHAR(255) NOT NULL,
  role VARCHAR(40) NOT NULL DEFAULT 'STUDENT',
  mobility_profile VARCHAR(40) NOT NULL DEFAULT 'WHEELCHAIR',
  wheelchair_mode BOOLEAN NOT NULL DEFAULT TRUE,
  avoid_stairs BOOLEAN NOT NULL DEFAULT TRUE,
  prefer_elevator BOOLEAN NOT NULL DEFAULT TRUE,
  high_contrast BOOLEAN NOT NULL DEFAULT FALSE,
  large_text BOOLEAN NOT NULL DEFAULT FALSE,
  voice_guidance BOOLEAN NOT NULL DEFAULT FALSE,
  voice_lang VARCHAR(16) NOT NULL DEFAULT 'both',
  slope_tolerance INT NOT NULL DEFAULT 1,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 2. Indoor Graph Nodes (Rooms, Entrances, Corridors, Ramps, Elevators, Stairs)
CREATE TABLE IF NOT EXISTS graph_nodes (
  id VARCHAR(64) PRIMARY KEY,
  name VARCHAR(160) NOT NULL,
  short_name VARCHAR(80) NOT NULL,
  category VARCHAR(80) NOT NULL,
  coord_x INT NOT NULL,
  coord_y INT NOT NULL,
  door_x INT NULL,
  door_y INT NULL,
  floor_level INT NOT NULL DEFAULT 0,
  accessible BOOLEAN NOT NULL DEFAULT TRUE,
  has_stairs BOOLEAN NOT NULL DEFAULT FALSE,
  corridor_id VARCHAR(64) NULL,
  description VARCHAR(500) NULL
);

-- 3. Indoor Graph Edges (Weighted Campus Walkways)
CREATE TABLE IF NOT EXISTS graph_edges (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  from_node_id VARCHAR(64) NOT NULL,
  to_node_id VARCHAR(64) NOT NULL,
  distance_meters INT NOT NULL,
  accessible BOOLEAN NOT NULL DEFAULT TRUE,
  has_stairs BOOLEAN NOT NULL DEFAULT FALSE,
  corridor_id VARCHAR(64) NULL,
  CONSTRAINT fk_edge_from FOREIGN KEY (from_node_id) REFERENCES graph_nodes(id) ON DELETE CASCADE,
  CONSTRAINT fk_edge_to FOREIGN KEY (to_node_id) REFERENCES graph_nodes(id) ON DELETE CASCADE
);

-- 4. Real-Time Corridor Obstacles
CREATE TABLE IF NOT EXISTS obstacles (
  id VARCHAR(64) PRIMARY KEY,
  location VARCHAR(160) NOT NULL,
  corridor_id VARCHAR(64) NOT NULL,
  obstacle_type VARCHAR(120) NOT NULL,
  severity VARCHAR(20) NOT NULL DEFAULT 'medium',
  blocked BOOLEAN NOT NULL DEFAULT TRUE,
  reported_at VARCHAR(80) NOT NULL DEFAULT 'Just now',
  details VARCHAR(500) NULL,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 5. Navigation Journey History
CREATE TABLE IF NOT EXISTS navigation_history (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT NULL,
  from_node VARCHAR(120) NOT NULL,
  to_node VARCHAR(120) NOT NULL,
  travel_mode VARCHAR(80) NOT NULL,
  distance_meters INT NOT NULL,
  estimated_time VARCHAR(40) NOT NULL,
  journey_date VARCHAR(80) NOT NULL,
  status VARCHAR(80) NOT NULL DEFAULT 'Completed',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_history_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL
);
