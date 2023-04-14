package POO;

import POO.*;

/*Import en salle TP */

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/*Import pc perso */



public class CriterionTest {
    Criterion c1, c2, c3, c4, c5,c6,c7,c8, c9, c10, c11,c12, c13, c14, c15, c16, c17,c18, c19 ;
    @BeforeEach// Lancement avant chaque test
    public void initilazation() {
        // Valide
        //Alergie : 
        c1 = new Criterion("yes",CriterionName.GUEST_ANIMAL_ALLERGY);
        c2 = new Criterion("no", CriterionName.GUEST_ANIMAL_ALLERGY);
        //Animal :
        c3 = new Criterion("yes",CriterionName.HOST_HAS_ANIMAL);
        c4 = new Criterion("no", CriterionName.HOST_HAS_ANIMAL);
        //Genre : 
        c5 = new Criterion("male", CriterionName.GENDER);
        c6 = new Criterion("female", CriterionName.GENDER);
        //Préférence de genre : 
        c7 = new Criterion("male", CriterionName.PAIR_GENDER);
        c8 = new Criterion("female", CriterionName.PAIR_GENDER);
        c9 = new Criterion(null, CriterionName.PAIR_GENDER);
        //Préférence de menu  hôte : 
        c10 = new Criterion(null, CriterionName.HOST_FOOD);
        //Préférence de menu invité : 
        c11 = new Criterion(null, CriterionName.GUEST_FOOD);


        //Non valide : 

        //Alergie :
        c12 = new Criterion("truc", CriterionName.GUEST_ANIMAL_ALLERGY);
        c13 = new Criterion(null, CriterionName.GUEST_ANIMAL_ALLERGY);
        c14 = new Criterion(null, CriterionName.HOST_HAS_ANIMAL);
        // Annimal : 
        c15 = new Criterion("truc", CriterionName.HOST_HAS_ANIMAL);
        c16 = new Criterion(null, CriterionName.HOST_HAS_ANIMAL);
        //Genre :  
        c17 = new Criterion("truc", CriterionName.GENDER);
        c18 = new Criterion(null, CriterionName.GENDER);
        //Préférences de genre : 
        c19 = new Criterion("truc", CriterionName.PAIR_GENDER);


    }
    @Test 
    void testIsvalid(){
        assertEquals(true, c1.isValid());
        assertEquals(true, c2.isValid());
        assertEquals(true, c3.isValid());
        assertEquals(true, c4.isValid());
        assertEquals(true, c5.isValid());
        assertEquals(true, c6.isValid());
        assertEquals(true, c7.isValid());
        assertEquals(true, c8.isValid());
        assertEquals(true, c9.isValid());
        assertEquals(true, c10.isValid());
        assertEquals(true, c11.isValid());


        
    }
    @Test
    void testIsNotvalid(){
        assertEquals(false, c12.isValid());
        assertEquals(false, c15.isValid());
        assertEquals(false, c17.isValid());
        assertEquals(false, c19.isValid());


    }
    @Test
    void testEquals(){
        assertEquals(true, c1.equals(new Criterion("yes",CriterionName.GUEST_ANIMAL_ALLERGY)));
        assertEquals(false, c2.equals(new Criterion("yes",CriterionName.GUEST_ANIMAL_ALLERGY)));

    }
}
