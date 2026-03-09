public class DoubleLinkedList {
	static Node head;
	static Node tail;

	public static void main(String args[] ){
		DoubleLinkedList list=new DoubleLinkedList();
		list.insertFirst(2);
		list.insertFirst(4);
		list.insertFirst(7);
		list.insertLast(8);
		list.insertLast(5);
		list.insertLast(1);
		list.insertMiddle(13, 4);
		list.print();
		System.out.println("=================\n# reverse order #\n================= ");
		list.reverse();
	}
	public void insertFirst(int data) {
		Node node=new Node(data);
		if(head==null) {
			head=node;
			tail=node;
			return;
		}
		Node temp=head;
		node.next=temp;
		temp.pre=node;
		head=node;
	}
	public void insertLast( int data) {
		Node node=new Node(data);
		
		if(head==null) {
			head=node;
			tail=node;
			return;
		}
        tail.next = node;
        node.pre = tail;
        tail = node;
	}
	public void insertMiddle(int data,int i) {
		Node node=new Node(data);
		if(head==null) {
			head=node;
			return;
		}
		Node temp=head;
		Node address;
		while(temp.data!=i) {
			temp=temp.next;
		}
		node.pre=temp;
		address=temp.next;
		temp.next=node;
		node.next=address;
		address.pre=node;
	}
	public void print() {
		Node temp=head;
		while(temp!=null) {
			System.out.println(temp.data);
			temp=temp.next;
		}
	}
	public void reverse() {
		Node temp=tail;
		while(temp!=null) {
			System.out.println(temp.data);
			temp=temp.pre;
		}
	}
}
class Node{
	Node next;
	Node pre;
	int data;
	Node(int data){
		this.data=data;
	}
}