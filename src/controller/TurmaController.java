package controller;

import model.Turma;
import model.TurmaService;


public class TurmaController {
    
    TurmaService novaturma;
    public TurmaController() {
        
        this.novaturma = new TurmaService();
    }
    
    
    
     public void NovaTurma(Turma caso) throws Exception{
        System.out.println("Chegou na camada controller");
        System.out.println("Vou acionar a camada Model de servico");
        novaturma.salvar(caso);
    }
}
