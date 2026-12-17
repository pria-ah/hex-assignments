
public class task5 {
    public static void main(String[] args) {

        // String example
        String str = "Hello";
        str.concat(" World");

        System.out.println("String: " + str);

        str = str.concat(" World");
        System.out.println("After reassignment: " + str);

        // StringBuilder example
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");

        System.out.println("StringBuilder: " + sb);

        // StringBuffer example
        StringBuffer sbf = new StringBuffer("Hello");
        sbf.append(" World");

        System.out.println("StringBuffer: " + sbf);

        // Thread-safety example
        StringBuffer sharedBuffer = new StringBuffer();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                sharedBuffer.append("A");
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                sharedBuffer.append("B");
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("StringBuffer length: " + sharedBuffer.length());
    }
}
