package TripillarAssignment2;
class GarbageCollectionDemo {

    public void finalize() {
        System.out.println("Garbage Collector called");
    }

    public static void main(String[] args) {

        GarbageCollectionDemo obj1 = new GarbageCollectionDemo();
        GarbageCollectionDemo obj2 = new GarbageCollectionDemo();

        obj1 = null;
        obj2 = null;

        System.gc();   // Requesting JVM to run Garbage Collector
    }
}
