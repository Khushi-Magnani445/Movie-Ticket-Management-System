import java.util.*;

class MovieInfo {
    MovieInfo[] movieArray = new MovieInfo[100];
    int numberOfMovies;
    String title, genre, director;
    int time;
    String releaseDate;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public void addMovie(String title, String genre, String director, String releaseDate, int time) {
        if (numberOfMovies < movieArray.length) {

            movieArray[numberOfMovies] = new MovieInfo();
            movieArray[numberOfMovies].setTitle(title);
            movieArray[numberOfMovies].setGenre(genre);
            movieArray[numberOfMovies].setDirector(director);
            movieArray[numberOfMovies].setReleaseDate(releaseDate);
            movieArray[numberOfMovies].setTime(time);

            numberOfMovies++;

            System.out.println("Movie added successfully: " + title);
            movieArray[numberOfMovies - 1].display1(); // Display the details of the added movie

        } else {
            System.out.println("Movie addition failed. Maximum capacity reached.");
        }
    }

    public void removeMovie(String title) {
        int index = findMovieIndex(title);
        if (index != -1) {

            // Shift movies to remove the one at the specified index

            for (int i = index; i < numberOfMovies - 1; i++) {
                movieArray[i] = movieArray[i + 1];
            }
            movieArray[numberOfMovies - 1] = null; // Clear the last element
            numberOfMovies--;
            System.out.println("Movie removed successfully: " + title);

        } else {
            System.out.println("Movie not found: " + title);
        }
    }

    public void updateMovie(String title, String genre, String director, String releaseDate, int time) {
        int index = findMovieIndex(title);

        if (index != -1) {

            MovieInfo movieToUpdate = movieArray[index];
            movieToUpdate.setTitle(title);
            movieToUpdate.setGenre(genre);
            movieToUpdate.setTime(time);
            movieToUpdate.setDirector(director);
            movieToUpdate.setReleaseDate(releaseDate);

            System.out.println("Movie details updated successfully: " + movieToUpdate.getTitle());
            movieToUpdate.display1();

        } else {
            System.out.println("Movie not found: " + title);
        }
    }

    int findMovieIndex(String title) {

        for (int i = 0; i < numberOfMovies; i++) {
            if (movieArray[i].getTitle().equals(title)) {
                return i;
            }
        }
        return -1; // Movie not found
    }

    void display1() {

        System.out.println("Title of the movie = " + getTitle());
        System.out.println("Genre of the movie = " + getGenre());
        System.out.println("Duration of the movie = " + getTime());
        System.out.println("Director of the movie = " + getDirector());
        System.out.println("Date of Realease of movie = " + getReleaseDate());
    }
}

/*--------------------------------------------------------------------------------------------------------------------------------------------------------------------- */

class Reservation {
    String name, Customername, time, date, mo, nameofMovie, typeOfMovie;
    String password;

    int totalNumberOfSeats = 100;
    int count = 0;

    Scanner sc = new Scanner(System.in);

    // Registration Method....
    void register(String name, String password) {
        this.name = name;
        this.password = password;
    }

    // Login Method...
    void login(String inputname, String inputpassword) {
        boolean b = authenticate(inputpassword);
        if (b == true) {
            System.out.println("login Successfully");

        } else {
            System.out.println("password missmatches");
        }
    }

    // Authenticate Password - For password Correction

    public boolean authenticate(String inputpassword) {
        return password.equals(inputpassword);
    }

    // Get Method - For Printing Details Of customer

    void get() {

        System.out.println("name of customer : " + this.Customername);
        System.out.println("mobile number : " + this.mo);
        System.out.println("name of movie : " + this.nameofMovie);
        System.out.println("time selected : " + this.time);
        System.out.println("date selected : " + this.date);
        System.out.println("Movie Language : " + this.typeOfMovie);
        System.out.println("----x----x----x----x----x----x----x----x----");
    }

    // Searches the name of the customer for doing actions

    boolean search(String customername) {
        if (customername.equalsIgnoreCase(this.Customername)) {
            return true;
        } else {
            return false;
        }
    }

    Reservation() {
        // empty constructor is made so that error would not come if there is no
        // requirement of initializing and just to make object
    }

    Reservation(String Customername, String mo, String nameofMovie, String time, String date, String typeOfMovie) {
        // constructor to set and initialize the objects
        this.Customername = Customername;
        this.mo = mo;
        this.nameofMovie = nameofMovie;
        this.time = time;
        this.date = date;
        this.typeOfMovie = typeOfMovie;
    }

    // Displaying reservations - Method

    void displayAllReservations(Reservation[][] reservations) {
        double costOfHindiMovies = 300.0;
        double costOfEnglishMovies = 400.0;
        double totalCost = 0.0;
        System.out.println("-------------- All Reservations : ---------------");

        for (int i = 0; i < reservations.length; i++) {
            if (reservations[i] != null) {
                System.out.println("==> Customer " + (i + 1) + " Reservations:");
                for (int j = 0; j < reservations[i].length; j++) {
                    if (reservations[i][j] != null) {

                        if (reservations[i][j].typeOfMovie.equalsIgnoreCase("Hindi")) {
                            totalCost += costOfHindiMovies;
                        } else if (reservations[i][j].typeOfMovie.equalsIgnoreCase("English")) {
                            totalCost += costOfEnglishMovies;
                        }
                        reservations[i][j].get();
                    }
                }
            }
        }
        System.out.println("Total cost for the reservation ===>> " + totalCost);
    }
}

/*-------------------------------------------------------------------------------------------------------------------------------------------------------------------- */

class Movie2 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int count = 100;

        Reservation[][] reservations = new Reservation[100][];
        System.out.println("Welcome");

        boolean b = true;
        while (b) {

            System.out.println("-------------- Options : -------------");

            System.out.println("1. Movie Information Management");
            System.out.println("2. Booking management");
            System.out.println("3. Register");
            System.out.println("4. View Reports");
            System.out.println("5. Exit");

            System.out.println("enter your choice");
            int n = sc.nextInt();

            switch (n) {

                case 1:

                    // MOVIE INFORMATION MANAGEMENT

                    MovieInfo m = new MovieInfo();
                    boolean o = true;
                    while (o) {

                        System.out.println("Activities : ...");
                        System.out.println("1. => Add movie");
                        System.out.println("2. => Remove movie");
                        System.out.println("3. => Update movie");
                        System.out.println("4. => Exit");
                        System.out.println("enter your choice");
                        int c = sc.nextInt();
                        sc.nextLine();
                        switch (c) {

                            case 1:

                                // add movie

                                System.out.println("enter the title of the movie");
                                String Movietitle = sc.nextLine();

                                System.out.println("enter the genre of movie");
                                String movieGenre = sc.nextLine();

                                System.out.println("enter the director of the movie");
                                String movieDirector = sc.nextLine();

                                System.out.println("enter the date of the release of the movie");
                                String movieDate = sc.nextLine();

                                System.out.println("enter the duration of the movie");
                                int movieTime = sc.nextInt();

                                m.addMovie(Movietitle, movieGenre, movieDirector, movieDate, movieTime);

                                break;

                            case 2:

                                // remove movie

                                System.out.println("enter the name of the movie you want to remove");
                                String RemoveMovie = sc.nextLine();

                                m.removeMovie(RemoveMovie);

                                break;

                            case 3:

                                // update movie

                                System.out.println("enter the title of the movie");
                                String newTitle = sc.nextLine();
                                System.out.println("enter the genre of movie");
                                String newGenre = sc.nextLine();
                                System.out.println("enter the director of the movie");
                                String newDirector = sc.nextLine();
                                System.out.println("enter the date of the release of the movie");
                                String newDate = sc.nextLine();
                                System.out.println("enter the duration of the movie");
                                int newTime = sc.nextInt();

                                m.updateMovie(newTitle, newGenre, newDirector, newDate, newTime);

                                break;

                            case 4:

                                // exit

                                System.out.println("Exiting...");
                                o = false;

                                break;

                            default:

                                // invalid choice

                                System.out.println("invalid choice");

                                break;
                        }

                    }

                    break;

                case 2:

                    // BOOKING MANAGEMENT

                    boolean a = true;
                    while (a) {

                        System.out.println("Activities : ...");
                        System.out.println("1. => Make reservation");
                        System.out.println("2. => Cancel reservation");
                        System.out.println("3. => Genereate tickets");
                        System.out.println("4. => Exit");
                        System.out.println("enter your choice");
                        int e = sc.nextInt();
                        sc.nextLine();

                        switch (e) {

                            case 1:

                                // make reservations

                                System.out.println("Enter the number of customers:");
                                int numCustomers = sc.nextInt();
                                sc.nextLine(); // Consume the newline character

                                for (int i = 0; i < numCustomers; i++) {

                                    System.out.println("Customer " + (i + 1) + ":");
                                    System.out.println("Enter the number of reservations for this customer:");
                                    int numReservations = sc.nextInt();
                                    sc.nextLine(); // Consume the newline character

                                    // Updating the count variable by adding reservations
                                    if (count >= numReservations) {
                                        count -= numReservations;
                                    } else {
                                        System.out.println("Sorry Housefull...");
                                    }

                                    // Making an array for each customer For entering the number of reservations
                                    reservations[i] = new Reservation[numReservations];

                                    // Inner loop for making columns of the number of reservations size
                                    for (int j = 0; j < numReservations; j++) {
                                        System.out.println("Reservation " + (j + 1) + ":");
                                        System.out.println("Enter your name:");
                                        String customerName = sc.nextLine();
                                        System.out.println("Enter your mobile number:");
                                        String mo = sc.nextLine();
                                        System.out.println("Enter the name of the movie:");
                                        String nameofMovie = sc.nextLine();
                                        System.out.println("Enter the time:");
                                        String time = sc.nextLine();
                                        System.out.println("Enter the date:");
                                        String date = sc.nextLine();
                                        System.out.println("Enter the Movie Language");
                                        String movieLang = sc.nextLine();

                                        reservations[i][j] = new Reservation(customerName, mo, nameofMovie, time, date,
                                                movieLang);
                                    }

                                }

                                // Showing all reservations... at that instant only
                                System.out.println("\nAll Reservations:");
                                for (int i = 0; i < numCustomers; i++) {
                                    System.out.println("Customer " + (i + 1) + " Reservations:");
                                    for (int j = 0; j < reservations[i].length; j++) {
                                        reservations[i][j].get();
                                    }
                                }

                                break;

                            case 2:

                                // cancel reservation

                                System.out.println("Enter the name for cancellation process:");
                                String customerNameToCancel = sc.nextLine();

                                // updating count on cancelation Process
                                if (count >= 1) {
                                    count += 1;
                                } else {
                                    System.out.println("Threatre is empty !! no name to cancel");
                                }

                                for (int i = 0; i < reservations.length; i++) {
                                    if (reservations[i] != null) {
                                        for (int j = 0; j < reservations[i].length; j++) {
                                            if (reservations[i][j] != null
                                                    && reservations[i][j].search(customerNameToCancel)) {
                                                reservations[i][j] = null;
                                                System.out.println("Cancellation successful!");
                                                break;
                                            }
                                        }
                                    }
                                }

                                break;

                            case 3:

                                // generate tickets

                                Reservation z = new Reservation();
                                z.displayAllReservations(reservations);

                                break;

                            case 4:

                                // Exiting

                                System.out.println("Exiting");
                                a = false;

                                break;

                            default:

                                // Exit

                                System.out.println("Invalid Choice");

                                break;
                        }
                    }

                    break;

                case 3:

                    // REGISTRATION AND LOGIN PROCESS

                    boolean z = true;
                    Reservation arr[] = new Reservation[100];
                    while (z) {

                        System.out.println("Activities : ...");
                        System.out.println("1. => Register");
                        System.out.println("2. => Login");
                        System.out.println("3. => Exit");
                        System.out.println("enter your choice");
                        int f = sc.nextInt();
                        sc.nextLine();
                        switch (f) {

                            case 1:

                                // register

                                System.out.println("enter your name");
                                String name = sc.nextLine();
                                System.out.println("enter password");
                                String password = sc.nextLine();

                                for (int i = 0; i < arr.length; i++) {
                                    arr[i] = new Reservation();
                                    arr[i].register(name, password);
                                }

                                break;

                            case 2:

                                // login

                                System.out.println("enter your name : ");
                                String nameInput = sc.nextLine();
                                System.out.println("enter the password : ");
                                String passInput = sc.nextLine();
                                for (int i = 0; i < arr.length; i++) {
                                    arr[i].login(nameInput, passInput);
                                    break;
                                }

                                break;

                            case 3:

                                // Exit

                                System.out.println("Exiting...");
                                z = false;

                                break;

                            default:

                                // Invalid choice

                                System.out.println("Invalid choice. Please try again.");

                                break;

                        }
                    }

                    break;

                case 4:

                    // REPORT MAKING

                    boolean l = true;
                    while (l) {

                        System.out.println("Activities...");
                        System.out.println("1. => Movie tickets sold");
                        System.out.println("2. => Seats availability status");
                        System.out.println("3. => Number of booking");
                        System.out.println("4. => Exit");
                        System.out.println("enter your choice");
                        int s = sc.nextInt();
                        switch (s) {

                            case 1:

                                // movie tickets sold

                                System.out.println("Movie tickects sold = " + (100 - count));

                                break;

                            case 2:

                                // seats availability

                                if (count < 100) {
                                    System.out.println("Seats available = " + count);
                                } else {
                                    System.out.println(" Sorry Theatre Housefull...");
                                }

                                break;

                            case 3:

                                // number of booking

                                System.out.println("Bookings done are " + (100 - count));

                                break;

                            case 4:

                                // Exit

                                System.out.println("Exiting...");
                                l = false;

                                break;

                            default:

                                // invalid choice

                                System.out.println("Invalid choice");

                                break;

                        }
                    }

                    break;

                case 5:

                    // EXIT FROM THE WHOLE SYSTEM

                    System.out.println("Thankyou for Your Visit");
                    b = false;

                    break;

                default:

                    // INVALID CHOICE SELECTED FROM 1 TO 6

                    System.out.println("Invalid choice");

                    break;

            }
        }
    }
}
