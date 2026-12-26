-- PostgreSQL-compatible schema from the assessment

CREATE TABLE parking_zone (
    id BIGINT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE parking_spot (
    id BIGINT PRIMARY KEY,
    zone_id BIGINT REFERENCES parking_zone(id),
    occupied BOOLEAN NOT NULL
);

INSERT INTO parking_zone (id, name) VALUES
(1, 'A Zone'),
(2, 'B Zone'),
(3, 'C Zone');

INSERT INTO parking_spot (id, zone_id, occupied) VALUES
(101, 1, TRUE),
(102, 1, FALSE),
(103, 1, FALSE),
(104, 2, TRUE),
(105, 2, FALSE);

-- Total and free spaces, including zones with zero spots.
SELECT
    z.id,
    z.name,
    COUNT(s.id) AS total_spaces,
    COUNT(s.id) FILTER (WHERE s.occupied = FALSE) AS free_spaces
FROM parking_zone z
LEFT JOIN parking_spot s ON z.id = s.zone_id
GROUP BY z.id, z.name
ORDER BY z.id;

-- Useful composite index for filtering by zone and occupied status.
CREATE INDEX idx_parking_spot_zone_occupied
ON parking_spot (zone_id, occupied);
