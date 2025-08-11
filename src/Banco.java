import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Banco {

	private String nome;
	private List<Conta> contas = new ArrayList<>();

	
	public Banco(String nome) {
		this.nome = nome;
		
	}
	
	public void adicionarContas(Conta conta) {
		contas.add(conta);
		
	}
	
	public void listarContas() {
		System.out.println("==== Contas Cadastradas ====");
		for(Conta c : contas) {
			c.imprimirInfosComuns();
			System.out.println("-------------------------");
		}
	}
	
	public Conta buscarPorCpf(String cpf) {
	    Optional<Conta> conta = contas.stream()
	            .filter(c -> c.getCliente().getCpf().equals(cpf))
	            .findFirst();

	        conta.ifPresentOrElse(
	            c -> System.out.println("Conta encontrada: " + c.getCliente().getNome()),
	            () -> System.out.println("Nenhuma conta encontrada para CPF: " + cpf)
	        );

	        return conta.orElse(null);
	    }
}