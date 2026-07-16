package org.example;


import java.util.Scanner ;
public class Main
{
    public static void main(String[] args) {


        Scanner in = new Scanner(System.in);
        // ( count : no. of books will be stored )
        // (B_X : book index in array )
        // (again : to reapat the quesion if input is invalid)
        // (BookCount : to store the no. of books currently in the library )
        int count, choice, B_X = 0 , BookCount = 0 , BookID[] ;
        String BookTitle[], BookDisc[];
        boolean BookIss[], again = true ;

        System.out.println("\t\t\t### Welcome to the Library management system ###\n");

        //check if no. of books is valid
        do{
            System.out.print("Enter the number of books you have : ");
            count = in.nextInt();

            if (count <= 0 ) {
                System.out.println("\n\t\t\t ## Please Enter a valid number ##\n");

            }else{again=false;}
        }while(again);

        // but no. of books in array.length , return (again) to true)
        again=true;
        BookTitle = new String[count];
        BookDisc = new String[count];
        BookID= new int[count];
        BookIss = new boolean[count];

        // use [ do{}while() ] loop to repeat the chioces untill user want to exit
        do {
            // main menu loop
            System.out.println("\n What do you want to do ? \n");
            System.out.println("1. Add a book");
            System.out.println("2. Search for a Book (by Title OR ID )");
            System.out.println("3. Issue a Book ( by ID )");
            System.out.println("4. Return a Book ( by ID ) ");
            System.out.println("5. Delete a Book ( by ID )");
            System.out.println("6. Edit Book details {Title/Description} ( by ID)");
            System.out.println("7. Display all Books");
            System.out.println("8. Exit");
            System.out.print("Enter your choice : ");
            choice = in.nextInt();


            switch (choice) {

                //  Add Book

                case 1: {

                    // check if library is full
                    if (BookCount >= BookTitle.length)
                    {
                        System.out.println("\n\t\t\t ##Library is Full## \n");
                        break ;
                    }
                    // if not full , add book
                    do{
                        System.out.print("\n Enter the Book Title : ");
                        String title = in.next();
                        System.out.print("\n Enter the Book Description : ");
                        String disc = in.next();


                        // check Book title is Entered
                        if (title== null )
                        {
                            System.out.println("\n \t\t\t## YOU Should Enter a Book Title ##\n");
                        }else{
                            again=false;
                            BookTitle[B_X]=title;
                            BookDisc[B_X]=disc;
                            BookID[B_X]= B_X+1 ;
                            B_X++;
                            BookCount++;

                        }
                    }while(again);

                    again=true;
                    System.out.println("\n \t\t\t###### DONE ###### \n");
                    break;
                }


                // search for a book by title or id
                case 2: {
                    if(BookCount==0){System.out.println(" \n \t\t\t ## Library is Empty ##\n"); break ;}


                    // we use do{}while() loop to repeat the question if input is invalid
                    do{
                        System.out.print("\n Choose an option (1. Search by Title),(2. Search by ID) : ");
                        int option = in.nextInt() ;

                        // search by title
                        if(option ==1 ) {
                            System.out.print(" \n Enter the Book Title : ");
                            String  title = in.next();
                            for(int i=0 ; i<BookTitle.length ; i++){

                                if(title.equals(BookTitle[i])) {
                                    System.out.println("\n \t\t\t ## Book Found  ##\n");
                                    System.out.println("\n # Book Title : "+BookTitle[i]+
                                            "\n # BookDescription : "+BookDisc[i]+
                                            "\n # Book ID : "+BookID[i] +
                                            "\n # Available : "+(!BookIss[i])+"\n" );

                                    // (again = false) to not print { book not found }
                                    again=false;
                                    // break to leave for() loop
                                    break ;
                                }
                            }

                            if(again){ System.out.println("\n\t\t\t ## Book not found ! ## \n"); break ; }
                            // break to leave do{}while() loop
                            break ;


                            // search by ID
                        } else if(option ==2){
                            System.out.print(" \n Enter the Book ID : ");
                            int  S_id = in.nextInt();
                            for(int i=0 ; i<BookTitle.length ; i++){

                                // to check if book is exist
                                if(S_id == BookID[i]){
                                    System.out.println("\n \t\t\t ## Book Found ## \n");
                                    System.out.println("\n# Book Title : "+BookTitle[i]+
                                            "\n# BookDescription : "+BookDisc[i]+
                                            "\n# Book ID : "+BookID[i]+
                                            "\n# Available :"+(!BookIss[i])+"\n");
                                    again=false;
                                    break ;
                                }
                            }
                            if(again){ System.out.println("\n\t\t\t ## Book not found ! ##\n"); break ; }
                            break ;

                        }else{System.out.println("\n \t\t\t ## Please Enter a valid option ##\n");}

                    }while(again);

                    again=true;
                    break;
                }


                // Issue a book
                case 3: {
                    System.out.print("\n Enter the book ID : ");
                    int IssuID = in.nextInt();

                    for(int i=0 ; i<BookTitle.length ; i++){
                        if(IssuID==BookID[i]){
                            if(BookIss[i]){
                                System.out.println("\n\t\t\t ## Book is already issued ##\n");
                                again=false ;
                                break ;

                            }else{ BookIss[i]=true; System.out.println("\n\t\t\t ### DONE ###\n");
                                again=false ;
                                break ; }
                        }
                    }
                    if(again){System.out.println("\n\t\t\t ### Invalid ID ###\n");}
                    again=true;
                    break;
                }


                // TO Return a book
                case 4: {
                    System.out.print("\n Enter the book ID : ");
                    int ReturnID = in.nextInt();
                    for(int i=0 ; i<BookTitle.length ; i++){
                        if(ReturnID==BookID[i]){
                            if(BookIss[i]){ BookIss[i]=false ;
                                System.out.println(" \n\t\t\t ## Book Returned ##\n") ;
                                again=false;


                            }else { System.out.println("\n\t\t\t### the Book is not issued ###\n");

                                again=false;   }

                            break   ;
                        }

                    }
                    if(again){ System.out.println("\n\t\t\t ### Invalid ID ###\n"); }

                    again=true;
                    break;
                }


                // to delete a book
                case 5: {
                    System.out.print("\n Enter the book ID : ");
                    int DelID = in.nextInt();
                    for(int i=0 ; i<BookTitle.length ; i++){
                        if(DelID==BookID[i]){ BookTitle[i]=null ;
                            BookID[i]=0 ;
                            BookDisc[i]=null ;
                            BookIss[i]=false ;

                            //to shift the Books to the left
                            for(int j=i ; j<(BookTitle.length-1) ; j++){
                                BookTitle[j]=BookTitle[j+1];
                                BookID[j]=(BookID[j+1]-1);
                                BookDisc[j]=BookDisc[j+1];
                                BookIss[j]=BookIss[j+1];
                            }

                            // to make last book empty
                            BookTitle[BookTitle.length-1]=null;
                            BookID[BookID.length-1]=0;
                            BookDisc[BookDisc.length-1]=null;
                            BookIss[BookIss.length-1]=false;

                            System.out.println("\n\t\t\t ## DONE ## \n");
                            again=false;

                            B_X-- ;
                            BookCount--;
                            break ;
                        }
                    }

                    if(again){System.out.println("\n ### Invalid ID ! ### \n");}

                    again=true;
                    break;
                }


                // to Edit Book details {Title/Description}
                case 6: {

                    do{
                        System.out.print("You want to Edit the ( 1.Title ) OR ( 2.Description ) ? :");
                        int Edit = in.nextInt();

                        // Edit Title
                        if(Edit==1){
                            System.out.print("Enter the Book ID : ");
                            int editID = in.nextInt();
                            for(int i=0 ; i<BookTitle.length ; i++){
                                if(editID==BookID[i]){ System.out.print("Enter the new Title : ");
                                    BookTitle[i]=in.next() ;
                                    System.out.println("\n\t\t\t #### DONE #### \n");
                                    again=false ;
                                    break ;
                                }
                            }
                            if(again){ System.out.println("\n\t\t\t ### Invalid ID ! ### \n");}

                            again=false ;

                            // Edit Description
                        }else if(Edit==2){
                            System.out.print("Enter the Book ID : ");
                            int editID = in.nextInt();
                            for(int i=0 ; i<BookTitle.length ; i++){
                                if(editID==BookID[i]){ System.out.println("Enter the new Description : ");
                                    BookDisc[i]=in.next() ;
                                    System.out.println("\n\t\t\t #### DONE #### \n");
                                    again=false;
                                    break ;
                                }
                            }
                            if(again){System.out.println("\n\t\t\t ### Invalid ID ! ###\n");}

                            again=false ;

                            // reapet loop if user enter a wronge choice
                        }else{System.out.println(" \n\t\t\t ## Please Enter a valid option ##\n"); }
                    }while(again);

                    again=true;
                    break;
                }

                // Display ALL Books
                case 7: {
                    for(int i=0 ; i<BookTitle.length ; i++){

                        //to not print empty books
                        if(BookTitle[i]== null){continue;}

                        System.out.println("\n\t\t# BOOK "+(i+1)+" : "+BookTitle[i]+"\t"+
                                "discription : "+BookDisc[i]+"\t"+"ID : "+BookID[i]+"\t\t Available : "+(!BookIss[i]) );
                    }

                    break ;
                }


                // Exit the program
                case 8: {

                    again = false;

                    break;
                }
                // Invalid choice
                default:
                    System.out.println("\n\t\t\t #### Please Enter a valid choice ####\n");

            }

        } while (again);

    }

}





























