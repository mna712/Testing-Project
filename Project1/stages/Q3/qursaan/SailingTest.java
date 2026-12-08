package qursaan;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.fail;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Tests for Sailing.available(boolean weekend, boolean july, int windforce).
 *
 * T1-T5  : Q1 equivalence-partition (black-box) tests
 * T6     : Q2 extra test needed for 100% statement coverage
 * T7     : Q3 truth-table test not already covered by T1-T6
 * T8     : Q4 random test (1,000,000 iterations)
 *
 * In the data provider, expected = TRUE / FALSE, or null when an Exception
 * is the expected output.
 */
public class SailingTest {

    @DataProvider(name = "sailingData")
    public static Object[][] sailingData() {
        return new Object[][] {
            // id,  weekend, july,  windforce, expected
            { "T1", true,  false, 2,     Boolean.TRUE  },  // Q1: weekend, not july, calm   -> true
            { "T2", false, true,  2,     Boolean.TRUE  },  // Q1: not weekend, july, calm   -> true
            { "T3", true,  false, 8,     Boolean.FALSE },  // Q1: windy (5..12)             -> false
            { "T4", true,  true,  -1000, null          },  // Q1: windforce < 0             -> Exception
            { "T5", true,  true,  1000,  null          },  // Q1: windforce > 12            -> Exception
            { "T6", true,  false, 11,    Boolean.FALSE },  // Q2: executes line 23 (fails: fault)
            { "T7", false, false, 2,     Boolean.FALSE },  // Q3: rule R3, no weekend, no july
        };
    }

    @Test(dataProvider = "sailingData")
    public void testAvailable(String id, boolean weekend, boolean july,
                              int windforce, Boolean expected) throws Exception {
        if (expected == null) {
            try {
                Sailing.available(weekend, july, windforce);
                fail(id + ": expected an Exception for windforce=" + windforce);
            } catch (Exception e) {
                // expected output: an Exception was thrown
            }
        } else {
            assertEquals(Sailing.available(weekend, july, windforce),
                    expected.booleanValue(),
                    id + " (weekend=" + weekend + ", july=" + july
                            + ", windforce=" + windforce + ")");
        }
    }
}
