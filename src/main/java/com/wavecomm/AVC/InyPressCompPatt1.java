/* Decompiler 12ms, total 108ms, lines 89 */
package com.wavecomm.AVC;

import com.kadme.rest.webtool.tool.AbstractCommand;
import com.kadme.rest.webtool.tool.CommandProperties;
import com.kadme.rest.webtool.tool.ExecutionContext;
import com.kadme.rest.webtool.tool.Tool;
import com.kadme.rest.webtool.tool.annotation.PropertyDefinition;
import com.kadme.tool.log.Reporter;

public class InyPressCompPatt1 extends AbstractCommand<Tool> {
   @PropertyDefinition(
      propertyName = "T_Servidor",
      required = true,
      description = "URL o IP de Servidor http://127.0.0.1 o https://ecosearch-test.kadme.com ."
   )
   private String T_Servidor;
   @PropertyDefinition(
      propertyName = "T_Ruta_BD",
      required = true,
      description = "Conexion a Base de datos de Avocet."
   )
   private String T_Ruta_BD;
   @PropertyDefinition(
      propertyName = "T_UsuarioBD",
      required = true,
      description = "Usuario Base de datos de Avocet."
   )
   private String T_UsuarioBD;
   @PropertyDefinition(
      propertyName = "T_PassBD",
      required = true,
      description = "Contraseña Base de datos de Avocet."
   )
   private String T_PassBD;
   @PropertyDefinition(
      propertyName = "TokenWO",
      required = true,
      description = "Token Aplicacion."
   )
   private String TokenWO;
   @PropertyDefinition(
      propertyName = "Usuario Ecosearch",
      required = true,
      description = "Usuario Ecosearch."
   )
   private String UserWO;
   @PropertyDefinition(
      propertyName = "Contraseña Ecosearch",
      required = true,
      description = "Contraeña Ecosearch."
   )
   private String PassWO;
   @PropertyDefinition(
      propertyName = "Numero Registros de Consultas",
      required = true,
      description = "Numero Registros de Consultas."
   )
   private String T_RegistrosConsulta;
   @PropertyDefinition(
      propertyName = "Numero de regustros por paquete API",
      required = true,
      description = "Numero de registros por paquete API."
   )
   private String T_RegistrosPrueba;
   @PropertyDefinition(
      propertyName = "Numero de dias hacia atras",
      required = true,
      description = "Numero de dias hacia atras."
   )
   private String T_Int_dias;

   public InyPressCompPatt1(ToolTest tool) {
      super(tool);
   }

   public String getName() {
      return "Inyeccion_Patron_1";
   }

   public String getDescription() {
      return "Este comando sincroniza la tabla de inyeccion de agua Patron 1";
   }

   protected void execute(CommandProperties properties, Reporter reporter, ExecutionContext executionContext) throws Exception {
      ConsultasAVM Adquiere2 = new ConsultasAVM();
      Adquiere2.Consulta_Iny_Press_Comp_Pattern1(this.T_Int_dias, this.T_RegistrosConsulta, this.T_Ruta_BD, this.T_UsuarioBD, this.T_PassBD, this.T_RegistrosPrueba, this.TokenWO, this.UserWO, this.PassWO, this.T_Servidor);
   }
}
