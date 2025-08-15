package com.mycompany.ga7220501096.aa3.ev01.dao;

import com.mycompany.ga7220501096.aa3.ev01.modelo.Usuario;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;



import java.util.List;

/**
 * Clase DAO para manejar operaciones CRUD de Usuario.
 */
public class UsuarioDAO {

    // Registrar un nuevo usuario
    public void registrar(Usuario usuario) {
        Transaction transaccion = null;
        try (Session sesion = HibernateUtil.getSessionFactory().openSession()) {
            transaccion = sesion.beginTransaction();
            sesion.persist(usuario);  // Hibernate 6 usa persist() en lugar de save()
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) transaccion.rollback();
            e.printStackTrace();
        }
    }

    // Buscar usuario por correo y contraseña (Login)
    public Usuario login(String correo, String contrasena) {
        try (Session sesion = HibernateUtil.getSessionFactory().openSession()) {
            Query<Usuario> consulta = sesion.createQuery(
                "FROM Usuario WHERE correo = :correo AND contrasena = :contrasena", Usuario.class);
            consulta.setParameter("correo", correo);
            consulta.setParameter("contrasena", contrasena);
            return consulta.uniqueResult();  // null si no existe
        }
    }

    // Actualizar datos del usuario
    public void actualizar(Usuario usuario) {
        Transaction transaccion = null;
        try (Session sesion = HibernateUtil.getSessionFactory().openSession()) {
            transaccion = sesion.beginTransaction();
            sesion.merge(usuario); // merge para actualizar
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) transaccion.rollback();
            e.printStackTrace();
        }
    }

    // Eliminar usuario
    public void eliminar(Usuario usuario) {
        Transaction transaccion = null;
        try (Session sesion = HibernateUtil.getSessionFactory().openSession()) {
            transaccion = sesion.beginTransaction();
            sesion.remove(usuario); // Hibernate 6 usa remove
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) transaccion.rollback();
            e.printStackTrace();
        }
    }

    // Listar todos los usuarios (opcional)
    public List<Usuario> listar() {
        try (Session sesion = HibernateUtil.getSessionFactory().openSession()) {
            return sesion.createQuery("FROM Usuario", Usuario.class).list();
        }
    }

    // Buscar por ID
    public Usuario buscarPorId(int id) {
        try (Session sesion = HibernateUtil.getSessionFactory().openSession()) {
            return sesion.get(Usuario.class, id);
        }
    }
}
