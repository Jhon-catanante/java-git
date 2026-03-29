package com.exemplo.escola;

public class Professor {
  //atributos privados,usa metodo constructor que é especial para adcionar parametros a atributos privados
  
  private String nome;
  private String email;
  private String disciplina;
  private int idade;


  //Crianado metodo constructor

  public Professor(String nome, String email,String disciplina, int idade){
      this.nome = nome;
      this.email = email;
      this.disciplina = disciplina;
      this.idade = idade;


  }
//geters um metedo publico para permitir ler os atributos privados
 public String getNome(){return nome;}
 public String getEmail(){return email;}
 public String getDisciplina(){return disciplina;}
 public int getIdade(){return idade;}


  
}
