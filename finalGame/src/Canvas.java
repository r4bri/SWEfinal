import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.Color;
import java.awt.Graphics;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.Timer;

public class Canvas extends JComponent  {
	// DEFAULT SERIAL NUMBER
	private static final long serialVersionUID = 1L;

	private JFrame frame;
	private GameModel gameModel;

	


	public Canvas(GameModel gameModel) {
		// remodel this to seperate canvas so it only paints the picture
		
		this.gameModel = gameModel;

		// TASK 2: CREATE A WINDOW FOR THE APPLICATION
		frame = new JFrame("Animation Canvas");
		frame.setSize(800, 800);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.add(this);
		setFocusable(true);
		setFocusTraversalKeysEnabled(false);

		// TASK 4: MAKE THE WINDOW VISIBLE
		frame.setVisible(true);

	}
	

	/**
	 * Draws the GameObject graphic onto the Canvas
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		for (GameObject s : gameModel.getGameObjects()) {
			s.draw(this, g);
		}
		if(gameModel.getCurrentObject() != null) {
		//paint current object find x and y draw rect around them
		
			int x = gameModel.getCurrentObject().getX();
			int y = gameModel.getCurrentObject().getY();
			int w = gameModel.getCurrentObject().getCurrentImage().getIconWidth();
			int h = gameModel.getCurrentObject().getCurrentImage().getIconHeight();
			
			g.setColor(Color.BLUE);
			g.drawRect(x,y,w,h);
		}
	
	}
	
	
	// ****************************************************
	// Canvas must implement the inherited abstract method	removing this one aswell
	
	// ActionListener.actionPerformed(ActionEvent)
	/*
	public synchronized void actionPerformed(ActionEvent e) {
		for (GameObject gameObject : gameObjectList) {
			gameObject.move(this);
			gameObject.setImage();
		}
		repaint();
	}
	*/


	
	
	// ****************************************************
	// Canvas must implement the inherited abstract methods
	// for KeyListener
	/*
	  public void keyTyped(KeyEvent e) {
	  }

	  public void keyPressed(KeyEvent e) {
	  }

	  public void keyReleased(KeyEvent e) {
	    if (e.getKeyCode() == KeyEvent.VK_TAB) {
	      highlighted = highlighted + 1;
	      if (highlighted == gameObjectList.size()) {
	        highlighted = 0;
	      }
	    }
	    GameObject s = gameObjectList.get(highlighted);
	    s.setVelocity(s.getVelocity()+1);
	  }
	  */

}
