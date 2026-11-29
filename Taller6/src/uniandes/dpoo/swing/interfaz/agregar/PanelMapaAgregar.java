package uniandes.dpoo.swing.interfaz.agregar;

import java.awt.Color;
import java.awt.BorderLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

@SuppressWarnings("serial")
public class PanelMapaAgregar extends JPanel implements MouseListener
{
    /**
     * La etiqueta donde se muestra el mapa y donde se debe marcar la ubicación del nuevo restaurante
     */
    private JLabel labMapa;

    /**
     * La coordenada X del nuevo restaurante
     */
    private int x;

    /**
     * La coordenada Y del nuevo restaurante
     */
    private int y;

    public PanelMapaAgregar( )
    {
        setLayout( new BorderLayout( ) );
        this.labMapa = new JLabel( new ImageIcon( "./imagenes/mapa.png" ) );
        labMapa.setBorder( new LineBorder( Color.DARK_GRAY ) );
        labMapa.addMouseListener( this );
        add( labMapa, BorderLayout.CENTER );

        this.x = -1;
        this.y = -1;
    }

    /**
     * Retorna las coordenadas del restaurante
     * @return
     */
    public int[] getCoordenadas( )
    {
        return new int[]{ x, y };
    }

    public boolean hayUbicacion( )
    {
        return x >= 0 && y >= 0;
    }

    @Override
    public void paint( Graphics g )
    {
        super.paint( g );

        // Pinta un círculo rojo en la posición designada para el restaurante
        if( hayUbicacion( ) )
        {
            Graphics2D g2d = ( Graphics2D )g.create( );
            g2d.setColor( Color.red );
            int px = labMapa.getX( ) + labMapa.getInsets( ).left + x;
            int py = labMapa.getY( ) + labMapa.getInsets( ).top + y;
            g2d.fillOval( px - 3, py - 3, 7, 7 );
            g2d.dispose( );
        }
    }

    @Override
    public void mouseClicked( MouseEvent e )
    {
        int px = e.getX( ) - labMapa.getInsets( ).left;
        int py = e.getY( ) - labMapa.getInsets( ).top;
        if( px >= 0 && py >= 0 && px < labMapa.getIcon( ).getIconWidth( ) && py < labMapa.getIcon( ).getIconHeight( ) )
        {
            this.x = px;
            this.y = py;
            repaint( );
        }
    }

    @Override
    public void mousePressed( MouseEvent e )
    {
    }

    @Override
    public void mouseReleased( MouseEvent e )
    {
    }

    @Override
    public void mouseEntered( MouseEvent e )
    {
    }

    @Override
    public void mouseExited( MouseEvent e )
    {
    }

}
