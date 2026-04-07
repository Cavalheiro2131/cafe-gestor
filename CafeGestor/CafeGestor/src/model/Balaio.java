/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author jocav
 */


public class Balaio {
    private Funcionario funcionario;
    private TipoCafe tipoCafe;
    private int quantidade;

    public Balaio(Funcionario funcionario, TipoCafe tipoCafe, int quantidade) {
        this.funcionario = funcionario;
        this.tipoCafe = tipoCafe;
        this.quantidade = quantidade;
    }

    public void exibirRegistro() {
        System.out.println("Funcionário: " + funcionario.getNome());
        System.out.println("Café: " + tipoCafe.getNome());
        System.out.println("Quantidade: " + quantidade);
    }
}