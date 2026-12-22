abstract class CloudFile{
    String fileName;
    double storageSize;
    final double maxFileSize=1000;
    CloudFile(String fileName,double storageSize){
        this.fileName=fileName;
        this.storageSize=storageSize;
    }
    abstract void calculateCost();
    void validateFile(){
        if(storageSize<=maxFileSize){
            System.out.println("File validation successful");
        }
        else{
            System.out.println("File size exceeds the limit");
        }
    }
    void displayDetails(){
        System.out.println("File Name: "+fileName);
        System.out.println("Storage Size: "+storageSize+" GB");
    }
}
class ImageFile extends CloudFile{
    ImageFile(String fileName,double storageSize){
        super(fileName,storageSize);
    }
    @Override
    void calculateCost(){
        System.out.println("Storage Cost: "+(storageSize*5));
    }
}
class VideoFile extends CloudFile{
    VideoFile(String fileName,double storageSize){
        super(fileName,storageSize);
    }
    @Override
    void calculateCost(){
        System.out.println("Storage Cost: "+(storageSize*10));
    }
}
class DocumentFile extends CloudFile{
    DocumentFile(String fileName,double storageSize){
        super(fileName,storageSize);
    }
    @Override
    void calculateCost(){
        System.out.println("Storage Cost: "+(storageSize*2));
    }
}
public class abstract9{
    public static void main(String[] args){
        CloudFile f1=new ImageFile("Photo.jpg",10);
        CloudFile f2=new VideoFile("Movie.mp4",20);
        CloudFile f3=new DocumentFile("Notes.pdf",5);
        f1.displayDetails();
        f1.validateFile();
        f1.calculateCost();
        System.out.println();
        f2.displayDetails();
        f2.validateFile();
        f2.calculateCost();
        System.out.println();
        f3.displayDetails();
        f3.validateFile();
        f3.calculateCost();
    }
}
