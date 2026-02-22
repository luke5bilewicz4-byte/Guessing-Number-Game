import java.util.*;
public class FirstProgram {

	public static void main(String[] args) {
		diffSelector d1 = new diffSelector(1);
		Scanner ds = new Scanner(System.in);
		boolean isRight = false;
		boolean hl = false;
		while (hl == true)
		System.out.println("********Number Gussing Game********");
		System.out.println("Easy = 1");
		System.out.println("Medium = 2");
		System.out.println("Hard = 3");
		System.out.println("***********************************");
		
		System.out.print("Pick a difficulty: \n");
		int d = ds.nextInt();
		if (d < 1) {
			d = 1;
		} else if (d > 3) {
			d = 3;
		}
		d1.setDiff(d);
		int rand = d1.randomValue();
		while (isRight == false) {
			System.out.println("Now Pick a number: ");
			System.out.println("");
			Scanner pick = new Scanner(System.in);
			int p = pick.nextInt();
			if (p == rand) {
				isRight = true; 
				System.out.print("Thats Right");
				System.out.println("");
			}  else if (p > rand) {
				System.out.print("Thats to high: ");
				System.out.println("");
			} else if (p < rand) {
				System.out.print("Thats to low: ");
				System.out.println("");
			}
				  
		}

	}
}