/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailValidationError {
    static String field_b;
    static long field_a;
    static int field_c;
    static String[] field_d;

    final static void drawTutorialOverlay(int param0) {
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        DungeonWidget var3 = null;
        int var1_intLifetime1;
        var2 = DungeonAssault.field_K;
        try {
          if (SecondaryNodeDequeIterator.field_l != null &&
            RaiderDetailsTooltip.field_d == CachedResourceArchiveFactory.field_f.length - 1) {
            if (SecondaryNodeDequeIterator.field_l != ArchiveLoadStep.field_l) {
              RaiderDefinition.field_f = DungeonMaskArtwork.createGradientHighlightFrame(16744448, SecondaryNodeDequeIterator.field_l.field_x, 8, SecondaryNodeDequeIterator.field_l.field_q, (byte) -124);
              ArchiveLoadStep.field_l = SecondaryNodeDequeIterator.field_l;
            }
            var1_int = 32 - RaidActionResult.field_a % 50 << 3;
            if (0 < var1_int) {
              RaiderDefinition.field_f.drawAdditive(SecondaryNodeDequeIterator.field_l.field_t, SecondaryNodeDequeIterator.field_l.field_i, var1_int);
            }
          }
          if (param0 != 0) {
            return;
          }
          SecondaryNodeDeque.drawTutorialPanelBackdrop(32, ArchiveRequest.field_w, ProgressDialog.field_kb, MenuScreen.field_w);
          SoftwareRasterizer.saveClip(DungeonGridDimensions.field_a);
          SoftwareRasterizer.setClip(ArchiveRequest.field_w, MenuScreen.field_w, ArchiveRequest.field_w + 200, ProgressDialog.field_kb + MenuScreen.field_w + 3);
          if (-1 == FindDragonDialog.field_p) {
            SocialContactNode.drawTutorialMessagePage(param0 ^ 5, DisplayNameSelectionPanel.field_L, MenuScreen.field_w, ArchiveRequest.field_w);
          } else {
            if (!ArchiveLoadStep.field_k) {
              var1_intLifetime1 = SoundEffectHandle.interpolateTutorialPanelPosition((byte) 8, 0, -(20 + HighscoreServiceReplies.field_a));
              if (DisplayNameSelectionPanel.field_L == null) {
                var1_intLifetime1 = 0;
              }
              SocialContactNode.drawTutorialMessagePage(5, DialControlRenderer.field_l, var1_intLifetime1 + MenuScreen.field_w, ArchiveRequest.field_w);
              SocialContactNode.drawTutorialMessagePage(param0 ^ 5, DisplayNameSelectionPanel.field_L, 20 + (MenuScreen.field_w + var1_intLifetime1 + HighscoreServiceReplies.field_a), ArchiveRequest.field_w);
            } else {
              var1_intLifetime1 = SoundEffectHandle.interpolateTutorialPanelPosition((byte) -37, -(20 + IncomingGamePacketState.field_b), 0);
              if (null == DisplayNameSelectionPanel.field_L) {
                var1_intLifetime1 = 0;
              }
              SocialContactNode.drawTutorialMessagePage(param0 ^ 5, DisplayNameSelectionPanel.field_L, var1_intLifetime1 + MenuScreen.field_w, ArchiveRequest.field_w);
              SocialContactNode.drawTutorialMessagePage(5, DialControlRenderer.field_l, 20 + MenuScreen.field_w - (-var1_intLifetime1 - IncomingGamePacketState.field_b), ArchiveRequest.field_w);
            }
          }
          SoftwareRasterizer.restoreClip(DungeonGridDimensions.field_a);
          var3 = (DungeonWidget) (MultiStateSpriteButton.field_K.beginBackward(param0 ^ -24172));
          while (var3 != null) {
            var3.drawWidgetAtHorizontalOffset(0);
            var3 = (DungeonWidget) (MultiStateSpriteButton.field_K.nextBackward(4));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1), "ab.B(" + param0 + ')');
        }
    }

    final static int findMenuActionAt(int param0, int param1, int param2) {
        int var3_int = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_10_0 = 0;
        int stackIn_15_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var8 = DungeonAssault.field_K;
        try {
          if (param0 != -776726687) {
            EmailValidationError.resetStaticState(-127);
          }
          var3_int = 0;
          var4 = ClientSocialListSupport.field_c;
          while (DungeonRaidScreen.field_A.length > var3_int) {
            var5 = ClientOverlayActionSupport.field_c[var3_int];
            if (var5 >= 0) {
              var6 = KeyboardInput.measureMenuTextWidth(true, DungeonRaidScreen.field_A[var3_int], param0 ^ 776707894);
              var4 = var4 + TextHotspotBounds.field_j;
              var7 = PasswordValidator.field_r - (var6 >> 1);
              if (PacketBuffer.containsPointInRectangle(var4, HighscorePlayerNameRecord.field_g + (RaiderDefinition.field_q << 1), param1, (InsetIconLabelRenderer.field_t << 1) + var6, -InsetIconLabelRenderer.field_t + var7, param2, 100)) {
                stackIn_10_0 = var5;
                return stackIn_10_0;
              }
              var4 = var4 + (HighscorePlayerNameRecord.field_g + TextHotspotBounds.field_j + (RaiderDefinition.field_q << 1));
            } else {
              var4 = var4 + MasteryOrbTheme.field_a;
            }
            var3_int++;
          }
          stackIn_15_0 = -1;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var3), "ab.C(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void resetStaticState(int param0) {
        if (param0 != 1781937827) {
          field_c = 85;
          field_b = null;
          field_d = null;
          return;
        }
        field_b = null;
        field_d = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static int getEffectAudioBufferSize(byte param0) {
        if (param0 != -97) {
          field_c = -77;
          return DialogMessagePane.field_U;
        }
        return DialogMessagePane.field_U;
    }

    static {
        field_b = "Steal gold: ";
        field_c = 0;
        field_d = new String[]{"Miner Disturbance", "Dr. Phlogiston Saves the Earth", "Crazy Crystals", "Hostile Spawn", "Pixelate", "Sol Knight", "Stellar Shard", "Wizard Run", "Arcanists", "Zombie Dawn"};
    }
}
