-- Initial schema intentionally starts small. Domain tables will be added with
-- their owning features and corresponding migration scripts.
CREATE TABLE IF NOT EXISTS schema_metadata (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);
