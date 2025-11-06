@navegacion
Feature: Proceso de compra en línea
  Como cliente
  Quiero poder comprar productos del inventario
  Para satisfacer mis necesidades de compra

  Scenario Outline: Compra exitosa de productos desde el inventario
    Given que el usuario ha iniciado sesión en la tienda
    And se encuentra en la página de inventario
    When selecciona el producto "<producto>"
    And agrega el producto al carrito de compras
    And procede al checkout
    And ingresa los datos de envío:
      | Nombre    | "<nombre>"    |
      | Apellido  | "<apellido>"  |
      | Zip | "<Zip>" |
    Then debería ver un mensaje de confirmación de compra exitosa

    Examples:
      | producto           | nombre  | apellido | Zip        |
      | Sauce Labs Backpack| Juan    | Pérez    | 1111 |
      | Sauce Labs Bike Light| María  | González | 1112  |