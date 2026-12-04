/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NameSuggestionsPanel extends DequeWidgetContainer implements WidgetActivationListener {
    private String[] field_B;
    private InteractiveWidget[] field_D;
    private NameSuggestionListener field_E;
    static IntrusiveDeque field_A;
    static String field_z;
    static int[] field_H;
    static int field_F;
    static String field_C;

    public final void onWidgetActivated(byte param0, int param1, int param2, int param3, InteractiveWidget param4) {
        int var7 = 0;
        int var6_int = 0;
        int var8 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var8 = CrazyCrystals.field_B;
        try {
          var6_int = 26 / ((83 - param0) / 36);
          for (var7 = 0; var7 < this.field_B.length; var7++) {
            if (this.field_D[var7] == param4) {
              this.field_E.onNameSuggestionSelected(this.field_B[var7], -23752);
            }
          }
          if (param4 == this.field_D[this.field_B.length]) {
            this.field_E.onNameSuggestionsRefreshRequested(20);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_13_0 = var6;
          stackIn_13_1 = new StringBuilder().append("nh.BA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final boolean handleKey(int param0, int param1, UiWidget param2, char param3) {
        RuntimeException var5 = null;
        boolean stackIn_5_0 = false;
        boolean stackIn_9_0 = false;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (param0 == 98) {
            stackIn_5_0 = this.focusPreviousChild((byte) -73, param2);
            return stackIn_5_0;
          }
          if (param0 != 99) {
            return false;
          }
          stackIn_9_0 = this.focusNextChild(param2, -25911);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("nh.AA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    final static ModelMesh decodePackedLogoMesh(int param0, CipherPacketBuffer param1) {
        int var7 = 0;
        ModelMesh stackIn_25_0 = null;
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        ModelMesh var5 = null;
        int var6 = 0;
        int var8 = 0;
        var8 = CrazyCrystals.field_B;
        try {
          var2_int = param1.readBits((byte) -79, 8);
          if (var2_int > 0) {
            throw new IllegalStateException("" + var2_int);
          }
          var3 = BallClearingBonus.readBooleanBit(1, param1) ? 1 : 0;
          var4 = BallClearingBonus.readBooleanBit(param0 ^ -31742, param1) ? 1 : 0;
          var5 = new ModelMesh();
          var5.field_n = (short)param1.readBits((byte) -87, 16);
          var5.field_L = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_L);
          if (param0 != -31741) {
            field_z = (String) null;
          }
          var5.field_G = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_G);
          var5.field_b = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_b);
          var5.field_I = (short)param1.readBits((byte) -56, 16);
          var5.field_K = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_K);
          var5.field_g = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_g);
          var5.field_c = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_c);
          if (var3 != 0) {
            var5.field_D = (short)param1.readBits((byte) -73, 16);
            var5.field_a = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_a);
            var5.field_N = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_N);
            var5.field_u = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_u);
            var5.field_A = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_A);
            var5.field_v = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_v);
            var5.field_R = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_R);
          }
          if (var4 != 0) {
            param1.readBits((byte) -94, 16);
            var5.field_l = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_l);
            var5.field_r = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_r);
            var5.field_J = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_J);
            var5.field_k = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_k);
            var5.field_w = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_w);
          }
          if (BallClearingBonus.readBooleanBit(1, param1)) {
            var5.field_B = TextMenuButton.readPackedShortArray((byte) -2, param1, 16, var5.field_B);
          }
          if (BallClearingBonus.readBooleanBit(param0 ^ -31742, param1)) {
            var5.field_o = Bomb.readPackedByteArray(16, 2048, param1, var5.field_o);
            var6 = 0;
            for (var7 = 0; var5.field_o.length > var7; var7++) {
              if (var6 < (255 & var5.field_o[var7])) {
                var6 = var5.field_o[var7] & 255;
              }
            }
            if (0 != var6) {
              var5.field_s = (byte)(var6 + 1);
            } else {
              var5.field_o = null;
            }
          }
          stackIn_25_0 = var5;
          return stackIn_25_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_28_0 = var2;
          stackIn_28_1 = new StringBuilder().append("nh.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(')').toString());
        }
    }

    final static Class resolveTypeDescriptor(byte param0, String param1) throws ClassNotFoundException {
        int var2_int = 0;
        RuntimeException var2 = null;
        Class stackIn_3_0 = null;
        Class stackIn_7_0 = null;
        Class stackIn_10_0 = null;
        Class stackIn_13_0 = null;
        Class stackIn_17_0 = null;
        Class stackIn_20_0 = null;
        Class stackIn_24_0 = null;
        Class stackIn_28_0 = null;
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1.equals("B")) {
            stackIn_3_0 = Byte.TYPE;
            return stackIn_3_0;
          }
          var2_int = 59 % ((36 - param0) / 42);
          if (param1.equals("I")) {
            stackIn_7_0 = Integer.TYPE;
            return stackIn_7_0;
          }
          if (param1.equals("S")) {
            stackIn_10_0 = Short.TYPE;
            return stackIn_10_0;
          }
          if (param1.equals("J")) {
            stackIn_13_0 = Long.TYPE;
            return stackIn_13_0;
          }
          if (param1.equals("Z")) {
            stackIn_17_0 = Boolean.TYPE;
            return stackIn_17_0;
          }
          if (param1.equals("F")) {
            stackIn_20_0 = Float.TYPE;
            return stackIn_20_0;
          }
          if (param1.equals("D")) {
            stackIn_24_0 = Double.TYPE;
            return stackIn_24_0;
          }
          if (!param1.equals("C")) {
            return Class.forName(param1);
          }
          stackIn_28_0 = Character.TYPE;
          return stackIn_28_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_31_0 = var2;
          stackIn_31_1 = new StringBuilder().append("nh.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(')').toString());
        }
    }

    final static void writeAchievementSubmission(int param0, byte param1, AchievementSubmission param2) {
        CipherPacketBuffer var5 = null;
        int var4 = 0;
        if (param1 > -13) {
          return;
        }
        try {
          var5 = HighScoreNameEntry.field_f;
          var5.writeCipheredByte(8, param0);
          var5.position = var5.position + 1;
          var4 = var5.position;
          var5.writeByte(true, 1);
          var5.writeByte(true, param2.field_i);
          var5.writeByte(true, param2.field_k);
          var5.writeInt(param2.field_n, -16384);
          var5.writeInt(param2.field_h, -16384);
          var5.writeInt(param2.field_f, -16384);
          var5.writeInt(param2.field_l, -16384);
          var5.appendCrc32(var4, (byte) -79);
          var5.backpatchByteLength((byte) 61, -var4 + var5.position);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "nh.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawWidget(int param0, byte param1, int param2, int param3) {
        super.drawWidget(param0, (byte) -30, param2, param3);
        if (param1 > -12) {
          this.field_E = (NameSuggestionListener) null;
        }
        if (param3 != 0) {
          return;
        }
        BitmapFont var5 = AsyncUrlDownload.field_h;
        if (null != this.field_B) {
          var5.drawParagraph(IntrusiveDeque.field_b, this.field_r + param2, this.field_j + param0, this.field_g, 20, 16777215, -1, 0, 0, var5.field_u + var5.field_o);
        }
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        if (param0 != -7397) {
          return;
        }
        field_H = null;
        field_A = null;
        field_z = null;
        field_C = null;
    }

    NameSuggestionsPanel(NameSuggestionListener param0) {
        super(0, 0, 0, 0, (WidgetRenderer) null);
        try {
          this.field_E = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "nh.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final void setNameSuggestions(String[] param0, int param1) {
        int var4_int = 0;
        int var5 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        TextLinkRenderer var4 = null;
        int var6 = 0;
        var6 = CrazyCrystals.field_B;
        try {
          this.field_v.clear(param1 ^ 22800);
          if (param0 != null &&
            param0.length != 0) {
            var3_int = param0.length;
            this.field_B = new String[var3_int];
            for (var4_int = 0; var4_int < var3_int; var4_int++) {
              this.field_B[var4_int] = BombCountStep.formatCanonicalDisplayName((byte) 127, (CharSequence) ((Object) param0[var4_int])).replace(' ', ' ');
            }
            var4 = new TextLinkRenderer(AsyncUrlDownload.field_h, 0, 1);
            this.field_D = new InteractiveWidget[var3_int + 1];
            for (var5 = param1; var3_int > var5; var5++) {
              this.field_D[var5] = new InteractiveWidget(this.field_B[var5], (WidgetEventListener) (this));
              this.field_D[var5].field_i = (WidgetRenderer) ((Object) var4);
              this.field_D[var5].field_t = KeyRevealStep.field_l;
              this.field_D[var5].setBounds(15, 0, 16 * var5 + 20, 80, (byte) -52);
              this.addChild(this.field_D[var5], param1 + 60);
            }
            this.field_D[var3_int] = new InteractiveWidget(SpiderAttackPlayerAnimation.field_p, (WidgetEventListener) (this));
            this.field_D[var3_int].field_i = (WidgetRenderer) ((Object) var4);
            this.field_D[var3_int].setBounds(15, 0, 20 + (1 + var3_int) * 16, 100, (byte) -52);
            this.addChild(this.field_D[var3_int], param1 - 118);
            return;
          }
          this.field_B = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_16_0 = var3;
          stackIn_16_1 = new StringBuilder().append("nh.B(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_A = new IntrusiveDeque();
        field_C = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled.";
    }
}
