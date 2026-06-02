import java.util.Scanner;

public class Board {
	private int rows;
	private int columns;
	private String[][] board;
	private int[] emptySpot;
	
	
	Scanner scanner = new Scanner(System.in);
	public void readRows() {
		rows = scanner.nextInt();	
	}
	
	public void readColumns() {
		columns = scanner.nextInt();	
		emptySpot = new int[columns];
	}

	public int getRows() {
		return rows;
	}

	public void setRows(int rows) {
		this.rows = rows;
	}

	public int getColumns() {
		return columns;
	}

	public void setColumns(int columns) {
		this.columns = columns;
	}
	
	public void initializeBoard() {
		board = new String[rows][columns];
		for (int i=0;i<rows;i++){
			for(int j=0;j<columns;j++) {
				board[i][j]="-";
			}
		}
	}
	
	public void printBoard() {
		for (int i=0;i<rows;i++){
			System.out.print("|");
			for(int j=0;j<columns;j++) {
				System.out.print("  " + board[i][j]);
			}
			System.out.println("  |");
		}
		for(int i=0;i<columns*3+4;i++) {
			System.out.print("-");
		if(i==columns*3+4 - 1)
			System.out.println();
		}
		
		for(int i=0;i<columns;i++) {
			if(i==0)
				System.out.print("   ");
			if(i>=9)
				System.out.print((i+1) + " ");
			else
			System.out.print((i+1) + "  ");
		}
		System.out.println();
	}
	
	public void initializeEmptySpot() {
		for (int i=0;i<columns;i++)
			emptySpot[i]=rows-1;
	}
	
	public void enterChip(String chip) {
		int column;
		while(true) {
		column = scanner.nextInt();
		if (column<=columns && column>0) {
		if(emptySpot[column-1]>=0) {
			board[emptySpot[column-1]][column-1]=chip;
			emptySpot[column-1]--;
			break;
		}else
			System.out.print("Column Full. Enter a new value: ");
		}else
			System.out.print("Incorrect Value. Try again: ");		
		
		}
	}
	
	public boolean HorrizontalWin(String chip) {
		int counter=0;
		for (int i=0; i<rows;i++) {
			counter=0;
			for (int j=0; j<columns; j++) {
				if(board[i][j].equals(chip)) {
					counter++;
					if (counter==4)
						return true;
				}else
					counter=0;
		}
	}
		return false;
}
	
	public boolean VerticalWin(String chip) {
		int counter=0;
		for (int j=0; j<columns;j++) {
			counter=0;
			for (int i=0; i<rows; i++) {
				if(board[i][j].equals(chip)) {
					counter++;
					if (counter==4)
						return true;
				}else
					counter=0;
		}
	}
		return false;
}
	
	public boolean DiagonalWin(String chip) {
        for (int i = 0; i <= rows - 4; i++) {
            for (int j = 0; j <= columns - 4; j++) {
                if (board[i][j] != "-" && board[i][j] == chip &&
                    board[i + 1][j + 1] == chip &&
                    board[i + 2][j + 2] == chip &&
                    board[i + 3][j + 3] == chip) {
                    return true;
                }
            }
        }

        for (int i = 0; i <= rows - 4; i++) {
            for (int j = 3; j < columns; j++) {
                if (board[i][j] != "-" && board[i][j] == chip &&
                    board[i + 1][j - 1] == chip &&
                    board[i + 2][j - 2] == chip &&
                    board[i + 3][j - 3] == chip) {
                    return true;
                }
            }
        }

        return false;
    }
	
	public boolean isFull() {
		int counter=0;
		for(int i=0;i<rows;i++){
			for(int j=0;j<columns;j++) {
				if(board[i][j].equals("-"))
					counter++;
				if(counter>0) {
					return false;
				}

			}
		}
			return true;
	}
 
}
