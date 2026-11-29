/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProgressDialog extends ResizableModalDialog {
    private boolean field_X;
    private String field_S;
    private boolean field_Z;
    private StripedProgressWidget field_Y;
    private String field_U;
    static String field_W;
    static int[] field_V;
    static String field_T;

    final void freezeNormalProgressAnimation(byte param0) {
        this.field_Z = true;
        int var2 = -94 % ((17 - param0) / 46);
        this.field_Y.field_B = false;
    }

    ProgressDialog(ModalDialogHost param0, String param1) {
        super(param0, 300, 120);
        int var3_int = 0;
        try {
          this.field_S = param1;
          if (null != this.field_S) {
            var3_int = RegistrationTextAndFrameState.field_g.textHeight(this.field_S, 260, RegistrationTextAndFrameState.field_g.field_F);
            this.setCenteredSize(300, -2038584927, 150 + var3_int);
          }
          this.field_Y = new StripedProgressWidget(13, 50, 274, 30, 15, 2113632, 4210752);
          this.field_Z = false;
          this.field_X = false;
          this.field_Y.field_B = true;
          this.addChild(this.field_Y, 5411);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "lb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean refreshProgressDialogTimeout(byte param0) {
        if (param0 != -94) {
          field_W = (String) null;
        }
        MouseAndDialogRasterState.field_f = true;
        RichTextWidget.field_I = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1) + 15000L;
        return LevelIntroAndArchiveRecord.field_i == 11 ? true : false;
    }

    public static void discardDeclaredStaticReferences(int param0) {
        field_T = null;
        field_W = null;
        if (param0 <= 118) {
          return;
        }
        field_V = null;
    }

    final static boolean isAppletStartupMarkerSet(java.applet.Applet param0, int param1) {
        try {
          int var5 = 0;
          String var2 = null;
          String var3 = null;
          String[] var4 = null;
          int var6 = 0;
          int var7 = 0;
          boolean stackIn_20_0 = false;
          RuntimeException stackIn_23_0 = null;
          StringBuilder stackIn_23_1 = null;
          String stackIn_24_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2_ref = null;
          RuntimeException var2_ref2 = null;
          var7 = SolKnight.field_L ? 1 : 0;
          try {
            if (SoundCache.field_g) {
              return true;
            }
            if (param1 != 6669) {
              ProgressDialog.discardDeclaredStaticReferences(14);
            }
            try {
              var2 = "tuhstatbut";
              var3 = (String) (JavaScriptBridge.callWithoutArguments(param0, "getcookies", (byte) 94));
              var4 = LoginOptionsAndTextSupport.splitByDelimiterWithIntDelimiter(var3, 59, true);
              for (var5 = 0; var5 < var4.length; var5++) {
                var6 = var4[var5].indexOf('=');
                if (0 <= var6 &&
                  var4[var5].substring(0, var6).trim().equals(var2)) {
                  return true;
                }
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = decompiledCaughtException;
            }
            stackIn_20_0 = (param0.getParameter("tuhstatbut") != null);
            return stackIn_20_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_23_0 = var2_ref2;
            stackIn_23_1 = new StringBuilder().append("lb.I(");
            if (param0 == null) {
              stackIn_24_2 = "null";
            } else {
              stackIn_24_2 = "{...}";
            }
            throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static Sprite copySpriteWithAdjustedBounds(int param0, Sprite param1, int param2, int param3, int param4, int param5) {
        Sprite var6 = null;
        RuntimeException var6_ref = null;
        Sprite stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6 = new Sprite(0, param4);
          var6.field_t = param1.field_t;
          var6.field_p = param1.field_p;
          var6.field_r = param1.field_r - (-param5 - param0);
          var6.field_n = param5 + param1.field_n;
          var6.field_q = param3 + param1.field_q + param2;
          var6.field_v = param1.field_v;
          var6.field_s = param1.field_s + param2;
          stackIn_1_0 = var6;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_4_0 = var6_ref;
          stackIn_4_1 = new StringBuilder().append("lb.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void drawDialogBackground(int param0, byte param1, int param2) {
        int var4 = 90 / ((param1 + 55) / 39);
        super.drawDialogBackground(param0, (byte) 52, param2);
        RegistrationTextAndFrameState.field_g.drawCentred(this.field_U, (this.field_t >> 1) + param0, param2 + 103, 16777215, -1);
        if (this.field_S != null) {
          SoftwareRasterizer.drawHorizontalLine(param0 + 20, -7 + (120 + param2), 260, 8421504);
          RegistrationTextAndFrameState.field_g.drawParagraph(this.field_S, param0 + 20, 120 + (param2 + 8), 260, 100, 16777215, -1, 1, 0, RegistrationTextAndFrameState.field_g.field_F);
        }
    }

    final void setProgress(String param0, boolean param1, float param2, int param3) {
        int stackIn_3_0 = 0;
        boolean stackIn_8_1 = false;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          stackIn_3_0 = (param1) ? 0 : 1;
          if (stackIn_3_0 == (this.field_X ? 1 : 0)) {
            stackIn_8_1 = (param1);
            this.field_X = stackIn_8_1;
            if (this.field_X) {
              this.field_Y.setColours((byte) 69, 4210752, 8405024);
              this.field_Y.field_B = true;
            } else {
              this.field_Y.setColours((byte) -127, 4210752, 2113632);
              if (this.field_Z) {
                this.field_Y.field_B = false;
              }
            }
          }
          this.field_U = param0;
          this.field_Y.field_R = (int)(param2 / 100.0f * 65536.0f);
          if (param3 <= 124) {
            this.field_Y = (StripedProgressWidget) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("lb.OA(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_T = "Resume Game";
        field_V = new int[128];
    }
}
