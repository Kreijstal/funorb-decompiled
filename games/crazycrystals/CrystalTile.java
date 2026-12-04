/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CrystalTile extends TileOverlay implements Cloneable {
    static SpatialSoundEffect field_p;
    private int field_n;
    private int field_m;
    static int field_o;

    final void initializeOverlayForBoard(boolean param0, boolean param1) {
        if (!param0) {
          ResourceArchive var4 = (ResourceArchive) null;
          CrystalTile.loadArchiveSpriteArray(false, -77, (ResourceArchive) null, -90);
          if (!param1) {
            BallClearingBonus.field_j = BallClearingBonus.field_j - ArchiveNetworkClient.field_l;
            ScrollArrowButton.field_j = ScrollArrowButton.field_j + 1;
            ArchivedSpriteDecoder.field_c[this.field_n] = ArchivedSpriteDecoder.field_c[this.field_n] + 1;
            return;
          }
          return;
        }
        if (!param1) {
          BallClearingBonus.field_j = BallClearingBonus.field_j - ArchiveNetworkClient.field_l;
          ScrollArrowButton.field_j = ScrollArrowButton.field_j + 1;
          ArchivedSpriteDecoder.field_c[this.field_n] = ArchivedSpriteDecoder.field_c[this.field_n] + 1;
          return;
        }
    }

    final static RgbSprite[] loadArchiveSpriteArray(boolean param0, int param1, ResourceArchive param2, int param3) {
        RuntimeException var4 = null;
        Object stackIn_2_0 = null;
        RgbSprite[] stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (ArchivedSpriteDecoder.decodeArchivedSpriteSheet(param2, param3, param0, param1)) {
            stackIn_4_0 = KeyCountStep.createDecodedRgbOrArgbSprites(0);
            return stackIn_4_0;
          }
          stackIn_2_0 = null;
          return (RgbSprite[]) (stackIn_2_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("jo.K(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean canPlayerMoveIntoTile(byte param0, PuzzleTile[][] param1, int param2, int param3, int param4, PlayerTileEntity param5, int param6) {
        RuntimeException var8 = null;
        PlayerTileEntity var9 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == -21) {
            return true;
          }
          var9 = (PlayerTileEntity) null;
          this.canPlayerMoveIntoTile((byte) -96, (PuzzleTile[][]) null, 127, -74, -22, (PlayerTileEntity) null, -77);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("jo.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param6).append(')').toString());
        }
    }

    CrystalTile(PuzzleTile param0, int param1) {
        super(param0);
        this.field_m = 0;
        try {
          this.field_n = param1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "jo.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final PuzzleTile receiveSpiderWebSpread(int param0, byte param1, int param2) {
        if (param1 != -110) {
          return (PuzzleTile) null;
        }
        return (PuzzleTile) (this);
    }

    final int getTileSupportFlags(boolean param0, boolean param1) {
        if (!param0) {
          field_p = (SpatialSoundEffect) null;
          return 12;
        }
        return 12;
    }

    final void advanceOverlayAnimation(int param0, int param1, PuzzleTile[][] param2, int param3) {
        RuntimeException var5 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_m = this.field_m + 1;
          if (param1 != 0) {
            return;
          }
          if (SecondaryIntrusiveHashTable.field_i[this.field_n].length > this.field_m) {
            return;
          }
          this.field_m = 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("jo.W(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    final PuzzleTile onEntityEnteringTile(int param0, PositionedTileEntity param1, int param2, int param3, byte param4, int param5, PuzzleTile[][] param6) {
        int[] dupTemp$0 = null;
        PuzzleTile stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var8 = null;
        int var9 = 0;
        PlayerTileEntity var10 = null;
        PlayerTileEntity var11 = null;
        var9 = CrazyCrystals.field_B;
        try {
          ScrollArrowButton.field_j = ScrollArrowButton.field_j - 1;
          LoginMethodToken.field_g = LoginMethodToken.field_g - ArchiveNetworkClient.field_l;
          if (PlayerLevelStatistics.field_a &&
            1 == PlayerExplosionAnimation.field_o &&
            param5 + param2 == 6 + ServicePayloadRequest.field_f &&
            9 + MostCrystalsBonus.field_i == param3 + param0) {
            ProxyAuthenticationRequiredException.field_c = 1;
          }
          LevelProgressUpdate.field_h = LevelProgressUpdate.field_h - 16;
          WeightedLruCache.field_a = WeightedLruCache.field_a - 8;
          if (param4 > -87) {
            CrystalTile.clearStaticReferences(-96);
          }
          SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a - 16;
          SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j - 8;
          ArchiveNetworkClient.field_l = ArchiveNetworkClient.field_l - 1;
          BallClearingBonus.field_j = BallClearingBonus.field_j + ScrollArrowButton.field_j;
          CampaignKeyRequest.field_i[this.field_n].accumulateSpatialSound(128, 12 * (param5 + param2), 12 * (param3 + param0), 0, (byte) -111);
          ArchivedSpriteDecoder.field_c[this.field_n] = ArchivedSpriteDecoder.field_c[this.field_n] - 1;
          var10 = (PlayerTileEntity) (param1);
          var11 = var10;
          if (null == ModalDialog.field_D) {
            dupTemp$0 = PlayerResultState.field_a[var10.field_u].field_e;
            dupTemp$0[this.field_n] = dupTemp$0[this.field_n] + 1;
            if (IntrusiveDequeIterator.field_e > MouseWheelInput.field_b) {
              FirstCrystalTallyStep.field_h = 1 << var11.field_u;
              MouseWheelInput.field_b = IntrusiveDequeIterator.field_e;
            } else {
              FirstCrystalTallyStep.field_h = FirstCrystalTallyStep.field_h | 1 << var11.field_u;
            }
            if (this.field_n == 0) {
              BallClearingBonus.field_j = BallClearingBonus.field_j + 60;
              LoginMethodToken.field_g = LoginMethodToken.field_g + 50;
            } else {
              BallClearingBonus.field_j = BallClearingBonus.field_j + 800;
              LoginMethodToken.field_g = LoginMethodToken.field_g + 700;
            }
          }
          this.field_l.recordTileAttribution(1 << var11.field_u, true, IntrusiveDequeIterator.field_e);
          stackIn_16_0 = this.field_l.onEntityEnteringTile(param0, param1, param2, param3, (byte) -92, param5, param6);
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_19_0 = var8;
          stackIn_19_1 = new StringBuilder().append("jo.Q(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_p = null;
        if (param0 != 6) {
          field_p = (SpatialSoundEffect) null;
        }
    }

    final int getOverlayCompletionMask(byte param0) {
        if (param0 >= -40) {
          this.getTileSupportFlags(true, true);
          return -2;
        }
        return -2;
    }

    final void drawTileForeground(int param0, int param1, int param2, boolean param3, int param4, int param5) {
        int var7 = 61 % ((param0 - 74) / 41);
        if (param1 != 24) {
          SecondaryIntrusiveHashTable.field_i[this.field_n][this.field_m].drawScaled(param4, -param2 + param5, 2 * param1, param2 * 3);
          return;
        }
        if (24 == param2) {
          SecondaryIntrusiveHashTable.field_i[this.field_n][this.field_m].draw(param4, -param2 + param5);
          return;
        }
        SecondaryIntrusiveHashTable.field_i[this.field_n][this.field_m].drawScaled(param4, -param2 + param5, 2 * param1, param2 * 3);
    }

    final void receiveSpiderWebPropagation(int param0, int param1, int param2, PuzzleTile[][] param3, int param4, int param5, int param6, int param7) {
        try {
          if (param0 <= 92) {
            this.field_m = -82;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "jo.HA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    final TileInspectionEntry showTileTooltip(int param0, TileInspectionEntry param1) {
        RuntimeException var3 = null;
        TileInspectionEntry stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 23525) {
            field_o = -68;
          }
          stackIn_3_0 = PacketBuffer.getOrCreateTileHelpPanel(Bomb.field_y, param1, new CrystalTile(new FloorTile(-1), this.field_n), (byte) -83, EncodedNameLoginCredentials.field_k);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("jo.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
    }
}
