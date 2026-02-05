import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

 public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Es genera un fitxer amb noms d'Usuaris i contrasenyes.
		GeneradorUsuaris usuaris = new GeneradorUsuaris();
		Scanner teclat = new Scanner(System.in);
		generarDiccionariSplit();
		
		int numFils = 1;
		String resposta = "";
		do {
			System.out.println("Vols fer un atac concurrent o no? (SI / NO)");
			resposta = teclat.nextLine();
			
			if (resposta.equalsIgnoreCase("no")) {
				System.out.println("Amb quants fils vols separar el fitxer?");
				numFils = teclat.nextInt();
				
			}
		} while (!(resposta.equalsIgnoreCase("si") || resposta.equalsIgnoreCase("no")));
		
		AtacDiccionari atacDiccionari = new AtacDiccionari(numFils, lecturaContrasenyesUsuaris());
		
	}

	private static String[] lecturaContrasenyesUsuaris () {
		Scanner fitxerEntrada = new Scanner("usuaris.txt");
		List<String> linies = new ArrayList<>();
		try {
			linies = Files.readAllLines(Paths.get("usuaris.txt"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String[] contrasenyesHash = new String[linies.size()];
		for (int i=0; i<linies.size(); i++) {
			contrasenyesHash[i] = linies.get(i);
		}
		
		return contrasenyesHash;
	}
	
	private static void generarDiccionariSplit() {
		Scanner fitxerEntrada = new Scanner("ca.dic");
		List<String> linies = new ArrayList<>();
		try {
			linies = Files.readAllLines(Paths.get("ca.dic"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		for (String linia : linies) {
			linia.split("/");
			System.out.println(linia);
		}
	}
}

