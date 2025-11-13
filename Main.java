import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Student> students = new ArrayList<>();
        List<Instructeur> instructeurs = new ArrayList<>();
        List<Cours> coursList = new ArrayList<>();

        int choix;

        do {
            System.out.println(" Menu Gestion des Cours ");
            System.out.println("1. Ajouter un étudiant");
            System.out.println("2. Ajouter un instructeur");
            System.out.println("3. Ajouter un cours");
            System.out.println("4. Inscrire un étudiant à un cours");
            System.out.println("5. Assigner un instructeur à un cours");
            System.out.println("6. Afficher les détails d’un cours");
            System.out.println("7. Quitter");
            System.out.print("Choix : ");
            choix = scanner.nextInt();
            scanner.nextLine(); // pour consommer le retour à la ligne

            switch (choix) {
                case 1:
                    System.out.print("Entrez l’ID de l’étudiant : ");
                    int idE = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Entrez le nom de l’étudiant : ");
                    String nomE = scanner.nextLine();
                    System.out.print("Entrez l’email de l’étudiant : ");
                    String email = scanner.nextLine();
                    students.add(new Student(idE, nomE, email));
                    System.out.println("Étudiant ajouté avec succès !");
                    break;

                case 2:
                    System.out.print("Entrez l’ID de l’instructeur : ");
                    int idI = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Entrez le nom de l’instructeur : ");
                    String nomI = scanner.nextLine();
                    instructeurs.add(new Instructeur(idI, nomI));
                    System.out.println(" Instructeur ajouté avec succès !");
                    break;

                case 3:
                    System.out.print("Entrez l’ID du cours : ");
                    int idC = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Entrez le titre du cours : ");
                    String titre = scanner.nextLine();
                    System.out.print("Entrez la description du cours : ");
                    String desc = scanner.nextLine();
                    System.out.print("Entrez le nombre d’heures : ");
                    int heures = scanner.nextInt();
                    coursList.add(new Cours(idC, titre, desc, heures));
                    System.out.println("Cours ajouté avec succès !");
                    break;

                case 4:
                    System.out.print("Entrez l’ID de l’étudiant : ");
                    int idEtudiant = scanner.nextInt();
                    System.out.print("Entrez l’ID du cours : ");
                    int idCours = scanner.nextInt();

                    Student etudiant = null;
                    Cours cours = null;

                    for (Student s : students) {
                        if (s.getStudentId() == idEtudiant) {
                            etudiant = s;
                            break;
                        }
                    }

                    for (Cours c : coursList) {
                        if (c.getCourseId() == idCours) {
                            cours = c;
                            break;
                        }
                    }

                    if (etudiant != null && cours != null) {
                        etudiant.inscrire(cours);
                        System.out.println(" Étudiant inscrit avec succès !");
                    } else {
                        System.out.println("⚠ Étudiant ou cours introuvable !");
                    }
                    break;

                case 5:
                    System.out.print("Entrez l’ID de l’instructeur : ");
                    int idInst = scanner.nextInt();
                    System.out.print("Entrez l’ID du cours : ");
                    int idCrs = scanner.nextInt();

                    Instructeur inst = null;
                    Cours coursA = null;

                    for (Instructeur i : instructeurs) {
                        if (i.getId() == idInst) {
                            inst = i;
                            break;
                        }
                    }

                    for (Cours c : coursList) {
                        if (c.getCourseId() == idCrs) {
                            coursA = c;
                            break;
                        }
                    }

                    if (inst != null && coursA != null) {
                        coursA.assignerInstructeur(inst);
                    } else {
                        System.out.println("Instructeur ou cours introuvable !");
                    }
                    break;

                case 6:
                    System.out.print("Entrez l’ID du cours : ");
                    int idAfficher = scanner.nextInt();
                    Cours cSelect = null;
                    for (Cours c : coursList) {
                        if (c.getCourseId() == idAfficher) {
                            cSelect = c;
                            break;
                        }
                    }

                    if (cSelect != null) {
                        cSelect.displayInfo();
                        System.out.println("Étudiants inscrits :");
                        for (Student s : cSelect.getEtudiantsInscrits()) {
                            System.out.println(" - " + s.getNom());
                        }
                    } else {
                        System.out.println(" Cours introuvable !");
                    }
                    break;

                case 7:
                    System.out.println(" Au revoir !");
                    break;

                default:
                    System.out.println(" Choix invalide, réessayez !");
            }

            System.out.println();

        } while (choix != 7);
    }
}
