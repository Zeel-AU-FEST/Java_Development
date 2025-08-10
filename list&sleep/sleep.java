
class sleep1 implements Runnable
{
    @Override
    public void run() {
        for (int i = 0; i < 3; i++) {
            System.out.println("zeel"+" "+Thread.currentThread().getName());
            System.out.println("manasi"+" "+Thread.currentThread().getName());
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
public class sleep {
    public static void main(String[] args) {
        sleep1 s1 =new sleep1();
        Thread t1=new Thread(s1);
        t1.start();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        for (int i = 0; i < 5; i++) {
            System.out.println("main thread");
        }



    }
}
