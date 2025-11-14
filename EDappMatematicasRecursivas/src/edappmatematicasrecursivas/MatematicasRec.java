/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edappmatematicasrecursivas;

/**
 *
 * @author Isaac
 */
public class MatematicasRec {
    public static int factorial(int n)
    {
        int f = 1;
        if(n == 1 || n == 0)
            return f;
        else
            f = n * factorial(n-1);
        
        return f;
    }
    
    /* Mi codigo
    public static String revertir(int n)
    {
        
        String num = "";
        if(n/10 == 0)
            return num + n%10;
            
        num = num + n%10+ "  " + revertir(n/10);
        
        return num;
    }
    */ 
    //El codigo del profe
    public static void invertir (int n)
    {
        System.out.printf("%d  ", n%10);
        
        if( n > 0){
            
            if(n/10 == 0)
                return;
            
            invertir(n / 10);
        }
       
    }
    
    //Entero a binario
    /*
    public static void intABinario(int n)
    {
        
        if(n == 1){
            System.out.println("0");
            return;
        }else if( n <=0)
        {
            return;
        }
        
        int aux = 1;
        int ind = 0;
        while(aux <= n)
        {
            aux*=2;
            ind ++;
        }
        
        if(aux <= n)
        {
            System.out.println(ind);
            intABinario(n - aux);
        }else
        {
            System.out.println(ind-1);
            intABinario(n - aux/2);
        }
    }
    */
    
    public static String intABinario(int n)
    {
        String r = "";
        if(n == 0){
            return r;
        }
        
        r = intABinario(n/2) + n%2 + r;
        return r;
    }
    
    public static int fibonacci(int n)            
    {
        if(n == 1 || n == 2)
            return 1;
        
        return fibonacci(n-1) + fibonacci(n - 2);
        
    }
    //realizar una prueba de escritorio para n = 6;
    //Dibujar su funcionamiento en una pila
    
    //2.- Diseñe un metodo iteratibo para resolver la serie de fibonacci
    
    public static int fibonacciIterativo(int n)            
    {
        if(n == 1 || n == 2)
            return 1;
        
        int fib1 = 1;
        int fib2 = 1;
        int fib3 = 0;
        for(int i = 0; i < n - 2; i++)
        {
            fib3 = fib1 + fib2;
            
            fib1 = fib2;
            fib2 = fib3;
        }
        return fib3;
    }
    
}
