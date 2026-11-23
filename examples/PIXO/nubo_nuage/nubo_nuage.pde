/**
 * 
 * create a cloud, nubo in Esperanto
 * 2021-2026
 * v 0.0.2
 * 
 * */


import rope.core.Rope;
import rope.pixo.R_Nubo;

R_Nubo nuage;
Rope r = new Rope();


void setup() {
	size(400,400, P2D);
	// pixelDensity(1);
	background(r.BLACK);
	nuage = new R_Nubo(this);
	// position
	nuage.pos(width/2, height/2);
	// open angle
	float angle_start = -PI;
	float angle_stop = PI;
	// nuage.set_fov(angle_start, angle_stop);

	// projection
	float dist_min = 0; // work with Chaos for the other the value stay 0
	float dist_max = width/2;
	nuage.set_field(dist_min, dist_max);

	// type of algorithm for the rendering
	// int type = r.MAD; 
	// int type = r.CHAOS;
	// int type = r.SPIRAL;
	// int type = r.LINE; // buggé dans les mode audelà de 5
	// int type = r.POLYGON;
	nuage.set_algo(type);
	nuage.set_step(8);
	nuage.set_mode(9);

	// iteration or num of point
	int num = 50;
	nuage.set_iter(num);
	nuage.info();
}


void draw() {
	if(mousePressed) {
		background(r.BLACK);
	}

	for(int i = 0 ; i < nuage.get_iter() ; i++) {
		nuage.update(i);
		if(nuage.pixel_is()) {
			// need to multiply by 2, because the PixelDensity is 2 in Processing 4.7.2
			set((int)nuage.x() *2,(int)nuage.y() *2, r.RED);
		}
	}
}