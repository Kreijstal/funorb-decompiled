/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxPainter implements WidgetRenderer {
    private int field_h;
    private int field_e;
    private int field_l;
    private int field_i;
    static int field_g;
    private int field_p;
    static RgbSprite field_a;
    private int field_c;
    private int field_d;
    private int field_o;
    private int field_k;
    static String field_b;
    private int field_n;
    static String field_m;
    private BitmapFont field_f;
    static int field_q;
    private int field_j;

    public final void paintWidget(boolean param0, int param1, UiWidget param2, int param3, int param4) {
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        CheckboxWidget var11 = null;
        try {
          if (param2 instanceof CheckboxWidget) {
            stackIn_3_0 = (UiWidget) (param2);
          } else {
            stackIn_3_0 = null;
          }
          var11 = (CheckboxWidget) (stackIn_3_0);
          if (var11 != null) {
            param0 = param0 & var11.field_E;
          }
          var7 = 5592405;
          if (param0) {
            var7 = 16777215;
          }
          SoftwareRasterizer.fillRectangle(param2.field_o + param4, param3 + param2.field_m, param2.field_w, param2.field_k, this.field_p);
          var8 = this.field_h + (param4 + param2.field_o);
          var9 = this.field_o + (param2.field_m + param3);
          SoftwareRasterizer.drawRectangleShadow(var8, var9, this.field_e, this.field_k, 5592405);
          SoftwareRasterizer.fillRectangle(var8, var9, this.field_e, this.field_k, var7);
          if (var11.field_A) {
            SoftwareRasterizer.drawLine(var8, var9, var8 + this.field_e, var9 + this.field_k, 1);
            SoftwareRasterizer.drawLine(var8 + this.field_e, var9, var8, var9 + this.field_k, 1);
          }
          if (null != this.field_f) {
            var10 = this.field_l + (this.field_e + this.field_h);
            this.field_f.drawParagraph(param2.field_p, var10 + (param4 + param2.field_o), this.field_n + param3 + param2.field_m, param2.field_w - this.field_l - var10, param2.field_k - (this.field_l << 1), this.field_i, this.field_c, this.field_j, this.field_d, 0);
          }
          if (param1 > 94) {
            return;
          }
          this.field_i = -108;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_19_0 = var6;
          stackIn_19_1 = new StringBuilder().append("hb.J(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = -27 / ((-26 - param0) / 63);
        field_m = null;
        field_b = null;
        field_a = null;
    }

    final static void writeHybridEncryptedPayload(byte[] param0, java.math.BigInteger param1, java.math.BigInteger param2, byte param3, int param4, int param5, PacketBuffer param6) {
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int[] var8 = null;
        int var9 = 0;
        int var10 = 0;
        java.awt.Canvas var11 = null;
        int var12 = 0;
        int[] var13 = null;
        int[] var14 = null;
        int var9Lifetime1;
        var10 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var7_int = ClientSocketSupport.alignLengthToEightBytes(-17077, param4);
          if (null == MembershipOfferSupport.field_c) {
            MembershipOfferSupport.field_c = new java.security.SecureRandom();
          }
          var14 = new int[4];
          var13 = var14;
          var8 = var13;
          for (var9 = 0; 4 > var9; var9++) {
            var8[var9] = MembershipOfferSupport.field_c.nextInt();
          }
          if (null == GameAppletShell.field_h ||
            !(var7_int <= GameAppletShell.field_h.payload.length)) {
            GameAppletShell.field_h = new PacketBuffer(var7_int);
          }
          GameAppletShell.field_h.position = 0;
          GameAppletShell.field_h.writeBytes(param4, param5, 29211, param0);
          GameAppletShell.field_h.padZerosTo((byte) -39, var7_int);
          if (param3 > -25) {
            var11 = (java.awt.Canvas) null;
            CheckboxPainter.detachCanvasInputListeners(120, (java.awt.Canvas) null);
          }
          GameAppletShell.field_h.encryptXtea(var14, 7221);
          if (null == SecondaryNodeHashTable.field_e ||
            !(SecondaryNodeHashTable.field_e.payload.length >= 100)) {
            SecondaryNodeHashTable.field_e = new PacketBuffer(100);
          }
          SecondaryNodeHashTable.field_e.position = 0;
          SecondaryNodeHashTable.field_e.writeByte(10, (byte) -86);
          var12 = 0;
          var9Lifetime1 = var12;
          while (var12 < 4) {
            SecondaryNodeHashTable.field_e.writeInt(var14[var12], (byte) -8);
            var12++;
          }
          SecondaryNodeHashTable.field_e.writeShort(param4, -17402);
          SecondaryNodeHashTable.field_e.applyRsa(param2, param1, 0);
          param6.writeBytes(SecondaryNodeHashTable.field_e.position, 0, 29211, SecondaryNodeHashTable.field_e.payload);
          param6.writeBytes(GameAppletShell.field_h.position, 0, 29211, GameAppletShell.field_h.payload);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_23_0 = var7;
          stackIn_23_1 = new StringBuilder().append("hb.C(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',');
          if (param2 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(')').toString());
        }
    }

    final static void detachCanvasInputListeners(int param0, java.awt.Canvas param1) {
        KeyboardListenerRemoval.detachKeyboardListeners(param0 ^ 4, (java.awt.Component) ((Object) param1));
        DraggableWidgetContainer.detachMouseListeners((java.awt.Component) ((Object) param1), 1);
        if (param0 != -5) {
          return;
        }
        try {
          if (ByteArrayPoolSupport.field_e != null) {
            ByteArrayPoolSupport.field_e.detach((java.awt.Component) ((Object) param1), (byte) 12);
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "hb.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static int pollAccountCreationRequest(int param0, String param1, int param2, String param3, int param4, String param5, boolean param6) {
        AccountCredentialValue var7 = null;
        RuntimeException var7_ref = null;
        int var8 = 0;
        AccountCredentialValue var9 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var8 = 85 % ((param0 - 53) / 54);
          var7 = new AccountCredentialValue(param5);
          var9 = new AccountCredentialValue(param3);
          stackIn_1_0 = DequeWidgetContainer.pollAccountRequest(param1, param4, var9, var7, 0, param2, param6);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_4_0 = var7_ref;
          stackIn_4_1 = new StringBuilder().append("hb.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param6).append(')').toString());
        }
    }

    CheckboxPainter(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        this.field_d = 1;
        this.field_j = 1;
        try {
          this.field_e = param8;
          this.field_l = param1;
          this.field_h = param5;
          this.field_n = param2;
          this.field_i = param3;
          this.field_o = param6;
          this.field_f = param0;
          this.field_c = param4;
          this.field_k = param7;
          this.field_p = param9;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "hb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ')');
        }
    }

    static {
        field_m = "Hard";
    }
}
