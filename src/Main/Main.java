
package Main;

import manageUser.manageUser;
import java.util.Scanner;


public class Main {
    
    public static Scanner inp = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        System.out.println("WELCOME TO MY SYTSTEM:)");
//        System.out.println("1. Login");
//        System.out.println("2. Create an account");
//        System.out.println("3. Exit");
    adminDashboard();
        
        
    }
    
    public static void adminDashboard(){
        
        manageUser mu = new manageUser();
        
        System.out.println("\nADMIN DASHBOARD");
        System.out.println("1. Manage User");
        System.out.println("2. Manage Product");
        System.out.println("3. Back");
        
        System.out.print("\nChoose an option: ");
        String option = inp.nextLine();
        
        switch(option){
            
            case "1":
                mu.manageProduct();
                break;
        }
    }
}
