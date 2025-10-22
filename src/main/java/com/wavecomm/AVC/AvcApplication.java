/* Decompiler 3ms, total 422ms, lines 18 */
package com.wavecomm.AVC;

import com.kadme.rest.webtool.AbstractToolApplication;
import com.kadme.rest.webtool.tool.Tool;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AvcApplication extends AbstractToolApplication {
   public static void main(String[] args) {
      SpringApplication.run(AvcApplication.class, args);
   }

   protected Tool getTool() {
      return new ToolTest();
   }
}
