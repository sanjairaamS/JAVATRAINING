class Patient
{
    String name;
    int age;
    String disease;

    Patient(String n, int a, String d)
    {
        name = n;
        age = a;
        disease = d;
    }

    void displayPatient()
    {
        System.out.println("Patient Name: " + name);
        System.out.println("Patient Age: " + age);
        System.out.println("Disease: " + disease);
    }
}

class Doctor
{
    String name;
    String specialization;

    Doctor(String n, String s)
    {
        name = n;
        specialization = s;
    }

    void displayDoctor()
    {
        System.out.println("Doctor Name: " + name);
        System.out.println("Specialization: " + specialization);
    }
}

public class hospital
{
    public static void main(String[] args)
    {
        Patient p1 = new Patient("Sri", 20, "Fever");

        Doctor d1 = new Doctor("Raam", "Cardiologist");

        System.out.println("----- HOSPITAL MANAGEMENT -----");

        System.out.println("\nPatient Details");
        p1.displayPatient();

        System.out.println("\nDoctor Details");
        d1.displayDoctor();
    }
}
    