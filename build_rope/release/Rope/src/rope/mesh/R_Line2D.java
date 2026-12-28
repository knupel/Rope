/**
 *   ___      ___   ____   _______
 *  | -  \   /   \  |    \ |  ___/
 *  | |/  | |   \ | | |\ | |  |__
 *  |    /  | | | | | |  / |  __/
 *  | |  \  \ \   / |  |/  |  |____
 *  |_| \_\  \___/  |_ |   |______/
 * 
 * R_Line2D class
 * v 1.3.0
 * 2019-2026
 * @author Knupel / Stanislas Marçais
 * @see https://github.com/knupel/Rope
*/

package rope.mesh;

import java.util.ArrayList;
import java.util.Arrays;
import processing.core.PApplet;
import rope.colour.R_Colour;
import rope.core.*;
import rope.mesh.R_Shape;
import rope.pixo.R_Pix;
import rope.pixo.R_Pixies;
import rope.utils.R_Pair;
import rope.vector.ivec6;
import rope.vector.vec;
import rope.vector.vec2;
import rope.vector.vec3;
































public class R_Line2D extends R_Graphic {
  protected vec3 a;
  protected vec3 b;
  protected vec3 ref_a;
  protected vec3 ref_b;
  private boolean mute_is = false;
  private boolean field_is = false;
  private boolean growth_is = false;
  protected ArrayList<Float> keys;
  protected R_Pixies pixies;
  protected R_Pixies pixies_growth;
  private int growth_type = NORMAL;
  private boolean use_gradient_is;
  private ivec6 id = new ivec6(Integer.MIN_VALUE);
  private R_Colour palette;
  
  /**
   * 
   * @param pa
   */
  public R_Line2D(PApplet pa) {
  	super(pa);
    init();
    rand();
  }

  /**
   * 
   * @param pa
   * @param a
   * @param b
   */
  public R_Line2D(PApplet pa, vec2 a, vec2 b) {
  	super(pa);
    init();
    this.a.set(a.x(),a.y(),0);
    this.b.set(b.x(),b.y(),0);
    this.ref_a.set(a.x(),a.y(),0);
    this.ref_b.set(b.x(),b.y(),0);
  }


  /**
   * 
   * @param pa
   * @param a
   * @param b
   */

  public R_Line2D(PApplet pa, vec3 a, vec3 b) {
  	super(pa);
    init();
    this.a.set(a.x(),a.y(),a.z());
    this.b.set(b.x(),b.y(),b.z());
    this.ref_a.set(a.x(),a.y(),a.z());
    this.ref_b.set(b.x(),b.y(),b.z());
  }
  
  /**
   * 
   * @param pa
   * @param ax
   * @param ay
   * @param bx
   * @param by
   */
  public R_Line2D(PApplet pa, float ax, float ay, float bx, float by) {
  	super(pa);
    init();
    this.a.set(ax,ay,0);
    this.b.set(bx,by,0);
    this.ref_a.set(ax,ay,0);
    this.ref_b.set(bx,by,0);
  }

  private void init() {
    pixel_density_is(true);
    if(this.pa.pixelDensity == 1) {
      pixel_density_is(false);
    }
    this.a = new vec3();
    this.b = new vec3();
    this.ref_a = new vec3();
    this.ref_b = new vec3();
    this.palette = new R_Colour(this.pa, BLACK);
    this.keys = new ArrayList<Float>();
    this.add_keys(0f);
    this.add_keys(1f);
  }

  public void rand() {
    vec3 min_pos = new vec3(0);
    vec3 max_pos = new vec3(pa.width, pa.height, 0);
    this.a.rand(min_pos, max_pos);
    this.b.rand(min_pos, max_pos);
    this.ref_a = a.copy();
    this.ref_b = b.copy();
  }
  

  ///////////////////////////
  // SET DEFINITIVE POSITION
  //////////////////////////

  /**
   * use for definitive changement
   * @param a
   * @param b
   */
  public R_Line2D set(vec2 a, vec2 b) {
    this.set(a.x(),a.y(),b.x(),b.y());
    return this;
  }

  /**
   * use for definitive changement
   * @param line
   * @return
   */
  public R_Line2D set(R_Line2D line) {
    this.set(line.a().x(),line.a().y(),line.b().x(),line.b().y());
    return this;
  }
  
  /**
   * use for definitive changement
   * @param ax
   * @param ay
   * @param bx
   * @param by
   */
  public R_Line2D set(float ax, float ay, float bx, float by) {
    this.set_a(ax, ay);
    this.set_b(bx, by);
    return this;
  }

  ////////////////////////
  // SET A

    /**
   * use for definitive changement
   * @param x
   * @param y
   */
  public void set_a(float x, float y) {
    this.a(x,y);
    this.ref_a(x,y);
  }

  /**
   * use for definitive changement
   * @param a
   */
  public void set_a(vec2 a) {
    this.set_a(a.x(),a.y());
  }

  protected void ref_a(vec2 ref_a) {
    this.ref_a(ref_a.x(),ref_a.y());
  }
  
  protected void ref_a(float x, float y) {
    this.ref_a.set(x,y,0);
  }

  ////////////////////////
  // SET B

  /**
   * use for definitive changement
   * @param x
   * @param y
   */
  public void set_b(float x, float y) {
    this.b(x,y);
    this.ref_b(x,y);
  }

    /**
   * use for definitive changement
   * @param b
   */
  public void set_b(vec2 b) {
    this.set_b(b.x(),b.y());
  }



  
  protected void ref_b(vec2 ref_b) {
    this.ref_b(ref_b.x(),ref_b.y());
  }
  
  protected void ref_b(float x, float y) {
    this.ref_b.set(x,y,0);
  }





  ////////////////////////
  // SET POS TEMPORARY
  ///////////////////////

  //////////////////////
  // A
  /**
   * 
   * @return the final value for a
   */
  public vec2 a() {
    return this.a.xy();
  }

  /**
   * use for temporary change
   * @param a
   */
  public void a(vec2 a) {
    this.a(a.x(),a.y());
  }


  /**
   * use for temporary change
   * @param x
   * @param y
   */
  public void a(float x, float y) {
    this.a.set(x,y,0);
  }

  //////////////////////
  // B

  /**
   * 
   * @return the final value for b
   */
  public vec2 b() {
    return this.b.xy();
  }

  /**
   * use for temporary change
   * @param b
   */
  public void b(vec2 b) {
    this.b(b.x(),b.y());
  }
  
  /**
   * use for temporary change
   * @param x
   * @param y
   */
  public void b(float x, float y) {
    this.b.set(x,y,0);
  }

  ///////////////////
  // KEYS
  ///////////////////

  /**
   * 
   * @param keys add a normal value, can be mapped on the length of the lines, where 0 is `a()` point and 1 is `b()`
   */
  public void add_keys(Float ...keys) {
    for(int i = 0 ; i < keys.length ; i++) {
      this.keys.add(keys[i]);
    }
  }

  /**
   * 
   * @param keys add array vec2 position of points you want normalize to ad like key points
   */
  public void add_keys(vec2 ...keys) {
    for(int i = 0 ; i < keys.length ; i++) {
      this.keys.add(this.normal(this.ortho(keys[i])));
    }
  }

  public Float [] get_keys() {
    Float[] buf = new Float[this.keys.size()];
    return this.keys.toArray(buf);
  }

  /**
   * 
   * @param value must me checked
   * @return true is the value already exist. 
   */
  public boolean key_point_is(float value) {
    for(Float key : keys) {
      if(key == value) return true;
    }
    return false;
  }


  //////////////////
  // END KEYS
  /////////////////





  /////////////////////
  // POINTER
  ///////////////////////
    /**
   * This function must be use with precaution because that's can break few function of the class
   * like : offset(), change()... because the reference and the main point point on the same address
   * So use in very specific cases.
   * @param pointer_a give the same memory adress of the vec for the reference and the mane point
   * @param pointer_b give the same memory adress of the vec for the reference and the mane point
   * @return
   */
  public R_Line2D pointer(vec3 pointer_a, vec3 pointer_b) {
    this.a = pointer_a;
    this.b = pointer_b;
    this.ref_a = pointer_a;
    this.ref_b = pointer_b;
    return this;
  }

  /**
   * use with precaution because the vec who is returned pointer on real address 
   * in the memory so any modification can modify all value who ppoint on this one
   * @return the final value for "a" and the original coord in the memory
   */
  public vec3 pointer_a() {
    return this.a;
  }

  /**
   * This function must be use with precaution because that's can break few function of the class
   * like : offset(), change()... because the reference and the main point point on the same address
   * So use in very specific cases.
   * @param pointer_a
   */
  public void pointer_a(vec3 pointer_a) {
    this.a = pointer_a;
    this.ref_a = pointer_a;
  }

  /**
   * use with precaution because the vec who is returned pointer on real address 
   * in the memory so any modification can modify all value who ppoint on this one
   * @return the final value for "b" and the original coord in the memory
   */
  public vec3 pointer_b() {
    return this.b;
  }

  /**
   * This function must be use with precaution because that's can break few function of the class
   * like : offset(), change()... because the reference and the main point point on the same address
   * So use in very specific cases.
   * @param pointer_b
   */
  public void pointer_b(vec3 pointer_b) {
    this.b = pointer_b;
    this.ref_b = pointer_b;
  }
  ///////////////////////////
  // END POINTER
  ////////////////////////////









  ///////////////////////
  // OFFSET
  //////////////////////
    /**
   * make a displacement of the line
   * @param offset
   * @return
   */
  public R_Line2D offset(vec2 offset) {
    this.offset(offset.x(), offset.y());
    return this;
  }

  public R_Line2D offset(float offset_x, float offset_y) {
    this.a.add(offset_x, offset_y,0);
    this.b.add(offset_x, offset_y,0);
    return this;
  }


    /**
   * If you don't use show() function for any reason, and in parrale you change point
   * with function offset(), function change() or any futur method yo must use
   * function reset() to come back to references points setting
   */
  public void reset() {
    this.a.set(ref_a);
    this.b.set(ref_b);
  }
  /////////////////////
  // END OFFSET
  //////////////////








  ///////////////////////////////
  // GET POINT
  //////////////////////////////

  /**
   * 
   * @return the pair of `a` and  `b` vec3 that form the line
   */
  public R_Pair<vec3,vec3> get_pair() {
    return new R_Pair<vec3,vec3>(this.a.copy(), this.b.copy());
  }

  /**
   * projected point on the line, the distance is calculated by multiplication the distance line by the normal argument
   *  where the starting point is the first point.
   * @param normal_abscissa where 0 is the starting point and 1 is the end point
   * @return a coordinate of the point 
   */
  public vec2 get_point(float normal_abscissa) {
    return add(a.xy(),projection(angle(), dist()*normal_abscissa));
  }

  /**
   * 
   * @param normal_abscissa
   * @param normal_ordinate
   * @return
   */
  public vec2 get_point(float normal_abscissa, float normal_ordinate) {
    vec2 pos = get_point(normal_abscissa);
    float dist_y = abs(dist()*normal_ordinate);
    float ang_y = PI/2;
    if(normal_ordinate < 0) {
      ang_y *= -1;;
    }
    float angle = angle() + ang_y;
    return add(pos,projection(angle, dist_y));
  }

  /**
   * 
   * @param len_abscissa the position on the line can be upper or lower or the segment
   * @return a coordinate of the point 
   */
  public vec2 get_point(int len_abscissa) {
    return get_point(len_abscissa / this.dist());
  }

  /**
   * 
   * @param len_abscissa
   * @param len_ordinate
   * @return
   */
  public vec2 get_point(int len_abscissa, int len_ordinate) {
    return get_point(len_abscissa / this.dist(), len_ordinate / this.dist());
  }
  ///////////////////////////////
  // END GET POINT
  //////////////////////////////














  ///////////////////:
  // GEOMETRY
  ////////////////////
  /**
   * Return the angle of the line from "a" to "b"
   * @return
   */
  public float angle() {
    return a.xy().angle(b.xy());
  }

  public float angle(R_Line2D line) {
    float ang_a = a.xy().angle(b.xy());
    float ang_b = line.angle();
    float res = ang_a - ang_b;
    if(abs(res) > PI) {
      if(res < 0) {
        res += TAU;
      } else {
        res = (TAU -res) * -1;
      }
    }
    return res;
  }


    /**
   * return the projection of the point on the line
   * @param p is point must projected on the line
   * @return
   */
  public vec2 ortho(vec2 p) {
		vec2 proj = b.xy().ortho(a.xy(), p);
		return new vec2(proj.x(), proj.y());
	}


  /**
   * Check if a vec point is on the line, if it's true return ne normal position on it '0' to '1' where '0' represent a and 'b' for '1'.
   * if the point is not on the segment the value return NaN.
   * @param p coordinate of the point must be checked
   * @param marge range in pixel around the point must be checked
   * @return
   */
  public Float normal(vec2 p, float marge) {
    float dist = this.dist();
    float dist_ap = dist(this.a(), p);
    float dist_bp = dist(this.b(), p);
    // in line
    if(in_segment(this, p, marge)) {
      return normal_impl(dist, dist_ap, dist_bp);
		}
    // the other case where p is not on the segment, but may be on the line
    R_Line2D line = new R_Line2D(this.pa, this.a(), p);
    line.change(0.1f, 0.1f);
    if(in_segment(line, p, marge)) {
      return normal_impl(dist, dist_ap, dist_bp);
    }
    // nothing match
		return Float.NaN;
	}

  /**
   * @see Float normal(vec2 vec, float marge)
   * @param vec
   * @return
   */
  public Float normal(vec2 vec) {
    return normal(vec, 0.05f);
  }

  private float normal_impl(float dist, float dist_ap, float dist_bp) {
    float normal_dist = dist_ap / dist;
    if(dist_bp > dist_ap && dist_bp > dist) {
      normal_dist *= -1;
    }
    return normal_dist;
  }

  /**
   * 
   * @return the barycenter of the two points
   */
  public vec2 barycenter() {
    return barycenter(a,b).xy();
  }

  /**
   * Return the length of the line
   * @return
   */
  public float dist() {
    return abs(a.dist(b));
  }

  protected float dist_ref() {
    return abs(ref_a.dist(ref_b));
  }

  //////////////////////////
  // END GEOMETRY
  ///////////////////////////





  //////////////////////////
  // ID
  ///////////////////////////
  public R_Line2D id(int a, int b, int c, int d, int e, int f) {
		this.id.set(a,b,c,d,e,f);
		return this;
	}

  public R_Line2D id(ivec6 id) {
		this.id.set(id);
		return this;
	}

  public R_Line2D id(int id) {
		this.id.set(id);
		return this;
	}

	public R_Line2D id_a(int id) {
		this.id.a(id);
		return this;
	}

	public R_Line2D id_b(int id) {
		this.id.b(id);
		return this;
	}

	public R_Line2D id_c(int id) {
		this.id.c(id);
		return this;
	}

	public R_Line2D id_d(int id) {
		this.id.d(id);
		return this;
	}

	public R_Line2D id_e(int id) {
		this.id.e(id);
		return this;
	}

	public R_Line2D id_f(int id) {
		this.id.f(id);
		return this;
	}

	// GET ID
	///////////////////////

	public ivec6 id() {
		return this.id;
	}

  ////////////////
  // END ID
  //////////////////


  






  //////////////////////////////////////////
  // MUTE
  /////////////////////////////////////////
  /**
   * change the state of the line, can be helpful to show or not the line and set behavior
   * @param is
   * @return void
   */
  public R_Line2D mute(boolean is) {
    this.mute_is = is;
    return this;
  }


  /**
   * helpful to show or not the line and set behavior
   * @return boolean statement
   */
  public boolean mute_is() {
    return mute_is;
  }
  //////////////////////////////////////////
  // END MUTE
  /////////////////////////////////////////












  ////////////////////////////////////
  // MODIFY LINE
  ////////////////////////////////////////
  /**
   * the idea is pass a normal value 0 to 1, where 1 is the size of your segment. The size is mult by the value
   * @param begin add the distance of the beginning of the segment, where the value is a normal value.
   * @param end add the distance of the end of the segment, where the value is a normal value.
   */
  public R_Line2D change(float begin, float end) {
    float ang = angle();
    float dist = dist_ref();
    // change begin
    vec2 proj_a = projection(ang,dist*begin);
    vec2 proj_b = projection(ang,dist*end);
    a(sub(ref_a.xy(),proj_a));
    b(add(ref_b.xy(),proj_b));
    return this;
  }


    /**
   * Change the angle from the starting point "a"
   * @param angle
   * @return  himself
   */
  public R_Line2D rotation(float angle) {
    this.rotation(angle,0);
    return this;
  }

  /**
   * Create a rotation angle with the axe. 
   * The axe is calculated with a normal position where 0 is the start point and 1 the end point
   * see point()
   * @param angle in radian
   * @param normal_pos
   * @return himself
   */
  public R_Line2D rotation(float angle, float normal_pos) {
    vec2 axe = this.get_point(normal_pos);
    float dist_to_a = axe.dist(a());
    float dist_to_b = axe.dist(b());
    if(normal_pos >=0 && normal_pos <= 1) {
      vec2 new_a = sub(axe, projection(angle, dist_to_a));
      vec2 new_b = add(axe, projection(angle, dist_to_b));
      this.a(new_a);
      this.b(new_b);
    } else {
      vec2 new_a = sub(axe, projection(angle, dist_to_a));
      vec2 new_b = sub(axe, projection(angle, dist_to_b));
      this.a(new_a);
      this.b(new_b);
    }
    return this;
  }



  /**
   * 
   * @return return a set of segments covering the entire line, divided based on existing key points
   */
  public R_Line2D [] cut() {
  ArrayList<R_Line2D> buf = new ArrayList();
  Float [] arr_norm = this.get_keys();
  Arrays.sort(arr_norm);
  vec2 [] pts = new vec2[arr_norm.length];
  for(int i = 0 ; i < pts.length - 1 ; i++) {
    pts[i] = this.get_point((float)arr_norm[i]).copy();
    pts[i+1] = this.get_point((float)arr_norm[i+1]).copy();
    R_Line2D l = new R_Line2D(this.pa, pts[i], pts[i+1]);
    l.id(this.id());
    buf.add(l);
  }
  R_Line2D [] res = new R_Line2D[buf.size()];
  return buf.toArray(res);
}

  /////////////////////////
  // END MODIFY LINE
  ////////////////////////




























  ///////////////////////////////////////
  ///////////////////////////////////////
  // MEET
  // INTERSECTION
  // TOUCH
  // COMPARE
  // EQUAL
  //////////////////////////////////////
  ///////////////////////////////////////

  /**
   * 
   * @param target 
   * @param strict_is if true compare this.a() to target.a() and this.b() to target.b(), if false add reverse compararaison this.a() to target.b() and this.b() to target.a()
   * @return true if coordinate of vec a() and vec b() is a same of the target R_Line2D .
   */
  public boolean equals(R_Line2D target, boolean strict_is) {
    if(this.dist() != target.dist()) return false;
    boolean is = false;
    boolean aa_is = target.a().equals(this.a());
    boolean bb_is = target.b().equals(this.b());
    if(strict_is) {
      if( aa_is && bb_is) return true; 
    } else {
      if(aa_is && bb_is) is = true;
      boolean ab_is = target.a().equals(this.b());
      boolean ba_is = target.b().equals(this.a());
      if(ab_is && ba_is) is = true;
    }
    return is;
  }



  /**
   * Return the intersection point between this line and an other line.
   * @param target
   * @return vec2 postion of the intersection
   */
  public vec2 intersection(R_Line2D target) {
    vec2 [] arr = null; 
    return intersection(target, arr);
  }

  /**
   * Return the intersection point between this line and an other one.
   * @param target
   * @param exception, list of vec2 point make an exception node, helpful when you don't want a specific node point
   * @return vec2 postion of the intersection
   */
  public vec2 intersection(R_Line2D target, vec2... exception) {
    float x1 = this.a.x();
    float y1 = this.a.y();
    float x2 = this.b.x();
    float y2 = this.b.y();
    
    float x3 = target.a.x();
    float y3 = target.a.y();
    float x4 = target.b.x();
    float y4 = target.b.y();
    
    float bx = x2 - x1;
    float by = y2 - y1;
    float dx = x4 - x3;
    float dy = y4 - y3;
   
    float b_dot_d_perp = bx*dy - by*dx;
    if(b_dot_d_perp == 0) return null;
   
    float cx = x3 -x1;
    float cy = y3 -y1;
    
    // with dx and dy
    float t = (cx*dy - cy*dx) /b_dot_d_perp;
    if(t < 0 || t > 1) return null;
   
   // with bx and by
    float u = (cx*by - cy*bx) /b_dot_d_perp;
    if(u < 0 || u > 1) return null;

    vec2 result = new vec2(x1 +t *bx, y1 +t *by);

    if(exception != null) {
      for(int i = 0 ; i < exception.length ; i++) {
        if(exception[i].compare(result,new vec2(1))) {
          result = null;
        }
      }
    }
    return result;
  }


  /**
   * 
   * @param target
   * @return boolean true if there is intersection with the target line argument
   */
	public boolean intersection_is(R_Line2D target) {
		if(intersection(target) == null) {
			return false;
		} else {
			return true;
		}
	}


  /**
   * @param target
   * @param exception, list of vec2 point make an exception node, helpful when you don't want a specific node point
   * @return boolean true if there is intersection with the target line argument
   */
	public boolean intersection_is(R_Line2D target, vec2... exception) {
		if(intersection(target, exception) == null) {
			return false;
		} else {
			return true;
		}
	}



  /**
   * Find the two points make the intersection with circle area. In this case the line segment is considerate as a line
   * @param pos the vec2 position of the circle
   * @param radius the int radius value of the circle
   * @return line if line meet the circle.
   */
  public R_Line2D intersection(vec2 pos, int radius) {
    float ba_x = b().x() - a().x();
    float ba_y = b().y() - a().y();
    float ca_x = pos.x() - a().x();
    float ca_y = pos.y() - a().y();

    float a = ba_x * ba_x + ba_y * ba_y;
    float b_by_2 = ba_x * ca_x + ba_y * ca_y;
    float c = ca_x * ca_x + ca_y * ca_y - radius * radius;

    float p_by_2 = b_by_2 / a;
    float q = c / a;

    float disc = p_by_2 * p_by_2 - q;
    if (disc < 0) {
      return null;
    }

    // if disc == 0 ... dealt with later
    float buf_sqrt = sqrt(disc);
    float ab_scaling_factor_1 = -p_by_2 + buf_sqrt;
    float ab_scaling_factor_2 = -p_by_2 - buf_sqrt;

    vec2 p1 = new vec2(a().x() - ba_x * ab_scaling_factor_1, a().y() - ba_y * ab_scaling_factor_1);
    if (disc == 0) { // abScalingFactor1 == abScalingFactor2
      return new R_Line2D(pa, p1, p1);
    }
    vec2 p2 = new vec2(a().x() - ba_x * ab_scaling_factor_2, a().y() - ba_y * ab_scaling_factor_2);
    return new R_Line2D(pa, p1, p2);
  }



  /**
   * https://stackoverflow.com/questions/1073336/circle-line-segment-collision-detection-algorithm
   * @param pos
   * @param radius
   * @return
   */
  public boolean meet_is(vec pos, float radius) {
    vec2 d = a().sub(b());
    vec2 f = b().sub(pos.xy());
    float a = d.dot( d ) ;
    float b = 2*f.dot( d ) ;
    float c = f.dot( f ) - radius*radius;

    float discriminant = b*b-4*a*c;
    if(discriminant < 0) {  
      // no intersection 
    } else {
      // ray didn't totally miss sphere,
      // so there is a solution to
      // the equation.
      discriminant = sqrt( discriminant );

      // either solution may be on or off the ray so need to test both
      // t1 is always the smaller value, because BOTH discriminant and
      // a are nonnegative.
      float t1 = (-b - discriminant)/(2*a);
      float t2 = (-b + discriminant)/(2*a);

      // 3x HIT cases:
      //          -o->             --|-->  |            |  --|->
      // Impale(t1 hit,t2 hit), Poke(t1 hit,t2>1), ExitWound(t1<0, t2 hit), 

      // 3x MISS cases:
      //       ->  o                     o ->              | -> |
      // FallShort (t1>1,t2>1), Past (t1<0,t2<0), CompletelyInside(t1<0, t2>1)
      
      if( t1 >= 0 && t1 <= 1 ) {
        // t1 is the intersection, and it's closer than t2
        // (since t1 uses -b - discriminant)
        // Impale, Poke
        return true;
      }

      // here t1 didn't intersect so we are either started
      // inside the sphere or completely past it
      if( t2 >= 0 && t2 <= 1 ) {
        // ExitWound
        return true;
      }
    
      // return false;
    }
    return false;
  }

  
  /**
   * algorithm meet_is based from
   * https://www.javathinking.com/blog/check-is-a-point-x-y-is-between-two-points-drawn-on-a-straight-line/
   * 
   * @param pos is position of the point must test
   * @return true if the point meet the line segment
   */
  public boolean meet_is(vec pos) {
    return between_is(this.a(), this.b(), pos, EPSILON);
  }

  private boolean between_is(vec a, vec b, vec p, double epsilon) {
    // Edge case: If a and b are the same point, p must equal a (or b)
    if (same_point_is(a, b, epsilon)) {
      return same_point_is(a, p, epsilon);
    }

    // Step 1: Check collinearity
    boolean collinear = collinear_is(a, b, p, epsilon);
    if (!collinear) return false;

    // Step 2: Check bounding box
    return inside_is(a, b, p, epsilon);
  }
    

  private boolean same_point_is(vec a, vec b, double epsilon) {
    return Math.abs(a.x() - b.x()) < epsilon && Math.abs(a.y() - b.y()) < epsilon;
  }

  private boolean collinear_is(vec a, vec b, vec p, double epsilon) {
    double crossProduct = (b.x() - a.x()) * (p.y() - a.y()) - 
                          (b.y() - a.y()) * (p.x() - a.x());
    return Math.abs(crossProduct) < epsilon;
  }

  private boolean inside_is(vec a, vec b, vec p, double epsilon) {
    double min_x = Math.min(a.x(), b.x());
    double max_x = Math.max(a.x(), b.x());
    double min_y = Math.min(a.y(), b.y());
    double max_y = Math.max(a.y(), b.y());
    return  (p.x() >= min_x - epsilon && p.x() <= max_x + epsilon) && 
            (p.y() >= min_y - epsilon && p.y() <= max_y + epsilon);
  }


  ///////////////////////////////////
  //////////////////////////////////
  // END 
  // MEET 
  // INTERSECTION
  // COMPARE
  // EQUAL
  //////////////////////////////////
  /////////////////////////////////
























































  /////////////////////////////////
  ////////////////////////////////
  // SHOW
  /////////////////////////////////
  /////////////////////////////////

  /**
   * Show line with the current setting for stroke and thickness
   */
  public void show() {
    line(a.xy(),b.xy());
    reset();
  }


  /**
   * Show line with a specific color
   * @param index of the color must be used from the palette
   */
  public void show(int index) {
    stroke_is(true);
    if(abs(index) >= palette.get("palette").length) {
      print_err("class R_Line2D.show(", index, ") don't exist instead the function use the first argument of the list");
      index = 0;
    }
    int c = palette.get("palette", index);
    stroke(c);
    line(a.xy(),b.xy());
    reset();
  }

  public void show_pixels() {
    if(pixies != null) {
      show_pixels_impl(pixies);
    }
    if(pixies_growth != null) {
      show_pixels_impl(pixies_growth);
    }
  }
  
  private void show_pixels_impl(R_Pixies list) {
    // with pixel density
    if(pixel_density_is()) {
      loadPixels();
      for(int index = 0 ; index < list.size(); index++) {
        int x = (int)(list.get(index).x() *pa.displayDensity());
        int y = (int)(list.get(index).y() *pa.displayDensity());
        int c = list.get(index).fill();    
        plot(x,y,c);
      }
      updatePixels();
      return;
    }
    // without pixel density
    loadPixels();
    for(int index = 0 ; index < list.size(); index++) {
      int entry = list.get(index).get_entry();
      int c = list.get(index).fill();
      plot(entry,c);
    }
    updatePixels();
  }

  public void show_pixels_x2() {
    show_pixels_x2_impl(pixies);
    if(pixies_growth != null) {
      show_pixels_x2_impl(pixies_growth);
    }
  }

  private void show_pixels_x2_impl(R_Pixies list) {
    // with pixel density
    if(pixel_density_is()) {
      loadPixels();
      for(int index = 0 ; index < list.size(); index++) {
        int x = (int)(list.get(index).x() * pa.displayDensity());
        int y = (int)(list.get(index).y() * pa.displayDensity());
        int c = list.get(index).fill();
        plot_x2(x,y,c);
      }
      updatePixels();
      return;
    }
    // without pixel density
    loadPixels();
    for(int index = 0 ; index < list.size(); index++) {
      int x = (int)list.get(index).x();
      int y = (int)list.get(index).y();
      int c = list.get(index).fill();
      plot_x2(x,y,c);
    }
    updatePixels();
  }



  public void show_pixels(float density) {
    show_pixels(density, 1);
  }


    /**
   * 
   * @param density
   * @param thickness
   */
  public void show_pixels(float density, float thickness) {
    int num_pixel = (int)(dist() * density);
    float range_ordinate = thickness / dist() * 0.5f;
    // with pixel density
    if(pixel_density_is()) {
      loadPixels();
      for(int i = 0 ; i < num_pixel ; i++) {
        R_Pair<vec3, vec2> pair = pixel_impl(range_ordinate, this.palette.get());
        if(pair != null) {
          plot(pair.a().xy().mult(pa.displayDensity()), (int)pair.b().x());
        }
      }
      updatePixels();
      return;
    }
    // without pixel density
    loadPixels();
    for(int i = 0 ; i < num_pixel ; i++) {
      R_Pair<vec3, vec2> pair = pixel_impl(range_ordinate, this.palette.get());
      if(pair != null) {
        plot(pair.a().xy(), (int)pair.b().x());
      }
    }
    updatePixels();
  }




  /**
   * 
   * @param density
   */
  public void show_pixels_x2(float density) {
    show_pixels_x2(density, 1);
  }

  /**
   * 
   * @param density
   * @param thickness
   */

   public void show_pixels_x2(float density, float thickness) {
    int num_pixel = (int)(dist() * density);
    float range_ordinate = thickness / dist() * 0.5f;
    // with pixel density
    if(pixel_density_is()) {
      loadPixels();
      for(int i = 0 ; i < num_pixel ; i++) {
        R_Pair<vec3, vec2> pair = pixel_impl(range_ordinate, this.palette.get());
        if(pair != null) {
          plot_x2(pair.a().xy().mult(pa.displayDensity()), (int)pair.b().x());
        }
      }
      updatePixels();
      return;
    }
    // without pixel density
    loadPixels();
    for(int i = 0 ; i < num_pixel ; i++) {
      R_Pair<vec3, vec2> pair = pixel_impl(range_ordinate, palette.get());
      if(pair != null) {
        plot_x2(pair.a().xy(), (int)pair.b().x());
      }
    }
    updatePixels();
  }
  ////////////////////////////////////////
  ////////////////////////////////////////
  // END SHOW
  ///////////////////////////////////////
  ///////////////////////////////////////



































  










































  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  /////////////////////////////////
  /////////////////////////////////
  // PIXEL
  /////////////////////////////////
  /////////////////////////////////
  private int type_abscissa = NORMAL;
  private int type_ordinate = NORMAL;
  private int level_abscissa = 1;
  private int level_ordinate = 1;


  /**
   * 
   * @param is boolean to define if use gradient between the color define by the palette function.
   */
  public void use_gradient_is(boolean is) {
    this.use_gradient_is = is;
  }

  public boolean use_gradient_is() {
    return this.use_gradient_is;
  }


  /**
   * 
   * @param type value to set the random on abscissa NORMAL, START, END, CENTER and SIDE is available
   */
  public void mode_abscissa(int type) {
    this.type_abscissa = type;
  }

  /**
   * 
   * @param type value to set the random on abscissa NORMAL, START, END, CENTER and SIDE is available
   * @param level from 1 to 13, but for CENTER and SIDE after 6 or 7 is not really interesting
   */
  public void mode_abscissa(int type, int level) {
    this.mode_abscissa(type);
    this.level_abscissa = abs(level);
  }
  /**
   * 
   * @param type value to set the random on abscissa NORMAL, START, END, CENTER and SIDE is available
   */
  public void mode_ordinate(int type) {
    // Special case for swith because the treatment is not exacly a same
    if(type == CENTER || type == SIDE || type == START || type == END) {
      type *= 2;
    }
    this.type_ordinate = type;
  }

  /**
   * 
   * @param type  value to set the random on abscissa NORMAL, START, END, CENTER and SIDE is available
   * @param level from 1 to 13, but for CENTER and SIDE after 6 or 7 is not really interesting
   */
  public void mode_ordinate(int type, int level) {
    this.mode_ordinate(type);
    this.level_ordinate = abs(level);
  }

  private float get_distribution(int type, int level) {
    float absolute_pos = Float.NaN;;
    float buf_pos = 0;
    float resultat = 0;
    float is = 0;
    float bell_detection = 0.18f;
    switch(type) {
      case NORMAL -> absolute_pos = random(1);
      case CENTER -> {
        buf_pos = random(1);
        resultat = d_bell_raw(buf_pos, level);
        is = random(bell_detection);
        if(resultat > is) {
          absolute_pos = buf_pos;
        }
      }
      case SIDE -> {
        absolute_pos = distri_pos(level, true);
        if(!Float.isNaN(absolute_pos)) {
          absolute_pos = map(absolute_pos, 0.0f, 1.0f, 0f, 0.5f);
          if(random(1) < 0.5f) {
            absolute_pos += (2*(0.5f -absolute_pos));
          }
        }
      }
      case START -> absolute_pos = distri_pos(level, false);
      case END -> absolute_pos = 1 - distri_pos(level, false);

      // special case for the ordinate
      case START*2 -> absolute_pos = distri_pos(level, false);
      case END*2 -> {
        absolute_pos = distri_pos(level, false);
        if(!Float.isNaN(absolute_pos)) {
          absolute_pos = 1 -absolute_pos;
        }
      }
      case SIDE *2 -> {
        absolute_pos = distri_pos(level, true);
        if(!Float.isNaN(absolute_pos)) {
          absolute_pos = pow(absolute_pos,map(level, 1,13,1,2));
          absolute_pos = map(absolute_pos, 0.0f, 1.0f, 0f, 0.5f);
          if(random(1) < 0.5f) {
            absolute_pos += (2*(0.5f -absolute_pos));
          }
        }
      }
      case CENTER *2 -> {
        absolute_pos = distri_pos(level, true);
        if(!Float.isNaN(absolute_pos)) {
          absolute_pos = pow(absolute_pos,map(level, 1,13,1,2));
          absolute_pos = map(absolute_pos, 0.0f, 1.0f, 0.5f, 0);
          if(random(1) < 0.5f) {
            absolute_pos += (2*(0.5f -absolute_pos));
          }
        }
      }
      default -> absolute_pos = random(1);
    }
    return absolute_pos;
  }

  private float distri_pos(int level, boolean reflect_is) {
    float buf_pos = random(1);
    float resultat = 0;
    if(!reflect_is) {
      resultat = d_spray(buf_pos, level);
    } else {
      resultat = d_reflect(buf_pos, level);
    }
    float is = random(1);
    if(resultat < is) {
      return buf_pos;
    }
    return Float.NaN;
  }

  private float d_reflect(float value , int level) {
    float power = 1.0f;
    switch (level) {
      case 1 -> power = 0.05f;
      case 2 -> power = 0.12f;
      case 3 -> power = 0.24f;
      case 4 -> power = 0.38f;
      case 5 -> power = 0.54f;
      case 6 -> power = 0.7f;
      case 7 -> power = 0.85f;
      case 8 -> power = 1.0f;
      case 9 -> power = 1.2f;
      case 10 -> power = 1.4f;
      case 11 -> power = 1.6f;
      case 12 -> power = 1.8f;
      case 13 -> power = 2.0f;
      default -> power = 0.7f;
    }
    float range = 1.0f;
    return d_sigmoid(value, range, power);
  }

  private float d_spray(float value , int level) {
    float power = 1.0f;
    switch (level) {
      case 1 -> power = 0.5f;
      case 2 -> power = 0.6f;
      case 3 -> power = 0.7f;
      case 4 -> power = 0.8f;
      case 5 -> power = 0.9f;
      case 6 -> power = 1.0f;
      case 7 -> power = 1.3f;
      case 8 -> power = 1.6f;
      case 9 -> power = 2.1f;
      case 10 -> power = 2.4f;
      case 11 -> power = 2.7f;
      case 12 -> power = 3.0f;
      case 13 -> power = 3.3f;
      default -> power = 1.0f;
    }
    float range = 1.0f;
    return d_pow(value, range, power);
  }

  private float d_bell_raw(float value, int level) {
    float variance = 3.0f;
    switch (level) {
      case 1 -> variance = 7.0f;
      case 2 -> variance = 6.0f;
      case 3 -> variance = 5.0f;
      case 4 -> variance = 4.0f;
      case 5 -> variance = 3.0f;
      case 6 -> variance = 2.5f;
      case 7 -> variance = 2.1f;
      case 8 -> variance = 1.8f;
      case 9 -> variance = 1.5f;
      case 10 -> variance = 1.2f;
      case 11 -> variance = 0.9f;
      case 12 -> variance = 0.6f;
      case 13 -> variance = 0.3f;
      default -> variance = 3.0f;
    }
    float range = dist(this.a, this.b);
    float offset = 0;
    return d_bell(value *range, range, variance, offset);
  }


  private vec2 absolute_pos(float range_ordinate) {
    float abscissa = get_distribution(type_abscissa, level_abscissa);
    if(abscissa < 0 || Float.isNaN(abscissa)) {
      return null;
    }
    float buf_ordinate = get_distribution(type_ordinate, level_ordinate);
    if(buf_ordinate < 0 || Float.isNaN(buf_ordinate)) {
      return null;
    }
    float ordinate = map(buf_ordinate, 0,1, -range_ordinate, range_ordinate);
    return new vec2(abscissa, ordinate);  
  }

  /**
  * @param density the ratio abscissa of pixels along the line from 0 to 1 usualy
  * @return array colors
   */
  public int []  set_pixels(float density) {
    return set_pixels(density, 0.0f, this.palette);
  }

  /**
   * 
   * @param density the ratio abscissa of pixels along the line from 0 to 1
   * @param thickness is the strokeWeight / ordinate of your line in pixel point
   * @return array colors
   */
  public int [] set_pixels(float density, float thickness) {
    return set_pixels(density, thickness, this.palette);
  }


  /**
   * 
   * @param density the ratio abscissa of pixels along the line from 0 to 1
   * @param thickness is the strokeWeight / ordinate of your line in pixel point
   * @param palette list of int color to create the pixel line
   * @return array colors
   */
  public int [] set_pixels(float density, float thickness, R_Colour palette) {
    int num_pixel = (int)(dist() * density);
    if(thickness <= 0) {
      thickness = 0.1f;
    }
    float range_ordinate = thickness / dist() * 0.5f;
    if(pixies == null) {
      pixies = new R_Pixies();
    } else {
      pixies.clear();
    }
    // check if it's growth or classic system
    //
    //
    //
    //
    // Check la couche alpha de la palette de couleur afin de pouvoir mieux gérer le problème que cause
    // la présence de l'alpha dans les dégradés.
    //
    //
    //
    int [] colors = palette.get();
    float [] alphas = new float[num_pixel];
    int c_start = palette.get(0)[0];
    int c_end = palette.get(0)[1];
    boolean alpha_is = false;
    float a_start = alpha(c_start);
    float a_end = alpha(c_end);

    // check if there is an alpha chanel
    // if there is create an array of value alpha
    if(a_start != pa.g.colorModeA || a_end != pa.g.colorModeA) {
      print_out("il y a transparence, alors on utlise l'alpha");
      alpha_is = true;
      float range = abs(a_start - a_end);
      float step = range / num_pixel;
      if(a_start > a_end) {
        for(int i = 0 ; i < num_pixel ; i++) {
          alphas[i] = a_end += step;
        }
      } else {
        for(int i = 0 ; i < num_pixel ; i++) {
          alphas[i] = a_start += step;
        }
      }
      
    }

    // apply gradient without alpha chanel
    if(!this.growth_is && this.use_gradient_is) {
      colors = palette.gradient(c_start, c_end, num_pixel, RGB);
    }



    ///////////////////////////
    //
    //
    // Le problème doit être par là
    //
    //
    ///////////////////////////
    print_out("num pixel", num_pixel, "colors length", colors.length);
    int count_test = 0;
    for(int i = 0 ; i < num_pixel ; i++) {
      R_Pair<vec3, vec2> pair = pixel_impl(i, range_ordinate, colors);
      if(pair != null) {
        // les coleur sont mises sur la pair.b();
        count_test++;
        set_pixel(pair.a(), pair.b());
      }
    }
    print_out("Final count", count_test, " / ", num_pixel, "pixies", pixies.size());
    // sort pixels in the normal position to apply the color in the good position to display correctly the gradient.
    if(this.use_gradient_is && colors.length == pixies.size()) {
      pixies.sort('z');
      if(a.x() > b.x()) {
        reverse(colors);
        reverse(alphas);
      }
      // for(int i = 0 ; i < colors.length ; i++) {
      //   pixies.get(i).fill(colors[i]);
      // }
    }
    if(alpha_is) {
      float [] cm = getColorMode(pa.g);
      pa.colorMode(RGB,1);
      // case gradient
      if(this.use_gradient_is && colors.length == pixies.size()) {
        // for the future try to use a dirrefrent loop to be fast like for(R_Pix p : pixies)...
        for(int i = 0 ; i < colors.length ; i++) {
          R_Pix p = pixies.get(i);
          float alpha = alphas[i];
          int c0 = pa.g.get((int)p.x(), (int)p.y());
          int c1 = colors[i];
          float ca = mix(red(c0), red(c1), alpha);
          float cb = mix(green(c0), green(c1), alpha);
          float cc = mix(blue(c0), blue(c1), alpha);
          int c = color(ca,cb,cc);
          pixies.get(i).colour(c);
        }
      }
      pa.colorMode((int)cm[0],(int)cm[1],(int)cm[2],(int)cm[3],(int)cm[4]);    
    } else {
      for(int i = 0 ; i < colors.length ; i++) {
        pixies.get(i).colour(colors[i]);
      }
    }
    
    return colors;
  }

  private R_Pair<vec3, vec2> pixel_impl(float range_ordinate, int... colours) {
    return pixel_impl(0, range_ordinate, colours);
  }

  private R_Pair<vec3, vec2> pixel_impl(int index, float range_ordinate, int... colours) {
    R_Pair<vec3, vec2> pair = null;
    // abs.x() is the position on the line
    vec2 abs = absolute_pos(range_ordinate);
    if(abs != null) {
      pair = new R_Pair<vec3, vec2>();
      vec2 pos = this.get_point(abs.x(), abs.y());
      int c = BLACK;
      int len = colours.length;
      int which = 0;
      if(len > 0) {
        if(!this.use_gradient_is && len > 1 ) {
          which = floor(random(len));
        } 
        c = colours[which];
      }
      pair.a(new vec3(pos.x(), pos.y(), abs.x()));
      // if(use_gradient_is && !growth_is) {
      //   c = colours[index];
      //   if(pixies.size() < index) {
      //     pixies.get(index).fill(c);
      //   }  
      // }
      pair.b(new vec2(c, which));
    }
    return pair;
  }

  private void set_pixel(vec3 pos, vec2 info) {
    R_Pix pix = new R_Pix();
    set_pixel_impl(pix, pos, info);
    pixies.add(pix);
  }

  private void set_pixel_impl(R_Pix p, vec3 pos, vec2 info) {
    // the problem is from the round, the problem is by the buffering of x, y values
    if(this.other != null) {
      p.set_entry(round(pos.x()),round(pos.y()), this.other.width, this.other.height);
    } else {
      p.set_entry(round(pos.x()),round(pos.y()), pa.g.width, pa.g.height);
    }
    p.z(pos.z());
    p.colour((int)info.x());
    p.id((int)info.y());
  }





  private int [] gradient_impl(R_Pix p, int level) {
    int first = p.colour();
    int first_id = p.id();
    int second = p.colour(); // just initialization
    int [] arr = palette.get("palette");
    if(arr.length > 1) {
      for(int i = 0 ; i < arr.length ; i++) {
        if(first_id == i) {
          int next = i+1;
          if(next >= arr.length) {
            next = 0;
          }
          second = palette.get("palette", next);
          break;
        }
      } 
    }
    return palette.gradient(first, second, level, RGB);
  }

















  ////////////////////
  // GROWTH
  /////////////////////

  @Deprecated public void growth_option(boolean field_is, int type, boolean use_gradient) {
    this.field_is = field_is;
    this.growth_type = type;
    this.use_gradient_is = use_gradient;
    
  }

  /**
   * The direction is based on start_fov angle
   * @param field_is to distribute the pixels only in the fov field
   * @param type of pixel growth distribution
   */
  public void growth_option(boolean field_is, int type) {
    this.field_is = field_is;
    this.growth_type = type;
    this.growth_is = true;
  }

  /**
   * 
   * @param is boolean to use or not the growth system
   */
  public void growth_is(boolean is) {
    this.growth_is = is;
  }

  public boolean growth_is() {
    return this.growth_is;
  }

  public int get_growth_type() {
    return this.growth_type;
  }

  public void growth(int level, int step) {
    growth(level, step, Float.NaN, Float.NaN);
  }

    /**
   * The direction is based on the bissector of the fov
   * @param level from 1 to n
   * @param step from 1 to n
   * @param direction from 0 to 2PI / TAU
   * @param fov from 0 to 2PI / TAU
   */
  public void growth(int level, int step, float direction, float fov) {
    if(level < 1) {
      return;
    }
    
    float start_angle = 0;
    float buf_fov = TAU;
    float half_fov = PI;
    float step_fov = 0;
    R_Shape field = null;

    if(all(!Float.isNaN(direction),!Float.isNaN(fov))) {
      buf_fov = fov;
      half_fov = fov * 0.5f;
      start_angle = direction - half_fov;  
      step_fov = fov / pixies.size();
    }  

    if(pixies_growth == null) {
      pixies_growth = new R_Pixies();
    } else {
      pixies_growth.clear();
    }

    float variance_angle = 0;
    float dir = 0;
    
    if(field_is) {
      field = get_field(direction, -half_fov, half_fov, level*step);
    }

    for(R_Pix p : pixies.get()) {
      float abs_x = p.z();
      if(this.growth_type == CHAOS) {
        variance_angle += random(-step_fov, step_fov);
        dir += start_angle + variance_angle;
      } else {
        variance_angle = map(abs_x, 0, 1, 0, buf_fov);
        dir = start_angle + variance_angle;
      }
      growth_impl(p, field, level, step, half_fov, dir, abs_x);
    }
  }

    /**
   * The direction is based on start_fov angle
   * @param level from 1 to n
   * @param step from 1 to n
   * @param direction from 0 to 2PI / TAU
   * @param start_fov from 0 to PI
   * @param end_fov from 0 to PI
   */
  public void growth(int level, int step, float direction, float start_fov, float end_fov) {
    if(level < 1) {
      return;
    }

    float start_angle = 0;
    float half_fov = PI;
    float step_fov = 0;
    R_Shape field = null;
    if(all(!Float.isNaN(direction),!Float.isNaN(start_fov), !Float.isNaN(end_fov))) {
      float fov = end_fov - start_fov;
      half_fov = abs(fov * 0.5f);
      start_angle = direction;  
      step_fov = fov / pixies.size();
    }  

    if(pixies_growth == null) {
      pixies_growth = new R_Pixies();
    } else {
      pixies_growth.clear();
    }

    float variance_angle = 0;
    float dir = 0;
    if(field_is) {
      field = get_field(direction, start_fov, end_fov, level*step);
    }
    for(R_Pix p : pixies.get()) {
      float abs_x = p.z();
      // set root direction
      if(this.growth_type == CHAOS) {
        variance_angle += step_fov;
        dir = start_angle + variance_angle + start_fov;
      } else {
        variance_angle = map(abs_x, 0, 1, start_fov, end_fov);
        dir = start_angle + variance_angle;
      }
      growth_impl(p, field, level, step, half_fov, dir, abs_x);
    }
  }





  /**
   * Can be useful to create a field action from the line. this function is use internally for the pixel growth.
   * @param direction of the field
   * @param start_angle from the point a
   * @param end_angle from the point b
   * @param dist distance of the field from the line
   * @return R_Shape
   */
  public R_Shape get_field(float direction, float start_angle, float end_angle, float dist) {
    R_Shape field = new R_Shape(pa);
    float ang_a = direction + start_angle;
    float ang_b = direction + end_angle;
    float abs_a = 0;
    float abs_b = 1.0f;
    int num = 2;
    float step_ang_a = (direction - ang_a) / num; 
    float step_ang_b = (direction - ang_b) / num; 
    float step_abs = 0.5f / num;
    dist *= 1.11f;

    vec3 [] a = new vec3[num];
    vec3 [] b = new vec3[num];
    for(int i = 0 ; i < num; i++) {
      // b part
      float bx = sin(ang_b) * dist;
      float by = cos(ang_b) * dist;
      b[i] = new vec3(bx,by,0);
      ang_b += step_ang_b;
      b[i].add(get_point(abs_b));
      abs_b -= step_abs;
      // a part
      float ax = sin(ang_a) * dist;
      float ay = cos(ang_a) * dist;
      a[i] = new vec3(ax,ay,0);
      ang_a += step_ang_a;
      a[i].add(get_point(abs_a));
      abs_a += step_abs;
    }


    float bissector_x = sin(direction) * dist;
    float bissector_y = cos(direction) * dist;
    vec3 bissector = new vec3(bissector_x,bissector_y,0);
    bissector.add(this.barycenter());

    field.add_points(this.a(), this.b());
    field.add_points(b);
    field.add_points(bissector);
    field.add_points(reverse(a));

    field.show();
    return field;
  }


  private void growth_impl(R_Pix p, R_Shape field, int level, int step, float half_fov, float dir, float abs_pos) {
    int [] col = new int[level];
    if(!use_gradient_is) {
      for(int i = 0 ; i < level ; i++) {
        col[i] = p.fill();
      }
    } else {
      col = gradient_impl(p, level);
    }
    
    R_Pix [] buf_growth = new R_Pix[level];
    buf_growth[0] = p.copy();
    buf_growth[0].w(dir);
    buf_growth[0].fill(col[0]);
    if(field_is && field != null) {
      growth_distribution_yes_field(field, buf_growth, col, p, level, step, half_fov, abs_pos);
    } else {
      growth_distribution_no_field(buf_growth, col, p, level, step, half_fov, abs_pos);
    }
  }


  private void growth_distribution_no_field(R_Pix [] pix_list, int [] colour_list, R_Pix ref_pix, int level, int step, float half_fov, float abs_pos) {
    // too much arguments :(
    vec3 coord = pix_list[0].pos();
    float jitter = half_fov;
    if(this.growth_type == CHAOS) {
      jitter = half_fov*2;
    }
    for(int i = 1 ; i < level ; i++) {
      float angle = pix_list[0].w();
      if(this.growth_type == MAD || this.growth_type == CHAOS) {
        angle += random(-jitter,jitter);
      }
      pix_list[i] = new R_Pix();
      pixel_growth_coord(coord, angle, step);
      pixel_growth_add(coord, colour_list[i], pix_list[i], ref_pix, abs_pos);
    }
  }

  private void growth_distribution_yes_field(R_Shape field, R_Pix [] pix_list, int [] colour_list, R_Pix ref_pix, int level, int step, float half_fov, float abs_pos) {
    // too much arguments :(
    vec3 coord = pix_list[0].pos();
    float jitter = half_fov;
    // if(this.growth_type == CHAOS) {
    //   jitter = half_fov * 2;
    // }
    for(int i = 1 ; i < level ; i++) {
      float dir = pix_list[0].w();
      float angle = dir;
      if(this.growth_type == MAD) {
        angle += random(-jitter,jitter);
      } else if(this.growth_type == CHAOS) {
        angle = this.angle() + dir + random(-jitter,jitter);
        // angle = this.angle() + PI + random(-PI/2,PI/2);
        // angle += random(-PI,PI);
      }
      pix_list[i] = new R_Pix();
      coord = pixel_in_field(field, coord, angle, step, jitter, 0);
      if(coord == null) {
        break;
      }
      pixel_growth_add(coord, colour_list[i], pix_list[i], ref_pix, abs_pos);
    }
  }

  private vec3 pixel_in_field(R_Shape field, vec3 coord_ref, float angle, int step, float jitter, int count) {
    // boolean in = false;
    vec3 buf = coord_ref.copy();
    pixel_growth_coord(buf, angle, step);
    boolean in = in_polygon(field, buf);
    float max = TAU / jitter;
    if(in) {
      return buf;
    } else if(!in && count < max) {
      // angle += (PI*0.5f);
      angle += jitter;
      // angle += random(-jitter,jitter);
      // print_out("count", count, "angle", angle, "buf", buf, "coord", coord_ref);
      count++;
      pixel_in_field(field, coord_ref, angle, step, jitter, count);
    }
    // return coord_ref;
    return null;
  }

  private void pixel_growth_coord(vec3 coord, float angle, int step) {
    float dx = sin(angle);
    float dy = cos(angle);
    coord.add(dx * step, dy * step, 0);
  }

  private void pixel_growth_add(vec3 coord, int col, R_Pix new_pix, R_Pix ref_pix, float abs_pos) {
    set_pixel_impl(new_pix, new vec3(coord.x(),coord.y(), abs_pos), new vec2(col, ref_pix.id()));
    pixies_growth.add(new_pix);
  }
  ////////////////////
  // END GROWTH PIXEL
  /////////////////////

















  ///////////////////
  // Utils PIXEL
  //////////////////////

  /**
   * 
   * @param colours list of color can be use to design the line
   */
  public void palette(int... colours) {
    this.palette.clear();
    this.palette.add(colours);
  }

  /**
   * 
   * @return integer list of palette colors
   */
  public int [] palette() {
    return this.palette.get("palette");
  }



  
  /**
   * 
   * @return the array of pixels a long the line if it's possible.
   */
  public R_Pix [] get_pixies() {
    if(this.pixies != null) {
      return this.pixies.array();
    }
    return null;
  }

  /**
   * 
   * @return the rray color of pixies
   */
  public int [] get_pixies_colors() {
    if(this.pixies != null) {
      return this.pixies.array_colors();
    }
    return null;
  }

  /**
   * 
   * @return
   */
  public R_Pix [] get_pixies_growth() {
    if(this.pixies_growth != null) {
      return this.pixies_growth.array();
    }
    return null;
  }

    /**
   * 
   * @return the rray color of pixies
   */
  public int [] get_pixies_growth_colors() {
    if(this.pixies_growth != null) {
      return this.pixies_growth.array_colors();
    }
    return null;
  }


  public boolean pixels_is() {
    if(this.pixies == null || this.pixies.size() == 0) {
      return false;
    }
    return true;
  }

  /////////////////////////////////
  ////////////////////////////////
  // END PIXEL
  /////////////////////////////////
  /////////////////////////////////




















































  ///////////////////////////////////////
  ///////////////////////////////////////
  // COPY and TO_STRING
  // to close the Class
  //////////////////////////////////////
  ///////////////////////////////////////


  /**
   * 
   * @return copy of herself
   */
  public R_Line2D copy() {
    R_Line2D line = new R_Line2D(this.pa);
    copy_impl(line);
    return line;
  }

  protected void copy_impl(R_Line2D line) {
    line.set(this.a.x(), this.a.y(), this.b.x(), this.b.y());
    line.id(this.id().copy());
    line.add_keys(this.get_keys());
    line.mute(this.mute_is());
    line.pixel_density_is(this.pixel_density_is());
    if(pixies != null && pixies.size() > 0) {
      line.pixies = new R_Pixies();
      for(R_Pix pix : pixies.get()) {
        line.pixies.add(pix);
      }
    }
    if(pixies_growth != null && pixies_growth.size() > 0) {
      line.pixies_growth = new R_Pixies();
      for(R_Pix pix : pixies_growth.get()) {
        line.pixies_growth.add(pix);
      }
    }
  }
  
  @Override
	public String toString() {
		return "[ " + this.a.x() + ", " + this.a.y() + " ] [ "+ this.b.x() + ", " + this.b.y() +" ]";
	}
}



