USE accessible_navigation;

INSERT IGNORE INTO node_translations (node_id, english_label, tamil_label)
VALUES
  ('main-entrance', 'Main Campus Entrance', 'மெயின் கேம்பஸ் நுழைவாயில்'),
  ('reception', 'Reception & Visitor Center', 'வரவேற்பு மையம்'),
  ('corridor-a-west', 'Corridor A (West Junction)', 'நடைபாதை A மேற்கு'),
  ('corridor-a-center', 'Corridor A (Central Atrium)', 'நடைபாதை A மையம்'),
  ('corridor-a-east', 'Corridor A (East Junction)', 'நடைபாதை A கிழக்கு'),
  ('corridor-b-north', 'Corridor B (North Hallway)', 'நடைபாதை B வடக்கு'),
  ('corridor-b-south', 'Corridor B (South Hallway)', 'நடைபாதை B தெற்கு'),
  ('room-101', 'Room 101 - Lecture Theatre', 'அறை 101 விரிவுரை கூடம்'),
  ('room-102', 'Room 102 - Smart Classroom', 'அறை 102 ஸ்மார்ட் வகுப்பறை'),
  ('room-103', 'Room 103 - Seminar Room', 'அறை 103 கருத்தரங்கு அறை'),
  ('comp-lab', 'Advanced Computing Lab', 'கணினி ஆய்வகம்'),
  ('library', 'Central Digital Library', 'மத்திய டிஜிட்டல் நூலகம்'),
  ('seminar-hall', 'Grand Seminar & Conference Hall', 'பெரிய கருத்தரங்கக் கூடம்'),
  ('restroom', 'Unisex Accessible Restroom', 'சக்கர நாற்காலி கழிப்பறை'),
  ('elevator', 'Elevator A (Central Atrium)', 'மின்தூக்கி A'),
  ('staircase', 'Central Pedestrian Staircase', 'மத்திய படிக்கட்டு'),
  ('terrace-ramp', 'South Garden Terrace Ramp', 'தெற்கு தோட்ட சரிவுப் பாதை');
