package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TicketPricingTest {

    private final TicketPricing tp = new TicketPricing();

    // Эхлэлийн 8 тест
    @Test
    @DisplayName("Багачууд үнэгүй")
    void toddlerFree() {
        assertEquals(0, tp.basePrice(3));
    }

    @Test
    @DisplayName("Хүүхдийн үнэ")
    void childPrice() {
        assertEquals(5000, tp.basePrice(12));
    }

    @Test
    @DisplayName("Том хүний үнэ")
    void adultPrice() {
        assertEquals(10000, tp.basePrice(30));
    }

    @Test
    @DisplayName("Ахмадын үнэ")
    void seniorPrice() {
        assertEquals(4000, tp.basePrice(70));
    }

    @Test
    void negativeAgeThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(-1));
    }

    @Test
    void zeroGroupThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> tp.finalPrice(30, false, 0));
    }

    @Test
    void weekendCostsMore() {
        assertTrue(tp.finalPrice(30, true, 1)
                > tp.finalPrice(30, false, 1));
    }

    @Test
    void groupDiscountWeekday() {
        assertEquals(8500, tp.finalPrice(30, false, 10));
    }

    // Насны заагийн тестүүд
    @ParameterizedTest
    @CsvSource({
        "0, 0",
        "5, 0",
        "6, 5000",
        "17, 5000",
        "18, 10000",
        "64, 10000",
        "65, 4000",
        "120, 4000"
    })
    @DisplayName("Насны заагийн утгууд")
    void ageBoundaries(int age, int expected) {
        assertEquals(expected, tp.basePrice(age));
    }

    @ParameterizedTest
    @CsvSource({"-1", "121"})
    @DisplayName("Хүчингүй нас")
    void invalidAgeThrows(int age) {
        assertThrows(IllegalArgumentException.class,
                () -> tp.basePrice(age));
    }

    // Амралтын өдрийн яг 20 хувийн нэмэгдэл
    @Test
    @DisplayName("Амралтын өдөр 20 хувь нэмэгдэнэ")
    void weekendExactIncrease() {
        assertEquals(12000, tp.finalPrice(30, true, 1));
    }

    // Бүлгийн хөнгөлөлтийн зааг
    @ParameterizedTest
    @CsvSource({
        "9, 10000",
        "10, 8500"
    })
    @DisplayName("Бүлгийн хөнгөлөлтийн зааг")
    void groupBoundaries(int groupSize, int expected) {
        assertEquals(expected, tp.finalPrice(30, false, groupSize));
    }

    // Амралтын өдрийн нэмэгдлийн дараах бүлгийн хөнгөлөлт
    @Test
    @DisplayName("Амралтын өдөр 10 хүний бүлгийн үнэ")
    void weekendGroupPrice() {
        assertEquals(10200, tp.finalPrice(30, true, 10));
    }
}
