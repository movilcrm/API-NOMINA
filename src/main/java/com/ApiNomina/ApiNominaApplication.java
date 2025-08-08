package com.ApiNomina;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.ApiNomina.AppThreadService;

@SpringBootApplication
public class ApiNominaApplication {

public static void main(String[] args) {
		
		System.out.println("Ejecutando API NÒMINA ELECTRONICA");
		
		// Verificamos si se proporcionan los argumentos esperados
      if (args.length != 5) {
           System.out.println("Se requieren 4 argumentos: xIdLocal, xIdTipoOrden, xIdDcto, xSistema y xTipo");
           return;
        }
        
        
        int xIdLocal = Integer.parseInt(args[0]);
        int xIdTipoOrden = Integer.parseInt(args[1]);
        int xIdDcto = Integer.parseInt(args[2]);
        String xSistema = args[3];
        String xTipo = args[4];
        
//        int xIdLocal = 100;
//        int xIdTipoOrden = 8;
//        int xIdDcto = 100060;
//        String xSistema = "marketing";
//        String xTipo = "ajuste";
//        
        
       // Ejecutamos la aplicación Spring y obtenemos el contexto
        ConfigurableApplicationContext ctx = SpringApplication.run(ApiNominaApplication.class, args);

        // Obtenemos el Bean de la clase AppThreadService del contexto de Spring y lo guardamos en la variable "appThreadService"
        AppThreadService appThreadService = ctx.getBean(AppThreadService.class);

        // Asignamos los valores de los argumentos a las variables de AppThreadService
        appThreadService.setXIdLocal(xIdLocal);
        appThreadService.setXIdTipoOrden(xIdTipoOrden);
        appThreadService.setxIdDcto(xIdDcto);
        appThreadService.setxSistema(xSistema);
        appThreadService.setxTipo(xTipo);

        // Ejecutamos el método run() de la clase AppThreadService
        appThreadService.run();
        
        System.out.println("Conexión OK");

        // Cerramos el contexto de Spring para liberar recursos, incluida la EntityManagerFactory
        ctx.close();
               
        
	}

}
