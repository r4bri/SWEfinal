import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.LinkedList;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Type_D_GameObject extends GameObject {

  public Type_D_GameObject(int x, int y) {
    super(x, y);
    setDirection(Direction.NONE);
    
    imageList.add(new ImageIcon("images/Type_D_Up.png"));
    imageList.add(new ImageIcon("images/Type_D_Down.png"));
    imageList.add(new ImageIcon("images/Type_D_Left.png"));
    imageList.add(new ImageIcon("images/Type_D_Right.png"));
    
  }

  //SPECIFY THE IMAGE TO DISPLAY
  //   USED FOR ANIMATION
  public void setImage() {
	    switch (getDirection()) {
	      case Direction.NONE:
	        break;
	      case Direction.UP:
	        currentImage = 0;
	        break;
	      case Direction.DOWN:
	        currentImage = 1;
	        break;
	      case Direction.LEFT:
	        currentImage = 3;
	        break;
	      case Direction.RIGHT:
	        currentImage = 2;
	        break;
	    }
	  }


  @Override
  public boolean canMove(int direction) {
	// TODO Auto-generated method stub
	return direction != Direction.NONE;
  }

  @Override
  public void autoMove(int width, int height) {
	// TODO Auto-generated method stub
	  setDirection(Direction.NONE);
	
  }

}
