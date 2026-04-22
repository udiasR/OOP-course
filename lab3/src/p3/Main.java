package p3;

public class Main {
    public static void main(String[] args) {
        MyCollection<String> collection = new MyArrayCollection<>();

        collection.add("Apple");
        collection.add("Banana");
        collection.add("Cherry");
        collection.add("Apple"); // duplicate allowed

        System.out.println("Collection size: " + collection.size()); // 4
        System.out.println("Contains 'Banana'? " + collection.contains("Banana")); // true

        collection.remove("Apple");
        System.out.println("After removing 'Apple', size: " + collection.size()); // 3

        System.out.println("Elements in collection:");
        for (Object elem : collection.toArray()) {
            System.out.println(elem);
        }

        collection.clear();
        System.out.println("After clearing, is empty? " + collection.isEmpty()); // true
    }
}