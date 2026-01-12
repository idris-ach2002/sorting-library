# Sorting Library — Java

Cette bibliothèque fournit une **implémentation modulaire, extensible et pédagogique**
des principaux **algorithmes de tri**, accompagnée d’un **système complet de benchmarks
et d’expérimentation reproductible**.

La bibliothèque est conçue pour être :
- **utilisable directement via un JAR**
- **indépendante du code source** pour les clients
- **exploitable en contexte académique et pédagogique**

---

## 🎯 Objectifs de la bibliothèque

- Fournir une **API simple et uniforme** pour utiliser différents algorithmes de tri
- Permettre de **changer d’algorithme sans modifier le code client**
- Comparer les performances réelles des tris en pratique
- Illustrer les **limites de la complexité asymptotique**
- Proposer un projet **reproductible, documenté et diffusable**

---

## 👥 Public cible

- Étudiants en informatique (**L2 / L3 / M1**)
- Enseignants en algorithmique et structures de données
- Développeurs souhaitant comparer différentes stratégies de tri
- Toute personne intéressée par le lien **théorie ↔ pratique**

---

## 📦 Contenu du projet

```
sorting-library/
├── algorithms/        # Implémentations des algorithmes de tri
├── core/              # Interface commune (SortAlgorithm)
├── util/              # Génération de données et timing
├── benchmark/         # Lancement des benchmarks
├── experimentation/  # Génération des courbes (JFreeChart)
├── out/               # Résultats CSV et graphiques
├── lib/               # Dépendances externes
├── README.md
├── README_EXPERIMENTATION.md
```

---

## 🧩 Algorithmes disponibles

### ⚡ Tris FAST (≤ O(n log n))
- QuickSort Hybrid (Median of Three + Insertion)
- MergeSort
- HeapSort
- CountingSort (adaptatif)
- RadixSort (LSD)
- BucketSort

### 🐢 Tris SLOW (O(n²))
- InsertionSort
- SelectionSort
- BubbleSort (optimisé)

📘 L’analyse algorithmique détaillée, les courbes et l’interprétation
des résultats sont disponibles dans :

👉 **README_EXPERIMENTATION.md**

---

## 🧠 API — Utilisation de la bibliothèque

### Interface commune

Tous les algorithmes implémentent l’interface suivante :

```java
public interface SortAlgorithm {
    String name();
    void sort(int[] array);
}
```

---

### Exemple minimal d’utilisation

```java
import algorithms.QuickSortHybrid;
import core.SortAlgorithm;

public class Example {
    public static void main(String[] args) {

        int[] array = {5, 2, 9, 1, 3};

        SortAlgorithm algo = new QuickSortHybrid();
        algo.sort(array);

        for (int x : array) {
            System.out.print(x + " ");
        }
    }
}
```

Sortie :
```
1 2 3 5 9
```


#  Classes disponibles dans la Sorting Library

Ce document liste **toutes les classes utilisables par un client**
via le fichier **`sorting-library.jar`**, avec leur rôle et des exemples d’import.

---

## 🧩 Package `core` — Interface principale

### `core.SortAlgorithm`

Interface commune implémentée par **tous les algorithmes de tri**.

```java
import core.SortAlgorithm;
```

Méthodes :
- `String name()` : nom de l’algorithme
- `void sort(int[] array)` : tri en place du tableau

👉 Permet de changer d’algorithme **sans modifier le code client**.

---

## ⚡ Package `algorithms` — Algorithmes de tri

### Algorithmes FAST (≤ O(n log n))

```java
import algorithms.QuickSortHybrid;
import algorithms.MergeSort;
import algorithms.HeapSort;
import algorithms.CountingSort;
import algorithms.RadixSort;
import algorithms.BucketSort;
```

| Classe | Description |
|------|------------|
| `QuickSortHybrid` | QuickSort optimisé (médiane de trois + InsertionSort) |
| `MergeSort` | Tri par fusion stable |
| `HeapSort` | Tri basé sur un tas binaire |
| `CountingSort` | Tri linéaire adaptatif pour entiers |
| `RadixSort` | Tri par chiffres (LSD) |
| `BucketSort` | Tri par seaux (distribution uniforme) |

Exemple :
```java
SortAlgorithm algo = new MergeSort();
algo.sort(array);
```

---

### Algorithmes SLOW (O(n²))

```java
import algorithms.InsertionSort;
import algorithms.SelectionSort;
import algorithms.BubbleSortOptimized;
```

| Classe | Description |
|------|------------|
| `InsertionSort` | Très efficace sur tableaux presque triés |
| `SelectionSort` | Toujours O(n²), pédagogique |
| `BubbleSortOptimized` | Version optimisée de BubbleSort |

---

## 🛠️ Package `util` — Outils utilitaires (optionnels)

Ces classes sont utiles pour **tests, TP et expérimentations**.

### `util.ArrayGenerator`

Génère des tableaux selon différentes distributions.

```java
import util.ArrayGenerator;
```

Exemples :
```java
int[] random = ArrayGenerator.randomArray(10_000, 100_000);
int[] sorted = ArrayGenerator.sortedArray(10_000);
int[] reversed = ArrayGenerator.reversedArray(10_000);
int[] nearly = ArrayGenerator.nearlySortedArray(10_000);
```

---

### `util.Timer`

Mesure simple du temps d’exécution.

```java
import util.Timer;
```

Exemple :
```java
Timer.start();
algo.sort(array);
long elapsed = Timer.stop();
```

---

## 🧪 Package `benchmark` — Benchmarks (avancé)

Classes utilisées pour reproduire les expérimentations.

```java
import benchmark.BenchmarkRunner;
import benchmark.BenchmarkConfig;
import benchmark.BenchmarkResult;
```

| Classe | Rôle |
|------|-----|
| `BenchmarkConfig` | Paramètres des expériences |
| `BenchmarkRunner` | Lance les benchmarks |
| `BenchmarkResult` | Résultats d’exécution |

⚠️ Non nécessaires pour un usage classique via le JAR.

---

## 📈 Package `experimentation` — Visualisation (avancé)

### `experimentation.PlotSortingCurves`

Génère automatiquement les courbes de performance
à partir des résultats CSV.

```java
import experimentation.PlotSortingCurves;
```

⚠️ Utilisé uniquement pour l’analyse expérimentale.



---

## 📦 Distribution de la bibliothèque (JAR)

La bibliothèque est distribuée sous forme d’un **fichier JAR unique**.
Les utilisateurs **n’ont pas besoin du code source** pour l’utiliser.

---

## 👤 Génération du JAR (mainteneur du projet)

### Compilation

```bash
make
```

### Création du JAR

```bash
jar cf sorting-library.jar -C bin .
```

---

## 👥 Utilisation du JAR (clients)

### Ligne de commande

```bash
javac -cp sorting-library.jar MyProgram.java
java  -cp .:sorting-library.jar MyProgram
```

⚠️ Sous Windows, remplacer `:` par `;`.

---

## 🧪 Reproduire les expérimentations (optionnel)

```bash
make benchmark
make plot
```

---

## 🔧 Dépendances

- Java ≥ 11
- JFreeChart

---
