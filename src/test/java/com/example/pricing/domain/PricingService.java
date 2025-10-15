package com.example.pricing.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class PricingService {

    public static final class Line {
        public final String name;
        public final BigDecimal unitPrice;
        public final int qty;

        public Line(String name, BigDecimal unitPrice, int qty) {
            this.name = name;
            this.unitPrice = unitPrice;
            this.qty = qty;
        }

        public BigDecimal lineTotal() {
            return unitPrice.multiply(BigDecimal.valueOf(qty));
        }
    }

    private final List<Line> lines = new ArrayList<>();
    private BigDecimal percentDiscount = BigDecimal.ZERO; // 0.10 = 10%
    private final Map<String, BigDecimal> coupons = new HashMap<>();
    private BigDecimal couponAmount = BigDecimal.ZERO; // valor del cupón aplicado

    public void clear() {
        lines.clear();
        percentDiscount = BigDecimal.ZERO;
        coupons.clear();
        couponAmount = BigDecimal.ZERO;
    }

    public void addLine(String name, BigDecimal unitPrice, int qty) {
        // Validar qty > 0 y price >= 0
        if (qty <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0, recibido: " + qty);
        }
        if (unitPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio debe ser mayor o igual a 0, recibido: " + unitPrice);
        }
        lines.add(new Line(name, unitPrice, qty));
    }

    public void setPercentDiscount(BigDecimal pct) {
        // pct expresado como fracción: 0.10 = 10%
        if (pct.compareTo(BigDecimal.ZERO) < 0 || pct.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("Descuento inválido (0..1): " + pct);
        }
        this.percentDiscount = pct;
    }

    public void loadCoupons(Map<String, BigDecimal> policy) {
        coupons.clear();
        coupons.putAll(policy);
    }

    public void applyCoupon(String code) {
        BigDecimal value = coupons.get(code);
        if (value == null) {
            throw new NoSuchElementException("Cupón no encontrado: " + code);
        }
        this.couponAmount = value;
    }

    public BigDecimal subtotal() {
        return lines.stream()
                .map(Line::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal total() {
        BigDecimal sub = subtotal();
        BigDecimal disc = sub.multiply(percentDiscount).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = sub.subtract(disc).subtract(couponAmount);
        if (total.compareTo(BigDecimal.ZERO) < 0) {
            total = BigDecimal.ZERO;
        }
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    // Métodos adicionales para testing y debugging
    public int getLineCount() {
        return lines.size();
    }

    public BigDecimal getPercentDiscount() {
        return percentDiscount;
    }

    public BigDecimal getCouponAmount() {
        return couponAmount;
    }

    public boolean hasCoupon(String code) {
        return coupons.containsKey(code);
    }
}
