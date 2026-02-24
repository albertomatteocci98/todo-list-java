import java.util.Scanner;
import java.util.ArrayList;
public class to_do {
	private final static ArrayList <Task> tasks = new ArrayList <Task> ();
	
	public static void main(String[] args) {
		int scelta;
		do {
			Scanner input = new Scanner(System.in);
			System.out.println("Cosa vuoi fare con le tue task?");
			System.out.println("Inserisci 0 per terminare");
			System.out.println("Inserisci 1 per aggiungere una task");
			System.out.println("Inserisci 2 per visualizzare le task");
			System.out.println("Inserisci 3 per eliminare una task");
			System.out.println("Inserisci 4 se desideri segnare come conclusa una task!");
			System.out.println("Inserisci 5 se desideri cancellare tutte le task dalla lista");
			scelta = input.nextInt();
			input.nextLine(); 
			switch(scelta) {
			case 1:
				aggiungiTask(input);
				break;
			case 2:
				visualizzaTask();
				break;
			case 3:
				cancellaTask(input);
				break;
			case 4:
				completaTask(input);
				break;
			case 5:
				tasks.clear();
				visualizzaTask();
				break;
			case 0:
				System.out.println("Arrivederci!");
				break;
				default:
			}
		}while(scelta != 0);

}
	public static void aggiungiTask(Scanner scanner) {
		System.out.println("Dai un nome alla task");
		String name = scanner.nextLine();
		scanner.nextLine(); 
		System.out.println("Descrivi in cosa consiste la task");
		String descrizione = scanner.nextLine();
		tasks.add(new Task(name, descrizione));
		System.out.println("Hai aggiunto la task con successo!");
	}
	
	public static void visualizzaTask() {
		if (tasks.isEmpty()){
			System.out.println("Non c'è nessuna task");
		}
		else {
			for(int i = 0; i < tasks.size(); i++) {
				System.out.println(tasks.get(i));
			}
		}
	}
	
	public static void cancellaTask(Scanner scanner) {
		String daCancellare;
		int contaCorrispondenze = 0;
		System.out.println("Scrivi la task che vuoi cancellare dalla lista");
		daCancellare = scanner.nextLine();
		scanner.nextLine();
		for(int i = 0; i<tasks.size(); i++) {
			if(daCancellare.equalsIgnoreCase(tasks.get(i).getNome())) {
				contaCorrispondenze ++;
				tasks.remove(tasks.get(i));
				System.out.println("Task rimossa con successo!");
				if(tasks.isEmpty()) {
					System.out.println("Al momento non hai altre task disponibili");
				}else {
					System.out.println("Elenco task: ");
					visualizzaTask();
				}
			}
		}
		if(contaCorrispondenze == 0) {
			System.out.println("La task che cerchi non è presente all'interno della lista");
		}
	}
	
	private static void completaTask(Scanner scanner) {
		int conta = 0;
		System.out.println("Scrivi il nome della task che hai completato");
		String nomeCompletata = scanner.nextLine();
		scanner.nextLine();
		for(int i = 0; i < tasks.size(); i++) {
			if(nomeCompletata.equalsIgnoreCase(tasks.get(i).getNome())) {
				conta ++;
				tasks.get(i).isFatta = true;
			}
		}
		if(conta == 0) {
			System.out.println("La task che cderchi non è presente all'interno della lista");
		}
		
	}
		
}

