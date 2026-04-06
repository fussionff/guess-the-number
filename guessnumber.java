import java.util.Random;
import java.util.Scanner;

class guessnumber {
    public int users;
    public int computer;
    public int attempt = 0;
     guessnumber() {
        Random comp = new Random();
         computer = comp.nextInt(100);
        // System.out.println("Random number is ="+computer);

    }

     void takeuserinput() {
        Scanner user = new Scanner(System.in);
        System.out.println("Guess a number between 0 to 100 =");
         users = user.nextInt();
        // System.out.println("Your number is =" +users);  
    }
    void check(){
        
    while (users != computer) {
        // if(users==computer){
        // System.out.println("you guess the number");
        // }
        attempt++;
        if(users>computer){
            System.out.println("Close but you choose bigger");
        }    
        else if(users<computer){
            System.out.println("Close but you choose smaller");
        }
        takeuserinput();
    }
    attempt++;
    
    System.out.format(" You guessed the number %d and the attempt taken %d", users,attempt);
    }
    public static void main(String[] args) {
        guessnumber user1 = new guessnumber();
        // user1.guessnumber();
        user1.takeuserinput();
        user1.check();
        

    }
}