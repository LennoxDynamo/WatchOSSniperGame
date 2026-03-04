# Wear OS Laser-Saber Minigame (Prototype)

Dieses Projekt ist jetzt als **Android-Studio-Projekt** vorbereitet, damit du es direkt testen kannst.

## Was das Spiel macht
- Du steuerst ein **Laserschwert** mit der **Lünette/Krone**.
- **Zufällige Blöcke** fliegen auf die Mitte zu.
- Wenn dein Schwertwinkel beim Eintreffen passt, steigt der Score.

## In Android Studio ausprobieren
1. **Android Studio starten** (aktuelle Version, z. B. Koala oder neuer).
2. **Open** wählen und den Ordner `WatchOSSniperGame` öffnen.
3. Warten, bis Gradle-Sync fertig ist.
4. Einen Wear-OS-Emulator anlegen:
   - `Tools` → `Device Manager` → `Create Device` → Kategorie **Wear OS**
   - z. B. "Wear OS Small Round"
5. Emulator starten.
6. In der Run-Konfiguration `app` auswählen und auf **Run ▶** klicken.

## Steuerung
- Dreh die Maus am Emulator über die Krone/Lünette (oder Hardwarekrone auf echter Uhr), um das Schwert zu drehen.

## Wichtige Dateien
- `settings.gradle.kts`
- `build.gradle.kts`
- `app/build.gradle.kts`
- `app/src/main/AndroidManifest.xml`
- `app/src/main/java/com/example/watchossnipergame/MainActivity.kt`
- `app/src/main/java/com/example/watchossnipergame/LaserSaberGame.kt`
