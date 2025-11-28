import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Optional;

class OrderRepositoryTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testFindOrderById() {
        Order order = new Order();
        order.setId(1L);
        order.setCustomerId(1L);
        
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        
        Optional<Order> foundOrder = orderService.findOrderById(1L);
        
        assertTrue(foundOrder.isPresent());
        assertEquals(order.getId(), foundOrder.get().getId());
    }

    @Test
    void testSaveOrder() {
        Order order = new Order();
        order.setCustomerId(1L);
        
        when(orderRepository.save(order)).thenReturn(order);
        
        Order savedOrder = orderService.saveOrder(order);
        
        assertNotNull(savedOrder);
        assertEquals(order.getCustomerId(), savedOrder.getCustomerId());
    }

    @Test
    void testDeleteOrder() {
        Order order = new Order();
        order.setId(1L);
        
        doNothing().when(orderRepository).deleteById(1L);
        
        orderService.deleteOrder(1L);
        
        verify(orderRepository, times(1)).deleteById(1L);
    }
}