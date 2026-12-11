package paneles;

import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.*;
import java.awt.Image;
import java.net.URL;

public class PanelEventos extends JPanel {

    public JLabel lblTituloE;
    private final JToggleButton boton1;
    private final JToggleButton boton2;
    private final JToggleButton boton3;

    public PanelEventos() {
        setLayout(new BorderLayout());

        lblTituloE = new JLabel("Eventos");
        add(lblTituloE, BorderLayout.NORTH);

        JPanel fila = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 12));
        ButtonGroup grupo = new ButtonGroup();

        boton1 = crearBotonConcierto(
                "Concierto 1 | 12 de diciembre", "/src/Concierto1.jpeg");

        boton2 = crearBotonConcierto(
                "Concierto 2 | 19 de diciembre", "/src/Concierto2.jpeg");

        boton3 = crearBotonConcierto(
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

    public JToggleButton[] getBotonesConcierto() {
        return new JToggleButton[]{boton1, boton2, boton3};
    }

    private JToggleButton crearBotonConcierto(String texto, String ruta) {
        ImageIcon poster = cargarPoster(ruta);
        JToggleButton boton = new JToggleButton(texto, poster);

        boton.setHorizontalTextPosition(SwingConstants.CENTER);
        boton.setVerticalTextPosition(SwingConstants.BOTTOM);
        boton.setPreferredSize(new Dimension(276, 318));

        return boton;
    }

    private ImageIcon cargarPoster(String ruta) {
        URL recurso = PanelEventos.class.getResource(ruta);

        if (recurso == null) {
            throw new IllegalArgumentException("No se encontró la imagen: " + ruta);
        }

        ImageIcon original = new ImageIcon(recurso);

        int anchoMarco = 240;
        int altoMarco = 280;

        double escala = Math.min(
                (double) anchoMarco / original.getIconWidth(),
                (double) altoMarco / original.getIconHeight()
        );

        int anchoImagen = (int) Math.round(original.getIconWidth() * escala);
        int altoImagen = (int) Math.round(original.getIconHeight() * escala);

        int x = (anchoMarco - anchoImagen) / 2;
        int y = (altoMarco - altoImagen) / 2;

        BufferedImage marco = new BufferedImage(
                anchoMarco, altoMarco, BufferedImage.TYPE_INT_ARGB
        );

        Graphics2D dibujo = marco.createGraphics();
        dibujo.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR
        );
        dibujo.drawImage(original.getImage(), x, y, anchoImagen, altoImagen, null);
        dibujo.dispose();

        return new ImageIcon(marco);
    }

}
