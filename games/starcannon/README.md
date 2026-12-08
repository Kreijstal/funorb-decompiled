# Reading Star Cannon

This pass names 287 reviewed classes in 287 source files. Unresolved roles keep their original names.

Start at `StarCannon`; the shared engine (nodes, hash table, packet buffer, sockets, sprites) uses the same role names as other FunOrb games.

The export removes 2 dead checked-catch placeholders and 6 dead literal branches after javac produces byte-identical class files for the complete game.

The original bytecode proves both exception-table entries in `ImageProducerRasterBuffer.imageUpdate` unreachable. The export decompiles that method again from the original class and emits `return true;`. Run `node readable/reproduce-starcannon.mjs --check` from dekobloko-work to replay the export with the original `starcannon.jar` in `.work/gamepacks` or `FUNORB_GAMEPACK_DIR`.
