package org.project.msachat.services;

import org.project.msachat.dto.ProductDto;
import org.project.msachat.entities.Achat;
import org.project.msachat.repositories.AchatRep;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;

@Service
public class AchatServiceImp implements AchatService {

    private final AchatRep achatRep;
    private final CurrencyService currencyService;

    // ✅ injection dynamique de l’URL du microservice produit
    @Value("${service.product.url}")
    private String productServiceUrl;

    public AchatServiceImp(AchatRep achatRep, CurrencyService currencyService) {
        this.achatRep = achatRep;
        this.currencyService = currencyService;
    }

    @Override
    public Achat saveAchat(Achat achat) {
        RestTemplate restTemplate = new RestTemplate();

        double totalEuro = 0.0;
        for (Long productId : achat.getProductsId()) {
            ProductDto p = restTemplate.getForObject(
                    productServiceUrl + "/api/products/" + productId,
                    ProductDto.class
            );
            if (p != null) {
                totalEuro += p.getPrice();
            }
        }

        double totalConverted = currencyService.convertTo(achat.getCurrency(), totalEuro);
        achat.setTotal(totalConverted);
        achat.setDate(LocalDate.now());

        return achatRep.save(achat);
    }

    @Override
    public List<Achat> getAllAchats() {
        return achatRep.findAll();
    }

    @Override
    public Achat getAchat(Long id) {
        return achatRep.findById(id)
                .orElseThrow(() -> new RuntimeException("Achat not found"));
    }
}
