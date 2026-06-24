public record Book(int serial_number, String title, String author){
	public Book(int serial_number, String title, String author){
		this.serial_number= serial_number;
		this.title= title;
		this.author= author;
	}
}

// NO DB query JDBC? for CRUD(h2)
class BookManage{
	private Vector v_books;

	public responseDto searchTheBook(int serial_number){
		for (var book : v_books){
			if bookserial_number == book.serial_number{
				// @TODO return Dto + book;
			}
		}
	}

	public void init(){
		System.out.println("selecte searching a book(type)");
		Scanner sc= 
	}
}

public record Member(int user_uuid, String nickname){
	public Member(String nickname){
		// @TODO uuid
		this.user_uuid= new UUid::uuid();
		this nickname= nickname;
	}
}

class MemeberManage extends Member{
	// public responseDto registerMember() //h2
 	// public responseDto suspendMember()
}

record Borrowing{
	private Member member;
	private Book book;	
	public int volume; // concurrency

	public void Borrowing(Member member, Book book, int volume){
		this member= member;
		this.book= book;
		this.volume= volume
	}
}

class BorrowingManage extends Borrowing{
	public bool borrowing_checker;

	public BorrowingManage(){
		this.borrowing_checker= false;
	}
	public responseDto borrowingBook(){
		// @TODO super.volume.lock();
		super.volume-= 1;
		// @TODO free from lock
		
		this.borrowing_checker= true;

		// return Dto.responseDto(super.volume); static
	}

	public responseDto returnBook(Book book){
		// @TODO super.volume.lock();
		super.volume += 1;
		// @TODO free from lock

	}
}


class Stringtext{
	public static void printIntroStrings(){
		System.out.println("1.Book Management");
		System.out.println("2.Member Management");
		System.out.println("3.Borrowing Management");
	}
}

class libraryManagement{

	public static void main(String[] args) {
		BookManage book_manage= new BookManage();
		MemeberManage member_manage= new MemeberManage();
		BorrowingManage borrowing_manage= new BorrowingManage();
		Scanner sc= new Scanner(System.in);

		while(true){
			Stringtext.printIntroStrings();
			
			int user_input_number= sc.next();
			switch user_input_number{
				case 1:
					book_manage.init();
					break;
				case 2:
					member_manage.init();
					break;
				case 3:
					borrowing_manage.init();
					break;
			}

			// scanner close
		}
	}
}