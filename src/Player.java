import java.util.Scanner;
import java.util.Random;

public class Player {
	private String name;
	private String chip;
	
	Scanner scanner = new Scanner(System.in); 
	Random rand = new Random();
	
	public void readName() {
		name = scanner.nextLine();	
	}
	
	public void readChip() { 
		chip = scanner.next();
	}
	
	public void printInfo() {
		System.out.println("Name: " + name + " Chip: " + chip);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getChip() {
		return chip;
	}

	public void setChip(String chip) {
		this.chip = chip;
	}
	
	public boolean selectTurn() {
		return rand.nextBoolean();
	}
	
}
