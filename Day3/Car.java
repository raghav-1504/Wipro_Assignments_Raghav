package Day3;

public class Car {
  private boolean engineStatus=false;
  private int speed;
  private int fuelLevel;
  public void startEngine() {
	  if(fuelLevel>0) {
		  engineStatus=true;
	  }}
	  public boolean getEngineStatus() {
		  return engineStatus;
		  
	  }
	  public void setSpeed(int speed) {
		  this.speed=speed;
	  }
	  public void setFuelLevel(int fuelLevel) {
		  this.fuelLevel=fuelLevel;
	  }
	  public int getSpeed() {
		  return speed;
	  }
	  public int getFuelLevel() {
		  return fuelLevel;
	  }
	  
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car c= new Car();
		c.setFuelLevel(10);
		c.startEngine();
		c.setSpeed(5);
		System.out.println(c.getEngineStatus());

	}

}
