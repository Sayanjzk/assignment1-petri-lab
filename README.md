# assignment1-petri-lab
#1
The program simulates the life of microbes in a Petri dish. Each microbe has a name, type, energy, size, and generation. At each time step, microbes consume energy; if there is enough energy, they divide, and if they run out of energy, they die. The dish stores microbes in an array and allows you to feed them, remove dead ones, and obtain statistics. A simulation of 8 time steps is carried out, and microbes with incorrect values are also created.
#2
JDK 17 or later is required. Run the following commands from the repository’s root directory:
```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

When checking the current version, all 10 tests pass:
```text
Passed: 10, failed: 0
```
#3
```markdown
![The beginning of the simulation: division and death](docs/screenshots/main-begin.png)
![Final statistics](docs/screenshots/main-end.png)
![All tests pass.](docs/screenshots/tests.png)
```
#4
why is there no setter for species, energy and generation?
  I didn’t create setters for these fields because they should only change according to the program’s rules. species is the type of microbe; it is set at creation and does not change thereafter. energy changes when the microbe eats, lives, or divides. If you add a setter, you can set any energy and bypass these rules. generation indicates the generation: for a new microbe, it’s 1, and for a daughter microbe, it’s the parent’s generation plus one, so there’s no need to set it manually.
Why does tick() save before,even though a daughter (energy ≤ 50) could not divide in its first tick anyway?
  Before saves the number of microbes at the beginning of the cycle. During division, new microbes appear and count increases. If you use count in the loop condition, the loop will also reach the new microbes. Although they cannot divide yet, there is no need to check them in this cycle. Using before, we process only the microbes that were in the dish before the cycle began, and we start processing the daughter microbes from the next cycle.
#5
I used ChatGPT to review the finished product and to understand the requirements for the repository, and I used a translator to translate the text.
  
