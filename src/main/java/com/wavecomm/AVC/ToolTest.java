/* Decompiler 9ms, total 104ms, lines 40 */
package com.wavecomm.AVC;

import com.kadme.rest.webtool.tool.AbstractTool;

public class ToolTest extends AbstractTool {
   protected void defineCommands() {
      this.addCommand(() -> {
         return new DBExtractCommand(this);
      });
      this.addCommand(() -> {
         return new InyPressCompPatt1(this);
      });
      this.addCommand(() -> {
         return new InyPressCompPatt2(this);
      });
      this.addCommand(() -> {
         return new Producc_Jerarquia(this);
      });
      this.addCommand(() -> {
         return new Producc_Patt1(this);
      });
      this.addCommand(() -> {
         return new Producc_Patt2(this);
      });
      this.addCommand(() -> {
         return new Diff_Merm_Jerarquia(this);
      });
      this.addCommand(() -> {
         return new Diff_Merm_Patt1(this);
      });
      this.addCommand(() -> {
         return new Diff_Merm_Patt2(this);
      });
   }

   public String getOntologyNamespace() {
      return "avocet";
   }
}
