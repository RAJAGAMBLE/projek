import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.booking.model.Order;
import com.example.booking.repository.OrderRepository;
import com.example.booking.service.BookingService;

import java.util.Optional;

class BookingServiceTest {

    @InjectMocks
    private BookingService bookingService;

    @Mock
    private OrderRepository orderRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateOrder() {
        Order order = new Order();
        order.setId(1L);
        order.setCustomerId(1L);
        order.setVehicleId(1L);
        
        when(orderRepository.save(order)).thenReturn(order);
        
        Order createdOrder = bookingService.createOrder(order);
        
        assertNotNull(createdOrder);
        assertEquals(order.getId(), createdOrder.getId());
    }

    @Test
    void testGetOrderById() {
        Order order = new Order();
        order.setId(1L);
        
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        
        Optional<Order> foundOrder = bookingService.getOrderById(1L);
        
        assertTrue(foundOrder.isPresent());
        assertEquals(order.getId(), foundOrder.get().getId());
    }

    @Test
    void testDeleteOrder() {
        Long orderId = 1L;
        
        bookingService.deleteOrder(orderId);
        
        verify(orderRepository, times(1)).deleteById(orderId);
    }
}