USE accessible_navigation;

INSERT IGNORE INTO users (first_name, last_name, email, password_hash, role, mobility_profile, wheelchair_mode, avoid_stairs, prefer_elevator, voice_lang)
VALUES
  ('Dhanushya', 'Muthumani', 'dhanushya.muthumani@campus.edu', SHA2('StudentSecure2026!', 256), 'STUDENT', 'WHEELCHAIR', TRUE, TRUE, TRUE, 'both'),
  ('Sarah', 'Miller', 'sarah.mobility@campus.edu', SHA2('WheelchairSafe2026!', 256), 'STUDENT', 'WHEELCHAIR', TRUE, TRUE, TRUE, 'en'),
  ('Facilities', 'Admin', 'admin.facilities@campus.edu', SHA2('CampusAdmin2026!', 256), 'ADMIN', 'STANDARD', FALSE, FALSE, TRUE, 'both');
