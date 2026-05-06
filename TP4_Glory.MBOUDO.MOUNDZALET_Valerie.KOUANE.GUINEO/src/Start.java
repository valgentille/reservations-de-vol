import GestionVol.*;
import Reservation.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Start {

    public static void main(String[] args) {

        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy hh:mm");

        // Création des villes
        Ville paris = new Ville("Paris");
        Ville nice = new Ville("Nice");
        Ville bordeaux = new Ville("Bordeaux");
        Ville marrakech = new Ville("Marrakech");

        // Création des aéroports
        Aeroport ParisOrly = new Aeroport();
        Aeroport NiceCoteAzur = new Aeroport();
        Aeroport BordeauxAirport = new Aeroport();
        Aeroport MarrakechAirport = new Aeroport();

        ParisOrly.addville(paris);
        ParisOrly.addville(nice);

        // Création des compagnies
        Compagnie airFrance = new Compagnie();
        airFrance.setName("Air France");

        Compagnie easyJet = new Compagnie();
        easyJet.setName("EasyJet");

        // Création des vols
        Vol parisNiceVol = new Vol();
        parisNiceVol.setNumero("AF6226");
        try {
            parisNiceVol.setDateDepart(format.parse("08/05/2024 18:05"));
            parisNiceVol.setDateArrivee(format.parse("08/05/2024 19:30"));
        } catch (Exception e) {
            throw new RuntimeException("Date parsing error");
        }
        parisNiceVol.setDepart(ParisOrly);
        parisNiceVol.setArrivee(NiceCoteAzur);
        parisNiceVol.ouvrirReservation();

        Vol bordeauxMarrakechVol = new Vol();
        bordeauxMarrakechVol.setNumero("EJU1905");
        try {
            bordeauxMarrakechVol.setDateDepart(format.parse("28/05/2024 07:45"));
            bordeauxMarrakechVol.setDateArrivee(format.parse("28/05/2024 15:00"));
        } catch (Exception e) {
            throw new RuntimeException("Date parsing error");
        }
        bordeauxMarrakechVol.setDepart(BordeauxAirport);
        bordeauxMarrakechVol.setArrivee(MarrakechAirport);
        bordeauxMarrakechVol.ouvrirReservation();

        // Ajout des vols aux compagnies
        airFrance.addVol(parisNiceVol);
        easyJet.addVol(bordeauxMarrakechVol);

        // Interaction avec l'utilisateur
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenue sur notre système de réservation !");
        System.out.print("Veuillez entrer votre nom : ");
        String nomClient = scanner.nextLine();
        
        System.out.print("Veuillez entrer votre contact (email/phone) : ");
        String contactClient = scanner.nextLine();

        // Demander à l'utilisateur si le paiement a été effectué
        System.out.print("Confirmer le paiement : (1 = Oui, 2 = Non) : ");
        int paiementChoix = scanner.nextInt();
        scanner.nextLine();

        // Assigner l'état de paiement
        Payer payer = (paiementChoix == 1) ? Payer.PAYER : Payer.NONPAYER;

        // Liste vide de réservations (initialement)
        List<Reservation> reservations = new ArrayList<>();

        // Création du client avec le constructeur non par défaut
        Client client = new Client(nomClient, reservations, payer, contactClient); // Construction du client avec nom, liste, payer et contact

        Passager passager = new Passager(nomClient);

        System.out.println("Souhaitez-vous filtrer par compagnie ? (1 = Oui / 2 = Non) : ");
        int choix = scanner.nextInt();
        scanner.nextLine();

        if (choix == 1) {
            System.out.println("1 - Air France");
            System.out.println("2 - EasyJet");
            System.out.print("Choisissez une compagnie : ");
            int compagnieChoix = scanner.nextInt();
            scanner.nextLine();

            if (compagnieChoix == 1) {
                System.out.println("Vols Air France disponibles : ");
                for (Vol v : airFrance.getVols()) {
                    System.out.println(v.getNumero());
                }
            } else if (compagnieChoix == 2) {
                System.out.println("Vols EasyJet disponibles : ");
                for (Vol v : easyJet.getVols()) {
                    System.out.println(v.getNumero());
                }
            } else {
                System.out.println("Compagnie inconnue.");
            }
        } else {
            System.out.println("Tous les vols disponibles :");
            for (Vol v : airFrance.getVols()) {
                System.out.println(v.getNumero());
            }
            for (Vol v : easyJet.getVols()) {
                System.out.println(v.getNumero());
            }
        }

        String numeroVol = scanner.nextLine();

        Vol volSelectionne = null;
        for (Vol v : airFrance.getVols()) {
            if (v.getNumero().equals(numeroVol)) {
                volSelectionne = v;
            }
        }
        for (Vol v : easyJet.getVols()) {
            if (v.getNumero().equals(numeroVol)) {
                volSelectionne = v;
            }
        }

        if (volSelectionne != null) {
            Reservation reservation = new Reservation(client, 1, volSelectionne, passager);

            client.addReservation(reservation); // Ajout de la réservation à la liste du client

            System.out.println("Souhaitez-vous confirmer votre réservation ? (confirmer/annuler) : ");
            String decision = scanner.nextLine();
            if ("confirmer".equalsIgnoreCase(decision)) {
                reservation.confirmer();
                System.out.println("Réservation confirmée !");
                System.out.println("Nous sommes heureux de vous avoir parmi nous "+ client.getName()+"!!!");
                
            } else {
                reservation.annuler();
                System.out.println("Réservation annulée !");
            }
        } else {
            System.out.println("Numéro de vol invalide.");
        }

        scanner.close();
    }
}
