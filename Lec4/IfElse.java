package Lec4;

public class IfElse {

	public static void main(String[] args) {
		
		int speed=50;
		if(speed<100) {
			System.out.println("Safe");
		}
		else if(speed>=100 && speed<120 )
		 {
			System.out.println("fine of 500");
		}
		else if(speed>=120 && speed<150) {
			System.out.println("fine of 1000");
		}
		else {
			System.out.println("fine of 2000");
		}

	}

}
