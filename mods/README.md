# ReachTweaker – Minecraft Fabric Mod

Angriffsreichweite pro **Waffenkategorie** per Schieberegler einstellen.  
Kompatibel mit **Minecraft 1.21.4** und dem **Modrinth Launcher**.

## Kategorien

| Kategorie   | Gilt für                              |
|-------------|---------------------------------------|
| Bloße Hand  | Kein Item in der Hand                 |
| Schwert     | Alle Schwerter                        |
| Axt         | Alle Äxte                             |
| Spitzhacke  | Alle Spitzhacken                      |
| Schaufel    | Alle Schaufeln                        |
| Hacke       | Alle Hacken                           |
| Dreizack    | Dreizack                              |
| Keule       | Keule (Mace)                          |
| Sonstiges   | Alle anderen Items                    |

## Voraussetzungen

- Minecraft 1.21.4
- Fabric Loader ≥ 0.16.9
- Fabric API 0.110.0+1.21.4
- Java 21

## Installation (Modrinth Launcher)

1. Fabric 1.21.4-Profil anlegen
2. Fabric API installieren
3. `reachmod-1.0.0.jar` in den `mods`-Ordner legen
4. Starten – Taste `R` öffnet das Menü (in Tastenbelegungen änderbar)

## Bauen

```bash
./gradlew build
# → build/libs/reachmod-1.0.0.jar
```

## Bedienung

| Aktion | Standard |
|---|---|
| Menü öffnen | `R` (änderbar unter Optionen → Tastenbelegungen → ReachTweaker) |
| Wert ändern | Schieberegler ziehen (0.5 – 20.0 Blöcke) |
| Speichern | „Speichern & Schließen" oder ESC |
| Reset | „Alle zurücksetzen" |
