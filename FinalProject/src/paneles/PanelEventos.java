package paneles;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.*;
import java.awt.Image;
import java.net.URL;

public class PanelEventos extends JPanel {

    public JLabel lblTituloE;

    public PanelEventos() {
        setLayout(new BorderLayout());

        lblTituloE = new JLabel("Eventos");
        add(lblTituloE, BorderLayout.NORTH);

        JPanel fila = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 12));
        ButtonGroup grupo = new ButtonGroup();

        JToggleButton boton1 = crearBotonConcierto(
                "Concierto 1 | 12 de diciembre", "/src/Concierto1.jpeg");

        JToggleButton boton2 = crearBotonConcierto(
                "Concierto 2 | 19 de diciembre", "/src/Concierto2.jpeg");

        JToggleButton boton3 = crearBotonConcierto(
                "Concierto 3 | 13 de diciembre", "/src/Concierto3.jpeg");

        grupo.add(boton1);
        grupo.add(boton2);
        grupo.add(boton3);

        fila.add(boton1);
        fila.add(boton2);
        fila.add(boton3);

        JScrollPane desplazamiento = new JScrollPane(
                fila,
                JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );

        add(desplazamiento, BorderLayout.CENTER);
    }

    private JToggleButton crearBotonConcierto(String texto, String ruta) {
        ImageIcon poster = cargarPoster(ruta);
        JToggleButton boton = new JToggleButton(texto, poster);

        boton.setHorizontalTextPosition(SwingConstants.CENTER);
        boton.setVerticalTextPosition(SwingConstants.BOTTOM);

        return boton;
    }

    private ImageIcon cargarPoster(String ruta) {
        URL recurso = PanelEventos.class.getResource(ruta);

        if (recurso == null) {
            throw new IllegalArgumentException("No se encontró la imagen: " + ruta);
        }

        ImageIcon original = new ImageIcon(recurso);
        Image imagenAjustada = original.getImage()
                .getScaledInstance(240, -1, Image.SCALE_SMOOTH);

        return new ImageIcon(imagenAjustada);
    }

}
