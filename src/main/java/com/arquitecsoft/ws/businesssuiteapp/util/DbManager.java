/*
 * Arquitecsoft SAS
 * Web Service ARQLEM
 * Autor andresfe
 */
package com.arquitecsoft.ws.businesssuiteapp.util;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author Héctor Daniel Ramirez
 */
public class DbManager {

    static final String TAG = DbManager.class.getSimpleName();

    public static Connection getConnection(String serverName) {
        Connection con = null;
        try {
            //GestionProperties properties = new GestionProperties();
            //String datosProp[] = properties.getProperties();
            
            InitialContext ic = new InitialContext();
            DataSource ds = (DataSource) ic.lookup(serverName);
            con = ds.getConnection();
            
        } catch (NamingException ex) {
            Util.log(TAG, "getConection ERROR, No se pudo crear una conexión a la base de datos. " + ex + ", Explanation: " + ex.getExplanation());
            
        } catch (SQLException ex) {
            Util.log(TAG, "getConection ERROR, No se pudo crear una conexión a la base de datos. " + ex + ", Code: " + ex.getErrorCode());
        }
        return con;
    }

    public static void closeConnection(Connection con) {
        if (con == null) {
            return;
        }
        try {
            con.close();
            con = null;
        } catch (SQLException ex) {
            Util.log(TAG, "closeConection ERROR, No se pudo cerrar la conexión en el primer intento.", ex);
        } finally {
            try {
                if (con != null && !con.isClosed()) {
                    con.close();
                }
            } catch (SQLException ex) {
                Util.log(TAG, "closeConection ERROR, No se pudo cerrar la conexión en el segundo intento.", ex);
            }
        }
    }

    public static void closeConnection(Statement ps) {
        if (ps == null) {
            return;
        }
        try {
            ps.close();
            ps = null;
        } catch (SQLException ex) {
            Util.log(TAG, "closeConection ERROR, No se pudo liberar los recursos de la Base de datos en el primer intento.", ex);
        } finally {
            try {
                if (ps != null && !ps.isClosed()) {
                    ps.close();
                }
            } catch (SQLException ex) {
                Util.log(TAG, "closeConection ERROR, No se pudo liberar los recursos de la Base de datos el segundo intento.", ex);
            }
        }
    }

    public static void closeConnection(ResultSet rs) {
        if (rs == null) {
            return;
        }
        try {
            rs.close();
            rs = null;
        } catch (SQLException ex) {
            Util.log(TAG, "closeConection ERROR, No se pudo liberar los recursos de la Base de datos en el primer intento.", ex);
        } finally {
            try {
                if (rs != null && !rs.isClosed()) {
                    rs.close();
                }
            } catch (SQLException ex) {
                Util.log(TAG, "closeConection ERROR, No se pudo liberar los recursos de la Base de datos el segundo intento.", ex);
            }
        }
    }
}
