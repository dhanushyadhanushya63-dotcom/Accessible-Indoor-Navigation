# Entity Relationship Diagram

```mermaid
erDiagram
  USERS ||--o{ NAVIGATION_HISTORY : logs
  GRAPH_NODES ||--o{ GRAPH_EDGES : connects
  GRAPH_NODES ||--o| NODE_TRANSLATIONS : translates
  BUILDINGS ||--o{ FLOORS : contains
```
