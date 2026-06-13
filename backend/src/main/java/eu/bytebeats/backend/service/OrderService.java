package eu.bytebeats.backend.service;

import eu.bytebeats.backend.exceptions.IdNotFoundException;
import eu.bytebeats.backend.exceptions.WebshopException;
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
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;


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
            throw new IdNotFoundException("Customer ID " + orderCreateRequest.customerId() + " not found", HttpStatus.NOT_FOUND);
        }
        return orderRepository.save(orderCreateRequest);
    }

    public void createNewPositionForOrder(String orderId, OrderPositionCreateRequest orderPositionCreateRequest) throws Exception {
        Optional<OrderResponse> orderResponse = orderRepository.findById(orderId);
        if (orderResponse.isEmpty()) {
            throw new IdNotFoundException("Order ID " + orderId + " not found", HttpStatus.NOT_FOUND);
        }

        Optional<ProductResponse> productById = productRepository.findById(orderPositionCreateRequest.productId());
        if (productById.isEmpty()) {
            throw new WebshopException("Product " + orderPositionCreateRequest.productId() + " not found", HttpStatus.NOT_FOUND);

        }
        OrderPositionResponse orderPositionResponse = new OrderPositionResponse(
                orderId,
                orderPositionCreateRequest.productId(),
                orderPositionCreateRequest.quantity()
        );
        orderPositionRepository.save(orderPositionResponse);

    }

}
