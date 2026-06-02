package TestCases;

import org.example.Test.CalC;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class addTest {
    @Test
    public void testAddition(){
        int expected=11;
        CalC obj=new CalC();
        int actual=obj.add(6,6);
        assertEquals(expected,actual,()->"wrong output siraj");

    }
}
