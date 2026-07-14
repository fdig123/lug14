package cellulare;

import java.util.Scanner;


public class Cellulare {
	public int selettore;
	public boolean spegni=false;
	private double creditoDisponibile;
	private int chiamateEffettuate = 0,tariffa;
	public int[] tariffe = {10,7,12};
	public String numero;
	
	
	Scanner input = new Scanner(System.in);
	
	
	
	
	public void selezione() {
		while(spegni==false) {
		System.out.print("\n1 Ricarica\n2 Imposta tarifa\n3 Chiamata\n4 Credito\n5 Contatore chiamate\n6 Azzera chiamate\n7 Spegni\n------------\n\nInserisci un'opzione: ");
		selettore= input.nextInt();
		switch(selettore) {
		case 1:
			ricarica();
			break;
		case 2:
			impostaTariffa();
			break;
		case 3:
			chiamata();
			break;
		case 4:
			visualizzaCredito();
			break;
		case 5:
			visualizzaChiamate();
			break;
		case 6:
			azzeraChiamate();
			break;
		case 7:
			spegni();
			break;
		default:
			System.out.println("Errore nella selezione");
		}
		}
	}
	
	public void ricarica() {
		System.out.println("Quanti euro desideri ricaricare?\nUsare la virgola per i centesimi\n");
		double aggiungi=input.nextDouble();
		creditoDisponibile+= aggiungi;
		System.out.println("Hai ricaricato: "+aggiungi+"€");
	}
	
	public void impostaTariffa() {
		System.out.println("Seleziona una di queste tariffe:\n1 10.00€: 500 minuti e 100Giga\n2 7€: 100 minuti e 50Giga\n3 12€: 1000 minuti e 200Giga");
		int varTariffa= input.nextInt();
		switch(varTariffa) {
		case 1:
			if(creditoDisponibile>=10) {
			tariffa=1;
			creditoDisponibile-=10;
			System.out.println("Tariffa selezionata con successo");
			}else {
				System.out.println("Non hai abbastanza denaro");
			}
			break;
		case 2:
			if(creditoDisponibile>=7) {
				tariffa=2;
				creditoDisponibile-=7;
				System.out.println("Tariffa selezionata con successo");
				}else {
					System.out.println("Non hai abbastanza denaro");
				}
			break;
		case 3: 
			if(creditoDisponibile>=12) {
				tariffa=3;
				creditoDisponibile-=12;
				System.out.println("Tariffa selezionata con successo");
				}else {
					System.out.println("Non hai abbastanza denaro");
				}
			break;
		default:
			System.out.println("ERRORE");
		}
	}
	
	public void chiamata() {
		if(tariffa!=0) {
			input.nextLine();
		System.out.print("Inserire il numero di telefono: ");
		String numero = input.nextLine();
		int numeroDiTelefono = numero.length();
		if(numeroDiTelefono <=15 && numeroDiTelefono>=11) {
		chiamateEffettuate++;
		System.out.println("Chiamata effettuata");
	}else{
		System.out.println("Errore nella digitazione del numero");
	}
		}else {
			System.out.println("Credito insufficiente, ricarica e seleziona una tariffa");
		}
		
	}
	public void visualizzaCredito() {
		System.out.println("Il tuo credito è di: "+creditoDisponibile+"€");
	}
	
	public void visualizzaChiamate() {
		System.out.println("Le chiamate effettuate sono: "+chiamateEffettuate);
}
	public void azzeraChiamate() {
		chiamateEffettuate=0;
		System.out.println("Le tue chiamate effettutate sono state azzerate");
	}
	
	public void spegni() {
		System.out.println("Spegnimento telefono");
		spegni=true;
	}
}