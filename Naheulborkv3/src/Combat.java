
import Cases.Cases;
import Cases.Monstres.Monstre;
import Cases.Bouclier;
import Cases.Arme;
import character.Character;




public class Combat {


    public static void interaction(Character character , Cases cases) {



        if (cases instanceof Bouclier){

            System.out.println(" tu viens de recuperer un bouclier");


            } else if (cases instanceof Arme) {

            System.out.println(" tu viens de recuperer une Arme");

        }

        else if (cases instanceof Monstre) {

            System.out.println(" Tu tombes sur un monstre ");


        }

        System.out.println(" Case vide ");
    }

    }









//    public static void combat(Character character, Monstre monstre) {
//
//       System.out.println("tu entre en combat contre "+ monstre.getNom()+" Il a " + monstre.getVie()+" et "+monstre.getAttaque());
//
//    }


//}
