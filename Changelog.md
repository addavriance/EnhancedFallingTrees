# Version 0.8.1 Changelog

## New Features
- Added Minecraft 26.3 support on Fabric, Forge, and NeoForge.

## Bug Fixes
- Fixed players being disconnected when joining a dedicated Forge server. The server now registers the packet it uses to send the mod's settings to clients.
- The Forge fix is included for Minecraft 1.21.1, 1.21.11, 26.1.2, 26.2, and 26.3.

# Version 0.8.0 Changelog
## New Features
- Falling trunks can damage and knock back entities, while leaves push them gently. Configure these effects in the new Physics category.
- Added an option to fell trees made from mixed logs and leaves.
- Added HT's TreeChop compatibility: trees chopped through with TreeChop use the falling animation.
- Added paxels to the default tree-felling tool filter.

## Improvements
- Falling tree positions now stay in sync between the server and clients, and flowing water gently shakes trees instead of carrying them away.

## Bug Fixes
- Fixed a Fabric dedicated server startup crash caused by loading client networking classes.
- Fixed falling trees disappearing when their chunks unload.
- Fixed common configuration changes requiring a world rejoin in singleplayer.

# Version 0.7.1 Changelog
## New Features
- Added a setting to drop all tree loot on a single block instead of spreading it along the trunk.
- Added Jade integration so falling tree entities no longer show a generic tooltip.
- Added a configurable tool filter for tree felling, allowing items or item tags to be whitelisted or blacklisted, matching the existing log and leaves filter system.

## Improvements
- Removed Architectury API as a runtime dependency.
- Forge builds rely on a community-maintained Cloth Config Forge port (published under the slug cloth-config-forge on both Modrinth and CurseForge), since official Forge builds of Cloth Config were discontinued after 1.21.3.

## Bug Fixes
- Fixed leaf particles using the wrong texture initialization, which could cause them to render or animate incorrectly.
- Fixed a ConcurrentModificationException crash related to tracking tree blocks.
- Fixed a crash that could occur after continuously breaking trees, caused by unsafe iteration during tree-cache cleanup.
- Fixed fences and similar blocks staying visually connected after the tree they were attached to was felled.
- Fixed the game crashing on startup with NeoForge due to a missing client-side network handler for the config sync packet.

# Version 0.6.0 Changelog
## New Features
- Added custom cutting/mining speed setting to fine-tune tree falling mechanics.
- Restructured block and general rendering system for better performance and visual quality.

## Improvements
- Improved tree entity handling and client-side particle system for better visualization.
- Enhanced leaves gathering algorithm for more accurate tree detection.
  > This should make tree detection more reliable and prevent unwanted blocks from being included.
- Restructured rendering components for smoother animations and better performance.

## Bug Fixes
- Fixed "maxTreeDistance" setting not working properly
  > Now the setting correctly limits the distance for tree block detection.
- Fixed "Required tool" setting functionality
  > Previously trees wouldn't fall at all. Now they correctly fall only when cut with appropriate tools.
- Fixed wrong/inverted leaf color displaying in certain scenarios.
- Fixed satiety consumption calculation based on tree height instead of total block count.
  > Now hunger cost is calculated based on the total number of tree blocks, making manual tree cutting more resource-efficient compared to using tools (trades durability cost for hunger points).
- Fixed late loading of particles causing errors on Forge.
- Fixed Fabric server crash on startup related to particle systems.

# Version 0.5.0 Changelog

## New Features
- Added a setting for the tree block count limit. Now you can set a limit on the number of blocks in the X or Z axis if a tree is too big.
  > This may be helpful if a tree is accidentally connected to a large building made of logs. (This doesn't save the whole building, but most of it.)

## Improvements
- Enhanced the method for defining leaf color. Leaf particles now have the correct color.
- Improved the bounce animation. The bounce height now depends on the length (angle) of the falling tree.
- Improved tree and leaf detection algorithms.

## Bug Fixes
- Fixed new tree sounds that were incorrectly assembled.
- Fixed a client crash issue that occurred when a tree fell on water-logged blocks (leaves, mangrove roots, etc.).
- Fixed a bug where item drop and leaf particles appeared in the wrong location if the tree was moved.

# Version 0.2.4 Changelog
## New Features
- Added advanced animation configuration for all falling objects
  > Now you can customize animation settings separately for trees, cacti, bamboo, and chorus plants.
- Added Russian language support for configuration menu.
- Added enhanced tree physics simulation for more realistic behavior.
- Added disappearing particles for fallen trees.
- Added unique sound effects for cactus and bamboo falling.

## Improvements
- Enhanced physics system for more natural tree falling mechanics.
  > Trees now react more realistically to terrain and obstacles.
