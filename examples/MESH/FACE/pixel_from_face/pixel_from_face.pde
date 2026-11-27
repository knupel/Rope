import rope.mesh.R_Face;
import rope.pixo.R_Pix;
import rope.vector.vec2;
import rope.vector.vec3;
import rope.vector.ivec4;
import rope.core.Rope;
Rope r = new Rope();

void setup() {
  pixelDensity(1);
  size(800,800);
  triangle_impl();
}

void draw() {
}

void mousePressed() {
  background(r.MAGENTA);
  triangle_impl();
}



ArrayList<R_Pix> pix_triangle_list = new ArrayList<R_Pix>();

void triangle_impl() {
    int x = mouseX;
    int y = mouseY;
    int diam = 300;
    vec2 a = pos_calc(x,y,diam);
    vec2 b = pos_calc(x,y,diam);
    vec2 c = pos_calc(x,y,diam);
    R_Face face = new R_Face(this, a, b ,c);
    create_pixel_list(face);


}


void create_pixel_list(R_Face f) {
    pix_triangle_list.clear();
    int ratio = pixelDensity;
    
    ivec4 coord = get_rectangle_from_face(f);
    int w = coord.z();
    int h = coord.w();
    int x = coord.x();
    int y = coord.y();
    R_Pix [] buffer_pix = new R_Pix[w * h * ratio * ratio];
    ArrayList<R_Pix> good = new ArrayList<R_Pix>();
    ArrayList<R_Pix> bad = new ArrayList<R_Pix>();
    buffer_pix[0] = new R_Pix(coord.x(), coord.y(), w, h);
    for(int i = 1 ; i < buffer_pix.length ; i++) {
      x = i%(w * ratio);
      if(x== 0) y++;
      int rx = x + (coord.x() * ratio);
      int ry = y;
      if(ratio == 2) ry = y + coord.y();
      // int ry = y + coord.y();
      buffer_pix[i] = new R_Pix(rx, ry, w, h);
      if(r.in_polygon(f.get(), new vec2(rx / ratio, ry / ratio))) {
        good.add(new R_Pix(rx,ry,w,h));
      } else {
        bad.add(new R_Pix(rx,ry,w,h));
      }
      // buffer_pix[i].fill(r.BLOOD);
      
      int c = r.BLOOD;
      if(r.in_polygon(f.get(), new vec2(mouseX,mouseY))) {
         c = r.YELLOW;
      }
      set((int)buffer_pix[i].x(), (int)buffer_pix[i].y(), c);

    }
    

    //buffer_pix[i] = new R_Pix(x + coord.x(), y + coord.y(), w, h);
    // rect(coord.x(), coord.y(), coord.z(), coord.w());
    // println("triangle size", good.size());

    for(R_Pix p : good) {
      set((int)p.x(), (int)p.y(), r.YELLOW);
    }

    for(R_Pix p : bad) {
      set((int)p.x(), (int)p.y(), r.CYAN);
    }

    f.fill_is(true);
    f.stroke_is(true);
    f.noFill();
    f.stroke(r.BLACK);
    f.thickness(1);
    f.show();
}

ivec4 get_rectangle_from_face(R_Face f) {
  vec3[] points = f.get();
    int min_x = Integer.MAX_VALUE;
    int min_y = Integer.MAX_VALUE;
    int max_x = Integer.MIN_VALUE;
    int max_y = Integer.MIN_VALUE;
    for(vec3 p : points) {
      if(min_x > p.x()) min_x = (int)p.x();
      if(min_y > p.y()) min_y = (int)p.y();
      if(max_x < p.x()) max_x = (int)p.x();
      if(max_y < p.y()) max_y = (int)p.y();
    }

    int w = max_x - min_x;
    int h = max_y - min_y;
    return new ivec4(min_x, min_y, w, h);
}



vec2 pos_calc(int x, int y, int diam) {
    diam /= 2;
    float abs_x = cos(random(-1,1)) *random(-diam, diam);
    float abs_y = sin(random(-1,1)) *random(-diam, diam);
    return new vec2(abs_x+x,abs_y+y);
}
