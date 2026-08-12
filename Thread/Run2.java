package Thread;

class X implements Runnable {
	public void run(){
 	  for(int i=0; i<=5; i++){
	     System.out.println("The thread X is:" +i);	
             System.out.println("The End of the Thread X");	
	  }   
       }
}

class Run2{
   public static void main(String args[]){
	X r = new X();
	Thread t = new Thread(r);
	t.start();

	System.out.println("The End of the Thread");
   }
}