DELIMITER //

CREATE PROCEDURE PromoteToVIP()
BEGIN
    -- 1. Temporarily turn off Safe Updates so MySQL lets us do bulk changes
    SET SQL_SAFE_UPDATES = 0;

    -- 2. Run the update statement
    UPDATE Customers 
    SET IsVIP = 'TRUE' 
    WHERE Balance > 10000.00;

    -- 3. Print a clean output log message grid
    SELECT "Success: High-balance profiles have been promoted to VIP!" AS LogMessage;

    -- 4. Turn Safe Updates back on for security
    SET SQL_SAFE_UPDATES = 1;
END //

DELIMITER ;