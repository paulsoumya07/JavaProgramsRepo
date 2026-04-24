  /*  class ThreadA extends Thread{
    public void run()
    {
        for(int i=1; i<=5; i++)
        {
            System.out.println("Negetive Numbers: "+ -1*i);
        }
        System.out.println("Exit from Thread A.");
    }
}

   class ThreadB extends Thread{
    public void run()
    {
        for(int i=1; i<=5; i++)
        {
            System.out.println("Numbers that is zero: "+ 0*i);
        }
        System.out.println("Exit from Thread B");
    }
}

    class ThreadC extends Thread{
    public void run()
    {
        for(int i=1; i<=5; i++)
        {
            System.out.println("Positive Numbers: "+ 2*i);
        }
        System.out.println("Exit from Thread C.");
    }
}

public class MyThread {
    public static void main(String[] args) {
        ThreadA a = new ThreadA();
        ThreadB b = new ThreadB();
        ThreadC c = new ThreadC();
        a.start();
        b.start();
        c.start();
        System.out.println("End of all.");
    }
} */

/* class ThreadA implements Runnable{
    public void run()
    {
        for(int i=1; i<=5; i++)
        {
            System.out.println("Negetive Numbers: "+ -1*i);
        }
        System.out.println("Exit from Thread A.");
    }
}

   class ThreadB implements Runnable{
    public void run()
    {
        for(int i=1; i<=5; i++)
        {
            System.out.println("Numbers that is zero: "+ 0*i);
        }
        System.out.println("Exit from Thread B");
    }
}

    class ThreadC implements Runnable{
    public void run()
    {
        for(int i=1; i<=5; i++)
        {
            System.out.println("Positive Numbers: "+ 2*i);
        }
        System.out.println("Exit from Thread C.");
    }
}

public class MyThread {
    public static void main(String[] args) {
        ThreadA a = new ThreadA();
        Thread t1 = new Thread(a);
        ThreadB b = new ThreadB();
        Thread t2 = new Thread(b);
        Thread t3 = new Thread(new ThreadC());
        t1.start();
        t2.start();
        t3.start();
        System.out.println("End of all.");
    }
} */

public class MyThread extends Thread{
    static int x;
    public void run(){
    for(int i=0; i<10000; i++)
    {
        x = x+1;
        x = x-1;
    }
}
    public static void main(String[] args) {
        x = 0;
        MyThread t1 = new MyThread();
        for(int i=0; i<10000; i++)
        {
            t1.start();
            System.out.println(x);
        }
    }
}
