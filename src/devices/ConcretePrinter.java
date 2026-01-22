package devices;

public class ConcretePrinter extends Device implements Printer  {
 
	
	
	public ConcretePrinter(int serialNumber) {
		super(serialNumber);
	}

	
	@Override
	public void print(String doc) {
		System.out.println("Printing " + doc);
	}

	@Override
	public void processDoc(String doc) {
		System.out.println("Printer process " + doc);
	}
	
}
