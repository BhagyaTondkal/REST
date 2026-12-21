package pojo_class;


public class POJO_class {
		private String projectName;
		private String createdBy;
		private int teamSize;
		private String status;
		
		//private POJO_class() {}	
		
		public POJO_class(String Projectname, String Createdby, String Status,  int Teamsize) {
			
			this.projectName = projectName;
			this.createdBy=createdBy;
			this.status=status;
			this.teamSize =teamSize;	
		}
		
		public String getProjectName() {
			return projectName;
		}

		public void setProjectName(String projectName) {
			this.projectName = projectName;
		}

		public String getCreatedBy() {
			return createdBy;
		}

		public void setCreatedBy(String createdBy) {
			this.createdBy = createdBy;
		}

		public int getTeamSize() {
			return teamSize;
		}

		public void setTeamSize(int teamSize) {
			this.teamSize = teamSize;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}		
	}
	