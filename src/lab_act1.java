import java.util.Scanner;

public class lab_act1 {
public static void main(String[] args) {
	Scanner scan= new Scanner(System.in);
	System.out.print("Enter a binary string: ");
	String input = scan.nextLine();
		
	//validates input
	if (!input.matches("[01]*")) {
		System.out.println("Invalid Input. Only binary(0's & 1's) strings allowed");
	}
	//initial state
	int state =0;// q0(start)
		
	//checking each character in the string
	for(char ch : input.toCharArray()) {
		switch(state) {
		case 0: //q0
			if (ch == '0') {
				state = 1; //transition to q1
			} else if (ch == '1') {
				state = 0; //stay in q0
			} break;
		case 1: //q1
			if (ch =='0') {
				state = 1; //stay in q1
			} else if (ch == '1') {
				state = 2; //transition to q2(final)
			} break;
		case 2: //q2
			if (ch == '0') {
				state = 1; // transition back to q1(possible new start for 01)
			} else if (ch == '1') {
				state = 0; //transition back to q0
			} break;
		}
	}
		
	// prints if binary string is accepted or rejected
	if (state == 2) {
		System.out.println("Output: Accepted");
	} else {
		System.out.println("Output: Rejected");
	}
	scan.close();
 }
}
