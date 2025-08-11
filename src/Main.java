
public class Main {

	public static void main(String[] args) {

		Banco banco = new Banco("Banco Teste");
		
		Cliente c1 = new Cliente("Gustavo", "25236595320");
		Cliente c2 = new Cliente("Taciane", "78945612325");
		
		ContaCorrente conta1 = new ContaCorrente(c1);
		ContaPoupanca contaP1 = new ContaPoupanca(c1);
		
		ContaCorrente conta2 = new ContaCorrente(c2);
		ContaPoupanca contaP2 = new ContaPoupanca(c2);
	
		banco.adicionarContas(conta1);
		banco.adicionarContas(conta2);
		banco.adicionarContas(contaP1);
		banco.adicionarContas(contaP2);
		
		banco.listarContas();
		banco.buscarPorCpf("78945612325");
		
		conta1.depositar(200);
		conta2.depositar(300);
		contaP1.depositar(200);
		contaP2.depositar(500);
		banco.listarContas();
		
		conta1.transferir(150, conta2);
		conta2.transferir(200, contaP2);
		conta1.imprimirExtrato();
		conta2.imprimirExtrato();
		contaP1.imprimirExtrato();
		contaP2.imprimirExtrato();
		contaP2.transferir(300, conta1);
		contaP2.imprimirExtrato();
		conta1.imprimirExtrato();

		
	}

}
