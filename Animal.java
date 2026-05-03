public class Animal {
    String name;
    int age;

    Animal(String name, int age){
        this.name = name;
        this.age = age;
    }

    void describe(){
        System.out.println("Je m'appelle " + name + " et j'ai " + age + " ans");
    }
}
