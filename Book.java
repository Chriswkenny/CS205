package edu.monmouth.library;

public class Book implements LibraryItem{
	private String title;
	private String author;
	private int pages;
	private StatusType status;
	
	public Book(String title, String author, int pages, StatusType status) throws BookException{
		setTitle(title);
		setAuthor(author);
		setPages(pages);
		setStatus(status);
	}
	
	public String getAuthor() {
		return author;
	}
	
	private void setAuthor(String author) throws BookException {
		if(author == null || author.length() < BookConstants.MIN_AUTHOR){
			throw new BookException("Error: Title cannot be empty");
		}
		this.author = author;
	}
	
	public String getTitle() {
		return title;
	}
	
	private void setTitle(String title) throws BookException{
		if(title == null || title.length() < BookConstants.MIN_TITLE) {
			throw new BookException("Error: Author name cannot be empty");
		}
		this.title = title;
	}
	
	public int getPages() {
		return pages;
	}
	
	private void setPages(int pages) throws BookException{
		if(pages < BookConstants.MIN_PAGES) {
			throw new BookException("Error: Amount of Pages cannot be less than 1");
		}
		this.pages = pages;
	}
	
	public StatusType getStatus() {
		return status;
	}
	
	private void setStatus(StatusType status){
		this.status = status;
	}
	@Override
	public boolean isAvailable() {
		return status == StatusType.ONSHELF;
	}
	
	@Override
	public void borrowItem() {
		if(isAvailable()) {
			status = StatusType.BORROWED;
		}
	}
	@Override
	public void returnItem() {
		if(!isAvailable()) {
			status = StatusType.ONSHELF;
		}
	}
	@Override
	public String toString() {
		return "Title: " + title + " Author: " + author + " Pages: " + pages + " Status: " + status;
	}
}
