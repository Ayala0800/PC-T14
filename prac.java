public class prac {

    public static final int MAXF = 4;
    public static void main(String[] args) {
        int tamanio = 3;
        int fila = 0;
        boolean encontrada = false;

        while (fila < MAXF && fila < tamanio && !encontrada) {
            encontrada = esta_en_fila();
            System.out.println("entre");
            if(!encontrada){
                System.out.println("encontrada vale: "+encontrada);
                fila++;
            }
        }
    }

    public static  boolean esta_en_fila(){
        return false;
    }
}
