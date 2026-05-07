class ConsumerP extends Thread{
	
	CompanyP c;

	ConsumerP(CompanyP c){
		this.c = c;
	}
	public void run(){

         int i = 1;
       while(true){
       	this.c.consume_item();
       	try{Thread.sleep(2000);}catch(Exception e){}
       	i++;
       }
	}
}