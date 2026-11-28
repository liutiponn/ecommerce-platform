package md.impact.ecommerce.services;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.springframework.stereotype.Service;

import md.impact.ecommerce.entities.Product;
import md.impact.ecommerce.pricing.DiscountStrategy;

@Service
public class DiscountService {

    private final List<DiscountStrstegy> strstegies;

    public DiscountService(List<DiscountStrstegy> strstegies) {this.strstegies = strstegies;}
    public BigDecimal finalPriceFor(Product product) {}
}