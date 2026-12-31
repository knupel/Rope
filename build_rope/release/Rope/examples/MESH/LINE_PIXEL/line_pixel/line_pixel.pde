/**
* Line2D pixel
* with pixelDensity(2) or not
*
* Copyleft(c) 2022-2026
* v 0.6.0
* @author @knupel
* @see https://github.com/knupel/Rope/
*/

import rope.mesh.R_Line2D;
import rope.vector.vec2;
import rope.core.Rope;
import rope.pixo.R_Pix;

PImage img;
R_Line2D a;
R_Line2D b;
R_Line2D c;
Rope r = new Rope();
// where 1 is the maximum, 
// but not sure because it's a random operation to distribute the point
boolean show_a = false;
int colour_a = 0;
float density_a = 0.8;

boolean show_b = true;
int colour_b = 0;
float thickness_b = 16.0f;
float density_b = density_a * thickness_b * 3;

boolean show_c = false;
int colour_c = 0;
float thickness_c = thickness_b * 3;
float density_c = density_b;


void setup() {
  size(459,600,P2D);
  img = loadImage("small_dame_hermine.jpg");
  image(img,0,0);
  colour_a = r.MAGENTA;
  colour_b = color(red(r.CYAN), green(r.CYAN), blue(r.CYAN), g.colorModeA / 2);
  colour_c = r.YELLOW;
  // for the case you use pixelDensity, it's better to use show_pixels_x2() after
  pixelDensity(1);
  set_lines();
}

void draw() {
  // println("FPS", (int)frameRate);
  image(img,0,0);  
  stroke(255);
  if(!mousePressed) {
    if( show_a) a.show_pixels(); // static, before use it, it's necessry to use function set_pixels(float normal_position, int ... colour_arg) 
    if( show_b) b.show_pixels();
    if( show_c)c.show_pixels();
    // a.show_pixels_x2(); // static, before use it, it's necessry to use function set_pixels(float normal_position, int ... colour_arg) 
    // b.show_pixels_x2();
    // c.show_pixels_x2();
  } else {
    if(show_a) {
      a.palette(colour_a);
      a.show_pixels_x2(density_a); // dynamic
    }
    if(show_b) {
      b.palette(colour_b);
      b.show_pixels_x2(density_b, thickness_b); // dynamic
    }
    if(show_c) {
      c.palette(colour_c);
      c.show_pixels_x2(density_c, thickness_c); // dynamic
    }
  }
}

void keyPressed() {
  if(key == 'n') {
    println(">>>>>>>> new sort");
    set_lines();
  }
}

void set_lines() {
  // simple pixel line
  a = new R_Line2D(this);
  b = new R_Line2D(this);
  c = new R_Line2D(this);

  if(show_a) {
    a.set(width/2,height/2,random(width),random(height));
    a.palette(colour_a);
    a.set_pixels(density_a, 1.0);
  }

  // pixel thickness
  if(show_b) {
    b.set(width/2,height/2,random(width),random(height));
    b.palette(colour_b);
    b.set_pixels(density_b, thickness_b);
    // pixel variation on thickness and density
  }


  if(show_c) {
    // c.mode_abscissa(r.NORMAL);
    // c.mode_abscissa(r.CENTER, 3);
    c.mode_abscissa(r.SIDE, 3);
    c.mode_ordinate(r.CENTER, 1);
    c.set(width/2,height/2,random(width),random(height));
    c.palette(colour_c);
    c.set_pixels(density_c, thickness_c *4);
  }

}


