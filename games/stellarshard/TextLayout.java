/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextLayout {
    static int field_b;
    TextLineMetrics[] field_a;
    static OverlayUiTheme field_d;
    static String field_c;

    final static void drawHalfBlendedRgbGradientSpan(int param0, int param1, int param2, int param3, int[] param4, byte param5, int param6, int param7, int param8, int param9) {
        int[] var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int[] var17 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var10_ref = null;
        var16 = stellarshard.field_B;
        try {
          while (true) {
            param8--;
            if (param8 < 0) {
              if (param5 < 44) {
                TextLayout.clearDeclaredStaticReferences((byte) -20);
              }
              return;
            }
            var17 = param4;
            var10 = var17;
            var11 = param6;
            var12 = param7;
            var13 = param0;
            var14 = param2;
            var15 = (var17[var11] & 16711422) >> 1;
            var10[var11] = var15 + ((DirectByteStorage.bitwiseAnd(var13, 33423701) >> 9) + (DirectByteStorage.bitwiseAnd(var12, 33423361) >> 1) + (DirectByteStorage.bitwiseAnd(33520910, var14) >> 17));
            param2 = param2 + param1;
            param7 = param7 + param9;
            param0 = param0 + param3;
            param6++;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10_ref = decompiledCaughtException;
          stackIn_8_0 = var10_ref;
          stackIn_8_1 = new StringBuilder().append("vk.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(')').toString());
        }
    }

    final int getXForTextOffset(int param0, int param1) {
        TextLineMetrics var5 = null;
        int var4 = 0;
        int var6 = stellarshard.field_B;
        TextLineMetrics[] var7 = this.field_a;
        TextLineMetrics[] var3 = var7;
        int var4Lifetime1;
        for (var4 = 0; var4 < var7.length; var4++) {
          var5 = var7[var4];
          if (!(var5.field_a.length <= param0)) {
            return var5.field_a[param0];
          }
          param0 = param0 - (var5.field_a.length - 1);
        }
        var4Lifetime1 = -13 % ((param1 + 80) / 45);
        return 0;
    }

    final int getLayoutHeight(int param0) {
        int stackIn_7_0 = 0;
        if (param0 != 17201) {
          field_d = (OverlayUiTheme) null;
        }
        if (null != this.field_a &&
          this.field_a.length > 0) {
          stackIn_7_0 = this.field_a[this.field_a.length - 1].field_c - this.field_a[0].field_b;
        } else {
          stackIn_7_0 = 0;
        }
        return stackIn_7_0;
    }

    final int computeJustificationStep(String param0, boolean param1, int param2, int param3) {
        int var8 = 0;
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var9 = 0;
        int var10 = 0;
        int stackIn_16_0 = 0;
        int stackIn_16_1 = 0;
        int stackIn_17_0 = 0;
        int stackIn_19_0 = 0;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var10 = stellarshard.field_B;
        try {
          var5_int = 0;
          var6 = param1 ? 1 : 0;
          var7 = param0.length();
          for (var8 = 0; var7 > var8; var8++) {
            var9 = param0.charAt(var8);
            if (var9 != 60) {
              if (62 != var9) {
                if (var6 == 0 &&
                  var9 == 32) {
                  var5_int++;
                }
              } else {
                var6 = 0;
              }
            } else {
              var6 = 1;
            }
          }
          if (var5_int <= 0) {
            stackIn_19_0 = 0;
            return stackIn_19_0;
          }
          stackIn_16_0 = param2 - param3 << 8;
          stackIn_16_1 = var5_int;
          stackIn_17_0 = stackIn_16_0 / stackIn_16_1;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_22_0 = var5;
          stackIn_22_1 = new StringBuilder().append("vk.I(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final int getLineIndexForTextOffset(int param0, int param1) {
        int var3 = 0;
        TextLineMetrics var4 = null;
        int var5 = stellarshard.field_B;
        if (param0 <= 47) {
          return 15;
        }
        for (var3 = 0; this.field_a.length > var3; var3++) {
          var4 = this.field_a[var3];
          if (var4.field_a.length > param1) {
            return var3;
          }
          param1 = param1 - (-1 + var4.field_a.length);
        }
        return this.field_a.length;
    }

    final int getTextOffsetAt(int param0, byte param1, int param2) {
        int var5 = 0;
        int var4;
        TextLineMetrics var6;
        int var7;
        int var8;
        var8 = stellarshard.field_B;
        if (null != this.field_a &&
          this.field_a.length != 0 &&
          this.field_a[0].field_b <= param2) {
          if (param2 > this.field_a[this.field_a.length - 1].field_c) {
            return -1;
          }
          if (this.field_a.length == 1) {
            return this.field_a[0].findNearestCharacterIndex(param0, (byte) -127);
          }
          var4 = 0;
          if (param1 != -53) {
            return -68;
          }
          for (var5 = 0; var5 < this.field_a.length; var5++) {
            var6 = this.field_a[var5];
            if (var6.field_b <= param2 &&
              param2 <= var6.field_c) {
              var7 = var6.findNearestCharacterIndex(param0, (byte) -125);
              if (-1 == var7) {
                return -1;
              }
              return var4 + var7;
            }
            var4 = var4 + (var6.field_a.length - 1);
          }
          return -1;
        }
        return -1;
    }

    final int getMaxLineRightX(boolean param0) {
        int var4 = 0;
        int var2;
        TextLineMetrics[] var3;
        TextLineMetrics var5;
        int var7;
        int[] var8;
        int var6;
        var7 = stellarshard.field_B;
        if (param0) {
          var8 = (int[]) null;
          TextLayout.drawHalfBlendedRgbGradientSpan(67, 4, 37, 82, (int[]) null, (byte) 83, 103, -77, 12, -12);
        }
        var2 = -1;
        if (null != this.field_a) {
          var3 = this.field_a;
          for (var4 = 0; var4 < var3.length; var4++) {
            var5 = var3[var4];
            if (var5 != null) {
              var6 = var5.getRightX(83);
              if (var2 < var6) {
                var2 = var6;
              }
            }
          }
        }
        return var2;
    }

    final static void setPendingAccountNameValidationResponse(byte param0, boolean param1) {
        SecondaryNodeQueue.field_f.setValidationResponse(param1, true);
        int var2 = 101 % ((param0 + 86) / 33);
    }

    final static void resendHighscoreSubmissionsAndRankingQueries(byte param0, int param1) {
        int var3 = 0;
        PendingHighscoreSubmission var4 = null;
        PendingRankingTableRequest var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = stellarshard.field_B;
        try {
          var4 = (PendingHighscoreSubmission) (AccountValidationStatus.field_f.beginForward(-77));
          while (var4 != null) {
            MatchingFieldValidator.writeHighscoreSubmissionPacket(param1, var4, (byte) 80);
            var4 = (PendingHighscoreSubmission) (AccountValidationStatus.field_f.nextForward((byte) 120));
          }
          if (param0 >= -104) {
            TextLayout.setPendingAccountNameValidationResponse((byte) -101, false);
          }
          var5 = (PendingRankingTableRequest) (DefaultTextWidgetRenderer.field_g.beginForward(-91));
          while (var5 != null) {
            RichTextLayout.writeRankingTableRequestPacket(param1, var5, 77);
            var5 = (PendingRankingTableRequest) (DefaultTextWidgetRenderer.field_g.nextForward((byte) -121));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2), "vk.G(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_d = null;
        field_c = null;
        if (param0 < 103) {
          TextLayout.clearDeclaredStaticReferences((byte) 93);
        }
    }

    static {
        field_b = -1;
        field_d = new OverlayUiTheme();
        field_c = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!#$%&'*+-/=?^_{}~";
    }
}
