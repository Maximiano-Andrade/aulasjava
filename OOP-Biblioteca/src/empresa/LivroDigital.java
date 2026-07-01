package empresa;

public class LivroDigital extends Livro{
	private int download;
	private double tamanho;
	
	
	public int getDownload() {
		return download;
	}
	public void setDownload(int download) {
		this.download = download;
	}
	public double getTamanho() {
		return tamanho;
	}
	public void setTamanho(double tamanho) {
		this.tamanho = tamanho;
	}
	public LivroDigital() {
		super();
		// TODO Auto-generated constructor stub
	}
	public LivroDigital(String titulo, Autor autor, String genero, int edicao, int download, double tamanho) {
		super(titulo, autor, genero, edicao);
		this.download = download;
		this.tamanho = tamanho;
	}
	
	@Override
	public void info() {
		super.info();
		System.out.println("Download: " +  getDownload());
		System.out.println("Tamanho: "+ getTamanho());
	}
	
	
}
