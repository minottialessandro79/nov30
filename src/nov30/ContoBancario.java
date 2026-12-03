package nov30;

public class ContoBancario {
	public String nomeCorrentista;
	public String cognomeCorrentista;
	public double saldo;
	public double importoVersamento;
	public double importoPrelievo;
	public int tassoInteresse;
	
	public void Correntista() {
	System.out.println("Nome e cognome del correntista: " + nomeCorrentista + " " + cognomeCorrentista);
    System.out.println("Saldo iniziale: " + saldo + " euro");
	
	}
	public void Versamento() {
        saldo = saldo + importoVersamento;

        System.out.println("Versamento: " + importoVersamento + " euro");
        System.out.println("Saldo aggiornato: " + saldo + " euro");
	}
	
	public void Preleva() {
        saldo = saldo - importoPrelievo;

        System.out.println("Prelievo: " + importoPrelievo + " euro");
        System.out.println("Saldo aggiornato: " + saldo + " euro");
	}
	
    public void Interessi() {
        saldo = saldo + (saldo * tassoInteresse / 100);

        System.out.println("Saldo con interesse del " + tassoInteresse + "%: " + saldo + " euro");
	}
}
