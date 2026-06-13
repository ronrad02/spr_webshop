package eu.bytebeats.backend.repositories;

import eu.bytebeats.backend.model.customer.CustomerCreateRequest;
import eu.bytebeats.backend.model.customer.CustomerResponse;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class CustomerRepository {

    private final List<CustomerResponse> customer = new ArrayList<>();

    public CustomerRepository() {
        customer.add(
                new CustomerResponse("1", "Herbert", "Brösel", "hb@gmx.de")
        );
        customer.add(
                new CustomerResponse(UUID.randomUUID().toString(), "Lisa", "Floh", "lf@gmx.de")
        );
        customer.add(
                new CustomerResponse(UUID.randomUUID().toString(), "Wilhelm", "Fred", "wf@gmx.de")
        );
    }

    public List<CustomerResponse> findAll() {
        return customer;
    }

    public Optional<CustomerResponse> findById(String id) {
        return customer.stream().filter(c -> c.id().equals(id)).findFirst();
    }

    public boolean removeById(String id) {
        return customer.removeIf(c -> c.id().equals(id));
    }

    public CustomerResponse add(CustomerCreateRequest customerCreateRequest) {
        CustomerResponse customerResponse = new CustomerResponse(
                UUID.randomUUID().toString(),
                customerCreateRequest.firstName(),
                customerCreateRequest.lastName(),
                customerCreateRequest.email()
        );
        customer.add(customerResponse);
        return customerResponse;
    }

}
