package poo;

import java.time.LocalDate;
import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TeenagerTest {
    Teenager  t1, t2, t3, t4, t5;
    Object t6;
    Criterion c1, c2, c3, c4, c5,c6,c7,c8, c9, c10, c11,c12, c13;
    HashMap<CriterionName, Criterion> r1, r2, r3, r4, r5;

    @BeforeEach
    public void initialization(){
        //Teenagers :
        t1 = new Teenager(1, "Toto","Tata",LocalDate.now(), Country.FRANCE);//t5
        t2 = new Teenager(2, "Tata","Tata",LocalDate.now().plusDays(10),Country.FRANCE);//t4
        t3 = new Teenager(3,"Tata", "Tata", t2.getBirthDate(),Country.SPAIN);
        t4 = new Teenager(2,"Tata", "Tata", t2.getBirthDate(),Country.FRANCE);//t2
        t5 = new Teenager(1, "Toto", "Tata", t1.getBirthDate(),Country.FRANCE);//t1
        t6 = new Object();

        //Critères:
        //Allergies :
        c1 = new Criterion("yes","GUEST_ANIMAL_ALLERGY");
        c2 = new Criterion("no", "GUEST_ANIMAL_ALLERGY");
        //Animal :
        c3 = new Criterion("yes", "HOST_HAS_ANIMAL");
        c4 = new Criterion("no", "HOST_HAS_ANIMAL");
        //Genre :
        c5 = new Criterion("male", "GENDER");
        c6 = new Criterion("female", "GENDER");
        c7 = new Criterion("other", "GENDER");
        //Préférence de genre :
        c8 = new Criterion("male", "PAIR_GENDER");
        c9 = new Criterion("female", "PAIR_GENDER");
        c10 = new Criterion("other", "PAIR_GENDER");
        c11 = new Criterion("", "PAIR_GENDER");
        //Préférence de menu hôte :
        c12 = new Criterion("", "HOST_FOOD");
        //Préférence de menu invité :
        c13 = new Criterion("", "GUEST_FOOD");


    }
    @Test
    void testEquals(){
        assertEquals(t1, t1);
        assertEquals(t2, t2);
        assertEquals(t3, t3);
        assertEquals(t4, t4);
        assertEquals(t5, t5);
        assertEquals(t1, t5);
        assertEquals(t2, t4);
    }

    @Test
    void testNotEquals(){
        assertNotEquals(t1, t2);
        assertNotEquals(t3, t2);
        assertNotEquals(t1, t6);
    }

    @Test
    public void testGetBirthDate() {
        LocalDate expectedDate = LocalDate.now();
        LocalDate actualDate = t1.getBirthDate();
        assertEquals(expectedDate, actualDate);
    }

    @Test
    public void testIsFrancais() {
        boolean expectedValue = true;
        boolean actualValue = t1.IsFrancais();
        assertEquals(expectedValue, actualValue);
    }

    @Test
    public void testCompatibleWithGuest() {
        Teenager guest = new Teenager(2, "Smith", "Jane", LocalDate.of(2004, 9, 20), Country.SPAIN);
        HashMap<CriterionName, Criterion> guestRequirements = new HashMap<>(), hostRequirements = new HashMap<>();
        guestRequirements.put(CriterionName.GUEST_FOOD, new Criterion("nonuts", "GUEST_FOOD"));
        guestRequirements.put(CriterionName.GUEST_ANIMAL_ALLERGY, new Criterion("yes", "GUEST_ANIMAL_ALLERGY"));
        hostRequirements.put(CriterionName.HOST_FOOD, new Criterion("nonuts", "HOST_FOOD"));
        hostRequirements.put(CriterionName.HOST_HAS_ANIMAL, new Criterion("no", "HOST_HAS_ANIMAL"));
        guest.setRequirements(guestRequirements);
        t1.setRequirements(hostRequirements);

        boolean expectedValue = true;
        boolean actualValue = t1.compatibleWithGuest(guest);
        assertEquals(expectedValue, actualValue);
    }

    @Test
    public void testNotCompatibleWithGuest() {
        Teenager guest = new Teenager(2, "Smith", "Jane", LocalDate.of(2004, 9, 20), Country.SPAIN);
        HashMap<CriterionName, Criterion> guestRequirements = new HashMap<>(), hostRequirements = new HashMap<>();
        guestRequirements.put(CriterionName.GUEST_FOOD, new Criterion("nonuts", "GUEST_FOOD"));
        guestRequirements.put(CriterionName.GUEST_ANIMAL_ALLERGY, new Criterion("yes", "GUEST_ANIMAL_ALLERGY"));
        hostRequirements.put(CriterionName.HOST_FOOD, new Criterion("", "HOST_FOOD"));
        hostRequirements.put(CriterionName.HOST_HAS_ANIMAL, new Criterion("yes", "HOST_HAS_ANIMAL"));
        guest.setRequirements(guestRequirements);
        t1.setRequirements(hostRequirements);

        boolean expectedValue = false;
        boolean actualValue = t1.compatibleWithGuest(guest);
        assertEquals(expectedValue, actualValue);
    }
}

