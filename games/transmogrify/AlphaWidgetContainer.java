/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlphaWidgetContainer extends SingleChildWidgetContainer {
    static NineSliceSpriteRenderer field_B;
    static String field_C;
    static String field_z;
    static int field_D;
    static int field_y;
    int field_A;

    public AlphaWidgetContainer() {
        super(0, 0, 0, 0, (WidgetRenderer) null, (WidgetEventListener) null);
        this.field_A = 256;
    }

    AlphaWidgetContainer(UiWidget param0) {
        super(param0.field_p, param0.field_n, param0.field_l, param0.field_h, (WidgetRenderer) null, (WidgetEventListener) null);
        try {
          param0.setBounds(-128, 0, 0, this.field_l, this.field_h);
          this.field_v = param0;
          this.field_A = 256;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "gl.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearAlphaContainerStaticReferences(int param0) {
        field_C = null;
        field_z = null;
        field_B = null;
        if (param0 != 2483) {
          AlphaWidgetContainer.disposeAudioOutputs(-39);
        }
    }

    final static void writeEncryptedCredentialBlock(byte param0, java.math.BigInteger param1, java.math.BigInteger param2, byte[] param3, PacketBuffer param4, int param5, int param6) {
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
        int var11 = 0;
        int[] var12 = null;
        int[] var13 = null;
        int var9Lifetime1;
        var10 = Transmogrify.field_A ? 1 : 0;
        try {
          var7_int = LeaderboardPlayerEntry.alignLengthToEightBytes(0, param5);
          if (null == ClientAppletAndStartupResources.field_a) {
            ClientAppletAndStartupResources.field_a = new java.security.SecureRandom();
          }
          var13 = new int[4];
          var12 = var13;
          var8 = var12;
          for (var9 = 0; var9 < 4; var9++) {
            var8[var9] = ClientAppletAndStartupResources.field_a.nextInt();
          }
          if (NineSliceSpriteRenderer.field_b == null ||
            !(var7_int <= NineSliceSpriteRenderer.field_b.payload.length)) {
            NineSliceSpriteRenderer.field_b = new PacketBuffer(var7_int);
          }
          NineSliceSpriteRenderer.field_b.position = 0;
          NineSliceSpriteRenderer.field_b.writeBytes((byte) -10, param3, param5, param6);
          NineSliceSpriteRenderer.field_b.padZerosTo(-30190, var7_int);
          NineSliceSpriteRenderer.field_b.encryptXtea(var13, 111);
          if (CheckboxStyle.field_c == null ||
            !(CheckboxStyle.field_c.payload.length >= 100)) {
            CheckboxStyle.field_c = new PacketBuffer(100);
          }
          CheckboxStyle.field_c.position = 0;
          CheckboxStyle.field_c.writeByte(6389, 10);
          var11 = 0;
          var9Lifetime1 = var11;
          while (4 > var11) {
            CheckboxStyle.field_c.writeInt(-119, var13[var11]);
            var11++;
          }
          CheckboxStyle.field_c.writeShort(param5, -159688920);
          CheckboxStyle.field_c.applyRsa(param2, -119, param1);
          param4.writeBytes((byte) -29, CheckboxStyle.field_c.payload, CheckboxStyle.field_c.position, 0);
          param4.writeBytes((byte) -108, NineSliceSpriteRenderer.field_b.payload, NineSliceSpriteRenderer.field_b.position, 0);
          if (param0 >= -116) {
            field_B = (NineSliceSpriteRenderer) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_23_0 = var7;
          stackIn_23_1 = new StringBuilder().append("gl.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',');
          if (param2 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',');
          if (param3 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',');
          if (param4 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final void drawWidget(int param0, int param1, int param2, byte param3) {
        if (0 != param2) {
          return;
        }
        if (this.field_v == null) {
          return;
        }
        if (this.field_A == 0) {
          return;
        }
        if (256 == this.field_A) {
          this.field_v.drawWidget(param0 + this.field_p, this.field_n + param1, param2, (byte) -12);
          return;
        }
        int var6 = -59 / ((77 - param3) / 34);
        Sprite var7 = new Sprite(this.field_v.field_l, this.field_v.field_h);
        CrossfadingMidiPcmStream.pushSpriteRasterTarget(var7, 256);
        this.field_v.drawWidget(0, 0, param2, (byte) -117);
        SingleChildWidgetContainer.restoreGraphicsState(true);
        var7.drawWithOpacity(this.field_p + param0, this.field_n + param1, this.field_A);
    }

    final static void disposeAudioOutputs(int param0) {
        if (param0 != 31107) {
          field_B = (NineSliceSpriteRenderer) null;
        }
        if (null != Bzip2State.field_h) {
          Bzip2State.field_h.dispose();
        }
        if (StartupLogoAndArchiveText.field_a != null) {
          StartupLogoAndArchiveText.field_a.dispose();
        }
    }

    static {
        field_z = "Just play";
        field_C = "This entry doesn't match";
        field_D = 0;
    }
}
