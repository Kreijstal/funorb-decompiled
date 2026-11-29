/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ProgressDialog extends ResizableModalDialog {
    private boolean field_nb;
    private String field_mb;
    static String field_hb;
    private boolean field_jb;
    private String field_ib;
    static int[] field_lb;
    private StripedProgressWidget field_kb;

    public static void clearChatCountsAndSharedText(byte param0) {
        field_lb = null;
        if (param0 >= -64) {
          ProgressDialog.createAccountSuccessResultWithIntGuard(-108, true);
          field_hb = null;
          return;
        }
        field_hb = null;
    }

    ProgressDialog(ModalDialogHost param0, String param1) {
        super(param0, 300, 120);
        int var3_int = 0;
        try {
          this.field_ib = param1;
          if (this.field_ib != null) {
            var3_int = WhirlpoolHasher.field_k.textHeight(this.field_ib, 260, WhirlpoolHasher.field_k.field_C);
            this.setCenteredSize(-68, var3_int + 150, 300);
          }
          this.field_kb = new StripedProgressWidget(13, 50, 274, 30, 15, 2113632, 4210752);
          this.field_kb.field_N = true;
          this.field_jb = false;
          this.field_nb = false;
          this.addChild(this.field_kb, 10);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "jj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static AccountServiceResult createAccountSuccessResult(byte param0, boolean param1) {
        int var2 = -100 / ((param0 - 80) / 42);
        AccountServiceResult var3 = new AccountServiceResult(true);
        var3.field_i = param1 ? true : false;
        return var3;
    }

    final void setProgress(int param0, boolean param1, float param2, String param3) {
        RuntimeException var5 = null;
        boolean stackIn_4_0 = false;
        int stackIn_5_1 = 0;
        boolean stackIn_10_1 = false;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 >= -57) {
            field_lb = (int[]) null;
          }
          stackIn_4_0 = this.field_nb;
          if (param1) {
            stackIn_5_1 = 0;
          } else {
            stackIn_5_1 = 1;
          }
          if ((stackIn_4_0 ? 1 : 0) != stackIn_5_1) {
            this.field_kb.field_R = (int)(65536.0f * (param2 / 100.0f));
            this.field_mb = param3;
            return;
          }
          stackIn_10_1 = (param1);
          this.field_nb = stackIn_10_1;
          if (this.field_nb) {
            this.field_kb.setColours(8405024, false, 4210752);
            this.field_kb.field_N = true;
          } else {
            this.field_kb.setColours(2113632, false, 4210752);
            if (this.field_jb) {
              this.field_kb.field_N = false;
            }
          }
          this.field_kb.field_R = (int)(65536.0f * (param2 / 100.0f));
          this.field_mb = param3;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("jj.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final static boolean pollIncomingBytes(int param0, byte param1) {
        try {
          int var2 = 0;
          int var3_int = 0;
          IOException var3 = null;
          Throwable decompiledCaughtException = null;
          if (QuickChatParameterType.field_c.position >= param0) {
            return true;
          }
          if (null == ParticleCloud.field_G) {
            return false;
          }
          var2 = -103 % ((param1 + 39) / 37);
          try {
            var3_int = ParticleCloud.field_G.availableBytes((byte) -79);
            if (0 >= var3_int) {
              if (0 > var3_int) {
                ProjectedBeam.closeAccountConnection(125);
                return false;
              }
              if (LabeledWidgetContainer.getAccountRequestElapsedMillis(118) <= 30000L) {
                return false;
              }
              ProjectedBeam.closeAccountConnection(125);
              return false;
            }
            if (-QuickChatParameterType.field_c.position + param0 < var3_int) {
              var3_int = param0 - QuickChatParameterType.field_c.position;
            }
            ParticleCloud.field_G.readFully(QuickChatParameterType.field_c.payload, -77, var3_int, QuickChatParameterType.field_c.position);
            SoundCache.field_b = ClientTimeAndListSupport.correctedCurrentTimeMillis(-3);
            QuickChatParameterType.field_c.position = QuickChatParameterType.field_c.position + var3_int;
            if (param0 > QuickChatParameterType.field_c.position) {
              return false;
            }
            QuickChatParameterType.field_c.position = 0;
            return true;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (IOException) (Object) decompiledCaughtException;
            ProjectedBeam.closeAccountConnection(111);
            return false;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void drawDialogBackground(int param0, byte param1, int param2) {
        super.drawDialogBackground(param0, (byte) -112, param2);
        WhirlpoolHasher.field_k.drawCentred(this.field_mb, param0 + (this.field_F >> 1), param2 + 103, 16777215, -1);
        if (param1 < -58) {
          if (this.field_ib != null) {
            SoftwareRasterizer.drawHorizontalLine(20 + param0, param2 + 120 - 7, 260, 8421504);
            WhirlpoolHasher.field_k.drawParagraph(this.field_ib, param0 + 20, param2 + 128, 260, 100, 16777215, -1, 1, 0, WhirlpoolHasher.field_k.field_C);
          }
          return;
        }
        this.field_ib = (String) null;
        if (this.field_ib != null) {
          SoftwareRasterizer.drawHorizontalLine(20 + param0, param2 + 120 - 7, 260, 8421504);
          WhirlpoolHasher.field_k.drawParagraph(this.field_ib, param0 + 20, param2 + 128, 260, 100, 16777215, -1, 1, 0, WhirlpoolHasher.field_k.field_C);
        }
    }

    final void freezeNormalProgressAnimation(byte param0) {
        int var2 = -38 % ((67 - param0) / 57);
        this.field_kb.field_N = false;
        this.field_jb = true;
    }

    static {
        field_hb = "Passwords must be between 5 and 20 letters and numbers";
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static AccountServiceResult createAccountSuccessResultWithIntGuard(int param0, boolean param1) {
        int var2 = -100 / ((param0 - 80) / 42);
        AccountServiceResult var3 = new AccountServiceResult(true);
        var3.field_i = param1 ? true : false;
        return var3;
    }
}
