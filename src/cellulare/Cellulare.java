package cellulare;

import java.util.Scanner;


public class Cellulare {
	public int selettore,varTariffa=0;
	public boolean spegni=false;
	private double creditoDisponibile,tariffa;
	private int chiamateEffettuate = 0;
	public String numero;
	public double centesimi,minuti;
	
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
		System.out.println("Scegli una tariffa:\n1 10 centesimi/ 1 minuto\n2 20 centesimi/ 3 minuti\n3 40 centesimi / 5 minuti");
		int varTariffa= input.nextInt();
		switch(varTariffa) {
		case 1:
			centesimi=0.10;
			minuti=1;
			break;
		case 2:
			centesimi=0.20;
			minuti=3;
			break;
		case 3:
			centesimi=0.40;
			minuti=5;
			break;
		default:
			System.out.println("Errore");
			varTariffa=0;
		}
		
	}
	
	public void chiamata() {
		if(varTariffa!=0) {
		System.out.print("Quanto vuoi stare in chiamata?");
		int minChiamata= input.nextInt();
		if(minChiamata<=0) {
			System.out.println("I minuti non possono essere negativi o 0");
		}else {
			tariffa=(minChiamata*centesimi)/minuti;
			input.nextLine();
		System.out.print("Inserire il numero di telefono: ");
		String numero = input.nextLine();
		int numeroDiTelefono = numero.length();
		if(numeroDiTelefono <=15 && numeroDiTelefono>=11) {
			if(tariffa<=creditoDisponibile) {
			creditoDisponibile-=tariffa;
		chiamateEffettuate++;
		System.out.println("Chiamata effettuata");
			}else {
			System.out.println("Chiamata interrotta, credito azzerato");
			creditoDisponibile=0;
		}
	}else{
		System.out.println("Errore nella digitazione del numero");
	}
		}
		}else {
			System.out.println("Non hai selezionato nessuna tariffa");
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