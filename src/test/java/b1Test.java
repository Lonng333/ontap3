import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class b1Test {
    public b1 b1;
    @BeforeEach
    public void  setB1(){
        b1 = new b1();
    }

    @Test
    public void Test_01(){
        assertEquals(5000,b1.phiguie(1));
    }
    @Test
    public void Test_02(){
        assertEquals(10000,b1.phiguie(3));
    }
    @Test
    public void Test_03(){
        assertEquals(20000,b1.phiguie(9));
    }
    @Test
    public void Test_04(){
       assertThrows(IllegalArgumentException.class,()->b1.phiguie(-1));
    }
    @Test
    public void Test_05(){
        assertThrows(IllegalArgumentException.class,()->b1.phiguie(25));
    }

}
