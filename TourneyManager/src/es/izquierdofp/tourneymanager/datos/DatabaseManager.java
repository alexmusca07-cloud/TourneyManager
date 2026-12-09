/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.datos;

/**
 *
 * @author AlexG
 */
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

public class DatabaseManager {

    private static String rutaBD = System.getProperty("user.home")
            + File.separator + ".tourneymanager"
            + File.separator + "tourneymanager.db";

    public static void setRutaBD(String ruta) {
        rutaBD = ruta;
    }

    public static Connection getConnection() throws SQLException {
        Connection conexion = DriverManager.getConnection("jdbc:sqlite:" + rutaBD);

        Statement st = conexion.createStatement();
        st.execute("PRAGMA foreign_keys = ON");
        st.close();

        return conexion;
    }

    public static void inicializar() {
        File carpeta = new File(rutaBD).getParentFile();

        if (carpeta != null) {
            carpeta.mkdirs();
        }

        try (Connection conexion = getConnection(); Statement st = conexion.createStatement()) {

            st.executeUpdate("CREATE TABLE IF NOT EXISTS juego ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "nombre TEXT NOT NULL UNIQUE)");

            st.executeUpdate("CREATE TABLE IF NOT EXISTS rol ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "nombre TEXT NOT NULL UNIQUE)");

            st.executeUpdate("CREATE TABLE IF NOT EXISTS equipo ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "nombre TEXT NOT NULL UNIQUE,"
                    + "ciudad TEXT NOT NULL,"
                    + "fundacion INTEGER NOT NULL CHECK (fundacion BETWEEN 1990 AND 2100),"
                    + "logo TEXT)");

            st.executeUpdate("CREATE TABLE IF NOT EXISTS torneo ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "nombre TEXT NOT NULL,"
                    + "juego_id INTEGER NOT NULL REFERENCES juego(id) ON DELETE RESTRICT,"
                    + "fecha TEXT NOT NULL,"
                    + "premio REAL NOT NULL CHECK (premio >= 0),"
                    + "online INTEGER NOT NULL DEFAULT 0 CHECK (online IN (0,1)))");

            st.executeUpdate("CREATE TABLE IF NOT EXISTS inscripcion ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "equipo_id INTEGER NOT NULL REFERENCES equipo(id) ON DELETE CASCADE,"
                    + "torneo_id INTEGER NOT NULL REFERENCES torneo(id) ON DELETE CASCADE,"
                    + "posicion INTEGER CHECK (posicion IS NULL OR posicion >= 1),"
                    + "UNIQUE (equipo_id, torneo_id))");

            st.executeUpdate("CREATE TABLE IF NOT EXISTS jugador ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "equipo_id INTEGER NOT NULL REFERENCES equipo(id) ON DELETE CASCADE,"
                    + "rol_id INTEGER NOT NULL REFERENCES rol(id) ON DELETE RESTRICT,"
                    + "nick TEXT NOT NULL UNIQUE,"
                    + "nombre TEXT NOT NULL,"
                    + "edad INTEGER NOT NULL CHECK (edad BETWEEN 14 AND 60))");

            ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM juego");
            rs.next();
            int cantidad = rs.getInt(1);
            rs.close();

            if (cantidad == 0) {
                insertarDatosPrueba(conexion);
            }

        } catch (SQLException e) {
            System.out.println("Error al inicializar la base de datos: " + e.getMessage());
        }
    }

    private static void insertarDatosPrueba(Connection conexion) throws SQLException {
        try (Statement st = conexion.createStatement()) {

            st.executeUpdate("INSERT INTO juego (nombre) VALUES "
                    + "('League of Legends'),"
                    + "('Valorant'),"
                    + "('Rocket League'),"
                    + "('EA Sports FC'),"
                    + "('Fortnite')");

            st.executeUpdate("INSERT INTO rol (nombre) VALUES "
                    + "('Capitán'),"
                    + "('Titular'),"
                    + "('Suplente'),"
                    + "('Entrenador')");

            st.executeUpdate("INSERT INTO equipo (nombre, ciudad, fundacion) VALUES "
                    + "('Equipo Norte','Zaragoza',2018),"
                    + "('Equipo Sur','Huesca',2019),"
                    + "('Equipo Este','Teruel',2020),"
                    + "('Equipo Oeste','Zaragoza',2017),"
                    + "('Equipo Azul','Huesca',2021),"
                    + "('Equipo Rojo','Teruel',2016),"
                    + "('Equipo Verde','Zaragoza',2022),"
                    + "('Equipo Negro','Huesca',2015)");

            st.executeUpdate("INSERT INTO jugador (equipo_id, rol_id, nick, nombre, edad) VALUES "
                    + "(1,1,'Norte01','Carlos Martín',21),"
                    + "(1,2,'Norte02','Pablo Ruiz',20),"
                    + "(1,3,'Norte03','David López',22),"
                    + "(2,1,'Sur01','Javier García',23),"
                    + "(2,2,'Sur02','Mario Pérez',19),"
                    + "(2,3,'Sur03','Daniel Sánchez',21),"
                    + "(3,1,'Este01','Adrián Gómez',20),"
                    + "(3,2,'Este02','Álvaro Díaz',22),"
                    + "(3,3,'Este03','Sergio Martín',24),"
                    + "(4,1,'Oeste01','Miguel Torres',25),"
                    + "(4,2,'Oeste02','Hugo Romero',20),"
                    + "(4,3,'Oeste03','Lucas Navarro',19),"
                    + "(5,1,'Azul01','Marcos Gil',21),"
                    + "(5,2,'Azul02','Diego Molina',23),"
                    + "(5,3,'Azul03','Alex Ruiz',20),"
                    + "(6,1,'Rojo01','Iván Castro',22),"
                    + "(6,2,'Rojo02','Samuel Ortiz',21),"
                    + "(6,3,'Rojo03','Raúl Martín',24),"
                    + "(7,1,'Verde01','Mario León',19),"
                    + "(7,2,'Verde02','Andrés Vega',20),"
                    + "(7,3,'Verde03','Óscar Gil',22),"
                    + "(8,1,'Negro01','Pablo Alonso',23),"
                    + "(8,2,'Negro02','Rubén Sanz',21),"
                    + "(8,3,'Negro03','Nicolás Ríos',20)");

            String fecha1 = LocalDate.now().minusDays(30).toString();
            String fecha2 = LocalDate.now().minusDays(15).toString();
            String fecha3 = LocalDate.now().plusDays(3).toString();
            String fecha4 = LocalDate.now().plusDays(15).toString();
            String fecha5 = LocalDate.now().plusDays(30).toString();
            String fecha6 = LocalDate.now().plusDays(45).toString();

            st.executeUpdate("INSERT INTO torneo VALUES "
                    + "(1,'Torneo 1',1,'" + fecha1 + "',500,0),"
                    + "(2,'Torneo 2',2,'" + fecha2 + "',300,1),"
                    + "(3,'Torneo 3',3,'" + fecha3 + "',150,0),"
                    + "(4,'Torneo 4',4,'" + fecha4 + "',250,1),"
                    + "(5,'Torneo 5',5,'" + fecha5 + "',100,0),"
                    + "(6,'Torneo 6',1,'" + fecha6 + "',1000,1)");

            st.executeUpdate("INSERT INTO inscripcion (equipo_id, torneo_id, posicion) VALUES "
                    + "(1,1,1),"
                    + "(2,1,2),"
                    + "(3,1,3),"
                    + "(4,1,4),"
                    + "(5,1,5),"
                    + "(6,1,6),"
                    + "(7,1,7),"
                    + "(8,1,8),"
                    + "(1,2,3),"
                    + "(2,2,1),"
                    + "(3,2,2),"
                    + "(4,2,4),"
                    + "(5,2,5),"
                    + "(6,2,6),"
                    + "(7,2,7)");
        }
    }
}
