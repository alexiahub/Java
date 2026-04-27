public class genericClass {
    public static void main(String[] args) {
        System.out.println("================================");
        System.out.println("1. ===Creez un obiect generic===");
        Generic<String> stringGeneric = new Generic<String>("Buna dimi <3");
        System.out.println(stringGeneric.getValue());
        System.out.println("   ===Testez setterul===");
        stringGeneric.setValue("Buna dimineata!");
        System.out.println(stringGeneric.getValue());
        System.out.println("2. ===Apelez functia printTwice===");
        printTwice(stringGeneric.getValue());
        printTwice(stringGeneric.getValue());
    }

    public static <T> void printArray(T[] array) {
        for(T elem : array) {
            System.out.println(elem);
        }

        System.out.println();
    }

    public static <T> void printTwice(T value) {
        System.out.println(value);
        System.out.println(value);
    }

    static class Generic<T> {
        private T value;

        public Generic(T value) {
            this.value = value;
        }

        public T getValue() {
            return this.value;
        }

        public void setValue(T value) {
            this.value = value;
        }
    }
}