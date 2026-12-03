class  Smart_locker {
    public static void main(String[] args) {
        int locker = 0;
        int READ = 1;
        int WRITE = 2;
        int DELETE = 4;
        locker = locker | READ;
        locker = locker | WRITE;
        System.out.println("Read Permission: " + ((locker & READ) != 0));
        System.out.println("Write Permission: " + ((locker & WRITE) != 0));
        System.out.println("Delete Permission: " + ((locker & DELETE) != 0));
        locker = locker & ~WRITE;
        System.out.println("\nAfter Revoking Write Permission:");
        System.out.println("Read Permission: " + ((locker & READ) != 0));
        System.out.println("Write Permission: " + ((locker & WRITE) != 0));
        System.out.println("Delete Permission: " + ((locker & DELETE) != 0));
    }
}