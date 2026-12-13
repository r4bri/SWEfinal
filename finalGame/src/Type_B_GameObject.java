import javax.swing.ImageIcon;

public class Type_B_GameObject extends GameObject {

	public Type_B_GameObject(int x, int y) {
		super(x, y);
		setDirection(Direction.RIGHT);
		imageList.add(new ImageIcon("images/Type_B_Right.png"));
		imageList.add(new ImageIcon("images/Type_B_Left.png"));
		imageList.add(new ImageIcon("images/Type_B_Up.png"));
		imageList.add(new ImageIcon("images/Type_B_Down.png"));
	}

	@Override
	public boolean canMove(int direction) {
		
		return direction != Direction.NONE;
	}

	@Override
	public void autoMove(int width, int height) {
		// hits top and moving up swap to right
		if(getY() <= 0 && getDirection() == Direction.UP) {
			setY(0);
			setDirection(Direction.RIGHT);
			
		}
		//going to make it move across the boundaries clockwise
		else if(getY() + getCurrentImage().getIconHeight() >= height && getDirection() == Direction.DOWN) {
			setY(height - getCurrentImage().getIconHeight());
			setDirection(Direction.LEFT);
		}
		else if(getX() <= 0 && getDirection() == Direction.LEFT) {
			setX(0);
			setDirection(Direction.UP);
		}
		else if(getX() + getCurrentImage().getIconWidth() >= width && getDirection() == Direction.RIGHT) {
			setX(width - getCurrentImage().getIconWidth());
			setDirection(Direction.DOWN);
		}
		else if(getDirection() == Direction.NONE) {
			setDirection(Direction.RIGHT);
		}
		move(width, height);
		

	}

	@Override
	public void setImage() {
		switch(getDirection()) {
		case Direction.RIGHT:
			currentImage = 1;
			break;
		case Direction.LEFT:
			currentImage = 0;
			break;
		case Direction.UP:
			currentImage = 2;
			break;
		case Direction.DOWN:
			currentImage = 3;
			break;
			
		}

	}

}
