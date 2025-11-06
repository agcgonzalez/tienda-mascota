Feature: Gestión completa del ciclo de vida de un usuario para garantizar integridad y consistencia de datos

Scenario Outline: Gestionar el ciclo de vida de un usuario para crear, verificar, actualizar y eliminar con confirmación final
  Given los datos iniciales para un usuario con "<id>", "<username>", "<firstName>", "<lastName>", "<email>", "<password>", "<phone>" y "<userStatus>"
  When creo el usuario mediante POST a /user con esos datos
  And consulto el usuario mediante GET a /user/"<username>" y recibo los datos iniciales esperados
  And actualizo el usuario mediante PUT a /user/"<username>" con id "<id_actualizado>", "<username_actualizado>", "<firstName_actualizado>", "<lastName_actualizado>", "<email_actualizado>", "<password_actualizado>", "<phone_actualizado>" y "<userStatus_actualizado>"
  And consulto el usuario actualizado mediante GET a /user/"<username_actualizado>" y verifico que los campos coinciden con los datos actualizados
  And elimino el usuario mediante DELETE a /user/"<username_actualizado>"
  Then el sistema confirma la eliminación con un mensaje de éxito y las consultas posteriores no devuelven el usuario eliminado

  Examples:
    | id | username  | firstName | lastName | email                    | password | phone      | userStatus | id_actualizado | username_actualizado | firstName_actualizado | lastName_actualizado | email_actualizado         | password_actualizado | phone_actualizado | userStatus_actualizado |
    | 10 | carlos123 | Carlos    | López    | carlos.lopez@email.com   | pass123  | 3105551234 | 1          | 10             | carlosUpdated        | Carlos Andrés         | López                | carlos.andres@email.com   | newPass456           | 3105556789        | 1                      |
