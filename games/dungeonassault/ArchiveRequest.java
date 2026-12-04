/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveRequest extends DualLinkNode {
    boolean field_B;
    static String field_y;
    static int field_x;
    static String[] field_A;
    static int field_w;
    volatile boolean field_v;
    boolean field_z;

    abstract byte[] getData(boolean param0);

    final static int[] a(int param0, int param1, byte param2) {
        int var3 = oj.sampleFixedPointSine(param1, (byte) 51);
        int var4 = jg.a(8191, param1);
        int var5 = oj.sampleFixedPointSine(param0, (byte) 51);
        int var6 = jg.a(8191, param0);
        int var7 = (int)((long)var3 * (long)var5 >> 16);
        int var8 = (int)((long)var6 * (long)var3 >> 16);
        if (param2 < 72) {
          field_y = (String) null;
        }
        int var9 = (int)((long)var5 * (long)var4 >> 16);
        int var10 = (int)((long)var4 * (long)var6 >> 16);
        return new int[]{0, 0, 0, var6, 0, var5, var7, var4, -var8, -var9, var3, var10};
    }

    final static void c(byte param0) {
        int var2 = 0;
        int var3 = DungeonAssault.field_K;
        if (null == ImageProducerRasterBuffer.field_p) {
          return;
        }
        try {
          ib.loadRaiderAnimationSet("goblin_club", true, 1);
          ib.loadRaiderAnimationSet("saurus_spawn", true, 2);
          ib.loadRaiderAnimationSet("goblin_cleaver", true, 3);
          ib.loadRaiderAnimationSet("orc_warrior", true, 4);
          ib.loadRaiderAnimationSet("witch", true, 5);
          ib.loadRaiderAnimationSet("beastman", true, 6);
          ib.loadRaiderAnimationSet("saurus_slink", true, 7);
          ib.loadRaiderAnimationSet("mercenary", true, 8);
          ib.loadRaiderAnimationSet("priest", true, 9);
          ib.loadRaiderAnimationSet("orc_blademaster", true, 10);
          ib.loadRaiderAnimationSet("goblin_scout", true, 11);
          ib.loadRaiderAnimationSet("necromancer", true, 12);
          ib.loadRaiderAnimationSet("ogre", true, 13);
          ib.loadRaiderAnimationSet("enchantress", true, 14);
          ib.loadRaiderAnimationSet("saurus_warrior", true, 15);
          int var1_int = 119 / ((55 - param0) / 59);
          ib.loadRaiderAnimationSet("orc_shaman", true, 16);
          ib.loadRaiderAnimationSet("troll", true, 17);
          ib.loadRaiderAnimationSet("northman", true, 18);
          ib.loadRaiderAnimationSet("dwarf_renegade", true, 19);
          ib.loadRaiderAnimationSet("thief", true, 20);
          ib.loadRaiderAnimationSet("zealot", true, 21);
          ib.loadRaiderAnimationSet("darkelf", true, 22);
          ib.loadRaiderAnimationSet("baerserker", true, 23);
          ib.loadRaiderAnimationSet("ogre", true, 24);
          ib.loadRaiderAnimationSet("spy", true, 25);
          ib.loadRaiderAnimationSet("blackknight", true, 27);
          ib.loadRaiderAnimationSet("minotaur", true, 28);
          ib.loadRaiderAnimationSet("necromancer", true, 29);
          ib.loadRaiderAnimationSet("blackknight", true, 30);
          ib.loadRaiderAnimationSet("chaos_champion", true, 31);
          ib.loadRaiderAnimationSet("demonette", true, 33);
          ib.loadRaiderAnimationSet("dryad", true, 34);
          DungeonSoundEffectPlayback.loadRoomEncounterAnimations(11404, "giantrats", 15);
          DungeonSoundEffectPlayback.loadRoomEncounterAnimations(11404, "rotworms", 16);
          DungeonSoundEffectPlayback.loadRoomEncounterAnimations(11404, "troglodytes", 17);
          DungeonSoundEffectPlayback.loadRoomEncounterAnimations(11404, "giantsnake", 18);
          DungeonSoundEffectPlayback.loadRoomEncounterAnimations(11404, "giantspider", 19);
          DungeonSoundEffectPlayback.loadRoomEncounterAnimations(11404, "skeleton", 20);
          ic.a(21, 27029, "corrosive_slime");
          DungeonSoundEffectPlayback.loadRoomEncounterAnimations(11404, "razor_construct", 22);
          DungeonSoundEffectPlayback.loadRoomEncounterAnimations(11404, "vampirebats", 24);
          DungeonSoundEffectPlayback.loadRoomEncounterAnimations(11404, "imp", 25);
          DungeonSoundEffectPlayback.loadRoomEncounterAnimations(11404, "stone_golem", 26);
          DungeonSoundEffectPlayback.loadRoomEncounterAnimations(11404, "spectre", 27);
          DungeonSoundEffectPlayback.loadRoomEncounterAnimations(11404, "banshee", 28);
          DungeonSoundEffectPlayback.loadRoomEncounterAnimations(11404, "hellbeast", 29);
          DungeonSoundEffectPlayback.loadRoomEncounterAnimations(11404, "pitdemon", 31);
          DungeonSoundEffectPlayback.loadRoomEncounterAnimations(11404, "vampirelord", 32);
          DungeonSoundEffectPlayback.loadRoomEncounterAnimations(11404, "hellbeast", 33);
          DungeonSoundEffectPlayback.loadRoomEncounterAnimations(11404, "demonlord", 34);
          ic.a(0, 27029, "empty_room");
          ic.a(3, 27029, "empty_room");
          ic.a(2, 27029, "empty_room");
          ic.a(4, 27029, "bottomless_pit");
          ic.a(5, 27029, "snakes");
          ic.a(6, 27029, "nails");
          ic.a(7, 27029, "hidden_pit");
          ic.a(8, 27029, "teleport");
          ic.a(9, 27029, "hidden_nails");
          ic.a(10, 27029, "bottomless_pit");
          ic.a(11, 27029, "crusher");
          ic.a(12, 27029, "crossbow");
          ic.a(14, 27029, "poison_gas");
          ic.a(13, 27029, "whirling_blades");
          ic.a(35, 27029, "tripwire_bell");
          ic.a(36, 27029, "glass");
          k.field_c = SocketArchiveNetworkClient.loadSpriteAnimationConfig(ImageProducerRasterBuffer.field_p, "laugh", "skull", -1998);
          ContentTransitionDialog.field_ib = SocketArchiveNetworkClient.loadSpriteAnimationConfig(ImageProducerRasterBuffer.field_p, "tumble", "dice", -1998);
          AccountRegistrationPanel.field_M = new SpriteAnimation[4];
          for (var2 = 0; var2 < 4; var2++) {
            AccountRegistrationPanel.field_M[var2] = SocketArchiveNetworkClient.loadSpriteAnimationConfig(ImageProducerRasterBuffer.field_p, "idle" + (1 + var2), "dragon", -1998);
          }
          bo.field_Lb = SocketArchiveNetworkClient.loadSpriteAnimationConfig(ImageProducerRasterBuffer.field_p, "eye_open", "dragon", -1998);
          FindDragonDialog.field_v = SocketArchiveNetworkClient.loadSpriteAnimationConfig(ImageProducerRasterBuffer.field_p, "victory", "dragon", -1998);
          ImageProducerRasterBuffer.field_j = SocketArchiveNetworkClient.loadSpriteAnimationConfig(ImageProducerRasterBuffer.field_p, "defeat", "dragon", -1998);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "vf.P(" + param0 + ')');
        }
    }

    final static void a(int param0, boolean param1, int param2, int param3, int param4) {
        int var5 = 117 / ((param3 - 57) / 40);
        if (param1) {
          jc.a(param0, param2, param4, 1, 2, 1);
        } else {
          jc.a(param0, param2, param4, 0, 2, 0);
        }
    }

    abstract int getProgressPercent(byte param0);

    public static void clearArchiveRequestStatics(int param0) {
        field_y = null;
        if (param0 < 17) {
          ArchiveRequest.a(-90, 6, (byte) -38);
        }
        field_A = null;
    }

    ArchiveRequest() {
        this.field_v = true;
    }

    static {
        field_A = new String[]{"Dragons of Renown", "<%highlight>You're now approaching the end of the Dungeon Assault tutorial</col>. Having taken and fortified your dungeon, and recruited a party of raiders, you can now send them forth on your first real raid."};
        field_x = 480;
        field_y = "Watch Introduction";
    }
}
