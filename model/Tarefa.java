/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.capacita.taskmanagerd.model;

public class Tarefa implements ITarefa{
    private String titulo;
    private String descricao;
    private boolean concluido;
    
    public Tarefa(String titulo, String descricao){
        this.titulo = titulo;
        this.descricao = descricao;
        this.concluido = false;
                
    }
    public String getTitulo(){
        return this.titulo;
    }
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }
    public String getDescricao(){
        return this.descricao;
    }
    public void setDescricao(String descricao){
        this.descricao = descricao;
    }
    public boolean getConcluido(){
        return this.concluido;
    }
    public void setConcluido(boolean concluido){
        this.concluido = concluido;
    }
    @Override
    public void concluir(){
        this.concluido = true;
    }
    
    @Override
    public String toString(){
      String status = "";   
      if(this.concluido){
       status = "[X]";   
      } else{
       status = "[ ]";  
      }
      return status + "" + titulo + "-" + descricao;
    }
}
