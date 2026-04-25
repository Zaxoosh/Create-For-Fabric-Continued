# Minecraft 26.1.2 Porting Notes

Status: in progress. This branch is not releasable yet.

## Completed

- Installed local Temurin JDK 26 at `C:\Users\zaxoo\Documents\New project\.tools\jdk-26`.
- Kept Temurin JDK 25 as the active build JDK because Fabric's 26.1 toolchain requires Java 25 and Gradle 9.4 currently runs cleanly there.
- Updated Gradle wrapper to 9.4.0.
- Switched to the new unobfuscated Fabric Loom plugin for Minecraft 26.1+.
- Updated core dependency line to Minecraft 26.1.2, Fabric Loader 0.19.2, Fabric API 0.146.1+26.1.2, and Forge Config API Port 26.1.3.
- Removed old mapping configuration and converted access wideners to the `official` namespace.
- Reworked local buildSrc helpers for the no-remap Loom task model.
- Disabled optional compat dependencies temporarily so core modules compile first.
- Applied first-pass mechanical Minecraft namespace renames, including `ResourceLocation` to `Identifier`, minecart/boat/cow/sheep/equine package moves, render type package moves, and Java 25 build settings.

## Current Blockers

- Access wideners still target removed or relocated members in Registrate/Create.
- Milk has particle, cauldron, item-use, and Fabric API integration changes to port.
- Porting Lib has renderer/model/package moves and removed classes to replace.
- Flywheel has rendering API changes to port.
- Create itself has not yet reached full compilation because dependency modules still fail first.

## Verification

Latest attempted command:

```powershell
$env:JAVA_HOME='C:\Users\zaxoo\Documents\New project\.tools\jdk-25'
$env:Path="$env:JAVA_HOME\bin;$env:Path"
.\gradlew.bat build
```

Result: build reaches module compilation and fails on 26.1.2 API migration errors.
