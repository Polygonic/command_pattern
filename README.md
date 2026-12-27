# Smart Home Automation

## Problem Statement

Imagine you're building a smart home automation system where various devices (lights, thermostat, music player, etc.) can be controlled remotely using a central hub or app. Each device has different functionalities, but you want to create a unified and flexible control mechanism.

Design a system that allows you to control multiple smart home devices with ease. Your goal is to create a solution where:

- You can control a variety of devices from a central hub or app, sending commands like "Turn On," "Turn Off," "Increase Temperature," "Decrease Volume," etc.
- Each device has unique actions associated with these commands. For example, turning on the lights might involve changing their brightness level, while turning on the music player may involve playing a specific playlist.
- New devices can be seamlessly integrated into the system without modifying existing code. You want to ensure that adding a new device doesn't require changes to the central control logic.
- Devices can be controlled without the central hub or app needing to understand the internal workings of each device. It should send high-level commands without needing low-level details.

Your challenge is to apply a design pattern that provides a flexible and scalable way to control a variety of smart home devices, ensuring that new devices can be added without disrupting the existing system's functionality.

## UML Class Diagram

```mermaid
classDiagram
    class Command {
        <<interface>>
        +execute() void*
    }

    class CentralHub {
        -command : Command
        +setCommand(command : Command) void
        +pressButton() void
    }

    class Light {
        +turnOn() void
        +turnOff() void
    }

    class Thermostat {
        +increaseTemperature() void
    }

    class MusicPlayer {
        +turnOn() void
        +decreaseVolume() void
    }

    class LightOnCommand {
        -light : Light
        +LightOnCommand(light : Light)
        +execute() void
    }

    class LightOffCommand {
        -light : Light
        +LightOffCommand(light : Light)
        +execute() void
    }

    class IncreaseTemperatureCommand {
        -thermostat : Thermostat
        +IncreaseTemperatureCommand(thermostat : Thermostat)
        +execute() void
    }

    class MusicOnCommand {
        -musicPlayer : MusicPlayer
        +MusicOnCommand(musicPlayer : MusicPlayer)
        +execute() void
    }

    class DecreaseVolumeCommand {
        -musicPlayer : MusicPlayer
        +DecreaseVolumeCommand(musicPlayer : MusicPlayer)
        +execute() void
    }

    class Main {
        +main(args : String[]) void$
    }

    LightOnCommand ..|> Command
    LightOffCommand ..|> Command
    IncreaseTemperatureCommand ..|> Command
    MusicOnCommand ..|> Command
    DecreaseVolumeCommand ..|> Command

    CentralHub --> "1" Command

    LightOnCommand --> "1" Light
    LightOffCommand --> "1" Light
    IncreaseTemperatureCommand --> "1" Thermostat
    MusicOnCommand --> "1" MusicPlayer
    DecreaseVolumeCommand --> "1" MusicPlayer

    Main ..> CentralHub : uses
    Main ..> Light : creates
    Main ..> Thermostat : creates
    Main ..> MusicPlayer : creates
    Main ..> LightOnCommand : creates
    Main ..> LightOffCommand : creates
    Main ..> IncreaseTemperatureCommand : creates
    Main ..> MusicOnCommand : creates
    Main ..> DecreaseVolumeCommand : creates
```
