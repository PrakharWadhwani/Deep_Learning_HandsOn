-- Exercise 5: Triggers in PL/SQL

-- Table for Audit Log
CREATE TABLE AuditLog (
    LogID NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    TransactionID NUMBER,
    ActionType VARCHAR2(50),
    LogDate DATE DEFAULT SYSDATE
);

-- Scenario 1: Audit Log Trigger on Transactions
CREATE OR REPLACE TRIGGER LogTransactionAudit
AFTER INSERT ON Transactions
FOR EACH ROW
BEGIN
    INSERT INTO AuditLog (TransactionID, ActionType, LogDate)
    VALUES (:NEW.TransactionID, 'NEW_TRANSACTION_' || :NEW.TransactionType, SYSDATE);
END;
/

-- Scenario 2: Enforce Customer Deposit Rules Trigger
CREATE OR REPLACE TRIGGER CheckDepositLimit
BEFORE INSERT OR UPDATE ON Transactions
FOR EACH ROW
BEGIN
    IF :NEW.TransactionType = 'DEPOSIT' AND :NEW.Amount <= 0 THEN
        RAISE_APPLICATION_ERROR(-20001, 'Deposit amount must be positive.');
    END IF;
END;
/

-- Scenario 3: Prevent Overdraft Trigger on Withdrawals
CREATE OR REPLACE TRIGGER PreventOverdraft
BEFORE INSERT ON Transactions
FOR EACH ROW
DECLARE
    v_balance NUMBER;
BEGIN
    IF :NEW.TransactionType = 'WITHDRAWAL' THEN
        SELECT Balance INTO v_balance FROM Accounts WHERE AccountID = :NEW.AccountID;
        IF v_balance < :NEW.Amount THEN
            RAISE_APPLICATION_ERROR(-20002, 'Transaction rejected: Insufficient funds.');
        END IF;
    END IF;
END;
/
