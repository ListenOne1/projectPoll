DROP TABLE IF EXISTS vote_record;
DROP TABLE IF EXISTS vote_item;

CREATE TABLE vote_item (
    item_id INT PRIMARY KEY AUTO_INCREMENT,
    item_name VARCHAR(100) NOT NULL,
    vote_count INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE vote_record (
    record_id INT PRIMARY KEY AUTO_INCREMENT,
    voter_name VARCHAR(50) NOT NULL,
    item_id INT NOT NULL,
    voted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_vote_item
        FOREIGN KEY (item_id)
        REFERENCES vote_item(item_id)
);

