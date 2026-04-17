/**
	 * This is the program to simulate bikes and demonstrate polymorphism
	 * @author Jens Lauterbach
	 * @version 1.1
	 * 
	 */

package Bike;

public class Bike {

	protected String name;
	protected Wheel frontWheel;
	protected Wheel rearWheel;
	protected boolean driving;
	protected double speed;

	public Bike() { // standard constructor
	}

	public Bike(String name) { // non-standard constructor

		this.name = name;
		this.frontWheel = new Wheel();
		this.rearWheel = new Wheel();
		this.driving = false;
		this.speed = 0;

	}

	public void accelerate(double watt) {

		for (int i = 1; i <= watt; i++) {
			if (speed <= 10) {
				speed = speed + 2;
			}
			if (speed > 20 && speed <= 20) {
				speed = speed + 0.15;
			}
			if (speed > 30 && speed <= 30) {
				speed = speed + 0.066;
			}
			if (speed > 40 && speed <= 40) {
				speed = speed + 0.05;
			}
			if (speed > 50 && speed <= 50) {
				speed = speed + 0.025;
			}

			

		}
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the frontWheel
	 */
	public Wheel getFrontWheel() {
		return frontWheel;
	}

	/**
	 * @param frontWheel the frontWheel to set
	 */
	public void setFrontWheel(Wheel frontWheel) {
		this.frontWheel = frontWheel;
	}

	/**
	 * @return the readWheel
	 */
	public Wheel getReadWheel() {
		return rearWheel;
	}

	/**
	 * @param readWheel the readWheel to set
	 */
	public void setReadWheel(Wheel readWheel) {
		this.rearWheel = readWheel;
	}

	/**
	 * @return the driving
	 */
	public boolean isDriving() {
		return driving;
	}

	/**
	 * @param driving the driving to set
	 */
	public void setDriving(boolean driving) {
		this.driving = driving;
	}

	/**
	 * @return the speed
	 */
	public double getSpeed() {
		return speed;
	}

	/**
	 * @param speed the speed to set
	 */
	public void setSpeed(double speed) {
		this.speed = speed;
	}
//try to add something

}
