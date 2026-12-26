/**
 *   ___      ___   ____   _______
 *  | -  \   /   \  |    \ |  ___/
 *  | |/  | |   \ | | |\ | |  |__
 *  |    /  | | | | | |  / |  __/
 *  | |  \  \ \   / |  |/  |  |____
 *  |_| \_\  \___/  |_ |   |______/
 * 
 * R_Pixies class
 * v 0.2.0
 * 2023-2026
 * @author @knupel
 * @see https://github.com/knupel/Rope
 * 
 * class manager for R_Pix
 * 
*/


package rope.pixo;

import java.util.ArrayList;
import rope.core.Rope;
import rope.pixo.R_Pix;


public class R_Pixies extends Rope {
  private ArrayList<R_Pix> list;

  public R_Pixies() {
    list = new ArrayList<R_Pix>();
  }


  public void add(R_Pix pix) {
    list.add(pix);
  }

  public  ArrayList<R_Pix> get() {
    return list;
  }

  public R_Pix get(int index) {
    if(index >= 0 && index < list.size()) {
      return list.get(index);
    }
    print_err(this, "index is out of the range", index);
    return null;
  }


  public int size() {
    return list.size();
  }

  public void clear() {
    list.clear();
  }

  public R_Pix [] array() {
    return list.toArray(R_Pix[]::new);
  }

  public int [] array_colors() {
    int [] arr = new int[size()];
    for(int i = 0 ; i < arr.length ; i++) {
      arr[i] = list.get(i).fill();
    }
    return arr;
  }

  public void remove(int index) {
    if(index >= 0 && index < list.size()) {
      list.remove(index);
    }
    return;
  }

  /**
   * sort the the R_Pix list from the smallest to the bigest coordinate argument 
   * @param target can 'x', 'y', 'z' or 'w' argument
   */
  public void sort(char target) {
    this.sort_fusion_R_Pix(this.list, target);
  }


  // sort 
  private void sort_fusion_R_Pix(ArrayList<R_Pix> list_values, char target) {
    R_Pix[] temp = new R_Pix[list_values.size()];
    sort_fusion_impl_R_Pix(list_values, temp, 0, list_values.size() - 1, target);
  }

  private void sort_fusion_impl_R_Pix(ArrayList<R_Pix> list_values, R_Pix[] temp, int start, int end, char target) {
    if (start >= end) {
      return;
    }

    int mid = start + (end - start) / 2;
    sort_fusion_impl_R_Pix(list_values, temp, start, mid, target);
    sort_fusion_impl_R_Pix(list_values, temp, mid + 1, end, target);

    int left = start;
    int right = mid + 1;
    int position = start;

    while (left <= mid && right <= end) {
      float a_left = 0;
      float b_right = 0;
      switch(target) {
        case 'x' : { 
          a_left = list_values.get(left).x(); 
          b_right = list_values.get(right).x();
        }
        case 'y' : { 
          a_left = list_values.get(left).y(); 
          b_right = list_values.get(right).y();
        }
        case 'z' : { 
          a_left = list_values.get(left).z(); 
          b_right = list_values.get(right).z();
        }
        case 'w' : { 
          a_left = list_values.get(left).w(); 
          b_right = list_values.get(right).w();
        }
        default : { 
          a_left = list_values.get(left).x(); 
          b_right = list_values.get(right).x();
        }
      }

      if (a_left <= b_right) {
        temp[position++] = list_values.get(left++);
      } else {
        temp[position++] = list_values.get(right++);
      }
    }

    while (left <= mid) {
      temp[position++] = list_values.get(left++);
    }

    while (right <= end) {
      temp[position++] = list_values.get(right++);
    }

    for (int i = start; i <= end; i++) {
      list_values.set(i, temp[i]);
    }
  }
}
