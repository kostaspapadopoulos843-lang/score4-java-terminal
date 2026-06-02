
public class Main {

	public static void main(String[] args) {
		System.out.println("This is Score4");
		
		Player p1 = new Player();
		System.out.print("Please enter the name of the 1st player: ");
		p1.readName();
		Player p2 = new Player();
		System.out.print("Please enter the name of the 2nd player: ");
		p2.readName();
		
		while(true) {
		System.out.print(p1.getName()+", please select your chip: ");
		p1.readChip();
		if(p1.getChip().equals("x") || p1.getChip().equals("o"))
		break;
		}
		if(p1.getChip().equals("x"))
			p2.setChip("o");
		else
			p2.setChip("x");
		System.out.println(p2.getName()+", your chip is: " + p2.getChip());
		
		Board board = new Board();
		
		System.out.print("Please enter the number of rows: ");
		while(true) {
		board.readRows();
		if(board.getRows()<4 || board.getRows()>15)
		System.out.print("Incorrect input. Please enter the number of rows: ");
		else
			break;
			
		}
		System.out.print("Please enter the number of columns: ");
		while(true) {
			board.readColumns();
			if(board.getColumns()<4 || board.getColumns()>15)
			System.out.print("Incorrect input. Please enter the number of columns: ");
			else
				break;
				
			}
		
		board.initializeBoard();
		board.printBoard();
		board.initializeEmptySpot();//creates an array for the empty spots in each column in order to enter a chip
		
		p1.selectTurn();
		boolean p1turn=p1.selectTurn();
		
		boolean p1Winner=false;
		boolean p2Winner=false;
		
		while(!board.isFull())
		{
			if(p1turn) {
				System.out.print(p1.getName() + ", your turn. Select column: ");
				board.enterChip(p1.getChip());
				board.printBoard();
				p1turn=!p1turn;
				p1Winner=board.HorrizontalWin(p1.getChip()) || board.VerticalWin(p1.getChip()) || board.DiagonalWin(p1.getChip());
				if(p1Winner) {
					System.out.println("GAME OVER. THE WINNER IS " + p1.getName() );
					break;
				}
					
			}else {
				System.out.print(p2.getName() + ", your turn. Select column: ");
				board.enterChip(p2.getChip());
				board.printBoard();
				p1turn=!p1turn;
				p2Winner=board.HorrizontalWin(p2.getChip()) || board.VerticalWin(p2.getChip()) || board.DiagonalWin(p2.getChip());
				if(p2Winner) {
					System.out.println("GAME OVER. THE WINNER IS " + p2.getName() );
					break;
				}
			}
		}
		
		if (board.isFull() && !p1Winner && !p2Winner)
			System.out.println("GAME OVER. WE HAVE A DRAW");	
			

	}

}
