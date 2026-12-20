/**
* Line2D pixel color gradient
* with pixelDensity(2) or not
*
* Copyleft(c) 2026-2026
* v 0.0.1
* @author @knupel
* @see https://github.com/knupel/Rope/blob/master/src/rope/mesh/R_Line2D.java
* 
*/
import rope.mesh.R_Line2D;
import rope.vector.vec2;
import rope.core.Rope;
import rope.pixo.R_Pix;

Rope r = new Rope();

R_Line2D a;
R_Line2D b;
R_Line2D c;
void setup() {
    // colorMode(HSB,1,1,1,1);
    colorMode(HSB,360,100,100,100);
    size(400,400,P2D);
    pixelDensity(1);
    // background(r.TENEBRE);
    a = new R_Line2D(this);
    b = new R_Line2D(this);
    c = new R_Line2D(this);
    show();
    
}

void draw() { }

void mousePressed() {
    show();

}

void show() {
    // dégradé vers l'autre couleur fonctionne mal
    int start_color = r.MAGENTA;
    int end_color = r.CYAN;
    init(a, start_color, end_color);
    end_color = r.GOLD;
    init(b, start_color, end_color);
    
    end_color = r.WHITE;
    // end_color = color(0, 0,0,0);

    // bug après le deuxième tirage.
    // end_color = color(hue(r.MAGENTA), saturation(r.MAGENTA),brightness(r.MAGENTA),0);
    init(c, start_color, end_color);
    background(r.WHITE);
    // a.show_pixels();
    b.show_pixels();
    // c.show_pixels();

}



void init(R_Line2D line, int start_color, int end_color) {
    int x1 = width/2;
    int x2 = (int)random(width);
    int y1 = height/2;
    int y2 = (int)random(height);
    line.set(x1,y1,x2,y2);
    int pix_height = 50;
    int pix_density_width = 50;
    line.palette(start_color, end_color);
    line.use_gradient_is(true); // Only work with 2 colors
    line.set_pixels(pix_density_width,pix_height);



}