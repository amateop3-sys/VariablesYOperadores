package declaracion_y_uso_de_variables;

import java.util.Scanner; /* exportacion para poder usar el scanner */
	

public class Variables {
	
		

	public static void main(String[] args) {
		
		
	Scanner entrada = new Scanner(System.in); /* nos permitirá utilizar la entrada de datos */
	
	 System.out.println("\n...... DECLARACION Y USO DE VARIABLES .....");
	
	int entero;
	double decimal;
	String cadena;
	boolean verdadero=true;
	
	System.out.print("INGRESE UN VALOR DE TIPO ENTERO :");
	entero = entrada.nextInt(); /* despues del punto utilizamos su respectivo tipo de dato como int, double, etc */
	
	System.out.print("INGRESE UN VALOR DE TIPO DECIMAL :");
	decimal = entrada.nextDouble();
	
	System.out.print("INGRESE UN VALOR DE TIPO CADENA :");
	cadena = entrada.next();
	
	System.out.print("INGRESE UN VALOR DE TIPO BOOLEANO :");
	verdadero = entrada.nextBoolean();
	
	System.out.println("EL VALOR ENTERO ES : "+entero); /* se imprime*/
	System.out.println("EL VALOR DECIMAL ES : "+decimal);
	System.out.println("EL VALOR DE CADENA ES : "+cadena);
	System.out.println("EL VALOR BOOLEANO ES : "+verdadero);
	
	
	
	 System.out.println("\n\n");
	
	 System.out.println("\n.....OPERACIONES MATEMÁTICAS .....");
	 
	 /*OPERACIONES CON DATOS ENTEROS*/
	 
	 int num1, num2;
	 
	 System.out.print("INGRESE EL PRIMER NUMERO : "); /*pedimos 2 numeros enteros para operar*/
	 num1= entrada.nextInt();
	 
	 System.out.print("INGRESE EL SEGUNDO NUMERO : ");
	 num2= entrada.nextInt();
	 

     System.out.println("SUMA : " + (num1 + num2));
     System.out.println("RESTA : " + (num1 - num2));
     System.out.println("MULTIPLICACIÓN : " + (num1 * num2));
     System.out.println("DIVISIÓN : " + (num1 / num2));
     
     
     
     System.out.println("\n\n"); /* es como dar 2 salto de linea, lo puse para que no saliera muy junto el texto en la consola*/
     
	/*TIPO DOUBLE*/
     
     double d1, d2; /* puse variables sencillas de recordar*/
     
     System.out.print("INGRESE EL PRIMER NUMERO DECIMAL (double) : ");
     d1= entrada.nextDouble();
     
	
     System.out.print("INGRESE EL SEGUNDO NUMERO DECIMAL (double) : ");
     d2= entrada.nextDouble();
	
	
     System.out.println("SUMA : " + (d1 + d2));
     System.out.println("RESTA : " + (d1 - d2));
     System.out.println("MULTIPLICACIÓN : " + (d1 * d2));
     System.out.println("DIVISIÓN : " + (d1 / d2));
	
	
     System.out.println("\n\n");
     
     /*TIPO FLOTANTE*/
	
     float f1, f2;
     
     System.out.print("INGRESE EL PRIMER NUMERO DECIMAL (float): ");
     f1= entrada.nextFloat();
     
	
     System.out.print("INGRESE EL SEGUNDO NUMERO DECIMAL (float): ");
     f2= entrada.nextFloat();
	
	
     System.out.println("SUMA : " + (f1 + f2));
     System.out.println("RESTA : " + (f1 - f2));
     System.out.println("MULTIPLICACIÓN : " + (f1 * f2));
     System.out.println("DIVISIÓN : " + (f1 / f2));
	
	
	
     System.out.println("\n\n");
     
     /*TIPO SHORT*/
     
     short sh1, sh2;
     
     System.out.print("INGRESE EL PRIMER NUMERO (short):");
     sh1= entrada.nextShort();
     
     System.out.print("INGRESE EL SEGUNDO NUMERO (short):");
     sh2= entrada.nextShort();
     
     System.out.println("SUMA : " + (sh1 + sh2));
     System.out.println("RESTA : " + (sh1 - sh2));
     System.out.println("MULTIPLICACIÓN : " + (sh1 * sh2));
     System.out.println("DIVISIÓN : " + (sh1 / sh2));
  
     
     
     System.out.println("\n\n");
     
     /*TIPO BYTE*/
     
     
     byte by1, by2;
     
     System.out.print("INGRESE EL PRIMER NUMERO (byte) :");
     by1= entrada.nextByte();
     
     
     System.out.print("INGRESE EL SEGUNDO NUMERO (byte) :");
     by2= entrada.nextByte();
     
     
     System.out.println("SUMA : " + (by1 + by2));
     System.out.println("RESTA : " + (by1 - by2));
     System.out.println("MULTIPLICACIÓN : " + (by1 * by2));
     System.out.println("DIVISIÓN : " + (by1 / by2));
     
     
     
     
     
    
     System.out.println("\n.... OPERACIONES LOGICAS .....");
     System.out.println("\n\n");
     
     
     int comp1, comp2;
     
     System.out.print("INGRESE UN VALOR : ");
     	comp1=entrada.nextInt();
     	
     	
     System.out.print("INGRESE UN VALOR : ");
      	comp2=entrada.nextInt();
      		
     	
     
     System.out.println("¿EL PRIMER NUMERO ES MAYOR? :" + (comp1 > comp2));
     System.out.println("¿EL SEGUNDO NUMERO ES MENOR? :" + (comp2 < comp1));
     System.out.println("¿SON IGUALES? :" + (comp1 == comp2));

     System.out.println("¿LOS 2 SON POSITIVOS? :" + (comp1 > 0 && comp2 > 0)); /*use un and para obtener usa salida positiva de cada variable*/
     System.out.println("¿ALMENOS 1 ES POSITIVO? :" + (comp1 > 0 || comp2 > 0)); /*use una compuerta logica or*/

	


     System.out.println("\n..... CLASIFICACIÓN DE EDAD .....");
     System.out.println("\n\n");
     
     int edad;/* pense usar byte o char para definir el una cantidad pero preferi el int porque me daba menos problema*/
     
     System.out.print("INGRESE SU EDAD : ");
     edad= entrada.nextInt();
     
     
     if (edad < 12) {
    	 
    	 System.out.print("NIÑO");    }
     
     
     else if (edad<=59) {
    	 
    	 System.out.print("ADULTO"); }
     
     
     else if (edad>=60) {
    	 
    	 System.out.print("ADULTO MAYOR"); }
     
     
     
     System.out.println("\n\n");
     System.out.println("\n.....DIA DE LA SEMANA .....");
     
     
     byte dia;
     
     
     System.out.print("INGRESE UN NUMERO :");
     dia=entrada.nextByte();
     
     
     switch (dia){
    	 
     case 1: System.out.print("LUNES"); break;
     case 2: System.out.print("MARTES"); break;
     case 3: System.out.print("MIERCOLES"); break;
     case 4: System.out.print("JUEVES"); break;
     case 5: System.out.print("VIERNES"); break;
     case 6: System.out.print("SABADO"); break;
     case 7: System.out.print("DOMINGO"); break;
     default: System.out.print("VALOR NO VALIDO"); }
     
     
     
     System.out.println("\n\n");
     System.out.println("\n..... VERIFICACION DE ACCESO.....");
    
     
     
     String usuarioCorrecto = "abdiel";
     String contraseñaCorrecta = "123";


     System.out.print("Ingrese usuario:");
     String usuario = entrada.next();

     System.out.print("Ingrese contraseña:");
     String contraseña = entrada.next();
     
     if (usuario.equals(usuarioCorrecto) && contraseña.equals(contraseñaCorrecta)) {
         System.out.println("Acceso concedido");
     } else if (usuario.equals(usuarioCorrecto)) {
         System.out.println("Contraseña incorrecta");
     } else {
         System.out.println("Usuario no registrado");
     }

     
     
}
	

	
}	
	
	
	
	
	
	
	
	
	
	