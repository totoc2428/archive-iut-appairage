package POO;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class TeenagerTest {
    Teenager  t1, t2, t3, t4, t5;
    @BeforeEach
    public void initilazation(){
        t1 = new Teenager(1, "Toto","Tata",LocalDate.now());
        t2 = new Teenager(2, "Tata","Tata",LocalDate.now().plusDays(10));
        t3 = new Teenager(3,"Titi", "Tata", t1.getBirthDate());
        t4 = new Teenager(4,"Titi", "Tata", t1.getBirthDate());
        t5 = new Teenager(1, "Titi", "Tata", t1.getBirthDate());
    }
    @Test
    public void testEquals(){
        //Assert true : 
        assertEquals(true, t1.equals(t1));
        assertEquals(true, t2.equals(t2));
        assertEquals(true, t5.equals(t1));
        //Assert false : 
        assertEquals(false, t1.equals(t2));
        assertEquals(false, t3.equals(t2));
        assertEquals(false, t4.equals(t2));
    }
}
