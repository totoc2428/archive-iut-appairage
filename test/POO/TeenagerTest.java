package POO;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class TeenagerTest {
    Teenager  t1, t2, t3, t4, t5;
    @BeforeEach
    public void initilazation(){
        t1 = new Teenager(1, "Toto");
        t2 = new Teenager(2, "Tata");
    }
    @Test
    public void testEquals(){
        t1 = new Teenager(1, "Toto");//Problème d'inilisation
        t2 = new Teenager(2, "Tata");
        assertEquals(true, t1.equals((Object) t1));
        assertEquals(false, t2.equals(t1));
        assertEquals(true, t2.equals(t2));
    }
}
