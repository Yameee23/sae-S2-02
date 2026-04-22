package graphe.impl;

import graphe.modele.*;

import java.util.*;
import java.util.Collections.*;


public class Graphe implements IGraphe {
    private final Map<IEntite, Set<RelationSortante>> listeAdjacence;

    public Graphe() {
        listeAdjacence = new HashMap<>();
    }
    @Override
    public boolean ajouterEntite(IEntite entite) {
        if (listeAdjacence.containsKey(entite)) {
            return false;

        }else {
           listeAdjacence.put(entite,new HashSet<>());
            return true;
        }
    }

    @Override
    public Set<IEntite> entites() {
        return Collections.unmodifiableSet(listeAdjacence.keySet());
    }

    @Override
    public boolean ajouterRelation(IEntite source, IEntite cible, NatureRelation nature) {
        ajouterEntite(source);
        ajouterEntite(cible);
        Set<RelationSortante> sortantes = listeAdjacence.get(source);
        return sortantes.add(new RelationSortante(cible,nature));
    }

    @Override
    public Set<RelationSortante> relationsSortantes(IEntite source) {
        return Collections.unmodifiableSet(listeAdjacence.getOrDefault( source,Set.of()));
    }

    @Override
    public Set<RelationEntrante> relationsEntrantes(IEntite cible) {
        Set<RelationEntrante> resultat = new HashSet<>();
        for(Map.Entry<IEntite, Set<RelationSortante>> entry : listeAdjacence.entrySet()) {
            for(RelationSortante sortante : entry.getValue()) {
                if (sortante.cible().equals(cible)) {
                    resultat.add(new RelationEntrante( entry.getKey() ,sortante.nature() ));
                }
            }
        }
        return Collections.unmodifiableSet(resultat);
    }
}
