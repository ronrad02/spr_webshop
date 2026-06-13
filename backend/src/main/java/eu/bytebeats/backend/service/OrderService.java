package eu.bytebeats.backend.service;

import eu.bytebeats.backend.model.ProductResponse;
import eu.bytebeats.backend.model.customer.CustomerResponse;
import eu.bytebeats.backend.model.order.OrderCreateRequest;
import eu.bytebeats.backend.model.order.OrderPositionCreateRequest;
import eu.bytebeats.backend.model.order.OrderPositionResponse;
import eu.bytebeats.backend.model.order.OrderResponse;
import eu.bytebeats.backend.repositories.CustomerRepository;
import eu.bytebeats.backend.repositories.OrderPositionRepository;
import eu.bytebeats.backend.repositories.OrderRepository;
import eu.bytebeats.backend.repositories.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;
import java.util.UUID;


@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final OrderPositionRepository orderPositionRepository;
    private final ProductRepository productRepository;

    public OrderService(
            OrderRepository orderRepository,
            CustomerRepository customerRepository,
            OrderPositionRepository orderPositionRepository,
            ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.orderPositionRepository = orderPositionRepository;
        this.productRepository = productRepository;
    }

    public OrderResponse createOrder(OrderCreateRequest orderCreateRequest) throws Exception {
        Optional<CustomerResponse> customerById = customerRepository.findById(orderCreateRequest.customerId());
        if (customerById.isEmpty()) {
            throw new Exception("Customer not found");
        }
        return orderRepository.save(orderCreateRequest);
    }

    public OrderPositionResponse createNewPositionForOrder(String orderId, OrderPositionCreateRequest orderPositionCreateRequest) throws Exception {
        Optional<OrderResponse> orderResponse = orderRepository.findById(orderId);
        if (orderResponse.isEmpty()) {
            throw new Exception("Order ID not found");
        }

        Optional<ProductResponse> productById = productRepository.findById(orderPositionCreateRequest.productId());
        if (productById.isEmpty()) {
            throw new Exception("Product not found");
        }
        OrderPositionResponse orderPositionResponse = new OrderPositionResponse(
                orderId,
                orderPositionCreateRequest.productId(),
                orderPositionCreateRequest.quantity()
        );
        orderPositionRepository.save(orderPositionResponse);

        return orderPositionResponse;
    }

}
