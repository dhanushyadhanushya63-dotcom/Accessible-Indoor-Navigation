# MySQL Backup & Restore

## Backup
```bash
mysqldump -u root -p accessible_navigation > backup_naviable.sql
```

## Restore
```bash
mysql -u root -p accessible_navigation < backup_naviable.sql
```
