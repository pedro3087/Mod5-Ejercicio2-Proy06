package com.example.pricing.steps;

import com.example.pricing.domain.PricingService;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.*;
import org.assertj.core.api.Assertions;

import java.math.BigDecimal;
import java.util.*;

public class PricingSteps {

    private final PricingService svc = new PricingService();
    private Exception lastException;

    @ParameterType("-?\\d+(?:\\.\\d+)?%")
    public BigDecimal porcentaje(String s) {
        // "10%" -> 0.10, "-10%" -> -0.10
        String number = s.substring(0, s.length() - 1);
        return new BigDecimal(number).movePointLeft(2);
    }

    @Given("un carrito vacío")
    public void un_carrito_vacio() {
        svc.clear();
    }

    @When("agrego los productos:")
    public void agrego_los_productos(DataTable table) {
        try {
            List<Map<String, String>> rows = table.asMaps();
            for (Map<String, String> r : rows) {
                String nombre = r.get("nombre");
                BigDecimal precio = new BigDecimal(r.get("precio"));
                int qty = Integer.parseInt(r.get("cantidad"));
                svc.addLine(nombre, precio, qty);
            }
            lastException = null; // Limpiar excepción previa si la operación fue exitosa
        } catch (Exception e) {
            lastException = e;
        }
    }

    @And("aplico un descuento {porcentaje}")
    public void aplico_un_descuento(BigDecimal pct) {
        try {
            svc.setPercentDiscount(pct);
            lastException = null; // Limpiar excepción previa si la operación fue exitosa
        } catch (Exception e) {
            lastException = e;
        }
    }

    @And("la política de cupones es:")
    public void politica_de_cupones(String docstring) {
        try {
            // Formato:
            // CODE = amount
            // Líneas con # o vacías se ignoran
            Map<String, BigDecimal> map = new HashMap<>();
            for (String line : docstring.split("\\R")) {
                String t = line.trim();
                if (t.isEmpty() || t.startsWith("#")) continue;
                String[] parts = t.split("=");
                if (parts.length == 2) {
                    String code = parts[0].trim();
                    BigDecimal amount = new BigDecimal(parts[1].trim());
                    map.put(code, amount);
                }
            }
            svc.loadCoupons(map);
            lastException = null; // Limpiar excepción previa si la operación fue exitosa
        } catch (Exception e) {
            lastException = e;
        }
    }

    @And("aplico el cupón {string}")
    public void aplico_el_cupon(String code) {
        try {
            svc.applyCoupon(code);
            lastException = null; // Limpiar excepción previa si la operación fue exitosa
        } catch (Exception e) {
            lastException = e;
        }
    }

    @Then("el subtotal debe ser {bigdecimal}")
    public void el_subtotal_debe_ser(BigDecimal esperado) {
        Assertions.assertThat(svc.subtotal()).isEqualByComparingTo(esperado);
    }

    @Then("el total debe ser {bigdecimal}")
    public void el_total_debe_ser(BigDecimal esperado) {
        Assertions.assertThat(svc.total()).isEqualByComparingTo(esperado);
    }

    @Then("debe lanzar un error de validación")
    public void debe_lanzar_un_error_de_validacion() {
        Assertions.assertThat(lastException)
                .isNotNull()
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Then("debe lanzar un error de cupón no encontrado")
    public void debe_lanzar_un_error_de_cupon_no_encontrado() {
        Assertions.assertThat(lastException)
                .isNotNull()
                .isInstanceOf(NoSuchElementException.class);
    }

    @Then("debe lanzar un error de descuento inválido")
    public void debe_lanzar_un_error_de_descuento_invalido() {
        Assertions.assertThat(lastException)
                .isNotNull()
                .isInstanceOf(IllegalArgumentException.class);
    }
}
