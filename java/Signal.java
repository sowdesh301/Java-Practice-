import java.util.Scanner;
class Signal{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the traffic signal(R,Y,G) :");
        String Traffic=sc.nextLine();
        switch(Traffic){
            case 'R':
                System.out.println("stop...");
                break;
            case 'Y':
                System.out.println("Ready...");
                break;
            case 'G':
                System.out.println("Go...");
                break;
            default:
                System.out.println("pleaseEnter the correct signal");
            

        }
        
    }
}