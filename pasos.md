# Pasos para completar el Ejercicio 2 - Precios y descuentos con BDD

## Objetivo
Implementar un sistema de cálculo de precios con descuentos y cupones usando Cucumber BDD, con DataTables, ParameterType personalizados, DocString para políticas y escenarios negativos.

## Estructura del proyecto
- Reutilizar el `pom.xml` existente
- Crear nueva estructura para el módulo de pricing
- Implementar 1 feature, 1 runner, 1 clase de dominio y 1 clase de steps

## Pasos a ejecutar

### 1. Actualizar dependencias en pom.xml
- [ ] Agregar dependencias de Cucumber al pom.xml:
  - `cucumber-java` (versión 7.18.0)
  - `cucumber-junit-platform-engine` (versión 7.18.0)
  - `assertj-core` (versión 3.24.2)
- [ ] Verificar que las dependencias existentes sean compatibles

### 2. Crear estructura de directorios
- [ ] Crear directorio `src/test/resources/features/`
- [ ] Crear directorio `src/test/java/com/example/pricing/`
- [ ] Crear subdirectorios:
  - `src/test/java/com/example/pricing/domain/`
  - `src/test/java/com/example/pricing/steps/`
  - `src/test/java/com/example/pricing/runner/`

### 3. Crear el archivo de feature
- [ ] Crear `src/test/resources/features/pricing.feature`
- [ ] Implementar la feature completa con:
  - Background para carrito vacío
  - Scenario: Subtotal sin descuentos
  - Scenario Outline: Descuento porcentual aplicado al subtotal
  - Scenario: Cupón con política por DocString
  - Scenario: No permitir total negativo
  - Scenario negativo: Validación de datos inválidos

### 4. Implementar la clase de dominio
- [ ] Crear `src/test/java/com/example/pricing/domain/PricingService.java`
- [ ] Implementar la clase Line con:
  - Campos: name, unitPrice, qty
  - Método lineTotal()
- [ ] Implementar PricingService con:
  - Lista de líneas
  - Descuento porcentual
  - Mapa de cupones
  - Métodos: clear(), addLine(), setPercentDiscount(), loadCoupons(), applyCoupon()
  - Métodos de cálculo: subtotal(), total()
  - Validaciones y redondeo a 2 decimales

### 5. Implementar la clase de steps
- [ ] Crear `src/test/java/com/example/pricing/steps/PricingSteps.java`
- [ ] Implementar ParameterType personalizado para porcentajes
- [ ] Implementar steps para:
  - Given: un carrito vacío
  - When: agrego los productos (DataTable)
  - And: aplico un descuento (porcentaje)
  - And: la política de cupones es (DocString)
  - And: aplico el cupón
  - Then: el subtotal debe ser (BigDecimal)
  - Then: el total debe ser (BigDecimal)
- [ ] Agregar validaciones para datos inválidos

### 6. Crear el runner de Cucumber
- [ ] Crear `src/test/java/com/example/pricing/runner/CucumberTest.java`
- [ ] Configurar el runner con:
  - Suite annotation
  - IncludeEngines("cucumber")
  - SelectClasspathResource("features")
  - ConfigurationParameter para glue
  - ConfigurationParameter para plugins (pretty, html, json)

### 7. Agregar escenario negativo adicional
- [ ] Extender el feature con escenario para validar:
  - Cantidad negativa o cero
  - Precio negativo
  - Cupón inexistente
  - Descuento mayor al 100%

### 8. Verificar configuración de Maven
- [ ] Asegurar que el plugin surefire incluya los tests de Cucumber
- [ ] Verificar que los reportes se generen correctamente

### 9. Ejecutar pruebas y validar
- [ ] Ejecutar `mvn clean test`
- [ ] Verificar que todos los escenarios pasen
- [ ] Revisar reportes generados en `target/cucumber-report/`
- [ ] Validar cálculos de redondeo
- [ ] Verificar manejo de casos negativos

### 10. Documentación y limpieza
- [ ] Verificar que todos los TODOs estén implementados
- [ ] Asegurar que el código siga las mejores prácticas
- [ ] Validar que los reportes HTML sean legibles
- [ ] Confirmar que la estructura del proyecto sea clara

## Criterios de aceptación a validar
- [ ] Subtotal = suma de líneas (precio × cantidad)
- [ ] Descuento porcentual se aplica al subtotal
- [ ] Cupones se aplican según política definida en DocString
- [ ] Total = subtotal - descuento - cupón
- [ ] Redondeo a 2 decimales con HALF_UP
- [ ] Total nunca es negativo (mínimo 0.00)
- [ ] Scenario Outline funciona con diferentes datos
- [ ] Casos negativos lanzan excepciones apropiadas
- [ ] Reportes se generan correctamente

## Archivos a crear/modificar
1. `pom.xml` - Agregar dependencias de Cucumber
2. `src/test/resources/features/pricing.feature` - Feature file
3. `src/test/java/com/example/pricing/domain/PricingService.java` - Lógica de negocio
4. `src/test/java/com/example/pricing/steps/PricingSteps.java` - Step definitions
5. `src/test/java/com/example/pricing/runner/CucumberTest.java` - Test runner

## Comandos de ejecución
- `mvn clean test` - Ejecutar todas las pruebas
- `mvn test -Dtest=CucumberTest` - Ejecutar solo las pruebas de pricing
- Abrir `target/cucumber-report/pricing.html` para ver reporte detallado
