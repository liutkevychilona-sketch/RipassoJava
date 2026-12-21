# RipassoJava

Raccolta di esercizi del corso Digital Horizons (EnAIP FVG, Trieste). I programmi da console in `src/` riprendono i fondamenti di Java: input da tastiera, cicli, collezioni, programmazione a oggetti e gestione delle eccezioni.

## Da dove iniziare

**Gestione Ristorante** è l’esercizio più utile per vedere come cambia il codice dopo un refactoring.

- [GestioneRistorante.java](src/GestioneRistorante.java): la prima versione gestisce la lettura, le voci del menu e il calcolo del prezzo medio nel `main`.
- [GestioneRistoranteV2.java](src/GestioneRistoranteV2.java): la seconda versione separa inserimento, visualizzazione e calcoli in metodi dedicati. Se viene inserito un testo al posto di un numero, intercetta l’errore, scarta la riga e chiede di riprovare.
- [Descrivibile.java](src/Descrivibile.java) e [Piatto.java](src/Piatto.java): il contratto comune usato per visualizzare gli elementi del menu, tra cui [Pizza](src/Pizza.java) e [Bevanda](src/Bevanda.java).

## Altri esempi

| Programma | Che cosa mostra |
| --- | --- |
| [Ingresso](src/Ingresso.java) | Input da console e condizioni per verificare l’età |
| [ContaPositivi](src/ContaPositivi.java) | Cicli e conteggio dei numeri positivi |
| [CercaCitta](src/CercaCitta.java) | Ricerca in una collezione di città |
| [Main](src/Main.java) e [Cane](src/Cane.java) | Creazione di oggetti e chiamata dei loro metodi |
| [Garage](src/Garage.java) | Ereditarietà con le classi [Veicolo](src/Veicolo.java) e [Auto](src/Auto.java) |

## Come eseguire gli esercizi

Con un JDK installato (ad esempio JDK 17), aprire il terminale nella cartella del repository:

```sh
javac -encoding UTF-8 -d out src/*.java
java -cp out GestioneRistoranteV2
```

Per confrontare le due versioni, eseguire `java -cp out GestioneRistorante`. Per avviare un altro esercizio, sostituire il nome della classe, ad esempio `java -cp out CercaCitta`. In IntelliJ IDEA si può aprire il repository, selezionare un JDK e avviare il metodo `main` della classe desiderata.
