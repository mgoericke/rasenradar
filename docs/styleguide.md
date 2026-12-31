# Styleguide „Rasen-Radar – mit KI-Vorschau"

Gilt für alle Seiten (Qute-Templates unter `src/main/resources/templates/`, Stylesheet
`src/main/resources/META-INF/resources/app.css`). Neue Seiten und Fragmente halten sich an
diese Entscheidungen; Abweichungen werden hier eingetragen, nicht still im CSS.

## Leitidee: der frisch gemähte Platz

Ein Bundesliga-Rasen von der Haupttribüne aus: zwei Grüntöne in breiten Bahnen, darauf Kreidelinien.
Genau das ist die Struktur der Seite, nicht ihre Dekoration („Rasenschnitt", im UX-Lab als Design B
entwickelt und gemessen).

- **Heller Kreidegrund.** Inhalt steht auf hellem Grund. Die Navigation ist ein Rasenband (`--turf-a`)
  über die volle Breite, damit sie mit der Bühne darunter eine Fläche bildet (Entwurf r102).
- **Mittige Spalte.** Der Inhalt steht in einer mittigen Spalte von höchstens 1280 px; nur Navigation,
  Bühne der Startseite und Fußzeile laufen über die volle Breite. Die Saisonseite nutzt die ganze Spalte.
- **Mähstreifen sind der Rhythmus der Daten.** Spiellisten, Tabellen, Torschützen und Spielpläne
  wechseln zeilenweise zwei blasse Grüntöne (`--mow-a`/`--mow-b`). Sie ersetzen Zebra, weiße Karten und
  Haarlinien zwischen Zeilen. Die Streifen tragen Rhythmus, keine Bedeutung — nichts darf davon abhängen,
  sie zu unterscheiden.
- **Kreidelinien trennen.** Tagesüberschriften enden in einer 2-px-Kreidelinie, Abschnitte ebenso.
- **Grüne Bühne nur für ein einzelnes Spiel: der Spielkopf und die Bühne von „Mein Verein".** Auf der Spielseite steht
  die Begegnung auf dem gestreiften Rasen (`--turf-a`/`--turf-b`) mit Seitenlinie und Strafräumen als
  Rahmen; keine Linie kreuzt Text. Die Fakten (Wappen, Namen, Ergebnis oder Anstoß, Platz, Punkte,
  Form) sind die große Schrift; die KI-Vorschau ist eine markierte Zeile darunter. Die Startseite zeigt
  darüber hinaus genau ein Spiel auf demselben Rasen, als Link zur Spielseite und über die volle Breite
  direkt unter der Navigation, Wappen über dem Namen, das Ergebnis dazwischen: nur mit „Mein Verein",
  dessen laufendes bzw. nächstes Spiel. Ohne Verein bleibt die Bühne weg. Unter den Namen stehen Platz und Punkte vor dem Spiel und die
  Form als S/U/N-Kacheln (neuestes links; Sieg/Remis/Niederlage in den festen Tagesfarben von `--win`,
  `--draw`, `--loss`, damit die weiße Schrift in beiden Themen trägt). Unter einer Kreidelinie folgt die
  KI-Zeile (Richtwert, drei Wahrscheinlichkeiten unter den Vereinsnamen, Begründung in einer gekürzten
  Zeile), daneben „Alles zum Spiel". Pfeile auf der Seitenlinie blättern durch alle Spiele der
  Startseite („Spiel 11 von 18"). Die Pokalseite hat dieselbe Bühne in eigenem Platz (`#cup-stage`),
  ebenfalls nur mit „Mein Verein": dessen jüngste Paarung im Wettbewerb, sonst bleibt sie weg; statt
  Platz und Punkte die Spielklassen („Bochum (2. Liga) schlägt Mainz (1. Liga)"), keine KI-Zeile. Die Pfeile blättern durch die Runde. Mehr Bühnen gibt es nicht;
  Listen, Tabellen und Karten bleiben auf Kreide.
- **Suche** (`.site-search`, Entwurf r102): Feld im Rasenband, findet Vereine, Spiele der Startseite und
  Torjäger beider Bundesligen. Die Treffer stehen in einem Feld wie das Menü „Darstellung", `/`
  springt hinein. Ohne Skript führt das Feld auf die Seite `/suche`. Auf dem Telefon ist es eine Lupe in
  der Größe der anderen Schalter, die sich beim Antippen über die erste Zeile legt.
- **Keine Anzeigetafel-Optik.** Keine LED- oder Klappziffern, kein tickender Sekunden-Countdown, keine
  Laufschrift. Eine Anstoßzeit steht in Worten da („in 5 Std 11 Min").
- **Das Zeichen** (`.brand-mark`, links neben „Rasen-Radar"): der Mittelkreis mit einem Radarstrahl
  und einem Punkt — Platz und Radar in einem Zeichen. Inline-SVG in Kreide (`currentColor`, auf dem
  Rasenband also `--turf-ink`), nie Lila. Favicon, App-Icons und Vorschaubild (`og-image.png`) tragen
  dasselbe Zeichen in Kreide auf `--turf-a`; erzeugt mit `python3 scripts/brand-assets.py`, nie von
  Hand nachgezeichnet. Bei kleinen Größen (16–48 px) wird der Ring dicker, damit er nicht zerfällt.
  Die Browserleiste (`theme-color`) folgt der gewählten Darstellung: `#1C5530` hell, `#17502C` im Flutlicht, auch bei manueller Auswahl.
- **Wertigkeit durch Verzicht.** Keine Schatten, keine weichen Verläufe, keine Icons als Dekoration.

## Farben (Tokens in `app.css`)

Hell („Tagspiel"); jede Textfarbe ist gegen **beide** Streifen gemessen.

| Token | Wert | Verwendung |
|---|---|---|
| `--chalk` | `#F3F5EE` | Seitengrund |
| `--paper` | `#FAFCF7` | Erklärkarten, Formulare, Menüs — keine Datenlisten |
| `--mow-a` / `--mow-b` | `#E5EFDC` / `#CCDFBE` | Mähstreifen: Zeilenrhythmus jeder Datenliste (Abstand 1,19:1 — sichtbar als Rasen, nicht als Zebra) |
| `--turf-a` / `--turf-b` | `#1C5530` / `#24653A` | Die Bühne: Spielkopf, Topspiel; `--turf-a` auch die Navigation |
| `--turf-ink` / `--turf-soft` | `#F3F5EE` / `#D3E3CC` | Text auf der Bühne (8,0:1 / 5,2:1 auf dem helleren Band) |
| `--turf-line` | `rgba(243,245,238,.55)` | Kreidelinien auf der Bühne |
| `--ink` | `#0F2417` | Text, gespielte Ergebnisse, Auswahl („gedrückt", „aktiv") |
| `--ink-soft` | `#3B5444` | Nebentext — ≥ 6,2:1 auf beiden Streifen |
| `--ink-mute` | `#3F5747` | Beschriftungen, Zeiten, Platzziffern — ≥ 5,5:1 auf beiden Streifen |
| `--line` | `#B2C7A6` | Kreidelinien auf hellem Grund |
| `--win` | `#1A6532` | Sieg, Aufstiegs-/CL-Zone |
| `--loss` | `#A5321F` | Niederlage, Abstiegszone, Fehler, veraltete Daten |
| `--draw` | `#66726A` | Unentschieden (weiße Schrift darauf 5,0:1) |
| `--ki` | `#6A3BD4` | Lila: die KI-Vorschau, nichts sonst |
| `--ki-wash` / `--ki-deep` | `#E6DCFF` / `#2A1466` | KI-Plakette (Grund / Schrift) |
| `--ki-on-turf` | `#DCCBFF` | KI auf der Bühne |
| `--live` | `#1D4FD8` | Laufende Spiele, nichts sonst |
| `--zone` | `--paper` | Hervorhebung einer Zeile (Hover, die beiden Mannschaften einer Begegnung) |

Dunkel („Flutlicht", folgt `prefers-color-scheme`, siehe unten): Die Umgebung ist fast schwarz wie
der Nachthimmel, der Rasen ist beleuchtet — die Mähstreifen sind die hellste grüne Fläche der Seite,
die Bühne darüber noch etwas heller. Hervorgehobene Zeilen (`--zone`) liegen wie im Hellen auf
`--paper`, also neben dem Licht. Jede Textfarbe ≥ 4,5:1 auf Grund, Papier und beiden Streifen.
`--chalk #060E09`, `--paper #0E1C13`, `--mow-a #123A22`, `--mow-b #1B4A2C`, `--turf-a #17502C`,
`--turf-b #1E6236`, `--turf-ink #F2F7EF`, `--turf-soft #C9DCC6`, `--ink #F2F7EF`, `--ink-soft #BCD0BC`, `--ink-mute #B0C6B0`, `--line #35583F`,
`--win #7FD89C`, `--loss #FF8F7A`, `--draw #93A394`, `--ki #C2AEFF`, `--ki-wash #2E2160`,
`--ki-deep #E6DCFF`, `--ki-on-turf #D2C2FF`, `--live #9DBEFF`, `--zone` = `--paper`.

Regeln:

- **Grün als Grund, Farbe als Bedeutung.** Die Rasen- und Mähtöne sind Grund. Sieg/Niederlage und
  Tabellenzonen sind kleine gesättigte Marken (Buchstaben-Pillen, 2-px-Zonenmarker), nie die Füllung
  einer ganzen Zeile.
- **Lila (`--ki`) ist ausschließlich die KI-Vorschau** und steht immer zusammen mit dem Wort „KI"
  (die Helligkeit liegt nahe an den Ergebnisfarben — in Graustufen trägt das Wort die Aussage).
  Messing gibt es nicht mehr.
- **Blau (`--live`) ist ausschließlich „läuft gerade".**
- **Auswahl ist Tinte.** Gedrückte Segmente, aktive Reiter und Abzeichen sind `--ink` auf hellem Grund.
- Heimsieg-Tendenz ist `--ink`, Auswärtssieg `--ink-soft`, Unentschieden `--draw` — so in Balken und
  Pillen. Die knappen KI-Marker in Paarungslisten verzichten auf Farbcodierung; Tendenz und
  Wahrscheinlichkeit stehen im Tooltip.

## Darstellung hell/dunkel

Die Seite folgt der Systemeinstellung (`prefers-color-scheme`). Ein kleines Menü „Darstellung" in
der Navigation erlaubt „Wie System", „Hell" und „Dunkel"; die Wahl liegt nur im Browser
(`localStorage`), es gibt kein Konto. Sie wird im `<head>` vor dem ersten Zeichnen gesetzt, damit
`hx-boost`-Seitenwechsel nicht aufblitzen.

## Typografie

- **Eine Schriftfamilie in zwei Breiten, selbst gehostet** (`/fonts`, WOFF2, Latin-Teilmenge,
  SIL Open Font License). Keine Verbindung zu Google oder einem anderen Schriftdienst.
- **Display: Sofia Sans Extra Condensed** für Namen, Ergebnisse, Anstoßzeiten, Überschriften,
  Tabellenpunkte. Gewicht 700 für Überschriften, 800 für Namen und Ergebnisse — die hohe, schmale
  Form der Trikotnummern.
- **Text: Sofia Sans** für Fließtext, Tabellen, Beschriftungen. Gewichte 400/600/700.
- **Zahlen immer tabular** (`font-variant-numeric: tabular-nums`), damit Kolonnen stehen.
- Keine Versalien als Beschriftung, keine Eyebrow-Labels, keine hervorgehobenen
  Einzelwörter in Überschriften.
- Zeilenlänge unter 80 Zeichen (`max-width: 70ch` für Begründungen und Erklärtexte).
- **Die Schriftgröße sitzt an der Wurzel** (`html`), nicht am `body` — sonst rechnet jedes
  `rem` gegen die 16 px des Browsers, während der Fließtext auf einem anderen Wert steht.
  Sie ist fluide mit `rem`-Anteil (`clamp(16px, 0.9rem + 0.35vw, 17.5px)`): 16 px auf dem
  Telefon, 17,5 px auf großen Schirmen, und Zoom bleibt benutzbar.
- **Nichts unter 0,75 rem.** Kleinstschrift in `--ink-mute` ist die schwächste Stelle jeder
  Seite; darunter wird sie auf dem Telefon unlesbar.
- **Auf dem Telefon wird Schrift nicht verkleinert.** Das Telefon ist der Ort, an dem man
  Größe braucht — Platz kommt aus der Breite (Spalten, die zusammenfallen, wenn sie leer
  sind), nicht aus der Schriftgröße.
- **`clamp()` muss auf Telefonbreite auch wirklich arbeiten.** Liegt der `vw`-Anteil bei
  430 px unter dem Minimum, ist die Größe dort eingefroren und der ganze Ausdruck nutzlos.
  Faustregel: das Minimum so wählen, dass es bei ~400 px greift, nicht erst bei 600.

## Bausteine

- **Datenlisten auf Mähstreifen** (`.fixtures`, `.stream-slot`, `.standings`, `.stream-table`,
  `.schedule`, `.scorers`, `.meetings`, `.group-table`, `.forecast-list`, `.leaderboard`): keine Karte,
  kein Rahmen, keine Linie zwischen Zeilen — die Zeilen wechseln `--mow-a`/`--mow-b`, Radius 8 px am
  Block, Zeilen mindestens 40 px hoch (Tippziel). Hover und hervorgehobene Zeilen (`--zone`) hellen
  auf Kreide auf.
- **Erklärkarten** (`.situation`, `.chart-block`, `.forecast`, `.role-card`, `.accuracy-card`, Bewerter):
  Fläche `--paper`, Kreidelinie `1px solid var(--line)`, Radius 12 px, Innenabstand ≥ 1,1 rem. Kein
  Schatten. Karten tragen Text und Diagramme, keine Datenzeilen.
- **Abschnittsüberschriften** (`.stream-day-label`, `h2` in Datenblöcken): Display-Schrift 700, enden
  in einer 2-px-Kreidelinie, die den Rest der Zeile füllt.
- **Pillen** (`.pill`, `.score`): Radius 6 px, Display-Schrift 700. Endgültige Ergebnisse
  gefüllt (`--ink`, auf der Bühne weiß), vorläufige gestrichelt und ungefüllt, offene
  Spiele leise (`--ink-mute`, nur Rahmen). Läuft eine Begegnung gerade (`.score.is-live`,
  Spec 1), steht „Läuft" in Text-Schrift im `--live`-Rahmen ohne Füllung, solange die
  Quelle noch keinen Zwischenstand liefert; danach der Zwischenstand selbst (`.has-score`)
  in Display-Schrift, weiter nur gerahmt und blau — auffällig, aber erkennbar kein Ergebnis.
- **Navigation auf dem Telefon** (`.nav-links` unter 560 px): Marke oben, darunter alle
  Wettbewerbe in **einer** wischbaren Zeile mit vollem Namen, ohne sichtbaren Scrollbalken —
  kein Umbruch in mehrere Zeilen, die die mitlaufende Navigation dauerhaft stehen ließe.
  `nav.js` scrollt den aktiven Eintrag in die Mitte.
- **Wettbewerbsabzeichen** (`.badge`): kleines Zeichen links am Navigationseintrag,
  Display-Schrift 700, Haarrahmen; aktiv in `--ink` gefüllt. Ein einzelnes Zeichen
  (die Ligazahl „1", „2") ergibt eine runde Scheibe, ein Kürzel („CL", „DFB", „NL")
  eine mitwachsende Plakette — `min-width` statt fester Breite, Radius 999 px. Nur
  Ligen haben eine Zahl; Pokal und Nationenwettbewerb in ein Zahlenabzeichen zu
  zwingen wäre eine falsche Aussage. **Keine Wettbewerbslogos**: die Datenquelle
  liefert keine, und die echten sind Marken.
- **Tabellenzonen**: 2 px-Marker links an der Platzziffer, durchgezogen = direkt,
  gedämpfter Marker (55 % Deckkraft, nur der Marker, nie die Ziffer) = Relegation/Play-off.
- **Wappen**: `object-fit: contain`, auf der Bühne auf einer weißen runden Scheibe
  (`.crest.large`), sonst ohne Teller. Größen: 1,1 rem (Tabelle), 1,4 rem (Paarungen),
  2,4 rem (Spielkopf), 5,5 rem (Vereinsseite). Fehlt die Wappendatei, bleibt an kleinen Stellen ein gestrichelter
  Kreis; an den großen (Spielkopf, Bühne, Vereinsseite, Pokalsieger, „Noch im Wettbewerb")
  steht das Vereinskürzel in Display-Schrift 800 auf derselben Scheibe („FCA", „RBL", „FCK") —
  nie eine nachgezeichnete Logo-Form.
- **Schaltflächen**: `.button` (Aktion, gefüllt `--ink`), `.link-button` (Navigation,
  Rahmen). Wege zur KI-Vorschau tragen den lila Rahmen (`.link-button.ai`).
- **KI-Plakette** (`.ki-chip`): das Wort „KI" in `--ki-deep` auf `--ki-wash`, Radius 4 px, Text-Schrift
  700. Steht vor jedem KI-Wert, der nicht schon in einem KI-Abschnitt steht.
- **Bewegung** nur als Antwort auf eine Aktion (Hover, Fortschrittspunkt); kein
  Einblenden von Abschnitten. `prefers-reduced-motion` wird respektiert.
- **Laufende Spiele aktualisieren sich selbst** (`#live-poller`): Zeigt eine Seite ein Spiel,
  das läuft oder in den nächsten 30 Minuten beginnt, fragt sie jede Minute die
  Ergebnisfelder ab (Spielseite: auch Halbzeit und Torliste) und tauscht nur diese —
  still, ohne Animation, ohne Hinweis. Das Ergebnisfeld ist dafür ein gemeinsamer
  Baustein (`{#score}`), damit Seite und Nachladen gleich aussehen. Läuft nichts mehr,
  hört die Seite auf zu fragen.
- **Landingpage: Spieltags-Strom** (Spec 1). Kein Kopfbereich mit Schriftzug — die Marke steht
  in der Navigation. **Spieltagskopf** (Entwurf r102) über dem Strom: H1 „Spieltag", in derselben
  Zeile der Ligaschalter Alle | 1. Liga | 2. Liga | Pokal (`.stream-leagues`, schließt aus, die Tabelle
  daneben folgt; vorgewählt ist die Liga von „Mein Verein", sonst die 1. Liga) und das Menü „Mehr zum Spieltag" (`details.md-menu`: Status Alle/Live/Beendet/
  Anstehend, je Liga Spieltag und Tabelle, Torschützen, Saison in Zahlen, dazu KI-Bilanz).
  Darunter beide Spieltage verlinkt und der Zeitraum, dann zwischen zwei 2 px-Kreidelinien die
  Werkzeugleiste (`.md-tools`): „‹ Aktueller Spieltag ›" als Links (`/?versatz=-1`, ohne Skript
  bedienbar, am Saisonrand ausgegraut, „Zurück zu jetzt" abseits von heute) und Liste | Kompakt
  (`rr-view`) in einer Zeile. Auf dem Telefon steht „Mehr zum Spieltag" rechts neben der H1, damit
  die Spiele früh beginnen. „Seit dem letzten Besuch" ist aus, bis es unter „Seite anpassen" eingeschaltet wird
  (`data-section-default="off"`, `rr-shown`). Abseits von heute fallen diese Karte und der nächste Spieltag weg.
  Darunter der **Vorbericht** (`.brief`): kein Kasten, H2, je Zeile ein 2 px-Strich in `--ink`,
  fetter Anfang, unten eine Kreidelinie. Die Zeile von „Mein Verein" steht für jeden Verein im
  HTML und wird nur über `rrClubCss` sichtbar; in Kompakt fällt der Vorbericht weg.
  **Spielzeilen** ohne Anstoß-Kästen: eine Mähstreifen-Zeile je Spiel, links Anstoß und
  Liga-Abzeichen, das Endergebnis ohne Kasten in Display-Schrift (vorläufig gestrichelt, live
  rot umrandet), unter beendeten Spielen der Torverlauf (Story r053).
  **Pokal im Strom:** Pokalspiele, die in den vier Tagen vor dem gezeigten Bundesliga-Spieltag oder
  währenddessen angepfiffen werden, stehen mit Abzeichen „DFB" im selben Strom; der Ligaschalter
  bekommt „Pokal", das Menü einen Abschnitt DFB-Pokal, die Unterzeile die Runde. Unter 720 px steht
  der Schalter in einer eigenen Zeile. Vorbericht, Tabelle und KI-Vorschau bleiben bei den Bundesligen.
  Beide Bundesligen bilden **einen** Strom nach Tag (`.stream-day-label`) und Anstoß-Block
  (`.stream-slot`, Mähstreifen, Kopfzeile mit Uhrzeit und „KI x von y getroffen"); jede Zeile
  trägt links das Liga-Abzeichen und rechts **neben** dem Link die KI-Zelle (`.stream-ki`):
  Richtwert in Display-Schrift in `--ki` mit 2 px-Linie in `--ki`, davor die Tendenz mit Wahrscheinlichkeit,
  danach das Urteil — „getroffen" in `--ink` 600 mit gefülltem `--win`-Punkt, „daneben" in
  `--ink-soft` mit leerem Ring, bei vorläufigem Ergebnis „· vorläufig". Ligaschalter und Status
  brauchen `stream.js` und bleiben ohne Skript unsichtbar. Rechts eine klebende Spalte (21 rem) mit Tabelle (Tabs je Liga, Kurznamen)
  und KI-Bilanz. Unter 1000 px fällt die Spalte weg und ein Segment Spiele | Tabelle |
  KI-Bilanz schaltet um; unter 720 px rutscht die KI-Zelle zentriert unter die Paarung.
- **Radio-Umschalter ohne Skript** (Ansicht auf dem Telefon, Tabellen-Tabs): versteckte, aber
  fokussierbare Radio-Buttons mit Label, sichtbarer Zustand über `:checked` und den
  `~`-Geschwister-Selektor — native Radiogruppen-Semantik statt eines ARIA-Tablist-Musters.
- **Tönung mit Zahl** (Häufigste Ergebnisse, Restprogramm): die Zelle mischt ihre Grundfarbe in
  `--paper`, die Zahl steht immer darauf. Zwischen „Tinte trägt noch" und „Papier trägt" liegt ein
  Band, in dem in einem der beiden Themen keine Schrift 4,5:1 erreicht; die Abstufung springt
  darüber (`Tint` in `MatchdayPageModels`): Tinte bis 35 %, dann Papier ab 65 %; `--ink-soft` bis
  48 %, dann ab 80 %; `--draw` nur bis 65 % und immer mit Tinte.
- **Saisonseite** (`/{liga}/saison`, `.season-page`): je Auswertung ein Abschnitt (`.season-block`)
  mit Display-Überschrift und 2-px-Kreidelinie, darunter ein Satz in Worten, dann die Zahlen auf
  Mähstreifen. Anteile Heim/Remis/Auswärts als ein Balken (`.share-bar`) in den Tendenzfarben
  (`--ink`, `--draw`, `--ink-soft`), die Zahlen immer als Text daneben.
- **Spannung** (`.tension`, Spieltagsseite, Story r073): unter jedem offenen Spiel fünf kleine
  Kästchen in Tinte (gefüllt `--ink`, leer gerahmt), dazu das Wort „Spannung" und für Vorleser
  „4 von 5". Kein Messing, keine Ampel. Umschalter „Nach Tag | Spannendste zuerst" neben „Liste |
  Kompakt", gemerkt nur im Browser (`rr-sort`, vor dem ersten Zeichnen gesetzt). Sortiert ordnet CSS
  die Zeilen in einer Spalte (`--t-order`), mit Wochentag und Kurznamen, darüber ein Satz, woraus die
  Spannung entsteht. In „Kompakt" entfällt die Zeile.
- **Punktestrahl** (`.points-axis`, Saisonseite, Story r022): die Tabelle als senkrechte Punkteachse,
  eine Zeile je Punktzahl mit Wappen und Kurznamen, jeder fehlende Punkt dazwischen ein Schritt Abstand
  (höchstens sechs). Zonenlinien aus derselben Rechnung wie „Rechnerisch noch möglich" unter der Zeile,
  die den Platz hält: Grün/Rot als Bedeutung, gedämpft für Play-off/Relegation. Darüber ein Satz, wie
  viele Mannschaften höchstens drei Punkte hinter der ersten Zonenlinie liegen.
- **Auswärtsfahrten und Derbys** (`.trips`, `.derbies`, Saisonseite der Bundesligen, Story r060): je
  Verein ein Balken der Luftlinien-Kilometer zu allen Auswärtsstadien der Saison, gefahren in `--ink`,
  noch zu fahren gedämpft, darunter die Zahlen und die weiteste Fahrt; Vereine ohne Stadion am Ende
  mit „Entfernung unbekannt“. Derbys: Paarungen mit höchstens 60 km zwischen den Stadien, mit beiden
  Begegnungen. Auf der Spielseite eine Textzeile („Derby: …“ oder „Anreise für …: … km Luftlinie
  nach …“). Immer „Luftlinie“, nie Fahrstrecke.
- **Wetter am Spielort** (Spieltagsseite und Spielseite, Story r034): nur Text in neutraler Tinte,
  kein Symbol, keine Farbe. Spieltag: eine freigehaltene Zeile je kommendem Spiel („6 °C, bewölkt“),
  die sich ohne Verschieben füllt. Spielseite: „Wetter zur Halbzeit: …“, Regenwahrscheinlichkeit ab
  30 %, Wind ab 30 km/h, dahinter „Wetterdaten: Deutscher Wetterdienst (DWD) via Bright Sky“.
- **Bereiche** (`.area-tabs`, unter der Navigation, Story r020): drei Reiter „Spieltag“, „Saison“,
  „KI-Bilanz“ der aktuellen Liga, jeder eine eigene Adresse. Der aktuelle Reiter fett mit 3-px-Linie
  in `--ink` darunter und `aria-current`, nie nur Farbe. Zur Saison gehören Saisonseite,
  Torschützenliste und Vereinsvergleich; zur KI-Bilanz Trefferbilanz und „So entsteht eine Prognose“;
  eine Vereinsseite gehört zu keinem Reiter. Unter 560 px entfallen die Reiter, die Daumenleiste
  trägt dieselben Bereiche mit denselben Zielen plus „Verein“ (die Tabelle steckt im Spieltag); nur
  auf der Startseite bleibt „Spieltag“ dort. Die Nations League hat keine Saisonseite, ihre
  Daumenleiste zeigt drei Bereiche.
- **Vereinsvergleich** (`.compare`, eigene Seite `/{liga}/vergleich/{a}/{b}`, Story r026): auf der
  Vereinsseite „Vergleichen mit“ (ein einfaches Formular, Auswahl nur aus derselben Liga). Gespiegelte
  Balken für Punkte, Siege, Tore, Gegentore, Tordifferenz; der bessere Wert eines Paars (bei
  Gegentoren der kleinere) in voller Tinte und fett, der andere gedämpft, gleiche Werte beide
  gedämpft. Darunter beide Platzkurven wie im Saisonrennen, links durchgezogen in `--ink`, rechts
  gestrichelt in `--ink-soft`, Name und Platz am Linienende, keine Vereinsfarben. Dann die direkten
  Duelle dieser Saison mit Datum, Ergebnis und Status.
- **Seite anpassen** (`.customize`, Fuß jeder Seite mit mindestens zwei schaltbaren Abschnitten,
  Story r100): „Diese Seite anpassen“ öffnet einen nativen Dialog mit je einer Checkbox pro Abschnitt
  (Text = Überschrift), dem Satz „Was ausgeschaltet wird, bleibt in diesem Browser ausgeblendet. Die
  Spiele selbst bleiben immer da.“ und „Alles zeigen“. Schaltbar ist nur, was `data-section` trägt;
  Spiellisten, Spieltagsliste und Spielkern nie. Ein ausgeschalteter Abschnitt fehlt auch im Wegweiser
  (`data-section-toc`) und wird schon vor dem ersten Zeichnen ausgeblendet (Kopf-Skript, `rr-hidden`).
- **Bühne in groß** (`.board`, Spieltags-, Pokal- und Nations-League-Seite, Stories r038 „Sofa-Modus“
  und r052 „Konferenz nachspielen“): die dunkle Bühne bildschirmfüllend (Vollbild, sonst fensterfüllend), nur
  Stage-Tokens, kein Messing, kein zweites Dunkel-Thema. Kopf mit Marke, Titel, Zusammenfassung
  („2 Spiele laufen, 12 Tore bisher“) und „Beenden“; darunter je Spiel eine große Kachel mit
  Wappen, Kurznamen, Spielstand in der Display-Schrift und Status („Läuft“, „Ende · vorläufig“,
  Anstoßzeit). Laufende zuerst, dann beendete, dann offene. Eine geänderte Kachel bekommt einen
  dicken Rand und ein statisches „Neu“, nichts blinkt. Die KI-Zeile beendeter Spiele in
  `--ki-on-turf`, als „KI-Vorschau“ benannt. Die Konferenz: Uhr von 0' bis Abpfiff in rund einer
  Minute, Tickerzeile „Tor für …!“, Knöpfe „Pause“/„Weiter“ und „Nochmal“; bei reduzierter
  Bewegung keine laufende Uhr, sondern „Nächstes Tor“. Escape schließt, der Fokus kehrt zurück.
  Im Pokal zeigt der Sofa-Modus die aktuelle Runde, die Konferenz spielt die letzte komplette Runde
  nach (Tore der Verlängerung bis 120'; „n. V.“ oder „n. E. 5:4“ steht am Ende unter dem
  Ergebnis); in der Nations League alle Gruppen eines Spieltags zusammen.
- **Saisonrennen** (`.race`, Saisonseiten der Bundesligen und der Champions League, je Gruppe
  zugeklappt als „Platz je Spieltag“ in der Nations League, Story r019): der Tabellenplatz jedes Vereins nach jedem
  Spieltag als Linie, Platz 1 oben, am Linienende der Kurzname. Alle Linien neutral (`--ink-mute`,
  gedämpft); Zeigen, Tippen oder Fokus legt eine Kopie der Linie in `--ink`, 3 px, mit Platzziffern
  je Spieltag über alle anderen (die Reihenfolge der Linien und damit die Tab-Reihenfolge bleibt die
  der Tabelle). Ohne Auswahl ist „Mein Verein“ hervorgehoben. Ein vorläufiger letzter Spieltag:
  letzter Schritt gestrichelt, „vorläufig“ über der Achse. Breiter als der Bildschirm scrollt nur die
  Box, geöffnet am aktuellen Ende. Darunter „Position nach Spieltag als Tabelle“ zum Aufklappen.
- **Was braucht {Verein}?** (`.season-targets`, Vereinsseite, Story r039): je Platzierungsziel eine
  Karte mit „typisch N Punkte“ (Median des Tabellenplatzes aus der Saisonaussicht), fehlenden Punkten,
  Restspielen und nötigem gegen bisheriges Tempo, darunter der Anteil der simulierten Saisons. Linke
  Kante und Satz grün nur für „das bisherige Tempo reicht“, rot nur für „rechnerisch nicht mehr
  erreichbar“; „bereits sicher“ bleibt in Tinte, fett. Kein Messing. Darunter ein Satz, woher der
  typische Wert kommt („Eine Einschätzung, kein Rat.“).
- **Was wäre, wenn** (`.table-proj-switch`, `.table-projection`, Spieltagstabelle solange Spiele offen
  sind, Story r007): Umschalter „Jetzt“ / „Nach KI-Vorschau“; der gewählte KI-Knopf in `--ki-wash` mit
  `--ki-deep`. Die angenommene Tabelle beginnt mit dem KI-Chip und „Angenommen: …“ (alle eingerechneten
  Richtwerte), nennt offene Spiele ohne KI-Vorschau und zeigt die Spalte „Veränderung“ als
  vorzeichenbehaftete Zahl in neutraler Tinte. Keine Animation, nie „Ergebnis“ oder „Empfehlung“.
- **Wegweiser** (`.season-toc`, Saisonseite): ab sieben Abschnitten direkt unter dem Seitenkopf eine
  Zeile mit einem Link je Abschnitt, Linktext gleich Überschrift, in Seitenreihenfolge. Einfache
  Anker, also auch ohne Skript nutzbar. Mit Skript klebt die Zeile unter der Navigation (deren Höhe
  wird gemessen, sie wächst mit „Mein Verein" und auf dem Telefon), der Abschnitt im Blick ist wie ein
  aktiver Reiter markiert (`--ink`, 3-px-Unterstrich) und die Zeile wischt ihn ins Bild. Auf dem
  Telefon eine wischbare Zeile ohne sichtbaren Scrollbalken, wie die Wettbewerbe in der Navigation.
  Der Sprung zum Abschnitt scrollt weich (Antwort auf den Klick), bei `prefers-reduced-motion` springt er.
- **Kopf der Spieltags- und Pokalseite:** Die Spiele stehen im Vordergrund. Die Aktionen
  (`.matchday-actions`: KI-Vorschau, Torschützen, Saison, Drucken, Sofa, Konferenz) brechen auf
  breiten Bildschirmen um und sind bis 720 px ein wischbares Band ohne Scrollbalken wie die
  Abschnittsleiste der Saison (eine Maus kann nicht wischen, deshalb nicht auf dem Desktop).
  Darunter eine Werkzeugzeile (`.md-toolbar`): links „‹ Vorheriger | Nächster ›", rechts
  Liste | Kompakt (und „Spannendste zuerst"); auf dem Telefon nur die Pfeile in 44-px-Feldern,
  die Wörter bleiben für Screenreader. Die Erklärung des Torverlaufs (`.lead-legend`) steht unter
  den Spielen. Auf dem Telefon entfällt der Zusatz „mit KI-Vorschau" an der Marke, damit die
  Kopfzeile eine Zeile bleibt.
- **Kompakt** (Spieltagsseite, Umschalter „Liste | Kompakt“): eine Zeile je Spiel mit Zeit,
  Kurznamen und Ergebnis, der KI-Marker bleibt; alles unter der Paarung entfällt. Die Wahl liegt nur
  im Browser (`rr-view`) und wird wie die Darstellung im `<head>` vor dem ersten Zeichnen gesetzt.
- **Pokalseite** (DFB-Pokal, K.-o.-Runden): dieselben Werkzeuge wie die Spieltagsseite —
  Torverlauf unter jeder beendeten Begegnung (gemeinsamer Baustein `{#leadLine}`; nach Verlängerung
  reicht die Achse bis 125 Minuten, ein zweiter Strich markiert die 90.), Stern und „Beobachtet"
  für offene Begegnungen, Liste | Kompakt und „Runde drucken" (gedruckt wird nur die offene Runde,
  ohne Bühne, Seitenleiste und Feld). Zwei Spalten wie die Startseite (`.knockout-layout`, unter
  1000 px untereinander): links Kopf, Runden und „Noch im Wettbewerb", rechts eine nicht klebende
  Leiste mit Trichter und Zahlen, den ersten fünf Torjägern und den Überraschungen in Kurzform.
  **Noch im Wettbewerb** (`.cup-field`): Wappenwand der verbliebenen Vereine nach Spielklasse (Schlüssel
  wie im Trichter), darunter aufklappbar „Ausgeschieden" mit der Runde, in der es endete, in kleiner
  Schrift; nach dem Endspiel nur der Pokalsieger.
- **Pokal in Zahlen** (`/dfb/saison`, Vorlage der Saisonseite mit `page.cup`): nur, was im K.-o.
  trägt — häufigste Ergebnisse, Tore der besonderen Art, die größte Aufholjagd (ohne Vereinsbalken,
  Punkte gibt es im Pokal nicht), Torminuten mit eigenem Fenster 91.–120. und „Verlängerung und
  Elfmeterschießen" als gestreifte Liste (`.cup-decisions`). Ohne Tabelle, Serien, Vorjahr,
  Kreuztabelle und Heimvorteil; die Sprungmarken folgen.
- **Nations-League-Seite** (Gruppen): oben die Bühne nur mit „Mein Verein" und dessen Spiel am
  Spieltag (Pfeile blättern durch den Spieltag aller Gruppen), darunter zwei Spalten wie die Pokalseite. Gruppentabellen mit Zonen
  (Platz 1–2 Viertelfinale `zone-top`, Platz 3 Relegation `zone-bottom-playoff`, Platz 4 Abstieg in
  Liga B `zone-bottom`) und Schlüssel darüber (`.group-legend`), Spalte „Noch möglich" („1.–3.",
  „2. fest") und darüber eine Zeile mit dem Entschiedenen (`.group-lead`). Auf dem Telefon entfallen
  S/U/N und Tore, damit „Noch möglich" ohne Wischen sichtbar bleibt. Leiste: Titelverteidiger mit
  seinem Weg durch die Endrunde (`.holder-path`), die ersten fünf Torjäger, Gruppenspiele, Tore, Tore
  je Spiel.
- **Champions League: Saison in Zahlen** (`/ucl/saison`, dieselbe Vorlage): Tabellenabschnitte
  („Rechnerisch noch möglich" mit Platz 8 · Achtelfinale und Platz 24 · Play-offs, Restprogramm) aus
  der Ligaphase, alle übrigen Zahlen aus der ganzen Ausgabe; „Verlängerung und Elfmeterschießen" und
  das Fenster 91.–120. erst, wenn K.-o.-Spiele beendet sind. Ohne Kreuztabelle (36 Vereine, je acht
  Spiele) und ohne Vorjahr (das Feld wechselt jedes Jahr). Die Abschnitte schalten danach, was die
  Seite hat, nicht nach dem Wettbewerb.
- **Spielseite: der Spielkopf** (`.scoreboard`, `.board-ai`, `.board-verdict`): gestreifter Rasen
  mit Seitenlinie und zwei Strafräumen als Rahmen; Wappen auf weißer Scheibe, Namen und Ergebnis in
  Display-Schrift 800. Unter einer Kreidelinie eine KI-Zeile — KI-Plakette, Richtwert und Tendenz
  links, Wahrscheinlichkeitsbalken mit Beschriftung in der Mitte, nach Abpfiff rechts das Urteil als
  lila Pille (gefüllt = getroffen, Umriss = daneben). Darunter links die Begründung offen (drei Bewerter als Karten,
  Prognostiker und Prüfer in einer Karte), dann Form und Duelle; rechts die Tabelle vor dem
  Spieltag (`.match-rail`), die beiden Mannschaften der Begegnung auf `--zone` hervorgehoben.
  K.-o.-Spiele haben keine Tabelle und damit keine rechte Spalte.

- **Seite nicht gefunden** (`.not-found`): jede Adresse, die es nicht gibt, endet auf einer Seite
  mit Navigation, Suchfeld und „Zum aktuellen Spieltag" (Status 404) — nie auf der leeren Fehlerseite
  des Browsers. API und htmx-Fragmente bekommen weiter ein schlichtes 404.
- **Tippziele**: auf dem Telefon (bis 720 px) und überall, wo der Zeiger ein Finger ist
  (`pointer: coarse`), ist jedes Bedienelement mindestens 44 px (2,75 rem) hoch — Segmente,
  „Mehr zum Spieltag" und seine Links, Schaltflächen, Reiter, Wegweiser, Kopfzeilen-Schalter
  (Lupe, „Mein Verein", Darstellung quadratisch gleich groß), Fußzeilen-Links. Links im Fließtext
  und dichte Datenzellen (S/U/N-Kacheln, Kreuztabelle, Vereinsnamen in Tabellen) behalten ihre
  Größe; dort trägt die Zeile das Tippziel. Mit Maus auf dem Desktop bleibt alles kompakt.
- **Zum Inhalt** (`.skip-link`): erster Tab-Stopp jeder Seite, unsichtbar bis zum Fokus, springt
  hinter die Navigation auf `<main id="inhalt">`.

- **Fußzeile und Hilfe**: kompakter Projektname, Links zu Hilfe & Dokumentation, Quellen,
  GitHub, Seitenanpassung und Rechtlichem; Datenstand und Versionsstempel bleiben sichtbar.
  Links sind unterstrichen und erhalten kleine, dekorative Icons neben dem Text.
  Ausführliche Quellenangaben und die Methode stehen auf der vorhandenen Erklärseite. Kein neuer
  Hauptnavigationsreiter. Ein Inhaltsverzeichnis aus normalen Sprunglinks erschließt die Dokumentation.
  Dokumentationslinks öffnen bei aktivem JavaScript einen nativen Dialog mit Schließen und
  „Als Seite öffnen“. Die eigenständige URL bleibt direkt erreichbar und indexierbar. Der
  KI-Ablauf ist als verbundenes Flussdiagramm mit parallelen Bewertern und Prüfschleife dargestellt.

## Sprache im UI

Deutsch, Sie-freie Sachsprache („Vorschau erstellen", nicht „Jetzt starten!"). Aktive
Verben auf Schaltflächen, derselbe Begriff über den ganzen Weg (Schaltfläche „Vorschau
erstellen" → Fortschritt „Vorschau wird erstellt" → Karte „KI-Vorschau"). Leere Zustände
sagen, was fehlt und was als Nächstes geht („Noch kein Tor in dieser Saison."). Keine
Quoten, keine Wettsprache.

## Was wir bewusst nicht tun

- Keine Anzeigetafel-Optik: keine LED- oder Klappziffern, kein Sekunden-Countdown, keine Laufschrift.
- Keine Karten-Kits mit identischen Kacheln und Schatten; Datenlisten stehen auf Mähstreifen.
- Keine Emojis, keine Illustrationen, keine Stock-Fotos.
- Keine weichen Farbverläufe, keine Glaseffekte. Erlaubt sind nur harte Bänder (Mähstreifen), auch
  wenn sie technisch als `repeating-linear-gradient` gezeichnet werden.
- Keine Schriften von fremden Servern.
