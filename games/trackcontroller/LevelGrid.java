/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LevelGrid {
    static QuickChatParameterType field_e;
    int tickCount;
    private int field_k;
    int[][] targetLayout;
    int[][] tileFlags;
    byte[][] floorKind;
    static int field_n;
    int field_l;
    static int field_j;
    private boolean field_g;
    private int field_c;
    int field_f;
    private int field_m;
    int field_b;
    int field_a;

    final void drawGrid(boolean param0, int param1, boolean param2) {
        int var5 = 0;
        int var7 = 0;
        int var4;
        int var6;
        int var8;
        int var9;
        int var10;
        var10 = TrackController.field_F ? 1 : 0;
        if (!param2) {
          this.field_f = -91;
        }
        this.field_m = this.tickCount / 5 % ActiveLevel.field_H.length;
        var4 = this.field_f;
        for (var5 = 0; this.floorKind.length > var5; var5++) {
          var6 = this.field_a;
          for (var7 = 0; var7 < this.floorKind[0].length; var7++) {
            this.drawAnimatedTrackSprite(var6, var4, 0, (int) this.floorKind[var5][var7]);
            var8 = -65 & this.tileFlags[var5][var7];
            if (var8 >= 7 &&
              var8 < 38) {
              TrackTileSprites.tileSprites[var8].drawTransparent(var6, var4);
              if ((this.tileFlags[var5][var7] & 64) != 0) {
                IntrusiveDequeCursor.drawTrackTile(var6, var8, (byte) 91, var4);
              }
            } else {
              if (var8 == 38) {
                if (param0 &&
                  this.tickCount % 30 < 15) {
                  TrackTileSprites.tileSprites[50].drawTransparent(var6, var4);
                }
                var9 = this.field_b / 3 % 4;
                if (PasswordValidator.isResourceSelectionEnabled(0, param2) &&
                  this.field_b != 0) {
                  SocketArchiveRequestConnection.avatarSprites[32 + this.field_l][var9].drawTransparent(var6, var4);
                } else {
                  SocketArchiveRequestConnection.avatarSprites[this.field_l][var9].drawTransparent(var6, var4);
                }
              }
            }
            var6 += 26;
          }
          var4 += 26;
        }
        this.drawTrackGoalPanel(467, (byte) -117, 229 + param1);
    }

    final void setGrids(int[][] param0, byte param1, int[][] param2, byte[][] param3) {
        int var9 = 0;
        int var10 = 0;
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        StringBuilder stackIn_36_1 = null;
        String stackIn_37_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var11 = 0;
        int var5_intLifetime1;
        int var5_intLifetime2;
        var11 = TrackController.field_F ? 1 : 0;
        try {
          if (param3.length == 0) {
            this.floorKind = new byte[0][0];
          } else {
            this.floorKind = new byte[param3.length][param3[0].length];
          }
          if (param1 != 50) {
            this.drawAnimatedTrackSprite(-69, 10, -15, -70);
          }
          if (param0.length != 0) {
            this.tileFlags = new int[param0.length][param0[0].length];
          } else {
            this.tileFlags = new int[0][0];
          }
          for (var5_int = 0; var5_int < param3.length; var5_int++) {
            ArrayBlockSupport.copyByteRange(param3[var5_int], 0, this.floorKind[var5_int], 0, param3[var5_int].length);
            ArrayBlockSupport.copyIntRange(param0[var5_int], 0, this.tileFlags[var5_int], 0, param0[var5_int].length);
          }
          this.targetLayout = new int[param2.length][param2[0].length];
          for (var5_intLifetime1 = 0; var5_intLifetime1 < param2.length; var5_intLifetime1++) {
            ArrayBlockSupport.copyIntRange(param2[var5_intLifetime1], 0, this.targetLayout[var5_intLifetime1], 0, param2[0].length);
          }
          if (this.field_g) {
            var5_intLifetime2 = 6;
            var6 = 0;
            var7 = 8;
            var8 = 0;
            for (var9 = 0; 8 > var9; var9++) {
              for (var10 = 0; var10 < 6; var10++) {
                if (0 != param2[var9][var10]) {
                  var5_intLifetime2 = Math.min(var5_intLifetime2, var10);
                  var6 = Math.max(var6, var10);
                  var7 = Math.min(var7, var9);
                  var8 = Math.max(var8, var9);
                }
              }
            }
            this.field_k = (5 - var6 - var5_intLifetime2) * 13;
            this.field_c = (7 - var8 - var7) * 13;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_30_0 = var5;
          stackIn_30_1 = new StringBuilder().append("sl.B(");
          if (param0 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          stackIn_36_1 = ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',');
          if (param3 == null) {
            stackIn_37_2 = "null";
          } else {
            stackIn_37_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_36_1).append(stackIn_37_2).append(')').toString());
        }
    }

    public static void clearLevelGridReferences(byte param0) {
        field_e = null;
        if (param0 != 107) {
          String var2 = (String) null;
          LevelGrid.toClientException((Throwable) null, (String) null);
        }
    }

    void loadLevel(LevelData param0, int param1) {
        try {
          this.setGrids(param0.tileFlags, (byte) 50, param0.targetLayout, param0.floorKind);
          if (param1 <= 36) {
            this.field_f = 43;
          }
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "sl.I(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void drawAnimatedTrackSprite(int param0, int param1, int param2, int param3) {
        int var5;
        int var6;
        regionExit1: {
          var6 = TrackController.field_F ? 1 : 0;
          var5 = param3;
          if (var5 != 0) {
            if (var5 != 1 &&
              var5 != 2) {
              switch (var5) {
                case 4:
                  TrackTileSprites.tileSprites[ActiveLevel.field_H[this.field_m]].drawFlippedHorizontal(param0, param1);
                  break regionExit1;
                case 3:
                  TrackTileSprites.tileSprites[ActiveLevel.field_H[this.field_m]].drawTransparent(param0, param1);
                  break regionExit1;
                case 6:
                  TrackTileSprites.tileSprites[QuickChatPhraseCache.field_c[this.field_m]].drawFlippedVertical(param0, param1);
                  break regionExit1;
                default:
                  break regionExit1;
                case 5:
                  TrackTileSprites.tileSprites[QuickChatPhraseCache.field_c[this.field_m]].drawTransparent(param0, param1);
                  break regionExit1;
              }
            }
            TrackTileSprites.tileSprites[param3].drawTransparent(param0, param1);
          }
        }
        if (param2 != 0) {
          this.tick(false, 1);
        }
    }

    void tick(boolean param0, int param1) {
        if (param1 < 72) {
          return;
        }
        this.tickCount = this.tickCount + 1;
    }

    final static PendingAchievementQuery queueAchievementQuery(int param0, int param1) {
        PendingAchievementQuery var2 = new PendingAchievementQuery();
        if (param1 > -89) {
          return (PendingAchievementQuery) null;
        }
        ByteStorage.field_b.addLast((byte) -122, var2);
        PendingProgressQuery.writeAchievementQueryPacket(param0, -108);
        return var2;
    }

    final static void checkResetGuard(byte param0) {
        if (param0 != -51) {
          field_n = -45;
        }
    }

    final static ClientException toClientException(Throwable param0, String param1) {
        ClientException var2 = null;
        if (!(param0 instanceof ClientException)) {
          var2 = new ClientException(param0, param1);
        } else {
          var2 = (ClientException) ((Object) param0);
          var2.field_a = var2.field_a + ' ' + param1;
        }
        return var2;
    }

    final void drawTrackGoalPanel(int param0, byte param1, int param2) {
        int var6 = 0;
        int var8 = 0;
        Sprite var4;
        int var5;
        int var7;
        int var9;
        int var10;
        Sprite var11;
        var10 = TrackController.field_F ? 1 : 0;
        var11 = NameSuggestionsPanel.field_L[4];
        var4 = var11;
        NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, -10 + param0, 228, param2 - 10, 176, 4);
        if (param1 > 0) {
          return;
        }
        NameSuggestionsPanel.field_L[4] = var11;
        SoftwareRasterizer.saveClip(NameSuggestionsPanel.field_F);
        SoftwareRasterizer.intersectClip(param0, param2, param0 + 156, param2 + 208);
        NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, param0 - 10, 228, -10 + param2, 176, 4);
        var5 = this.field_c + param2;
        for (var6 = 0; 8 > var6; var6++) {
          var7 = param0 + this.field_k;
          for (var8 = 0; var8 < 6; var8++) {
            var9 = this.targetLayout[var6][var8];
            if (var9 >= 7 &&
              var9 < 38) {
              TrackTileSprites.tileSprites[var9].drawTransparent(var7, var5);
            }
            var7 += 26;
          }
          var5 += 26;
        }
        SoftwareRasterizer.restoreClip(NameSuggestionsPanel.field_F);
    }

    LevelGrid(boolean param0, int param1, int param2) {
        this.field_c = 0;
        this.field_f = param2;
        this.field_k = 0;
        this.field_g = param0 ? true : false;
        this.field_a = param1;
    }

    static {
        field_e = new QuickChatParameterType(8, 0, 4, 1);
    }
}
