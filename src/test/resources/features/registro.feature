# author: Alejandro Ayala
# language: es

Característica: Registro de usuario en bonite

  Antecedentes:
    Dado que "Usuario" ingresa al sitio de bonite

  @RegistroExitoso
  Escenario: Registro exitoso de usuario
    Cuando el usuario se registra con los siguientes datos:
      | identificacion | nombre   | apellido | email            | password |
      | 1007773368     | Alejandro| Ayala    | alejitoayalas2015@gmail.com   | Alejoyag27*   |
    Entonces debería ver el mensaje "Registro exitoso"
