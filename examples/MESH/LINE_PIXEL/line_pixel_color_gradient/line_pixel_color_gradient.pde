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
    colorMode(HSB,1,1,1,1);
    // colorMode(HSB,360,100,100,100);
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
    
    // end_color = r.WHITE;
    // end_color = color(0, 0,0,0);

    // bug après le deuxième tirage.
    end_color = color(hue(r.MAGENTA), saturation(r.MAGENTA),brightness(r.MAGENTA),0);
    // if(random(1) > 0.5) {
    //     start_color = r.GOLD;
    //     end_color = color(hue(r.BLOOD), saturation(r.BLOOD),brightness(r.BLOOD),0);
    // }
    
    int [] arr;
    arr = init(c, start_color, end_color);
    background(r.BLACK);
        int ca = arr[0];
    int ib = int(random(arr.length));
    int cb = arr[ib];
    int ic = int(random(arr.length));
    int cc = arr[ic];
    println("palette index 0 >>>", ca);
    println("palette index", ib, " >>>", cb);
    println("palette index", ic, " >>>", cc);

    strokeWeight(2);
    stroke(r.BLACK);
    fill(cb);
    circle(width/4, height/2, 50);
    fill(ca);
    circle(width/2, height/2, 50);
    fill(cc);
    circle(width - width/4, height/2, 50);
    a.show_pixels();
    b.show_pixels();
    // c.show_pixels();
}



int  []init(R_Line2D line, int start_color, int end_color) {
    int [] arr;
    println("init: ", start_color, end_color);
    int x1 = width/2;
    int x2 = (int)random(width);
    int y1 = height/2;
    int y2 = (int)random(height);
    line.set(x1,y1,x2,y2);
    int pix_height = 5;
    int pix_density_width = 50;
    line.palette(start_color, end_color);
    line.use_gradient_is(true); // Only work with 2 colors
    arr = line.set_pixels(pix_density_width,pix_height);
    return arr;
}