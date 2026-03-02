package edu.monmouth.library;

public class Journal implements LibraryItem{
	
	private String title;
	private String editor;
	private int volume;
	private StatusType status;

	public Journal(String title, String editor, int volume, StatusType status) throws JournalException{
		setTitle(title);
		setEditor(editor);
		setVolume(volume);
		setStatus(status);
	}
	
	private void setTitle(String title) throws JournalException{
		if(title == null || title.length() < JournalConstants.MIN_TITLE) {
			throw new JournalException("Error: Title cannot be empty");
		}
		this.title = title;
	}
	
	@Override
	public String getTitle() {
		return title;
	}
	
	private void setEditor(String editor) throws JournalException{
		if(editor == null || editor.length() < JournalConstants.MIN_EDITOR) {
			throw new JournalException("Error: Editor name cannot be empty.");
		}
		this.editor = editor;
	}	
	
	public String getEditor() {
		return editor;
	}
	
	private void setVolume(int volume) throws JournalException{
		if(volume < JournalConstants.MIN_VOLUME) {
			throw new JournalException("Error: There must be at least 1 volume");
		}
		this.volume = volume;
	}
	
	public int getVolume() {
		return volume;
	}
	
	private void setStatus(StatusType status) {
		this.status = status;
	}
	
	public StatusType getStatus() {
		return status;
	}
	
	@Override
	public boolean isAvailable() {
		return status == StatusType.ONSHELF;
	}
	@Override
	public void borrowItem() {
		if(isAvailable()){
			status = StatusType.BORROWED;
		}
	}
	@Override
	public void returnItem() {
		status = StatusType.ONSHELF;
		}
	@Override
	public String toString() {
		return "Title: " + title + " Editor: " + editor + " Volumes: " + volume + " Status: " + status;	}
}
