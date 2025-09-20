import java.util.*;
import java.io.*;

///////////////////////////////////////////////////////////////////////////////
//
//  Class Name        :   Employee
//  Description       :   This class represents an employee record in the database.
//                      It is serializable to allow for backup.
//
///////////////////////////////////////////////////////////////////////////////
class Employee implements Serializable {
    public int EmpID;
    public String EmpName;
    public int EmpAge;
    public String EmpAddress;
    public int EmpSalary;

    private static int Counter;

    static {
        Counter = 1;
    }

    ///////////////////////////////////////////////////////////////////////////////
    //
    //  Function Name     :   Employee (Constructor)
    //  Function Date     :   19/09/2025
    //  Function Author   :   Rishikesh Shinde
    //  Parameters        :
    //      [IN] String b.
    //      Holds the name of the employee.
    //      [IN] int c.
    //      Holds the age of the employee.
    //      [IN] String d.
    //      Holds the address of the employee.
    //      [IN] int e.
    //      Holds the salary of the employee.
    //
    //  Description       :
    //      This is the constructor for the Employee class. It initializes
    //      all fields and assigns a unique, auto-incremented ID.
    //
    //  Returns           :   NONE
    //
    ///////////////////////////////////////////////////////////////////////////////
    public Employee(String b, int c, String d, int e) {
        this.EmpID = Counter++;
        this.EmpName = b;
        this.EmpAge = c;
        this.EmpAddress = d;
        this.EmpSalary = e;
    }
    
    ///////////////////////////////////////////////////////////////////////////////
    //
    //  Function Name     :   SetCounter
    //  Function Date     :   19/09/2025
    //  Function Author   :   Rishikesh Shinde
    //  Parameters        :
    //      [IN] int iNo.
    //      The value to set the static ID counter to.
    //
    //  Description       :
    //      This static method sets the shared employee ID counter. It is used
    //      by the DBMS to synchronize the counter after restoring from a backup.
    //
    //  Returns           :   void
    //
    ///////////////////////////////////////////////////////////////////////////////
    public static void SetCounter(int iNo)
    {
        Counter = iNo;
    }

    ///////////////////////////////////////////////////////////////////////////////
    //
    //  Function Name     :   toString
    //  Function Date     :   19/09/2025
    //  Function Author   :   Rishikesh Shinde
    //  Parameters        :   NONE
    //  Description       :
    //      This function provides a string representation of the Employee object,
    //      which is used for displaying records.
    //
    //  Returns           :
    //      String
    //      A formatted string containing all employee details.
    //
    ///////////////////////////////////////////////////////////////////////////////
    public String toString() {
        return "ID : " + this.EmpID + " Name : " + this.EmpName + " Age : " + this.EmpAge + " Address : " + this.EmpAddress + " Salary : " + this.EmpSalary;
    }
}

///////////////////////////////////////////////////////////////////////////////
//
//  Class Name        :   CustomDBMS
//  Description       :   This class represents a custom Database Management System
//                      using a Singly Linear Linked List to store employee records.
//
///////////////////////////////////////////////////////////////////////////////
class CustomDBMS implements Serializable {
    private LinkedList<Employee> Table;

    ///////////////////////////////////////////////////////////////////////////////
    //
    //  Function Name     :   CustomDBMS (Constructor)
    //  Function Date     :   19/09/2025
    //  Function Author   :   Rishikesh Shinde
    //  Parameters        :   NONE
    //  Description       :
    //      This is the constructor of class CustomDBMS. It initializes the database.
    //
    //  Returns           :   NONE
    //
    ///////////////////////////////////////////////////////////////////////////////
    public CustomDBMS() {
        System.out.println("Custom DBMS started succesfully...");
        Table = new LinkedList();
    }

    // insert into employee values('Amit',21,'Pune',21000)
    ///////////////////////////////////////////////////////////////////////////////
    //
    //  Function Name     :   InsertIntoTable
    //  Function Date     :   19/09/2025
    //  Function Author   :   Rishikesh Shinde
    //  Parameters        :
    //      [IN] String name.
    //      Holds the name for the new record.
    //      [IN] int age.
    //      Holds the age for the new record.
    //      [IN] String address.
    //      Holds the address for the new record.
    //      [IN] int salary.
    //      Holds the salary for the new record.
    //
    //  Description       :
    //      This function creates a new Employee object and adds it to the end
    //      of the database table (LinkedList).
    //
    //  Returns           :   void
    //
    ///////////////////////////////////////////////////////////////////////////////
    public void InsertIntoTable(String name, int age, String address, int salary) {
        Employee eobj = new Employee(name, age, address, salary);
        Table.add(eobj);
        System.out.println("Custom DBMS : > New record inserted succesfully");
    }

    // select * from Employee
    ///////////////////////////////////////////////////////////////////////////////
    //
    //  Function Name     :   SelectStarFrom
    //  Function Date     :   19/09/2025
    //  Function Author   :   Rishikesh Shinde
    //  Parameters        :   NONE
    //  Description       :
    //      This function displays all records present in the database table.
    //
    //  Returns           :   void
    //
    ///////////////////////////////////////////////////////////////////////////////
    public void SelectStarFrom() {
        System.out.println("--------------------------------------------------");
        System.out.println("Data from the Employee table");
        System.out.println("--------------------------------------------------");
        for (Employee eref : Table) {
            System.out.println(eref);
        }
        System.out.println("--------------------------------------------------");
    }
    
    // update employee set Address = ?, Salary = ? where EmpID = ?
    ///////////////////////////////////////////////////////////////////////////////
    //
    //  Function Name     :   UpdateEmployee
    //  Function Date     :   19/09/2025
    //  Function Author   :   Rishikesh Shinde
    //  Parameters        :
    //      [IN] int id.
    //      The ID of the employee to update.
    //      [IN] String address.
    //      The new address for the employee.
    //      [IN] int salary.
    //      The new salary for the employee.
    //
    //  Description       :
    //      This function finds an employee by their ID and updates their
    //      address and salary fields.
    //
    //  Returns           :   void
    //
    ///////////////////////////////////////////////////////////////////////////////
    public void UpdateEmployee(int id, String address, int salary) {
        boolean found = false;
        for (Employee eref : Table) {
            if (eref.EmpID == id) {
                found = true;
                eref.EmpAddress = address;
                eref.EmpSalary = salary;
                System.out.println("Record updated successfully");
                break;
            }
        }
        if (found == false) {
            System.out.println("There is no such record to update");
        }
    }
    
    // select count(*) from Employee
    ///////////////////////////////////////////////////////////////////////////////
    //
    //  Function Name     :   CountAll
    //  Function Date     :   19/09/2025
    //  Function Author   :   Rishikesh Shinde
    //  Parameters        :   NONE
    //  Description       :
    //      This function returns the total number of records in the table.
    //
    //  Returns           :   void
    //
    ///////////////////////////////////////////////////////////////////////////////
    public void CountAll() {
        System.out.println("Total number of records: " + Table.size());
    }

    // select * from Employee where Salary = max(Salary)
    ///////////////////////////////////////////////////////////////////////////////
    //
    //  Function Name     :   CalculateMaxSalary
    //  Function Date     :   19/09/2025
    //  Function Author   :   Rishikesh Shinde
    //  Parameters        :   NONE
    //  Description       :
    //      This function iterates through the table to find and display the
    //      details of the employee with the highest salary.
    //
    //  Returns           :   void
    //
    ///////////////////////////////////////////////////////////////////////////////
    public void CalculateMaxSalary() {
        if (Table.isEmpty()) {
            System.out.println("Table is empty.");
            return;
        }
        int iMax = 0;
        Employee MaxEmp = null;
        for (Employee eref : Table) {
            if (eref.EmpSalary > iMax) {
                iMax = eref.EmpSalary;
                MaxEmp = eref;
            }
        }
        System.out.println("Details of employee with maximum salary:");
        System.out.println(MaxEmp);
    }
    
    // select * from Employee where Salary between ? and ?
    ///////////////////////////////////////////////////////////////////////////////
    //
    //  Function Name     :   SelectBySalaryRange
    //  Function Date     :   19/09/2025
    //  Function Author   :   Rishikesh Shinde
    //  Parameters        :
    //      [IN] int min.
    //      The minimum salary for the search range.
    //      [IN] int max.
    //      The maximum salary for the search range.
    //
    //  Description       :
    //      This function displays all employee records whose salary falls
    //      within the specified minimum and maximum range.
    //
    //  Returns           :   void
    //
    ///////////////////////////////////////////////////////////////////////////////
    public void SelectBySalaryRange(int min, int max) {
        boolean found = false;
        System.out.println("Records within salary range " + min + " - " + max);
        for (Employee eref : Table) {
            if (eref.EmpSalary >= min && eref.EmpSalary <= max) {
                System.out.println(eref);
                found = true;
            }
        }
        if (found == false) {
            System.out.println("No records found in this range.");
        }
    }
    
    ///////////////////////////////////////////////////////////////////////////////
    //
    //  Function Name     :   SyncIDCounter
    //  Function Date     :   19/09/2025
    //  Function Author   :   Rishikesh Shinde
    //  Parameters        :   NONE
    //  Description       :
    //      This function synchronizes the static Employee ID counter after
    //      a backup is restored. It finds the highest existing ID in the table
    //      and sets the counter to the next available value to prevent duplicates.
    //
    //  Returns           :   void
    //
    ///////////////////////////////////////////////////////////////////////////////
    public void SyncIDCounter() {
        if (Table.isEmpty()) { return; }
        int iMax = 0;
        for (Employee eref : Table) {
            if (eref.EmpID > iMax) {
                iMax = eref.EmpID;
            }
        }
        Employee.SetCounter(iMax + 1);
    }

    // select * from Employee where EmpID = ?
    ///////////////////////////////////////////////////////////////////////////////
    //
    //  Function Name     :   SelectSpecificID
    //  Function Date     :   19/09/2025
    //  Function Author   :   Rishikesh Shinde
    //  Parameters        :
    //      [IN] int id.
    //      The Employee ID to search for.
    //
    //  Description       :
    //      This function searches for and displays a single employee record
    //      based on a specific ID.
    //
    //  Returns           :   void
    //
    ///////////////////////////////////////////////////////////////////////////////
    public void SelectSpecificID(int id) {
        boolean found = false;
        for (Employee eref : Table) {
            if (eref.EmpID == id) {
                found = true;
                System.out.println(eref);
                break;
            }
        }
        if (found == false) {
            System.out.println("There is no such record");
        }
    }

    // select * from Employee where EmpName = '?'
    ///////////////////////////////////////////////////////////////////////////////
    //
    //  Function Name     :   SelectSpecificName
    //  Function Date     :   19/09/2025
    //  Function Author   :   Rishikesh Shinde
    //  Parameters        :
    //      [IN] String name.
    //      The Employee Name to search for.
    //
    //  Description       :
    //      This function searches for and displays all employee records that
    //      match a specific name.
    //
    //  Returns           :   void
    //
    ///////////////////////////////////////////////////////////////////////////////
    public void SelectSpecificName(String name) {
        boolean found = false;
        for (Employee eref : Table) {
            if (name.equals(eref.EmpName)) {
                found = true;
                System.out.println(eref);
            }
        }
        if (found == false) {
            System.out.println("There is no such record");
        }
    }

    // delete from Employee where EmpID = ?
    ///////////////////////////////////////////////////////////////////////////////
    //
    //  Function Name     :   DeleteSpecificID
    //  Function Date     :   19/09/2025
    //  Function Author   :   Rishikesh Shinde
    //  Parameters        :
    //      [IN] int id.
    //      The ID of the employee to delete.
    //
    //  Description       :
    //      This function finds an employee by ID and removes the record from
    //      the database table.
    //
    //  Returns           :   void
    //
    ///////////////////////////////////////////////////////////////////////////////
    public void DeleteSpecificID(int id) {
        boolean found = false;
        int index = 0;
        for (Employee eref : Table) {
            if (eref.EmpID == id) {
                found = true;
                break;
            }
            index++;
        }
        if (found == false) {
            System.out.println("There is no such record");
        } else {
            Table.remove(index);
            System.out.println("Record succesfully deleted");
        }
    }
    
    ///////////////////////////////////////////////////////////////////////////////
    //
    //  Function Name     :   TakeBackup
    //  Function Date     :   19/09/2025
    //  Function Author   :   Rishikesh Shinde
    //  Parameters        :   NONE
    //  Description       :
    //      This function serializes the entire CustomDBMS object, including the
    //      LinkedList of employees, and saves it to a file named "CustomDBMS.ser".
    //
    //  Returns           :   void
    //
    ///////////////////////////////////////////////////////////////////////////////
    public void TakeBackup() {
        try {
            FileOutputStream fos = new FileOutputStream("CustomDBMS.ser");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(this);
        } catch (Exception eobj) {
            System.out.println("Exception occured...");
        }
    }

    ///////////////////////////////////////////////////////////////////////////////
    //
    //  Function Name     :   RestoreBackup
    //  Function Date     :   19/09/2025
    //  Function Author   :   Rishikesh Shinde
    //  Parameters        :
    //      [IN] String path.
    //      The file path of the backup file to restore.
    //
    //  Description       :
    //      This function deserializes a CustomDBMS object from the specified
    //      backup file, effectively loading the saved database state.
    //
    //  Returns           :
    //      CustomDBMS
    //      Returns the restored database object, or null if the restore fails.
    //
    ///////////////////////////////////////////////////////////////////////////////
    public static CustomDBMS RestoreBackup(String path) {
        try {
            CustomDBMS ret = null;
            FileInputStream fis = new FileInputStream(path);
            ObjectInputStream ois = new ObjectInputStream(fis);
            ret = (CustomDBMS) ois.readObject();
            System.out.println("Backup restored successfully.");
            return ret;
        } catch (Exception eobj) {
            return null;
        }
    }
}

///////////////////////////////////////////////////////////////////////////////
//
//  Class Name        :   CustomizedDBMS
//  Description       :   This class contains the main entry point for the
//                      Custom DBMS application.
//
///////////////////////////////////////////////////////////////////////////////
class CustomizedDBMS {
    ///////////////////////////////////////////////////////////////////////////////
    //
    //	Function Name		:	main
    //	Function Date		:	19/09/2025
    //	Function Author	    :	Rishikesh Shinde
    //  Parameters          :   
    //      [IN] String A[].
    //      Holds command-line arguments (not used).
    //	Description         :
    //		This is the entry point function. It provides a command-line
    //      user interface to interact with the CustomDBMS.
    //  Returns             :
    //      void
    //
    ///////////////////////////////////////////////////////////////////////////////
    public static void main(String A[]) throws Exception {
        CustomDBMS mobj = CustomDBMS.RestoreBackup("CustomDBMS.ser");
        if (mobj == null) {
            System.out.println("Unable to restore the backup");
            mobj = new CustomDBMS();
        } else {
            mobj.SyncIDCounter(); // Fixes the ID bug after loading
        }

        Scanner sobj = new Scanner(System.in);
        int iOption = 0;
        int salary = 0, age = 0, id = 0;
        String name = "", address = "";

        System.out.println("--------------------------------------------------");
        System.out.println("------------------ Custom DBMS -------------------");
        System.out.println("--------------------------------------------------");

        while (iOption != 20) {
            System.out.println("--------------------------------------------------");
            System.out.println("1 : insert into employee");
            System.out.println("2 : select * from employee");
            System.out.println("3 : select * from employee where EmpID = ___");
            System.out.println("4 : select * from employee where EmpName = ___");
            System.out.println("5 : delete from employee where EmpID = ___");
            System.out.println("6 : update employee details");
            System.out.println("7 : select count from employee");
            System.out.println("8 : select employee with max salary");
            System.out.println("9 : select employees in salary range");
            System.out.println("10 : Take a backup of table");
            System.out.println("20 : Terminate the DBMS");
            System.out.println("--------------------------------------------------");

            System.out.println("Please select the desired operation on the database");
            iOption = sobj.nextInt();

            if (iOption == 1) {
                System.out.println("Please enter the data that you want to insert : ");
                sobj.nextLine();
                System.out.println("Enter the name of employee : ");
                name = sobj.nextLine();
                System.out.println("Enter the age of employee : ");
                age = sobj.nextInt();
                sobj.nextLine();
                System.out.println("Enter the address of employee : ");
                address = sobj.nextLine();
                System.out.println("Enter the salary of employee : ");
                salary = sobj.nextInt();
                mobj.InsertIntoTable(name, age, address, salary);
            } else if (iOption == 2) {
                mobj.SelectStarFrom();
            } else if (iOption == 3) {
                System.out.println("Enter the employee ID : ");
                id = sobj.nextInt();
                mobj.SelectSpecificID(id);
            } else if (iOption == 4) {
                sobj.nextLine();
                System.out.println("Enter the name of employee : ");
                name = sobj.nextLine();
                mobj.SelectSpecificName(name);
            } else if (iOption == 5) {
                System.out.println("Enter the employee ID : ");
                id = sobj.nextInt();
                mobj.DeleteSpecificID(id);
            } else if (iOption == 6) {
                System.out.println("Enter the employee ID to update: ");
                id = sobj.nextInt();
                sobj.nextLine(); // Consume newline
                System.out.println("Enter the new address: ");
                address = sobj.nextLine();
                System.out.println("Enter the new salary: ");
                salary = sobj.nextInt();
                mobj.UpdateEmployee(id, address, salary);
            } else if (iOption == 7) {
                mobj.CountAll();
            } else if (iOption == 8) {
                mobj.CalculateMaxSalary();
            } else if (iOption == 9) {
                System.out.println("Enter the minimum salary: ");
                int min = sobj.nextInt();
                System.out.println("Enter the maximum salary: ");
                int max = sobj.nextInt();
                mobj.SelectBySalaryRange(min, max);
            } else if (iOption == 10) {
                mobj.TakeBackup();
                System.out.println("Database gets succesfully stored into secondary storage");
            } else if (iOption == 20) {
                System.out.println("Thank you for using Custom DBMS");
                mobj.TakeBackup(); // Auto-backup on exit
                mobj = null;
                System.gc();
                break;
            }
        }
    }
}