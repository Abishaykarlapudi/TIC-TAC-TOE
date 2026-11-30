import java.util.Scanner;

public class Game {

	static String[][] box = new String[3][3];
	static String player = "X";
	static boolean flag = true;
	static int row = 0;
	static int col = 0;
	static Scanner sc= new Scanner(System.in);
	
	public static void main(String[] args) {
		
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				box[i][j]=" ";
			}
		}
		
		
		
		while(flag) {
			printBox();
			System.out.println(player + "'s turn to choose ");
			System.out.println("Enter the row number (1 to 3) :");
			row=sc.nextInt()-1;
			System.out.println("Enter the column number (1 to 3) :");
			col=sc.nextInt()-1;
			
			if(box[row][col]!=" ") {
				System.out.println("The place is already full...");
				continue;
			}
			box[row][col]=player;
			if(checkWinner()) {
				System.out.println(player + " is the winner....");
				printBox();
				flag=false;
			}
			if(!checkSpace()) {
				System.out.println("There is no space so the game is draw");
				flag=false;
				break;
			}
			if(player=="X") {
				player="O";
			}else {
				player="X";
			}
		}
		
	}

	private static boolean checkSpace() {
		
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				if(box[i][j]==" ") {
					return true;
				}
			}
		}
		
		return false;
	}

	private static Boolean checkWinner() {
		
		for(int i=0;i<3;i++) {
			if(box[i][0]==player && box[i][1]==player && box[i][2]==player) {
				return true;
			}else if(box[0][i]==player && box[1][i]==player && box[2][i]==player) {
				return true;
			}
		}
		if(box[0][0]==player && box[1][1]==player && box[2][2]==player) {
			return true;
		}else if(box[0][2]==player && box[1][1]==player && box[2][0]==player) {
			return true;
		}
		return false;
	}

	private static void printBox() {
		System.out.println("-------------");
		for(int i=0;i<3;i++) {
			System.out.print("|");
			for(int j=0;j<3;j++) {
				System.out.print(" "+box[i][j]+" |");
			}
			System.out.println("\n-------------");
		}
		
	}

}
