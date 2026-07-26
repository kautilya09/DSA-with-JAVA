public class First{ //class name should start with capital letter
    /* Name of the main class has to be the same name of the file
    Public keyword makes it accessible from anywhere
    Class keyword signifies it is a class. It is a name group of properties and methods
    First is name of the class*/
    public static void main(String[] args) {// every java program should have a main function
        /*public keyword again makes the function accessibke from outside the class
        Static keyword makes sure that main function can be run without creating the object of class "First" as it is the entry point of the class...
        Void is the return type of the funtion main
        String is a class in java
        String[] args is the array of command line arguments in java*/

        System.out.println("Hello World!");// this is the print statement in java. "System" is a class, out is System class's object, and println is a System's function.
    }
}