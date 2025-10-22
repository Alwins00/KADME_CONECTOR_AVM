/* Decompiler 71ms, total 179ms, lines 223 */
package com.wavecomm.AVC;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;

public class ClienteAPI {
   private String Usuario;
   private String Contraseña;
   private String Token_trabajo;
   private float atributo3;

   public ClienteAPI(String token, String User, String Pass) {
      this.Token_trabajo = token;
      this.Usuario = User;
      this.Contraseña = Pass;
   }

   public String GetTicket(String T_Servidor, String T_Token) throws MalformedURLException, IOException {
      String respuesta = "";
      String ticket = "";
      String Cadena_registro = T_Servidor + "/whereoil-rest-server/security/auth/login.json";
      URL url = new URL(Cadena_registro);
      HttpURLConnection con = (HttpURLConnection)url.openConnection();
      con.setRequestMethod("POST");
      con.setRequestProperty("Content-Type", "application/json");
      con.setRequestProperty("kadme.security.token", T_Token);
      con.setDoOutput(true);
      String jsonInputString = "{\"userName\": \"" + this.Usuario + "\", \"password\": \"" + this.Contraseña + "\"}";
      OutputStream os = con.getOutputStream();
      Throwable var10 = null;

      String responseLine;
      try {
         byte[] input = jsonInputString.getBytes("utf-8");
         os.write(input, 0, input.length);
         responseLine = Arrays.toString(input);
      } catch (Throwable var34) {
         var10 = var34;
         throw var34;
      } finally {
         if (os != null) {
            if (var10 != null) {
               try {
                  os.close();
               } catch (Throwable var32) {
                  var10.addSuppressed(var32);
               }
            } else {
               os.close();
            }
         }

      }

      BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"));
      var10 = null;

      try {
         StringBuilder response = new StringBuilder();
         responseLine = null;

         while(true) {
            if ((responseLine = br.readLine()) == null) {
               respuesta = response.toString();
               break;
            }

            response.append(responseLine.trim());
         }
      } catch (Throwable var36) {
         var10 = var36;
         throw var36;
      } finally {
         if (br != null) {
            if (var10 != null) {
               try {
                  br.close();
               } catch (Throwable var33) {
                  var10.addSuppressed(var33);
               }
            } else {
               br.close();
            }
         }

      }

      String strtik = "ticket";
      String strtik1 = ",";
      String strtik2 = "\":\"";
      int iniciotk = respuesta.toLowerCase().indexOf(strtik.toLowerCase());
      String temporal = respuesta.substring(iniciotk, respuesta.length());
      System.out.println(temporal);
      iniciotk = temporal.toLowerCase().indexOf(strtik2.toLowerCase());
      int fintk = temporal.toLowerCase().indexOf(strtik1.toLowerCase());
      System.out.println(fintk);
      ticket = temporal.substring(iniciotk + 3, fintk - 1);
      System.out.println(ticket);
      return ticket;
   }

   public String InsertData(String URLInserta, String Ticket, String Metodo, String Body) throws MalformedURLException, IOException {
      URL url3 = new URL(URLInserta);
      HttpURLConnection con3 = (HttpURLConnection)url3.openConnection();
      con3.setRequestMethod(Metodo);
      con3.setRequestProperty("Content-Type", "application/json");
      con3.setRequestProperty("kadme.security.token", this.Token_trabajo);
      con3.setRequestProperty("ticket", Ticket);
      con3.setDoOutput(true);
      con3.setDoInput(true);
      String jsonInputString3 = Body;
      OutputStream responseLine3 = con3.getOutputStream();
      Throwable var9 = null;

      try {
         byte[] input3 = jsonInputString3.getBytes("utf-8");
         responseLine3.write(input3, 0, input3.length);
      } catch (Throwable var34) {
         var9 = var34;
         throw var34;
      } finally {
         if (responseLine3 != null) {
            if (var9 != null) {
               try {
                  responseLine3.close();
               } catch (Throwable var32) {
                  var9.addSuppressed(var32);
               }
            } else {
               responseLine3.close();
            }
         }

      }

      responseLine3 = null;

      try {
         BufferedReader br3 = new BufferedReader(new InputStreamReader(con3.getInputStream(), "utf-8"));
         Throwable var41 = null;

         try {
            StringBuilder response3 = new StringBuilder();

            String responseLine31;
            while((responseLine31 = br3.readLine()) != null) {
               response3.append(responseLine31.trim());
            }

            System.out.println(response3.toString());
            System.out.println(responseLine31);
         } catch (Throwable var36) {
            var41 = var36;
            throw var36;
         } finally {
            if (br3 != null) {
               if (var41 != null) {
                  try {
                     br3.close();
                  } catch (Throwable var33) {
                     var41.addSuppressed(var33);
                  }
               } else {
                  br3.close();
               }
            }

         }
      } catch (IOException var38) {
         var38.printStackTrace();
         System.out.println(con3.getResponseMessage());
         System.out.println(con3.getResponseCode());
         System.out.println(responseLine3);
      }

      return "metodo2";
   }

   public String GetData(String URLConsulta, String Ticket) throws IOException {
      URL url1 = new URL(URLConsulta);
      HttpURLConnection con1 = (HttpURLConnection)url1.openConnection();
      con1.setRequestMethod("GET");
      con1.setRequestProperty("kadme.security.token", this.Token_trabajo);
      con1.setRequestProperty("ticket", Ticket);
      con1.setDoOutput(true);
      BufferedReader br1 = new BufferedReader(new InputStreamReader(con1.getInputStream(), "utf-8"));
      Throwable var6 = null;

      try {
         StringBuilder response1 = new StringBuilder();
         String responseLine1 = null;

         while((responseLine1 = br1.readLine()) != null) {
            response1.append(responseLine1.trim());
         }
      } catch (Throwable var16) {
         var6 = var16;
         throw var16;
      } finally {
         if (br1 != null) {
            if (var6 != null) {
               try {
                  br1.close();
               } catch (Throwable var15) {
                  var6.addSuppressed(var15);
               }
            } else {
               br1.close();
            }
         }

      }

      return "Hecho...";
   }
}
