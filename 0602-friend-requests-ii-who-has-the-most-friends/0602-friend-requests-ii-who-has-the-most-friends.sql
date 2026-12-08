# Write your MySQL query statement below
# Write your MySQL query statement below
SELECT 
    id, 
    COUNT(*) AS num
FROM (
    -- Combine requester IDs and accepter IDs into one list
    SELECT requester_id AS id FROM RequestAccepted
    UNION ALL
    SELECT accepter_id AS id FROM RequestAccepted
) AS all_friends
GROUP BY id
ORDER BY num DESC
LIMIT 1;