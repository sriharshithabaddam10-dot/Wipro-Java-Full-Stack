package wiproprojects;

public class demo1 {

    //1. Positive / Negative / Zero
    static void positiveNegative(String[] args){
        int n=Integer.parseInt(args[0]);
        if(n>0) System.out.println("Positive");
        else if(n<0) System.out.println("Negative");
        else System.out.println("Zero");
    }

    //2. Last digit same
    static void lastDigitSame(String[] args){
        int a=Integer.parseInt(args[0]);
        int b=Integer.parseInt(args[1]);
        System.out.println((a%10)==(b%10));
    }

    //3. Even / Odd
    static void evenOdd(String[] args){
        int n=Integer.parseInt(args[0]);
        if(n%2==0) System.out.println("Even");
        else System.out.println("Odd");
    }

    //4. Print command-line arguments
    static void printArguments(String[] args){
        if(args.length==0) System.out.println("No Values");
        else{
            for(int i=0;i<args.length;i++){
                System.out.print(args[i]);
                if(i!=args.length-1) System.out.print(",");
            }
        }
    }

    //5. Alphabet order
    static void alphabetOrder(){
        char ch1='s',ch2='e';
        if(ch1<ch2) System.out.println(ch1+","+ch2);
        else System.out.println(ch2+","+ch1);
    }

    //6. Alphabet / Digit / Special Character
    static void checkCharacter(String[] args){
        char ch=args[0].charAt(0);
        if((ch>='A'&&ch<='Z')||(ch>='a'&&ch<='z'))
            System.out.println("Alphabet");
        else if(ch>='0'&&ch<='9')
            System.out.println("Digit");
        else
            System.out.println("Special Character");
    }

    //7. Interest calculation
    static void interest(String[] args){
        String gender=args[0];
        int age=Integer.parseInt(args[1]);
        if(gender.equals("Female")){
            if(age>=1&&age<=58) System.out.println("8.2%");
            else if(age<=100) System.out.println("9.2%");
        }else if(gender.equals("Male")){
            if(age>=1&&age<=58) System.out.println("8.4%");
            else if(age<=100) System.out.println("10.5%");
        }
    }

    //8. Change case
    static void changeCase(String[] args){
        char ch=args[0].charAt(0);
        if(ch>='a'&&ch<='z')
            System.out.println(ch+"->"+Character.toUpperCase(ch));
        else if(ch>='A'&&ch<='Z')
            System.out.println(ch+"->"+Character.toLowerCase(ch));
    }

    //9. Color code
    static void colorCode(String[] args){
        char ch=Character.toUpperCase(args[0].charAt(0));
        switch(ch){
            case 'R':System.out.println("Red");break;
            case 'B':System.out.println("Blue");break;
            case 'G':System.out.println("Green");break;
            case 'O':System.out.println("Orange");break;
            case 'Y':System.out.println("Yellow");break;
            case 'W':System.out.println("White");break;
            default:System.out.println("Invalid Code");
        }
    }

    //10. Month name
    static void monthName(String[] args){
        if(args.length==0){
            System.out.println("Please enter the month in numbers");
            return;
        }
        int month=Integer.parseInt(args[0]);
        switch(month){
            case 1:System.out.println("January");break;
            case 2:System.out.println("February");break;
            case 3:System.out.println("March");break;
            case 4:System.out.println("April");break;
            case 5:System.out.println("May");break;
            case 6:System.out.println("June");break;
            case 7:System.out.println("July");break;
            case 8:System.out.println("August");break;
            case 9:System.out.println("September");break;
            case 10:System.out.println("October");break;
            case 11:System.out.println("November");break;
            case 12:System.out.println("December");break;
            default:System.out.println("Invalid month");
        }
    }

    //11. Print 1 to 10
    static void printOneToTen(){
        for(int i=1;i<=10;i++)
            System.out.print(i+"\t");
    }

    //12. Even numbers between 23 and 57
    static void printEven23To57(){
        for(int i=23;i<=57;i++)
            if(i%2==0)
                System.out.println(i);
    }

    //13. Prime check
    static void primeCheck(String[] args){
        int n=Integer.parseInt(args[0]);
        boolean prime=true;
        if(n<=1) prime=false;
        else{
            for(int i=2;i<=Math.sqrt(n);i++){
                if(n%i==0){
                    prime=false;
                    break;
                }
            }
        }
        if(prime) System.out.println("Prime");
        else System.out.println("Not Prime");
    }

    //14. Prime numbers 10 to 99
    static void prime10To99(){
        for(int i=10;i<=99;i++){
            boolean prime=true;
            for(int j=2;j<=Math.sqrt(i);j++){
                if(i%j==0){
                    prime=false;
                    break;
                }
            }
            if(prime) System.out.println(i);
        }
    }

    //15. Sum of digits
    static void sumOfDigits(String[] args){
        int n=Integer.parseInt(args[0]),sum=0;
        while(n>0){
            sum+=n%10;
            n/=10;
        }
        System.out.println(sum);
    }

    //16. Star pattern
    static void starPattern(String[] args){
        if(args.length==0){
            System.out.println("Please enter an integer number");
            return;
        }
        int n=Integer.parseInt(args[0]);
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++)
                System.out.print("* ");
            System.out.println();
        }
    }

    //17. Reverse number
    static void reverseNumber(String[] args){
        int n=Integer.parseInt(args[0]),rev=0;
        while(n>0){
            rev=rev*10+n%10;
            n/=10;
        }
        System.out.println(rev);
    }
}