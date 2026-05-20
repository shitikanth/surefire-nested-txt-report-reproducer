package probe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Primary reproducer: all tests pass, yet TXT shows "Tests run: 0".
 *
 * Run: mvn test
 * Observe:
 *   target/surefire-reports/probe.NestedPassingTest.txt      → Tests run: 0
 *   target/surefire-reports/TEST-probe.NestedPassingTest.xml → tests="3"
 */
class NestedPassingTest {

    @Nested
    class GroupA {
        @Test void test_one() { assertTrue(true); }
        @Test void test_two() { assertTrue(true); }
    }

    @Nested
    class GroupB {
        @Test void test_three() { assertTrue(true); }
    }
}
