import javax.swing.ImageIcon;

public class Type_A_GameObject extends GameObject {
	
	
	

	public Type_A_GameObject(int x, int y) {
		super(x, y);
		setDirection(Direction.UP);
		imageList.add(new ImageIcon("images/Type_A_Up.png"));
		imageList.add(new ImageIcon("images/Type_A_Down.png"));
		
		
	}

	@Override
	public boolean canMove(int d) {
		// TODO Auto-generated method stub
		return d == Direction.UP || d == Direction.DOWN;
	}



	@Override
	public void setImage() {
		// TODO Auto-generated method stub
		switch(getDirection()) {
		case Direction.UP:
			currentImage = 0;
			break;
		case Direction.DOWN:
			currentImage = 1;
			break;
		}

	}
	@Override
	public void autoMove(int width, int height) {
		if(getY() <= 0) {
			setY(0);
			setDirection(Direction.DOWN);
		}
		if(getY() + getCurrentImage().getIconHeight() >= height) {
			setY(height - getCurrentImage().getIconHeight());
			setDirection(Direction.UP);
			
		}
		if(getDirection() == Direction.NONE) {
			setDirection(Direction.UP);
		}
		move(width, height);
		
	}

}
