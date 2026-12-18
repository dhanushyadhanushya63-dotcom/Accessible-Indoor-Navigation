# NaviAble MySQL 8.4 Database

Relational database layer for Accessible Indoor Navigation & Obstacle-Aware Route Planner.

## Modules
- Core Tables (`users`, `graph_nodes`, `graph_edges`, `obstacles`, `navigation_history`, `buildings`, `floors`, `node_translations`)
- Seeds (`database/seeds/`)
- Migrations & ADA Constraints (`database/migrations/`)
- Indexes, Views, Stored Procedures & Triggers

## Quick Setup
```bash
mysql -u root -p < database/install_all.sql
```
