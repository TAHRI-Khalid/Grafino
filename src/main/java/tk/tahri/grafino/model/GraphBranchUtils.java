package tk.tahri.grafino.model;

import java.util.List;
import java.util.Set;

/**
 * Utilitaires d'analyse topologique de graphes SFC / Grafcet.
 */
public final class GraphBranchUtils {

    private GraphBranchUtils() {
    }

    /**
     * Vérifie s'il existe une affectation injective associant chaque élément de {@code elements}
     * à un ensemble distinct de {@code branchSets}.
     */
    public static <T> boolean canAssignDistinctBranches(List<T> elements, List<Set<T>> branchSets) {
        if (elements == null || branchSets == null || elements.size() > branchSets.size()) {
            return false;
        }
        return assignBranchesRecursive(elements, 0, branchSets, new boolean[branchSets.size()]);
    }

    /**
     * Vérifie s'il existe au moins deux éléments distincts dans {@code elements}
     * pouvant être assignés à deux ensembles distincts de {@code branchSets}.
     */
    public static <T> boolean hasPairInDistinctBranches(List<T> elements, List<Set<T>> branchSets) {
        if (elements == null || elements.size() < 2 || branchSets == null || branchSets.size() < 2) {
            return false;
        }
        for (int i = 0; i < elements.size(); i++) {
            T first = elements.get(i);
            for (int j = i + 1; j < elements.size(); j++) {
                T second = elements.get(j);
                if (first.equals(second)) {
                    continue;
                }
                if (canAssignDistinctBranches(List.of(first, second), branchSets)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static <T> boolean assignBranchesRecursive(
            List<T> elements,
            int idx,
            List<Set<T>> branchSets,
            boolean[] usedBranch
    ) {
        if (idx == elements.size()) {
            return true;
        }
        T elem = elements.get(idx);
        for (int b = 0; b < branchSets.size(); b++) {
            if (!usedBranch[b] && branchSets.get(b).contains(elem)) {
                usedBranch[b] = true;
                if (assignBranchesRecursive(elements, idx + 1, branchSets, usedBranch)) {
                    return true;
                }
                usedBranch[b] = false;
            }
        }
        return false;
    }
}
