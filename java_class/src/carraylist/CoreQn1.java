package carraylist;

public class CoreQn1 {

}
class Paitent
{
    int patientId;
    String patientName;
    int age;
    String disease;
    String roomNumber;

    public Paitent(int patientId,String patientName,int age,String disease,String roomNumber)
    {
        this.patientId=patientId;
        this.patientName=patientName;
        this.age=age;
        this.disease=disease;
        this.roomNumber=roomNumber;


    }

	@Override
	public String toString() {
		return "Paitent [patientId=" + patientId + ", patientName=" + patientName + ", age=" + age + ", disease="
				+ disease + ", roomNumber=" + roomNumber + "]";
	}


}
class Doctor
{
    int doctorId;
    String doctorName;
    String specialization;
    int maxPatients;
	@Override
	public String toString() {
		return "Doctor [doctorId=" + doctorId + ", doctorName=" + doctorName + ", specialization=" + specialization
				+ ", maxPatients=" + maxPatients + "]";
	}
	public Doctor(int doctorId, String doctorName, String specialization, int maxPatients) {
		super();
		this.doctorId = doctorId;
		this.doctorName = doctorName;
		this.specialization = specialization;
		this.maxPatients = maxPatients;
	}

    

}