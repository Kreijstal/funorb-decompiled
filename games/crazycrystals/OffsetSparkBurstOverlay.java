/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OffsetSparkBurstOverlay extends TileOverlay {
    private SparkBurstTileOverlay field_p;
    private int field_n;
    static QuickChatParameterType field_q;
    static String field_o;
    private int field_r;
    static volatile int field_s;
    static String field_m;

    final static BinaryBitmapFont createBinaryBitmapFont(byte[] param0, int param1) {
        BinaryBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        Object stackIn_2_0 = null;
        BinaryBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == null) {
            stackIn_2_0 = null;
            return (BinaryBitmapFont) (stackIn_2_0);
          }
          if (param1 != 0) {
            OffsetSparkBurstOverlay.createFirstRgbSprite(false);
          }
          var2 = new BinaryBitmapFont(param0, PlayerExplosionAnimation.field_k, MouseWheelInput.field_a, PlayerExplosionAnimation.field_l, SessionMenuAndScoreState.field_c, DecodedSpritePixels.field_c);
          TextLinkRenderer.clearDecodedSpriteData(2188450);
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("tn.K(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final PuzzleTile onFallingObjectImpact(int param0, int param1, PuzzleTile[][] param2, PuzzleTile param3, byte param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6_int = -95 / ((73 - param4) / 42);
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_4_0 = var6;
          stackIn_4_1 = new StringBuilder().append("tn.L(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param4).append(')').toString());
        }
    }

    final boolean canPlayerMoveIntoTile(byte param0, PuzzleTile[][] param1, int param2, int param3, int param4, PlayerTileEntity param5, int param6) {
        RuntimeException var8 = null;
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
          this.field_n = 27;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("tn.G(").append(param0).append(',');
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

    final boolean canEntityMoveIntoTile(int param0, PuzzleTile[][] param1, boolean param2, int param3, int param4, int param5, PositionedTileEntity param6, int param7) {
        RuntimeException var9 = null;
        PuzzleTile var10 = null;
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
          var10 = (PuzzleTile) null;
          this.onFallingObjectImpact(62, 22, (PuzzleTile[][]) null, (PuzzleTile) null, (byte) 49);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_6_0 = var9;
          stackIn_6_1 = new StringBuilder().append("tn.M(").append(param0).append(',');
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

    final boolean canReceiveLaserBeam(boolean param0, PuzzleTile[][] param1, LaserTraceCursor param2) {
        RuntimeException var4 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("tn.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final int getTileSupportFlags(boolean param0, boolean param1) {
        if (!param0) {
          field_m = (String) null;
          return 3;
        }
        return 3;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 >= 74) {
          field_o = null;
          field_m = null;
          field_q = null;
          return;
        }
        field_q = (QuickChatParameterType) null;
        field_o = null;
        field_m = null;
        field_q = null;
    }

    final PuzzleTile updateTileOverlay(PuzzleTile[][] param0, int param1, byte param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        Object stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = -103 % ((param2 + 43) / 51);
          if (!this.field_p.field_s) {
            stackIn_3_0 = this;
          } else {
            stackIn_3_0 = this.field_l;
          }
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("tn.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    OffsetSparkBurstOverlay(PuzzleTile param0, SparkBurstTileOverlay param1, int param2, int param3) {
        super(param0);
        try {
          this.field_r = param3;
          this.field_n = param2;
          this.field_p = param1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "tn.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void beginReconnectLoginStage(byte param0) {
        if (HighScoreSubmission.field_s == 10) {
          ServiceAcknowledgment.showReconnectProgressDialog((byte) 102);
          HighScoreSubmission.field_s = 11;
        } else {
          if (!AchievementSubmission.isLoginStartupAdvanceEnabled((byte) 72)) {
            ServiceAcknowledgment.showReconnectProgressDialog((byte) 102);
            HighScoreSubmission.field_s = 11;
          }
        }
        if (param0 > -125) {
          OffsetSparkBurstOverlay.clearStaticReferences(-62);
        }
        BallTallyStep.field_f = true;
    }

    final boolean allowsBombBlastThrough(byte param0) {
        if (param0 <= 43) {
          OffsetSparkBurstOverlay.clearStaticReferences(91);
          return true;
        }
        return true;
    }

    final int getAttributionTick(int param0) {
        if (param0 != -3445) {
          field_s = 15;
          return this.field_l.getAttributionTick(-3445);
        }
        return this.field_l.getAttributionTick(-3445);
    }

    final void drawTileForeground(int param0, int param1, int param2, boolean param3, int param4, int param5) {
        int var7 = 41 % ((param0 - 74) / 41);
        this.field_p.drawGlowingTileParticles(this.field_r, param2, param1, this.field_n, param5, 5461, param4);
    }

    final boolean canReceiveTeleport(int param0) {
        if (param0 != -4128) {
          return false;
        }
        return true;
    }

    final static RgbSprite createFirstRgbSprite(boolean param0) {
        int var4_int = 0;
        RgbSprite var4 = null;
        int var5 = CrazyCrystals.field_B;
        int var1 = SessionMenuAndScoreState.field_c[0] * PlayerExplosionAnimation.field_l[0];
        byte[] var7 = DecodedSpritePixels.field_c[0];
        int[] var3 = new int[var1];
        RgbSprite var4Lifetime1;
        int var4_intLifetime1;
        if (param0) {
          for (var4_int = 0; var1 > var4_int; var4_int++) {
            var3[var4_int] = BouncyBall.field_z[SpiderWebTile.bitwiseAnd(255, (int) var7[var4_int])];
          }
          var4 = new RgbSprite(SecondaryIntrusiveDeque.field_c, CloneableTileOverlay.field_o, PlayerExplosionAnimation.field_k[0], MouseWheelInput.field_a[0], PlayerExplosionAnimation.field_l[0], SessionMenuAndScoreState.field_c[0], var3);
          TextLinkRenderer.clearDecodedSpriteData(2188450);
          return var4;
        }
        OffsetSparkBurstOverlay.clearStaticReferences(87);
        for (var4_intLifetime1 = 0; var1 > var4_intLifetime1; var4_intLifetime1++) {
          var3[var4_intLifetime1] = BouncyBall.field_z[SpiderWebTile.bitwiseAnd(255, (int) var7[var4_intLifetime1])];
        }
        var4Lifetime1 = new RgbSprite(SecondaryIntrusiveDeque.field_c, CloneableTileOverlay.field_o, PlayerExplosionAnimation.field_k[0], MouseWheelInput.field_a[0], PlayerExplosionAnimation.field_l[0], SessionMenuAndScoreState.field_c[0], var3);
        TextLinkRenderer.clearDecodedSpriteData(2188450);
        return var4Lifetime1;
    }

    final PuzzleTile applyBombBlast(PuzzleTile param0, int param1, int param2, PuzzleTile[][] param3, RgbSprite[] param4, byte param5) {
        RuntimeException var7 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_l = this.field_l.applyBombBlast(param0, param1, param2, param3, param4, param5);
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_4_0 = var7;
          stackIn_4_1 = new StringBuilder().append("tn.H(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param5).append(')').toString());
        }
    }

    final int getAttributedPlayerMask(boolean param0) {
        if (param0) {
          this.field_p = (SparkBurstTileOverlay) null;
          return this.field_l.getAttributedPlayerMask(false);
        }
        return this.field_l.getAttributedPlayerMask(false);
    }

    static {
        field_o = "This ball is disoriented. Remember, you can always click for a hint or a reminder!";
        field_s = -1;
        field_q = new QuickChatParameterType(10, 2, 2, 0);
        field_m = "Spider Web";
    }
}
