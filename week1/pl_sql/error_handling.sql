-- Exercise 2: Error Handling in PL/SQL

-- Scenario 1: Safe Fund Transfer with Exception Handling
CREATE OR REPLACE PROCEDURE SafeTransferFunds(
    p_from_acc_id IN NUMBER,
    p_to_acc_id IN NUMBER,
    p_amount IN NUMBER
) AS
    v_from_balance NUMBER;
    insufficient_funds EXCEPTION;
BEGIN
    SELECT Balance INTO v_from_balance FROM Accounts WHERE AccountID = p_from_acc_id FOR UPDATE;
    
    IF v_from_balance < p_amount THEN
        RAISE insufficient_funds;
    END IF;
    
    UPDATE Accounts SET Balance = Balance - p_amount WHERE AccountID = p_from_acc_id;
    UPDATE Accounts SET Balance = Balance + p_amount WHERE AccountID = p_to_acc_id;
    
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Transfer successful: $' || p_amount);
EXCEPTION
    WHEN insufficient_funds THEN
        ROLLBACK;
        DBMS_OUTPUT.PUT_LINE('Error: Insufficient funds in account ' || p_from_acc_id);
    WHEN NO_DATA_FOUND THEN
        ROLLBACK;
        DBMS_OUTPUT.PUT_LINE('Error: Account ID not found.');
    WHEN OTHERS THEN
        ROLLBACK;
        DBMS_OUTPUT.PUT_LINE('Error: Transfer failed - ' || SQLERRM);
END SafeTransferFunds;
/

-- Scenario 2: Update Employee Salary with Custom Exception
CREATE OR REPLACE PROCEDURE UpdateEmployeeSalary(
    p_emp_id IN NUMBER,
    p_percentage IN NUMBER
) AS
    v_current_salary NUMBER;
    emp_not_found EXCEPTION;
BEGIN
    SELECT Salary INTO v_current_salary FROM Employees WHERE EmployeeID = p_emp_id FOR UPDATE;
    
    UPDATE Employees 
    SET Salary = Salary + (Salary * p_percentage / 100) 
    WHERE EmployeeID = p_emp_id;
    
    IF SQL%NOTFOUND THEN
        RAISE emp_not_found;
    END IF;
    
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Salary updated for Employee ID: ' || p_emp_id);
EXCEPTION
    WHEN emp_not_found THEN
        ROLLBACK;
        DBMS_OUTPUT.PUT_LINE('Error: Employee ID ' || p_emp_id || ' does not exist.');
    WHEN OTHERS THEN
        ROLLBACK;
        DBMS_OUTPUT.PUT_LINE('Error updating salary: ' || SQLERRM);
END UpdateEmployeeSalary;
/

-- Scenario 3: Add Customer with Data Integrity Exception
CREATE OR REPLACE PROCEDURE AddNewCustomer(
    p_cust_id IN NUMBER,
    p_name IN VARCHAR2,
    p_email IN VARCHAR2,
    p_dob IN DATE
) AS
BEGIN
    INSERT INTO Customers (CustomerID, Name, Email, DOB, Balance)
    VALUES (p_cust_id, p_name, p_email, p_dob, 0);
    
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Customer added successfully: ' || p_name);
EXCEPTION
    WHEN DUP_VAL_ON_INDEX THEN
        ROLLBACK;
        DBMS_OUTPUT.PUT_LINE('Error: Customer ID ' || p_cust_id || ' already exists.');
    WHEN OTHERS THEN
        ROLLBACK;
        DBMS_OUTPUT.PUT_LINE('Error adding customer: ' || SQLERRM);
END AddNewCustomer;
/
