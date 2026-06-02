package TestCases;

import org.example.Test.Greet;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.fail;
/*
beforeAll use to call the method one time before all test cases
whereas
afterAll use to call the method after all test cases get execuited
 */
public class TestGreet {
    Greet greet;
    @BeforeEach
    void init(){
        greet=new Greet();
    }
    @Test
    public void testHello(){
        greet.greetHello();
        fail();
    }
    @Test
    public void testGoodMorning(){
        greet.greetGoodMorning();
//        fail();
    }
    @AfterEach
    public void destroy(){
        greet=null;
    }
}
