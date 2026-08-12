package Thread;

class Test3 extends Thread{
  public void run(){
     System.out.println("Running Thread name is:" +Thread.currentThread().getName());
     System.out.println("Running Thread priority is:" +Thread.currentThread().getPriority());
   }

   public static void main(String args[]){
      Test3 th1 = new Test3();
      Test3 th2 = new Test3();

      th1.setPriority(Thread.MIN_PRIORITY);
      th2.setPriority(Thread.MAX_PRIORITY);

      th1.start();
      th2.start();
   }
}