class student{
    static final String clg_name="hindusthan college of engineering and technology";
     static int totalStudent=0;
    String name;
    int rollno;
student(String name,int rollno){
    this.name=name;
    this.rollno=rollno;
    totalStudent++;
}
static void display(){
    System.out.println("total student in the college is:"+totalStudent);
    System.out.println("college name is:"+clg_name);
}
}
