package lll;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class BookService {

	
  public List<Books> getBooksInSort() {
		
		List<Books>  books = new BooksDAO().getBooks();
	//	Collections.sort(books, new MyComparator());
		Collections.sort(books, (o1, o2) ->  o1.getName().compareTo(o2.getName()));
		return books;
	}
	
	public static void main(String[] args) {
		
		BookService b = new BookService();
		System.out.println(b.getBooksInSort());
	}
	
/*	
	class MyComparator implements Comparator<Books>{

		@Override
		public int compare(Books o1, Books o2) {
			
			return o1.getName().compareTo(o2.getName());
		}
		
	}
	*/
}
