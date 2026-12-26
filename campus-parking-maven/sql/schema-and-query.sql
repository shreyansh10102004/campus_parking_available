SELECT z.id, z.name,
       COUNT(s.id) AS total_spaces,
       COUNT(s.id) FILTER (WHERE s.occupied = FALSE) AS free_spaces
FROM parking_zone z
LEFT JOIN parking_spot s ON z.id = s.zone_id
GROUP BY z.id, z.name
ORDER BY z.id;
