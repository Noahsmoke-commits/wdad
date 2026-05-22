# ReachTweaker bauen – ohne Java Installation

## Einmalige Einrichtung (~5 Minuten)

### Schritt 1 – GitHub Account erstellen
Falls noch nicht vorhanden: https://github.com/signup (kostenlos)

### Schritt 2 – Neues Repository erstellen
1. Auf https://github.com/new gehen
2. Repository name: `reachmod`
3. Auf **"Create repository"** klicken

### Schritt 3 – Dateien hochladen
1. Auf der leeren Repository-Seite auf **"uploading an existing file"** klicken
2. Den kompletten `reach-mod` Ordnerinhalt per Drag & Drop hochladen
   - Alle Dateien und Ordner auswählen (Strg+A im reach-mod Ordner)
   - In den Browser ziehen
3. Unten auf **"Commit changes"** klicken

### Schritt 4 – Build starten
1. Im Repository oben auf den Reiter **"Actions"** klicken
2. Links "Build ReachTweaker" auswählen
3. Rechts auf **"Run workflow"** → **"Run workflow"** klicken
4. Warten (~3-5 Minuten) bis der grüne Haken erscheint

### Schritt 5 – JAR herunterladen
1. Auf den fertigen Build-Job klicken
2. Unten unter **"Artifacts"** auf **"reachmod-1.0.0"** klicken
3. ZIP herunterladen → entpacken → `reachmod-1.0.0.jar` ist deine Mod!

## JAR installieren
Fertige JAR in den Modrinth Launcher mods-Ordner ziehen (siehe Hauptanleitung).
