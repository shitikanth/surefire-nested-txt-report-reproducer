package probe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Secondary reproducer: shows the error-hiding impact of the bug.
 *
 * When @BeforeEach throws, the XML correctly records errors="3", but the TXT
 * still shows "Tests run: 0, Errors: 0" — errors vanish from the text report.
 *
 * See NestedPassingTest for the minimal (passing) reproducer.
 */
class BeforeEachThrowsTest {

    @BeforeEach
    void setUp() {
        throw new IllegalArgumentException("setup boom");
    }

    @Nested
    class GroupA {

        @Test
        void test_one() {
            assertTrue(true);
        }

        @Test
        void test_two() {
            assertTrue(true);
        }
    }

    @Nested
    class GroupB {

        @Test
        void test_three() {
            assertTrue(true);
        }
    }
}
