package eu.bytebeats.backend.repositories;

import eu.bytebeats.backend.model.ProductCreateRequest;
import eu.bytebeats.backend.model.ProductResponse;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class ProductRepository {

    private final List<ProductResponse> products = new ArrayList<>();

    public ProductRepository() {
        products.add(
                new ProductResponse(
                        "1",
                        "AMD Ryzen 9 5950X",
                        "ukgiuzg iugizgf",
                        79900,
                        Arrays.asList("AMD", "Processor")
                )
        );
        products.add(
                new ProductResponse(
                        "2",
                        "Intel Core i9-9900KF",
                        "ukgiuzg iugizgf esrt th",
                        37900,
                        Arrays.asList("Intel", "Processor")
                )
        );
        products.add(
                new ProductResponse(
                        "3",
                        "NVIDIA GeForce GTX 1080 Ti Black Edition 11GB",
                        "ukgiuzg rth iugizgf esrt th",
                        74900,
                        Arrays.asList("NVIDIA", "graphics")
                )
        );
    }

    public List<ProductResponse> findAll(String tag) {
        if (tag == null) return products;

        String lowerCaseTag = tag.toLowerCase();

        return products
                .stream()
                .filter(
                        p -> p.tags()
                        .stream()
                        .map(String::toLowerCase).toList()
                        .contains(lowerCaseTag)
                )
                .collect(Collectors.toList());
    }

    public Optional<ProductResponse> findById(String id) {
        return products.stream().filter(p -> p.id().equals(id)).findFirst();
    }

    public boolean removeById(String id) {
        return products.removeIf(p -> p.id().equals(id));
    }

    public ProductResponse add(ProductCreateRequest productRequest) {
        ProductResponse productResponse = new ProductResponse(
                UUID.randomUUID().toString(),
                productRequest.name(),
                productRequest.description(),
                productRequest.priceInCent(),
                productRequest.tags()
        );
        products.add(productResponse);
        return productResponse;
    }

}
