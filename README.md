# Animal Feeding Trough (26.4 port)

Unofficial Minecraft 26.4 Fabric port of [Animal Feeding Trough](https://github.com/Slexom/animal-feeding-trough) by Slexom, with a trough for every wood built in. The variants are based on the idea of [More Feeding Trough Variants](https://github.com/pnk2u/More-Feeding-Trough-Variants) by pnku.

Put food in a trough and animals that like it walk over, eat and breed. Hoppers can fill it. Troughs also collect experience orbs while no player is near: sneak and right-click with an empty hand to take it.

## Troughs

- 13 vanilla woods: oak, spruce, birch, jungle, acacia, dark oak, mangrove, cherry, pale oak, poplar, bamboo, crimson and warped.
- 10 Cluttered woods, when Cluttered is installed: willow, flowering willow, poplar, flowering poplar, crabapple, flowering crabapple, sycamore, fluorescent maple, blue mushroom and red mushroom.
- Craft 5 slabs of one wood in a U shape. Any wooden trough crafts into the original look.
- The wood troughs use each wood's own plank texture, so they follow your resource pack.

Install on the server and every client. Needs Fabric API.

## Changes from the original

- Ported from the 26.2 source to 26.4 (Fabric only).
- The trough is saved every time an animal eats.
- Frogs keep their separate land and water behavior, so they breed again (the original removed the rule that switches between them).
- Goats, camels, frogs, axolotls and armadillos look for troughs through nearby block entities instead of checking every position around them.

## Licenses

Original mod: CC0-1.0 in its repository (MIT on Modrinth), see `LICENSE`. More Feeding Trough Variants: MIT, see `LICENSE-More-Feeding-Trough-Variants`.
