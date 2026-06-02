package TestCases;

import org.example.Test.CalC;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

public class CalCTest {
    @Test
    public void test(){
        CalC calC=new CalC();
        int testAns=calC.divide(10,2);
        int expectedAns=5;
        assertEquals(expectedAns, testAns,"test case fails do properly");

    }

}
