CREATE TABLE IF NOT EXISTS counter (
    id INT PRIMARY KEY,
    count INT
);

INSERT INTO counter (id, count)
VALUES (1, 0)
ON CONFLICT (id) DO NOTHING;
