public class flag {


    // The most obvious approach is using a shared flag: 
    // if (flag == FOO_TURN) print("foo"); flag = BAR_TURN;
    // PROBLEM1
    // Challenge 1: Ordering Without Races
    // Challenge 2: 
    // while (turn != MY_TURN) { }  // Spinning, burning CPU power loss
    // Challenge 3: Lost Signal
    public static boolean isFoo = true;
        Thread thread1 = new Thread(new Runnable() {        
            @Override
            public void run() {
                for(int i=0; i<10; i++) {
                    while(!isFoo) {

                    }
                    System.out.println("Foo");
                    isFoo = false;
                }
            }
        });
        Thread thread2 = new Thread(new Runnable() {        
            @Override
            public void run() {
                for(int i=0; i<10; i++) {
                    while(isFoo) {

                    }
                    System.out.println("Bar");
                    isFoo = true;
                }
            }
        });
        public void test() {
            thread1.start();
            thread2.start();
        }
}
