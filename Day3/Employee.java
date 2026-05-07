package Day3;

class Employee {
private String name;
private int salary;
      public void setName(String name ) {
    	  this.name=name;
    	       }
      public void setSalary(int salary) {
    	  this.salary=salary;
      }
      public int getSalary() {
    	  return salary;
      }
      
	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Employee e = new Employee();
         e.setName("Ramu");
         e.setSalary(50000);
         System.out.println(e.getSalary());
	}

}
