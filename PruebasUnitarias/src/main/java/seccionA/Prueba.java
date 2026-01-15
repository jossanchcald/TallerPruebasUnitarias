package seccionA;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class Prueba {
	
	@Test
	public void testFindMax() {
		assertEquals(0, Calculation.findMax(new int[] {-2,-1,-1,0,-11,-3}));
		assertEquals(-2, Calculation.findMax(new int[] {-55,-3,-12,-4,-3,-10,-3,-2}));
		assertEquals(16, Calculation.findMax(new int[] {16,-1,0,-4,5,2}));
	}
}
