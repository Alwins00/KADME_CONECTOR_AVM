/* Decompiler 8ms, total 101ms, lines 33 */
package com.wavecomm.AVC;

import java.math.BigInteger;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class GeneraUri {
   private String URL_modulo;
   private String Dato1;
   private String Dato2;

   public String UriActual(String URL, String MetaPropiedad, String FechaActual) throws URISyntaxException {
      URI UriWO = new URI(URL + MetaPropiedad + FechaActual);
      String Convertir = UriWO.toString();

      try {
         MessageDigest md = MessageDigest.getInstance("MD5");
         byte[] messageDigest = md.digest(Convertir.getBytes());
         BigInteger number = new BigInteger(1, messageDigest);

         String hashtext;
         for(hashtext = number.toString(16); hashtext.length() < 32; hashtext = "0" + hashtext) {
         }

         return hashtext;
      } catch (NoSuchAlgorithmException var13) {
         throw new RuntimeException(var13);
      }
   }
}
