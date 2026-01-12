package org.example.test.adapater.controller;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ParkingControllerTest {


    @ParameterizedTest
//    @CsvSource({
//            "apple,         1",
//            "banana,        2",
//            "'lemon, lime', 0xF1",
//            "strawberry,    700_000"
//    })
//    @CsvSource(useHeadersInDisplayName = true, textBlock = """
//            FRUIT,         RANK
//            apple,         1
//            banana,        2
//            'lemon, lime', 0xF1
//            strawberry,    700_000
//            """)
    @CsvSource(delimiter = '|', quoteCharacter = '"', textBlock = """
            #-----------------------------
            #    FRUIT     |     RANK
            #-----------------------------
                 apple     |      1
                 banana    |      2
              "lemon lime" |     0xF1
               strawberry  |    700_000
            #-----------------------------
            """)
    void test(String fruit, int rank) {
        System.out.println(fruit + " : " + rank);
        assertNotNull(fruit);
        assertNotEquals(0, rank);
    }
}