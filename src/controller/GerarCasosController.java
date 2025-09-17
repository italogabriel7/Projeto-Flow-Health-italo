package controller;

import java.util.List;
import model.GerarCasosService;
import model.GerarCasosModel;

public class GerarCasosController {
    
    
    private GerarCasosService gerarcasosService;

    public GerarCasosController() {
        
        this.gerarcasosService = new GerarCasosService();
    }
    
    
    public void NovoCaso(GerarCasosModel caso) throws Exception{
        System.out.println("Chegou na camada controller");
        System.out.println("Vou acionar a camada Model de servico");
        gerarcasosService.salvar(caso);
    }
    public void atualizar(GerarCasosModel caso) throws Exception{
         System.out.println("Chegou na camada controller");
        System.out.println("Vou acionar a camada Model de servico");
        gerarcasosService.salvar(caso);
    
    }
    
    public void novaturma(GerarCasosModel caso) throws Exception{
     System.out.println("Chegou na camada controller");
        System.out.println("Vou acionar a camada Model de servico");
        gerarcasosService.salvar(caso);
    }
    
    public void excluir(int id, GerarCasosModel caso) throws Exception{
         System.out.println("Chegou na camada controller");
        System.out.println("Vou acionar a camada Model de servico");
        gerarcasosService.salvar(caso);
    }
    public List<GerarCasosModel> listar(){
    return null;   
    
    }
    
  
}
