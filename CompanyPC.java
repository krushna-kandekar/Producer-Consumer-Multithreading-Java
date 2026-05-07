class CompanyPC{
	
	public static void main(String[] args) {
		
		CompanyP comp = new CompanyP();
		ProducerP p = new ProducerP(comp);
		ConsumerP c = new ConsumerP(comp);
		p.start();
		c.start();
	}
}