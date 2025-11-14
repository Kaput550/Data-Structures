package ed_examen1_ventas;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Diana Marroquin
 */
public class Matrix {


        int [][] mat;
        
        public  Matrix(int m[][])
        {
            mat = new int [m.length][m[0].length];
            for(int i = 0; i < mat.length; i++)
                for(int j = 0; j < mat[0].length; j++)
                mat[i][j] = m[i][j];
        }
        
        public Matrix( Matrix mat)
        {
               this.mat = new int[mat.renglones()][mat.columnas()];
               for(int i = 0; i < this.mat.length; i++)
                   for(int j = 0; j < mat.columnas(); j++)
                       this.mat[i][j] = mat.valor(i, j);
        }
        
        
        public Matrix multiplicarMatrices(Matrix mat)
        {
            int [][] matC = new int[this.renglones()][mat.columnas()];
            
            Matrix matrizR = new Matrix(matC); //nuevo objeto para el return
            
            if(this.columnas()== mat.renglones())
            {
                for(int r = 0; r < matrizR.renglones(); r++)
                    for(int c = 0; c < matrizR.columnas(); c++)
                    {
                        matC[r][c] = 0;
                        for(int k = 0; k < this.columnas(); c++)
                            matrizR.mat[r][c] += this.valor(r, k)* mat.valor(k, c);
                    }
            }
            return matrizR;
        }
        
        public int renglones()
        {
            return mat.length;
        }
        
        public int columnas()
        {
            return mat[0].length;
        }
        
        public int valor(int i, int j)
        {
            return mat [i][j];
        }
        
        public double promedioColumna(int c)
        {
            double promedio = 0;
            
            for(int i = 0; i < renglones(); i++)
            {
                promedio += valor(i,c);
            }
            
            return promedio/renglones();
        }
        
        public double promedioRenglon(int r)
        {
            double promedio = 0;
            
            for(int i = 0; i < columnas(); i++)
            {
                promedio += valor(r,i);
            }
            
            return promedio/columnas();
        }
        
        public double promedioTotal()
        {
            double promedio = 0;
            
            for(int r = 0; r < renglones(); r++)
            {
                for(int c = 0; c<columnas(); c++)
                    promedio += valor(r,c);
            }
            
            return promedio/(columnas()*renglones());
        }
        
        
    }
    

