package nov30;

public class ContoBancarioTest {

	public static void main(String[] args) {		
		ContoBancario conto = new ContoBancario();

        conto.nomeCorrentista = "Mario";
        conto.cognomeCorrentista = "Rossi";
        conto.saldo = 1000.0;
        conto.importoVersamento = 500.0;
        conto.importoPrelievo = 200.0;
        conto.tassoInteresse = 3;

        conto.Correntista();
	}

}
