import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.Timer;

public class GameController implements ActionListener, KeyListener{
	// must access canvas, gamemodel, 
	private Canvas canvas;
	private GameModel gameModel;
	private Timer gameLoopTimer;

	public GameController(GameModel gameModel, Canvas canvas) {
		this.gameModel = gameModel;
		this.canvas = canvas;
		// TASK 3: CONSTRUCT A TIMER FOR GAME LOOP
		gameLoopTimer = new Timer(25, this);
		gameLoopTimer.start();
		
		
	    canvas.addKeyListener(this);
	    canvas.requestFocusInWindow();
	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		GameObject current = gameModel.getCurrentObject();
		if(current == null) {
			return;
		}
		switch(e.getKeyCode()) {
		// do this for every key
		case KeyEvent.VK_UP:
			if(current.canMove(Direction.UP)) {
				current.setDirection(Direction.UP);
			}
			break;
			
			case KeyEvent.VK_DOWN:
			if(current.canMove(Direction.DOWN)) {
				current.setDirection(Direction.DOWN);
			}
			break;
			
			case KeyEvent.VK_LEFT:
				if(current.canMove(Direction.LEFT)) {
					current.setDirection(Direction.LEFT);
				}
				break;
			case KeyEvent.VK_RIGHT:
				if(current.canMove(Direction.RIGHT)) {
					current.setDirection(Direction.RIGHT);
				}
				break;
			case KeyEvent.VK_TAB:
				current.setDirection(Direction.NONE);
				gameModel.swapNext();
				current = gameModel.getCurrentObject();
				current.setDirection(Direction.NONE);
			}
		}
		

	
		
	

	@Override
	public void keyReleased(KeyEvent e) {
		GameObject current = gameModel.getCurrentObject();
		switch(e.getKeyCode()) {
		case KeyEvent.VK_UP:
			current.setDirection(Direction.NONE);
			break;
			
			
		case KeyEvent.VK_DOWN:
			current.setDirection(Direction.NONE);
			break;
			
		case KeyEvent.VK_LEFT:
			current.setDirection(Direction.NONE);
			break;
			
		case KeyEvent.VK_RIGHT:
			current.setDirection(Direction.NONE);
			break;
			
		
		}

		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		gameModel.update(canvas.getWidth(), canvas.getHeight());
		canvas.repaint();
		
	}
	
	

}
