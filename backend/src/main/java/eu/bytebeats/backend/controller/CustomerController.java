package eu.bytebeats.backend.controller;

import eu.bytebeats.backend.model.customer.CustomerCreateRequest;
import eu.bytebeats.backend.model.customer.CustomerResponse;
import eu.bytebeats.backend.repositories.CustomerRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class CustomerController {

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping("/customers")
    public List<CustomerResponse> getAllCustomers() {
        return customerRepository.findAll();
    }

    @GetMapping("/customers/{id}")
    public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable String id) {
        Optional<CustomerResponse> customerResponse = customerRepository.findById(id);
        return customerResponse.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/customers/{id}")
    public ResponseEntity<Void> removeCustomer(@PathVariable String id) {
        boolean isRemoved = customerRepository.removeById(id);
        return isRemoved ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @PostMapping("/customers")
    public CustomerResponse createCustomer(@RequestBody CustomerCreateRequest customerCreateRequest) {
        return customerRepository.add(customerCreateRequest);
    }

}
