Structuur van de code
===

### Fasen

In fase 1 en fase 4 wordt een dialoogvenster gebruikt - zie package `start`. Fase 2 (plaatsingsfase) wordt in het programma aangeduid als *placement*
en fase 3 (spelfase) als *game*. Je vindt die conventie terug in de namen van sommige klassen en packages.

### Structuur van de GUI

Het hoofdpaneel `MainPanel` bestaat uit een rechterdeel `Board` een linkerdeel dat afhankelijk is van de fase:

In de plaatsingsfase:
    
    MinionTypeMenuPanel
    |--- MinionTypeMenuHeader
    |--- MinionTypePanel
    |    ...
    |    MinionTypePanel
    |--- knoppen

In de spelfase:

    GameMenuPanel
    |--- GameMenuHeader
    |--- StandardGamePanel of PowerGamePanel (in stack pane)
    |--- knoppen

Het `StandardGamePanel` is een stack pane met drie varianten, afhankelijk van wat er op het spelbord is geselecteerd: 
* een `Label` (niets geselecteerd)
* een `TerrainPanel` (een tegel zonder minion)
* een combinatie van drie componenten

       |--- MinionPanel
       |--- VBox
            |--- EffectLine
            |    ... 
            |--- EffectLine
       |--- ActionPanel
Het `ActionPanel` is niet altijd zichtbaar. Het bevat drie tabs: `MinionTab`, `MoveTab` en `AttackTab` die al dan niet
geactiveerd zijn (*enabled*).

Het `PowerGamePanel` toont de beschikbare krachten

    PowerGamePanel
    |--- PowerPanel
    |    ...
    |--- PowerPanel

Het `Board` bestaat uit een aantal tegels van het type `HexTile`.

We hebben (deze keer) geen gebruik gemaakt van FXML en zoveel mogelijk CSS gebruikt om het uitzicht van de GUI te
bepalen. Afbeeldingen worden bijvoorbeeld als achtergrondafbeelding ingesteld via CSS, en
niet als ImageView-component in de GUI opgenomen.

### Drie delen

De code is ruwweg onderverdeeld in drie delen:
* Spelinformatie. Houdt bij welke minions op welke plaatsen staan en wat de eigenschappen zijn van die minions. Houdt ook bij in welke
 spelfase we ons bevinden, wie aan de beurt is, welke minion acties kan uitvoeren (verplaatsen, aanvallen) en welke van die acties
 al dan niet reeds zijn uitgevoerd. Voor de meeste informatie wordt het model view controller-patroon gebruikt, maar niet voor de gegevens
 die tijdens het spel niet veranderen, zoals bijvoorbeeld de plaats en eigenschappen van de tegels.
 
 Houdt ook spelersinformatie bij: hoeveel minions ze nog in hun bezit hebben en welke krachten ze reeds hebben gebruikt.
* Ondersteunende modellen voor de gebruikersinterface. Houdt bij welke tegels/minions er zijn *geselecteerd*, welke cellen een *overlay* krijgen,
  welke cellen zijn *gehighlight*, wat er in het menu is geselecteerd, welk tabblad zichtbaar is, enz.
* De gebruikersinterface zelf. Bevat views en controllers voor beide andere delen.

De modellen met spelinformatie staan gebundeld in een `PlacementState` (in de plaatsingsfase) en een `GameState` (in de spelfase). Beiden
hebben één `GamePhaseModel` gemeenschappelijk, en bevatten ook gemeenschappelijke code in `CommonState` die de beurten bijhoudt. Merk op
dat beide klassen hun turn listeners afzonderlijk bijhouden.

Spelinformatie over het spelbord, is verzameld in de klase `World` die een reeks `Cellen` bevat. De overeenkomstige views zijn `BoardPanel` en `HexTile`.
Elke `Cel` kan één `Minion` bevatten waar de overeenkomstige `HexTile` naar luistert. Een cel weet welke minion erop staat, de minion weet echter
niet op welke cel hij staat. Acties worden daarom vaak op een cel uitgevoerd (cel A valt cel B aan) en niet rechtstreeks op de betreffende minions.

Een deel van de spelinformatie wordt bijgehouden per speler (bijvoorbeeld, welke krachten ze al hebben gebruikt), in de klasse `Player`. De meeste
informatie over de 'huidige' speler, en de 'huidige' minion wordt echter rechtstreeks bijgehouden in `GameState` en `PlacementState` en niet
bij de speler of de minion zelf.

De modellen die de GUI moeten ondersteunenen zijn gebundeld in de klassen `PlacementUIState` (plaatsingsfase) en `GameUIState` (spelfase). 
Beide *delegeren* naar een gemeenschappelijke `BoardUIState` die de informatie bijhoudt over overlays, highlights en geselecteerde cellen

Views en controllers interageren met `GameState`, `PlacementState`, `GameUIState` en `PlacementUIState` via het MVC-patroon. 
`GameUIState` bevat (en gebruikt) een verwijzing naar `GameState`, maar niet omgekeerd. Analoog verwijst `PlacementUIState`
naar `PlacementState`, maar niet omgekeerd. De onderliggende idee is dat als we de user interface volledig zouden omgooien, dan
enkel de 'UI state'-klassen moeetn aangepast worden, maar niet `GameState` of `PlacementState`.

### Spelgebeurtenissen

Er is een 'hiërarchie' aan spelgebeurtenissen waarnaar kan worden geluisterd.
* Een `GamePhaseListener` hoort wanneer de plaatsings - en spelfasen beginnen.
* Een `TurnListener` wordt geïnformeerd wanneer de beurt van een speler begint, binnen een dergelijk fase.
* Een `MinionPickedListener` verneemt wanneer de gebruiker een (eigen, actieve) minion selecteert met de bedoeling om
  hem te verplaatsen of aan te vallen. Wordt ook opgeroepen wanneer de eigenschappen van de geselecteerde minion veranderen
  zodat die kunnen worden weergegeven in de GUI.
* Het `ActionOptionsModel` houdt bij welke acties door de gekozen minion al dan niet zijn uitgevoerd: verplaatsen en/of aanvallen. (Hiervoor
  wordt een eenvoudige InvalidationListener gebruikt.)

### De muis

De manier waarop de muis wordt gebruikt hangt af van de toestand van het spel.
* In de plaatsingsfase: of er al dan niet een minion is geselecteerd
* In de spelfase: of er een minion is geselecteerd, welke actie voor de minion is geselecteerd, of het krachtmenu is geopend, enz.

Voor elk van deze situaties is er een aparte `MouseHandler` (zie package `…/gui/mouse`). Om te vermijden dat muisluisteraars
steeds weer moeten worden geïnstalleerd
en terug verwijderd, worden de mouse handlers indirect opgeroepen: er zijn vaste muisluisteraars op het spelbord en die delegeren
naar de mouse handlers die zijn ingesteld in de `GameUIState` of `PlacementUIState`. Het verwisselen van de mouse handlers gebeurt 
dus bij die 'ui state'-klassen en niet rechtstreeks bij het spelbord zelf waarop de muisgebeurtenissen plaatsvinden.

### Verdere informatie

Zie documentatie in de klassen en vele van hun methoden. 