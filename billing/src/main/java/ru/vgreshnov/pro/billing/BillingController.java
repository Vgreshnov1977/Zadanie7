package ru.vgreshnov.pro.billing;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import ru.vgreshnov.pro.product.Product;

import java.util.List;

@RestController
@RequestMapping("/billing")
public class BillingController {
    RestClient restClient = RestClient.create("http://localhost:8081");

    @PatchMapping("/pay")
    public void updateBalance(@RequestParam("acc") String acc, @RequestParam("balance") Double balance) {
        restClient.patch()
                .uri(uriBuilder -> uriBuilder
                        .path("/products/billing")
                        .queryParam("acc", acc)
                        .queryParam("balance", balance)
                        .build())
                .retrieve()
                .body(String.class);
    }

    @GetMapping("/find")
    public List<Product> findAllByName(@RequestParam("name") String name) {
        List<Product> responseBody = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/products/findAllByName")
                        .queryParam("name", name)
                        .build())
                .retrieve()
                .body(List.class);
                //.toEntity(new ParameterizedTypeReference<>() {});
        System.out.println(responseBody);
        return responseBody;
    }
}
