import java.util.Scanner;

public class doubleTest {
    public static void main(String[] args){
        Scanner scnr = new Scanner(System.in);

        System.out.println("Enter integers for doubly linked list; enter 0 to end");

        DLList dtest = new DLList();

        int d = scnr.nextInt();

        while (d!=0){
            dtest.DAddTail(d);
            d = scnr.nextInt();
        }

        System.out.println("Verify list:");
        dtest.printDLList();

        System.out.println("Enter integer n to search for in list; enter integer x to indicate position to insert if not found");
        int dn = scnr.nextInt();
        int dx = scnr.nextInt();

        if(dx < 0){
            while(dx<0){
                System.out.println("Invalid input for x. Please input a positive integer");
                dx = scnr.nextInt();
            }
        }

        dtest.searchForAdd(dn, dx);
        dtest.printDLList();

        System.out.println("Enter integer y to search for in list and delete if found");
        int dy = scnr.nextInt();
        dtest.searchForDel(dy);
        dtest.printDLList();

        scnr.close();

    }

}
