# Wear OS Laser-Saber Minigame (Prototype)

Dieses Projekt ist als **Android-Studio-Projekt** vorbereitet.

## Was das Spiel macht
- Du steuerst ein **Laserschwert** mit der **Lünette/Krone**.
- **Zufällige Blöcke** fliegen auf die Mitte zu.
- Wenn dein Schwertwinkel beim Eintreffen passt, steigt der Score.

## In Android Studio starten (inkl. Run Configuration)
1. **Android Studio öffnen**.
2. **Open** klicken und den Ordner `WatchOSSniperGame` auswählen.
3. Warten, bis der **Gradle Sync** komplett fertig ist.

### Wear-Emulator erstellen
1. `Tools` → `Device Manager`.
2. `+` → `Create Device`.
3. Kategorie **Wear OS** wählen (z. B. *Wear OS Small Round*).
4. Ein aktuelles System-Image herunterladen (falls nötig) und Finish.

### Run Configuration richtig einstellen
1. Oben rechts im Dropdown neben dem Play-Button auf **Edit Configurations...**.
2. Auf `+` klicken → **Android App**.
3. Name z. B. `app`.
4. Bei **Module** unbedingt **`app`** auswählen.
5. Launch Option: **Default Activity**.
6. Mit **OK** speichern.

### App starten
1. Oben in der Toolbar als Zielgerät deinen **Wear OS Emulator** auswählen.
2. Neben der Run Configuration `app` auf **Run ▶** klicken.
3. Falls ein Dialog kommt: `Allow USB debugging`/`Pairing` bestätigen (bei echter Uhr).

## Wenn `app` nicht im Run-Dropdown auftaucht
- Prüfe, ob links im Projektfenster ein Modul `app` existiert.
- `File` → **Sync Project with Gradle Files**.
- `Build` → **Rebuild Project**.
- Notfalls Android Studio neu starten.

## Steuerung im Spiel
- Krone/Lünette drehen (Emulator oder echte Uhr), um das Schwert zu drehen.

## Wichtige Dateien
- `settings.gradle.kts`
- `build.gradle.kts`
- `app/build.gradle.kts`
- `app/src/main/AndroidManifest.xml`
- `app/src/main/java/com/example/watchossnipergame/MainActivity.kt`
- `app/src/main/java/com/example/watchossnipergame/LaserSaberGame.kt`
