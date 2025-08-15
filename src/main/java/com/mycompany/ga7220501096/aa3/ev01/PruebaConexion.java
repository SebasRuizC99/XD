package com.mycompany.ga7220501096.aa3.ev01;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import util.HibernateUtil;

public class PruebaConexion {
    Session session;
    
    public void main(String[] args) {
        System.out.println("Iniciando prueba de conexión con Hibernate...");

        try {
            SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
            session = sessionFactory.openSession();

            System.out.println("✅ Conexión a la base de datos establecida correctamente.");

        } catch (Exception e) {
            System.out.println("❌ Error al conectar con la base de datos:");
            e.printStackTrace();
        }
    }
    
    
    public void CerrarSesion() {
        session.close();

    }
}

