package corbaClient;

import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import corbaBanque.IBanqueRemote;
import corbaBanque.IBanqueRemoteHelper;
import corbaBanque.Compte;

public class BanqueClient {

    public static void main(String[] args) {

        try {
            // a) Initialiser l’ORB et récupérer l’annuaire (Naming Service)
            ORB orb = ORB.init(args, null);

            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt namingContext = NamingContextExtHelper.narrow(objRef);

            // b) Récupérer la référence de l'objet distant via son nom
            String nomObjet = "BanqueService";
            IBanqueRemote banque = IBanqueRemoteHelper.narrow(namingContext.resolve_str(nomObjet));

            System.out.println("Client connecté au service : " + nomObjet);

            // c) Appels distants (tests)

            // Création de deux comptes
            Compte c1 = new Compte(0, 1000);
            banque.creerCompte(c1);

            Compte c2 = new Compte(0, 250);
            banque.creerCompte(c2);

            // Versement
            banque.verser(300, c1.code);

            // Retrait
            banque.retirer(100, c2.code);

            // Consultation
            Compte compte = banque.getCompte(c1.code);
            System.out.println("Solde du compte " + compte.code + " = " + compte.solde);

            // Afficher tous les comptes
            System.out.println("\nListe des comptes :");
            for (Compte c : banque.getComptes()) {
                System.out.println("Compte " + c.code + " | Solde = " + c.solde);
            }

            // Conversion
            double usd = banque.conversion(100);
            System.out.println("\n100 EUR = " + usd + " USD");

        } catch (Exception e) {
            System.err.println("Erreur client : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
