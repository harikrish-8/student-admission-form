import java.time.LocalDateTime;
import java.util.Scanner;


public class sys {
    public static void main(String[] args) {
        System.err.println("Welcome to our school");
        System.err.println("These are the requirements for ADMISSION:");
        /*NAME, AGE, SSLC_MRK, TC, ID_NO, PHOTO, PARENT_M_N*/
        Scanner sc = new Scanner (System.in);
        
        System.out.println("Name");
        String name = sc.nextLine();
        

        System.out.println("Roll");
        int roll = sc.nextInt();
        
        
        System.out.println("Mark");
        int mrk = sc.nextInt();
        

        System.out.println("TC");
        boolean tc = sc.nextBoolean();

        System.out.println("ID");
        int id = sc.nextInt();
        

        System.out.println("Photo");
        boolean pic = sc.nextBoolean();

        System.out.println("Parent_Num");
        long pmn = sc.nextLong();

        System.out.println("--------------STUDENT_ADMISSION_FORM_DETAILS----------------");
        LocalDateTime currentDateTime = LocalDateTime.now();
        System.out.println("Current Date/Time: " + currentDateTime);

        System.out.println("Name: "+name);

        System.out.println("Roll_Number: "+roll);

        System.err.println("Mark: "+mrk);

        System.out.println("TC: "+tc);

        System.err.println("ID_Proof: "+id);

        System.out.println("Photo: "+pic);

        System.err.println("Parent_Number: "+pmn);

        System.err.println("--------------------ADMISSION_VERYFIED---------------------");
    }
}
