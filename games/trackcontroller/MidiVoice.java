/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MidiVoice extends IntrusiveNode {
    int field_s;
    int field_t;
    PcmSampleStream field_l;
    int field_F;
    int field_A;
    int field_v;
    int field_u;
    static Archive field_x;
    static int field_z;
    PcmSample field_n;
    int field_p;
    MidiInstrumentPatch field_B;
    static Sprite[] field_m;
    int field_q;
    int field_y;
    int field_C;
    int field_i;
    int field_j;
    int field_o;
    int field_w;
    MidiInstrumentEnvelope field_k;
    int field_G;
    static Sprite field_E;
    int field_r;
    int field_D;

    final static void writeEncryptedCredentialBlock(java.math.BigInteger param0, java.math.BigInteger param1, int param2, byte[] param3, int param4, byte param5, PacketBuffer param6) {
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
        var10 = TrackController.field_F ? 1 : 0;
        try {
          var7_int = ArchiveRequestConnection.roundUpToMultipleOfEight((byte) -39, param2);
          if (null == FullscreenAndProjectionSupport.field_b) {
            FullscreenAndProjectionSupport.field_b = new java.security.SecureRandom();
          }
          var13 = new int[4];
          var12 = var13;
          var8 = var12;
          var9 = 0;
          if (param5 < 43) {
            field_E = (Sprite) null;
          }
          while (4 > var9) {
            var8[var9] = FullscreenAndProjectionSupport.field_b.nextInt();
            var9++;
          }
          if (null == StripedProgressWidget.field_H ||
            !(StripedProgressWidget.field_H.payload.length >= var7_int)) {
            StripedProgressWidget.field_H = new PacketBuffer(var7_int);
          }
          StripedProgressWidget.field_H.position = 0;
          StripedProgressWidget.field_H.writeBytes(param2, 121, param4, param3);
          StripedProgressWidget.field_H.padZerosTo(-3869, var7_int);
          StripedProgressWidget.field_H.xteaEncrypt(29715, var13);
          if (UiWidget.field_w == null ||
            !(UiWidget.field_w.payload.length >= 100)) {
            UiWidget.field_w = new PacketBuffer(100);
          }
          UiWidget.field_w.position = 0;
          UiWidget.field_w.writeByte(10, (byte) -83);
          var11 = 0;
          var9Lifetime1 = var11;
          while (4 > var11) {
            UiWidget.field_w.writeInt(false, var13[var11]);
            var11++;
          }
          UiWidget.field_w.writeShort(param2, (byte) -120);
          UiWidget.field_w.rsaEncrypt(param1, param0, false);
          param6.writeBytes(UiWidget.field_w.position, 79, 0, UiWidget.field_w.payload);
          param6.writeBytes(StripedProgressWidget.field_H.position, 83, 0, StripedProgressWidget.field_H.payload);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_23_0 = var7;
          stackIn_23_1 = new StringBuilder().append("ha.A(");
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
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(')').toString());
        }
    }

    final void clearSampleReferences(int param0) {
        this.field_l = null;
        this.field_n = null;
        int var2 = -87 / ((-49 - param0) / 34);
        this.field_k = null;
        this.field_B = null;
    }

    final static EmailValidationResult validateEmailAddress(String param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String var3 = null;
        String var4 = null;
        EmailValidationResult var5 = null;
        BitmapFont var6 = null;
        EmailValidationResult stackIn_4_0 = null;
        EmailValidationResult stackIn_7_0 = null;
        EmailValidationResult stackIn_12_0 = null;
        EmailValidationResult stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != null &&
            param0.length() != 0) {
            var2_int = param0.indexOf('@');
            if (var2_int == -1) {
              stackIn_7_0 = PackedTrackCellDirection.field_j;
              return stackIn_7_0;
            }
            if (param1 > -106) {
              var6 = (BitmapFont) null;
              MidiVoice.configureOverlayFonts((BitmapFont) null, 98, -93, (BitmapFont) null);
            }
            var3 = param0.substring(0, var2_int);
            var4 = param0.substring(var2_int + 1);
            var5 = EmailAndRasterSupport.validateEmailLocalPart(0, var3);
            if (var5 == null) {
              stackIn_14_0 = SliderWidgetRenderer.validateEmailDomain(var4, 255);
              return stackIn_14_0;
            }
            stackIn_12_0 = var5;
            return stackIn_12_0;
          }
          stackIn_4_0 = CachedArchiveSource.field_f;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_17_0 = var2;
          stackIn_17_1 = new StringBuilder().append("ha.B(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        field_m = null;
        if (param0 != 4) {
          field_z = 126;
          field_x = null;
          field_E = null;
          return;
        }
        field_x = null;
        field_E = null;
    }

    final static void configureOverlayFonts(BitmapFont param0, int param1, int param2, BitmapFont param3) {
        try {
          FullscreenNoticeType.field_b = param0;
          CanvasInputAndProgressSupport.field_k = param3;
          EmailLoginCredentials.field_f = param2;
          OverlayAndSoundEffectState.setOverlayCenter(SoftwareRasterizer.field_k / param1, -120, SoftwareRasterizer.stride / 2);
          OverlayAndReflectionConfiguration.setOverlayRowGeometry(param3.field_H, param0.field_H + param0.field_u, param1 - 107, param0.field_H, param3.field_H + param3.field_u);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ha.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    MidiVoice() {
    }

    static {
        field_z = -1;
        field_E = new Sprite(270, 70);
    }
}
