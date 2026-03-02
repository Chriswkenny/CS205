package edu.monmouth.library;

public class ListLibraryNode {
	/* add a reference to a LibraryNode named head */
		private LibraryNode head;
		private int size;
		
		public ListLibraryNode() {
			head = null;
		}
		
		public LibraryNode removeFirst(){
			if(head == null) {
				return null;
			}
				LibraryNode temp = head;
				head = head.getNext();
				size--;
				return temp;			
		}
		
		public LibraryNode first() {
			return head;
		}
		
	  	public LibraryNode last() {
	  		if(head == null) {
	  			return null;
	  		}
	  		LibraryNode current = head;
	  		while(current.getNext() != null) {
	  			current = current.getNext();
	  		}
	  		return current;
	  	}
		
		public void insert(LibraryItem element) {
			LibraryNode newNode = new LibraryNode(element);
			newNode.setNext(head);
			head = newNode;
			size++;
		}
		
		public void insertEnd(LibraryItem element) {
			LibraryNode newNode = new LibraryNode(element);
			if(head == null) {
				head = newNode;
			}
			LibraryNode current = head;
			while(current.getNext() != null) {
				current = current.getNext();
			}
			current.setNext(newNode);
			size++;
		}
		public boolean isEmpty() {
			return head == null;
		}
		public int size() {
			return size;
		}
		
		public void clear() {
			head = null;
		}
		
		@Override
	  	public String toString() {
			StringBuilder result = new StringBuilder();
			LibraryNode current = head;
			// iterate thru list-append to result
			while(current != null) {
				result.append(current.getInfo().toString());
				result.append("--> ");
				current = current.getNext();
			}
			return result.toString();
		}
	}


