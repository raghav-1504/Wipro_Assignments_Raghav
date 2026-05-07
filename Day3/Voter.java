package Day3;

public class Voter {
 private int voterID;
 private boolean hasVoted;
 public void setVoterId(int voterId) {
	 this.voterID=voterId;
	 
 }
 public void setHasVoted(boolean hasVoted) {
	 this.hasVoted=hasVoted;
 }
 public int getVoterId() {
	 return voterID;
 }
 public boolean getHasVoted() {
	 return hasVoted;
 }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Voter v= new Voter();
v.setVoterId(101);
v.setHasVoted(false);
System.out.println(v.getVoterId());
	}

}
