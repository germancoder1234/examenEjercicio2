package ejercicioRepasoExamen2b;

import java.awt.EventQueue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Ejercicio {
	List<String> lista = new ArrayList<>();
	Iterator<String> iter = lista.iterator();
	Random azar = new Random();

	private JFrame frame;
	private JTextField textFieldNombre;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio window = new Ejercicio();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 278, 461);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(49, 44, 60, 17);
		frame.getContentPane().add(lblNombre);

		textFieldNombre = new JTextField();
		textFieldNombre.setBounds(121, 42, 114, 21);
		frame.getContentPane().add(textFieldNombre);
		textFieldNombre.setColumns(10);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				lista.add(textFieldNombre.getText());
				textFieldNombre.setText("");
			}
		});
		btnGuardar.setBounds(49, 88, 105, 27);
		frame.getContentPane().add(btnGuardar);
		
		JTextArea textArea = new JTextArea();
		textArea.setBounds(36, 209, 156, 175);
		frame.getContentPane().add(textArea);

		JButton btnCrearParejas = new JButton("Crear parejas");
		btnCrearParejas.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				textArea.setText("");

				int mitadLista = lista.size() / 2;

				for (int i = 0; i < mitadLista; i++) {

					int numAlumnoAzar = azar.nextInt(lista.size());
					String alumno = lista.get(numAlumnoAzar);
					lista.remove(numAlumnoAzar);

					int numAlumnoAzar2 = azar.nextInt(lista.size());
					String alumno2 = lista.get(numAlumnoAzar2);
					lista.remove(numAlumnoAzar2);

					textArea.setText(textArea.getText() + "\n" + alumno + " - " + alumno2);
				}
			}
		});

		btnCrearParejas.setBounds(49, 127, 127, 27);
		frame.getContentPane().add(btnCrearParejas);

		JLabel lblParejas = new JLabel("Parejas:");
		lblParejas.setBounds(49, 180, 60, 17);
		frame.getContentPane().add(lblParejas);

		
	}
}
