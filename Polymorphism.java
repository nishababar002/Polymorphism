package Practice;

class Polymorphism {

	void run() {
		System.out.println("It Running.");
	}
	
	static class Me extends Polymorphism{
		
		@Override
		void run() {
			System.out.println("Its running with the Demo class.");
		}
	
	
	public static void main(String[] args) {
		
		Me D = new Me();
	    D.run();
	    
	    Polymorphism p = new Polymorphism();
	    p.run();
		
	}
}
}