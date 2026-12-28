/**
* R_Pix exemple
* 2023-2026
* v 0.0.2
*/

import rope.core.Rope;
import rope.pixo.R_Pix;
Rope r = new Rope();

R_Pix p ;

void setup() {
  size(400,400);
  // pixelDensity(1);
  p = new R_Pix(width/2, height/2, width, height);
  int c = color(red(r.MAGENTA),green(r.MAGENTA),blue(r.MAGENTA), 100);
  p.colour(c);
  background(r.TENEBRE);
  fill(p.colour());
  circle(p.x(), p.y(), 50);
}


void draw() {
  
  int bg = r.TENEBRE;
  background(bg);
  int c = color(red(r.MAGENTA),green(r.MAGENTA),blue(r.MAGENTA), map(mouseX, 0, width, 0, g.colorModeA));
  p.colour(c);
  // circle
  fill(p.colour());
  circle(p.x() + width/4, p.y(), 50);
  // pixel rect
  pixel_rect(50, bg);
}

void pixel_rect(int size, int bg) {
  // size and postion adjustment
  int ratio = pixelDensity;
  size *= ratio;
  int num_pix = size * size;
  int y = 0;
  int ox = int((p.x()*ratio)- (width/4*ratio)) - (size /2);
  int oy = int(p.y()*ratio) - (size /2);
  // color
  colorMode(RGB,1); // need a normal color mode to use function r.mix()
  float alpha = alpha(p.colour());
  int c0 = bg;
  int c1 = p.colour();
  float ca = r.mix(red(c0), red(c1), alpha);
  float cb = r.mix(green(c0), green(c1), alpha);
  float cc = r.mix(blue(c0), blue(c1), alpha);
  int c = color(ca,cb,cc);
  // display rectangle
  for(int i = 0 ; i < num_pix ; i++) {
    int x = i%size;
    int fx = x+ox;
    int fy = y+oy;
    set(fx,fy,c);
    if(x == 0) y += 1;

  }
  // back to original colorMode
  colorMode(RGB,256);

}

