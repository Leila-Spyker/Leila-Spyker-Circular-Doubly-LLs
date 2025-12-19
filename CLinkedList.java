public class CLinkedList {
    node Head = null;
    node Tail = null;

    public void CAddTail (int n){
        node np = new node(n);

        if (Head==null){
            Head = np;
            Tail = np;
            np.next = Head;
        }
        else{
            Tail.next = np;
            np.next=Head;
            Tail = np;
        }
    }

    public void CAddHead (int n){
        node np = new node(n);

        if (Head==null){
            Head = np;
            Tail = np;
            np.next = Head;
        }
        else{
            np.next=Head;
            Head=np;
            Tail.next = Head;
        }

    }

    public int CRemoveTail(){
        int Res = -1;

        if (Tail == null){
            System.out.println("List is empty, cannot remove");
            System.exit(0);
        }
        else if (Head == Tail){
            Res = Tail.num;
            Head = null;
            Tail = null;
        }
        else {
            Res = Tail.num;
            node np = new node();
            np = Head;
            while (np.next != Tail){
                np = np.next;
            }
            Tail = np;
            Tail.next = Head;
        }

        return Res;
    }

    public int CRemoveHead (){
        int Res = -1;

        if (Head==null){
            System.out.println("List is empty, cannot remove");
            System.exit(0);
        }
        else if (Head==Tail){
            Res = Head.num;
            Head = null;
            Tail =null;
        }
        else{
            Res = Head.num;
            Head = Head.next;
            Tail.next = Head;
        }

        return Res;
    }

    public void printCLinkedList(){
        if (Head == null){
            System.out.println("List is empty");
        }
        else if(Head == Tail){
            System.out.println(Head.num);
        }
        else{
            int length = this.CLength();
            int i;
            node np = new node();
            np = Head;
            for (i=0;i<length; i++){
                System.out.print(np.num + " ");
                np = np.next;
            }
            System.out.println();
        }
    }

    public int CLength (){
        int count = 0;

        if (Head == null){
            return 0;
        }
        else if (Head==Tail){
            count = 1;
        }
        else {
            node curr = new node();
            curr = Head;
            count ++;
            curr = Head.next;
            while (curr != Head){
                count ++;
                curr = curr.next;
            }
        }

        return count;
    }

    public void searchForAdd (int n, int x){
        boolean present = false;

        if(Head == null){ //list empty case
            System.out.println("List empty. Inserting n at end.");
        }
        else if(Head == Tail){ //list has only one element case
            if (Head.num == n){
                present = true;
                System.out.println("Integer present in list");
            }
        }
        else { //all other cases
            if (Head.num == n){ //head is int
                present = true;
                System.out.println("Integer present in list");
            }
            else { //search other nodes for match
                node sf = new node();
                
                sf = Head.next;
            
                while(sf != Head){
                    if (sf.num == n){ //node is match
                        present = true;
                        System.out.println("Integer present in list");
                        break; //is this a problem?
                    }
                    sf = sf.next;
                }
            }

        }

        if (present == false){
            if (this.CLength() < x){ //inserts at end of list
                this.CAddTail(n);
                System.out.println("Integer inserted after Tail");
            }
            else if (x == 0){
                this.CAddHead(n);
                System.out.println("Integer inserted at head");
            }
            else { //inserts at position x
                int count = 0;
                node iter = new node(n);
                node follow = new node();
                node lead = new node();
                follow = Tail;
                lead = Head.next;
                while(count != x){
                    lead =lead.next;
                    follow = follow.next;
                    count++;
                }
                follow.next = iter;
                iter.next = lead;

                System.out.println("Integer inserted at position x");
            }
        }
    }

    public void searchForDel (int n){
        if (Head == null){
            System.out.println("List is empty");
            return;
        }
        else if(Head==Tail){
            if (Head.num == n){
                this.CRemoveHead();
                System.out.println("Integer located and deleted");
            }
            else{
                System.out.println("Integer not present in list");
            }
        }
        else{
            if (Head.num == n){
                node newhead = Head.next;
                this.CRemoveHead();
                Head = newhead;
                Tail.next = Head;
                System.out.println("Integer located and deleted");
            }
            else {
                node sf = new node();
                node follow = new node();
                sf = Head.next;
                follow = Head;
            
                while(sf != Head){
                    if (sf.num == n){
                        if(sf ==Tail){
                            Tail = follow;
                        }

                        follow.next = sf.next;
                        System.out.println("Integer located and removed");
                    }
                    sf = sf.next;
                    follow = follow.next;
                }
            }
        }
    }
        
}
    

