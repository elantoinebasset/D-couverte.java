public class Cat extends Animal {
    Cat(String name, int age){
        super(name, age);
    }

    void speak(){
        System.out.println(name + " dit : Meow !");
    }
    
}
