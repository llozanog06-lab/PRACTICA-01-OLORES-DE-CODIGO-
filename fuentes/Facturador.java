
import java.util.ArrayList;
import java.util.List;

public class Facturador{

	private static final Double PORCENTAJE_IVA = 0.21;
	private static final Double IMPORTE_ACTUACION_ROCK = 3000d;
	private static final Double IMPORTE_ACTUACION_HEAVY = 4000d;
	private static final Integer PLUS_IMPORTE_HEAVY = 20;
	private static final Integer PLUS_IMPORTE_ROCK = 30;
	private static final Integer IMPORTE_ASISTENTES_HEAVY = 500;
	private static final Integer IMPORTE_ASISTENTES_ROCK = 1000;
	private static final Integer OBTENCION_CUPONES_HEAVY = 5;

	private enum TipoConcierto {HEAVY, ROCK};
	

	//Repertorio de conciertos del grupo
	static String[][] conciertos = {
		 {"Tributo Robe", "heavy"}
		,{"Homenaje Queen", "rock"}
		,{"Magia Knoppler", "rock"}
		,{"Demonios Rojos", "heavy"}
	};

	//Actuaciones realizadas indicando el concierto ofrecido y audiencias obtenidas.
	static Integer[][] datosActuaciones = {{0, 2000}, {2, 1200}, {0, 950}, {3, 1140}};

	static String cliente = "Ayuntamiento de Badajoz";
	
	public static void main(String[] args) throws Exception{
		Double totalFactura = 0d;
		Integer creditos = 0;

		System.out.println("FACTURA DE ACTUACIONES");
		System.out.println("Cliente: " + cliente);

		List<Actuacion> listaActuaciones = crearListaActuaciones(datosActuaciones);

		for( Actuacion actuacion : listaActuaciones){

			Integer indiceConcierto = actuacion.indiceConcierto();
			Integer asistentes = actuacion.asistentes();

			String tipo = conciertos[indiceConcierto][1];
			
			totalFactura += calcularImporteActuacion(tipo, asistentes);
			creditos += calcularCreditos(tipo, asistentes);

			System.out.println("\tConcierto: " + conciertos[indiceConcierto][0]);
			System.out.println("\t\tAsistentes: " + asistentes);
		}
		System.out.println("BASE IMPONIBLE: " + totalFactura + " euros");
		System.out.printf("IVA (21%%): %.2f euros\n", totalFactura * PORCENTAJE_IVA);
		System.out.printf("TOTAL FACTURA: %.2f euros\n", totalFactura * (1 + PORCENTAJE_IVA));
		System.out.println("Créditos obtenidos: " + creditos);

	}
	public static Double calcularImporteActuacion(String tipo, Integer asistentes) throws Exception{
		Double importeActuacion = 0d;
		TipoConcierto tipoConcierto = TipoConcierto.valueOf(tipo.trim().toUpperCase());
		switch (tipoConcierto){
				case TipoConcierto.HEAVY:
					importeActuacion = IMPORTE_ACTUACION_HEAVY;
					if (asistentes > IMPORTE_ASISTENTES_HEAVY)
						importeActuacion += PLUS_IMPORTE_HEAVY * (asistentes - IMPORTE_ASISTENTES_HEAVY);
					break;
				case TipoConcierto.ROCK:
					importeActuacion = IMPORTE_ACTUACION_ROCK;
					if (asistentes > IMPORTE_ASISTENTES_ROCK)
						importeActuacion += PLUS_IMPORTE_ROCK * (asistentes - IMPORTE_ASISTENTES_ROCK);
					break;
				default:
					throw new Exception("Tipo de concierto desconocido.");
			}
            return importeActuacion;
	}

	public static List<Actuacion> crearListaActuaciones(Integer[][] datosActuaciones){
		List<Actuacion> actuaciones = new ArrayList<>();
		for( Integer[] datosActuacion : datosActuaciones){
			Integer indiceConcierto = datosActuacion[0];
			Integer asistentes = datosActuacion[1];
			Actuacion actuacion = new Actuacion(indiceConcierto, asistentes);
			actuaciones.add(actuacion);
		}
		return actuaciones;
	}

	public static Integer calcularCreditos (String tipo, Integer asistentes)throws Exception{
		
		Integer creditos = 0;
		
		creditos += Math.max(asistentes - IMPORTE_ASISTENTES_HEAVY, 0);
			if (tipo.equals("heavy"))
				creditos += asistentes / OBTENCION_CUPONES_HEAVY;
			return creditos;
	}
}
record Actuacion(Integer indiceConcierto, Integer asistentes){}