CREATE PROCEDURE sp_vote (
    IN p_voter_name VARCHAR(50),
    IN p_item_id INT
)
BEGIN
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
    END;

    START TRANSACTION;

    INSERT INTO vote_record (voter_name, item_id)
    VALUES (p_voter_name, p_item_id);

    UPDATE vote_item
    SET vote_count = vote_count + 1
    WHERE item_id = p_item_id;

    COMMIT;
END
