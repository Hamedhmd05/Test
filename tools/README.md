# Outils de verification et de mesure

Ce dossier n'entre pas dans le JAR du telephone : il ne sert qu'au bureau, avec un JDK (Java 8 ou plus).

## Lancer

Depuis la racine du depot :

    tools/run.sh check     # tests differentiels + jeu complet + MIDlet sans ecran
    tools/run.sh bench     # mesures -Xint (jeu complet 3 fois + boucles ARM/Thumb)
    tools/run.sh all

Si `java`/`javac` ne sont pas dans le PATH :

    JAVA=/chemin/jdk/bin/java JAVAC=/chemin/jdk/bin/javac tools/run.sh check

Budgets modifiables : `GAME_LIMIT=30000000` (blocs traduits) et `BENCH_LIMIT=20000000`
(instructions par boucle). La sortie est ecrite dans `tools/build/`.

## Contenu

- `stubs/` : petites classes MIDP, RMS et MMAPI pour compiler et lancer le MIDlet sur un JDK de bureau.
  `stubs/harness/Run.java` lance `SubwayMidlet` sans ecran et l'arrete au bout de N millisecondes.
- `ref/oldp/` : versions d'origine (commit 5bb9334) de `ArmInterpreter`, `ArmState` et `GuestMemory`,
  renommees en paquet `oldp` avec visibilite publique. Reference pour les tests differentiels.
- `ref/oldhle/Hle.java` : ancien `Hle` (boucle pixel par pixel), paquet `oldhle`.
- `test/fpmre/` :
  - `Diff.java` : instructions ARM et Thumb aleatoires, un pas sur l'ancien et sur le nouveau,
    comparaison des registres, du CPSR, des erreurs et de la memoire.
  - `MemDiff.java` : acces 8/16/32 bits alignes et non alignes, bords de page, `fill16`, `ldr`,
    `clear`, `copyIn`, memoire allouee (`usedKb`), comparaison octet par octet.
  - `Helpers.java` : `add`, `sub`, `logic` (utilises par les blocs traduits), cas aleatoires.
  - `HleDiff.java` : `Hle.blit` et `Hle.rect`, ancien contre nouveau, avec pixels transparents,
    recouvrement source/destination et pages non allouees.
  - `GameFix.java` : charge `code.bin`/`res.bin`, execute N blocs, affiche le rapport, une empreinte
    memoire et la duree. `prof` en second argument echantillonne les methodes.
  - `BenchFix.java` : boucles ARM et Thumb en memoire, ancien contre nouveau, pour le cout par instruction.

## Commandes utiles

    java -cp tools/build/classes fpmre.MemDiff 20000 7     # autre graine, plus d'essais
    java -Xint -cp tools/build/classes fpmre.GameFix 30000000 prof   # profil
    java -Xint -cp tools/build/classes fpmre.GameFix 150000000       # phase plus longue
