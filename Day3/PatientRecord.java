package Day3;

class Patient {
          private String name;
          private String healthIssue;
          public void setName(String name) {
        	  this.name=name;
          }
          public void setHealthIssue(String issue) {
        	  this.healthIssue=issue;
          }
          public String getName() {
        	  return name;
        	  
          }
          public String getHealthIssue() {
        	  return healthIssue;
          }}
          public class PatientRecord {

          public static void main(String[] args) {
		// TODO Auto-generated method stub
Patient p =new Patient();
p.setName("John");
p.setHealthIssue("Cancer");
System.out.println(p.getName());
System.out.println(p.getHealthIssue());
	}

}
