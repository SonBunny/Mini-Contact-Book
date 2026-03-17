import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner sc = new Scanner(System.in);
    static String[] names = new String[5];
    static String[] phones = new String[5];
    public static void main(String[] args) {
        boolean running = true;
        try{
            while(running){
                running = contactMenu(running);

            }
        }catch (Exception e){
            System.out.println(e);
        }


        sc.close();
    }

    public static Boolean contactMenu(Boolean running){
        System.out.println("---------------------------------");
        System.out.println("1) Input Contacts");
        System.out.println("2) Display Contacts");
        System.out.println("3) Search Contacts (by name)");
        System.out.println("---------------------------------");
        System.out.println("Choose: ");
        int choice = sc.nextInt();

            switch (choice){
                case 1 -> inputContacts();
                case 2 -> displayContacts();
                case 3 -> {
                    System.out.println(searchName());

                }
                case 4 -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid Input!");
            }



        return running;
    }

    public static void inputContacts(){


        System.out.println("Insert Name: ");
        String name = sc.next();
        System.out.println("Insert Number: ");
        String number = sc.next();
        boolean duplicate = false;
        for(String n : names){
            try{
                if(n != null){
                    if(n.equalsIgnoreCase(name)){
                        duplicate = true;
                        System.out.println("Duplicate Name Detected, Please change it!");
                        break;

                    }
                }
            }catch (NullPointerException e){
                System.out.println("NullPointerException error");
            }
        }

        if(!duplicate){
            for(int i = 0; i<names.length;i++){
                if(names[i] == null){
                    names[i] = name;
                    phones[i] = number;
                    break;
                }

            }
        }


    }
    public static void displayContacts(){
        for(int i = 0; i < names.length; i++){
            if(names[i] != null){
                System.out.println(names[i] + " - " +phones[i]);
            }else {
                System.out.print("");
            }

        }
    }
    public static String searchName(){
        String searchContact = "";
        System.out.println("Search by name");
        searchContact = sc.next();
        for (int i = 0; i<names.length; i++) {
            if (searchContact.equalsIgnoreCase(names[i])) {
                searchContact = names[i] + " - " + phones[i];
            }else{
                System.out.println("Theres no contact named: " + searchContact);
                break;
            }
        }

        return searchContact;
    }
}