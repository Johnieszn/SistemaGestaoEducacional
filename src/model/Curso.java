package model;
public class Curso implements Relatorio {

String nome;
String codigo;
int cargaHoraria;

public Curso(String nome, String codigo, int cargaHoraria) {
    
    if (nome.isBlank()) {
        throw new IllegalArgumentException("Nome inválido");
    }
    
    if (codigo.isBlank()) {
        throw new IllegalArgumentException("Código inválido");
    }
    
    if (cargaHoraria <= 0) {
        throw new IllegalArgumentException("Carga horária inválida");
    }
    
    this.nome = nome;
    this.codigo = codigo;
    this.cargaHoraria = cargaHoraria;
        
}

public void detalharCurso(){
    System.out.println(this.nome);
    System.out.println(this.codigo);
    System.out.println(this.cargaHoraria);
}


@Override
public void gerarRelatorio() {
    System.out.println("=== RELATORIO DO CURSO ===");
    System.out.println("Nome: " + this.nome);
    System.out.println("Codigo: " + this.codigo);
    System.out.println("Carga horaria: " + this.cargaHoraria);
}

public String getCodigo() {
    return this.codigo;
}
    
}
