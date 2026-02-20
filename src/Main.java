import java.util.Scanner;
public class Main {

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("WELCOME TO QUIZE COMPITION GAME <HELLO BUDDY>");

        user u=new user();
        questions q=new questions();
        Admin a=new Admin();


        while(true){
        System.out.println("I need Conformation.\n Who are you?");
        System.out.println("Press\n1:User\n2:Admin\n3:exit\n");
        int n=sc.nextInt();
        switch (n) {
            case 1:u.register();
                break;
            case 2:a.register();
            break;
            case 3:System.out.println("Thank you for Vising Quize compition Portal.");
            System.exit(0);
            break;
            default:
                System.out.println("Invalid Input!");
                break;
        }
    }

    }
    
}
