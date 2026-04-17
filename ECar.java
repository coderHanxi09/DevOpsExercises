package assignment7_2;

public class ECar extends Vehicle {
	public ECar(String name, int numberOfTire, double pressure, double fuelLevel, double powerOfEngine,
			double maxEnergy) {
		super(name, numberOfTire, pressure, new EEngine(fuelLevel, powerOfEngine, maxEnergy));

	}

	@Override
	public String bordComputer() {
		return "\n" + this.name + this.status + this.typeEngine.getHorsePower() + " hp" + "\n"
				+ "with charging status at " + this.typeEngine.getFuelLevel() + " percent" + "\n" + "with "
				+ this.numberOfTires + " tires" + "\n" + "with pressure at " + this.typeTire.getPressure() + " bar";

	}
}
