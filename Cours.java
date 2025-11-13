import java.util.ArrayList;
import java.util.List;
public class Cours {
   int courseId;
   String titre;
   String description;
   int nbHeurs;
   public Instructeur instructeur;
   private List<Student> etudiantsInscrits = new ArrayList<>();
   public Cours( int courseId,String titre,String description,int nbHeurs){
       this.courseId=courseId;
       this.titre=titre;
       this.description=description;
       this.nbHeurs=nbHeurs;
    }
 public void displayInfo(){
       System.out.println("id de cours est" +courseId);
       System.out.println("le titre de cours" +titre);
       System.out.println("la description de cours" +description);
       System.out.println("le nombres d'heures de cours" +nbHeurs);

 }
    public int getCourseId() {
        return courseId;
    }

    public String getTitre() {
        return titre;
    }
    public void ajouterStudent(Student e) {
        if (!etudiantsInscrits.contains(e)) {
            etudiantsInscrits.add(e);
            System.out.println(e.getNom() + " a été ajouté au cours " + titre);
        } else {
            System.out.println(e.getNom() + " est déjà inscrit à " + titre);
        }
    }

    public List<Student> getEtudiantsInscrits() {
        return etudiantsInscrits;
    }
    public void assignerInstructeur(Instructeur i){
       this.instructeur=i;
       System.out.println("l'instructeur" + i.getName() + " est assigné a" +titre);
    }

}



