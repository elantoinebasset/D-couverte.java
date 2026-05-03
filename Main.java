///////Le Scanner


// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args){
//         Scanner scanner = new Scanner(System.in);
//         System.out.println("Quel est ton nom");
//         String name = scanner.nextLine();
//         System.out.println("Quel est ton age");
//         int age = scanner.nextInt();
//         System.out.println("Ton nom est " + name + " et tu as " + age + "ans");
//         scanner.close();
//     }
// }



///////Les méthodes
// import java.util.Scanner;

// public class Main {
//     static int multip(int a, int b){
//         return a * b ;
//     }
//     public static void main(String[] args){
//         Scanner scanner = new Scanner(System.in);
//         System.out.println("Quels nombres voulez vous multiplier");
//         int nombres1 = scanner.nextInt();
//         int nombres2 = scanner.nextInt();
//         int nombresTotaux = multip(nombres1, nombres2);
//         System.out.println("Le resultat est " + nombresTotaux);
//         scanner.close();
//     }
// }


///////Les classes
// public class Main {
//     public static void main(String[] args){
//         Animal animal = new Animal("chat", 0);
//         animal.describe();
//     }
// }

/////// l'Heritage
public class Main {
    public static void main(String[] args){
    Cat cat = new Cat("Chose", 4);
    cat.describe();
    cat.speak();
    }
}