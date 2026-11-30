/**
 * 
 * passGraphic() with special operation from rope
 * v 0.0.1
 * 2026-2026
 *
 * */

import rope.core.R_Graphic;
import rope.core.Rope;
import rope.mesh.R_Face;
import rope.vector.vec3;
ArrayList<R_Face> faces = new ArrayList<R_Face>();

Rope r = new Rope();
R_Graphic rope_g;
PGraphics processing_g;
PImage buffer;


void setup() {
  size(500,500,P2D);
  create_face();
  // pixelDensity(1);
  // buffer = createImage(width * pixelDensity,height * pixelDensity,ARGB);
  // buffer = createImage(width,height,ARGB);
  processing_g = createGraphics(width,height,P2D);
  rope_g = new R_Graphic(this);
}

void draw() {
  // if(keyPressed && key =='a') {
  //   background(255,0,0);
  //   ellipse(mouseX,mouseY,50,50);
  // } else if(keyPressed && key =='z'){
  //   background(255,0,0);
  //   rope_g.pass_graphic(processing_g);
  //   rope_g.beginDraw();
  //   rope_g.ellipse(mouseX,mouseY,50,50);
  //   rope_g.endDraw();
  //   image(processing_g,0,0);
  // } else if(keyPressed && key == 'e') {
  //   background(255,0,0);
  //   for(R_Face f : faces) {
  //     f.show();
  //   }

  // }
  background(255,0,0);
  rope_g.pass_graphic(processing_g);
  println(rope_g);
  rope_g.beginDraw();
  rope_g.background(r.CYAN);
  for(R_Face f : faces) {
    f.show();
  }
  rope_g.endDraw();

}

void mousePressed() {
  faces.clear();
}

void keyPressed() {
  if(key == 'n') {
    create_face();
  }
}


void create_face() {
  faces.clear();
  for(int i = 0 ; i < 3 ; i++) {
    vec3 a = new vec3((int)random(width), (int)random(height), 0);
    vec3 b = new vec3((int)random(width), (int)random(height), 0);
    vec3 c = new vec3((int)random(width), (int)random(height), 0);
    R_Face f = new R_Face(this,a,b,c);
    faces.add(f);
  }
}
