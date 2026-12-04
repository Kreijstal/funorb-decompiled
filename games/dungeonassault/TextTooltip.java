/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextTooltip extends DungeonTooltip {
    private String field_d;
    private String field_g;
    static RgbSprite field_f;
    private String field_e;

    final static LoginCredentials createLoginCredentialsFromText(int param0, boolean param1, String param2, String param3) {
        long var4_long = 0L;
        RuntimeException var4 = null;
        Object var6 = null;
        CharSequence var7 = null;
        LoginCredentials stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 46) {
            field_f = (RgbSprite) null;
          }
          var4_long = 0L;
          var6 = null;
          if (param3.indexOf('@') == -1) {
            var7 = (CharSequence) ((Object) param3);
            var4_long = TextHotspotBounds.encodeBase37AccountName(var7, 2);
          } else {
            var6 = param3;
          }
          stackIn_6_0 = TextLayout.createLoginCredentials(param2, false, var4_long, param1, (String) (var6));
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("qf.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static String normalizeRegistrationPassword(CharSequence param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        char[] var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        char[] var7 = null;
        char[] var8 = null;
        String stackIn_6_0 = null;
        String stackIn_21_0 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = DungeonAssault.field_K;
        try {
          var2_int = param0.length();
          if (var2_int > 20) {
            var2_int = 20;
          }
          var8 = new char[var2_int];
          var7 = var8;
          var3 = var7;
          var4 = 0;
          if (param1 != -1) {
            stackIn_6_0 = (String) null;
            return stackIn_6_0;
          }
          while (var4 < var2_int) {
            var5 = param0.charAt(var4);
            if (var5 >= 65 &&
              90 >= var5) {
              var3[var4] = (char)(-65 + (var5 + 97));
            } else if ((var5 < 97 ||
              var5 > 122) &&
              (var5 < 48 ||
              var5 > 57)) {
              var3[var4] = (char)95;
            } else {
              var3[var4] = (char)var5;
            }
            var4++;
          }
          stackIn_21_0 = new String(var8);
          return stackIn_21_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("qf.E(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearTextTooltipStatics(int param0) {
        if (param0 != -21) {
          String var2 = (String) null;
          TextTooltip.createLoginCredentialsFromText(94, true, (String) null, (String) null);
        }
        field_f = null;
    }

    final RgbSprite renderTooltipSprite(byte param0) {
        int var9 = 0;
        String var10 = null;
        int var11 = DungeonAssault.field_K;
        if (this.field_d == null) {
          return null;
        }
        NormalMappedRenderTargetStack.saveRenderTarget();
        String[] var12 = DialControlRenderer.wrapTextToWidthLimits(InteractiveWidget.field_H.substituteNamedPlaceholders(this.field_d, (byte) -48), new int[]{200}, -63, DungeonOverviewScreen.field_v);
        String[] var2 = var12;
        int var3 = var12.length;
        int var4 = DungeonOverviewScreen.field_v.field_E + DungeonOverviewScreen.field_v.field_H * var3;
        int var5 = DungeonOverviewScreen.field_v.field_H;
        RgbSprite var6 = new RgbSprite(200, var4);
        int var7 = -48 / ((param0 + 58) / 35);
        var6.bindAsRenderTarget();
        String[] var8 = var12;
        for (var9 = 0; var8.length > var9; var9++) {
          var10 = var8[var9];
          DungeonOverviewScreen.field_v.drawCentred(var10, 100, var5, 16777215, -1);
          var5 = var5 + DungeonOverviewScreen.field_v.field_H;
        }
        NormalMappedRenderTargetStack.restoreRenderTarget();
        return var6;
    }

    TextTooltip(String param0, String param1, String param2) {
        try {
          this.field_g = param1;
          this.field_d = param2;
          this.field_e = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "qf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    private final RgbSprite renderWrappedTooltipText(byte param0, int param1) {
        int var9 = 0;
        String var10 = null;
        int var11 = DungeonAssault.field_K;
        NormalMappedRenderTargetStack.saveRenderTarget();
        String[] var12 = DialControlRenderer.wrapTextToWidthLimits(InteractiveWidget.field_H.substituteNamedPlaceholders(this.field_g, (byte) -48), new int[]{param1}, -83, ChatMessage.field_b);
        String[] var3 = var12;
        int var4 = var12.length;
        int var5 = var4 * ChatMessage.field_b.field_H + ChatMessage.field_b.field_E;
        int var6 = ChatMessage.field_b.field_H;
        if (this.field_e != null) {
          var5 = var5 + 2 * ChatMessage.field_b.field_H;
        }
        RgbSprite var7 = new RgbSprite(param1, var5);
        if (param0 <= 22) {
          return (RgbSprite) null;
        }
        var7.bindAsRenderTarget();
        if (null != this.field_e) {
          DungeonOverviewScreen.field_v.drawCentred(InteractiveWidget.field_H.substituteNamedPlaceholders(this.field_e, (byte) -48), param1 >> 1, var6, 16777215, -1);
          var6 = var6 + ChatMessage.field_b.field_H * 2;
        }
        String[] var8 = var12;
        for (var9 = 0; var8.length > var9; var9++) {
          var10 = var8[var9];
          ChatMessage.field_b.drawCentred(var10, param1 >> 1, var6, 16777215, -1);
          var6 = var6 + ChatMessage.field_b.field_H;
        }
        NormalMappedRenderTargetStack.restoreRenderTarget();
        return var7;
    }

    TextTooltip(String param0, String param1) {
        this(param0, param1, param0);
    }

    final void showTooltipInDisplay(int param0, AnimatedTooltipDisplay param1) {
        RgbSprite discarded$0 = null;
        RgbSprite var3 = null;
        try {
          if (param0 != 0) {
            discarded$0 = this.renderWrappedTooltipText((byte) -60, 34);
          }
          var3 = this.renderWrappedTooltipText((byte) 32, -40 + param1.field_b);
          param1.showTooltipSprite(var3, var3.field_v + 8, false, 112, -ChatMessage.field_b.field_H + param1.field_y >> 1);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "qf.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
