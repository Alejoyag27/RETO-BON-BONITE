# Alejandro Ayala
# language: es

Característica: Login de usuario

  @LoginExitoso
  Escenario: Login exitoso
    Dado que "Usuario" inicia sesion en el sitio web bonite
    Cuando el usuario inicia sesión con credenciales:
      | identificacion | password |
      | 1007773368     | Alejoyag27*   |
    Entonces el usuario debería ver su cuenta correctamente

  @EditarPerfil
  Escenario: Modificar datos del usuario
    Dado que "Usuario" inicia sesion en el sitio web bonite
    Cuando el usuario inicia sesión con credenciales:
      | identificacion | password |
      | 1007773368     | Alejoyag27*   |
    Y el usuario modifica sus datos personales
    Entonces los datos se actualizan correctamente