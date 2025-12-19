import java.util.Scanner;

public class circularTest {

    public static void main (String[] args) {
        Scanner scnr = new Scanner(System.in);

        System.out.println("Enter integers for circularly linked list , enter 0 to end");

        CLinkedList ctest = new CLinkedList();

        int c=scnr.nextInt();

        while(c != 0){
            ctest.CAddTail(c);
            c=scnr.nextInt();
        }

        System.out.println("Verify list: ");
        ctest.printCLinkedList();

        System.out.println("Enter integer n to search for in list; enter integer x to indicate position to insert if not found");
        int cn= scnr.nextInt();
        int cx = scnr.nextInt();

        if(cx <0){
            while (cx < 0){
                System.out.println("Invalid input for x. Please enter positive integer");
                cx = scnr.nextInt();
            }
        }

        ctest.searchForAdd(cn, cx);
        ctest.printCLinkedList();

        System.out.println("Enter integer y to search for in list and delete if found");
        int y=scnr.nextInt();
        ctest.searchForDel(y);
        ctest.printCLinkedList();
        scnr.close();
    
    
}
}