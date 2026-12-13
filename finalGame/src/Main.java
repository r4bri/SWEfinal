
import javax.swing.SwingUtilities;

public class Main {


	public static void main(String[] args) {
		SwingUtilities.invokeLater(()->{
			GameModel gameModel = new GameModel();
			// create objects canvas + gamemodel
			gameModel.addGameObject(new Type_A_GameObject(0,0));
			gameModel.addGameObject(new Type_B_GameObject(0,0));
			gameModel.addGameObject(new Type_C_GameObject(0,0));
			gameModel.addGameObject(new Type_D_GameObject(0,0));

			Canvas canvas = new Canvas(gameModel);
			
			GameController gameController = new GameController(gameModel, canvas);
			
		});

	}

}
