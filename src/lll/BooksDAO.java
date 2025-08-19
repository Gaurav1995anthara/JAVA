package lll;

import java.util.ArrayList;
import java.util.List;

public class BooksDAO {
	
	public List<Books> getBooks() {
		
		List<Books> books = new ArrayList<Books>();
		books.add(new Books(10,"gv",2000));
		books.add(new Books(30,"sv",3000));
		books.add(new Books(20,"lv",100));
		return books;
		
	}

}
