import javax.swing.*;
import java.awt.*;

public class BingoFrame extends JFrame {

    private JTable tblBingo;
    private JTable tblTabla;

    private JTextField txtTotalTablas;
    private JComboBox<String> cmbTablas;

    private JButton btnIniciar;
    private JButton btnSacarBalota;

    private tabla[] tablas;

    public BingoFrame() {

        setTitle("Juego Bingo");
        setSize(800,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Total Tablas"));

        txtTotalTablas = new JTextField(5);
        add(txtTotalTablas);

        btnIniciar = new JButton("Iniciar");
        add(btnIniciar);

        btnSacarBalota = new JButton("Sacar Balota");
        btnSacarBalota.setEnabled(false);
        add(btnSacarBalota);

        cmbTablas = new JComboBox<>();
        add(cmbTablas);

        tblBingo = new JTable();
        add(new JScrollPane(tblBingo));

        tblTabla = new JTable();
        add(new JScrollPane(tblTabla));

        eventos();

        setVisible(true);
    }

    private void eventos(){

        btnIniciar.addActionListener(e -> iniciarJuego());

        btnSacarBalota.addActionListener(e -> sacarBalota());

        cmbTablas.addActionListener(e -> mostrarTabla());

    }

    private void iniciarJuego(){

        int total = 2;

        try{
            total = Integer.parseInt(txtTotalTablas.getText());
        }catch(Exception e){
            txtTotalTablas.setText("2");
        }

        tablas = new tabla[total];

        cmbTablas.removeAllItems();

        for(int i=0;i<total;i++){

            tablas[i] = new tabla(i);

            cmbTablas.addItem("Tabla "+(i+1));

        }

        Cantor.iniciar();

        Cantor.mostrarBalotas(tblBingo);

        btnSacarBalota.setEnabled(true);

    }

    private void sacarBalota(){

        Cantor.sacarBalota();

        Cantor.mostrarBalotas(tblBingo);

        mostrarTabla();

        // verificar binguito o bingo
        for(int i=0;i<tablas.length;i++){

            if(tablas[i].verificarBingo()){

                JOptionPane.showMessageDialog(this,
                "BINGO para el jugador "+(i+1));

            }
            else if(tablas[i].verificarBinguito()){

                JOptionPane.showMessageDialog(this,
                "BINGUITO para el jugador "+(i+1));

            }

        }

    }

    private void mostrarTabla(){

        int index = cmbTablas.getSelectedIndex();

        if(index >= 0){

            tablas[index].mostrar(tblTabla);

        }

    }

}
