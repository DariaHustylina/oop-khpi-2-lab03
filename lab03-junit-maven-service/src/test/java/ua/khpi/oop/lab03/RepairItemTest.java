package ua.khpi.oop.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RepairItemTest {

    @Test
    void createCorrectObject() {
        RepairItem item = new RepairItem("SN-123");

        assertNotNull(item);
    }

    @Test
    void markAsFixedChangesState() {
        RepairItem item = new RepairItem("SN-123");

        item.markAsFixed();

        assertTrue(item.toString().contains("Готово"));
    }

    @Test
    void equalsWorks() {
        RepairItem a = new RepairItem("SN-123");
        RepairItem b = new RepairItem("SN-123");

        assertEquals(a, b);
    }

    @Test
    void invalidSerialThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new RepairItem("");
        });
    }
}