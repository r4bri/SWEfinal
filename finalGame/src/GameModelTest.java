import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class GameModelTest {

    @Test
    void testAddGameObject() {
        GameModel model = new GameModel();

        model.addGameObject(new Type_A_GameObject(100, 100));

        assertEquals(1, model.getGameObjects().size());
    }

    @Test
    void testInitialSelection() {
        GameModel model = new GameModel();

        GameObject a = new Type_A_GameObject(100, 100);
        GameObject b = new Type_B_GameObject(200, 200);

        model.addGameObject(a);
        model.addGameObject(b);

        assertSame(a, model.getCurrentObject());
        assertEquals(Direction.NONE, a.getDirection());
    }

    @Test
    void testSwapNext() {
        GameModel model = new GameModel();

        GameObject a = new Type_A_GameObject(100, 100);
        GameObject b = new Type_B_GameObject(200, 200);

        model.addGameObject(a);
        model.addGameObject(b);

        model.swapNext();

        assertSame(b, model.getCurrentObject());
    }

    @Test
    void testSelectionWrapping() {
        GameModel model = new GameModel();

        GameObject a = new Type_A_GameObject(100, 100);
        GameObject b = new Type_B_GameObject(200, 200);

        model.addGameObject(a);
        model.addGameObject(b);

        model.swapNext();
        model.swapNext();

        assertSame(a, model.getCurrentObject());
    }

    @Test
    void testEmptyModel() {
        GameModel model = new GameModel();

        assertNull(model.getCurrentObject());
        assertTrue(model.getGameObjects().isEmpty());
    }

    @Test
    void testListEncapsulation() {
        GameModel model = new GameModel();

        model.addGameObject(new Type_A_GameObject(100, 100));

        model.getGameObjects().clear();

        assertEquals(1, model.getGameObjects().size());
    }

    @Test
    void testModelUpdate() {
        GameModel model = new GameModel();

        GameObject a = new Type_A_GameObject(100, 100);
        GameObject c = new Type_C_GameObject(200, 200);

        model.addGameObject(a);
        model.addGameObject(c);

        a.setDirection(Direction.UP);

        model.update(800, 800);

        assertEquals(96, a.getY());
        assertEquals(204, c.getX());
    }
}