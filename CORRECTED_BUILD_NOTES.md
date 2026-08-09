# AncientRelics corrected build

This package is based on the uploaded AncientRelics-FULL-FINAL(1).zip source.

Corrected in source:
- Earth relic attribute binding is idempotent; repeated joins no longer stack +2 hearts.
- Relic powers are active only while the relic is physically in the owner's main/offhand inventory.
- Ender Chest storage is supported and deactivates powers.
- Relic is normalized to exactly one physical copy for its owner.
- Vanilla death drops cannot duplicate relics.
- Relic drops only when the dead owner has a player killer.
- Non-player/environmental deaths preserve ownership and restore the relic after respawn.
- Right-clicking a relic cancels vanilla item placement/use.
- Relics are blocked from ordinary container transfers and hopper movement.
- Pickup no longer adds a second copy after binding.

Important:
- This source package must be compiled by GitHub Actions before installing the resulting JAR.
- Do not keep two AncientRelics JARs in the server plugins folder.
