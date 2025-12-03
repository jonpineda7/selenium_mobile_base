Feature: Registro Zcil

  Background: Cargar Zcil y abrir App
    Given Cargar Zcil
    When open App Android Browserstack

  @RegressionMiddle
  Scenario: MOBILE-1 Registro Camión
    Then Ingresar Email y Contraseña