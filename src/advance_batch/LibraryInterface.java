package advance_batch;

public interface LibraryInterface{
    void AddStudent(int id, String name);

    void AddBook(int id, String title);
	 void issueBook(int studentId, int bookId);
	    void returnBook(int studentId, int bookId);
  void renewBook(int studentId, int bookId);
	    void showAccount(int studentId);

}
