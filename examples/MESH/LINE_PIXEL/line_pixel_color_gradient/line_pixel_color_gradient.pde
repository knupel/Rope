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
import rope.pixo.R_Pixies;

Rope r = new Rope();

PImage img;
R_Line2D a;
R_Line2D b;
R_Line2D c;
void setup() {
    size(459,600,P2D);
    colorMode(HSB,1,1,1,1);
    img = loadImage("small_dame_hermine.jpg");
    // colorMode(HSB,360,100,100,100);
    
    
    pixelDensity(1);
    background(r.TENEBRE);
    a = new R_Line2D(this);
    b = new R_Line2D(this);
    c = new R_Line2D(this);
    show();
    
}

void draw() { }

void mousePressed() {
    image(img,0,0);
    //background(r.TENEBRE);
    show();
}

void show() {
    // show_a(false, true);
    // show_b(true, false);
    show_alpha(true, false);
    // show_alpha(false, true);
}

void show_a(boolean show_pix_is, boolean show_pts_is) {
    vec2 pos = new vec2(width/4, height/2);
    // dégradé vers l'autre couleur fonctionne mal
    int start_color = r.MAGENTA;
    int end_color = r.CYAN;
    init(pos, a, start_color, end_color);
    
    int [] arr_good;
    int [] arr_bad;
    arr_good = init(pos, c, start_color, end_color); // retourne les bonnes couleurs
    arr_bad = c.get_pixies_colors(); // retourne les mauvaises couleurs

    for(int i = 0 ; i < arr_good.length && i < arr_bad.length ; i++) {
        // println("GOOD", arr_good[i], "><", arr_bad[i], "BAD");
    }

    int ca = arr_good[0];
    strokeWeight(2);
    stroke(r.BLACK);
    fill(ca);
    circle(pos.x(), pos.y(), 50);

    // bizarre que les longueurs d'array ne soient pas les mêmes.
    println("sketch test pix len", a.get_pixies().length, " / ",arr_good.length, "arr_good");
    println("-------------------------------------------------------------------------------");

    if(show_pts_is) {
        for(int i = 0 ; i < a.get_pixies().length && i < arr_good.length; i++) {
            R_Pix p = a.get_pixies()[i];
            float x = p.x();
            float y = p.y();
            // int c = arr_good[i]; // good colors but bad length
            int c = p.fill(); // bad colors but good length
            stroke(c);
            strokeWeight(5);
            point(x,y);
        }
    }    
    if(show_pix_is) a.show_pixels();
}


void show_b(boolean show_pix_is, boolean show_pts_is) {
    vec2 pos = new vec2(width/2, height/2);
    // dégradé vers l'autre couleur fonctionne mal
    int start_color = r.MAGENTA;
    int end_color = r.GOLD;;
    init(pos, b, start_color, end_color);
    
    int [] arr_good;
    int [] arr_bad;
    arr_good = init(pos, b, start_color, end_color); // retourne les bonnes couleurs
    arr_bad = b.get_pixies_colors(); // retourne les mauvaises couleurs

    for(int i = 0 ; i < arr_good.length && i < arr_bad.length ; i++) {
        // println("GOOD", arr_good[i], "><", arr_bad[i], "BAD");
    }


    int ib = int(random(arr_good.length));
    int cb = arr_good[ib];
    // println("palette index 0 >>>", ca);
    // println("palette index", ib, " >>>", cb);
    // println("palette index", ic, " >>>", cc);

    strokeWeight(2);
    stroke(r.BLACK);
    fill(cb);
    circle(pos.x(), pos.y(), 50);

    println("sketch test pix len", c.get_pixies().length, " / ",arr_good.length, "arr_good");
    println("-------------------------------------------------------------------------------");

    

    if(show_pts_is) {
        for(int i = 0 ; i < c.get_pixies().length && i < arr_good.length; i++) {
            R_Pix p = c.get_pixies()[i];
            float x = p.x();
            float y = p.y();
            // int c = arr_good[i]; // good colors but bad length
            int c = p.fill(); // bad colors but good length
            stroke(c);
            strokeWeight(5);
            point(x,y);
        }
    }

    if(show_pix_is) b.show_pixels();
}


void show_alpha(boolean show_pix_is, boolean show_pts_is) {
    vec2 pos = new vec2(width - width/4, height/2);
    // dégradé vers l'autre couleur fonctionne mal
    int start_color = r.MAGENTA;
    float alpha_val = 0;
    // float alpha_val = g.colorModeA;
    int end_color = color(red(r.MAGENTA), green(r.MAGENTA),blue(r.MAGENTA), alpha_val);
    if(g.colorMode == 3) {
        end_color = color(hue(r.MAGENTA), saturation(r.MAGENTA),brightness(r.MAGENTA), alpha_val);
    }


    int [] arr_good;
    int [] arr_bad;
    arr_good = init(pos, c, start_color, end_color); // retourne les bonnes couleurs
    arr_bad = c.get_pixies_colors(); // retourne les mauvaises couleurs

    for(int i = 0 ; i < arr_good.length && i < arr_bad.length ; i++) {
        // println("GOOD", arr_good[i], "><", arr_bad[i], "BAD");
    }

    int ic = int(random(arr_good.length));
    int cc = arr_good[ic];
    // println("palette index 0 >>>", ca);
    // println("palette index", ib, " >>>", cb);
    // println("palette index", ic, " >>>", cc);

    strokeWeight(2);
    stroke(r.BLACK);
    fill(cc);
    circle(pos.x(), pos.y(), 50);

    // bizarre que les longueurs d'array ne soient pas les mêmes.
    println("sketch test pix len", c.get_pixies().length, " / ",arr_good.length, "arr_good");
    println("-------------------------------------------------------------------------------");

    if(show_pts_is) {
        for(int i = 0 ; i < c.get_pixies().length && i < arr_good.length; i++) {
            R_Pix p = c.get_pixies()[i];
            float x = p.x();
            float y = p.y();
            // int c = arr_good[i]; // good colors but bad length
            int c = p.fill(); // bad colors but good length
            stroke(c);
            strokeWeight(2);
            point(x,y);
        }
    }

    if(show_pix_is) c.show_pixels();

}




int [] init(vec2 pos, R_Line2D line, int start_color, int end_color) {
    int [] arr;
    // println("init: ", start_color, end_color);
    int x1 = (int)pos.x();
    int x2 = (int)random(width);
    int y1 = (int)pos.y();
    int y2 = (int)random(height);
    line.set(x1,y1,x2,y2);
    int pix_height = 30;
    int pix_density_width = 200;
    line.palette(start_color, end_color);
    line.use_gradient_is(true); // Only work with 2 colors
    arr = line.set_pixels(pix_density_width,pix_height);
    return arr;
}