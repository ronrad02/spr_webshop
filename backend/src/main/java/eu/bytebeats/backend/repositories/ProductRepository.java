package eu.bytebeats.backend.repositories;

import eu.bytebeats.backend.model.ProductResponse;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ProductRepository {

    public List<ProductResponse> findAllProducts(String tag) {

        List<ProductResponse> products = new ArrayList<>();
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

        if (tag == null) {
            return products;
        }
        List<ProductResponse> filtered = new ArrayList<>();
        for (ProductResponse p : products) {
            if (lowercase(p.tags()).contains(tag.toLowerCase())) {
                filtered.add(p);
            }
        }
        return filtered;

    }

    private List<String> lowercase(List<String> tags) {
        List<String> lowercaseTags = new ArrayList<>();
        for (String tag : tags) {
            lowercaseTags.add(tag.toLowerCase());
        }
        return lowercaseTags;
    }

}
