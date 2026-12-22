abstract class Electronics{
    final int dev_id;
    Electronics(int dev_id){
        this.dev_id=dev_id;
    }
    abstract void Switchon();
   void Switchoff(){
    System.out.println("Device switched off");
   }
}
class light extends Electronics{
    light(int dev_id){
        super(dev_id);}

    @Override
    void Switchon(){
        System.out.println("Device id:"+dev_id);
        System.out.println("Light Switched ON");
    }
    }
class fan extends Electronics{
    fan(int dev_id){
        super(dev_id);
    }
    @Override
    void Switchon(){
        System.out.println("Device id:"+dev_id);
        System.out.println("Fan Switched ON");
    }
    }
class AC extends Electronics{
    AC(int dev_id){
        super(dev_id);
    }
    @Override
    void Switchon(){
        System.out.println("Device id:"+dev_id);
        System.out.println("AC Switched ON");
    }
    }

public class abstract7{
    public static void main(String[] args) {
        Electronics e1=new light(101);
        Electronics e2=new fan(102);
        Electronics e3=new light(103);
        e1.Switchon();
        e1.Switchoff();
        e2.Switchon();
        e2.Switchoff();
        e3.Switchon();
        e3.Switchoff();
        
    }
}