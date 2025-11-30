package org.uv;

import java.io.Serializable;
import org.mindrot.jbcrypt.BCrypt;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import java.util.Optional;

@Named("loginBean")
@SessionScoped
public class LoginBean implements Serializable {

    private String username;
    private String password;
    private String confirmPassword;
    private boolean loggedIn;
    private Usuario usuarioActual;

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public boolean getLoggedin() {
        return loggedIn;
    }

    public void setLoggedin(boolean loggedIn) {
        this.loggedIn = loggedIn;
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public String login() {
        Optional<Usuario> optUsuario = usuarioDAO.buscarPorUsername(username);

        if (optUsuario.isPresent()) {
            Usuario usuario = optUsuario.get();
            if (BCrypt.checkpw(password, usuario.getPasswordHash())) {
                this.usuarioActual = usuario;
                this.password = null;
                return "index.xhtml?faces-redirect=true";
            } else {
                this.usuarioActual = null;
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Usuario o contraseña incorrectos."));
                return null;
            }
        } else {
            this.usuarioActual = null;
            return "login.xhtml?error=user_not_found";
        }
    }

    public String register() {
        if (!password.equals(confirmPassword)) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Las contraseñas no coinciden."));
            return null;
        }

        if (usuarioDAO.buscarPorUsername(username).isPresent()) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_WARN, "Advertencia", "El nombre de usuario ya existe."));
            return null;
        }

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setUsername(username);
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        nuevoUsuario.setPasswordHash(hashedPassword);

        boolean exito = usuarioDAO.registrar(nuevoUsuario);

        if (exito) {
            return "login.xhtml?faces-redirect=true";
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_FATAL, "Error",
                            "No se pudo crear el usuario. Intente más tarde."));
            return null;
        }
    }

    public String logout() {
        this.usuarioActual = null;
        return "login.xhtml?faces-redirect=true";
    }

    public boolean isLoggedIn() {
        return this.usuarioActual != null;
    }

    public String checkLogin() {
        if (!isLoggedIn()) {
            return "login.xhtml?faces-redirect=true";
        }
        return null;
    }

}
