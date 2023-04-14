package POO;

import org.junit.jupiter.api.BeforeEach;

public class TeenagerTest {
    Teenager  t1, t2, t3, t4, t5;
    @BeforeEach
    public void initilazation(){
        t1 = new Teenager(1, "Toto");
        t2 = new Teenager(2, "Tata");
    }
}
