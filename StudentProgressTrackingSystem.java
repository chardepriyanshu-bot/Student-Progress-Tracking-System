class StudentProgressTrackingSystem
{
	int studentId;
	String studentName;
	int totalMark;
	
	public void studentDetails(int studentId, String StudentName){
		this.studentId=studentId;
		this.studentName=StudentName;
	}
	
	public void addMark(int mark){
		if (this.totalMark==0)
		{
			this.totalMark=mark;
		}
		else{
			this.totalMark+=mark;
		}
		System.out.println("Mark has been added");
	}
	
	public void deductionMark(int mark){
		// Deduction marks due to re-evaluation
		this.totalMark=this.totalMark-mark;
		System.out.println("Mark has been deducted");
	}
	
		
	public static void main(String[] args){
		StudentPrgressTrackingSystem student =new StudentPrgressTrackingSystem();
		student.studentDetails(2,"Priyanshu Charde");
		student.addMark(90);
		student.addMark(90);
		student.deductionMark(30);
		System.out.println("Total marks : "+student.totalMark);
	}
}
