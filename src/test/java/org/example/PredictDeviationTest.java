package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class PredictDeviationTest {

    PredictDeviation predictDeviation=new PredictDeviation();

    @Test
    public void detectDeviation() {
        int[] xCorr= new int[]{1,2,3,4,10,6,7};
        List<Integer> suddenChange= predictDeviation.detectDeviation(xCorr);
        Assertions.assertEquals(suddenChange.get(0),10);
        Assertions.assertEquals(suddenChange.size(),1);
        List<Integer> expectList= new ArrayList<>();
        expectList.add(10);
        Assertions.assertEquals(suddenChange, expectList);
    }
}