Feature: Login en The Internet

  Background:
    Given estoy en la página de login

  @smoke
  Scenario Outline: Intento de login con distintos datos
    When ingreso el usuario "<user>" y la contraseña "<pass>"
    And presiono el botón de login
    Then debería ver el mensaje "<expected>"

    Examples:
      | user     | pass          | expected                       |
      | tomsmith | SuperSecret!  | Your password is invalid!      |
      | tomsmith | wrong         | Your password is invalid!      |
      | wrong    | SuperSecret!  | Your username is invalid!      |
      |          |               | Your username is invalid!      |
