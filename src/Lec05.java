public static void main(String[] args) {

    // User john
    User john = new User("John", 1954, 2, 18);
    john.displayInfo();

    System.out.println("\n");

    // Admin nicolas
    Admin nicolas = new Admin("Nicolas", 1964, 1, 7);
    nicolas.displayInfo();

    System.out.println("\n");

    // Overloaded methods
    nicolas.displayInfo(true);
    System.out.println("\n");
    nicolas.displayInfo(false);
}
