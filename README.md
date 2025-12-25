# CumulusCDA - Projet Robi

Ce dépôt contient le projet de développement réalisé dans le cadre de la formation "Licence Concepteur et développeur d'application". Il s'agit d'une application Java modulaire mettant en œuvre un moteur graphique 2D et un interpréteur de commandes.

## 👥 Auteurs

* **Theo Le Visage**
* **Quentin Theet**
* **Alexandre Coute**
* **Raphael Le Corre**

## 📂 Structure du Projet

Le projet est divisé en trois modules Eclipse distincts :

* **`2DGraphicCore`** : Le moteur graphique de base, gérant l'affichage des éléments 2D (sprites, formes).
* **`SParser`** : Un analyseur syntaxique (parser) permettant d'interpréter le langage de commande du projet.
* **`Robi`** : L'application principale utilisant les deux bibliothèques précédentes. Elle contient plusieurs exercices progressifs (`exercice 1` à `5`) simulant probablement les déplacements et actions d'un robot ou d'une entité graphique.

## 🛠️ Installation et Configuration

Ce projet est configuré pour **Eclipse**.

1. Clonez ce dépôt sur votre machine :
   ```bash
   git clone [https://gitlab-depinfo-2023.univ-brest.fr/e22306275/cumuluscda.git](https://gitlab-depinfo-2023.univ-brest.fr/e22306275/cumuluscda.git)
   ```

2. Importez le projet dans Eclipse :
   ```bash
   File -> Import -> Existing Projects into Workspace
   ```

3. Configurez les modules :
   ```bash
   Right-click on each module -> Configure -> Convert to Module
   ```

4. Ajoutez les dépendances :
   ```bash
   Right-click on each module -> Configure -> Add Dependencies
   ```

5. Lancez l'application :
   ```bash
   Right-click on the main class -> Run As -> Java Application
   ```