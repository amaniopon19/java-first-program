public class StudentNamesDirect {
}
public static void main(String[] args) {
    String[] Names = {"John Moss", "Mary Johns", "Mark Woods", "Welbeck Sutcliff", "Nancy Brose"};


    for (int i = 0; i < Names.length; i++) {
        System.out.println((i + 1) + ". " + Names[i]);
    }

   System.out.println("Total students: " + Names.length);
System.out.println("First student: " + Names[0]);
System.out.println("Last student: " + Names[Names.length - 1]);
}