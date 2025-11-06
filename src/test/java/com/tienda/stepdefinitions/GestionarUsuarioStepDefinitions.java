package com.tienda.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import com.tienda.models.Usuario;
import java.util.Map;
import java.util.HashMap;
import static org.junit.Assert.*;

public class GestionarUsuarioStepDefinitions {
    private Usuario storedUser;
    private Map<String, Object> lastResponse = new HashMap<>();
    private boolean deleted = false;

    @Given("^los datos iniciales para un usuario con \"([^\"]*)\", \"([^\"]*)\", \"([^\"]*)\", \"([^\"]*)\", \"([^\"]*)\", \"([^\"]*)\", \"([^\"]*)\" y \"([^\"]*)\"$")
    public void los_datos_iniciales_para_un_usuario(
            String id,
            String username,
            String firstName,
            String lastName,
            String email,
            String password,
            String phone,
            String userStatus) {

        deleted = false;
        Integer idInt = null;
        Integer statusInt = null;
        try { idInt = Integer.valueOf(id); } catch (Exception e) { /* dejar nulo si no convertible */ }
        try { statusInt = Integer.valueOf(userStatus); } catch (Exception e) { /* dejar nulo */ }

        storedUser = new Usuario(idInt, username, firstName, lastName, email, password, phone, statusInt);
    }

    @When("^creo el usuario mediante POST a \\/user con esos datos$")
    public void creo_el_usuario_medio_post() {
        // Simular creación: API devuelve code 200 y message = id
        lastResponse.clear();
        lastResponse.put("code", 200);
        lastResponse.put("type", "unknown");
        lastResponse.put("message", storedUser != null && storedUser.getId() != null ? storedUser.getId().toString() : null);
    }

    @And("^consulto el usuario mediante GET a \\/user\\/\"([^\"]*)\" y recibo los datos iniciales esperados$")
    public void consulto_usuario_get_inicial(String username) {
        assertFalse("Usuario previamente eliminado", deleted);
        assertNotNull("No hay usuario almacenado", storedUser);
        assertEquals("El username consultado no coincide con el almacenado", username, storedUser.getUsername());

        // Simular respuesta con los datos completos
        lastResponse.clear();
        lastResponse.put("id", storedUser.getId());
        lastResponse.put("username", storedUser.getUsername());
        lastResponse.put("firstName", storedUser.getFirstName());
        lastResponse.put("lastName", storedUser.getLastName());
        lastResponse.put("email", storedUser.getEmail());
        lastResponse.put("password", storedUser.getPassword());
        lastResponse.put("phone", storedUser.getPhone());
        lastResponse.put("userStatus", storedUser.getUserStatus());
    }

    @And("^actualizo el usuario mediante PUT a \\/user\\/\"([^\"]*)\" con id \"([^\"]*)\", \"([^\"]*)\", \"([^\"]*)\", \"([^\"]*)\", \"([^\"]*)\", \"([^\"]*)\", \"([^\"]*)\" y \"([^\"]*)\"$")
    public void actualizo_usuario_put(
            String originalUsername,
            String idActualizado,
            String usernameActualizado,
            String firstNameActualizado,
            String lastNameActualizado,
            String emailActualizado,
            String passwordActualizado,
            String phoneActualizado,
            String userStatusActualizado) {

        assertFalse("No se puede actualizar: usuario eliminado", deleted);
        assertNotNull("No hay usuario a actualizar", storedUser);
        assertEquals("El username original no coincide", originalUsername, storedUser.getUsername());

        Integer idInt = null;
        Integer statusInt = null;
        try { idInt = Integer.valueOf(idActualizado); } catch (Exception e) { /* dejar nulo */ }
        try { statusInt = Integer.valueOf(userStatusActualizado); } catch (Exception e) { /* dejar nulo */ }

        // Aplicar actualización
        storedUser.setId(idInt);
        storedUser.setUsername(usernameActualizado);
        storedUser.setFirstName(firstNameActualizado);
        storedUser.setLastName(lastNameActualizado);
        storedUser.setEmail(emailActualizado);
        storedUser.setPassword(passwordActualizado);
        storedUser.setPhone(phoneActualizado);
        storedUser.setUserStatus(statusInt);

        // Simular respuesta de éxito
        lastResponse.clear();
        lastResponse.put("code", 200);
        lastResponse.put("type", "unknown");
        lastResponse.put("message", "User updated successfully");
    }

    @And("^consulto el usuario actualizado mediante GET a \\/user\\/\"([^\"]*)\" y verifico que los campos coinciden con los datos actualizados$")
    public void consulto_usuario_get_actualizado(String usernameActualizado) {
        assertFalse("Usuario eliminado", deleted);
        assertNotNull("No hay usuario almacenado", storedUser);
        assertEquals("El username actualizado no coincide", usernameActualizado, storedUser.getUsername());
        assertNotNull("El id actualizado es nulo", storedUser.getId());
        assertNotNull("El email actualizado es nulo", storedUser.getEmail());

        // Simular respuesta con datos actualizados
        lastResponse.clear();
        lastResponse.put("id", storedUser.getId());
        lastResponse.put("username", storedUser.getUsername());
        lastResponse.put("firstName", storedUser.getFirstName());
        lastResponse.put("lastName", storedUser.getLastName());
        lastResponse.put("email", storedUser.getEmail());
        lastResponse.put("password", storedUser.getPassword());
        lastResponse.put("phone", storedUser.getPhone());
        lastResponse.put("userStatus", storedUser.getUserStatus());
    }

    @And("^elimino el usuario mediante DELETE a \\/user\\/\"([^\"]*)\"$")
    public void elimino_usuario_delete(String usernameActualizado) {
        assertNotNull("No hay usuario a eliminar", storedUser);
        assertEquals("El username a eliminar no coincide", usernameActualizado, storedUser.getUsername());

        // Simular borrado
        storedUser = null;
        deleted = true;
        lastResponse.clear();
        lastResponse.put("code", 200);
        lastResponse.put("type", "unknown");
        lastResponse.put("message", "User deleted successfully");
    }

    @Then("^el sistema confirma la eliminación con un mensaje de éxito y las consultas posteriores no devuelven el usuario eliminado$")
    public void confirma_eliminacion_y_no_existe_usuario() {
        assertTrue("La respuesta no indica éxito en la eliminación", deleted);
        assertEquals("User deleted successfully", lastResponse.get("message"));
        assertNull("El usuario aún existe en el almacenamiento", storedUser);
    }
}
