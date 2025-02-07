package maquina1995.nlp.procesing;

import java.util.List;
import java.util.Properties;

import edu.stanford.nlp.pipeline.CoreDocument;
import edu.stanford.nlp.pipeline.StanfordCoreNLP;

public class Main {

	public static void main(String[] args) {

		// Creamos las properties de la config de la libreria stanford
		Properties props = new Properties();
		props.setProperty("annotators", "tokenize, pos, lemma, ner, parse");
		// Usamos las properties para crear la pipe que analizara el texto
		StanfordCoreNLP pipeline = new StanfordCoreNLP(props);

		// Texto a analizar
		String texto = """
				Tamara, con su espíritu aventurero y su pasión por las ciudades vibrantes, siempre había soñado con visitar Madrid.
				Después de años de planificación y preparación, finalmente había llegado el momento.
				Con su maleta llena de ropa cómoda para caminar y una emoción que apenas podía contener,
				Tamara abordó el avión que la llevaría a través del cielo azul hasta la capital española.
				""";

		// Pregunta sobre el texto
		String pregunta = "¿ Donde se va %s?";
		String personaBuscar = "Tamara";

		// Muestra de datos por pantalla
		System.out.println("------------- Texto: --------------\n" + texto);
		pregunta = String.format(pregunta, personaBuscar);
		System.out.println("------------- Pregunta: -----------\n" + pregunta);

		// Creamos un documento a partir del texto para que la librería pueda procesarlo
		CoreDocument document = new CoreDocument(texto);

		// usamos la pipe para que empiece el procesamiento
		pipeline.annotate(document);

		// Iteramos sobre las oraciones

		document.sentences().stream()
			// Filtramos las oraciones que contengan la variable "personaBuscar"
			.filter(sentence -> sentence.text().contains(personaBuscar))
			// Iteramos por cada una resultante
			.forEach(sentence -> {
				
				// La libreria nos clasifica cada palabra con su tipo (estan por posicion)
				List<String> palabras = sentence.tokensAsStrings();
				List<String> tiposEntidades = sentence.nerTags();

				// aqui usamos un for-tradicional por simplicidad
				for (int i = 0; i < palabras.size(); i++) {
					
					// Como dijimos antes cada palabra
					String palabraActual = palabras.get(i);
					// tiene un significado y estan "enlazadas" por posicion i
					String tipoEntidadActual = tiposEntidades.get(i);

					// Ahora solo tenemos que encontrar el tipo de palabra CITY para encontrar la respuesta deseada
					// Si en el texto hay varias ciudades nos las mostrará esta solucion solo funciona para cuando se nombra 1 sola vez
					// el sitio donde nuestro personaje del texto va a ir
					if (tipoEntidadActual.equals("CITY")) {
						System.out.println("\n------------- Respuesta: ----------\n" + palabraActual);
					}
				}
		});
	}
}