Feature: Cálculo de precios con descuentos y cupones
  Para ofrecer promociones
  Como negocio
  Quiero calcular totales con reglas claras y redondeo correcto

  Background:
    Given un carrito vacío

  Scenario: Subtotal sin descuentos
    When agrego los productos:
      | nombre | precio | cantidad |
      | Libro  | 199.90 | 2        |
      | Pluma  | 29.99  | 3        |
    Then el subtotal debe ser 489.77
    And el total debe ser 489.77

  Scenario Outline: Descuento porcentual aplicado al subtotal
    When agrego los productos:
      | nombre   | precio | cantidad |
      | Cuaderno | 89.50  | <qty>    |
    And aplico un descuento <pct>
    Then el subtotal debe ser <subtotal>
    And el total debe ser <total>

    Examples:
      | qty | pct  | subtotal | total  |
      | 2   | 10%  | 179.00   | 161.10 |
      | 3   | 25%  | 268.50   | 201.37 |

  Scenario: Cupón con política por DocString
    When agrego los productos:
      | nombre    | precio | cantidad |
      | Mochila   | 799.00 | 1        |
      | Lapicera  | 59.90  | 2        |
    And la política de cupones es:
      """
      CUP10 = 10.00
      CUP25 = 25.00
      # Comentarios y líneas en blanco se ignoran.
      """
    And aplico el cupón "CUP25"
    Then el subtotal debe ser 918.80
    And el total debe ser 893.80

  Scenario: No permitir total negativo
    When agrego los productos:
      | nombre | precio | cantidad |
      | Sticker| 5.00   | 1        |
    And aplico un descuento 90%
    And la política de cupones es:
      """
      CUP10 = 10.00
      """
    And aplico el cupón "CUP10"
    Then el total debe ser 0.00

  Scenario: Validación de datos inválidos - cantidad negativa
    When agrego los productos:
      | nombre | precio | cantidad |
      | Libro  | 199.90 | -1       |
    Then debe lanzar un error de validación

  Scenario: Validación de datos inválidos - precio negativo
    When agrego los productos:
      | nombre | precio | cantidad |
      | Libro  | -199.90| 2        |
    Then debe lanzar un error de validación

  Scenario: Validación de datos inválidos - cupón inexistente
    When agrego los productos:
      | nombre | precio | cantidad |
      | Libro  | 199.90 | 2        |
    And la política de cupones es:
      """
      CUP10 = 10.00
      """
    And aplico el cupón "CUP99"
    Then debe lanzar un error de cupón no encontrado

  Scenario: Validación de datos inválidos - descuento mayor al 100%
    When agrego los productos:
      | nombre | precio | cantidad |
      | Libro  | 199.90 | 2        |
    And aplico un descuento 150%
    Then debe lanzar un error de descuento inválido

  Scenario: Validación de datos inválidos - cantidad cero
    When agrego los productos:
      | nombre | precio | cantidad |
      | Libro  | 199.90 | 0        |
    Then debe lanzar un error de validación

  Scenario: Validación de datos inválidos - cantidad negativa múltiple
    When agrego los productos:
      | nombre | precio | cantidad |
      | Libro  | 199.90 | -5       |
      | Pluma  | 29.99  | -2       |
    Then debe lanzar un error de validación

  Scenario: Validación de datos inválidos - precio negativo múltiple
    When agrego los productos:
      | nombre | precio | cantidad |
      | Libro  | -199.90| 2        |
      | Pluma  | -29.99 | 3        |
    Then debe lanzar un error de validación

  Scenario: Validación de datos inválidos - mezcla de datos válidos e inválidos
    When agrego los productos:
      | nombre | precio | cantidad |
      | Libro  | 199.90 | 2        |
      | Pluma  | -29.99 | 3        |
    Then debe lanzar un error de validación

  Scenario: Validación de datos inválidos - precio cero
    When agrego los productos:
      | nombre | precio | cantidad |
      | Libro  | 0.00   | 2        |
    Then el subtotal debe ser 0.00
    And el total debe ser 0.00

  Scenario: Validación de datos inválidos - descuento negativo
    When agrego los productos:
      | nombre | precio | cantidad |
      | Libro  | 199.90 | 2        |
    And aplico un descuento -10%
    Then debe lanzar un error de descuento inválido
