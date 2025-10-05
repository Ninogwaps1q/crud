
package manageUser;

import Main.Main;
import config.config;

public class manageUser {
    
    public void manageProduct(){
        
        System.out.println("\nMANAGE User");
        System.out.println("1. Approve User");
        System.out.println("2. Add User");
        System.out.println("3. View User");
        System.out.println("4. Update User");
        System.out.println("5. Delete USer");
        System.out.println("5. Back");
        
        System.out.print("\nChoose an option: ");
        String option = Main.inp.nextLine();
        
        switch(option){
            
            case "1":
                
                break;
                
            case "2":
                addUser();
                break;
                
            case "3":
                viewUser();
                break;
                
            case "4":
                viewUser();
                upadteUser();
                break;
                
            case "5":
                viewUser();
                deleteUser();
                break;
        }
    }
    
    public void deleteUser(){
        System.out.println("\nDELETE");
        
        System.out.println("Enter id to Delete: ");
        int id = Main.inp.nextInt();
        Main.inp.nextLine();
        
        config con = new config();
        String sqlDelete = "DELETE FROM tbl_user WHERE id = ?";
        con.deleteRecord(sqlDelete, id);
    }
    
    public void upadteUser(){
        
        System.out.println("\nUPDATE");
        
        System.out.print("Enter Id to Update: ");
        int id = Main.inp.nextInt();
        Main.inp.nextLine();
        
        System.out.println("\nADD USER");
        System.out.print("Enter new Fullname: ");
        String fname = Main.inp.nextLine();
        
        System.out.print("Create new Username: ");
        String uname = Main.inp.nextLine();
        
        System.out.print("Create new Password: ");
        String pass = Main.inp.nextLine();
        
        System.out.print("Enter new Email: ");
        String email = Main.inp.nextLine();
        
        System.out.print("Enter new Contact Number: ");
        String contact = Main.inp.nextLine();
        
        System.out.print("Choose new Role (1. Admin, 2.User): ");
        int chooseRole = Main.inp.nextInt();
        
        String role  = "";
        if(chooseRole == 1){
            role = "Admin";
        }else{
            role = "User";
        }
        
        config con = new config();
        String sqlUpdate = "UPDATE tbl_user SET name = ?, uname = ?, pass = ?, email = ?, contact = ?, role = ? WHERE id = ?";
        con.updateRecord(sqlUpdate, fname, uname, pass, email, contact, role, id);
    }
    
    public void viewUser(){
        
        config con = new config();
        String crudQuery = "SELECT * FROM tbl_user";
        String[] crudHeaders = {"Id", "Name", "Uname", "Password", "Email", "Contact", "Role", "Status"};
        String[] crudColumns = {"id", "name", "uname", "pass", "email", "contact", "role", "status"};
        con.viewRecords(crudQuery, crudHeaders, crudColumns);
    }
    
    public void addUser(){
        
        System.out.println("\nADD USER");
        System.out.print("Enter Fullname: ");
        String fname = Main.inp.nextLine();
        
        System.out.print("Create Username: ");
        String uname = Main.inp.nextLine();
        
        System.out.print("Create Password: ");
        String pass = Main.inp.nextLine();
        
        System.out.print("Enter Email: ");
        String email = Main.inp.nextLine();
        
        System.out.print("Enter Contact Number: ");
        String contact = Main.inp.nextLine();
        
        System.out.print("Choose Role (1. Admin, 2.User): ");
        int chooseRole = Main.inp.nextInt();
        
        String role  = "";
        if(chooseRole == 1){
            role = "Admin";
        }else{
            role = "User";
        }
        
        config con = new config();
        String sql = "INSERT INTO tbl_user (name, uname, pass, email, contact, role, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        con.addRecord(sql, fname, uname, pass, email, contact, role, "Pending");
    }
}
