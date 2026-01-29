package com.gasfgrv.bhaskara;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BhaskaraTest {

    @Test
    void testRealRoots() {
        double[] result = Bhaskara.bhaskara(1, -3, 2);
        assertEquals(2.0, result[0]);
        assertEquals(1.0, result[1]);
    }

    @Test
    void testNoRealRoots() {
        double[] result = Bhaskara.bhaskara(1, 0, 1);
        assertArrayEquals(new double[0], result);
    }

}