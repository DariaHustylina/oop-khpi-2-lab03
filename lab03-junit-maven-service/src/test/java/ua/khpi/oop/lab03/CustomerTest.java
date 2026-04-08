package ua.khpi.oop.lab03;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {

    private Customer customer;
    private ServiceOrder order;

    @BeforeEach
    void init() {
        customer = new Customer("C1", "Test User");
        RepairItem item = new RepairItem("SN-1");

        order = new ServiceOrder("O1", "Problem", customer, item);
    }

    @Test
    void customerHasOrders() {
        assertEquals(1, customer.getOrders().size());
    }

    @Test
    void addingOrderWorks() {
        RepairItem item2 = new RepairItem("SN-2");
        ServiceOrder order2 = new ServiceOrder("O2", "Problem2", customer, item2);

        assertEquals(2, customer.getOrders().size());
    }
}