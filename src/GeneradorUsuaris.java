// Classe per generar contrasenyes d'usuaris 
import java.io.PrintWriter;
import java.io.Writer;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;


public class GeneradorUsuaris {
	Map<String, String> usuaris = new HashMap<>();

	public GeneradorUsuaris() {
		super();
		emplenarUsuaris();
		escriureFitxerUsuaris();
		
	}
	
	public Map<String, String> getUsuaris() {
		return usuaris;
	}

	public void escriureFitxerUsuaris() {
		PrintWriter fitxerSortida = null;
		try {
			fitxerSortida = new PrintWriter(new File("usuaris.txt"));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		for (String nomUsuari : this.usuaris.keySet()) {
			fitxerSortida.println(nomUsuari + ": " + this.usuaris.get(nomUsuari));
		}
		fitxerSortida.close();
	}
	
	private void emplenarUsuaris() {
		String[] contrasenyes = {
	            "123456",
	            "password",
	            "admin",
	            "qwerty",
	            "abc123",
	            "letmein",
	            "welcome",
	            "iloveyou",
	            "000000",
	            "user123",
	            "acidosi"
	        };
		
		for (int i = 0; i<10; i++) {
			String nomUsuari = "Usuari " + i;
			usuaris.put(nomUsuari, GeneradorHash.sha256(contrasenyes[i]));
			
		}
	}
	
}
