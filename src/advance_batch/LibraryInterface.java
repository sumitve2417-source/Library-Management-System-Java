package advance_batch;

public interface LibraryInterface{
	
	 void issueBook(int studentId, int bookId);
	    void returnBook(int studentId, int bookId);
  void renewBook(int studentId, int bookId);
	    void showAccount(int studentId);

}
