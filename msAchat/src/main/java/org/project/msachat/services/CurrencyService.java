package org.project.msachat.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class CurrencyService {

    @Value("${api.exchangerate.url}")
    private String apiUrl;

    public double convertTo(String currency, double amount) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            Map response = restTemplate.getForObject(apiUrl, Map.class);

            if (response == null || !response.containsKey("rates")) {
                throw new RuntimeException("Impossible de récupérer les taux de change.");
            }

            Map<String, Double> rates = (Map<String, Double>) response.get("rates");
            Double rate = rates.get(currency.toUpperCase());

            if (rate == null) {
                throw new RuntimeException("Devise non trouvée : " + currency);
            }

            return amount * rate;
        } catch (Exception e) {
            System.err.println("Erreur lors de la conversion : " + e.getMessage());
            return amount;
        }
    }
}
