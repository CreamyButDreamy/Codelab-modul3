public class Main {
    public static void main(String[] args) {
        Doctor doctor = new Doctor("Dr. Sarah Lee", 2001, 12000, "Cardiology");
        Patient patient = new Patient("Michael Brown", 555, doctor, "Heart Disease");
        Hospital hospital = new Hospital("RSU Muhammadiyah Malang", "Jl. Raya Tlogomas No. 45", patient);
        hospital.printHospitalDetails();
        System.out.println();
        doctor.applyBonus();
        doctor.printDetails();
    }
}
