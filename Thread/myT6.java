package Thread;

public class myT6 extends Thread{
  String task;
  myT6(String task){
    this.task = task;
   }

   public void run(){
     for(int i=1; i<=5; i++) {
   	System.out.println(task +":"+ i);
        try {
  	   Thread.sleep(1000);
         } catch(Exception e){
	   System.out.println(e);
         }
      }
    }

  public static void main(String args[]) {
    myT6 th1 = new myT6("Show your seat number");
    myT6 th2 = new myT6("Cut the ticket");
    

    Thread t1 = new Thread(th1);
    Thread t2 = new Thread(th2);

    t1.start();
    t2.start();
  }
}