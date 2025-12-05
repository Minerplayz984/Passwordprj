import java.util.*;

public class Program 
{
    static int score=0;
    public static void clearScreen() 
    {
    System.out.print("\033[H\033[2J");
    System.out.flush();
    }
    public static void pressAnyKey()
    {
    System.out.println("Press any key to continue...");
    try 
    {
        System.in.read();
    } 
    catch (Exception e)   
    {}
    }
    public static boolean checkIfUpper(String str)
    {
        String caps = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        for(int i=0;i<str.length();i++)
            {
                for(int j=0;j<caps.length();j++)
                    {
                        if(str.charAt(i) == caps.charAt(j))
                            return true;
                    }
            }
        return false;
    }
    public static boolean checkIfLower(String str)
    {
        String lower = "abcdefghijklmnopqrstuvwxyz";        
        for(int i=0;i<str.length();i++)
            {
                for(int j=0;j<lower.length();j++)
                    {
                        if(str.charAt(i) == lower.charAt(j))
                            return true;
                    }
            }
        return false;
    }
    public static boolean checkIfNumber(String str)
    {
        String num = "0123456789";        
        for(int i=0;i<str.length();i++)
            {
                for(int j=0;j<num.length();j++)
                    {
                        if(str.charAt(i) == num.charAt(j))
                            return true;
                    }
            }
        return false;
    }
    public static boolean checkIfSymbol(String str)
    {
        String symbol = "`~!@#$%^&*()_+{}|[]:\"'<>?,./-=";      
        for(int i=0;i<str.length();i++)
            {
                for(int j=0;j<symbol.length();j++)
                    {
                        if(str.charAt(i) == symbol.charAt(j))
                            return true;
                    }
            }
        return false;
    }
    public static void checkPasswordStrength(String pass)
    {
        int length = pass.length();
        if(length >=8)
            score++;
        if(checkIfUpper(pass))
            score++;
        if(checkIfLower(pass))
            score++;
        if(checkIfNumber(pass))
            score++;
        if(checkIfSymbol(pass))
            score++;
        switch(score)
        {
            case 1:
                System.out.println("Password strength: "+score+"/5\n(Extremely weak strength)");
                break;
            case 2:
                System.out.println("Password strength: "+score+"/5\n(Weak strength)");
                break;
            case 3:
                System.out.println("Password strength: "+score+"/5\n(Average strength)");
                break;
            case 4:
                System.out.println("Password strength: "+score+"/5\n(Strong strength)");
                break;
            case 5:
                System.out.println("Password strength: "+score+"/5\n(Extremely strong strength)");
                break;
        }
        score=0;
        pressAnyKey();
    }
    public static void generatePass(int length)
    {
        Random rng = new Random();
        String pass = "";
        String set = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789`~!@#$%^&*()_+{}|[]:\"'<>?,./-=";
        for(int i=0;i<length;i++)
            {
                pass += set.charAt(rng.nextInt(set.length()));
            }
        System.out.println("Randomly generated password:"+pass);
        pressAnyKey();
    }
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        while(true)
        {
            clearScreen();
            System.out.print("1-Check password strength\n2-Generate a random password\n3-Exit\n\nChoose: ");
            int choice = in.nextInt();
            switch(choice)
            {
            case 1:
                clearScreen();
                System.out.print("Enter password: ");
                String pas = in.nextLine();
                String pass = in.nextLine();
                if(pass.length() <8)
                {
                    clearScreen();
                    System.out.println("You must enter a password equal to or larger than 8 !!\n");
                    pressAnyKey();
                    Program.main(args);
                }
                checkPasswordStrength(pass);
                break;
            case 2:
                clearScreen();
                System.out.print("Enter your desired password length: ");
                int length = in.nextInt();
                generatePass(length);
                break;
            case 3:
                System.exit(0);
            }
        }
    }
}