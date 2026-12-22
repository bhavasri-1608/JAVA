abstract class RobotModule{
    final int moduleId;
    RobotModule(int moduleId){
        this.moduleId=moduleId;
    }
    void initialize(){
        System.out.println("Module Initialized");
    }
    abstract void performOperation();
    void displayModuleId(){
        System.out.println("Module ID: "+moduleId);
    }
}
class Navigation extends RobotModule{
    Navigation(int moduleId){
        super(moduleId);
    }
    @Override
    void performOperation(){
        System.out.println("Robot is navigating");
    }
}
class ObjectDetection extends RobotModule{
    ObjectDetection(int moduleId){
        super(moduleId);
    }
    @Override
    void performOperation(){
        System.out.println("Detecting objects");
    }
}
class ObstacleAvoidance extends RobotModule{
    ObstacleAvoidance(int moduleId){
        super(moduleId);
    }
    @Override
    void performOperation(){
        System.out.println("Avoiding obstacles");
    }
}
public class abstract10{
    public static void main(String[] args){
        RobotModule r1=new Navigation(101);
        RobotModule r2=new ObjectDetection(102);
        RobotModule r3=new ObstacleAvoidance(103);
        r1.displayModuleId();
        r1.initialize();
        r1.performOperation();
        System.out.println();
        r2.displayModuleId();
        r2.initialize();
        r2.performOperation();
        System.out.println();
        r3.displayModuleId();
        r3.initialize();
        r3.performOperation();
    }
}
