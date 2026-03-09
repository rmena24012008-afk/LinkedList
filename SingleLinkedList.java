public class SingleLinkedList {
	static Node head;
	public static void main(String args[]) {
		SingleLinkedList list=new SingleLinkedList();
		list.insertFirst(2);
		list.insertFirst(4);
		list.insertFirst(7);
		list.insertLast(8);
		list.insertLast(5);
		list.insertLast(1);
		list.insertMiddle(13, 4);
		list.print();
		System.out.println("===============================\n     Reverse linked list\n===============================");
		list.reverse();
		
		
	}
	public void insertFirst(int data) {
		Node node=new Node(data);
		if(head==null) {
			head=node;
			return;
		}
		Node temp=head;
		node.next=temp;
		head=node;
		
	}
	public void insertLast( int data) {
		Node node=new Node(data);
		if(head==null) {
			head=node;
			return;
		}
		Node temp=head;
		while(temp.next!=null) {
			temp=temp.next;
			
		}
		temp.next=node;
		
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
		address=temp.next;
		temp.next=node;
		node.next=address;
	}
	public void reverse() {
		Node temp=head;
		Node next=null;
		Node pre=null;
		while(temp!=null) { 
			next=temp.next;
			temp.next=pre;
			pre=temp;
			temp=next;
		}
		while(pre!=null) {
			System.out.println(pre.data);
			pre=pre.next;
		}
	}
	public void print() {
		Node temp=head;
		while(temp!=null) {
			System.out.println(temp.data);
			temp=temp.next;
		}
	}
}
class Node{
	Node next;
	int data;
	Node(int data){
		this.data=data;
	}
	
}
