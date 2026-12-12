/**
 * 
 * color example
 * 2023-2026
 * v 0.1.3
 * 
*/

import rope.mesh.R_Line2D;
import rope.core.Rope;

Rope r = new Rope();


R_Line2D a;
R_Line2D b;

void setup() {
  size(500,500);
  background(r.TENEBRE);
  stroke(r.MOON);
  strokeWeight(2);
  noFill();
  show();

}

void draw() {
  // background(r.TENEBRE);
  // show();
}

void keyPressed() {
  // 
  if(key == 'n') {
    background(r.TENEBRE);
    show();
  }
}

void show() {
  a = new R_Line2D(this);
  b = new R_Line2D(this);
  int ax = width/4;
  int bx = width - width/4;
  int ay = height/3;
  int by = height - height/3;
  a.set(ax, ay, bx, ay);



  float density = 1.0f;
  int len = 50;
  int step = 2;


  boolean use_gradient_is = true;
  boolean use_growth_is = false;
  a.use_gradient_is(use_gradient_is);
  b.use_gradient_is(use_gradient_is);
  a.growth_is(use_growth_is);
  b.growth_is(use_growth_is);
  text("gradient " + use_gradient_is, 20, 20);
  text("growth " + use_growth_is, 20, 40);



  // Growth part
  int type = r.CHAOS;
  boolean use_field = true;
  // if you use gradient the color palette work by pair
  // the first is the begin of the line and the second is the end of the line.
  a.growth_option(use_field, type);

  a.palette(r.MAGENTA, r.CYAN);
  a.set_pixels(density);
  a.growth(len,step, 0, PI);
  a.show_pixels();

  b.set(ax, by, bx, by);
  use_field = false;
  type = r.NORMAL;
  b.growth_option(use_field, type);
  

  b.palette(r.MAGENTA, r.CYAN, r.YELLOW);
  b.set_pixels(density);
  b.growth(len,step, 0, -PI/4, PI/4);
  b.show_pixels();
}


// type list
// int type = r.NORMAL;
// int type = r.CHAOS;
// int type = r.MAD;