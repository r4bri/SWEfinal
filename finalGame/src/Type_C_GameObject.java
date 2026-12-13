import javax.swing.ImageIcon;

public class Type_C_GameObject extends GameObject {
	// moves left and right

	public Type_C_GameObject(int x, int y) {
		super(x, y);
		setDirection(Direction.RIGHT);
		imageList.add(new ImageIcon("images/Type_C_Right.png"));
		imageList.add(new ImageIcon("images/Type_C_Left.png"));
		
	}

	@Override
	public boolean canMove(int direction) {
		
		return direction == Direction.RIGHT || direction == Direction.LEFT;
	}

	@Override
	public void autoMove(int width, int height) {
		if(getX() <= 0) {
			setX(0);
			setDirection(Direction.RIGHT);
			
		}
		if(getX() + getCurrentImage().getIconWidth() >= width) {
			setX(width - getCurrentImage().getIconWidth());
			setDirection(Direction.LEFT);
		}
		if(getDirection() == Direction.NONE) {
			setDirection(Direction.RIGHT);
		}
		move(width, height);

	}

	@Override
	public void setImage() {
		switch(getDirection()) {
		case Direction.RIGHT:
			currentImage = 0;
			break;
		case Direction.LEFT:
			currentImage = 1;
			break;
			
		}

	}

}
