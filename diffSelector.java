import java.util.*;
public class diffSelector {
	 
	//1 = Easy
	
	int d;
	
	public diffSelector (int d) {
		this.d = d;
	}

	public int randomValue() {
		int rand = 0;
		if (this.d == 1) {
			rand = (int)(Math.random() * 10) ;
		} else if (this.d == 2 ) {
			rand = (int)(Math.random() * 50);
		}
		else if (this.d == 3) {
			rand = (int)(Math.random() * 100);
		}
		return rand;
	}
	
	//getter
	public int getDiff() {
		return this.d;
	}

	//setter
	public void setDiff(int diff) {
		this.d = diff;
	}
}
	
	

