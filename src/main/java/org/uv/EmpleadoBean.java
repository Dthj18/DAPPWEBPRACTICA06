package org.uv;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("empleadoBean")
@ViewScoped
public class EmpleadoBean implements Serializable {
    private Empleado seleccionado;
    private List<Empleado> listaEmpleados;
    private EmpleadoDAO dao = new EmpleadoDAO();

    public EmpleadoBean() {
        seleccionado = new Empleado();
        cargarEmpleados();
    }

    public void cargarEmpleados() {
        listaEmpleados = dao.listarTodos();
    }

    public void nuevo() {
        seleccionado = new Empleado();
    }

    public void guardar() {
        if (seleccionado.getClave() == null) {
            dao.insertar(seleccionado);
        } else {
            dao.actualizar(seleccionado);
        }
        cargarEmpleados();
    }

    public void limpiar() {
        seleccionado = new Empleado();
    }

    public void editar(Empleado emp) {
        this.seleccionado = emp;
    }

    public void eliminar(Long clave) {
        dao.eliminar(clave);
        cargarEmpleados();
    }

    public void confirmarEliminar() {
        FacesContext fc = FacesContext.getCurrentInstance();
        try {
            dao.eliminar(seleccionado.getClave());
            fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Eliminado", "Empleado eliminado"));
        } catch (Exception e) {
            fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", e.getMessage()));
        }
        cargarEmpleados();
        seleccionado = new Empleado();
    }

    public Empleado getSeleccionado() {
        return seleccionado;
    }

    public void setSeleccionado(Empleado seleccionado) {
        this.seleccionado = seleccionado;
    }

    public List<Empleado> getListaEmpleados() {
        return listaEmpleados;
    }

    public void setListaEmpleados(List<Empleado> listaEmpleados) {
        this.listaEmpleados = listaEmpleados;
    }
}
