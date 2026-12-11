public class Conditional {
    // ! Conditional Statements
    public static void main(String[] args){
        //  ! if statement
        int n = 5;
        int m = 10;
        int l = 15;
        if(n>2)
            System.out.println("Valid");

        // ! if else
        if(n > 5 && m < 20)
            System.out.println("Satisfied");
        else
            System.out.println("Not Satisfied");

        // ! if elseif
        if(n > m){
            System.out.println("n is greater");
        }
        else if(n > l){
            System.out.println("n is greater");
        }
        else if(m > l){
            System.out.println("m is greater");
        }
        else{
            System.out.println("l is greater");
        }
        
        // ! Switch Statement
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Not a valid Day Number");
                break;
        }
    }
    
}
