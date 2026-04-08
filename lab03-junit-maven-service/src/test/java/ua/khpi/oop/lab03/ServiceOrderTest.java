package ua.khpi.oop.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ServiceOrderTest {

    @Test
    void startRepairChangesStatus() {
        Customer c = new Customer("1", "Test");
        RepairItem item = new RepairItem("SN-1");
        ServiceOrder order = new ServiceOrder("O1", "Test", c, item);

        order.startRepair();

        assertTrue(order.toString().contains("В процесі"));
    }

    @Test
    void finishRepairChangesStatusAndFixesItem() {
        Customer c = new Customer("1", "Test");
        RepairItem item = new RepairItem("SN-1");
        ServiceOrder order = new ServiceOrder("O1", "Test", c, item);

        order.finishRepair();

        assertTrue(order.toString().contains("Завершена"));
        assertTrue(item.toString().contains("Готово"));
    }
}