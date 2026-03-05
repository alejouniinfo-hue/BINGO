import java.util.Random;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class tabla {

    private Random r;
    private int[][] tabla;

    public tabla(int numero){

        r = new Random(System.currentTimeMillis()*numero);

        tabla = new int[5][5];

        for(int c=0;c<5;c++){

            for(int f=0;f<5;f++){

                if(f==2 && c==2){
                    tabla[f][c]=0;
                }
                else{
                    tabla[f][c]=(c*15)+r.nextInt(15)+1;
                }

            }

        }

    }

    public void mostrar(JTable tbl){

        String[][] m = new String[5][5];

        for(int i=0;i<5;i++){

            for(int j=0;j<5;j++){

                if(i==2 && j==2){

                    m[i][j]="FREE";

                }
                else{

                    int num = tabla[i][j];

                    if(Cantor.verificarSacada(num))
                        m[i][j] = num+"*";
                    else
                        m[i][j] = String.valueOf(num);

                }

            }

        }

        tbl.setModel(new DefaultTableModel(m, Cantor.obtenerEncabezados()));

    }

    public boolean verificarBinguito(){

        for(int i=0;i<5;i++){

            boolean linea=true;

            for(int j=0;j<5;j++){

                if(i==2 && j==2) continue;

                if(!Cantor.verificarSacada(tabla[i][j])){
                    linea=false;
                    break;
                }

            }

            if(linea) return true;

        }

        for(int j=0;j<5;j++){

            boolean linea=true;

            for(int i=0;i<5;i++){

                if(i==2 && j==2) continue;

                if(!Cantor.verificarSacada(tabla[i][j])){
                    linea=false;
                    break;
                }

            }

            if(linea) return true;

        }

        return false;

    }

    public boolean verificarBingo(){

        for(int i=0;i<5;i++){

            for(int j=0;j<5;j++){

                if(i==2 && j==2) continue;

                if(!Cantor.verificarSacada(tabla[i][j])){
                    return false;
                }

            }

        }

        return true;

    }

}
