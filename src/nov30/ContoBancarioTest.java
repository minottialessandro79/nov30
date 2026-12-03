package nov30;

public class ContoBancarioTest {

	public static void main(String[] args) {
		
		ContoBancario conto = new ContoBancario();
		
		conto.nomeCorrentista = "Mario";
		conto.cognomeCorrentista = "Rossi";
        conto.saldo = 1600.0;
        conto.Correntista();
        conto.importoVersamento = 320.0;
        // metodo per versare
        conto.Versamento();
        conto.importoPrelievo = 60.0;
        // metodo per prelevare
        conto.Preleva();
        conto.tassoInteresse = 3;
        // metodo per chiamare interessi
        conto.Interessi();
        
        ContoBancario contoBis = new ContoBancario();
        
        contoBis.nomeCorrentista = "Italo";
        contoBis.cognomeCorrentista = "Svevo";
        contoBis.saldo = 2800.0;
        contoBis.Correntista();
        
        contoBis.importoVersamento = 150.0;
        contoBis.Versamento();
        
        contoBis.importoPrelievo = 50.0;
        contoBis.Preleva();
        
        contoBis.tassoInteresse = 3;
        contoBis.Interessi();
        
        ContoBancario contoTer = new ContoBancario();
        
        contoTer.nomeCorrentista = "Giulio";
        contoTer.cognomeCorrentista = "Cesare";
        contoTer.saldo = 3700.0;
        contoTer.Correntista();
        
        contoTer.importoVersamento = 450.0;
        contoTer.Versamento();
        
        contoTer.importoPrelievo = 200.0;
        contoTer.Preleva();
        
        contoTer.tassoInteresse = 3;
        contoTer.Interessi();
        		
	}

}
