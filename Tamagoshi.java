public class Tamagoshi {
  // a. atributos
  private String name;
  private int fome;
  private int idade;
  private int saude;

  // Construtor para facilitar a criação

  public Tamagoshi(String name, int fome, int idade, int saude) {
    this.name = name;
    this.fome = fome;
    this.idade = idade;
    this.saude = saude;
  }

  // b. Metodos de alteração (Set)
  public void alteraName(String name) {
    this.name = name;
  }

  public void alterarFome(int fome) {
    this.fome = fome;
  }

  public void alterarIdade(int idade) {
    this.idade = idade;
  }

  public void alterarSaude(int saude) {
    this.saude = saude;
  }

  // c. Métodos de Retornar (Get)
  public String retonarName() {
    return name;
  }

  public int retornarFome() {
    return fome;
  }

  public int retornarIdade() {
    return idade;
  }

  public int retornarSaude() {
    return saude;
  }

  // d. Métodos de impressão
  public void imprimir() {
    System.out.println("Nome: " + this.name);
    System.out.println("Fome: " + this.fome);
    System.out.println("Idade: " + this.idade);
    System.out.println("Saude: " + this.saude);
    System.out.println(" ");
  }

  // e. Método para testar dois Tamagoshi
  public static void main(String[] args) {

    // Estado incial do Tamagoshi
      Tamagoshi t0 = new Tamagoshi("Kit", 5, 5, 25);
    
    // Instanciando dois Tamagoshi
      Tamagoshi t1 = new Tamagoshi("Kit", 5, 5, 25);
      Tamagoshi t2 = new Tamagoshi("Kit", 5, 5, 25);
      
      // alterando atributos
      t1.alterarFome(10);
      t1.alterarSaude(15);
      
      t2.alteraName("GATAUM");
      t2.alterarFome(5);

      // Resultados
      System.out.println("Tamagoshi Inicial");
      t0.imprimir();

      System.out.println("Tamagoshi 1");
      t1.imprimir();

      System.out.println("Tamagoshi 2");
      t2.imprimir();
  }
}

