package edu.monmouth.library;

public class LibraryNode {

	  /* add a reference to a LibraryItem and a reference to a LibraryNode */
		LibraryItem item;
		LibraryNode next;
	
	  public LibraryNode(LibraryItem info) {
		  item = info;
		  next = null;
	  }
	  public void setInfo(LibraryItem info) {
		  item = info;
	  }
	  public LibraryItem getInfo() {
		  return item;
	  }
	  public void setNext(LibraryNode link) {
		  next = link;
	  }
	  public LibraryNode getNext() {
		  return next;
	  }
	  @Override 
	  public String toString() {
		  return item.toString();
	  }

	
	
	
}
