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
void setup() {
    size(400,400,P2D);
    pixelDensity(1);
    // background(r.TENEBRE);
    a = new R_Line2D(this);
    b = new R_Line2D(this);
    show();
    
}

void draw() { }

void mousePressed() {
    show();

}

void show() {
    init(a);
    init(b);
    background(r.WHITE);
    a.show_pixels();
    b.show_pixels();

}



void init(R_Line2D line) {
    int x1 = width/2;
    int x2 = (int)random(width);
    int y1 = height/2;
    int y2 = (int)random(height);
    line.set(x1,y1,x2,y2);
    int pix_height = 1;
    int pix_density_width = 5;
    line.palette(r.MAGENTA, r.CYAN);
    line.use_gradient_is(true); // Only work with 2 colors
    line.set_pixels(pix_density_width,pix_height);



}