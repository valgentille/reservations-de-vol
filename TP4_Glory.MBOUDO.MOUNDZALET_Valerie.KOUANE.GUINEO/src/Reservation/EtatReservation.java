package Reservation;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Date;

import GestionVol.Vol;
public enum EtatReservation {
    CONFIRMER, // confirmée 
    PAYER, //payée
    ANNULER, // annulée
    EN_ATTENTE
}
