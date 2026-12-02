import java.util.Scanner;//Call library under package name.

public class Casting {

    public static void main(String[] args) {
        //Create scanner object to get input from keybord.
        Scanner scanner=new Scanner(System.in);
        //Reading book name. 
        System.out.print("Enter book name-->");
        String bookName = scanner.nextLine();
        //Reading book barcode.
        System.out.print("Enter book barcode-->");
        long bookCode = scanner.nextLong();
        //Finding shelf code.
        int shelfCode = (int)(bookCode %1000);
        //Printing to screen with String Concatenation.
        System.out.println("Book Name = "+bookName);
        //Printing to screen with Formatted Printing.
        System.out.printf("Book Code = %d \n",bookCode);
        //Printing to screen with String Concatenation.
        System.out.println("Shelf Code = "+shelfCode);
    
    }
    
}
