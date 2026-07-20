
package com.capacita.taskmanagerd.model;

public class TarefaPriorataria extends Tarefa{
    // 1 = alto, 2 = médio, 3 = baixo
    private int nivelPrioridade;
    
    public TarefaPriorataria(String titulo, String descricao, int nivelPrioridade){
      super(titulo, descricao);  
      this.nivelPrioridade = nivelPrioridade;
    }
    public int getNivelPrioridade(){
      return this.nivelPrioridade;   
    }
    public void setNivelPrioridade(int NivelPrioridade){
      this.nivelPrioridade = nivelPrioridade;   
    }
    
        @Override
    public String toString(){
      
     return super.toString() + " (Prioridade: " + nivelPrioridade + ")";
    }

}
