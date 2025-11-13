import java.util.ArrayList;
import java.util.List;

public class Student {
    private int studentId;
    private String nom;
    private String email;
    private List<Cours> coursInscrits = new ArrayList<>();

    public Student(int studentId, String nom, String email) {
        this.studentId = studentId;
        this.nom = nom;
        this.email = email;
    }

    public void displayInfo() {
        System.out.println("ID de l'étudiant : " + studentId);
        System.out.println("Nom : " + nom);
        System.out.println("Email : " + email);
    }

    public int getStudentId() {
        return studentId;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public List<Cours> getCoursInscrits() {
        return coursInscrits;
    }

    public void inscrire(Cours c) {
        if (!coursInscrits.contains(c)) {
            coursInscrits.add(c);
            c.ajouterStudent(this);
            System.out.println("bien" + nom + " s'est inscrit au cours : " + c.getTitre());
        } else {
            System.out.println(" non" + nom + " est déjà inscrit au cours : " + c.getTitre());
        }
    }
}
