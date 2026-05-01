package Entity;

public class Team    //Parent class(1) of a IPL v3 project
{

	private int id;

	private String teamName;

	private String teamCaptian;

	private int teamRank;

	private float NRR;
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTeamName() {
		return teamName;
	}

	public void setTeamName(String teamName) {
		this.teamName = teamName;
	}

	public String getTeamCaptian() {
		return teamCaptian;
	}

	public void setTeamCaptian(String teamCaptian) {
		this.teamCaptian = teamCaptian;
	}

	public int getTeamRank() {
		return teamRank;
	}

	public void setTeamRank(int teamRank) {
		this.teamRank = teamRank;
	}

	public float getNRR() {
		return NRR;
	}

	public void setNRR(float nRR) {
		NRR = nRR;
	}

	@Override
	public String toString() {
		return "Team [id=" + id + ", teamName=" + teamName + ", teamCaptian=" + teamCaptian + ", teamRank=" + teamRank
				+ ", NRR=" + NRR + "]";
	}
	
	

}
