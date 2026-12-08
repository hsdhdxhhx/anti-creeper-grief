# AntiCreeperGrief

AntiCreeperGrief provides per-mob griefing protection for Paper 1.21+ servers without needing `/gamerule mobGriefing false`, so villagers can still farm and sheep can still eat grass.

## Features

- Prevent creeper explosions from breaking blocks while optionally keeping entity damage and knockback.
- Prevent endermen from picking up or placing blocks.
- Prevent ghast fireballs, withers, wither skulls, and ravagers from breaking or igniting blocks.
- Optional farmland trample protection for mobs and players separately.
- Per-world exclusion list via `disabled-worlds`.

## Commands and Permissions

| Command | Description | Permission | Default |
| --- | --- | --- | --- |
| `/anticreeper status` | Show current protection settings and disabled worlds | `anticreeper.admin` | `op` |
| `/anticreeper reload` | Reload `config.yml` from disk | `anticreeper.admin` | `op` |

## Default Configuration

```yaml
# AntiCreeperGrief configuration

# Prevent creepers from breaking blocks when exploding
prevent-creeper-block-damage: true

# Keep creeper explosion damage and knockback to entities when block damage is prevented
keep-creeper-entity-damage: true

# Prevent endermen from picking up or placing blocks
prevent-enderman-pickup: true

# Prevent ghast fireballs from destroying or igniting blocks
prevent-ghast-block-damage: true

# Prevent withers and wither skulls from breaking blocks
prevent-wither-block-damage: true

# Prevent ravagers from breaking leaves and crops
prevent-ravager-block-break: true

# Prevent non-player mobs from trampling farmland
prevent-farmland-trample-mobs: true

# Prevent players from trampling farmland
prevent-farmland-trample-players: false

# Worlds where AntiCreeperGrief is disabled
disabled-worlds: []
```

## Requirements

- Paper or Purpur 1.21+
- Java 21+

## Support

If this plugin is useful to your server, you can donate via Bitcoin:
`bc1qs80pt6h38dfefuq058tmclzxmm9fmlzqqzmyqy`
