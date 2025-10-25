public class Book {
    private String title;
    private String author;
    private int pageNumber;
    private boolean isPublished;

    public Book(String title, String author, int pageNumber, boolean isPublished){
        this.title = title;
        this.author = author;
        this.pageNumber = pageNumber;
        this.isPublished = isPublished;;

    }
    public void showtheBookInfo(){
        System.out.println("The book's title is: "+title);
        System.out.println("The book's author is: "+author);
        System.out.println("The book's page number is: "+pageNumber);
        System.out.println("The book is published : "+isPublished);

    }

}
