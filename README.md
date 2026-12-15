# Knight's Tour

A Java console program by Ryan Glen Schouweiler (CSNE Intro to Computer Science II, March 2022). It places a knight on an 8×8 chessboard and tries to walk as far as it can without landing on a square it has already numbered. Five menu choices run four strategies: a fixed move order, an accessibility heuristic, the same heuristic split into helpers, and a random walk.

## The problem

A knight moves in an L: two squares in one direction and one square perpendicular. A knight's tour is a sequence of those moves that visits every square on the board once. This program runs on an 8×8 board and reports how many moves one attempt managed. A full covering would touch all 64 squares. These strategies keep a single path; once a step has no accepted move, later steps add nothing, so a run often numbers only part of the board.

## Approach

Every version keeps one current square, picks a next move, and writes a number on the square it lands on. It does not undo that move and try a different one. `getCount()` returns how many of those moves succeeded.

All four classes use the same offset tables. Column change is `horizontal` and row change is `vertical`:

| Index | Column | Row | On a chessboard |
|------:|-------:|----:|-----------------|
| 0 | +2 | −1 | knight move |
| 1 | +1 | −2 | knight move |
| 2 | −1 | −2 | knight move |
| 3 | −2 | −2 | two squares diagonally, not a knight move |
| 4 | −2 | +1 | knight move |
| 5 | −1 | +2 | knight move |
| 6 | +1 | +2 | knight move |
| 7 | +2 | +1 | knight move |

The knight move (−2, −1) is not in the table. Index 3 is still used when that destination is on the board and still numbered 0.

A move is accepted when the destination row and column are in `0..7` and that cell is still 0. The cell the knight starts on is left at 0. Numbering starts at 1 on the first square it moves to. A printed `0` is either the start or a square the path never numbered. A later move may land on the start, because that cell is still 0.

Random starts use `(int) (Math.random() * 7)`, which is `0` through `6`. Row 7 and column 7 are never chosen as a start.

### 1 — first offset that fits (`KnightsTour1`)

The start row and column are chosen at random in the constructor. For each of up to 64 steps, the code tries offsets in index order and takes the first one `checkMove` accepts. It then prints `this square holds: N`, stores `N` on the new square, and starts the next step again at index 0.

After it evaluates index 7 it sets the move to “not allowed” and stops scanning, so index 7 is never the move that is taken. If indexes 0–6 all fail, the step is skipped even when index 7 would have landed on an empty square. When a step finds no accepted move, the loop still runs out the remaining iterations and just does not move.

The menu runs this once, then prints the move count and the board.

### 2 — lowest accessibility (`KnightsTour2`)

This is Warnsdorff's rule with a fixed table. Each step marks every offset that `checkMove` accepts, then chooses the accepted move whose destination has the smallest value in `accessibility`. That table is the number of knight exits from each square on an empty board (corners are 2, the center squares are 8). It is never reduced as squares get visited, and it does not match the program's offset table, because index 3 is not a knight move and (−2, −1) is missing.

Ties keep the lower index. When no offset is legal, later iterations add nothing; the method still walks all 64 loop passes and returns the number of moves it wrote. The menu builds 1,000 tours from random starts and prints each move count, without the boards.

### 3 — same heuristic, split into methods (`KnightsTour3`)

Same walk as version 2: find the legal offsets, pick the lowest accessibility, write the step number, repeat. The logic is split across `checkPossibleMoves`, `makeMove`, `bestMove`, and `compareMoves`.

On an equal accessibility score, `bestMove` calls `compareMoves`. That method reads the same two accessibility entries again. Because those scores are already equal, `compareMoves` returns 1 and the earlier index stays selected. The tie branch does not change the move. For a given start, version 3 follows the same rule as version 2. The menu again runs 1,000 random starts and prints only the counts.

### 4 and 5 — random walks (`KnightsTourBrute`)

`getCount()` replaces the constructor's start with a new random row and column in `0..6`. Each of up to 65 steps draws an offset index with `(int) (Math.random() * 7)`, so the draw is `0` through `6` and index 7 is never selected. It draws up to 16 times. The first draw that `checkMove` accepts is taken. If all 16 draws fail, that step does not move, and a later step may still try again. This is random sampling, not an exhaustive try of every legal move.

- **Menu 4** runs 1,000 walks. For each one it prints `test #<k> reached <count>` when the count is 63 or less. If a count is greater than 63 it prints that board and stops the batch.
- **Menu 5** keeps creating walks until a count equals 64. A smaller count is printed as `recieved answer: <count>` (that spelling is what the program prints). On a count above 63 it prints `final answer: <count>` and the board.

## Code organization

Sources are in `project4/`. The declared package is `edu.snu.csne.csne2543.project4`. `javac -d` writes the `.class` files under that directory tree, which is where `java` looks them up.

| File | Role |
|------|------|
| `project4/mainMethod.java` | Reads one menu integer and runs the choice. This is the only `main`. |
| `project4/KnightsTour1.java` | One tour that takes the first accepted offset. Package-private class. |
| `project4/KnightsTour2.java` | Accessibility heuristic. Public class. |
| `project4/KnightsTour3.java` | Same heuristic, factored into helpers. Public class. |
| `project4/KnightsTourBrute.java` | Random walk used by menu choices 4 and 5. Public class. |

`KnightsTour1` has no `public` modifier. The driver can still construct it, because both classes are in the same package. Each tour class owns an `int[8][8]` board, the current row and column, the offset tables, `getCount()`, and `printBoard()`. Versions 2 and 3 also own the accessibility table and `bestMove`. The driver is the only class that reads from `System.in`.

`printBoard` prints eight lines. Each cell is `[value]` with no spaces. The first line is row 0.

## Compile and run

Tested with OpenJDK 21 (`javac` and `java` on `PATH`). From the repository root:

```bash
javac -d out project4/*.java
java -cp out edu.snu.csne.csne2543.project4.mainMethod
```

`javac -d out` writes `out/edu/snu/csne/csne2543/project4/*.class`. The JVM loads `mainMethod` from that classpath. The class name starts with a lowercase `m`.

The program then prints the menu and waits for an integer:

- `1` — one first-offset tour, the count, and the board
- `2` — 1,000 accessibility tours, counts only
- `3` — 1,000 tours of the factored heuristic, counts only
- `4` — 1,000 random walks, one status line each
- `5` — random walks until a count of 64

Any other integer prints `invalid number, exiting program` and returns. A pipe works the same way:

```bash
echo 1 | java -cp out edu.snu.csne.csne2543.project4.mainMethod
```

Compiling inside `project4/` and running `java mainMethod` from that directory fails. The class file's package name does not match a default-package class sitting in that folder. Use the two commands above.

`out/` and `*.class` are listed in `.gitignore`.

## Example

Choice `1` from one run (the start is random, so another run prints a different path). The last number before the grid is the move count, 26 here:

```text
enter a number between 1 & 4 to choose which version of the tour you want to run:
1 is the first knight's tour
2 is the second knight's tour
3 is the third knight's tour
4 is the brute force tour ran 1000 times, might take a while
5 is the brute force tour ran until it covers the whole board
this square holds: 1
this square holds: 2
this square holds: 3
this square holds: 4
this square holds: 5
this square holds: 6
this square holds: 7
this square holds: 8
this square holds: 9
this square holds: 10
this square holds: 11
this square holds: 12
this square holds: 13
this square holds: 14
this square holds: 15
this square holds: 16
this square holds: 17
this square holds: 18
this square holds: 19
this square holds: 20
this square holds: 21
this square holds: 22
this square holds: 23
this square holds: 24
this square holds: 25
this square holds: 26
26
[0][26][16][6][23][13][3][21]
[17][7][24][14][4][20][0][1]
[25][15][5][19][0][2][22][12]
[8][18][0][0][0][11][0][0]
[0][0][0][10][0][0][0][0]
[0][9][0][0][0][0][0][0]
[0][0][0][0][0][0][0][0]
[0][0][0][0][0][0][0][0]
```

Choice `2` prints the same menu and then 1,000 integers. A sample run began `21`, `19`, `26`, `28`. Choice `3` has the same shape.

Choice `4` prints one line per walk. A sample run began:

```text
test #0 reached 14
test #1 reached 18
test #2 reached 23
```

That run finished all 1,000 walks (counts from 2 to 51) and did not print a board.

## Limitations

- The walks do not cover the board reliably. In one sample of 1,000 runs, version 2's counts ranged from 9 to 61 (average about 29) and version 3's from 9 to 61 (average about 28). None reached 63. The random batch's highest count was 51.
- Menu 5 stops only on a count of 64. A few seconds of that loop, on the order of 150,000 trials, peaked at 59 and did not stop. Ending it takes an interrupt.
- The start cell is unnumbered, so the printed path does not show where the knight began, and the success tests (`> 63` and `== 64`) are counts of accepted moves rather than a check that squares 1 through 64 form a tour from a marked origin.
- Random starts never use row 7 or column 7. The brute-force walker never draws offset 7. Version 1 evaluates offset 7 and then throws that result away.
- Version 3's tie-break does not change the chosen move.
- `KnightsTourBrute` ignores the start passed into its constructor and picks a new one inside `getCount`.
- The menu text says to enter a number between 1 and 4. Choice 5 is implemented. A non-integer such as `abc` throws `java.util.InputMismatchException` from `Scanner.nextInt`. End of input with no integer throws `java.util.NoSuchElementException`.