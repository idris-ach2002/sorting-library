# 📊 Analyse expérimentale des algorithmes de tri

Ce document présente une **étude expérimentale approfondie** des algorithmes de tri
implémentés dans cette bibliothèque Java.
L’objectif est de **confronter la complexité théorique** aux **performances réelles**
observées sur différentes tailles et distributions de données.

Toutes les expériences sont **reproductibles**, automatisées, et accompagnées
de **courbes générées automatiquement**.

---

## 🎯 Objectifs de l’étude

- Comparer les performances réelles des algorithmes de tri
- Vérifier empiriquement les complexités théoriques
- Mettre en évidence les limites de l’analyse asymptotique
- Étudier l’impact :
  - de la taille des données
  - de leur distribution
  - des constantes cachées
  - de la localité mémoire
- Séparer clairement les algorithmes :
  - **FAST** : complexité ≤ O(n log n)
  - **SLOW** : complexité O(n²)

---

## 🧪 Protocole expérimental

### Algorithmes testés

#### ⚡ Algorithmes FAST (≤ O(n log n))

| Algorithme | Complexité théorique |
|-----------|---------------------|
| QuickSort Hybrid | O(n log n) en moyenne |
| MergeSort | O(n log n) |
| HeapSort | O(n log n) |
| CountingSort (Adaptive) | O(n + k) |
| RadixSort (LSD) | O(d · n) |
| BucketSort | O(n) en moyenne |

#### 🐢 Algorithmes SLOW (O(n²))

| Algorithme | Complexité théorique |
|-----------|---------------------|
| InsertionSort | O(n²) |
| SelectionSort | O(n²) |
| BubbleSort (Optimized) | O(n²) |

---

### Types de données

Chaque algorithme est testé sur quatre distributions :

- **Random** : données aléatoires
- **Sorted** : tableau déjà trié
- **Reversed** : tableau trié en ordre inverse
- **NearlySorted** : tableau presque trié

---

### Tailles de données

- Algorithmes **SLOW** : jusqu’à `100 000` éléments
- Algorithmes **FAST** : jusqu’à `5 000 000` éléments

---

### Méthodologie

- Plusieurs répétitions par configuration
- Warm-up JVM pour limiter l’impact du JIT
- Mesure du temps moyen d’exécution
- Résultats exportés au format CSV
- Génération automatique des courbes

Pour relancer les expériences :

```bash
make benchmark
make plot
```

---

## 📊 Résultats expérimentaux

Toutes les courbes sont générées automatiquement et disponibles dans :

```
out/plots/
```

Chaque image est **affichée ci-dessous** et **cliquable** pour un accès direct.

---

## 🔬 Complexités théoriques (référence)

Courbe normalisée utilisée comme **repère visuel** pour comparer
les croissances asymptotiques.

👉 Référence qualitative, pas prédiction exacte.

[Voir l’image](out/plots/theoretical_complexities.png)

![Complexités théoriques](out/plots/theoretical_complexities.png)

---

## 🐢 Algorithmes SLOW – O(n²)

### Données triées (Sorted)
[Voir l’image](out/plots/sorting_Sorted_SLOW.png)  
![SLOW Sorted](out/plots/sorting_Sorted_SLOW.png)

### Données inversées (Reversed)
[Voir l’image](out/plots/sorting_Reversed_SLOW.png)  
![SLOW Reversed](out/plots/sorting_Reversed_SLOW.png)

### Données aléatoires (Random)
[Voir l’image](out/plots/sorting_Random_SLOW.png)  
![SLOW Random](out/plots/sorting_Random_SLOW.png)

### Données presque triées (NearlySorted)
[Voir l’image](out/plots/sorting_NearlySorted_SLOW.png)  
![SLOW NearlySorted](out/plots/sorting_NearlySorted_SLOW.png)

---

## ⚡ Algorithmes FAST – ≤ O(n log n)

### Données triées (Sorted)
[Voir l’image](out/plots/sorting_Sorted_FAST.png)  
![FAST Sorted](out/plots/sorting_Sorted_FAST.png)

### Données inversées (Reversed)
[Voir l’image](out/plots/sorting_Reversed_FAST.png)  
![FAST Reversed](out/plots/sorting_Reversed_FAST.png)

### Données aléatoires (Random)
[Voir l’image](out/plots/sorting_Random_FAST.png)  
![FAST Random](out/plots/sorting_Random_FAST.png)

### Données presque triées (NearlySorted)
[Voir l’image](out/plots/sorting_NearlySorted_FAST.png)  
![FAST NearlySorted](out/plots/sorting_NearlySorted_FAST.png)

---

## 🧠 Lecture et interprétation des courbes

### Observations globales

- Les algorithmes **O(n²)** deviennent rapidement impraticables
- Les algorithmes **O(n log n)** restent exploitables à grande échelle
- Les tris linéaires dominent lorsque leurs hypothèses sont respectées
- Les données NearlySorted favorisent fortement InsertionSort
- HeapSort est pénalisé par les accès mémoire non séquentiels

👉 **La complexité asymptotique seule ne suffit pas à prédire la performance réelle.**

---

## 🔍 Analyse algorithmique détaillée

---

## QuickSort Hybrid (Median of Three + InsertionSort)

### Définition
QuickSort Hybrid est une version avancée de l’algorithme QuickSort classique.
Il combine deux optimisations majeures : le **choix du pivot par médiane de trois**
et l’**hybridation avec InsertionSort** pour les petits sous-tableaux.
Cette approche réduit fortement la probabilité de partitions déséquilibrées,
améliore la localité mémoire et diminue le coût de la récursion.
C’est aujourd’hui l’une des variantes les plus utilisées en pratique.
Il reste toutefois un algorithme de tri par comparaison.

### Fonctionnement
1. Sélection du pivot comme médiane du premier, du milieu et du dernier élément.
2. Partitionnement du tableau autour du pivot.
3. Appels récursifs sur les sous-tableaux gauche et droit.
4. Lorsque la taille devient inférieure à un seuil, bascule vers InsertionSort.
5. Fin lorsque tous les sous-tableaux sont triés.

### Exemple
```
[8, 3, 5, 2, 9]
→ pivot = médiane(8,5,9) = 8
→ [3,5,2 | 8 | 9]
→ InsertionSort sur [3,5,2]
→ [2,3,5,8,9]
```

### Pire cas défavorable
- Cas : partitions très déséquilibrées à chaque appel.
- Exemple : tableau déjà trié ou presque trié **sans** médiane de trois.
- Conséquence : profondeur récursive O(n).
- Complexité : O(n²) (rare avec hybridation).

### Complexité
| Cas | Temps |
|---|---|
| Meilleur | O(n log n) |
| Moyen | O(n log n) |
| Pire | O(n²) |

Mémoire : O(log n)

---

## MergeSort

### Définition
MergeSort est un algorithme de tri par **division et conquête**.
Il découpe récursivement le tableau en deux parties,
trie chaque sous-partie indépendamment, puis les fusionne.
Sa principale caractéristique est sa **stabilité** et sa
complexité garantie, indépendamment des données d’entrée.
Il est très utilisé lorsque la prévisibilité est prioritaire.

### Fonctionnement
1. Division du tableau en deux moitiés.
2. Tri récursif de chaque moitié.
3. Fusion des deux tableaux triés.
4. Répétition jusqu’à obtenir un tableau unique trié.

### Exemple
```
[7,2,6,3]
→ [7,2] [6,3]
→ [2,7] [3,6]
→ [2,3,6,7]
```

### Pire cas défavorable
- Cas : identique au meilleur et au moyen.
- Cause : aucun (structure indépendante des données).
- Inconvénient : consommation mémoire importante.

### Complexité
| Cas | Temps |
|---|---|
| Tous | O(n log n) |

Mémoire : O(n)

---

## HeapSort

### Définition
HeapSort repose sur l’utilisation d’un **tas binaire** (heap).
Il transforme le tableau en tas maximum, puis extrait
itérativement l’élément maximum pour le placer à sa position finale.
Il garantit une complexité O(n log n) en toutes circonstances.
Cependant, ses accès mémoire non séquentiels le pénalisent en pratique.

### Fonctionnement
1. Construction d’un tas maximum.
2. Échange de la racine avec le dernier élément.
3. Réduction de la taille du tas.
4. Restauration de la propriété du tas.
5. Répétition jusqu’à tri complet.

### Exemple
```
[4,10,3,5]
→ tas max : [10,5,3,4]
→ extraction → [5,4,3,10]
```

### Pire cas défavorable
- Cas : tous les cas sont équivalents.
- Cause : structure du tas indépendante des données.
- Impact : performances constantes mais jamais optimales.

### Complexité
| Cas | Temps |
|---|---|
| Tous | O(n log n) |

Mémoire : O(1)

---

## CountingSort (Adaptatif)

### Définition
CountingSort est un algorithme de tri **linéaire** basé sur le comptage
des occurrences de chaque valeur.
Il ne repose pas sur des comparaisons mais sur l’indexation directe.
Dans sa version adaptative, l’algorithme refuse de s’exécuter
si la plage de valeurs est trop large.
Il est extrêmement rapide lorsque ses hypothèses sont respectées.

### Fonctionnement
1. Recherche des valeurs min et max.
2. Création d’un tableau de comptage.
3. Comptage des occurrences.
4. Reconstruction du tableau trié.

### Exemple
```
[3,1,2,3]
→ count[1]=1, count[2]=1, count[3]=2
→ [1,2,3,3]
```

### Pire cas défavorable
- Cas : plage de valeurs très grande.
- Exemple : valeurs jusqu’à 10⁹ pour n petit.
- Impact : mémoire et temps explosifs.
- Solution : rejet adaptatif.

### Complexité
| Cas | Temps |
|---|---|
| Tous | O(n + k) |

Mémoire : O(n + k)

---

## RadixSort (LSD)

### Définition
RadixSort trie les nombres **chiffre par chiffre**,
du moins significatif au plus significatif.
Il utilise un tri stable (souvent CountingSort) à chaque passe.
Il est très performant pour les entiers de taille bornée.
Sa performance dépend directement du nombre de chiffres.

### Fonctionnement
1. Tri selon le chiffre des unités.
2. Puis dizaines, centaines, etc.
3. Répétition jusqu’au chiffre le plus significatif.

### Exemple
```
[170,45,75]
→ unités → [170,75,45]
→ dizaines → [45,170,75]
```

### Pire cas défavorable
- Cas : nombres très longs.
- Exemple : grands entiers arbitraires.
- Impact : augmentation du nombre de passes.

### Complexité
| Cas | Temps |
|---|---|
| Tous | O(d · n) |

Mémoire : O(n)

---

## BucketSort

### Définition
BucketSort répartit les éléments dans plusieurs **seaux (buckets)**,
puis trie chaque seau indépendamment.
Il suppose une distribution uniforme des données.
Lorsqu’elle est respectée, l’algorithme devient quasi-linéaire.
Sinon, il peut dégénérer fortement.

### Fonctionnement
1. Distribution des éléments dans les buckets.
2. Tri interne de chaque bucket.
3. Concaténation des buckets.

### Exemple
```
[0.42,0.32,0.23]
→ [[0.23],[0.32],[0.42]]
```

### Pire cas défavorable
- Cas : toutes les valeurs dans un seul bucket.
- Impact : tri interne O(n²).
- Cause : mauvaise distribution.

### Complexité
| Cas | Temps |
|---|---|
| Moyen | O(n) |
| Pire | O(n²) |

---

## 🐢 Algorithmes quadratiques (O(n²))

### InsertionSort
- Définition : insertion progressive des éléments.
- Pire cas : tableau inversé.
- Complexité : O(n²), meilleur cas O(n).

### SelectionSort
- Définition : sélection répétée du minimum.
- Pire cas : tous les cas.
- Complexité : toujours O(n²).

### BubbleSort (Optimized)
- Définition : échanges successifs d’éléments adjacents.
- Pire cas : tableau inversé.
- Complexité : O(n²).

---


## 🧠 Discussion générale

Cette étude montre que :

- La complexité asymptotique est une **approximation**
- Les constantes cachées sont déterminantes
- La mémoire et la localité cache jouent un rôle majeur
- Les benchmarks sont indispensables pour un choix réel

---

## Conclusion

Cette étude expérimentale met en évidence :

- les limites de l’analyse purement théorique
- l’importance des tests empiriques
- la nécessité d’adapter le choix de l’algorithme au contexte réel
