package otev;

import org.testng.Assert;

public class ResultTest {

    
    public void testTwentyPercentDiscount() {

        Assert.assertEquals(
                Result.calculateDiscount(25000), 5000.0  );
    }

    
    public void testTenPercentDiscount() {

        Assert.assertEquals(
                Result.calculateDiscount(15000), 1500.0 );
    }

    
    public void testFivePercentDiscount() {

        Assert.assertEquals(
                Result.calculateDiscount(5000),250.0 );
    }
}