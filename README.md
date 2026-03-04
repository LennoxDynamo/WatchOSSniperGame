# Wear OS Laser-Saber Minigame (Prototype)

Dieses Repository enthält einen einfachen Kotlin/Jetpack-Compose-Prototypen für ein Wear-OS-Spiel:

- Du steuerst ein **Laserschwert** über die **Lünette/Krone** (`onRotaryScrollEvent`).
- **Zufällige Klötze** fliegen aus unterschiedlichen Winkeln auf die Mitte zu.
- Wenn der Schwertwinkel beim Eintreffen passt, gibt es einen Treffer (Score +1).

## Kernlogik
- Spawn neuer Blöcke alle ~450ms mit zufälligem Winkel, Speed und Farbe.
- Bewegungs-/Kollisionsupdate mit ~60 FPS (`delay(16)`).
- Treffer über Winkelvergleich (`shortestAngleDistance`) nahe am Zentrum.

## Dateien
- `app/src/main/java/com/example/watchossnipergame/MainActivity.kt`
- `app/src/main/java/com/example/watchossnipergame/LaserSaberGame.kt`

> Hinweis: Dies ist ein leichtgewichtiges Grundgerüst. Für ein vollständiges Projekt fehlen absichtlich Gradle-Dateien/Manifest/Theme-Setup.
