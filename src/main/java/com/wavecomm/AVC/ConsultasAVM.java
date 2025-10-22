/* Decompiler 395ms, total 519ms, lines 711 */
package com.wavecomm.AVC;

import java.io.IOException;
import java.net.URISyntaxException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

public class ConsultasAVM {
   public Date sumarRestarDiasFecha(Date fecha, int dias) {
      Calendar calendar = Calendar.getInstance();
      calendar.setTime(fecha);
      calendar.add(6, dias);
      return calendar.getTime();
   }

   public static String DateFormater(Date objDate) {
      String strDateFormat = "yyyy-MM-dd";
      SimpleDateFormat objSDF = new SimpleDateFormat(strDateFormat);
      String formated = objSDF.format(objDate);
      return formated;
   }

   public String Consulta_Iny_Press_Comp_Jerarquia(String T_Int_dias, String T_RegistrosConsulta, String Ruta, String UsuarioBD, String PassBD, String T_RegistrosPrueba, String T_Token, String T_UsuarioWO, String T_PassWO, String T_Servidor) throws URISyntaxException, IOException, SQLException {
      Date EndDate = new Date();
      Date StartDate = this.sumarRestarDiasFecha(EndDate, Integer.valueOf(T_Int_dias));
      String Fecha_Busqueda_I = DateFormater(StartDate);
      String Fecha_Busqueda_F = DateFormater(EndDate);
      String Consulta_Iny_Press_Comp_Jerarquia = "SELECT TOP (" + T_RegistrosConsulta + ") [VP],[GERENCIA],[AREA],[CAMPO],[POZO],[UWI],[COMPLETION],[TYPE],[PRODUCT],[STATUS],[START_DATETIME_TEXT],[INJ_WAT_VOL],[INJ_WAT_CUM],[PRESS],[LAST_UPDATE_TEXT] FROM [dbaeuecpprdavm2whereoil].[dbo].[Iny_Press_Comp_Jerarquia] WHERE [LAST_UPDATE] BETWEEN '" + Fecha_Busqueda_I + " 00:00:00.000' AND '" + Fecha_Busqueda_F + " 23:59:59.999'";
      System.out.println(Consulta_Iny_Press_Comp_Jerarquia);
      ResultSet res = Conexion.Consulta(Consulta_Iny_Press_Comp_Jerarquia, Ruta, UsuarioBD, PassBD);
      GeneraUri Uri_WO = new GeneraUri();
      String URIPrueba = "";
      int NumRegistros = 0;
      int contador = 1;
      String Dato_Salida = "[";

      String ticket;
      try {
         while(res.next()) {
            String oldstring;
            LocalDateTime datetime;
            String oldstring1;
            LocalDateTime datetime1;
            String newstring1;
            String ParametroUnico;
            String ParametroUnicoA;
            if (contador != Integer.valueOf(T_RegistrosPrueba)) {
               oldstring = res.getString(11);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(15);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(6) + res.getString(7);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Inj_Pres_Hierarchy.json", ticket, ParametroUnicoA);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Inj_Pres_Hierarchy\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"kmeta:LastEditor\":\"Connector\",\"well_prodinj:Date_Inj\":\"" + ticket + "\",\"well_prodinj:Status\":\"" + res.getString(10) + "\",\"well_prodinj:Cumm_Wat_Vol\":" + res.getString(13) + ",\"well_prodinj:Well_Name\":\"" + res.getString(5) + "\",\"well_prodinj:Type\":\"" + res.getString(8) + "\",\"well_prodinj:Completion\":\"" + res.getString(7) + "\",\"well_prodinj:Press\":" + res.getString(14) + ",\"well_prodinj:Area\":\"" + res.getString(3) + "\",\"well_prodinj:Prod\":\"" + res.getString(9) + "\",\"well_prodinj:Field\":\"" + res.getString(4) + "\",\"well_prodinj:Gerencia\":\"" + res.getString(2) + "\",\"well_prodinj:Last_Update_AVM\":\"" + newstring1 + "\",\"well_prodinj:UWI\":\"" + res.getString(6) + "\",\"well_prodinj:VP\":\"" + res.getString(1) + "\",\"well_prodinj:Inj_Wat_Vol\":" + res.getString(12) + "}},";
               ++contador;
               ++NumRegistros;
            } else {
               oldstring = res.getString(11);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(15);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(6) + res.getString(7);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Inj_Pres_Hierarchy.json", ticket, ParametroUnicoA);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Inj_Pres_Hierarchy\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"kmeta:LastEditor\":\"Connector\",\"well_prodinj:Date_Inj\":\"" + ticket + "\",\"well_prodinj:Status\":\"" + res.getString(10) + "\",\"well_prodinj:Cumm_Wat_Vol\":" + res.getString(13) + ",\"well_prodinj:Well_Name\":\"" + res.getString(5) + "\",\"well_prodinj:Type\":\"" + res.getString(8) + "\",\"well_prodinj:Completion\":\"" + res.getString(7) + "\",\"well_prodinj:Press\":" + res.getString(14) + ",\"well_prodinj:Area\":\"" + res.getString(3) + "\",\"well_prodinj:Prod\":\"" + res.getString(9) + "\",\"well_prodinj:Field\":\"" + res.getString(4) + "\",\"well_prodinj:Gerencia\":\"" + res.getString(2) + "\",\"well_prodinj:Last_Update_AVM\":\"" + newstring1 + "\",\"well_prodinj:UWI\":\"" + res.getString(6) + "\",\"well_prodinj:VP\":\"" + res.getString(1) + "\",\"well_prodinj:Inj_Wat_Vol\":" + res.getString(12) + "}},";
               contador = 1;
               ++NumRegistros;
               Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
               Dato_Salida = Dato_Salida + "]";
               System.out.println("Lanzar insercion de dato en API...");
               ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
               String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Inj_Pres_Hierarchy.json";
               String authTicket = ConectaWO.GetTicket(T_Servidor, T_Token);
               ConectaWO.InsertData(Tabla_destino, authTicket, "POST", Dato_Salida);
               Dato_Salida = "[";
            }
         }
      } catch (SQLException var34) {
      }

      if (contador != 1) {
         Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
         Dato_Salida = Dato_Salida + "]";
         ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
         String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Inj_Pres_Hierarchy.json";
         ticket = ConectaWO.GetTicket(T_Servidor, T_Token);
         ConectaWO.InsertData(Tabla_destino, ticket, "POST", Dato_Salida);
      }

      System.out.println("Consulta Iny_Press_Comp_Jerarquia finalizada...");
      System.out.println("Numero total de registros: " + NumRegistros);
      return null;
   }

   public String Consulta_Iny_Press_Comp_Pattern1(String T_Int_dias, String T_RegistrosConsulta, String Ruta, String UsuarioBD, String PassBD, String T_RegistrosPrueba, String T_Token, String T_UsuarioWO, String T_PassWO, String T_Servidor) throws IOException, URISyntaxException, SQLException {
      Date EndDate = new Date();
      Date StartDate = this.sumarRestarDiasFecha(EndDate, Integer.valueOf(T_Int_dias));
      String Fecha_Busqueda_I = DateFormater(StartDate);
      String Fecha_Busqueda_F = DateFormater(EndDate);
      String Consulta_Iny_Press_Comp_Pattern1 = "SELECT TOP (" + T_RegistrosConsulta + ") [PATTERN_LINE1],[POZO],[UWI],[COMPLETION],[TYPE],[PRODUCT],[STATUS],[START_DATETIME_TEXT],[INJ_WAT_VOL],[INJ_WAT_CUM],[PRESS],[LAST_UPDATE_TEXT] FROM [dbaeuecpprdavm2whereoil].[dbo].[Iny_Press_Comp_Pattern1] WHERE [LAST_UPDATE] BETWEEN '" + Fecha_Busqueda_I + " 00:00:00.000' AND '" + Fecha_Busqueda_F + " 23:59:59.999'";
      ResultSet res = Conexion.Consulta(Consulta_Iny_Press_Comp_Pattern1, Ruta, UsuarioBD, PassBD);
      GeneraUri Uri_WO = new GeneraUri();
      String URIPrueba = "";
      int NumRegistros = 0;
      int contador = 1;
      String Dato_Salida = "[";

      String ticket;
      try {
         while(res.next()) {
            String oldstring;
            LocalDateTime datetime;
            String oldstring1;
            LocalDateTime datetime1;
            String newstring1;
            String ParametroUnico;
            String ParametroUnicoA;
            if (contador != Integer.valueOf(T_RegistrosPrueba)) {
               oldstring = res.getString(8);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(12);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(1) + res.getString(4);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Iny_Press_Comp_Pattern1.json", ticket, ParametroUnicoA);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Iny_Press_Comp_Pattern1\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"well_prodinj:Pattern_Line_1\":\"" + res.getString(1) + "\",\"well_prodinj:Well\":\"" + res.getString(2) + "\",\"well_prodinj:UWI\":\"" + res.getString(3) + "\",\"well_prodinj:Completion\":\"" + res.getString(4) + "\",\"well_prodinj:Type\":\"" + res.getString(5) + "\",\"well_prodinj:Product\":\"" + res.getString(6) + "\",\"well_prodinj:Status\":\"" + res.getString(7) + "\",\"well_prodinj:Start_Datetime\":\"" + ticket + "\",\"well_prodinj:Inj_Wat_Vol\":" + res.getString(9) + ",\"well_prodinj:Inj_Wat_Cum\":" + res.getString(10) + ",\"well_prodinj:Press\":" + res.getString(11) + ",\"well_prodinj:Last_Update_(AVM)\":\"" + newstring1 + "\"}},";
               ++contador;
               ++NumRegistros;
            } else {
               oldstring = res.getString(8);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(12);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(1) + res.getString(4);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Iny_Press_Comp_Pattern1.json", ticket, ParametroUnicoA);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Iny_Press_Comp_Pattern1\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"well_prodinj:Pattern_Line_1\":\"" + res.getString(1) + "\",\"well_prodinj:Well\":\"" + res.getString(2) + "\",\"well_prodinj:UWI\":\"" + res.getString(3) + "\",\"well_prodinj:Completion\":\"" + res.getString(4) + "\",\"well_prodinj:Type\":\"" + res.getString(5) + "\",\"well_prodinj:Product\":\"" + res.getString(6) + "\",\"well_prodinj:Status\":\"" + res.getString(7) + "\",\"well_prodinj:Start_Datetime\":\"" + ticket + "\",\"well_prodinj:Inj_Wat_Vol\":" + res.getString(9) + ",\"well_prodinj:Inj_Wat_Cum\":" + res.getString(10) + ",\"well_prodinj:Press\":" + res.getString(11) + ",\"well_prodinj:Last_Update_(AVM)\":\"" + newstring1 + "\"}},";
               contador = 1;
               ++NumRegistros;
               Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
               Dato_Salida = Dato_Salida + "]";
               System.out.println("Lanzar insercion de dato en API...");
               ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
               String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Iny_Press_Comp_Pattern1.json";
               String authTicket = ConectaWO.GetTicket(T_Servidor, T_Token);
               ConectaWO.InsertData(Tabla_destino, authTicket, "POST", Dato_Salida);
               Dato_Salida = "[";
            }
         }
      } catch (SQLException var34) {
      }

      if (contador != 1) {
         Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
         Dato_Salida = Dato_Salida + "]";
         ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
         String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Iny_Press_Comp_Pattern1.json";
         ticket = ConectaWO.GetTicket(T_Servidor, T_Token);
         ConectaWO.InsertData(Tabla_destino, ticket, "POST", Dato_Salida);
      }

      System.out.println("Consulta Iny_Press_Comp_Pattern1 finalizada...");
      return null;
   }

   public String Consulta_Iny_Press_Comp_Pattern2(String T_Int_dias, String T_RegistrosConsulta, String Ruta, String UsuarioBD, String PassBD, String T_RegistrosPrueba, String T_Token, String T_UsuarioWO, String T_PassWO, String T_Servidor) throws IOException, URISyntaxException, SQLException {
      Date EndDate = new Date();
      Date StartDate = this.sumarRestarDiasFecha(EndDate, Integer.valueOf(T_Int_dias));
      String Fecha_Busqueda_I = DateFormater(StartDate);
      String Fecha_Busqueda_F = DateFormater(EndDate);
      String Consulta_Iny_Press_Comp_Pattern2 = "SELECT TOP (" + T_RegistrosConsulta + ") [PATTERN_LINE2],[POZO],[UWI],[COMPLETION],[TYPE],[PRODUCT],[STATUS],[START_DATETIME_TEXT],[INJ_WAT_VOL],[INJ_WAT_CUM],[PRESS],[LAST_UPDATE_TEXT] FROM [dbaeuecpprdavm2whereoil].[dbo].[Iny_Press_Comp_Pattern2]  WHERE [LAST_UPDATE] BETWEEN '" + Fecha_Busqueda_I + " 00:00:00.000' AND '" + Fecha_Busqueda_F + " 23:59:59.999'";
      System.out.println(Consulta_Iny_Press_Comp_Pattern2);
      ResultSet res = Conexion.Consulta(Consulta_Iny_Press_Comp_Pattern2, Ruta, UsuarioBD, PassBD);
      GeneraUri Uri_WO = new GeneraUri();
      String URIPrueba = "";
      int NumRegistros = 0;
      int contador = 1;
      String Dato_Salida = "[";

      String ticket;
      try {
         while(res.next()) {
            String oldstring;
            LocalDateTime datetime;
            String oldstring1;
            LocalDateTime datetime1;
            String newstring1;
            String ParametroUnico;
            String ParametroUnicoA;
            if (contador != Integer.valueOf(T_RegistrosPrueba)) {
               oldstring = res.getString(8);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(12);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(1) + res.getString(4);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Iny_Press_Comp_Pattern2.json", ticket, ParametroUnicoA);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Iny_Press_Comp_Pattern2\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"well_prodinj:Pattern_Line_2\":\"" + res.getString(1) + "\",\"well_prodinj:Well\":\"" + res.getString(2) + "\",\"well_prodinj:UWI\":\"" + res.getString(3) + "\",\"well_prodinj:Completion\":\"" + res.getString(4) + "\",\"well_prodinj:Type\":\"" + res.getString(5) + "\",\"well_prodinj:Product\":\"" + res.getString(6) + "\",\"well_prodinj:Status\":\"" + res.getString(7) + "\",\"well_prodinj:Start_Datetime\":\"" + ticket + "\",\"well_prodinj:Inj_Wat_Vol\":" + res.getString(9) + ",\"well_prodinj:Inj_Wat_Cum\":" + res.getString(10) + ",\"well_prodinj:Press\":" + res.getString(11) + ",\"well_prodinj:Last_Update_(AVM)\":\"" + newstring1 + "\"}},";
               ++contador;
               ++NumRegistros;
            } else {
               oldstring = res.getString(8);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(12);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(1) + res.getString(4);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Iny_Press_Comp_Pattern2.json", ticket, ParametroUnicoA);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Iny_Press_Comp_Pattern2\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"well_prodinj:Pattern_Line_2\":\"" + res.getString(1) + "\",\"well_prodinj:Well\":\"" + res.getString(2) + "\",\"well_prodinj:UWI\":\"" + res.getString(3) + "\",\"well_prodinj:Completion\":\"" + res.getString(4) + "\",\"well_prodinj:Type\":\"" + res.getString(5) + "\",\"well_prodinj:Product\":\"" + res.getString(6) + "\",\"well_prodinj:Status\":\"" + res.getString(7) + "\",\"well_prodinj:Start_Datetime\":\"" + ticket + "\",\"well_prodinj:Inj_Wat_Vol\":" + res.getString(9) + ",\"well_prodinj:Inj_Wat_Cum\":" + res.getString(10) + ",\"well_prodinj:Press\":" + res.getString(11) + ",\"well_prodinj:Last_Update_(AVM)\":\"" + newstring1 + "\"}},";
               contador = 1;
               ++NumRegistros;
               Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
               Dato_Salida = Dato_Salida + "]";
               System.out.println("Lanzar insercion de dato en API...");
               ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
               String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Iny_Press_Comp_Pattern2.json";
               String authTicket = ConectaWO.GetTicket(T_Servidor, T_Token);
               System.out.println("********* ******** ****** Datos Insertados: " + authTicket);
               ConectaWO.InsertData(Tabla_destino, authTicket, "POST", Dato_Salida);
               Dato_Salida = "[";
            }
         }
      } catch (SQLException var34) {
      }

      if (contador != 1) {
         Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
         Dato_Salida = Dato_Salida + "]";
         ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
         String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Iny_Press_Comp_Pattern2.json";
         ticket = ConectaWO.GetTicket(T_Servidor, T_Token);
         ConectaWO.InsertData(Tabla_destino, ticket, "POST", Dato_Salida);
      }

      System.out.println("Consulta Iny_Press_Comp_Pattern2 finalizada...");
      return null;
   }

   public String Consulta_Prd_Iny_Comp_Jerarquia(String T_Int_dias, String T_RegistrosConsulta, String Ruta, String UsuarioBD, String PassBD, String T_RegistrosPrueba, String T_Token, String T_UsuarioWO, String T_PassWO, String T_Servidor) throws IOException, URISyntaxException, SQLException {
      Date EndDate = new Date();
      Date StartDate = this.sumarRestarDiasFecha(EndDate, Integer.valueOf(T_Int_dias));
      String Fecha_Busqueda_I = DateFormater(StartDate);
      String Fecha_Busqueda_F = DateFormater(EndDate);
      String Consulta_Prd_Iny_Comp_Jerarquia = "SELECT TOP (" + T_RegistrosConsulta + ") [VP],[GERENCIA],[AREA],[CAMPO],[POZO],[UWI],[COMPLETION],[TYPE],[PRODUCT],[STATUS],[START_DATETIME_TEXT],[FLOW_TIME],[OIL_VOL],[GAS_VOL],[WAT_VOL],[INJ_WAT_VOL],[GOR],[WOR],[BSW],[OIL_CUM],[GAS_CUM],[WAT_CUM],[INJ_WAT_CUM],[WT_OIL_RATE],[WT_GAS_RATE],[LAST_UPDATE_TEXT] FROM [dbaeuecpprdavm2whereoil].[dbo].[Prd_Iny_Comp_Jerarquia]  WHERE [LAST_UPDATE] BETWEEN '" + Fecha_Busqueda_I + " 00:00:00.000' AND '" + Fecha_Busqueda_F + " 23:59:59.999'";
      ResultSet res = Conexion.Consulta(Consulta_Prd_Iny_Comp_Jerarquia, Ruta, UsuarioBD, PassBD);
      GeneraUri Uri_WO = new GeneraUri();
      String URIPrueba = "";
      int NumRegistros = 0;
      int contador = 1;
      String Dato_Salida = "[";

      String ticket;
      try {
         while(res.next()) {
            String oldstring;
            LocalDateTime datetime;
            String oldstring1;
            LocalDateTime datetime1;
            String newstring1;
            String ParametroUnico;
            String ParametroUnicoA;
            if (contador != Integer.valueOf(T_RegistrosPrueba)) {
               oldstring = res.getString(11);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(26);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(6) + res.getString(7);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Prd_Iny_Comp_Jerarquia.json", ticket, ParametroUnicoA);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Prd_Iny_Comp_Jerarquia\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"well_prodinj:VP\":\"" + res.getString(1) + "\",\"well_prodinj:Gerencia\":\"" + res.getString(2) + "\",\"well_prodinj:Area\":\"" + res.getString(3) + "\",\"well_prodinj:Field\":\"" + res.getString(4) + "\",\"well_prodinj:Well\":\"" + res.getString(5) + "\",\"well_prodinj:UWI\":\"" + res.getString(6) + "\",\"well_prodinj:Completion\":\"" + res.getString(7) + "\",\"well_prodinj:Type\":\"" + res.getString(8) + "\",\"well_prodinj:Product\":\"" + res.getString(9) + "\",\"well_prodinj:Status\":\"" + res.getString(10) + "\",\"well_prodinj:Start_Datetime\":\"" + ticket + "\",\"well_prodinj:Flow_time\":" + res.getString(12) + ",\"well_prodinj:Oil_Vol\":" + res.getString(13) + ",\"well_prodinj:Gas_Vol\":" + res.getString(14) + ",\"well_prodinj:Wat_Vol\":" + res.getString(15) + ",\"well_prodinj:Inj_Wat_Vol\":" + res.getString(16) + ",\"well_prodinj:GOR\":" + res.getString(17) + ",\"well_prodinj:WOR\":" + res.getString(18) + ",\"well_prodinj:BSW\":" + res.getString(19) + ",\"well_prodinj:Oil_Cum\":" + res.getString(20) + ",\"well_prodinj:Gas_Cum\":" + res.getString(21) + ",\"well_prodinj:Wat_Cum\":" + res.getString(22) + ",\"well_prodinj:Inj_Wat_Cum\":" + res.getString(23) + ",\"well_prodinj:Wt_Oil_Rate\":" + res.getString(24) + ",\"well_prodinj:Wt_Gas_Rate\":" + res.getString(25) + ",\"well_prodinj:Last_Update(AVM)\":\"" + newstring1 + "\"}},";
               ++contador;
               ++NumRegistros;
            } else {
               oldstring = res.getString(11);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(26);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(6) + res.getString(7);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Prd_Iny_Comp_Jerarquia.json", ticket, ParametroUnicoA);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Prd_Iny_Comp_Jerarquia\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"well_prodinj:VP\":\"" + res.getString(1) + "\",\"well_prodinj:Gerencia\":\"" + res.getString(2) + "\",\"well_prodinj:Area\":\"" + res.getString(3) + "\",\"well_prodinj:Field\":\"" + res.getString(4) + "\",\"well_prodinj:Well\":\"" + res.getString(5) + "\",\"well_prodinj:UWI\":\"" + res.getString(6) + "\",\"well_prodinj:Completion\":\"" + res.getString(7) + "\",\"well_prodinj:Type\":\"" + res.getString(8) + "\",\"well_prodinj:Product\":\"" + res.getString(9) + "\",\"well_prodinj:Status\":\"" + res.getString(10) + "\",\"well_prodinj:Start_Datetime\":\"" + ticket + "\",\"well_prodinj:Flow_time\":" + res.getString(12) + ",\"well_prodinj:Oil_Vol\":" + res.getString(13) + ",\"well_prodinj:Gas_Vol\":" + res.getString(14) + ",\"well_prodinj:Wat_Vol\":" + res.getString(15) + ",\"well_prodinj:Inj_Wat_Vol\":" + res.getString(16) + ",\"well_prodinj:GOR\":" + res.getString(17) + ",\"well_prodinj:WOR\":" + res.getString(18) + ",\"well_prodinj:BSW\":" + res.getString(19) + ",\"well_prodinj:Oil_Cum\":" + res.getString(20) + ",\"well_prodinj:Gas_Cum\":" + res.getString(21) + ",\"well_prodinj:Wat_Cum\":" + res.getString(22) + ",\"well_prodinj:Inj_Wat_Cum\":" + res.getString(23) + ",\"well_prodinj:Wt_Oil_Rate\":" + res.getString(24) + ",\"well_prodinj:Wt_Gas_Rate\":" + res.getString(25) + ",\"well_prodinj:Last_Update(AVM)\":\"" + newstring1 + "\"}},";
               contador = 1;
               ++NumRegistros;
               Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
               Dato_Salida = Dato_Salida + "]";
               System.out.println("Lanzar insercion de dato en API...");
               ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
               String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Prd_Iny_Comp_Jerarquia.json";
               String authTicket = ConectaWO.GetTicket(T_Servidor, T_Token);
               ConectaWO.InsertData(Tabla_destino, authTicket, "POST", Dato_Salida);
               Dato_Salida = "[";
            }
         }
      } catch (SQLException var34) {
      }

      if (contador != 1) {
         Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
         Dato_Salida = Dato_Salida + "]";
         ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
         String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Prd_Iny_Comp_Jerarquia.json";
         ticket = ConectaWO.GetTicket(T_Servidor, T_Token);
         ConectaWO.InsertData(Tabla_destino, ticket, "POST", Dato_Salida);
      }

      System.out.println("Consulta Prd_Iny_Comp_Jerarquia finalizada...");
      return null;
   }

   public String Consulta_Prd_Iny_Comp_Pattern1(String T_Int_dias, String T_RegistrosConsulta, String Ruta, String UsuarioBD, String PassBD, String T_RegistrosPrueba, String T_Token, String T_UsuarioWO, String T_PassWO, String T_Servidor) throws IOException, URISyntaxException, SQLException {
      Date EndDate = new Date();
      Date StartDate = this.sumarRestarDiasFecha(EndDate, Integer.valueOf(T_Int_dias));
      String Fecha_Busqueda_I = DateFormater(StartDate);
      String Fecha_Busqueda_F = DateFormater(EndDate);
      String Consulta_Prd_Iny_Comp_Pattern1 = "SELECT TOP (" + T_RegistrosConsulta + ") [PATTERN_LINE1],[POZO],[UWI],[COMPLETION],[TYPE],[PRODUCT],[STATUS],[START_DATETIME_TEXT],[FLOW_TIME],[OIL_VOL],[GAS_VOL],[WAT_VOL],[INJ_WAT_VOL],[GOR],[WOR],[BSW],[OIL_CUM],[GAS_CUM],[WAT_CUM],[INJ_WAT_CUM],[WT_OIL_RATE],[WT_GAS_RATE],[LAST_UPDATE_TEXT] FROM [dbaeuecpprdavm2whereoil].[dbo].[Prd_Iny_Comp_Pattern1]  WHERE [LAST_UPDATE] BETWEEN '" + Fecha_Busqueda_I + " 00:00:00.000' AND '" + Fecha_Busqueda_F + " 23:59:59.999'";
      ResultSet res = Conexion.Consulta(Consulta_Prd_Iny_Comp_Pattern1, Ruta, UsuarioBD, PassBD);
      GeneraUri Uri_WO = new GeneraUri();
      String URIPrueba = "";
      int NumRegistros = 0;
      int contador = 1;
      String Dato_Salida = "[";

      String ticket;
      try {
         while(res.next()) {
            String oldstring;
            LocalDateTime datetime;
            String oldstring1;
            LocalDateTime datetime1;
            String newstring1;
            String ParametroUnico;
            String ParametroUnicoA;
            if (contador != Integer.valueOf(T_RegistrosPrueba)) {
               oldstring = res.getString(8);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(23);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(1) + res.getString(4);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Prd_Iny_Comp_Pattern1.json", ticket, ParametroUnicoA);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Prd_Iny_Comp_Pattern1\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"well_prodinj:Pattern_Line1\":\"" + res.getString(1) + "\",\"well_prodinj:Well\":\"" + res.getString(2) + "\",\"well_prodinj:UWI\":\"" + res.getString(3) + "\",\"well_prodinj:Completion\":\"" + res.getString(4) + "\",\"well_prodinj:Type\":\"" + res.getString(5) + "\",\"well_prodinj:Product\":\"" + res.getString(6) + "\",\"well_prodinj:Status\":\"" + res.getString(7) + "\",\"well_prodinj:Start_Datetime\":\"" + ticket + "\",\"well_prodinj:Flow_time\":" + res.getString(9) + ",\"well_prodinj:Oil_Vol\":" + res.getString(10) + ",\"well_prodinj:Gas_Vol\":" + res.getString(11) + ",\"well_prodinj:Wat_Vol\":" + res.getString(12) + ",\"well_prodinj:Inj_Wat_Vol\":" + res.getString(13) + ",\"well_prodinj:GOR\":" + res.getString(14) + ",\"well_prodinj:WOR\":" + res.getString(15) + ",\"well_prodinj:BSW\":" + res.getString(16) + ",\"well_prodinj:Oil_Cum\":" + res.getString(17) + ",\"well_prodinj:Gas_Cum\":" + res.getString(18) + ",\"well_prodinj:Wat_Cum\":" + res.getString(19) + ",\"well_prodinj:Inj_Wat_Cum\":" + res.getString(20) + ",\"well_prodinj:Wt_Oil_Rate\":" + res.getString(21) + ",\"well_prodinj:Wt_Gas_Rate\":" + res.getString(22) + ",\"well_prodinj:Last_Update(AVM)\":\"" + newstring1 + "\"}},";
               ++contador;
               ++NumRegistros;
            } else {
               oldstring = res.getString(8);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(23);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(1) + res.getString(4);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Prd_Iny_Comp_Pattern1.json", ticket, ParametroUnicoA);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Prd_Iny_Comp_Pattern1\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"well_prodinj:Pattern_Line1\":\"" + res.getString(1) + "\",\"well_prodinj:Well\":\"" + res.getString(2) + "\",\"well_prodinj:UWI\":\"" + res.getString(3) + "\",\"well_prodinj:Completion\":\"" + res.getString(4) + "\",\"well_prodinj:Type\":\"" + res.getString(5) + "\",\"well_prodinj:Product\":\"" + res.getString(6) + "\",\"well_prodinj:Status\":\"" + res.getString(7) + "\",\"well_prodinj:Start_Datetime\":\"" + ticket + "\",\"well_prodinj:Flow_time\":" + res.getString(9) + ",\"well_prodinj:Oil_Vol\":" + res.getString(10) + ",\"well_prodinj:Gas_Vol\":" + res.getString(11) + ",\"well_prodinj:Wat_Vol\":" + res.getString(12) + ",\"well_prodinj:Inj_Wat_Vol\":" + res.getString(13) + ",\"well_prodinj:GOR\":" + res.getString(14) + ",\"well_prodinj:WOR\":" + res.getString(15) + ",\"well_prodinj:BSW\":" + res.getString(16) + ",\"well_prodinj:Oil_Cum\":" + res.getString(17) + ",\"well_prodinj:Gas_Cum\":" + res.getString(18) + ",\"well_prodinj:Wat_Cum\":" + res.getString(19) + ",\"well_prodinj:Inj_Wat_Cum\":" + res.getString(20) + ",\"well_prodinj:Wt_Oil_Rate\":" + res.getString(21) + ",\"well_prodinj:Wt_Gas_Rate\":" + res.getString(22) + ",\"well_prodinj:Last_Update(AVM)\":\"" + newstring1 + "\"}},";
               contador = 1;
               ++NumRegistros;
               Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
               Dato_Salida = Dato_Salida + "]";
               System.out.println("Lanzar insercion de dato en API...");
               ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
               String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Prd_Iny_Comp_Pattern1.json";
               String authTicket = ConectaWO.GetTicket(T_Servidor, T_Token);
               ConectaWO.InsertData(Tabla_destino, authTicket, "POST", Dato_Salida);
               Dato_Salida = "[";
            }
         }
      } catch (SQLException var34) {
      }

      if (contador != 1) {
         Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
         Dato_Salida = Dato_Salida + "]";
         ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
         String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Prd_Iny_Comp_Pattern1.json";
         ticket = ConectaWO.GetTicket(T_Servidor, T_Token);
         ConectaWO.InsertData(Tabla_destino, ticket, "POST", Dato_Salida);
      }

      System.out.println("Consulta Prd_Iny_Comp_Pattern1 finalizada...");
      return null;
   }

   public String Consulta_Prd_Iny_Comp_Pattern2(String T_Int_dias, String T_RegistrosConsulta, String Ruta, String UsuarioBD, String PassBD, String T_RegistrosPrueba, String T_Token, String T_UsuarioWO, String T_PassWO, String T_Servidor) throws IOException, URISyntaxException, SQLException {
      Date EndDate = new Date();
      Date StartDate = this.sumarRestarDiasFecha(EndDate, Integer.valueOf(T_Int_dias));
      String Fecha_Busqueda_I = DateFormater(StartDate);
      String Fecha_Busqueda_F = DateFormater(EndDate);
      String Consulta_Prd_Iny_Comp_Pattern2 = "SELECT TOP (" + T_RegistrosConsulta + ") [PATTERN_LINE2],[POZO],[UWI],[COMPLETION],[TYPE],[PRODUCT],[STATUS],[START_DATETIME_TEXT],[FLOW_TIME],[OIL_VOL],[GAS_VOL],[WAT_VOL],[INJ_WAT_VOL],[GOR],[WOR],[BSW],[OIL_CUM],[GAS_CUM],[WAT_CUM],[INJ_WAT_CUM],[WT_OIL_RATE],[WT_GAS_RATE],[LAST_UPDATE_TEXT] FROM [dbaeuecpprdavm2whereoil].[dbo].[Prd_Iny_Comp_Pattern2]  WHERE [LAST_UPDATE] BETWEEN '" + Fecha_Busqueda_I + " 00:00:00.000' AND '" + Fecha_Busqueda_F + " 23:59:59.999'";
      ResultSet res = Conexion.Consulta(Consulta_Prd_Iny_Comp_Pattern2, Ruta, UsuarioBD, PassBD);
      GeneraUri Uri_WO = new GeneraUri();
      String URIPrueba = "";
      int NumRegistros = 0;
      int contador = 1;
      String Dato_Salida = "[";

      String ticket;
      try {
         while(res.next()) {
            String oldstring;
            LocalDateTime datetime;
            String oldstring1;
            LocalDateTime datetime1;
            String newstring1;
            String ParametroUnico;
            String ParametroUnicoA;
            if (contador != Integer.valueOf(T_RegistrosPrueba)) {
               oldstring = res.getString(8);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(23);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(1) + res.getString(4);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Prd_Iny_Comp_Pattern2.json", ticket, ParametroUnicoA);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Prd_Iny_Comp_Pattern2\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"well_prodinj:Pattern_Line2\":\"" + res.getString(1) + "\",\"well_prodinj:Well\":\"" + res.getString(2) + "\",\"well_prodinj:UWI\":\"" + res.getString(3) + "\",\"well_prodinj:Completion\":\"" + res.getString(4) + "\",\"well_prodinj:Type\":\"" + res.getString(5) + "\",\"well_prodinj:Product\":\"" + res.getString(6) + "\",\"well_prodinj:Status\":\"" + res.getString(7) + "\",\"well_prodinj:Start_Datetime\":\"" + ticket + "\",\"well_prodinj:Flow_time\":" + res.getString(9) + ",\"well_prodinj:Oil_Vol\":" + res.getString(10) + ",\"well_prodinj:Gas_Vol\":" + res.getString(11) + ",\"well_prodinj:Wat_Vol\":" + res.getString(12) + ",\"well_prodinj:Inj_Wat_Vol\":" + res.getString(13) + ",\"well_prodinj:GOR\":" + res.getString(14) + ",\"well_prodinj:WOR\":" + res.getString(15) + ",\"well_prodinj:BSW\":" + res.getString(16) + ",\"well_prodinj:Oil_Cum\":" + res.getString(17) + ",\"well_prodinj:Gas_Cum\":" + res.getString(18) + ",\"well_prodinj:Wat_Cum\":" + res.getString(19) + ",\"well_prodinj:Inj_Wat_Cum\":" + res.getString(20) + ",\"well_prodinj:Wt_Oil_Rate\":" + res.getString(21) + ",\"well_prodinj:Wt_Gas_Rate\":" + res.getString(22) + ",\"well_prodinj:Last_Update(AVM)\":\"" + newstring1 + "\"}},";
               ++contador;
               ++NumRegistros;
            } else {
               oldstring = res.getString(8);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(23);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(1) + res.getString(4);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Prd_Iny_Comp_Pattern2.json", ticket, ParametroUnicoA);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Prd_Iny_Comp_Pattern2\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"well_prodinj:Pattern_Line2\":\"" + res.getString(1) + "\",\"well_prodinj:Well\":\"" + res.getString(2) + "\",\"well_prodinj:UWI\":\"" + res.getString(3) + "\",\"well_prodinj:Completion\":\"" + res.getString(4) + "\",\"well_prodinj:Type\":\"" + res.getString(5) + "\",\"well_prodinj:Product\":\"" + res.getString(6) + "\",\"well_prodinj:Status\":\"" + res.getString(7) + "\",\"well_prodinj:Start_Datetime\":\"" + ticket + "\",\"well_prodinj:Flow_time\":" + res.getString(9) + ",\"well_prodinj:Oil_Vol\":" + res.getString(10) + ",\"well_prodinj:Gas_Vol\":" + res.getString(11) + ",\"well_prodinj:Wat_Vol\":" + res.getString(12) + ",\"well_prodinj:Inj_Wat_Vol\":" + res.getString(13) + ",\"well_prodinj:GOR\":" + res.getString(14) + ",\"well_prodinj:WOR\":" + res.getString(15) + ",\"well_prodinj:BSW\":" + res.getString(16) + ",\"well_prodinj:Oil_Cum\":" + res.getString(17) + ",\"well_prodinj:Gas_Cum\":" + res.getString(18) + ",\"well_prodinj:Wat_Cum\":" + res.getString(19) + ",\"well_prodinj:Inj_Wat_Cum\":" + res.getString(20) + ",\"well_prodinj:Wt_Oil_Rate\":" + res.getString(21) + ",\"well_prodinj:Wt_Gas_Rate\":" + res.getString(22) + ",\"well_prodinj:Last_Update(AVM)\":\"" + newstring1 + "\"}},";
               contador = 1;
               ++NumRegistros;
               Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
               Dato_Salida = Dato_Salida + "]";
               System.out.println("Lanzar insercion de dato en API...");
               ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
               String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Prd_Iny_Comp_Pattern2.json";
               String authTicket = ConectaWO.GetTicket(T_Servidor, T_Token);
               ConectaWO.InsertData(Tabla_destino, authTicket, "POST", Dato_Salida);
               Dato_Salida = "[";
            }
         }
      } catch (SQLException var34) {
      }

      if (contador != 1) {
         Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
         Dato_Salida = Dato_Salida + "]";
         ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
         String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Prd_Iny_Comp_Pattern2.json";
         ticket = ConectaWO.GetTicket(T_Servidor, T_Token);
         ConectaWO.InsertData(Tabla_destino, ticket, "POST", Dato_Salida);
      }

      System.out.println("Consulta Prd_Iny_Comp_Pattern2 finalizada...");
      return null;
   }

   public String Consulta_Prd_Pot_Dif_Merm_Comp_Jerarquia(String T_Int_dias, String T_RegistrosConsulta, String Ruta, String UsuarioBD, String PassBD, String T_RegistrosPrueba, String T_Token, String T_UsuarioWO, String T_PassWO, String T_Servidor) throws IOException, URISyntaxException, SQLException {
      Date EndDate = new Date();
      Date StartDate = this.sumarRestarDiasFecha(EndDate, Integer.valueOf(T_Int_dias));
      String Fecha_Busqueda_I = DateFormater(StartDate);
      String Fecha_Busqueda_F = DateFormater(EndDate);
      String Consulta_Prd_Pot_Dif_Merm_Comp_Jerarquia = "SELECT TOP (" + T_RegistrosConsulta + ") [VP],[GERENCIA],[AREA],[CAMPO],[POZO],[UWI],[COMPLETION],[TYPE],[PRODUCT],[STATUS],[START_DATETIME_TEXT],[FLOW_TIME],[ACT_OIL_VOL],[PLAN_POT_OIL],[DIFERIDA_OIL],[MERMA_OIL],[ACT_GAS_VOL],[PLAN_POT_GAS],[DIFERIDA_GAS],[MERMA_GAS],[ACT_WAT_VOL],[PLAN_POT_WAT],[DIFERIDA_WAT],[MERMA_WAT],[ACT_INJ_WAT_VOL],[PLAN_INJ_WAT_VOL],[LAST_UPDATE_TEXT] FROM [dbaeuecpprdavm2whereoil].[dbo].[Prd_Pot_Dif_Merm_Comp_Jerarquia]  WHERE [LAST_UPDATE] BETWEEN '" + Fecha_Busqueda_I + " 00:00:00.000' AND '" + Fecha_Busqueda_F + " 23:59:59.999'";
      ResultSet res = Conexion.Consulta(Consulta_Prd_Pot_Dif_Merm_Comp_Jerarquia, Ruta, UsuarioBD, PassBD);
      GeneraUri Uri_WO = new GeneraUri();
      String URIPrueba = "";
      int NumRegistros = 0;
      int contador = 1;
      String Dato_Salida = "[";

      String ticket;
      try {
         while(res.next()) {
            String oldstring;
            LocalDateTime datetime;
            String oldstring1;
            LocalDateTime datetime1;
            String newstring1;
            String ParametroUnico;
            String ParametroUnicoA;
            if (contador != Integer.valueOf(T_RegistrosPrueba)) {
               oldstring = res.getString(11);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(27);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(6) + res.getString(7);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Prd_Pot_Dif_Merm_Comp_Jerarquia.json", ticket, ParametroUnicoA);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Prd_Pot_Dif_Merm_Comp_Jerarquia\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"well_prodinj:VP\":\"" + res.getString(1) + "\",\"well_prodinj:Gerencia\":\"" + res.getString(2) + "\",\"well_prodinj:Area\":\"" + res.getString(3) + "\",\"well_prodinj:Field\":\"" + res.getString(4) + "\",\"well_prodinj:Well\":\"" + res.getString(5) + "\",\"well_prodinj:UWI\":\"" + res.getString(6) + "\",\"well_prodinj:Completion\":\"" + res.getString(7) + "\",\"well_prodinj:Type\":\"" + res.getString(8) + "\",\"well_prodinj:Product\":\"" + res.getString(9) + "\",\"well_prodinj:Status\":\"" + res.getString(10) + "\",\"well_prodinj:Start_datetime\":\"" + ticket + "\",\"well_prodinj:Flow_time\":" + res.getString(12) + ",\"well_prodinj:Act_Oil_Vol\":" + res.getString(13) + ",\"well_prodinj:Plan_Pot_Oil\":" + res.getString(14) + ",\"well_prodinj:Diferida_Oil\":" + res.getString(15) + ",\"well_prodinj:Merma_Oil\":" + res.getString(16) + ",\"well_prodinj:Act_Gas_Vol\":" + res.getString(17) + ",\"well_prodinj:Plan_Pot_Gas\":" + res.getString(18) + ",\"well_prodinj:Diferida_Gas\":" + res.getString(19) + ",\"well_prodinj:Merma_Gas\":" + res.getString(20) + ",\"well_prodinj:Act_Wat_Vol\":" + res.getString(21) + ",\"well_prodinj:Plan_Pot_Wat\":" + res.getString(22) + ",\"well_prodinj:Diferida_Wat\":" + res.getString(23) + ",\"well_prodinj:Merma_Wat\":" + res.getString(24) + ",\"well_prodinj:Act_Inj_Wat_Vol\":" + res.getString(25) + ",\"well_prodinj:Plan_Inj_Wat_Vol\":" + res.getString(26) + ",\"well_prodinj:Last_Update(AVM)\":\"" + newstring1 + "\"}},";
               ++contador;
               ++NumRegistros;
            } else {
               oldstring = res.getString(11);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(27);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(6) + res.getString(7);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Prd_Pot_Dif_Merm_Comp_Jerarquia.json", ticket, ParametroUnicoA);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Prd_Pot_Dif_Merm_Comp_Jerarquia\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"well_prodinj:VP\":\"" + res.getString(1) + "\",\"well_prodinj:Gerencia\":\"" + res.getString(2) + "\",\"well_prodinj:Area\":\"" + res.getString(3) + "\",\"well_prodinj:Field\":\"" + res.getString(4) + "\",\"well_prodinj:Well\":\"" + res.getString(5) + "\",\"well_prodinj:UWI\":\"" + res.getString(6) + "\",\"well_prodinj:Completion\":\"" + res.getString(7) + "\",\"well_prodinj:Type\":\"" + res.getString(8) + "\",\"well_prodinj:Product\":\"" + res.getString(9) + "\",\"well_prodinj:Status\":\"" + res.getString(10) + "\",\"well_prodinj:Start_datetime\":\"" + ticket + "\",\"well_prodinj:Flow_time\":" + res.getString(12) + ",\"well_prodinj:Act_Oil_Vol\":" + res.getString(13) + ",\"well_prodinj:Plan_Pot_Oil\":" + res.getString(14) + ",\"well_prodinj:Diferida_Oil\":" + res.getString(15) + ",\"well_prodinj:Merma_Oil\":" + res.getString(16) + ",\"well_prodinj:Act_Gas_Vol\":" + res.getString(17) + ",\"well_prodinj:Plan_Pot_Gas\":" + res.getString(18) + ",\"well_prodinj:Diferida_Gas\":" + res.getString(19) + ",\"well_prodinj:Merma_Gas\":" + res.getString(20) + ",\"well_prodinj:Act_Wat_Vol\":" + res.getString(21) + ",\"well_prodinj:Plan_Pot_Wat\":" + res.getString(22) + ",\"well_prodinj:Diferida_Wat\":" + res.getString(23) + ",\"well_prodinj:Merma_Wat\":" + res.getString(24) + ",\"well_prodinj:Act_Inj_Wat_Vol\":" + res.getString(25) + ",\"well_prodinj:Plan_Inj_Wat_Vol\":" + res.getString(26) + ",\"well_prodinj:Last_Update(AVM)\":\"" + newstring1 + "\"}},";
               contador = 1;
               ++NumRegistros;
               Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
               Dato_Salida = Dato_Salida + "]";
               System.out.println("Lanzar insercion de dato en API...");
               ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
               String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Prd_Pot_Dif_Merm_Comp_Jerarquia.json";
               String authTicket = ConectaWO.GetTicket(T_Servidor, T_Token);
               ConectaWO.InsertData(Tabla_destino, authTicket, "POST", Dato_Salida);
               Dato_Salida = "[";
            }
         }
      } catch (SQLException var34) {
      }

      if (contador != 1) {
         Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
         Dato_Salida = Dato_Salida + "]";
         ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
         String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Prd_Pot_Dif_Merm_Comp_Jerarquia.json";
         ticket = ConectaWO.GetTicket(T_Servidor, T_Token);
         ConectaWO.InsertData(Tabla_destino, ticket, "POST", Dato_Salida);
      }

      System.out.println("Consulta Prd_Pot_Dif_Merm_Comp_Jerarquia finalizada...");
      return null;
   }

   public String Consulta_Prd_Pot_Dif_Merm_Comp_Pattern1(String T_Int_dias, String T_RegistrosConsulta, String Ruta, String UsuarioBD, String PassBD, String T_RegistrosPrueba, String T_Token, String T_UsuarioWO, String T_PassWO, String T_Servidor) throws IOException, URISyntaxException, SQLException {
      Date EndDate = new Date();
      Date StartDate = this.sumarRestarDiasFecha(EndDate, Integer.valueOf(T_Int_dias));
      String Fecha_Busqueda_I = DateFormater(StartDate);
      String Fecha_Busqueda_F = DateFormater(EndDate);
      String Consulta_Prd_Pot_Dif_Merm_Comp_Pattern1 = "SELECT TOP (" + T_RegistrosConsulta + ") [PATTERN_LINE1],[POZO],[UWI],[COMPLETION],[TYPE],[PRODUCT],[STATUS],[START_DATETIME_TEXT],[FLOW_TIME],[ACT_OIL_VOL],[PLAN_POT_OIL],[DIFERIDA_OIL],[MERMA_OIL],[ACT_GAS_VOL],[PLAN_POT_GAS],[DIFERIDA_GAS],[MERMA_GAS],[ACT_WAT_VOL],[PLAN_POT_WAT],[DIFERIDA_WAT],[MERMA_WAT],[ACT_INJ_WAT_VOL],[PLAN_INJ_WAT_VOL],[LAST_UPDATE_TEXT] FROM [dbaeuecpprdavm2whereoil].[dbo].[Prd_Pot_Dif_Merm_Comp_Pattern1]  WHERE [LAST_UPDATE] BETWEEN '" + Fecha_Busqueda_I + " 00:00:00.000' AND '" + Fecha_Busqueda_F + " 23:59:59.999'";
      ResultSet res = Conexion.Consulta(Consulta_Prd_Pot_Dif_Merm_Comp_Pattern1, Ruta, UsuarioBD, PassBD);
      GeneraUri Uri_WO = new GeneraUri();
      String URIPrueba = "";
      int NumRegistros = 0;
      int contador = 1;
      String Dato_Salida = "[";

      String ticket;
      try {
         while(res.next()) {
            String oldstring;
            LocalDateTime datetime;
            String oldstring1;
            LocalDateTime datetime1;
            String newstring1;
            String ParametroUnico;
            String ParametroUnicoA;
            if (contador != Integer.valueOf(T_RegistrosPrueba)) {
               oldstring = res.getString(8);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(24);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(1) + res.getString(4);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Prd_Pot_Dif_Merm_Comp_Pattern1.json", ticket, ParametroUnicoA);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Prd_Pot_Dif_Merm_Comp_Pattern1\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"well_prodinj:Pattern_Line1\":\"" + res.getString(1) + "\",\"well_prodinj:Well\":\"" + res.getString(2) + "\",\"well_prodinj:UWI\":\"" + res.getString(3) + "\",\"well_prodinj:Completion\":\"" + res.getString(4) + "\",\"well_prodinj:Type\":\"" + res.getString(5) + "\",\"well_prodinj:Product\":\"" + res.getString(6) + "\",\"well_prodinj:Status\":\"" + res.getString(7) + "\",\"well_prodinj:Start_Datetime\":\"" + ticket + "\",\"well_prodinj:Flow_time\":" + res.getString(9) + ",\"well_prodinj:Act_Oil_Vol\":" + res.getString(10) + ",\"well_prodinj:Plan_Pot_Oil\":" + res.getString(11) + ",\"well_prodinj:Diferida_Oil\":" + res.getString(12) + ",\"well_prodinj:Merma_Oil\":" + res.getString(13) + ",\"well_prodinj:Act_Gas_Vol\":" + res.getString(14) + ",\"well_prodinj:Plan_Pot_Gas\":" + res.getString(15) + ",\"well_prodinj:Diferida_Gas\":" + res.getString(16) + ",\"well_prodinj:Merma_Gas\":" + res.getString(17) + ",\"well_prodinj:Act_Wat_Vol\":" + res.getString(18) + ",\"well_prodinj:Plan_Pot_Wat\":" + res.getString(19) + ",\"well_prodinj:Diferida_Wat\":" + res.getString(20) + ",\"well_prodinj:Merma_Wat\":" + res.getString(21) + ",\"well_prodinj:Act_Inj_Wat_Vol\":" + res.getString(22) + ",\"well_prodinj:Plan_Inj_Wat_Vol\":" + res.getString(23) + ",\"well_prodinj:Last_Update(AVM)\":\"" + newstring1 + "\"}},";
               ++contador;
               ++NumRegistros;
            } else {
               oldstring = res.getString(8);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(24);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(1) + res.getString(4);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Prd_Pot_Dif_Merm_Comp_Pattern1.json", ticket, ParametroUnicoA);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Prd_Pot_Dif_Merm_Comp_Pattern1\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"well_prodinj:Pattern_Line1\":\"" + res.getString(1) + "\",\"well_prodinj:Well\":\"" + res.getString(2) + "\",\"well_prodinj:UWI\":\"" + res.getString(3) + "\",\"well_prodinj:Completion\":\"" + res.getString(4) + "\",\"well_prodinj:Type\":\"" + res.getString(5) + "\",\"well_prodinj:Product\":\"" + res.getString(6) + "\",\"well_prodinj:Status\":\"" + res.getString(7) + "\",\"well_prodinj:Start_Datetime\":\"" + ticket + "\",\"well_prodinj:Flow_time\":" + res.getString(9) + ",\"well_prodinj:Act_Oil_Vol\":" + res.getString(10) + ",\"well_prodinj:Plan_Pot_Oil\":" + res.getString(11) + ",\"well_prodinj:Diferida_Oil\":" + res.getString(12) + ",\"well_prodinj:Merma_Oil\":" + res.getString(13) + ",\"well_prodinj:Act_Gas_Vol\":" + res.getString(14) + ",\"well_prodinj:Plan_Pot_Gas\":" + res.getString(15) + ",\"well_prodinj:Diferida_Gas\":" + res.getString(16) + ",\"well_prodinj:Merma_Gas\":" + res.getString(17) + ",\"well_prodinj:Act_Wat_Vol\":" + res.getString(18) + ",\"well_prodinj:Plan_Pot_Wat\":" + res.getString(19) + ",\"well_prodinj:Diferida_Wat\":" + res.getString(20) + ",\"well_prodinj:Merma_Wat\":" + res.getString(21) + ",\"well_prodinj:Act_Inj_Wat_Vol\":" + res.getString(22) + ",\"well_prodinj:Plan_Inj_Wat_Vol\":" + res.getString(23) + ",\"well_prodinj:Last_Update(AVM)\":\"" + newstring1 + "\"}},";
               contador = 1;
               ++NumRegistros;
               Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
               Dato_Salida = Dato_Salida + "]";
               System.out.println("Lanzar insercion de dato en API...");
               ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
               String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Prd_Pot_Dif_Merm_Comp_Pattern1.json";
               String authTicket = ConectaWO.GetTicket(T_Servidor, T_Token);
               ConectaWO.InsertData(Tabla_destino, authTicket, "POST", Dato_Salida);
               Dato_Salida = "[";
            }
         }
      } catch (SQLException var34) {
      }

      if (contador != 1) {
         Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
         Dato_Salida = Dato_Salida + "]";
         ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
         String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Prd_Pot_Dif_Merm_Comp_Pattern1.json";
         ticket = ConectaWO.GetTicket(T_Servidor, T_Token);
         ConectaWO.InsertData(Tabla_destino, ticket, "POST", Dato_Salida);
      }

      System.out.println("Consulta Prd_Pot_Dif_Merm_Comp_Pattern1 finalizada...");
      return null;
   }

   public String Consulta_Prd_Pot_Dif_Merm_Comp_Pattern2(String T_Int_dias, String T_RegistrosConsulta, String Ruta, String UsuarioBD, String PassBD, String T_RegistrosPrueba, String T_Token, String T_UsuarioWO, String T_PassWO, String T_Servidor) throws IOException, URISyntaxException, SQLException {
      Date EndDate = new Date();
      Date StartDate = this.sumarRestarDiasFecha(EndDate, Integer.valueOf(T_Int_dias));
      String Fecha_Busqueda_I = DateFormater(StartDate);
      String Fecha_Busqueda_F = DateFormater(EndDate);
      String Consulta_Prd_Pot_Dif_Merm_Comp_Pattern2 = "SELECT TOP (" + T_RegistrosConsulta + ") [PATTERN_LINE2],[POZO],[UWI],[COMPLETION],[TYPE],[PRODUCT],[STATUS],[START_DATETIME_TEXT],[FLOW_TIME],[ACT_OIL_VOL],[PLAN_POT_OIL],[DIFERIDA_OIL],[MERMA_OIL],[ACT_GAS_VOL],[PLAN_POT_GAS],[DIFERIDA_GAS],[MERMA_GAS],[ACT_WAT_VOL],[PLAN_POT_WAT],[DIFERIDA_WAT],[MERMA_WAT],[ACT_INJ_WAT_VOL],[PLAN_INJ_WAT_VOL],[LAST_UPDATE_TEXT] FROM [dbaeuecpprdavm2whereoil].[dbo].[Prd_Pot_Dif_Merm_Comp_Pattern2]  WHERE [LAST_UPDATE] BETWEEN '" + Fecha_Busqueda_I + " 00:00:00.000' AND '" + Fecha_Busqueda_F + " 23:59:59.999'";
      System.out.println(Consulta_Prd_Pot_Dif_Merm_Comp_Pattern2);
      ResultSet res = Conexion.Consulta(Consulta_Prd_Pot_Dif_Merm_Comp_Pattern2, Ruta, UsuarioBD, PassBD);
      GeneraUri Uri_WO = new GeneraUri();
      String URIPrueba = "";
      int NumRegistros = 0;
      int contador = 1;
      String Dato_Salida = "[";

      String ticket;
      try {
         while(res.next()) {
            String oldstring;
            LocalDateTime datetime;
            String oldstring1;
            LocalDateTime datetime1;
            String newstring1;
            String ParametroUnico;
            String ParametroUnicoA;
            if (contador != Integer.valueOf(T_RegistrosPrueba)) {
               oldstring = res.getString(8);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(24);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(1) + res.getString(4);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               System.out.println("Parametro Unico: " + ParametroUnico);
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Prd_Pot_Dif_Merm_Comp_Pattern2.json", ticket, ParametroUnicoA);
               System.out.println(URIPrueba);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Prd_Pot_Dif_Merm_Comp_Pattern2\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"well_prodinj:Pattern_Line2\":\"" + res.getString(1) + "\",\"well_prodinj:Well\":\"" + res.getString(2) + "\",\"well_prodinj:UWI\":\"" + res.getString(3) + "\",\"well_prodinj:Completion\":\"" + res.getString(4) + "\",\"well_prodinj:Type\":\"" + res.getString(5) + "\",\"well_prodinj:Product\":\"" + res.getString(6) + "\",\"well_prodinj:Status\":\"" + res.getString(7) + "\",\"well_prodinj:Start_datetime\":\"" + ticket + "\",\"well_prodinj:Flow_time\":" + res.getString(9) + ",\"well_prodinj:Act_Oil_Vol\":" + res.getString(10) + ",\"well_prodinj:Plan_Pot_Oil\":" + res.getString(11) + ",\"well_prodinj:Diferida_Oil\":" + res.getString(12) + ",\"well_prodinj:Merma_Oil\":" + res.getString(13) + ",\"well_prodinj:Act_Gas_Vol\":" + res.getString(14) + ",\"well_prodinj:Plan_Pot_Gas\":" + res.getString(15) + ",\"well_prodinj:Diferida_Gas\":" + res.getString(16) + ",\"well_prodinj:Merma_Gas\":" + res.getString(17) + ",\"well_prodinj:Act_Wat_Vol\":" + res.getString(18) + ",\"well_prodinj:Plan_Pot_Wat\":" + res.getString(19) + ",\"well_prodinj:Diferida_Wat\":" + res.getString(20) + ",\"well_prodinj:Merma_Wat\":" + res.getString(21) + ",\"well_prodinj:Act_Inj_Wat_Vol\":" + res.getString(22) + ",\"well_prodinj:Plan_Inj_Wat_Vol\":" + res.getString(23) + ",\"well_prodinj:Last_Update(AVM)\":\"" + newstring1 + "\"}},";
               ++contador;
               ++NumRegistros;
            } else {
               oldstring = res.getString(8);
               datetime = LocalDateTime.parse(oldstring, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               ticket = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               oldstring1 = res.getString(24);
               datetime1 = LocalDateTime.parse(oldstring1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
               newstring1 = datetime1.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
               ParametroUnico = res.getString(1) + res.getString(4);
               ParametroUnicoA = ParametroUnico.replace(' ', '_');
               System.out.println(ParametroUnico);
               URIPrueba = Uri_WO.UriActual("/data/well_prodinj/well_prodinj:Prd_Pot_Dif_Merm_Comp_Pattern2.json", ticket, ParametroUnicoA);
               Dato_Salida = Dato_Salida + "{\"type\":\"well_prodinj:Prd_Pot_Dif_Merm_Comp_Pattern2\",\"uri\":\"" + URIPrueba + "\",\"properties\":{\"well_prodinj:Pattern_Line2\":\"" + res.getString(1) + "\",\"well_prodinj:Well\":\"" + res.getString(2) + "\",\"well_prodinj:UWI\":\"" + res.getString(3) + "\",\"well_prodinj:Completion\":\"" + res.getString(4) + "\",\"well_prodinj:Type\":\"" + res.getString(5) + "\",\"well_prodinj:Product\":\"" + res.getString(6) + "\",\"well_prodinj:Status\":\"" + res.getString(7) + "\",\"well_prodinj:Start_datetime\":\"" + ticket + "\",\"well_prodinj:Flow_time\":" + res.getString(9) + ",\"well_prodinj:Act_Oil_Vol\":" + res.getString(10) + ",\"well_prodinj:Plan_Pot_Oil\":" + res.getString(11) + ",\"well_prodinj:Diferida_Oil\":" + res.getString(12) + ",\"well_prodinj:Merma_Oil\":" + res.getString(13) + ",\"well_prodinj:Act_Gas_Vol\":" + res.getString(14) + ",\"well_prodinj:Plan_Pot_Gas\":" + res.getString(15) + ",\"well_prodinj:Diferida_Gas\":" + res.getString(16) + ",\"well_prodinj:Merma_Gas\":" + res.getString(17) + ",\"well_prodinj:Act_Wat_Vol\":" + res.getString(18) + ",\"well_prodinj:Plan_Pot_Wat\":" + res.getString(19) + ",\"well_prodinj:Diferida_Wat\":" + res.getString(20) + ",\"well_prodinj:Merma_Wat\":" + res.getString(21) + ",\"well_prodinj:Act_Inj_Wat_Vol\":" + res.getString(22) + ",\"well_prodinj:Plan_Inj_Wat_Vol\":" + res.getString(23) + ",\"well_prodinj:Last_Update(AVM)\":\"" + newstring1 + "\"}},";
               contador = 1;
               ++NumRegistros;
               Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
               Dato_Salida = Dato_Salida + "]";
               System.out.println("Lanzar insercion de dato en API...");
               ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
               String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Prd_Pot_Dif_Merm_Comp_Pattern2.json";
               String authTicket = ConectaWO.GetTicket(T_Servidor, T_Token);
               ConectaWO.InsertData(Tabla_destino, authTicket, "POST", Dato_Salida);
               Dato_Salida = "[";
            }
         }
      } catch (SQLException var34) {
      }

      if (contador != 1) {
         Dato_Salida = Dato_Salida.substring(0, Dato_Salida.length() - 1);
         Dato_Salida = Dato_Salida + "]";
         ClienteAPI ConectaWO = new ClienteAPI(T_Token, T_UsuarioWO, T_PassWO);
         String Tabla_destino = T_Servidor + "/whereoil-rest-server/data/well_prodinj/well_prodinj:Prd_Pot_Dif_Merm_Comp_Pattern2.json";
         ticket = ConectaWO.GetTicket(T_Servidor, T_Token);
         ConectaWO.InsertData(Tabla_destino, ticket, "POST", Dato_Salida);
      }

      System.out.println("Consulta Prd_Pot_Dif_Merm_Comp_Pattern2 finalizada...");
      return null;
   }
}
