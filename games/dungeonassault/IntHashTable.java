/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntHashTable {
    private int[] field_d;
    static String field_a;
    static CipherPacketBuffer field_c;
    static int[] field_b;

    final int findIndex(int param0, int param1) {
        int var3;
        int var4;
        int var5;
        int var6;
        var6 = DungeonAssault.field_K;
        var3 = -1 + (this.field_d.length >> 1);
        var4 = var3 & param0;
        if (param1 > -115) {
          return -109;
        }
        while (true) {
          var5 = this.field_d[1 + var4 + var4];
          if (var5 == -1) {
            return -1;
          }
          if (this.field_d[var4 + var4] == param0) {
            return var5;
          }
          var4 = var3 & var4 + 1;
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_a = null;
        if (param0 > -38) {
          IntHashTable.updateAchievementHoverEffects(-90);
        }
        field_c = null;
    }

    final static void updateAchievementHoverEffects(int param0) {
        int var1;
        int var2;
        int var3;
        var3 = DungeonAssault.field_K;
        DungeonConstructionBudget.clearTransientWidgetQueue((byte) -103);
        var1 = SoundCache.findAchievementIconAt(RaiderSelectionWidget.field_S, (byte) -98, SpriteAnimation.field_h);
        if (var1 != AchievementSubmission.field_n) {
          AchievementSubmission.field_n = var1;
          if (var1 == -1) {
            AchievementScreenEffects.field_f = null;
          } else {
            AchievementScreenEffects.field_f = new FlickeringFlameEffect(0, 0, 40, 80, 255, 197376, 224);
          }
        }
        if (param0 != 0) {
          IntHashTable.loadDungeonAudioEffects(-102);
        }
        if (1 == ClientTooltipState.field_d) {
          var2 = SoundCache.findAchievementIconAt(SoundCache.field_c, (byte) -94, AchievementIconEntry.field_k);
          if (var2 == GameAppletShell.field_f) {
            SocketConnector.field_g = null;
            GameAppletShell.field_f = -1;
          } else {
            if (var2 != -1) {
              GameAppletShell.field_f = var2;
              SocketConnector.field_g = new FlickeringFlameEffect(0, 0, 40, 80, 16711680, 768, 224);
            }
          }
        }
    }

    final static void prepareIsometricDungeonShadow(int param0) {
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var1_intLifetime1;
        int var2Lifetime1;
        int var3Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        var6 = DungeonAssault.field_K;
        try {
          NormalMappedRenderTargetStack.saveRenderTarget();
          if (LinearSliderRenderer.field_e == null) {
            LinearSliderRenderer.field_e = new RgbSprite(394, 296);
            LinearSliderRenderer.field_e.field_A = -8;
            LinearSliderRenderer.field_e.field_w = -8;
          }
          LinearSliderRenderer.field_e.bindAsRenderTarget();
          SoftwareRasterizer.clearRaster();
          for (var1_int = 0; var1_int < 7; var1_int++) {
            var2 = -19 + (-(var1_int * 27) + 189);
            var3 = 20 * var1_int + 8;
            var4 = -var1_int + 6;
            var5 = 0;
            while (var5 < 1 + var1_int) {
              ClientSocialListSupport.drawDungeonPlanDoorMarkers(var3, var4, 3, var2);
              var5++;
              var4 += 8;
              var2 += 54;
            }
          }
          for (var1_intLifetime1 = 7; var1_intLifetime1 < 13; var1_intLifetime1++) {
            var2Lifetime1 = 27 * (-6 + var1_intLifetime1) + 8;
            var3Lifetime1 = var1_intLifetime1 * 20 + 8;
            var4Lifetime1 = var1_intLifetime1 * 7 - 42;
            var5Lifetime1 = 0;
            while (13 - var1_intLifetime1 > var5Lifetime1) {
              ClientSocialListSupport.drawDungeonPlanDoorMarkers(var3Lifetime1, var4Lifetime1, 3, var2Lifetime1);
              var5Lifetime1++;
              var2Lifetime1 += 54;
              var4Lifetime1 += 8;
            }
          }
          SoftwareRasterizer.blurRectangle(2, 2, 0, 0, LinearSliderRenderer.field_e.field_y, LinearSliderRenderer.field_e.field_v);
          if (param0 != 8) {
            return;
          }
          NormalMappedRenderTargetStack.restoreRenderTarget();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1), "ra.A(" + param0 + ')');
        }
    }

    IntHashTable(int[] param0) {
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3Lifetime1;
        try {
          var2_int = 1;
          while (var2_int <= param0.length + (param0.length >> 1)) {
            var2_int = var2_int << 1;
          }
          this.field_d = new int[var2_int + var2_int];
          for (var3 = 0; var3 < var2_int + var2_int; var3++) {
            this.field_d[var3] = -1;
          }
          for (var3Lifetime1 = 0; param0.length > var3Lifetime1; var3Lifetime1++) {
            var4 = var2_int - 1 & param0[var3Lifetime1];
            while (this.field_d[var4 + (var4 + 1)] != -1) {
              var4 = -1 + var2_int & 1 + var4;
            }
            this.field_d[var4 + var4] = param0[var3Lifetime1];
            this.field_d[var4 + (var4 + 1)] = var3Lifetime1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("ra.<init>(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final static void loadDungeonAudioEffects(int param0) {
        ProxySocketConnector.field_k = new SoundCache(GuestPlayConfirmationForm.field_W, DualLinkNode.field_r);
        BufferedRandomAccessFile.loadNamedSoundEffect(false, 30, "menu_select");
        AnimatedTooltipDisplay.field_v = DungeonTraversalAndSoundSupport.loadNumberedSoundEffects(-77, "da_ambience_drip", new int[]{110, 110, 110, 110, 140});
        RaiderTypeDefinitions.field_c = DungeonTraversalAndSoundSupport.loadNumberedSoundEffects(-95, "da_ambience_insect", new int[]{256, 256, 168});
        Bzip2State.field_q = DungeonTraversalAndSoundSupport.loadNumberedSoundEffects(param0 ^ -92, "da_door_open", new int[]{110, 100});
        MembershipBenefitsResources.field_b = BufferedRandomAccessFile.loadNamedSoundEffect(false, 140, "da_ambience_burning_torches_loop_4000ms");
        TextTemplateBinding.field_f = BufferedRandomAccessFile.loadNamedSoundEffect(false, 256, "da_ambience_running_water_loop_1000ms");
        MouseInput.field_f = BufferedRandomAccessFile.loadNamedSoundEffect(false, 51, "da_menu_fire");
        EmailFormatValidator.field_n = BufferedRandomAccessFile.loadNamedSoundEffect(false, 256, "da_gold_stealing");
        MarkerSliderWidget.field_O = DungeonTraversalAndSoundSupport.loadNumberedSoundEffects(-62, "da_gold_bar", new int[]{125, 125, 125, 125});
        ClientFrameRateCounter.field_b = BufferedRandomAccessFile.loadNamedSoundEffect(false, 256, "da_dice_roll_dry");
        ConnectionStage.field_d = BufferedRandomAccessFile.loadNamedSoundEffect(false, 171, "da_hoardroom_angry_dragon");
        RaiderTypeImageButton.field_T = new SoundEffect[9];
        RaiderTypeImageButton.field_T[0] = BufferedRandomAccessFile.loadNamedSoundEffect(false, 256, "01-the land of dungaria");
        RaiderTypeImageButton.field_T[1] = BufferedRandomAccessFile.loadNamedSoundEffect(false, 256, "02-once it was a battlefield");
        RaiderTypeImageButton.field_T[2] = BufferedRandomAccessFile.loadNamedSoundEffect(false, 256, "03-the world itself was in danger");
        RaiderTypeImageButton.field_T[3] = BufferedRandomAccessFile.loadNamedSoundEffect(false, 256, "04-now the dragons sleep");
        RaiderTypeImageButton.field_T[4] = BufferedRandomAccessFile.loadNamedSoundEffect(false, 256, "05-but still they battle");
        RaiderTypeImageButton.field_T[5] = BufferedRandomAccessFile.loadNamedSoundEffect(false, 256, "06-thru the life and death of others");
        RaiderTypeImageButton.field_T[6] = BufferedRandomAccessFile.loadNamedSoundEffect(false, 256, "07-take upon yourself");
        RaiderTypeImageButton.field_T[7] = BufferedRandomAccessFile.loadNamedSoundEffect(false, 256, "08-defend your hoard");
        RaiderTypeImageButton.field_T[8] = BufferedRandomAccessFile.loadNamedSoundEffect(false, 256, "09-become the dragon king");
        ScrollableWidgetContainer.loadRaiderRevealAndDefeatAnimations("goblin_defeat", 139, 1, 31353, "goblin_runt_reveal", 136);
        GlowingOrbAnimation.loadRoomAnimationSet(256, 2, 256, -18228, "saurus");
        ScrollableWidgetContainer.loadRaiderRevealAndDefeatAnimations("goblin_defeat", 139, 3, 31353, "goblin_cleaver_reveal", 125);
        GlowingOrbAnimation.loadRoomAnimationSet(197, 4, 170, -18228, "ork");
        ClientOverlayActionSupport.loadRaiderActionAnimationSet(119, -116, 136, 140, "witch", 5);
        GlowingOrbAnimation.loadRoomAnimationSet(125, 6, 115, -18228, "beastman");
        ByteArrayPoolSupport.loadRaiderActionSoundEffects(256, "saurus_defeat", 7, 256, 124, 256, "saurus_reveal", "saurus_reveal");
        GlowingOrbAnimation.loadRoomAnimationSet(146, 8, 197, -18228, "mercenary_knight");
        ClientOverlayActionSupport.loadRaiderActionAnimationSet(150, -78, 150, 146, "priest", param0);
        GlowingOrbAnimation.loadRoomAnimationSet(170, 10, 197, -18228, "ork");
        ByteArrayPoolSupport.loadRaiderActionSoundEffects(140, "goblin_defeat", 11, 139, 126, 138, "goblin_scout_special", "goblin_scout_reveal");
        ClientOverlayActionSupport.loadRaiderActionAnimationSet(120, param0 ^ -117, 120, 159, "necromancer", 12);
        GlowingOrbAnimation.loadRoomAnimationSet(200, 13, 200, -18228, "ogre");
        ClientOverlayActionSupport.loadRaiderActionAnimationSet(138, -110, 214, 134, "enchantress", 14);
        GlowingOrbAnimation.loadRoomAnimationSet(256, 15, 256, -18228, "saurus");
        ScrollableWidgetContainer.loadRaiderRevealAndDefeatAnimations("ork_defeat", 197, 16, 31353, "ork_reveal", 170);
        ByteArrayPoolSupport.loadRaiderActionSoundEffects(165, "troll_defeat", 17, 149, 127, 165, "troll_reveal", "troll_reveal");
        ClientOverlayActionSupport.loadRaiderActionAnimationSet(160, param0 ^ -119, 134, 130, "northman_ranger", 18);
        ClientOverlayActionSupport.loadRaiderActionAnimationSet(100, -120, 146, 134, "dwarf_renegade", 19);
        GlowingOrbAnimation.loadRoomAnimationSet(139, 20, 200, -18228, "thief");
        GlowingOrbAnimation.loadRoomAnimationSet(171, 21, 156, -18228, "zealot");
        GlowingOrbAnimation.loadRoomAnimationSet(156, 22, 125, param0 - 18237, "darkelf_assassin");
        GlowingOrbAnimation.loadRoomAnimationSet(138, 23, 148, -18228, "baerserker");
        GlowingOrbAnimation.loadRoomAnimationSet(200, 24, 200, -18228, "ogre");
        GlowingOrbAnimation.loadRoomAnimationSet(200, 25, 155, -18228, "spy");
        ClientOverlayActionSupport.loadRaiderActionAnimationSet(138, -93, 137, 135, "shapeshifter", 26);
        GlowingOrbAnimation.loadRoomAnimationSet(150, 27, 164, param0 - 18237, "black_knight");
        GlowingOrbAnimation.loadRoomAnimationSet(186, 28, 196, param0 ^ -18235, "minotaur");
        ClientOverlayActionSupport.loadRaiderActionAnimationSet(119, -126, 136, 140, "warlock", 29);
        GlowingOrbAnimation.loadRoomAnimationSet(172, 30, 173, param0 - 18237, "death_knight");
        GlowingOrbAnimation.loadRoomAnimationSet(147, 31, 200, -18228, "chaos_champion");
        GlowingOrbAnimation.loadRoomAnimationSet(74, 33, 73, -18228, "daemonette");
        ClientOverlayActionSupport.loadRaiderActionAnimationSet(190, -99, 198, 197, "dryad", 34);
        DisplayMode.loadRoomRevealAndDefeatSounds(90, 15, 100, "giant_rats", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(125, 16, 76, "rot_worms", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(175, 17, 134, "troglodyte", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(110, 18, 110, "giant_snake", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(89, 19, 89, "giant_spider", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(201, 20, 102, "skeleton_sentinals", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(150, 21, 141, "corrosive_slime", param0 ^ -10);
        DisplayMode.loadRoomRevealAndDefeatSounds(100, 22, 83, "razor_construct", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(135, 23, 120, "rabid_wolf", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(112, 24, 109, "vampire_bat", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(180, 25, 91, "imp", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(200, 26, 120, "stone_golem", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(135, 27, 119, "spectre", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(42, 28, 57, "banshee", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(197, 29, 133, "raging_beast", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(147, 30, 143, "basilisk", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(99, 31, 125, "pit_demon", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(114, 32, 114, "vampire_lord", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(103, 33, 116, "hell_beast", -1);
        DisplayMode.loadRoomRevealAndDefeatSounds(97, 34, 100, "demon_lord", -1);
        InstructionsScreen.loadGuardianRoomSound(160, -51, "tripwire_bell", 35);
        InstructionsScreen.loadGuardianRoomSound(60, 124, "hallofglass", 36);
        InstructionsScreen.loadGuardianRoomSound(58, 110, "magical_guardian", 37);
        IndexedParticleEmitter.loadTrapRoomSound(63, 200, "hidden_pit", 4);
        IndexedParticleEmitter.loadTrapRoomSound(63, 125, "snakes", 5);
        IndexedParticleEmitter.loadTrapRoomSound(63, 178, "hidden_nails", 6);
        IndexedParticleEmitter.loadTrapRoomSound(63, 200, "hidden_pit", 7);
        IndexedParticleEmitter.loadTrapRoomSound(63, 145, "teleport", 8);
        IndexedParticleEmitter.loadTrapRoomSound(63, 178, "hidden_nails", 9);
        IndexedParticleEmitter.loadTrapRoomSound(63, 150, "bottomless_pit", 10);
        IndexedParticleEmitter.loadTrapRoomSound(63, 194, "crusher", 11);
        IndexedParticleEmitter.loadTrapRoomSound(63, 180, "crossbow", 12);
        IndexedParticleEmitter.loadTrapRoomSound(63, 74, "whirling_blades", 13);
        IndexedParticleEmitter.loadTrapRoomSound(63, 117, "poison_gas", 14);
    }

    static {
        field_a = "There is a bounty on this dungeon of <%0> Treasure.<br>(Dragon wakes: +<%1>%)<br>(Renown gambled: <%2>)";
        field_b = new int[8192];
    }
}
