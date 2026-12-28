/**
* R_Pix exemple with 2_000_000 particles
* frameRate wait for MacBook Pro M5 max = 30 fps with fast loop
* 2023-2026
* v 0.0.3
*/

import rope.core.Rope;
import rope.pixo.R_Pix;
Rope r = new Rope();

R_Pix [] pixies = new R_Pix[2_000_000];


void setup() {
	size(800,800);
	pixelDensity(1); // need pixelDensity(1), because Processing 4.5.7 have PixelDensity = 2 be default now
	set_pixels();
}


void draw() {
	println("frameRate", r.truncate(frameRate,1));
	background(r.TENEBRE);
	show_pixels_fast_loop(); // 30 fps
	// show_pixels_slow_loop(); // 24 fps	
}

void set_pixels() {
	for(int i = 0 ; i < pixies.length ; i++) {
		int x = (int)random(width);
		int y = (int)random(height);
		pixies[i] = new R_Pix(x,y, width, height);
		float r = random(255);
		float g = random(255);
		float b = random(255);
		float a = random(255);
		int c = color(r,g,b,a);
		pixies[i].colour(c);
	}
}


void show_pixels_fast_loop() {
	for(R_Pix p : pixies) {
		int x = (int)p.x() + (int)random(-3,3);
		int y = (int)p.y() + (int)random(-3,3);
		int c = p.colour();
		// need mult pos by 2, because Processing 4.5.7 have PixelDensity = 2
		// set(x*2,y*2,c);
		set(x,y,c);
	}
}

void show_pixels_slow_loop() {
	for(int i = 0; i < pixies.length ; i++) {
		int x = (int)pixies[i].x() + (int)random(-3,3);
		int y = (int)pixies[i].y() + (int)random(-3,3);
		int c = pixies[i].colour();
		// need mult pos by 2, because Processing 4.5.7 have PixelDensity = 2
		// set(x*2,y*2,c);
		set(x,y,c);
	}
}


