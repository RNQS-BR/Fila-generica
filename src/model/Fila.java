
package model;


public class Fila<T> {
   No<T> inicio;
   No<T> fim;
   public Fila(){
      inicio = null;
      fim = null;
  }                         
  
  public boolean isEmpty(){
      if(inicio == fim && inicio == null){
          return true;
      }
      return false;
  }
  
  public void Insert(T valor){
      No elemento = new No<>();
      elemento.dado = valor;
      elemento.proximo = null;
      if(isEmpty()){
          inicio = elemento;
          fim = elemento;
      } else{
          fim.proximo = elemento;
          fim = elemento;
      }
  }
  
  public T remove() throws Exception{
      if(isEmpty()){    
          throw new Exception("fila vazia");
      }
      T valor = inicio.dado;
      if(inicio == fim && inicio != null){
          inicio = null;
          fim = null;
      }else {
          inicio = inicio.proximo;
      }
      return valor;
  }
  
  public void list() throws Exception{
      if(isEmpty()){
          throw new Exception("fila vazia");
      }
      No<T> auxiliar = inicio;
      while(auxiliar != null){
         System.out.print(auxiliar.dado + " ");
         auxiliar = auxiliar.proximo;
      }
  }

  public int size(){
      int cont = 0;
      No<T> auxiliar = inicio;
      while(auxiliar != null){
          cont++;
          auxiliar = auxiliar.proximo;
      }
    return cont;
  }    
}
