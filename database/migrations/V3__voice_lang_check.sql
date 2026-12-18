USE accessible_navigation;

ALTER TABLE users
  ADD CONSTRAINT chk_voice_lang CHECK (voice_lang IN ('en', 'ta', 'both'));
