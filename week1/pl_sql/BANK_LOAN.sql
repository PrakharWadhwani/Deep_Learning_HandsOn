CREATE DATABASE IF NOT EXISTS bank_db;
USE bank_db;
DELIMITER //

CREATE PROCEDURE ApplySeniorLoanDiscount()
BEGIN
    -- This update statement joins our tables and applies conditional logic
    UPDATE Loans l
    JOIN Customers c ON l.CustomerID = c.CustomerID
    SET l.InterestRate = l.InterestRate - 1.00
    WHERE TIMESTAMPDIFF(YEAR, c.DOB, CURDATE()) > 60;
    
    -- This outputs a success status table on execution
    SELECT "Success: Applied 1% discount to all senior citizen accounts!" AS LogMessage;
END //

DELIMITER ;

