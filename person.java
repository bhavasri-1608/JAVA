class person{
    String name;
    void display(){
        System.out.println(name);
    }
}
class student extends person{
    public static void main(String[] args){
        student s = new student();
        s.display();
    }
}