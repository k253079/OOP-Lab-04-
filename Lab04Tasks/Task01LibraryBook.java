package Lab04Tasks;

import Lab02Tasks.Task01;

public class Task01LibraryBook {
     String title;
     double price;

     Task01LibraryBook(){
         this.title = "Unknown";
         this.price = 0;

     }
     Task01LibraryBook(String title){
         this.title = title;
         this.price = 500;
     }
    Task01LibraryBook(String title,double price){
        this.title = title;
        this.price = price;
    }

    static void main(String[] args) {
        Task01LibraryBook book1 = new Task01LibraryBook();
        Task01LibraryBook book2 = new Task01LibraryBook("Harry potter");
        Task01LibraryBook book3 = new Task01LibraryBook("Atomic habits",6000);


    }
}
