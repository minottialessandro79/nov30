package nov30;

public class ContoBancarioTest {

	public static void main(String[] args) {
		
		ContoBancario conto = new ContoBancario();
		
		conto.nomeCorrentista = "Mario";
		conto.cognomeCorrentista = "Rossi";
        conto.saldo = 1000.0;
        conto.Correntista();
        conto.importoVersamento = 500.0;
        // metodo per versare
        conto.Versamento();
        conto.importoPrelievo = 200.0;
        // metodo per prelevare
        conto.Preleva();
        conto.tassoInteresse = 3;
        // metodo per chiamare interesse
        conto.Interessi();
	}

}
