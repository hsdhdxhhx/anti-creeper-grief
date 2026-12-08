AntiCreeperGrief gives you granular mob griefing protection on Paper 1.21+ servers without turning off `/gamerule mobGriefing`. Villagers keep farming, sheep keep eating grass, and you choose exactly which mobs cannot break blocks.

## Features

- Block creeper terrain damage while keeping explosion damage and knockback to entities (configurable).
- Block endermen from picking up or placing blocks.
- Block ghast fireball, wither, wither skull, and ravager block destruction.
- Separate toggles for mob and player farmland trampling.
- Per-world opt-out list (`disabled-worlds`).

## Commands and Permissions

| Command | Description | Permission | Default |
| --- | --- | --- | --- |
| `/anticreeper status` | Display active protection toggles and disabled worlds | `anticreeper.admin` | `op` |
| `/anticreeper reload` | Reload `config.yml` | `anticreeper.admin` | `op` |

## Default `config.yml`

```yaml
prevent-creeper-block-damage: true
keep-creeper-entity-damage: true
prevent-enderman-pickup: true
prevent-ghast-block-damage: true
prevent-wither-block-damage: true
prevent-ravager-block-break: true
prevent-farmland-trample-mobs: true
prevent-farmland-trample-players: false
disabled-worlds: []
```

## Requirements

- Paper / Purpur 1.21+
- Java 21+

## Support

If this plugin is useful to your server, you can donate via Bitcoin:
`bc1qs80pt6h38dfefuq058tmclzxmm9fmlzqqzmyqy`
