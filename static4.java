class AppConfig {
    static String appName;
    static String version;
    static int maxUsers;
    static {
        appName = "Student Management System";
        version = "1.0";
        maxUsers = 100;
        System.out.println("Application Configuration Loaded");
    }
    static void displayDetails() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Users: " + maxUsers);
    }
    static boolean checkVersion(String requiredVersion) {
        return version.equals(requiredVersion);
    }
}
public class static4 {
    public static void main(String[] args) {
        AppConfig.displayDetails();
        System.out.println("Version Available: " + AppConfig.checkVersion("1.0"));
    }
}