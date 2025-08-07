public class Book
{
    // Private: only book class are access it directly (Encapsulation)

    private int id; //unique identify number
    private String name;  //name of book
    private String author; // Writer
    private boolean isIssused; // yeh btat hai ki book issued h y nhi
    public Book (int id,String name,String author)
    {
        this.id=id;
        this.name=name;
        this.author=author;
        this.isIssused=false; // as new book is not issused
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getAuthor(){
        return author;
    }
    public boolean isIssused(){
        return isIssused;
    }
    public void issue()
    {
        isIssused = true;
    }
    public void ReturnBook(){
        isIssused = false;
    }
    public String toString() // it return string
            //Jab tum object ko string me convert karna chaho then we use toString
    {
        return id + " - " +name+ " by " +author+(isIssused ? " [Issued]" : " [Available]");
    }
}
