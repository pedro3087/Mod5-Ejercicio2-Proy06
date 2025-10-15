# Ejercicio 2 - Precios y descuentos con BDD - COMPLETADO ✅

## Resumen del Proyecto
Sistema de cálculo de precios con descuentos y cupones implementado usando Cucumber BDD, con DataTables, ParameterType personalizados, DocString para políticas y escenarios negativos.

## Estructura del Proyecto
```
src/test/
├── resources/
│   └── features/
│       └── pricing.feature          # Feature file con 15 escenarios
└── java/com/example/pricing/
    ├── domain/
    │   └── PricingService.java      # Lógica de negocio
    ├── steps/
    │   └── PricingSteps.java        # Step definitions
    └── runner/
        └── CucumberTest.java        # Test runner
```

## Características Implementadas

### ✅ Criterios de Aceptación Cumplidos
- **Subtotal**: Suma de líneas (precio × cantidad)
- **Descuento porcentual**: Aplicado al subtotal
- **Cupones**: Con política definida en DocString
- **Total**: Subtotal - descuento - cupón
- **Redondeo**: A 2 decimales con HALF_UP
- **Total mínimo**: Nunca negativo (mínimo 0.00)
- **Scenario Outline**: Con diferentes porcentajes/cantidades
- **Escenarios negativos**: Validaciones de error

### ✅ Tecnologías Utilizadas
- **Cucumber 7.18.0** - Framework BDD
- **JUnit 5** - Test runner
- **AssertJ 3.24.2** - Assertions expresivas
- **Maven** - Gestión de dependencias
- **BigDecimal** - Precisión decimal

### ✅ Escenarios Implementados (15 total)

#### Escenarios Positivos (5):
1. **Subtotal sin descuentos** - Cálculo básico
2. **Descuento porcentual** - Scenario Outline con 2 ejemplos
3. **Cupón con DocString** - Políticas de cupones
4. **No permitir total negativo** - Protección contra valores negativos
5. **Precio cero** - Productos gratuitos

#### Escenarios Negativos (10):
1. **Cantidad negativa** - IllegalArgumentException
2. **Precio negativo** - IllegalArgumentException
3. **Cupón inexistente** - NoSuchElementException
4. **Descuento > 100%** - IllegalArgumentException
5. **Cantidad cero** - IllegalArgumentException
6. **Cantidad negativa múltiple** - IllegalArgumentException
7. **Precio negativo múltiple** - IllegalArgumentException
8. **Mezcla válido/inválido** - IllegalArgumentException
9. **Descuento negativo** - IllegalArgumentException

### ✅ Validaciones de Redondeo
- **Caso 1**: 199.90 × 2 + 29.99 × 3 = 489.77 ✓
- **Caso 2**: 89.50 × 2 = 179.00, descuento 10% = 161.10 ✓
- **Caso 3**: 89.50 × 3 = 268.50, descuento 25% = 201.37 ✓

## Resultados de Pruebas
- ✅ **15 escenarios ejecutados** - 100% éxito
- ✅ **0 fallos, 0 errores** - Todos los tests pasan
- ✅ **Tiempo de ejecución**: ~1 segundo
- ✅ **Reportes generados**: HTML (994KB) y JSON

## Comandos de Ejecución
```bash
# Ejecutar solo tests de pricing
mvn test -Dtest=CucumberTest

# Ejecutar todos los tests
mvn clean test

# Ver reportes
# Abrir: target/cucumber-report/pricing.html
```

## Archivos Generados
- `target/cucumber-report/pricing.html` - Reporte visual detallado
- `target/cucumber-report/pricing.json` - Para integración CI/CD
- `target/surefire-reports/` - Reportes Maven estándar

## Calidad del Código
- ✅ **Sin errores de linting**
- ✅ **Sin TODOs pendientes**
- ✅ **Código limpio y bien documentado**
- ✅ **Sigue mejores prácticas de BDD**
- ✅ **Estructura clara y mantenible**

## Conclusión
El proyecto está **100% completo** y funcional. Todos los criterios de aceptación han sido implementados y validados. El sistema maneja correctamente los cálculos de precios, descuentos, cupones y redondeo, con validaciones robustas para casos de error.

---
*Proyecto completado el 15 de octubre de 2025*
