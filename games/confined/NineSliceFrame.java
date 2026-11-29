/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NineSliceFrame {
    private RgbSprite[] field_c;
    static AccountServiceResult field_d;
    static String field_b;
    static GameMenuDialog field_e;
    static PcmSample field_a;

    final void drawFrame(int param0, int param1, byte param2, int param3, int param4) {
        NineSliceAndAchievementSupport.drawNineSliceFrame(param3, this.field_c, (byte) -38, param1, param4, param0);
        if (param2 != 103) {
          this.drawFrame(40, -110, (byte) -1, -54, 112);
        }
    }

    NineSliceFrame(RgbSprite[] param0) {
        try {
          this.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ji.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void handleIntegerRequestResponse(byte param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        IntArrayReadRequest var4_ref_ca = null;
        int var4 = 0;
        int var5 = 0;
        IntRecordWriteRequest var5_ref_om = null;
        int[] var6 = null;
        int var8 = 0;
        CipherPacketBuffer var10 = null;
        int[] var11 = null;
        int[] var12 = null;
        int var4Lifetime1;
        var8 = Confined.field_J ? 1 : 0;
        try {
          boolean decompiledFrameRemainder0 = true;
          var10 = QuickChatParameterType.field_c;
          var2 = var10.readUnsignedByte(32);
          var3 = var10.readUnsignedByte(32);
          if (var2 == 0) {
            var4_ref_ca = (IntArrayReadRequest) (ByteArrayPoolSupport.field_b.beginForward(-117));
            if (var4_ref_ca == null) {
              ProjectedBeam.closeAccountConnection(107);
              return;
            }
            var5 = EncodedNameLoginCredentials.field_i - var10.position;
            var12 = var4_ref_ca.field_p;
            var11 = var12;
            var6 = var11;
            if (var5 > var12.length << 2) {
              var5 = var12.length << 2;
            }
            for (var7 = 0; var7 < var5; var7++) {
              var6[var7 >> 2] = var6[var7 >> 2] + (var10.readUnsignedByte(32) << EmailValidationError.bitwiseAnd(768, var7 << 8));
            }
            var4_ref_ca.unlink(true);
          } else {
            if (var2 == 1) {
              var4 = var10.readSignedSmart(1647);
              var5_ref_om = (IntRecordWriteRequest) (GameEffectAndFrameSupport.field_f.beginForward(-116));
              while (var5_ref_om != null) {
                if (~var3 != ~var5_ref_om.field_n ||
                  var4 != var5_ref_om.field_v) {
                  var5_ref_om = (IntRecordWriteRequest) (GameEffectAndFrameSupport.field_f.nextForward(2123));
                  continue;
                }
                break;
              }
              if (var5_ref_om != null) {
                var5_ref_om.unlink(true);
                decompiledFrameRemainder0 = false;
              }
              else {
                ProjectedBeam.closeAccountConnection(101);
                return;
              }
            }
            if (decompiledFrameRemainder0) {
              ShockwaveBlast.reportClientError("LR1: " + AccountDiagnosticsAndInterfaceResources.formatIncomingPacketDiagnostics(10), true, (Throwable) null);
              ProjectedBeam.closeAccountConnection(121);
            }
          }
          var4Lifetime1 = 68 % ((-55 - param0) / 52);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var1), "ji.C(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_a = null;
        if (param0 <= 51) {
          field_a = (PcmSample) null;
        }
        field_e = null;
        field_b = null;
    }

    static {
        field_b = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!#$%&'*+-/=?^_{}~";
    }
}
