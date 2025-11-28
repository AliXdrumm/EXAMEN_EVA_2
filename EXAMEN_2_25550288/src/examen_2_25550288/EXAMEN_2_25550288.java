/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package examen_2_25550288;

import java.util.Scanner;

/**
 *
 * @author invitado
 */
public class EXAMEN_2_25550288 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner ( System.in);
        System.out.println("----------------PIRAMIDES-------------");
        System.out.println("Bienvenido!!" + "Introduzca el número de la cantidad de asterizcos");
        int aster = input.nextInt();
        int dato;
        
        do{
        for(int i = 0; i < 3; i++){
        int resi = aster % 2;
        if(resi == 0){
           
            for (int j = 1; j <= aster; j++) {
               
            for (int r = 0; r <= i; r++) {
                
                System.out.print("*");
                
            }
                System.out.print("");
            }
           
            
        }else
                
            for (int j = 1; j <= 3 ; j++) {
            for (int r = 0; r <= i; r++) {
                System.out.print("*");
                
            }
                System.out.print("");
            }
                System.out.println("");
                 
        }
            System.out.println("Quieres volver? 1 yes/ 2 no");
         dato = input.nextInt();
        }while(dato < 2);
        }
            
        
    }
    

