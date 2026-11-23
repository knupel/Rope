/**
* R_Pix exemple with 2_000_000 particles
* frameRate wait for MacBook Pro M5 max = 30 fps
* 2023-2026
* v 0.0.2
*/

import rope.core.Rope;
import rope.pixo.R_Pix;
Rope r = new Rope();

R_Pix [] pixies = new R_Pix[2_000_000];


void setup() {
	size(800,800);
	pixelDensity(1); // need pixelDensity(1), because Processing 4.5.7 have PixelDensity = 2 be default now
	for(int i = 0 ; i < pixies.length ; i++) {
		int x = (int)random(width);
		int y = (int)random(height);
		pixies[i] = new R_Pix(x,y, width, height);
		int c = color(random(255));
		pixies[i].fill(c);
	}
}


void draw() {
	println("frameRate", r.truncate(frameRate,1));
	for(int i = 0; i < pixies.length ; i++) {
		int x = (int)pixies[i].x() + (int)random(-3,3);
		int y = (int)pixies[i].y() + (int)random(-3,3);
		int c = pixies[i].fill();
		// need mult pos by 2, because Processing 4.5.7 have PixelDensity = 2
		// set(x*2,y*2,c);
		set(x,y,c);

	}
}


