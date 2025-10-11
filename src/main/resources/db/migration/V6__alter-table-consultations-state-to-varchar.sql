ALTER TABLE consultations
ALTER COLUMN state TYPE VARCHAR(100)
USING state::text;

DROP TYPE IF EXISTS consultation_state;