# Changelog

More Faithful's releases, newest first. Each has its own version number, carried by its pack and server package, and
names the Faithful Library release whose mods are inside and the Still Faithful, Old Faithful and Pure Faithful releases
it's built on, each as those releases have them;
[the Faithful Library's changelog](https://github.com/studio-quire/faithful-library/blob/main/CHANGELOG.md) and
[Still Faithful's](https://github.com/studio-quire/still-faithful/blob/main/CHANGELOG.md) cover those. Entries say what a
player or server owner notices.

## 0.10.2 (2026-12-21)

On the Faithful Library 0.10.2 and Still Faithful 0.9.2, on Old Faithful 0.2.11 and Pure Faithful 0.1.8. Two reasons to
update: land and statistics that could be lost.

- From Pure Faithful 0.1.8: it fixes several ways a world could still lose land (a region file another
  program, such as cloud sync, is holding; a full disk; an old world's conversion) or a player what they carried.
- From the Faithful Library 0.10.2: **World Rules** can no longer cost you your statistics and achievements. New worlds
  here start with Bows Wear Out on, and once you'd worn out a bow, starting the game with World Rules switched off lost
  all of them. If you've worn out a bow and mean to turn World Rules off, play this version with it on first, until your
  statistics have saved (they do as you play, and when you leave a world).
- **Golems** (in High): a killed golem can't be stood up again by an iron ingot in the second it lies there, nor take a
  tool with it; and one with a hoe no longer wastes its seeds where it's too dark for a crop to stay.
- A world you've left no longer stays in memory until you close the game (from Wolf Packs and Golems), and a
  settings or rules file that can't be read for a moment no longer loses its other settings when you change one. The
  library's, Old Faithful's and Pure Faithful's changelogs have the detail.
- **Updating**: as before, copy your worlds and `.minecraft/config` from the old instance; your preset and the mods
  you turned on or off beyond it come with `config`. Copy `.minecraft/stats` too, which holds your statistics and
  achievements, and `.minecraft/options.txt`, your controls and the game's own options; our notes until now didn't say
  so. If you updated without `stats`, it's still in your old instance; copied in now, it replaces what you've earned
  since. From 0.8.0 or before, the new instance starts on High with every mod on (0.9.0's entry has the rest).

## 0.10.1 (2026-11-15)

On the Faithful Library 0.10.1 and Still Faithful 0.9.1, on Old Faithful 0.2.10 and Pure Faithful 0.1.7.

- When your mods don't match a server's, the screen saying so stalls less as it opens and at each resize of the
  window, most on a slow disk: it read every mod's file again for each mod it named, and now reads only those changed
  since.
- **Golems** (in High) look for work in less time and do the same work as before: a golem whose area holds much it
  can't get to no longer stalls every 20 seconds, the longer the more it can't reach, nor a guard with monsters in the
  caves under its area at every look. The library's changelog has the detail.
- From the Faithful Library 0.10.1: a server that can't start stops, where it stayed open with joining players stuck
  at Logging in (from a console window it waits for Enter so you can read why), and Make a Backup and Play no longer
  freezes the game while it zips a big world. The library's changelog has the detail.
- From Still Faithful 0.9.1, Old Faithful 0.2.10 and Pure Faithful 0.1.7: smaller stalls gone, in saving chunks while
  many blocks are waiting to update, in screens waiting on the statistics' background save and in big explosions'
  particles; saving no longer waits forever if the background saving ever stopped, and an unplugged display no longer
  brings a crash screen. Their changelogs have the detail.
- **Updating**: as before, copy your worlds and `.minecraft/config` from the old instance; your preset and the mods
  you turned on or off beyond it come with `config`. From 0.8.0 or before, the new instance starts on High with every
  mod on (0.9.0's entry has the rest).

## 0.10.0 (2026-11-14)

On the Faithful Library 0.10.0 and Still Faithful 0.9.0, on Old Faithful 0.2.9 and Pure Faithful 0.1.6.

- **Stars**, new in the pack and in every preset: the night sky's stars smaller or larger, dimmer or brighter, fewer
  or more, or none at all, on its page in **Options > More Faithful... > Mods...**. They start at their smallest, as
  bright as beta's and twice as many, and Beta on each setting gives beta's sky back. It's yours alone, so the server
  package hasn't got it, and it works on any server.
- **Dry Grass**, new in the pack and in every preset: grass in hot, dry land, which beta colours olive, in another
  shade (Green like grass elsewhere, Spring, Lush, Pale, Sage, Meadow or Golden), and the oak leaves there likewise in
  a setting of their own, on its page in **Options > More Faithful... > Mods...**. Both start at Sage; Beta on each
  gives beta's olive back. It's yours alone, so the server package hasn't got it, and it works on any server.
- From Still Faithful 0.9.0: water is lit smoothly while Smooth Lighting is on (**Smooth
  Water**, under Polish), where beta lit it a block at a time, so torchlight lay on a pond in squares. Shaded, the
  default, darkens it a little against a wall or a bank, as it does the ground; Even doesn't. Lava keeps beta's look.
  Still Faithful's changelog has the detail.
- From Still Faithful 0.9.0: cactus is lit smoothly while Smooth Lighting is on
  (**Smooth Cactus**, under Polish), where beta lit it a face at a time, flat beside the smoothly lit ground. Still
  Faithful's changelog has the detail.
- From Still Faithful 0.9.0: leaves stay on a tree within 6 blocks of its wood, as in later
  versions (**Leaf Reach**, under Polish), where beta's 4 let the tops of a big oak's leaf clusters fall once something
  near them was cut, dropping saplings and apples onto the tree. After a tree is cut down, golems' felling included,
  its leaves within 6 of another tree's wood now stay up. Still Faithful's changelog has the detail.
- From Still Faithful 0.9.0: fences join walls and other blocks beside them as in later
  versions (**Fence Joins**, under Polish), where beta's stood apart from anything but another fence. Still Faithful's
  changelog has the detail.
- From Old Faithful 0.2.9, through Still Faithful: leaves far off, at the edge of the land the game has
  loaded, no longer float on with nothing holding them or fall from a whole tree (**Distant Leaves**, under Fixes).
  Old Faithful's changelog has the detail.
- **Updating**: as before, copy your worlds and `.minecraft/config` from the old instance; your preset and the mods
  you turned on or off beyond it come with `config`. Stars and Dry Grass are in every preset, so they come on whichever
  yours is: set Stars' Size and Number, and Dry Grass's Grass and Leaves, to Beta for beta's sky and grass, or switch
  them off in the Mods menu. From 0.8.0
  or before, the new instance starts on High with every mod on (0.9.0's entry has the rest).

## 0.9.1 (2026-11-13)

On the Faithful Library 0.9.1 and Still Faithful 0.8.1, on Old Faithful 0.2.8 and Pure Faithful 0.1.6.

- **Golems**: a pickaxe golem levels ground with a lupin on it or beside it too, as it does ground under other flowers
  and grass; 0.9.0's left those blocks standing.
- When your mods don't match a server's, the screen saying which mods don't match, with **Match This Server's Mods**,
  stays up. Until now the server's answer could replace it at once with beta's plain "Disconnected by Server" screen,
  which says only that the mods don't match.
- Still Faithful 0.8.1 and Old Faithful 0.2.8 change nothing you'd notice in the pack or its server package, whose
  Faithful Core and Faithful Settings already go together.
- **Updating**: as before, copy your worlds and `.minecraft/config` from the old instance. From 0.9.0, your preset and
  the mods you switched on or off beyond it come with `config`; from 0.8.0 or before, the new instance starts on High
  with every mod on (0.9.0's entry has the rest).

## 0.9.0 (2026-11-13)

On the Faithful Library 0.9.0 and Still Faithful 0.8.0, on Old Faithful 0.2.7 and Pure Faithful 0.1.6.

- **Presets**: which mods are on is now one choice for the whole game, at the top of **Options > More Faithful... >
  Mods...**, where **Preset** steps through them a click at a time: **Simple** (World Rules, Item Repair, Wild
  Saplings, Wolf Packs, Snipping, Plain F3 and No Toasts: beta with a few comforts and nothing new to make), **Grounded** (every
  mod but Alchemy and Golems) and **High** (every mod), which a new install starts on. Each mod still has its own
  switch: turning one on or off makes the preset **Custom**, and choosing a preset again puts it back as it comes. Like
  the switches, a preset takes effect the next time you launch.
- **Golems**, new in the pack, in High: iron workers you make from two iron blocks and a Golem Core. Hand one a pickaxe,
  an axe, a hoe, a sword or a bow and it levels the land (what you've built of stone, sandstone or dirt too), fells and
  replants trees, keeps a wheat field, or fights monsters, at half your pace, inside four Boundary Poles or 16 blocks
  round where it stands, carrying what it gathers to a chest nearby, from which it also takes spare tools and iron to
  mend itself. They were first meant for a pack of their own above this one, High Faithful; that pack is this one's High
  preset now. The server package has it on, and refuses players without it.
- From Still Faithful 0.8.0, **Obsidian**: it mines as in 1.0, 9.4 seconds with a diamond pickaxe instead of 15, and
  250 seconds instead of 50 without one; Diamond Only, in its settings, keeps beta's 50. Still Faithful's changelog has
  the detail.
- From Old Faithful 0.2.7, through Still Faithful: pickaxes mine redstone ore fast. Old Faithful's changelog has the
  detail.
- **Updating**: copy your worlds and `.minecraft/config` from the old instance, as before. From this version on,
  `config` carries your preset and the mods you turned on or off beyond it: at the new version's first start the game
  sets its mods to them and, if that changes anything, the title screen asks you to restart once. From 0.8.0, which kept no preset, the new
  instance starts on High with every mod on, Golems among them: choose your preset in the Mods menu, switch off what you
  don't want, and restart the game before you open a world. A mod you added yourself (Wary Creepers, say) is switched
  on in the Mods menu once its jar is in `.minecraft/mods-library`, rather than by a line in `selection.txt`, which the
  game now keeps to your preset and switches. On a server: players need this version, as it refuses anyone without
  Golems; to run it without them, move `golems` out of `mods/` before the first start. The server README lists the
  jars each preset has.

## 0.8.0 (2026-11-12)

On the Faithful Library 0.8.0 and Still Faithful 0.7.1, on Old Faithful 0.2.6 and Pure Faithful 0.1.6.

- **Blue Flowers**: its flower is the Lupin now, redrawn, and its dye takes the place of lapis lazuli. A lupin makes two
  **Lupin Blue**, where the bluebell made light blue dye. Lupin Blue is beta's blue dye, the item that was Lapis
  Lazuli, with a new name and picture, as Rose Red and Dandelion Yellow are named for their flowers: it dyes wool and
  sheep and mixes as it always did, and light blue is Lupin Blue and bone meal, beta's own recipe. Lupins grow wild in
  Highland too, in new chunks: our name for the land beta calls Swampland, which in beta has no swamp in it (that came
  in later versions), only bare, steep, clover-green hills that occur beside the snow. Bonemeal on grass grows a lupin
  in any biome, as it grows roses and dandelions, where it was Taiga and Tundra only. With the mod on there's no lapis
  lazuli ore and no Lapis Lazuli Block: no ore forms in new chunks, and the block can't
  be made or broken down into nine. **In a world you already have, lapis lazuli ore turns to stone and Lapis Lazuli
  Blocks turn to blue wool, for good**, as each part of the world is next loaded with the mod on; nothing else there
  changes. Blocks you've built with become blue wool where they stand, which keeps their colour but burns, as wool
  does. Blocks you hold or keep in a chest become blue wool too, one for one, so the nine lapis lazuli in each is
  gone: break stored blocks down into lapis lazuli before you update, as it can't be done after. Your bluebells are
  lupins, and lapis lazuli you hold is Lupin Blue. To keep beta's lapis lazuli, switch Blue Flowers off in
  **Options > More Faithful... > Mods...** and restart the game before you open your world with this version; the
  bluebells a world has then become roses, and there are no Ward Potions without the mod (the README's "Turning a mod
  off or removing it").
- **Buried Towers**: no tower has lapis lazuli in it. The only lapis lazuli a tower ever held was a little ore in the
  rock of a mine deep down, in about one tower in a hundred, and a new tower has stone there, or the ore that was under
  it. Towers are otherwise the same, block for block. A tower already standing loses its lapis lazuli ore to stone
  too, as all lapis lazuli ore does with Blue Flowers on (above).
- **Alchemy**: the Golden Bluebell is the Golden Lupin, redrawn over the lupin. The same item, and Ward Potions are
  as they were.
- **Pumpkins**, new in the pack: pumpkin pie, and pumpkins that spread into patches under a new world rule, Pumpkins
  Spread. A new world starts with it on, whatever settings you carried over, as a rule new to the pack starts as the
  pack chose; in worlds you already have it's off, so a pumpkin placed there for show doesn't start a patch, and you
  can switch it on from Pumpkins' page with the world open. A pumpkin on grass or dirt now and then grows another on
  open grass near it, until there are about six round it: from one pumpkin, a few in-game days spent near it. With
  Hearty Food the pie heals six hearts, over time. The server package has it on, and refuses players without it.
- **Snipping**, new in the pack: shears snip a sapling, wheat, a mushroom, sugar cane, cactus or a pumpkin so it stops
  growing, at a use of the shears. Nothing shows a snipped plant; shears on it again do nothing, which is how you tell,
  and breaking and planting it again starts it growing. On a server it works for players with any client.
- **Updating**: as from 0.7.0, copy your worlds and `.minecraft/config` from the old instance, and leave the new
  `.minecraft/mods-library/selection.txt` as it comes, with every mod on, Pumpkins and Snipping included. To keep beta's
  lapis lazuli in a world, switch Blue Flowers off in Options > More Faithful... > Mods... and restart the game before
  you open it (above). On a server: players need 0.8.0, as it refuses anyone without Pumpkins. To keep a world's lapis
  lazuli, move blue-flowers out of `mods/` before the first start with this version; a world that had it then asks for
  `accept-missing-content` (the server README), and its bluebells become roses.

## 0.7.1 (2026-11-11)

On the Faithful Library 0.7.1 and Still Faithful 0.7.1, on Old Faithful 0.2.6 and Pure Faithful 0.1.6.

- **Buried Towers**: cocoa beans turn up in the towers' chests, among the food and supplies of the upper floors, a bean
  or a few at a time, in about two towers in three. Beta's only cocoa beans were in its dungeons' chests, and the towers
  take the dungeons' place, so new land had none, and with that no cookies and no brown dye. Towers in land already
  made keep the chests they have: the beans are in towers made from now on.
- From Pure Faithful 0.1.6: the bow, doors opening and closing, and explosions sound as they did in beta, where launchers
  today give later recordings. Beta's bow and doors, which Mojang no longer offers, are fetched once from Modification
  Station's archive of beta's files. Pure Faithful's changelog has the detail.

## 0.7.0 (2026-11-11)

On the Faithful Library 0.7.0 and Still Faithful 0.7.0, on Old Faithful 0.2.5 and Pure Faithful 0.1.5.

- **Pickup Reach**, a new rule of World Rules, on in new worlds and in worlds you already have: you pick up items from
  half a block above and below you as well, so something on top of a two-block step beside you comes to you without a
  jump, and riding a boat, a minecart or a pig, from all round what you ride, as in later versions. Turn it off on
  World Rules' page for beta's reach.
- From Still Faithful, **Boat Steering**: boats steer as in later versions, A and D turning the boat and your view with
  it, W paddling it the way it faces, up to 6.5 blocks a second where beta's reached about 5.8; a boat you place faces the
  way you look. With it, from Old Faithful, **Riding Look**: on a server, others see your head turn while you ride, and
  a server with Boat Steering steers your boat. Players joining with a game without Riding Look paddle as in beta. Still
  Faithful's changelog has the detail.
- From Still Faithful, **Boat Handling**: boats no longer bob up and down at the surface. A boat settles after a bob or
  two and stays put, about as high in the water as before, and your view with it.
- From Still Faithful, **Held Attack**: holding the button to attack or mine no longer hits whatever comes under the
  crosshair, such as the animal behind a block you've just mined: a hold goes on hitting only what you clicked. Still
  Faithful's changelog has the detail.
- From Old Faithful 0.2.5, through Still Faithful: mobs at the edges of the screen stay drawn while any part of
  them is in view, where beta dropped them while a head, arms or tentacles still showed; and a correction to the fix
  that sends a server's chunks nearest first. Old Faithful's changelog has the detail.
- **Feather Lure**, a new mod, on: a fishing rod and a feather make a Lured Fishing Rod, as worn as the rod was, and
  fish bite on it twice as often; its bobber shows a small feather over the hook. Each fish you catch has a 1 in 8 chance
  of taking the feather, leaving you a plain fishing rod, just as worn. Two lured rods mend into one, but a lured rod
  and a plain one don't. The server package has it on as it comes, so it now refuses players without it; the pack has
  it.
- **Updating**, from any earlier version: copy your worlds and `.minecraft/config` from the old instance, but no longer
  your old `.minecraft/mods-library/selection.txt`, which earlier entries told you to copy. The new one has every mod on, Feather
  Lure included. If you'd switched mods off, switch them off again in Options > More Faithful... > Mods..., then restart
  the game before you open a world. If you'd added a mod yourself (Wary Creepers, say), copy its jar into the new
  `.minecraft/mods-library` and add its line to the new `selection.txt` again.

## 0.6.1 (2026-11-10)

On the Faithful Library 0.6.0 and Still Faithful 0.6.1, on Old Faithful 0.2.4 and Pure Faithful 0.1.5. The pack now
carries Still Faithful 0.6.1; the library's mods are unchanged. From Still Faithful 0.6.1: a skeleton riding a spider no
longer shoots its own spider when it shoots down at you. Since Still Faithful 0.6.0, the steeper the shot, the more of
its arrows hit the spider, nearly all of them when it was well above you and close by. Still Faithful's changelog has
the detail.

## 0.6.0 (2026-11-10)

On the Faithful Library 0.6.0 and Still Faithful 0.6.0, on Old Faithful 0.2.4 and Pure Faithful 0.1.5.

**Sitting wolves keep watch**, and **Wary Creepers is out of the pack**. Creepers no longer keep away from
jack-o'-lanterns: what keeps a place safe is a wolf you've sat there, and it deals with whatever monster it sees, at a price.

- **Sitting Wolves Watch**, a new rule of Wolf Packs, on in worlds you already have too. A sitting wolf goes for a
  monster it sees within 8 blocks, follows it no further than 16 from its spot, then walks back to where it sat and
  sits down again, whether you're there or not (if it can't get back, it sits where it ends up). It doesn't see
  through a wall, glass or leaves, and sees over a fence only from a little way back; it takes on only what it sees
  from its seat, so where you sit it decides what it guards. It leaves a spider alone by day and a calm pig zombie.
- **It costs wolves, or food.** Wolves on watch get hurt and don't heal by themselves. A creeper bitten by a wolf on
  watch turns on that wolf and blows up beside it; with Mobs Break Blocks off, as new worlds here start, that hurts the
  wolf and not your walls. One bitten by a wolf at your side still keeps coming for you.
- **A wolf that can't get to a monster it sees stays sitting and growls**, so one sat up a ledge four blocks high (a
  wolf will drop three) is out of the fighting and still an alarm.
- A sitting wolf hit by a monster or another player, or that gets up because something hurt you, as in beta, goes back
  to its spot when that fight is over, where it used to stay up and follow you. Your click stands it up for good, as
  ever.
- **Wary Creepers** is gone from the pack and its server package. Nothing in a world changes: it added no blocks or
  items, and lanterns are lanterns. The mod itself is unchanged in the
  [Faithful Library's release](https://github.com/studio-quire/faithful-library/releases), and the library's README
  says how to put the jar back into this pack if you want both.

**World Rules' Day Length rule is gone.** It made a day two or three times as long, and it had faults that weren't
worth what mending them would take. A world that had a longer day opens as before and has beta's day again: the sun
goes to where the world's own time puts it, so the hour jumps once, and nothing else in the world changes.

**New worlds start with More Faithful's own rules**, where they started with beta's. In a world made from this version
on, unless you choose otherwise on Create World's **World Rules...** page:

- **Mobs Break Blocks** is off: creepers and ghast fireballs still hurt, and leave the world alone.
- **Blasts Destroy Items** is off: an explosion throws items lying on the ground and destroys none.
- **Sleeping** is off: a bed sets your respawn point, at any hour, and the night goes on.
- **Monster Light** is Dark Only: no monster appears in any torch or lava light, where beta's appear in dim light.
  Spawners stay as beta's.
- **Apple Drops** is on: oak leaves sometimes drop an apple.
- **Falling Hit Bonus** is off: no half heart more on a hit.
- **Bows Wear Out** is on: a bow lasts 385 shots.

The other rules start as before: Keep Inventory off, Weather normal, Natural Monsters on. Every one can
still be changed, for a world you're about to make on Create World's page and for the one you're in on World Rules'
page in the settings.

**Worlds you already have keep their rules.** One made in 0.5.0 or before, or brought from anywhere else, keeps the
rules it has; to give it the new ones, set them on World Rules' page in the settings while you're in it. Sitting Wolves
Watch is new, so it's on there too, and in such a world Mobs Break Blocks is still on unless you turned it off: a
creeper that turns on a watching wolf breaks what's round it. If you'd rather it didn't, turn one of the two off on its
page in the settings (where a world's rules are locked, unlock them first: the README says how, under World Rules).

**What new worlds start with is your game's own, and an update doesn't change it.** The first time your game meets a
rule, it takes the pack's choice for it and keeps it in `.minecraft/config/faithful-rules.properties`, a line a rule.
After that only you change it, on Create World's page. So when a later version of More Faithful comes and you copy your
`.minecraft/config` into its instance, your new worlds go on starting as they did, even where that version chooses
differently, and only a rule that's new in it starts as the pack chose. A fresh instance, without your old config,
starts with that version's choices.

Updating from 0.5.0: import the new zip as a new instance and copy your worlds from the old one's `.minecraft/saves`,
and `.minecraft/mods-library/selection.txt` and `.minecraft/config` to keep your switches and settings. With the old
`selection.txt`, the title screen says once that `wary-creepers.jar` is gone and wasn't loaded: that's Wary Creepers
having left the pack, and nothing is wrong. 0.5.0 kept a
rule for new worlds only once you had changed it on Create World's page, so those stay as you set them (a tower style
too), and every rule you hadn't touched there starts with the choices above.

The server package starts a new world the same way. The pack's choices are in `pack.properties`, beside the start
scripts, and the server writes them to `config/faithful-rules.properties` at its first start. To start a new world
differently, put your own lines in that file before the first start (`rule.world-rules.sleeping=true`), or use `/rule`
after it. A world the server already has keeps its rules. This is the pack's choice, not the World Rules mod's: on its
own, in another setup, its rules still start as beta's.

## 0.5.0 (2026-11-10)

On the Faithful Library 0.5.0 and Still Faithful 0.6.0, on Old Faithful 0.2.4 and Pure Faithful 0.1.5.

**The Faithful Library's pack on Still Faithful is now More Faithful**, with its own releases here. Its numbers go on
from that pack's, so this is the one after 0.4.0. The mods are the same, all on, each with its switch, and so is the
server package. What's new is the name: the title screen says **More Faithful 0.5.0**, the settings in Options are
**More Faithful...**, and the pack has a seal of its own, crimson with the rim and β in silver. With every mod switched
off it's Still Faithful, and says so.

Worlds carry over as they are, since no mod's name or way of saving changed: import the new zip as a new instance and
copy your worlds from the old one's `.minecraft/saves` (and, to keep your switches,
`.minecraft/mods-library/selection.txt` and `.minecraft/config`). The files are now `MoreFaithful-<version>.zip` and
`MoreFaithful-server-<version>.zip`, where they were `StillFaithful-Library-...`.

**The Faithful Library's pack on Old Faithful is gone.** Each of our packs is now the one before it with more: Pure, Old
and Still Faithful, then More Faithful. A world from it opens in More Faithful as it was, with Still Faithful's changes
on, each of which has a switch under **Options > More Faithful... > Changes...**, on its Polish pages. The pack's own
instance keeps working; to update its mods, replace each jar in its `.minecraft/mods-library` with the new one from the
Faithful Library's release, under the old name (`alchemy-0.5.0.jar` becomes `alchemy.jar`). For the mods on Old Faithful
without those changes, put them into an Old Faithful instance yourself: the [Faithful
Library](https://github.com/studio-quire/faithful-library) has every mod on its own.

The Faithful Library itself goes on as the mods and Faithful Core as jars on their own, for people's own setups and for
writing mods.

## 0.4.0 and before

Released as the Faithful Library's packs, `StillFaithful-Library-<version>.zip` and `OldFaithful-Library-<version>.zip`:
[their changes](https://github.com/studio-quire/faithful-library/blob/main/CHANGELOG.md) are in the Faithful Library's
changelog, and the downloads on [its releases](https://github.com/studio-quire/faithful-library/releases).
