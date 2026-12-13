import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class GameObjectTest {

    @Test
    void testTypeAMovementRestrictions() {
        Type_A_GameObject a = new Type_A_GameObject(100, 100);

        assertTrue(a.canMove(Direction.UP));
        assertTrue(a.canMove(Direction.DOWN));
        assertFalse(a.canMove(Direction.LEFT));
        assertFalse(a.canMove(Direction.RIGHT));
    }

    @Test
    void testTypeBMovementRestrictions() {
        Type_B_GameObject b = new Type_B_GameObject(100, 100);

        assertTrue(b.canMove(Direction.UP));
        assertTrue(b.canMove(Direction.DOWN));
        assertTrue(b.canMove(Direction.LEFT));
        assertTrue(b.canMove(Direction.RIGHT));
    }

    @Test
    void testTypeCMovementRestrictions() {
        Type_C_GameObject c = new Type_C_GameObject(100, 100);

        assertFalse(c.canMove(Direction.UP));
        assertFalse(c.canMove(Direction.DOWN));
        assertTrue(c.canMove(Direction.LEFT));
        assertTrue(c.canMove(Direction.RIGHT));
    }

    @Test
    void testTypeDMovementRestrictions() {
        Type_D_GameObject d = new Type_D_GameObject(100, 100);

        assertTrue(d.canMove(Direction.UP));
        assertTrue(d.canMove(Direction.DOWN));
        assertTrue(d.canMove(Direction.LEFT));
        assertTrue(d.canMove(Direction.RIGHT));
    }

    @Test
    void testUpwardMovement() {
        Type_A_GameObject a = new Type_A_GameObject(100, 100);

        a.setDirection(Direction.UP);
        a.move(800, 800);

        assertEquals(96, a.getY());
        assertEquals(100, a.getX());
    }

    @Test
    void testRightwardMovement() {
        Type_C_GameObject c = new Type_C_GameObject(100, 100);

        c.setDirection(Direction.RIGHT);
        c.move(800, 800);

        assertEquals(104, c.getX());
        assertEquals(100, c.getY());
    }

    @Test
    void testRestrictedMovement() {
        Type_A_GameObject a = new Type_A_GameObject(100, 100);

        a.setDirection(Direction.LEFT);
        a.move(800, 800);

        assertEquals(100, a.getX());
        assertEquals(100, a.getY());
    }

    @Test
    void testTopBoundary() {
        Type_A_GameObject a = new Type_A_GameObject(100, 1);

        a.setDirection(Direction.UP);
        a.move(800, 800);

        assertEquals(0, a.getY());
    }

    @Test
    void testLeftBoundary() {
        Type_C_GameObject c = new Type_C_GameObject(1, 100);

        c.setDirection(Direction.LEFT);
        c.move(800, 800);

        assertEquals(0, c.getX());
    }

    @Test
    void testBottomBoundary() {
        Type_A_GameObject a = new Type_A_GameObject(100, 100);

        a.setDirection(Direction.DOWN);

        int maxY = 800 - a.getCurrentImage().getIconHeight();
        a.setY(maxY - 1);

        a.move(800, 800);

        assertEquals(maxY, a.getY());
    }

    @Test
    void testRightBoundary() {
        Type_C_GameObject c = new Type_C_GameObject(100, 100);

        c.setDirection(Direction.RIGHT);

        int maxX = 800 - c.getCurrentImage().getIconWidth();
        c.setX(maxX - 1);

        c.move(800, 800);

        assertEquals(maxX, c.getX());
    }

    @Test
    void testTypeAAutomaticDirectionChange() {
        Type_A_GameObject a = new Type_A_GameObject(100, 0);

        a.setDirection(Direction.UP);
        a.autoMove(800, 800);

        assertEquals(Direction.DOWN, a.getDirection());
        assertEquals(4, a.getY());
    }

    @Test
    void testTypeBAutomaticDirectionChange() {
        Type_B_GameObject b = new Type_B_GameObject(100, 0);

        b.setDirection(Direction.UP);
        b.autoMove(800, 800);

        assertEquals(Direction.RIGHT, b.getDirection());
        assertEquals(104, b.getX());
    }

    @Test
    void testTypeCAutomaticDirectionChange() {
        Type_C_GameObject c = new Type_C_GameObject(0, 100);

        c.setDirection(Direction.LEFT);
        c.autoMove(800, 800);

        assertEquals(Direction.RIGHT, c.getDirection());
        assertEquals(4, c.getX());
    }

    @Test
    void testTypeDNoAutomaticMovement() {
        Type_D_GameObject d = new Type_D_GameObject(100, 100);

        d.setDirection(Direction.RIGHT);
        d.autoMove(800, 800);

        assertEquals(Direction.NONE, d.getDirection());
        assertEquals(100, d.getX());
        assertEquals(100, d.getY());
    }
}