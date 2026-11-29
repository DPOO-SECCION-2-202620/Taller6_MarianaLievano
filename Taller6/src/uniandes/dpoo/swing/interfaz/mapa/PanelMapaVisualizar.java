package uniandes.dpoo.swing.interfaz.mapa;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.List;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

import uniandes.dpoo.swing.mundo.Restaurante;

@SuppressWarnings("serial")
public class PanelMapaVisualizar extends JPanel
{
    /**
     * La etiqueta donde se dibuja el mapa y se hacen las señales de los restaurantes
     */
    private JLabel labMapa;

    /**
     * La lista de restaurantes que se están dibujando en el mapa
     */
    private List<Restaurante> restaurantes;

    public PanelMapaVisualizar( )
    {
        setLayout( new BorderLayout( ) );
        this.labMapa = new JLabel( new ImageIcon( "./imagenes/mapa.png" ) );
        labMapa.setBorder( new LineBorder( Color.DARK_GRAY ) );
        add( labMapa, BorderLayout.CENTER );
    }

    @Override
    public void paint( Graphics g )
    {
        super.paint( g );
        Graphics2D g2d = ( Graphics2D )g.create( );

        if( restaurantes != null )
        {
            g2d.setColor( Color.RED );
            for( Restaurante r : restaurantes )
            {
                int x = labMapa.getX( ) + labMapa.getInsets( ).left + r.getX( );
                int y = labMapa.getY( ) + labMapa.getInsets( ).top + r.getY( );
                g2d.fillOval( x - 3, y - 3, 7, 7 );
                int ancho = g2d.getFontMetrics( ).stringWidth( r.getNombre( ) );
                int limite = labMapa.getX( ) + labMapa.getWidth( ) - 2;
                int textoX = x + 5 + ancho > limite ? Math.max( labMapa.getX( ) + 2, x - ancho - 5 ) : x + 5;
                g2d.drawString( r.getNombre( ), textoX, y + 4 );
            }
        }
        g2d.dispose( );
    }

    /**
     * Actualiza la lista de restaurantes y llama al método repaint() para que se actualice el mapa
     * @param nuevosRestaurantes
     */
    public void actualizarMapa( List<Restaurante> nuevosRestaurantes )
    {
        this.restaurantes = new ArrayList<>( nuevosRestaurantes );
        repaint( );
    }
}
