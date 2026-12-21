abstract class Animal{
    abstract void sound();
}
class dog extends Animal{
    void sound(){
      System.out.println("Dog is barking");
    }
}
public class abstractEx{
    public static void main(String[] args) {
        dog d=new dog();
        d.sound();
    }
}