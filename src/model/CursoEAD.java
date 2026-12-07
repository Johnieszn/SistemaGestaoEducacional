package model;

public class CursoEAD extends Curso {
    
    String plataformaVirtual;
    
    public CursoEAD(String nome, String codigo, int cargaHoraria, String plataformaVirtual) {
        super(nome, codigo, cargaHoraria);
        this.plataformaVirtual = plataformaVirtual;
    }
    
    @Override
    public void detalharCurso(){
        System.out.println(this.nome);
        System.out.println(this.codigo);
        System.out.println(this.cargaHoraria);
        System.out.println(this.plataformaVirtual);
    }
    
}
