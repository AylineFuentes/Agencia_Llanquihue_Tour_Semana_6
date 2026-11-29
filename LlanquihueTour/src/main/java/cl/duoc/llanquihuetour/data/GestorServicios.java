package cl.duoc.llanquihuetour.data;

import cl.duoc.llanquihuetour.model.ExcursionCultural;
import cl.duoc.llanquihuetour.model.PaseoLacustre;
import cl.duoc.llanquihuetour.model.RutaGastronomica;

public class GestorServicios {

    public void servicios(){

        RutaGastronomica ruta1 = new RutaGastronomica("Carta de Repostería", 4,5);
        RutaGastronomica ruta2 = new RutaGastronomica("Ruta de las Cecinas y Cerveza Artesanal", 3,4);

        PaseoLacustre paseo1 = new PaseoLacustre("Canopy y Tirolesa", 2, "Puerto Varas");
        PaseoLacustre paseo2 = new PaseoLacustre("Navegación a Isla Huar", 5, "Isla Huar");

        ExcursionCultural excursion1 = new ExcursionCultural("Historia de la Colonia Alemana", 3, "Museo Colonial Alemán de Frutillar");
        ExcursionCultural excursion2 = new ExcursionCultural("Ruta Patrimonial Sureña", 4, "Iglesia del Sagrado Corazón de Jesús");

        System.out.println(" ===== CATÁLOGO SERVICIOS - LLANQUIHUE TOUR ===== ");
        System.out.println(ruta1);
        System.out.println(ruta2);
        System.out.println(paseo1);
        System.out.println(paseo2);
        System.out.println(excursion1);
        System.out.println(excursion2);

    }


}
