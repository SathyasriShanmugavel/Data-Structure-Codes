
import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class CircularLinkedList {
    static Node head = null;

    static void insert(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            newNode.next = head; // points to itself
        } 
        else {
            Node temp = head;//1000

            while (temp.next != head) {//1000!=1000
                temp = temp.next;
            }

            temp.next = newNode;
            newNode.next = head;
        }
    }

    static void display() {
        if (head == null) {
            return;
        }

        Node temp = head;//1000

        do {
            System.out.print(temp.data + " ");//10 20 
            temp = temp.next;//1000
        } while (temp != head);//1000!=1000
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();//2

        for (int i = 0; i < n; i++) {//2<2
            int data = sc.nextInt();//20

            if (data > 0) {//20>0
                insert(data);
            }
        }

        display();
    }
}