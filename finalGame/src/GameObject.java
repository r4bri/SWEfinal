import java.awt.Component;
import java.awt.Graphics;
import java.util.LinkedList;
import java.util.List;
import javax.swing.Icon;

public abstract class GameObject {
	//EACH GAME OBJECT HAS AN X,Y LOCATION, VELOCITY, AND A DIRECTION

	private int x;
	private int y;
	private int velocity;
	private int direction;


	//EACH GAME OBJECT CAN HAVE A COLLECTION OF IMAGES
	protected List<Icon> imageList;
	protected int currentImage; 

	public GameObject(int x, int y) {
		this.x = x;
		this.y = y;
		velocity = 4;
		currentImage = 0;
		direction =  Direction.NONE;
		imageList = new LinkedList<Icon>();
	}
	// set up abstract methods
	// each object can only move a specific direction
	// boundaries are 800
	public abstract boolean canMove(int direction);
	
	public void move(int width, int height) {
		if(canMove(direction)) {
			switch(direction) {
			case Direction.UP:
				y -= velocity;
				break;
				
			case Direction.DOWN:
				y += velocity;
				break;
			case Direction.LEFT:
				x -= velocity;
				break;
			case Direction.RIGHT:
				x += velocity;
				break;
							
			}
			int iHeight = getCurrentImage().getIconHeight();
			int iWidth = getCurrentImage().getIconWidth();
			// make sure it doesnt go out of bounds
			if(x < 0) {
				x = 0;
			}
			if(x + iWidth > width) {
				x = width - iWidth;
			}
			if(y  < 0) {
				y = 0;
			}
			if(y + iHeight > height) {
				y = height - iHeight;
			}
			
			
		}
		
		
	}
	// set up abstract autoMove
	public abstract void autoMove(int width, int height);
	
	
	public void draw(Component c, Graphics g) {
		imageList.get(currentImage).paintIcon(c, g, x, y);
	}

	// SETTERS AND GETTERS

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public void setVelocity(int velocity) {
		this.velocity = velocity;
	}

	public int getVelocity() {
		return velocity;
	}

	public int getDirection() {
		return direction;
	}

	public void setDirection(int direction) {
		this.direction = direction;
	}

	public Icon getCurrentImage() {
		return imageList.get(currentImage);
	}
	
	//ABSTRACT METHODS
	// wont need move
	
	// public abstract void move(Canvas c);
	public abstract void setImage();

}
