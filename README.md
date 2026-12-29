# PedestrianTrafficDSL

A domain-specific language (DSL) for a smart pedestrian crossing (zebra crossing), built for the Model-Driven Software-Engineering course at TU Ilmenau (Group_09: Muhammad Hassan Iqbal, Ikhlaq Ahmad Makki).

Instead of writing Arduino code by hand, the system structure (board, components, pins, wiring) and behaviour (traffic states, signal outputs, transitions) are modelled graphically. Arduino code is generated from the model and tested in the Wokwi simulator.

## Projects

| Project | Contents |
|---|---|
| `PedestrianTrafficDSL.metamodel` | Ecore metamodel (12 classes, 2 enums) with generated model/edit/editor code |
| `PedestrianTrafficDSL.design` | Sirius viewpoint with Structure Diagram and Behavior Diagram, creation tools and validation rules |
| `PedestrianTrafficDSL.example` | Example model `ZebraCrossingSystem.metamodel` and generated `ZebraCrossingSystem.ino` |
| `PedestrianTrafficDSL.generator` | Acceleo generator (`generate.mtl`, `Generate.java`) producing the Arduino sketch |

## Example: ZebraCrossingSystem

- Hardware: Arduino Uno; PedestrianButton on D2 (DIGITAL_IN); GreenLED D8, YellowLED D9, RedLED D10, Buzzer D11 (DIGITAL_OUT)
- States: VehicleGreen (initial) -> button press -> VehicleYellow (2000 ms) -> PedestrianWalk (5000 ms, red LED + buzzer) -> back to VehicleGreen
- Both diagrams validate with 0 problems (5 semantic validation rules)

## How to run

1. Import the four projects into Eclipse with Sirius and Acceleo installed.
2. Run `PedestrianTrafficDSL.design` as an Eclipse Application to open the runtime workbench with the example model.
3. To regenerate code, run the `Generate` launch configuration in `PedestrianTrafficDSL.generator` (Java Application, model `ZebraCrossingSystem.metamodel`, target `PedestrianTrafficDSL.example`).

## Simulation

Wokwi project: https://wokwi.com/projects/484774473847723009

Full cycle verified: green on, button press, yellow for 2 s, red + buzzer for 5 s, back to green.

## Documentation

See the project documentation PDF in this repository.
