package Linked_List;

public class Pallindrome {
        public static class Node{
            int data;
           Node next;

            Node(int data){
                this.data = data;
                this.next = null;
            }
        }
        public static Node head;
        public static Node tail;
        public static int size;

        public void addFirst(int data){

            //step1:create new node
            Node newNode = new Node(data);
            size++;
            //Empty linkedList
            if(head == null){
                head = tail = newNode;
                return;
            }
            //step2:next node poiting to head
            newNode.next = head;

            //step3:head = newNode
            head = newNode;
        }

        public  void printList(){//O(n)
            if(head == null){
                System.out.println("Linked List is empty");
                return;
            }
            Node temp = head;

            while (temp!=null){
                System.out.print(temp.data+"->");
                temp = temp.next;
            }
            System.out.print("null");
            System.out.println();
        }
        public Node getMiddle() {
            Node slow = head;
            Node fast = head;

                while (fast!=null && fast.next!=null){
                    slow = slow.next;//+1
                    fast = fast.next.next;//+2
                }
            return slow;

        }

        public boolean checkPallindrom() {
            if (head == null || head.next == null) {
                return true;
            }
            //step1 - find mid
            Node mid = getMiddle();

            //step2 - reverse 2nd half
            Node prev = null;
            Node curr = mid;
            Node next;

            while (curr != null) {
                next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            Node rt = prev;//head of rt half
            Node lh = head;

            //step3 - check
            while (rt != null) {
                if (rt.data != lh.data) {
                    return false;
                } else {
                    rt = rt.next;
                    lh = lh.next;
                }
            }
            return true;
        }

        public static void main(String[] args) {
            Pallindrome ll = new Pallindrome();
//            ll.addFirst(1);
            ll.addFirst(2);
            ll.addFirst(2);
            ll.addFirst(1);
            ll.printList();
            System.out.println(ll.checkPallindrom());
        }
    }

