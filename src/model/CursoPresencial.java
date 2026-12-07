package model;

public class CursoPresencial extends Curso {
    
    String salaAula;
    
    public CursoPresencial(String nome, String codigo, int cargaHoraria, String salaAula) {
        super(nome, codigo, cargaHoraria);
        this.salaAula = salaAula;
    }
    
    @Override
    public void detalharCurso(){
        System.out.println(this.nome);
        System.out.println(this.codigo);
        System.out.println(this.cargaHoraria);
        System.out.println(this.salaAula);
    }
}
