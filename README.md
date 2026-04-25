# Create For Fabric Continued

An unofficial Fabric continuation of Create for Minecraft 1.21-1.21.1.

This repository is based on the MIT-licensed `Create-UfoPort` work by vlad250906, which itself incorporates work from Create, Create Fabric, Porting Lib, Flywheel, Milk Lib, and Registrate Refabricated. This is not an official Create project.

## Usage

Install the generated JAR from `build/libs/` with:

- [Forge Config API Port](https://modrinth.com/mod/forge-config-api-port)
- [Fabric API](https://modrinth.com/mod/fabric-api)
- [Fabric Loader](https://fabricmc.net/use/installer/)

## Current Status

- Builds successfully for Minecraft 1.21-1.21.1.
- Latest confirmed official Minecraft Java release on 2026-04-25 is 26.1.2.
- Later Minecraft versions still need real porting work; this repository does not yet provide production-ready jars for every version up to 26.1.2.

## Building From Source

```powershell
$env:JAVA_HOME='C:\Program Files\Java\jdk-21.0.10'
$env:Path="$env:JAVA_HOME\bin;$env:Path"
.\gradlew.bat build
```

The release JAR is written to `build/libs/`.

## Code Used From

- [Create](https://github.com/Creators-of-Create/Create)
- [Create Fabric](https://github.com/Fabricators-of-Create/Create)
- [Create-UfoPort](https://github.com/vlad250906/Create-UfoPort)
- [Porting Lib](https://github.com/Fabricators-of-Create/Porting-Lib)
- [Flywheel](https://github.com/Engine-Room/Flywheel)
- [Milk Lib](https://github.com/TropheusJ/milk-lib)
- [Registrate Refabricated](https://github.com/Fabricators-of-Create/Registrate-Refabricated)
