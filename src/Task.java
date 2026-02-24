
public class Task {
	String nome;
	String descrizione;
	boolean isFatta;
	
	public Task(String nome, String descrizione) {
		super();
		this.nome = nome;
		this.descrizione = descrizione;
	}
	
	
	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	public String getDescrizione() {
		return descrizione;
	}
	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}
	public boolean isFatta() {
		return isFatta;
	}
	public void setFatta(boolean isFatta) {
		this.isFatta = isFatta;
	}
	
	@Override
	public String toString() {
	    return "Nome: " + nome +
	           " | Descrizione: " + descrizione +
	           " | Stato: " + (isFatta ? "Task fatta" : "Task non fatta");
	}
	
	

}
