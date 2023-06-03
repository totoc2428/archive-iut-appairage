package poo;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TeenagerTest {
    Teenager  t1, t2, t3, t4, t5;
    @BeforeEach
    public void initialization(){
        t1 = new Teenager(1, "Toto","Tata",LocalDate.now(), Country.FRANCE);//t5
        t2 = new Teenager(2, "Tata","Tata",LocalDate.now().plusDays(10),Country.FRANCE);//t4
        t3 = new Teenager(3,"Tata", "Tata", t2.getBirthDate(),Country.SPAIN);
        t4 = new Teenager(2,"Tata", "Tata", t2.getBirthDate(),Country.FRANCE);//t2
        t5 = new Teenager(1, "Toto", "Tata", t1.getBirthDate(),Country.FRANCE);//t1
    }
    @Test
    void testEquals(){
        //Assert true : 
        assertTrue(t1.equals(t1));
        assertTrue(t2.equals(t2));
        assertTrue(t3.equals(t3));
        assertTrue(t4.equals(t4));
        assertTrue(t5.equals(t5));

        assertTrue(t1.equals(t5));
        assertTrue(t2.equals(t4));
        //Assert false : 
        assertFalse(t1.equals(t2));
        assertFalse(t3.equals(t2));
    }
}
