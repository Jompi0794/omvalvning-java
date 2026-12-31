# Omvälvning

Ett brädspel för två spelare i Java med grafiskt gränssnitt i Swing. Man vänder motståndarens
brickor genom att stänga in dem, men på planen finns också mysterier som ändrar spelet.

Kursuppgift i objektorienterad programmering, årskurs 1 på civilingenjörsprogrammet i datateknik,
Malmö universitet. Jag har skrivit koden själv.

## Så spelar man

- Planen är 8 × 8 rutor. Spelare 1 är grön och spelare 2 är röd.
- Klicka på en tom ruta bredvid en bricka eller ett mysterium. Första draget är fritt.
- Motståndarens brickor som hamnar mellan två av dina byter färg.
- Fem orange mysterier slumpas ut på planen. Ett mysterium aktiveras när du stänger in det från rutan
  intill:

| Mysterium | Effekt |
|---|---|
| Tidshopp | Du får en extra tur |
| Narcissus | Du får stå över din nästa tur |
| Additiva metoder | Rutorna ovanför, under och bredvid blir dina |

Spelet är slut när planen är full eller alla mysterier är tagna. Flest brickor vinner.

## Starta

Kräver Java 17 eller senare.

```bash
javac -encoding UTF-8 -d out src/controller/*.java src/model/*.java src/view/*.java
java -cp out controller.Main
```

## Uppbyggnad

Koden är uppdelad enligt MVC:

- **model** – spelplanen och reglerna. Alla brickor ärver från den abstrakta klassen `Piece`.
- **view** – fönstret, spelplanen och poängen.
- **controller** – startar spelet och kopplar ihop delarna.

## Begränsningar

- `Grid` visar vissa popup-rutor direkt. De borde ligga i `view`, så att reglerna är helt skilda
  från gränssnittet.
- Mysteriernas effekter styrs av en `switch` i `Grid`. De borde gå via varje mysteriums egen
  `activate()`.
- Inga automatiska tester.
