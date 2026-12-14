# HinuroItems 1.1.0

Plugin source project for Paper 1.21.11 / Java 21.

## Build
Install Maven 3.9+ and JDK 21, then run in this folder:

```bash
mvn clean package
```

The plugin JAR will be created in `target/HinuroItems-1.1.0.jar`. Paper API is a provided dependency and is not bundled.

## Commands
- `/hi create <id>` — create a custom item from the item in your main hand.
- `/hi edit <id>` — open the GUI editor.
- `/hi give <id> <player>` — give an item.
- `/hi list` — list item IDs.
- `/hi reload` — reload item YAML files.

## Triggers
`OFFHAND_SHIFT`, `RIGHT_CLICK`, `LEFT_CLICK`, `SNEAK`. Configure one or more under `triggers:`. The GUI accepts a comma-separated list.

## Actions
An item can have multiple entries in `actions:`:
- `POTION`: `effect`, `amplifier` (0-based), `duration` (seconds)
- `SOUND`: `sound` (Bukkit Sound enum)
- `MESSAGE`: `text`
- `TITLE`: `title`, `subtitle`
- `COMMAND`: `command` (runs as console; `%player%` is replaced)

Items are stored in `plugins/HinuroItems/items/*.yml`.
