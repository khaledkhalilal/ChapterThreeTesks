package Reference;

public class Book {
    String title="dddd";
    int year;
   Book(String title, int year){
       this.title=title;
       this.year=year;

   }
     public String toString(){
       return "\n"+title +" \n" +year+"\n" ;
    }
}
