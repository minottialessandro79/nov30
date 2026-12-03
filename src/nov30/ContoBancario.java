package nov30;

public class ContoBancario {
	public String nomeCorrentista;
	public String cognomeCorrentista;
	public double saldo;
	public double saldoAggiornato;
	public double importoVersamento;
	public double importoPrelievo;
	public int tassoInteresse;
	
	public void Correntista() {
		System.out.println("Nome e cognome del correntista: " + nomeCorrentista + " " + cognomeCorrentista);

        System.out.println("Saldo iniziale: " + saldo + " euro");

        // Versamento
        saldoAggiornato = saldo + importoVersamento;

        System.out.println("Versamento: " + importoVersamento + " euro");
        System.out.println("Saldo aggiornato: " + saldoAggiornato + " euro");

        // Prelievo
        saldoAggiornato = saldoAggiornato - importoPrelievo;

        System.out.println("Prelievo: " + importoPrelievo + " euro");
        System.out.println("Saldo aggiornato: " + saldoAggiornato + " euro");

        // Calcolo interessi
        saldoAggiornato = saldoAggiornato + (saldoAggiornato * tassoInteresse / 100);

        System.out.println("Saldo con interesse del " + tassoInteresse + "%: " + saldoAggiornato + " euro");
	}
	
	
}
