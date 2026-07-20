/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.capacita.taskmanagerd.controller;
import com.capacita.taskmanagerd.exception.TarefaInvalidaException;
import com.capacita.taskmanagerd.model.Tarefa;
import java.util.ArrayList;
/**
 *
 * @author User
 */
public class TaskManager {
    private ArrayList<Tarefa> tarefas;
    
    public TaskManager(){
        this.tarefas = new ArrayList<>();
        
    }
    
    public void adicionarTarefa(Tarefa tarefa) throws TarefaInvalidaException{
       if (tarefa == null) {
            throw new TarefaInvalidaException("A tarefa não pode ser nula.");
        }
        
  
        if (tarefa.getTitulo() == null || tarefa.getTitulo().trim().isEmpty()){  
            throw new TarefaInvalidaException("O título da tarefa não pode estar vazio.");
        }
        
    tarefas.add(tarefa);
       
    }
    
    public void listarTarefas(){ 
        if (tarefas.isEmpty()){    
         System.out.println("Nenhuma tarefa encontrada");
         return;
         }
        
        for(int i = 0; i < tarefas.size(); i++){
            System.out.println((i+1) + ". " + tarefas.get(i).toString());
            
            
            
        }
    }
    
    public void concluirTarefa(int indice)throws TarefaInvalidaException{
        
        if(indice < 0 || indice >= tarefas.size()) {
         throw new TarefaInvalidaException("Índice de tarefa inválido.");   
        }
      tarefas.get(indice).concluir();
    }
    
    public void removerTarefa(int indice)throws TarefaInvalidaException{
       validarIndice(indice);
      tarefas.remove(indice);
    }
    
    private void validarIndice(int indice)throws TarefaInvalidaException{
         if(indice < 0 || indice >= tarefas.size()) {
            throw new TarefaInvalidaException("Índice de tarefa inválido.");   
        }
        
        }


    }