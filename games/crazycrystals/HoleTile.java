/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HoleTile extends PuzzleTile implements Cloneable {
    static RgbSprite field_k;
    static PcmSample field_l;
    PositionedTileEntity field_j;
    private int field_i;

    public static void clearStaticReferences(int param0) {
        if (param0 != 3) {
          field_k = (RgbSprite) null;
          field_k = null;
          field_l = null;
          return;
        }
        field_k = null;
        field_l = null;
    }

    final boolean canReceiveLaserBeam(boolean param0, PuzzleTile[][] param1, LaserTraceCursor param2) {
        RuntimeException var4 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            return true;
          }
          field_l = (PcmSample) null;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("de.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void drawTile(int param0, int param1, int param2, boolean param3, int param4, int param5) {
        int var7;
        if (param2 != 24) {
          ChatHistoryAndTallySupport.field_a[this.field_i].drawScaled(param5, param4, 2 * param2, param0 * 2);
          if (null != this.field_j) {
            this.field_j.drawEntityInHole(param0, param5, param2, param4, true);
            BombTallyStep.field_f[this.field_i].drawScaled(param5, param4, 2 * param2, 2 * param0);
          }
        } else {
          if (param0 == 24) {
            ChatHistoryAndTallySupport.field_a[this.field_i].drawOpaque(param5, param4);
            if (null != this.field_j) {
              this.field_j.drawEntityInHole(param0, param5, param2, param4, true);
              BombTallyStep.field_f[this.field_i].draw(param5, param4);
            }
          } else {
            ChatHistoryAndTallySupport.field_a[this.field_i].drawScaled(param5, param4, 2 * param2, param0 * 2);
            if (null != this.field_j) {
              this.field_j.drawEntityInHole(param0, param5, param2, param4, true);
              BombTallyStep.field_f[this.field_i].drawScaled(param5, param4, 2 * param2, 2 * param0);
            }
          }
        }
        var7 = 8 / ((-70 - param1) / 33);
    }

    final int getTileSupportFlags(boolean param0, boolean param1) {
        if (!param0) {
          field_k = (RgbSprite) null;
          return 3;
        }
        return 3;
    }

    final PuzzleTile receiveSpiderWebSpread(int param0, byte param1, int param2) {
        if (param1 != -110) {
          return (PuzzleTile) null;
        }
        return new SpiderWebTile(param2, param0, (PuzzleTile) (this)).receiveSpiderWebSpread(param0, (byte) -110, param2);
    }

    final boolean canReceiveTeleport(int param0) {
        if (param0 != -4128) {
          return false;
        }
        return true;
    }

    final boolean allowsBombBlastThrough(byte param0) {
        if (param0 <= 43) {
          this.field_i = 114;
          return true;
        }
        return true;
    }

    final static ResourceArchive openArchiveWithCacheOptions(boolean param0, boolean param1, int param2, int param3, int param4) {
        if (param4 == 12) {
          return DisplayNameSelectionPanel.createCachedResourceArchive(param2, param4 + 86, param0, param1, false, param3);
        }
        field_l = (PcmSample) null;
        return DisplayNameSelectionPanel.createCachedResourceArchive(param2, param4 + 86, param0, param1, false, param3);
    }

    final boolean canPlayerMoveIntoTile(byte param0, PuzzleTile[][] param1, int param2, int param3, int param4, PlayerTileEntity param5, int param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == -21) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_7_0 = var8;
          stackIn_7_1 = new StringBuilder().append("de.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param6).append(')').toString());
        }
    }

    final static void loadFinalFrameLayers(byte param0, ResourceArchive param1) {
        RgbSprite var2 = null;
        int var3 = 0;
        int var4 = 0;
        try {
          var2 = new RgbSprite(param1.getFileByName(7693, "", "final_frame.jpg"), (java.awt.Component) ((Object) DialogMessagePane.field_D));
          var3 = var2.field_l;
          var4 = var2.field_u;
          RasterStateSupport.pushRasterState(false);
          if (param0 >= -58) {
            field_l = (PcmSample) null;
          }
          EarthTile.field_p = new RgbSprite(var3, var4 * 3 / 4);
          EarthTile.field_p.bindAsRenderTarget();
          var2.drawOpaque(0, 0);
          NameCheckAndPixelEffects.field_e = new RgbSprite(var3, var4 - EarthTile.field_p.field_u);
          NameCheckAndPixelEffects.field_e.bindAsRenderTarget();
          var2.drawOpaque(0, -EarthTile.field_p.field_u);
          NameCheckAndPixelEffects.field_e.field_t = EarthTile.field_p.field_u;
          QuickChatPhraseRepository.popRasterState(1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "de.I(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final TileInspectionEntry showTileTooltip(int param0, TileInspectionEntry param1) {
        HoleTile var3 = null;
        RuntimeException var3_ref = null;
        TileInspectionEntry stackIn_2_0 = null;
        TileInspectionEntry stackIn_5_0 = null;
        TileInspectionEntry stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 23525) {
            stackIn_2_0 = (TileInspectionEntry) null;
            return stackIn_2_0;
          }
          var3 = new HoleTile(this.field_i);
          if (null == this.field_j) {
            stackIn_5_0 = PacketBuffer.getOrCreateTileHelpPanel(LoginCredentials.field_h, param1, var3, (byte) -83, LevelLostEntrancePhase.field_e);
            return stackIn_5_0;
          }
          var3.field_j = (PositionedTileEntity) (this.field_j.clone());
          stackIn_7_0 = PacketBuffer.getOrCreateTileHelpPanel(LoginCredentials.field_h, param1, var3, (byte) -83, GameAppletShell.field_j);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("de.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final boolean canEntityMoveIntoTile(int param0, PuzzleTile[][] param1, boolean param2, int param3, int param4, int param5, PositionedTileEntity param6, int param7) {
        RuntimeException var9 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 16736352) {
            return true;
          }
          field_l = (PcmSample) null;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_6_0 = var9;
          stackIn_6_1 = new StringBuilder().append("de.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param7).append(')').toString());
        }
    }

    HoleTile() {
        this(0);
    }

    final PuzzleTile applyBombBlast(PuzzleTile param0, int param1, int param2, PuzzleTile[][] param3, RgbSprite[] param4, byte param5) {
        RuntimeException var7 = null;
        PuzzleTile stackIn_2_0 = null;
        ExplosionTileOverlay stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param5 != -87) {
            stackIn_2_0 = (PuzzleTile) null;
            return stackIn_2_0;
          }
          if (param4 == null) {
            return (PuzzleTile) (this);
          }
          FullscreenFocusCanvas.field_c.accumulateSpatialSound(32, 12 * param2, 12 * param1, 0, (byte) -111);
          stackIn_8_0 = new ExplosionTileOverlay(param0, param4, (PuzzleTile) (this), false);
          return (PuzzleTile) ((Object) stackIn_8_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_11_0 = var7;
          stackIn_11_1 = new StringBuilder().append("de.H(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param4 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param5).append(')').toString());
        }
    }

    final void playTileFootstepSound(int param0, int param1, int param2) {
        if (null != this.field_j) {
          AccountServiceResult.field_e.accumulateSpatialSound(128, param2, param1, 60, (byte) -111);
        }
        if (param0 == -29660) {
          return;
        }
        LaserTraceCursor var5 = (LaserTraceCursor) null;
        this.canReceiveLaserBeam(false, (PuzzleTile[][]) null, (LaserTraceCursor) null);
    }

    final void setTileVariant(int param0, int param1) {
        if (param1 < 61) {
          field_k = (RgbSprite) null;
          this.field_i = param0;
          return;
        }
        this.field_i = param0;
    }

    private HoleTile(int param0) {
        this.field_j = null;
        this.field_i = param0;
    }

    static {
    }
}
