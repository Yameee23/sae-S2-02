package graphe.outils;

import graphe.modele.IGraphe;
import graphe.modele.IEntite;
import graphe.modele.NatureRelation;
import graphe.modele.RelationEntrante;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class AlgorithmesGraphe {
     /**
     * Retourne les entités qui dépendent directement de la cible
     * via une seule arête de dépendance statique.
     *
     * La relation CONTIENT n'est pas prise en compte.
     */
    public static Set<IEntite> dependantsDirects(IGraphe graphe, IEntite cible) {
        Set<IEntite> dependants = new HashSet<>();
        for(RelationEntrante r : graphe.relationsEntrantes(cible)) {
            if(r.nature().estDependanceStatique()){
                dependants.add(r.source());
            }

        }
        return dependants;
    }

    /**
     * Retourne les dépendants directs de la cible, puis remonte par contenance :
     * - à travers les types contenants éventuels ;
     * - jusqu'au premier paquetage rencontré, inclus ;
     * - sans jamais remonter au-delà de ce premier paquetage ;
     * - sans erreur si aucun paquetage englobant n'existe.
     */
    public static Set<IEntite> dependantsElargis(IGraphe graphe, IEntite cible) {
        Set<IEntite> direct = dependantsDirects(graphe, cible);
        Set<IEntite> resultat = new HashSet<>(direct);

        for (IEntite dep : direct) {
            IEntite courant = dep;

            while (true) {

                IEntite contenant = null;
                for (RelationEntrante r : graphe.relationsEntrantes(courant)) {
                    if (r.nature() == NatureRelation.CONTIENT) {
                        contenant = r.source();
                        break;
                    }
                }
                if (contenant == null) {
                    break;
                }
                resultat.add(contenant);


                if (!contenant.estType()) {
                    break;
                }
                courant = contenant;
            }
        }
        return resultat;
    }


}