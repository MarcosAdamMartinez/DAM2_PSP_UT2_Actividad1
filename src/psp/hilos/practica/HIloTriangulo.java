package psp.hilos.practica;

public class HIloTriangulo extends Thread{

    public void run(float base, float altura){
        float resultado=0;

        for (int i = 0; i < altura; i++){
            resultado += base;
        }
        resultado = resultado/2;

        System.out.println("El area es: "+resultado);

    }

}
