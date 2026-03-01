/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructuras;

/**
 *
 * @author Aldriv
 */

public class ArbolBinario {

  
    private class Nodo {

        int valor;
        Nodo izquierda;
        Nodo derecha;

        public Nodo(int valor) {
            this.valor = valor;
            izquierda = null;
            derecha = null;
        }
    }

    private Nodo raiz;

    public ArbolBinario() {
        raiz = null;
    }

    
    public void insertar(int valor) {
        raiz = insertarRecursivo(raiz, valor);
    }

    private Nodo insertarRecursivo(Nodo actual, int valor) {

        if (actual == null) {
            return new Nodo(valor);
        }

        if (valor < actual.valor) {
            actual.izquierda = insertarRecursivo(actual.izquierda, valor);
        } else if (valor > actual.valor) {
            actual.derecha = insertarRecursivo(actual.derecha, valor);
        }

        return actual;
    }


    public boolean buscar(int valor) {
        return buscarRecursivo(raiz, valor);
    }

    private boolean buscarRecursivo(Nodo actual, int valor) {

        if (actual == null) {
            return false;
        }

        if (valor == actual.valor) {
            return true;
        }

        if (valor < actual.valor) {
            return buscarRecursivo(actual.izquierda, valor);
        } else {
            return buscarRecursivo(actual.derecha, valor);
        }
    }
}
