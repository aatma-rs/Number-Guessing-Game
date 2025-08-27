package JavaProject;

import java.util.Scanner;
import java.util.Random;

public class NGG {

    Scanner obj = new Scanner(System.in);
    
    int choice;
    int dif;
    int users;
    int chances;
    int answer;
    int guess;
    int counter;
    int userid;
    String username;
    int score; 
    
    Random rn = new Random();

    public static void main(String[] args) throws Exception {

        NGG ngg = new NGG();
        JDBC access = new JDBC();

        access.count();
        
        ngg.users = access.count;
        System.out.println(ngg.users);
        ngg.AccMenu();
    }

    public void AccMenu() throws Exception{
        System.out.println("\nNumber Guessing Game\n");

        if (users > 0){
            System.out.println("Who's playing? \n");
            JDBC access = new JDBC();
            access.display();
          
            System.out.println("\nWould you like to create a new user instead?");
            System.out.println("Please enter 0 to create new user");
            choice = obj.nextInt();
            
            if(choice != 0){
                access.finduser(choice);
                userid = choice;
                username = access.name;
                score = access.score;
            }
            else
                newuser();

            LevelMenu();
        }
        else{            
            System.out.println("Please enter any key to create new user");
            obj.nextInt();
            newuser();
        } 
    }

    public void newuser(){
        String name;

        JDBC access = new JDBC();

        System.out.println("Enter your name: ");
        name = obj.next();

        try {
            access.add(users+1,name, 0);
        } catch (Exception e) {
            e.printStackTrace();
        }

        userid = users+1;
        username = name;
    }

    public void LevelMenu() throws Exception{
        System.out.println("\nHello " + username);
        System.out.println("Your Score is: " + score);
        System.out.println("\n\nPlease enter your choice of difficulty: \n");
        System.out.println("1. Easy (From 1 to 10) \n2. Medium (From 1 to 50) \n3. Hard (From 1 to 100) ");
        dif = obj.nextInt();
        rules();
        game();
    }

    public void rules() throws Exception {
        if(dif == 1){
            chances = 3;
            answer = 1 + rn.nextInt(10);
        }
        else if(dif == 2){
            chances = 5;
            answer = 1 + rn.nextInt(50);
        }
        else if(dif == 3){
            chances = 10;
            answer = 1 + rn.nextInt(100);
        }
        else{
            System.out.println("Invalid choice. Please try again.\n");
            LevelMenu();
        }
    }

    public void game() throws Exception{
        char YN;

        System.out.println("What's your guess?\n");
        while(chances > 0){
            guess = obj.nextInt();
            if(guess > answer){
                chances--;
                if(chances!= 0)
                    System.out.println("Guess Lower!");
            }
            else if(guess < answer){
                chances--;
                if(chances!= 0)
                    System.out.println("Guess Higher!");
            }
            else{
                System.out.println("Correct! The answer is: " + answer);
                System.out.println("You gained "+10*chances+" more points");
                break;
            }
        }

        if(chances == 0){
            System.out.println("Nice try, but the correct answer is: " + answer);
        }
        else{
            JDBC access = new JDBC();
            access.updatescore(userid, 10*chances);  
            score = score + 10*chances;         
        }

        System.out.println("\nWould you like to play again?(Y/N)");
        YN = obj.next().charAt(0);
        if( YN == 'Y' || YN == 'y'){
            LevelMenu();
        }
        else 
            System.exit(0);
    }
}