package poo;


/*Import en salle TP */

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class CriterionTest{
    Criterion c1, c2, c3, c4, c5,c6,c7,c8, c9, c10, c11,c12, c13, c14, c15, c16, c17,c18, c19 ;
    @BeforeEach// Lancement avant chaque test
    public void initialization() {
        // Valide
        //Allergies :
        c1 = new Criterion("yes","GUEST_ANIMAL_ALLERGY");
        c2 = new Criterion("no", "GUEST_ANIMAL_ALLERGY");
        //Animal :
        c3 = new Criterion("yes", "HOST_HAS_ANIMAL");
        c4 = new Criterion("no", "HOST_HAS_ANIMAL");
        //Genre : 
        c5 = new Criterion("male", "GENDER");
        c6 = new Criterion("female", "GENDER");
        //Préférence de genre : 
        c7 = new Criterion("male", "PAIR_GENDER");
        c8 = new Criterion("female", "PAIR_GENDER");
        c9 = new Criterion(null, "PAIR_GENDER");
        //Préférence de menu hôte :
        c10 = new Criterion(null, "HOST_FOOD");
        //Préférence de menu invité : 
        c11 = new Criterion(null, "GUEST_FOOD");


        //Non valide : 

        //Allergies :
        c12 = new Criterion("truc", "GUEST_ANIMAL_ALLERGY");
        c13 = new Criterion(null, "GUEST_ANIMAL_ALLERGY");
        c14 = new Criterion(null, "HOST_HAS_ANIMAL");
        // Animal :
        c15 = new Criterion("truc", "HOST_HAS_ANIMAL");
        c16 = new Criterion(null, "HOST_HAS_ANIMAL");
        //Genre :  
        c17 = new Criterion("truc", "GENDER");
        c18 = new Criterion(null, "GENDER");
        //Préférences de genre : 
        c19 = new Criterion("truc", "PAIR_GENDER");


    }
    @Test 
    void testIsValid(){
        assertTrue(c1.isValid());
        assertTrue(c2.isValid());
        assertTrue(c3.isValid());
        assertTrue(c4.isValid());
        assertTrue(c5.isValid());
        assertTrue(c6.isValid());
        assertTrue(c7.isValid());
        assertTrue(c8.isValid());
        assertTrue(c9.isValid());
        assertTrue(c10.isValid());
        assertTrue(c11.isValid());


        
    }
    @Test
    void testIsNotValid(){
        assertFalse(c12.isValid());
        assertFalse(c15.isValid());
        assertFalse(c17.isValid());
        assertFalse(c19.isValid());


    }
    @Test
    void testEquals(){
        assertEquals(c1, new Criterion("yes", "GUEST_ANIMAL_ALLERGY"));
        assertNotEquals(c2, new Criterion("yes", "GUEST_ANIMAL_ALLERGY"));

    }
}
