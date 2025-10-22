/* Decompiler 6ms, total 114ms, lines 45 */
package com.wavecomm.AVC;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexion {
   static Connection contacto = null;

   public static Connection getConexion(String Ruta, String UsuarioBD, String PassBD) throws IOException {
      String url = Ruta;

      try {
         Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
      } catch (ClassNotFoundException var6) {
         System.out.println("No se pudo establecer conexion: " + var6);
      }

      try {
         contacto = DriverManager.getConnection(url, UsuarioBD, PassBD);
      } catch (SQLException var5) {
         System.out.println("Error de conexion: " + var5);
      }

      return contacto;
   }

   public static ResultSet Consulta(String consulta, String RutaConexion, String UsuarioConexion, String PassConexion) throws IOException, SQLException {
      Connection con = getConexion(RutaConexion, UsuarioConexion, PassConexion);
      System.err.println(con);
      Statement declara = con.createStatement();

      try {
         ResultSet respuesta = declara.executeQuery(consulta);
         return respuesta;
      } catch (SQLException var7) {
         System.out.println("Error Consulta: " + var7);
         return null;
      }
   }
}
