DELIMITER //

CREATE PROCEDURE GetLoanReminders()
BEGIN
    SELECT 
        c.Name, 
        l.LoanID, 
        l.EndDate, 
        'ALERT: Loan payment is due within 30 days!' AS ReminderMessage
    FROM Loans l
    JOIN Customers c ON l.CustomerID = c.CustomerID
    WHERE l.EndDate BETWEEN CURDATE() AND DATE_ADD(CURDATE(), INTERVAL 30 DAY);
END //

DELIMITER ;