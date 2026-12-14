import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class bmicaltest {

    bmical obj = new bmical();
    
    @Test
    public void test05(){ 
        assertEquals("NORMAL", calculateBmi(58.0, 170.0)) ;
        //weight 58, height 170 --> bmi = 20.0
    }
}
