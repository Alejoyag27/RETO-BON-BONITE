# Alejandro Ayala
# language: es

@ComprasProductos
Característica: Compra de productos por categorías

  Esquema del escenario: Agregar producto al carrito desde diferentes categorías
    Dado que el "Usuario" navega a la tienda
    Cuando selecciona una categoria "<categoria>" y agrega un producto
    Entonces el producto se visualiza en el carrito

    Ejemplos:
      | categoria   |
      | Zapatos     |
      | Bolsos      |
      | Cinturones  |
      | Accesorios  |