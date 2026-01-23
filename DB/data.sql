-- data.sql
INSERT INTO vote_item (item_name, vote_count)
VALUES
('電腦', 0),
('滑鼠', 0);

INSERT INTO vote_record (voter_name, item_id)
VALUES
('Leo', 1),
('Sandy', 1),
('Sandy', 2),
('Randy', 2),
('RSY', 2);

UPDATE vote_item SET vote_count = 1 WHERE item_id = 1;
UPDATE vote_item SET vote_count = 3 WHERE item_id = 2;
