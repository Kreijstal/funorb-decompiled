/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class RichTextLayout extends TextLayout {
    private int field_n;
    private int field_j;
    static String field_k;
    private int field_h;
    private boolean field_o;
    static int field_p;
    private BitmapFont field_q;
    private int field_t;
    private int field_r;
    static MissionMusicFader field_s;
    static int field_i;
    static ResourceArchive field_m;
    private String field_l;

    final void layoutWrappedText(int param0, int param1, int param2, int param3, BitmapFont param4, String param5, int param6, int param7) {
        TextLineMetrics stackIn_33_0;
        TextLineMetrics stackIn_33_1;
        int stackIn_33_2;
        int stackIn_33_3;
        TextLineMetrics stackIn_34_0 = null;
        TextLineMetrics stackIn_34_1 = null;
        int stackIn_34_4 = 0;
        int stackIn_38_0 = 0;
        RuntimeException stackIn_43_0 = null;
        StringBuilder stackIn_43_1 = null;
        String stackIn_44_2 = null;
        StringBuilder stackIn_46_1 = null;
        String stackIn_47_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        String var13 = null;
        TextLineMetrics var14 = null;
        int var15 = 0;
        String[] var16 = null;
        String[] var17 = null;
        int var12Lifetime1;
        var15 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param7 == 0) {
            param7 = param4.field_u;
          }
          if (param5 == null) {
            this.field_d = null;
            return;
          }
          if (param4 == this.field_q &&
            !this.field_o &&
            param6 == this.field_j &&
            this.field_h == param3 &&
            this.field_r == param7 &&
            param1 == this.field_t &&
            this.field_n == param2 &&
            this.field_l != null &&
            this.field_l.equals(param5)) {
            return;
          }
          this.field_t = param1;
          this.field_h = param3;
          this.field_o = false;
          this.field_q = param4;
          this.field_r = param7;
          this.field_n = param2;
          this.field_j = param6;
          this.field_l = param5;
          var16 = new String[param4.lineCount(param5, param2) + 1];
          var17 = var16;
          var10 = Math.max(1, param4.wrapText(param5, new int[]{param2}, var17));
          if (this.field_h == 3 &&
            var10 == 1) {
            this.field_h = 1;
          }
          this.field_d = new TextLineMetrics[var10];
          if (param0 != this.field_h) {
            if (this.field_h != 1) {
              if (2 == this.field_h) {
                var11 = -(var10 * this.field_r) + (-param4.field_F + this.field_t);
              } else {
                var12 = (-(this.field_r * var10) + this.field_t) / (1 + var10);
                if (var12 < 0) {
                  var12 = 0;
                }
                var11 = param4.field_y + var12;
                this.field_r = this.field_r + var12;
              }
            } else {
              var11 = (this.field_t - var10 * this.field_r >> 1) + param4.field_y;
            }
          } else {
            var11 = param4.field_y;
          }
          for (var12Lifetime1 = 0; var10 > var12Lifetime1; var12Lifetime1++) {
            var13 = var16[var12Lifetime1];
            stackIn_33_0 = null;
            stackIn_33_1 = null;
            stackIn_33_2 = -param4.field_y + var11;
            stackIn_33_3 = param4.field_F + var11;
            if (var13 != null) {
              stackIn_34_0 = null;
              stackIn_34_1 = null;
              stackIn_34_4 = var13.length();
            } else {
              stackIn_34_0 = null;
              stackIn_34_1 = null;
              stackIn_34_4 = 0;
            }
            var14 = new TextLineMetrics(stackIn_33_2, stackIn_33_3, stackIn_34_4);
            var14.field_b[0] = 0;
            if (var13 != null) {
              var14.field_b[var13.length()] = param4.stringWidth(var13);
              if (param6 != 3) {
                stackIn_38_0 = 0;
              } else {
                stackIn_38_0 = this.computeJustificationStep(param4.stringWidth(var13), param2, 41, var13);
              }
              AgeValidator.computeJustifiedCaretPositions(stackIn_38_0, (byte) 98, param4, var13, var14);
            }
            this.field_d[var12Lifetime1] = var14;
            var11 = var11 + param7;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_43_0 = var9;
          stackIn_43_1 = new StringBuilder().append("mb.P(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          stackIn_46_1 = ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(',');
          if (param5 == null) {
            stackIn_47_2 = "null";
          } else {
            stackIn_47_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_46_1).append(stackIn_47_2).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    private final TextLineMetrics initializeSingleLineMetrics(byte param0, String param1, BitmapFont param2, int param3) {
        TextLineMetrics var5 = null;
        RuntimeException var5_ref = null;
        TextLineMetrics var6 = null;
        TextLineMetrics stackIn_2_0 = null;
        TextLineMetrics stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 53) {
            stackIn_2_0 = (TextLineMetrics) null;
            return stackIn_2_0;
          }
          var6 = new TextLineMetrics(param3 - param2.field_y, param3 + param2.field_F, param1.length());
          var5 = var6;
          this.field_d = new TextLineMetrics[]{var6};
          stackIn_4_0 = var5;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_7_0 = var5_ref;
          stackIn_7_1 = new StringBuilder().append("mb.O(").append(param0).append(',');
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
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void readIntegerRecordResponse(byte param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        PendingScoreLookup var4 = null;
        int var4_int = 0;
        int var5 = 0;
        PendingIntegerRecordUpdate var5_ref_ne = null;
        int[] var6 = null;
        int var8 = 0;
        CipherPacketBuffer var10 = null;
        int[] var11 = null;
        int[] var12 = null;
        var8 = HostileSpawn.field_I ? 1 : 0;
        try {
          var10 = AsyncUrlDownload.field_g;
          var2 = var10.readUnsignedByte(32270);
          var3 = var10.readUnsignedByte(32270);
          if (param0 != 65) {
            RichTextLayout.clearRichTextLayoutStatics(-95);
          }
          if (var2 == 0) {
            var4 = (PendingScoreLookup) (ThemedButtonRenderer.field_B.beginForward(-76));
            if (var4 == null) {
              MenuWidget.closeGameConnection((byte) 122);
              return;
            }
            var5 = -var10.field_i + PendingScoreSubmission.field_q;
            var12 = var4.field_h;
            var11 = var12;
            var6 = var11;
            if (var5 > var12.length << 2) {
              var5 = var12.length << 2;
            }
            for (var7 = 0; var5 > var7; var7++) {
              var6[var7 >> 2] = var6[var7 >> 2] + (var10.readUnsignedByte(32270) << (PcmOutputWorker.bitwiseAnd(var7, 3) << 8));
            }
            var4.field_j = true;
            var4.unlink(param0 - 170);
            return;
          }
          if (1 != var2) {
            PendingHighscoreLookup.reportClientError((byte) -116, "LR1: " + GamePacketDiagnostics.formatGamePacketDiagnostics((byte) -126), (Throwable) null);
            MenuWidget.closeGameConnection((byte) 93);
            return;
          }
          var4_int = var10.readSignedSmart(param0 - 1);
          var5_ref_ne = (PendingIntegerRecordUpdate) (AccountNameAvailabilityValidator.field_v.beginForward(-106));
          while (var5_ref_ne != null) {
            if (var3 != var5_ref_ne.field_i ||
              var4_int != var5_ref_ne.field_m) {
              var5_ref_ne = (PendingIntegerRecordUpdate) (AccountNameAvailabilityValidator.field_v.nextForward(12684));
              continue;
            }
            break;
          }
          if (var5_ref_ne == null) {
            MenuWidget.closeGameConnection((byte) 76);
            return;
          }
          var5_ref_ne.unlink(param0 + 61);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "mb.N(" + param0 + ')');
        }
    }

    final void layoutSingleLineLeftAligned(int param0, int param1, String param2, BitmapFont param3, byte param4) {
        TextLineMetrics var8 = null;
        TextLineMetrics var9 = null;
        if (param2 == null) {
          this.field_d = null;
          return;
        }
        if (this.field_q == param3 &&
          this.field_o &&
          0 == this.field_j &&
          this.field_l != null &&
          this.field_l.equals(param2)) {
          return;
        }
        try {
          this.field_l = param2;
          this.field_o = true;
          this.field_q = param3;
          this.field_j = 0;
          var8 = this.initializeSingleLineMetrics((byte) 53, param2, param3, param0);
          var9 = var8;
          if (param4 != -2) {
            String var7 = (String) null;
            this.layoutSingleLineRightAligned((BitmapFont) null, 45, -44, -47, (String) null);
          }
          var8.field_b[0] = param1;
          var9.field_b[param2.length()] = param3.stringWidth(param2) + param1;
          AgeValidator.computeJustifiedCaretPositions(0, (byte) -69, param3, param2, var9);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "mb.L(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    final void layoutSingleLineRightAligned(BitmapFont param0, int param1, int param2, int param3, String param4) {
        TextLineMetrics var8 = null;
        TextLineMetrics var9 = null;
        if (param4 == null) {
          this.field_d = null;
          return;
        }
        if (this.field_q == param0 &&
          this.field_o &&
          this.field_j == 2 &&
          this.field_l != null &&
          this.field_l.equals(param4)) {
          return;
        }
        this.field_q = param0;
        this.field_o = true;
        this.field_j = 2;
        this.field_l = param4;
        if (param2 != -1002333144) {
          return;
        }
        try {
          var8 = this.initializeSingleLineMetrics((byte) 53, param4, param0, param1);
          var9 = var8;
          var9.field_b[0] = -param0.stringWidth(param4) + param3;
          var9.field_b[param4.length()] = param3;
          AgeValidator.computeJustifiedCaretPositions(0, (byte) 65, param0, param4, var9);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "mb.K(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final static void flushOutgoingGamePackets(int param0, int param1) {
        try {
          IOException iOException = null;
          Throwable decompiledCaughtException = null;
          if (param1 != -22370) {
            RichTextLayout.findQuickChatParameterTypeById(-64, 48);
          }
          if (null != UiWidget.field_t && (0 > param0 ||
            MouseInput.field_d == HuffmanDecoder.field_a)) {
            if (AccountRequestIdentifier.field_b.field_i == 0 &&
              10000L + GamePacketDiagnostics.field_h < CorrectedClientClock.correctedCurrentTimeMillis((byte) 80)) {
              AccountRequestIdentifier.field_b.writeCipheredByte(param1 + 41689, param0);
            }
            if (AccountRequestIdentifier.field_b.field_i > 0) {
              try {
                UiWidget.field_t.queueWrite(AccountRequestIdentifier.field_b.field_i, AccountRequestIdentifier.field_b.field_n, (byte) 112, 0);
                GamePacketDiagnostics.field_h = CorrectedClientClock.correctedCurrentTimeMillis((byte) 80);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
                MenuWidget.closeGameConnection((byte) 81);
              }
              AccountRequestIdentifier.field_b.field_i = 0;
            }
            return;
          }
          AccountRequestIdentifier.field_b.field_i = 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static QuickChatParameterType findQuickChatParameterTypeById(int param0, int param1) {
        int var3 = 0;
        QuickChatParameterType[] var2;
        int var4;
        QuickChatParameterType[] var5;
        var4 = HostileSpawn.field_I ? 1 : 0;
        var5 = StartupProgressAndMeshMaterials.listQuickChatParameterTypes(-17);
        var2 = var5;
        if (param0 != -22094) {
          return (QuickChatParameterType) null;
        }
        for (var3 = 0; var5.length > var3; var3++) {
          if (param1 == var5[var3].field_c) {
            return var5[var3];
          }
        }
        return null;
    }

    public static void clearRichTextLayoutStatics(int param0) {
        if (param0 > 105) {
          field_m = null;
          field_k = null;
          field_s = null;
          return;
        }
        RichTextLayout.flushOutgoingGamePackets(78, 82);
        field_m = null;
        field_k = null;
        field_s = null;
    }

    final void layoutSingleLineCentered(int param0, String param1, int param2, int param3, BitmapFont param4) {
        TextLineMetrics var8 = null;
        int var7 = 0;
        if (param1 == null) {
          this.field_d = null;
          return;
        }
        if (param4 == this.field_q &&
          this.field_o &&
          this.field_j == 1 &&
          null != this.field_l &&
          this.field_l.equals(param1)) {
          return;
        }
        try {
          this.field_o = true;
          if (param3 != 28916) {
            this.field_l = (String) null;
          }
          this.field_q = param4;
          this.field_j = 1;
          var8 = this.initializeSingleLineMetrics((byte) 53, param1, param4, param0);
          var7 = param4.stringWidth(param1);
          var8.field_b[0] = -(var7 >> 1) + param2;
          var8.field_b[param1.length()] = param2 + (var7 >> 1);
          AgeValidator.computeJustifiedCaretPositions(0, (byte) -54, param4, param1, var8);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "mb.M(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    public RichTextLayout() {
    }

    static {
        field_k = "Weapons";
        field_i = 0;
    }
}
