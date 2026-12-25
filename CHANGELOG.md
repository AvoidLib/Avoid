**🧧 Supported Versions:**
- 25w10a *[TS]*
- 1.21.5
- 1.21.8
- 1.21.10
- 1.21.11 *[LTS]*
- 26.1 *[LTS]*
- 26.1.1 & 26.1.2
- 26.2
- 26.3
- 26.4
- 26.4.1

**🔌 Supported ModLoaders:**
- Fabric
- Forge
- NeoForge
- Sponge
- Paper

*<u><font color="#aa5500">legend:</font></u> <font color="#ffaa00">| 🪶 feature | 🪲 bugfix | 🪰 code style | 💽 update | ⚡ performance | 🐞 patch |</font>*

**🪵 Changelog:**
- [Entity API] #{ getHurtSound, getDeathSound }(...)
- Client Splash Text Event
- Expose EntityConstructor out of impl
- Fix MC 1.21.5 textured renderlayers
- Fix MC 1.21.5 matrixstack non-referentiality
- Implement Player#raycast on 1.21.10
- [Custom Payload API] Sender specifying
- [Entity API] #hasTag([String] tag)
- [Entity API] #lookAt(...)
- [Entity API] Recommend #uuidstr() in place of #uuidString()
- [Entity API] Entity Tasks
- [Entity API] #move([IVect3] offset)
- [Entity API] #getSpeed()
- [Entity API] #teleport([IVect3] position)
- Coordinate conversion methods
- [Entity API] #jump(), #isOnGround()
- [Entity API] #raycast([float] distance)
- [Entity API] #removeAllTasks()
- [Server Entity] Damage Event
- Recommend getters instead of fields in ServerEntityInteractEvent
- [Custom Payload API] Fix primitive network fields controller creation
- Fix null-handling in DamageNative#convert (or rather the lack of it)
- [World API] #isSolid([BlockPos] pos)
- Fix BlockData-related crashes
- Customizable shadow offset
- Render Hotbar Event
- [Annotation Config API] Write null-handling
- [Annotation Config API] Read null-handling
- Fix ClientJoinServerEvent never firing
- Fix ClientRespawnEvent on MC <=1.21.8
- Client Open To LAN Event
- [Client] Language Change Event
- [Annotation Config API] Fix primitive writing
- Scoreboard API
- Throw on loading fails in ModLoad
- [Annotation Config API] ArrayList support
- [Entity API] #{ getYaw, getPitch }()
- [World API] #spawn([Entity] entity)
- [Server Player] Quit Event
- [Server Player] Join Event
- Fix ScreenOpenEvent firing on `null`
- Narrator API
- [Sound API] Sounds.play([ClientSound] sound)
- Remove (useless) player caching on Paper
- Perform bukkit->mc player conversion with reflection

**🐙 GitHub: https://github.com/AvoidLib/Avoid**<br/>
**📚 Wiki: https://github.com/AvoidLib/Avoid/wiki**<br/>
