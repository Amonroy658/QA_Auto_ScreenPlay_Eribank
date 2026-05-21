@Payment
Feature: Se desea realizar un pago en Eribank

  Background:
    Given que Nicolas desea abrir la aplicacion eribank
    When se ingresan credenciales correctamente
      | usuario | contrasena |
      | company | company    |

  Scenario: Se desea realizar un pago exitoso
    When  se realiza un pago con telefono "73773" nombre "dyydydj" monto 30 y pais "Greenland"

    Then podremos visualizar la pantalla de home y ver nuestro balance Your balance is: