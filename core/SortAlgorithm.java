package core;
/**
 * Interface commune à tous les algorithmes de tri.
 * Tous les tris sont in-place sauf indication contraire.
 */
public interface SortAlgorithm {

    /**
     * @return nom lisible de l'algorithme
     */
    String name();

    /**
     * Trie le tableau en place
     */
    void sort(int[] array);
}
