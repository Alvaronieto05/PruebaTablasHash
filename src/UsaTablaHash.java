import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Random;
import java.util.Scanner;

/**
 * Clase ejecutable para probar la tabla Hash
 * 
 * 
 * @author Maxwell
 *
 */

public class UsaTablaHash {

	public static void main(String[] args) throws FileNotFoundException {
		String fichero = "ES.txt";
		int K = 10000; // tamaño de la tabla Hash
		int N = 100;  // número de palabras
		
		TablaHash t = new TablaHash(K);
		Random r = new Random();
		
		// cuento las palabras totales del diccionario
		int numPalabrasFichero = 0;
		Scanner s = new Scanner(new FileInputStream(fichero));
		while(s.hasNextLine()) {
			numPalabrasFichero++;
			s.nextLine();
		}
		s.close();
		
		//creo un array con todas las palabras
		String[] palabrasFichero = new String[numPalabrasFichero];
		s = new Scanner(new FileInputStream(fichero));
		
		for(int i = 0;i<palabrasFichero.length;i++)
			palabrasFichero[i] = s.nextLine();
		
		s.close();
		
		// meto en la Tabla Hash N palabras aleatorias, de entre todas las del fichero.			
		String palabra;
		for(int i = 0; i<N; i++) {
			palabra = palabrasFichero[r.nextInt(numPalabrasFichero)];
			t.add(palabra);
//			System.out.println(palabra);
		}
		
		
//		// Tiempo de las operaciones básicas
		long inicio;
		long fin;
		
//		 Tiempo para buscar palabra	
		
//		palabra = palabrasFichero[r.nextInt(numPalabrasFichero)];
//		inicio= System.nanoTime();
//		t.contains(palabra);
//		fin = System.nanoTime();
//		System.out.println("Tiempo empleado en buscar una palabra: " + (fin-inicio) + " ns (K = " + K + ", N = " + N + ")");
//		
		// Tiempo medio para buscar una palabra
		int numRepeticiones = 1000;
		long tiempo = 0;
		for(int i = 0; i<numRepeticiones;i++) {
			palabra = palabrasFichero[r.nextInt(numPalabrasFichero)];
			inicio= System.nanoTime();
			t.contains(palabra);
			fin = System.nanoTime();
			tiempo+=fin-inicio;					
		}
		System.out.println("Tiempo medio empleado en buscar una palabra (calculado en " + numRepeticiones + " de repeticiones): " + (double)tiempo/numRepeticiones + " ns (K = " + K + ", N = " + N + ")");
	}
	

}
