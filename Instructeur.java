public class Instructeur {
    int instructorId;
    String name;
    String specialisation;
    public Cours coursassigne;

    public Instructeur(int instructorId, String nom, String specialisation) {
    this.instructorId=instructorId;
    this.name=name;
    this.specialisation=specialisation;
    }
    public void displayInfo(){
        System.out.println("le id de instructeur" +instructorId);
        System.out.println("le nom instructeur :" +name);
        System.out.println("specialisation" +specialisation);
    }
    public String getName(){
        return name;
    }
    public int getId() {
        return instructorId;
    }

    public void assignerCours(Cours c){
        this.coursassigne=c;
         System.out.println("Le cours " + c.getTitre() + " a été assigné à " +name);
     }

}
