public class DLList {
    Dnode head;
    Dnode tail;

    public DLList (){
        head = null;
        tail = null;
    }

    public void DAddHead (int n){
        Dnode dnp = new Dnode(n);
        if (head == null){
            head = dnp;
            tail = dnp;
        }
        else {
            head.prev = dnp;
            dnp.next = head;
            head = dnp;
        }
    }

    public void DAddTail (int n){
        Dnode dnp = new Dnode(n);
        if (tail == null){
            tail = dnp;
            head = dnp;
        }
        else {
            tail.next = dnp;
            dnp.prev = tail;
            tail = dnp;
        }
    }

    public int DRemoveHead(){
        int res = -1;

        if (head == null){
            System.out.println("List is empty, cannot print");
            System.exit(0);
        }
        else if (head==tail){
            res = head.num;
            head = null;
            tail = null;
        }
        else {
            res = head.num;
            head = head.next;
            head.prev = null;
        }

        return res;
        
    }

    public int DRemoveTail(){
        int res = -1;

        if (tail == null){
            System.out.println("List is empty, cannot print");
            System.exit(0);
        }
        else if (head==tail){
            res = tail.num;
            tail = null;
            head = null;
        }
        else {
            res = tail.num;
            tail = tail.prev;
            tail.next = null;
        }

        return res;
    }

    public void printDLList(){
        Dnode curr = head;
        while (curr != null){
            System.out.print(curr.num + " ");
            curr = curr.next;
        }
        System.out.println();
    }

    public int DLength(){
        Dnode len = head;
        int count = 0;
        while(len != null){
            count ++;
            len = len.next;
        }
        return count;
    }

    public void searchForAdd(int n, int x){
        boolean present = false;

        if(head == null){ //list empty case
            System.out.println("List empty. Inserting n at end.");
        }
        else if(head == tail){ //list has only one element case
            if (head.num == n){
                present = true;
                System.out.println("Integer present in list");
            }
        }
        else { //all other cases
            Dnode sf = new Dnode();
                
            sf = head;
            
            while(sf != null){
                if (sf.num == n){ //node is match
                    present = true;
                    System.out.println("Integer present in list");
                    break;
                }
                sf = sf.next;
            }
        }

        if (present == false){
            if (this.DLength() < x){ //inserts at end of list
                this.DAddTail(n);
                System.out.println("Integer inserted after Tail");
            }
            else { //inserts at position x
                if(x == 0){
                    this.DAddHead(n);
                }
                else{
                    Dnode sx = head;
                    Dnode lead = head.next;
                    int cntx = 0;

                    while(cntx < x-1){
                        sx = sx.next;
                        lead = lead.next;
                        cntx ++;
                    }//counts up so that sx stops one node before the position n needs to be inserted at

                    Dnode ins = new Dnode(n);
                    ins.next = lead;
                    sx.next = ins;
                    ins.prev = sx;
                    lead.prev = ins;
                }
                System.out.println("Integer inserted at position x");
            }
        }
    }

    public void searchForDel(int n){
        if (head == null){
            System.out.println("List empty");
        }
        else if(head == tail){
            if(head.num == n){
                this.DRemoveHead();
                System.out.println("Integer found and deleted");
            }
            else{
                System.out.println("Integer not present in list");
            }
        }
        else{
            if(head.num == n){
                head = head.next;
                head.prev = null;
            }
            Dnode sd = head;
            while (sd != null){
                if (sd.num==n){
                    Dnode bef = sd.prev;
                    Dnode af = sd.next;
                    if (bef != null){
                        bef.next = af;
                    }
                    if(af !=null){
                        af.prev = bef;
                    }
                    System.out.println("Integer found and deleted");
                }
                sd = sd.next;
            }
        }
    }
}