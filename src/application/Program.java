package application;

import java.util.Locale;

import devices.ComboDevices;
import devices.ConcretePrinter;
import devices.ConcreteScanner;

public class Program {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
	
		ConcretePrinter printer = new ConcretePrinter(1080);
		printer.processDoc("My letter");
		printer.print("My letter");

		ConcreteScanner scanner = new ConcreteScanner(2003);
		scanner.processDoc("My email");
		System.out.println("Scan result " + scanner.scan());
		
		ComboDevices cd = new ComboDevices(2333);
		
		cd.processDoc("My dissertation");
		cd.print("My dissertation");
		System.out.println("Scan result " + cd.scan());

		
	}
}
