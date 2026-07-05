## Sand Simulator
- This project implements simple falling-sand particle simulator written in plain Java.
- Click to drop particles of "sand" that pile up and settle based on basic rules.

![Demo](demo.gif)

### How it works

- Screen is a grid of 128 x 96 cells (8px each).
- Game loop runs at 120 FPS in its own thread, updating particle positions and repainting each frame.
- Each particle tries to fall straight down. If the cell below is occupied, it randomly tries to slide down-left or down-right instead. If neither is free, the particle settles permanently.
- A small random chance to refuse a diagonal move gives sand more "thickness" instead of forming perfect pyramids.

### Controls

| Input          | Action                                   |
|----------------|-------------------------------------------|
| `Left click/drag`| Spawn particles at the cursor            |
| `C`            | Cycle particle color (white → red → green → cyan) |

### Project structure

```
src/
  App.java           entry point, creates the window
  GamePanel.java     game loop, grid state, rendering
  Particle.java      single particle behavior (falling logic)
  MouseHandler.java  mouse input
  KeyHandler.java    keyboard input
```

### Running it

Requires a JDK (8+) and a display (this is a desktop Swing app, not headless).

```bash
cd src
javac -d ../bin *.java
cd ../bin
java App
```

### TODOs

- Variable particle speed (particle accelerates as it falls down - better gravity simulation)
- Shapes formed by particles on key press (e.g. circle, L-shape, square)
