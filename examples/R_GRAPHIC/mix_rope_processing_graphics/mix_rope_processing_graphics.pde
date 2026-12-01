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
PGraphics buffer;


void setup() {
  size(500,500,P2D);
  create_face();
  processing_g = createGraphics(width,height,P2D);
  rope_g = new R_Graphic(this);
  // buffer = createImage(width,height, ARGB);
}

void draw() {
  background(255,0,0);
  //   for(R_Face f : faces) {
  //   f.show();
  // }
  // loadPixels();
  // for(int i = 0 ; i < pixels.length ; i++) {
  //   if(alpha(pixels[i]) > 0) {
  //     // println("j'existe et j'affiche'", alpha(pixels[i]));
  //   } else {
  //     println("GGGGGGG je n'existe pas'", alpha(pixels[i]));
  //   }
  // }

  // here we set the copy for the future

  // if(keyPressed && key == 'b') {
  //   rope_g.background(r.CYAN);
  // }
  pass_graphic_system(true);
  // processing_g.loadPixels();
  // for(int i = 0 ; i < processing_g.pixels.length ; i++) {
  //   if(alpha(processing_g.pixels[i]) > 0) {
  //     // println("PPPPPP_GGGGGGG J'EXISTE'", alpha(processing_g.pixels[i]));
  //   } else {
  //     println("PPPPPP_GGGGGGG je n'existe pas'", alpha(processing_g.pixels[i]));
  //   }
  // }
  
  image(processing_g,0,0);
  // here we display the preview

}


void pass_graphic_system(boolean refresh) {
  rope_g.pass_graphic(processing_g);
  rope_g.beginDraw();
  for(R_Face f : faces) {
    f.pass_graphic(processing_g);
    f.show();
  }
  rope_g.endDraw();
}


void mousePressed() {
  // image(processing_g,0,0);
  
}

void keyPressed() {
  if(key == 'n') {
    create_face();
  }

  // paste and clear
  if(key == 'v') {
    for(R_Face f : faces) {
      f.pass_graphic(processing_g);
      f.show();
    }
    // buffer.image(processing_g,0,0);
    processing_g.loadPixels();
    g.loadPixels();
    int yes = 0;
    int no = 0;
    println(processing_g.pixels[200],alpha(processing_g.pixels[200]));
    println("len",processing_g.pixels.length);
    for(int i = 0 ; i < g.pixels.length ; i++) {
      if(alpha(processing_g.pixels[i]) > 0) {
        yes++;
        g.pixels[i] = processing_g.pixels[i];
      } else {
        no++;
      }
    }
    println("yes", yes, "no", no);
    g.updatePixels();
    faces.clear();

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
