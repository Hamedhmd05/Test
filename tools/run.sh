#!/bin/sh
# Verifications et mesures du projet, a lancer depuis n'importe quel dossier.
#   tools/run.sh check        tests differentiels + partie de jeu (defaut)
#   tools/run.sh bench        mesures -Xint (jeu complet et boucles ARM/Thumb)
#   tools/run.sh all          les deux
# Variables : JAVA, JAVAC (par defaut java, javac du PATH ; ex. JAVA_HOME=/chemin/jdk17).
# Options supplémentaires possibles via BENCH_LIMIT / GAME_LIMIT.
set -e
ROOT=$(cd "$(dirname "$0")/.." && pwd)
OUT="$ROOT/tools/build"
CP="$OUT/classes"
JAVA="${JAVA:-java}"
JAVAC="${JAVAC:-javac}"
MODE="${1:-check}"
GAME_LIMIT="${GAME_LIMIT:-30000000}"
BENCH_LIMIT="${BENCH_LIMIT:-20000000}"

rm -rf "$OUT"
mkdir -p "$CP"
cp "$ROOT/code.bin" "$ROOT/res.bin" "$CP/"

echo "== compilation (stubs + references + harnais + src/fpmre) =="
find "$ROOT/tools/stubs" "$ROOT/tools/ref" "$ROOT/tools/test" "$ROOT/src/fpmre" -name '*.java' > "$OUT/sources.txt"
"$JAVAC" -nowarn -encoding UTF-8 -d "$CP" @"$OUT/sources.txt"

cd "$ROOT"
if [ "$MODE" = "check" ] || [ "$MODE" = "all" ]; then
  echo "== MemDiff : memoire, ancienne contre nouvelle =="
  "$JAVA" -cp "$CP" fpmre.MemDiff 3000 1
  echo "== Diff : interpreteur ARM/Thumb, ancien contre nouveau =="
  "$JAVA" -cp "$CP" fpmre.Diff 100000 1
  "$JAVA" -cp "$CP" fpmre.Diff 100000 2
  "$JAVA" -cp "$CP" fpmre.Diff 100000 3
  echo "== Helpers : add/sub/logic des blocs traduits =="
  "$JAVA" -cp "$CP" fpmre.Helpers
  echo "== HleDiff : Hle.blit/rect, ancien contre nouveau =="
  "$JAVA" -cp "$CP" fpmre.HleDiff 3000 1
  echo "== Jeu complet (budget fixe, -Xint) =="
  "$JAVA" -Xint -cp "$CP" fpmre.GameFix "$GAME_LIMIT"
  echo "== MIDlet sans ecran (4 s, -Xint) =="
  "$JAVA" -Xint -cp "$CP" harness.Run 4000 | grep -v '^\[FORM\] Terminé$' || true
fi
if [ "$MODE" = "bench" ] || [ "$MODE" = "all" ]; then
  echo "== Mesure jeu complet, -Xint (3 executions) =="
  for i in 1 2 3; do "$JAVA" -Xint -cp "$CP" fpmre.GameFix "$GAME_LIMIT" | grep HASH; done
  echo "== Boucles ARM/Thumb, -Xint (20 M d'instructions) =="
  "$JAVA" -Xint -cp "$CP" fpmre.BenchFix "$BENCH_LIMIT" 1
fi
echo "== termine =="
