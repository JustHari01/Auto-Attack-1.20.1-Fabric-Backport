# Auto Attack by John Adept for Fabric 1.20.1

Unofficial backport of [Auto Attack 3.1.1](https://github.com/JohannesGoodbye/Auto-Attack/tree/b7994571bab0b0da620df74d9a7920b090e89c1f). The upstream build and Modrinth release declare MIT. See LICENSE and NOTICE.

## Play

Install on the client with Fabric API, Loader 0.16.14+ and Java 17+. Bind the two toggles in Controls. Both start off. Use only in your own worlds or where server rules allow automation. Remove older Auto Attack versions before installing.

Aim at a mob within reach. The mod waits for attack cooldown. Rotation sweeps across a configurable arc. Players are excluded. The blacklist takes priority over the whitelist. Explicitly whitelisted mobs bypass the ordinary type and pet filters. Low durability protection defaults to 10 points remaining.

Edit config/auto_attack.json or install Mod Menu 7.2.2 and Cloth Config 11.1.136 for a settings screen.

## Build

Use JDK 21 and Gradle 8.14.3. Run gradle -b check.gradle clean runClient in an isolated checkout. Look for PASS config reload, durability, delay and rotation. Then run gradle clean build for the Java 17 jar. The release excludes test code.

The probe checks entity ID validation, defaults, configuration persistence and null input, durability boundaries, delay ranges and yaw motion. It exits before window creation. Actual combat, GUI and multiplayer have not been exercised.
