import java.util.Scanner;
public class examen_u2{
    //desde aqui se inicia el codigo fuente
    public static void main(String [] args){
        //declaracion de variables
        Scanner sc = new Scanner (System.in);
        int menor_hombre=0, joven_hombre=0, adulto_joven_hombre=0, adulto_hombre=0, adulto_mayor_hombre=0;
        int menor_mujer=0, joven_mujer=0, adulto_joven_mujer=0, adulto_mujer=0, adulto_mayor_mujer=0;
        char continuar='n', sexo;
        //inicio del ciclo while
        while (continuar != 's'){
         System.out.println("ingresa tu sexo(m,f): ");
         sexo = sc.next().charAt(0);
         sexo++;

        System.out.println("ingresa tu edad: ");
        int edad =sc.nextInt();
        edad++;

        System.out.println("deseas salir? ");
        continuar= sc.next().charAt(0);
        //comparacion de edades
        //apartado de hombres
        if(sexo=='m' ){
        }if (edad >=1 && edad <=15){
            menor_hombre++;
        }if (edad >=16 && edad <=21){
            joven_hombre++;
        }if (edad>=22 && edad <=30){
            adulto_joven_hombre++;
        }if (edad >=31 && edad <=60){
            adulto_hombre++;
        } if (edad>=60){
            adulto_mayor_hombre++;
        }
        //apartado de mujeres
        if(sexo=='f'){
        }if (edad >=1 && edad <=15){
            menor_mujer++;
        }if (edad >=16 && edad <=21){
            joven_mujer++;
        }if (edad>=22 && edad <=30){
            adulto_joven_mujer++;
        }if (edad >=31 && edad <=60){
            adulto_mujer++;
        } if (edad>=60){
            adulto_mayor_mujer++;
        }
        }
        //impresion en pantalla de lo que se tiene
        //espacio de mujeres
        System.out.println("tienes "+menor_mujer+" mujeres menores");
        System.out.println("tienes "+joven_mujer+" mujeres jovenes");
        System.out.println("tienes "+adulto_joven_mujer+" mujeres adultas jovenes");
        System.out.println("tienes "+adulto_mujer+" mujeres adultas");
        System.out.println("tienes "+adulto_mayor_mujer+" mujeres adultas mayores");
        //espacio de hombres
        System.out.println("tienes "+menor_hombre+" hombre menores");
        System.out.println("tienes "+joven_hombre+" hombres jovenes");
        System.out.println("tienes "+adulto_joven_hombre+" hombres adultos jovenes");
        System.out.println("tienes "+adulto_hombre+" hombres adultos");
        System.out.println("tienes "+adulto_mayor_hombre+" hombres adultos mayores");
    }
    }
