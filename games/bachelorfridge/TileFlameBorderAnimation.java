/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TileFlameBorderAnimation extends TileEffect {
    static String field_g;
    private int field_h;
    private int field_j;
    static String field_i;
    private int field_f;

    private final int advanceFlameHeight(int param0) {
        this.field_h = this.field_h + 1;
        if (param0 < 15) {
          return -105;
        }
        return (int)(30.0 * (Math.sin((double)this.field_h) * Math.sin((double)this.field_h / 10.0) * Math.cos((double)this.field_h / 23.0) * Math.sin((double)this.field_h / 3.4) + 1.0) * Math.max(Math.min(Math.pow(0.5 + Math.sin((double)this.field_j / 20.0), 6.0), 1.0), 0.0));
    }

    private final void drawHorizontalFlameEdge(int param0, int param1, int param2, int param3) {
        int var5 = 0;
        int var6 = BachelorFridge.field_y;
        if (param0 <= 7) {
          field_i = (String) null;
        }
        for (var5 = param2; param3 > var5; var5++) {
          TileFlameAndSharedArtwork.drawFadingFlameColumn(var5, (byte) -121, this.advanceFlameHeight(58), param1);
        }
    }

    public static void releaseStatics(int param0) {
        field_i = null;
        field_g = null;
        if (param0 != 16) {
          field_g = (String) null;
        }
    }

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        super.drawTileEffectUnderlay(param0, param1 ^ param1, param2);
        this.drawFlameBorder(param0 + 32, param1 + 8192, param2 + 64, param2 + 128, 64 + param0);
        this.drawFlameBorder(param0, 8192, param2 + 128, param2 + 64, 32 + param0);
        this.drawFlameBorder(param0 + 32, 8192, 64 + param2, param2, 0 + param0);
        this.drawFlameBorder(64 + param0, 8192, param2, 64 + param2, 32 + param0);
    }

    final static boolean containsCurrentPasswordIgnoringCase(String param0, int param1) {
        RuntimeException var2 = null;
        boolean stackIn_8_0 = false;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null == RetryMessageAndSearchFilterState.field_b) {
            return false;
          }
          if (param1 != -1) {
            field_g = (String) null;
          }
          stackIn_8_0 = !(param0.toLowerCase().indexOf(RetryMessageAndSearchFilterState.field_b.toLowerCase()) < 0);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_11_0 = var2;
          stackIn_11_1 = new StringBuilder().append("mw.K(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        if (!param1) {
          field_g = (String) null;
        }
    }

    private final void drawVerticalFlameEdge(int param0, int param1, int param2, int param3) {
        int var5 = 0;
        int var6 = BachelorFridge.field_y;
        for (var5 = param2; var5 < param1; var5++) {
          TileFlameAndSharedArtwork.drawFadingFlameColumn(param0, (byte) -113, this.advanceFlameHeight(param3 - 83), var5);
        }
        if (param3 != 128) {
          this.drawFlameBorder(93, -70, 105, 70, 45);
        }
    }

    final boolean advanceTileEffect(int param0) {
        CreatureFeedingTutorialLesson.initializeFlameColorRamp((byte) 113);
        if (Math.max(Math.min(Math.pow(0.5 + Math.sin((double)this.field_j / 20.0), 6.0), 1.0), 0.0) <= 0.1) {
          this.field_f = this.field_f + 1;
        } else {
          this.field_h = this.field_f;
        }
        if (param0 < 21) {
          this.drawFlameBorder(59, -57, -3, -24, 64);
        }
        this.field_j = this.field_j + 1;
        if (!((double)this.field_j > 62.83185307179586)) {
          return false;
        }
        return true;
    }

    private final void drawFlameBorder(int param0, int param1, int param2, int param3, int param4) {
        int var6;
        int var7;
        int var8;
        var8 = BachelorFridge.field_y;
        param0 = param0 - param4;
        param3 = param3 - param2;
        if (param1 != 8192) {
          this.drawVerticalFlameEdge(-46, 96, 57, -19);
        }
        if (param0 == 0) {
          if (0 <= param3) {
            this.drawHorizontalFlameEdge(117, param4, param2, 1 + param3);
          } else {
            this.drawHorizontalFlameEdge(85, param4, param2 + param3, 1 - param3);
          }
          return;
        }
        if (param3 == 0) {
          if (param0 >= 0) {
            this.drawVerticalFlameEdge(param2, param0 + 1, param4, 128);
          } else {
            this.drawVerticalFlameEdge(param2, -param0 + 1, param0 + param4, 128);
          }
          return;
        }
        if (0 > param0 + param3) {
          param2 = param2 + param3;
          param3 = -param3;
          param4 = param4 + param0;
          param0 = -param0;
        }
        if (param3 <= param0) {
          param2 = param2 << 16;
          param2 = param2 + 32768;
          param3 = param3 << 16;
          var6 = (int)Math.floor((double)param3 / (double)param0 + 0.5);
          param0 = param0 + param4;
          while (param4 <= param0) {
            var7 = param2 >> 16;
            TileFlameAndSharedArtwork.drawFadingFlameColumn(var7, (byte) -127, this.advanceFlameHeight(param1 ^ 8296), param4);
            param2 = param2 + var6;
            param4++;
          }
        } else {
          param4 = param4 << 16;
          param4 = param4 + 32768;
          param0 = param0 << 16;
          var6 = (int)Math.floor(0.5 + (double)param0 / (double)param3);
          param3 = param3 + param2;
          while (param3 >= param2) {
            var7 = param4 >> 16;
            TileFlameAndSharedArtwork.drawFadingFlameColumn(param2, (byte) -115, this.advanceFlameHeight(99), var7);
            param4 = param4 + var6;
            param2++;
          }
        }
    }

    TileFlameBorderAnimation(BattleScreen param0, int param1, int param2) {
        super(param0, param1, param2);
        this.field_h = 0;
        try {
          CreatureFeedingTutorialLesson.initializeFlameColorRamp((byte) 17);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "mw.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void registerSimpleMoveDefinition(byte param0, int param1, int param2, int param3, String param4, String param5, int param6, int param7) {
        try {
          WhirlpoolDigest.field_e[VerticalGradientOperator.field_m] = (MoveDefinition) ((Object) new CreatureMovementDefinition(param7, param3, param1, param4, param5, param6, param2));
          VerticalGradientOperator.field_m = VerticalGradientOperator.field_m + 1;
          if (param0 > -117) {
            String var9 = (String) null;
            TileFlameBorderAnimation.containsCurrentPasswordIgnoringCase((String) null, -49);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "mw.L(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ',' + param6 + ',' + param7 + ')');
        }
    }

    static {
        field_g = "Offer rematch";
        field_i = "CRC mismatch - unable to get a valid download. Please check any firewall/antivirus/filtering software.";
    }
}
