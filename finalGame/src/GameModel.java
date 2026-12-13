
import java.util.List;
import java.util.LinkedList;
public class GameModel {
	private List<GameObject> gameObjectList;
	private int current;
	// checking for first object
	private boolean first = true;
	public GameModel() {
		gameObjectList = new LinkedList<GameObject>();
		current = 0;
		
	}
	public void addGameObject(GameObject a) {
		
		gameObjectList.add(a);
		if(first) {
			a.setDirection(Direction.NONE);
			first = false;
		}
	}
	public GameObject getCurrentObject() {
		if(!gameObjectList.isEmpty()) {
			return gameObjectList.get(current);
		}
		else {
			return null;
		}
	}
	
	public void swapNext() {
		if(!gameObjectList.isEmpty()) {
			if(current == gameObjectList.size() - 1) {
				current = 0;
			}
			else {
				current ++;
			}
		}
	}
	
	public List<GameObject> getGameObjects(){
		
		List<GameObject> list = new LinkedList<GameObject>();
		
		for(GameObject s : gameObjectList) {
			list.add(s);
		}
		return list;
	}
	public void update(int width, int height) {
		
			
			for(GameObject c : gameObjectList) {
				if(c == getCurrentObject()) {
					
					c.move(width, height);
				}
				else {
					c.autoMove(width, height);		
				}
				c.setImage();
				
				
			
		}
	}

}
