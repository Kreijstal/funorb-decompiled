/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HyperlinkRendererAndOfferParameters implements WidgetRenderer {
    private BitmapFont field_b;
    private int field_d;
    static long field_a;
    private int field_c;

    public final void paintWidget(int param0, boolean param1, int param2, int param3, UiWidget param4) {
        int stackIn_6_0 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        var12 = StarCannon.field_A;
        try {
          var7 = -40 / ((2 - param2) / 54);
          if (!param4.field_h &&
            !param4.isFocused(true)) {
            stackIn_6_0 = 2188450;
          } else {
            stackIn_6_0 = 3249872;
          }
          var6_int = stackIn_6_0;
          this.field_b.drawParagraph("<u=" + Integer.toString(var6_int, 16) + ">" + param4.field_k + "</u>", param0 + param4.field_s, param4.field_j + param3, param4.field_i, param4.field_f, var6_int, -1, this.field_d, this.field_c, this.field_b.field_p + this.field_b.field_q);
          if (param4.isFocused(true)) {
            var8 = this.field_b.stringWidth(param4.field_k);
            var9 = this.field_b.field_q + this.field_b.field_p;
            var10 = param0 + param4.field_s;
            var11 = param3 + param4.field_j;
            if (this.field_d != 2) {
              if (this.field_d == 1) {
                var10 = var10 + (-var8 + param4.field_i >> 1);
              }
            } else {
              var10 = var10 + (-var8 + param4.field_i);
            }
            if (this.field_c != 2) {
              if (this.field_c == 1) {
                var11 = var11 + (param4.field_f - var9 >> 1);
              }
            } else {
              var11 = var11 + (-var9 + param4.field_f);
            }
            RasterAndIndexedSpriteHelpers.drawClippedDottedRectangle(var8 + 4, var9, -140110815, 2 + var11, var10 - 2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_21_0 = var6;
          stackIn_21_1 = new StringBuilder().append("wa.L(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final static int[] createScratchWords(byte param0) {
        if (param0 >= -74) {
          return (int[]) null;
        }
        return new int[8];
    }

    final static void drawAccountDialogLayers(boolean param0, boolean param1) {
        if (!param0) {
          return;
        }
        ArchiveProvider.field_b.drawAllLayers(0, (byte) -98, 0);
    }

    final static void readMembershipOfferParameters(int param0, int param1, int param2, int param3, String[] param4, java.applet.Applet param5) {
        int var8 = 0;
        int var6_int = 0;
        String var7 = null;
        int var9 = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var9 = StarCannon.field_A;
        try {
          CachedArchiveSource.field_q = param5.getParameter("overxgames");
          var6_int = -29 / ((param1 + 30) / 42);
          if (CachedArchiveSource.field_q == null) {
            CachedArchiveSource.field_q = "0";
          }
          ClientException.field_c = param5.getParameter("overxachievements");
          if (ClientException.field_c == null) {
            ClientException.field_c = "0";
          }
          var7 = param5.getParameter("currency");
          if (var7 == null) {
            DialogFrameAndLogoTiming.field_c = 2;
          } else {
            if (IntrusiveDequeIterator.isDecimalInteger(6, (CharSequence) ((Object) var7))) {
              DialogFrameAndLogoTiming.field_c = AccountFeedbackMessages.parseSignedDecimalInt((CharSequence) ((Object) var7), 10);
            } else {
              DialogFrameAndLogoTiming.field_c = 2;
            }
          }
          DisplayMode.field_l = param3;
          ByteArrayPoolSupport.field_c = param2;
          TextLineMetrics.field_i = param0;
          ValidationStatusWidget.field_I = new Sprite[param4.length];
          for (var8 = 0; param4.length > var8; var8++) {
            ValidationStatusWidget.field_I[var8] = new Sprite(317, 34);
          }
          ReflectionCheckRequest.field_t = param4;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_19_0 = var6;
          stackIn_19_1 = new StringBuilder().append("wa.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',');
          if (param5 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final static void handleIntRecordReply(byte param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        AccountIdentifierAndBytePoolState var4_ref_we = null;
        FullscreenCountdownAndTooltipState var5 = null;
        int var5_int = 0;
        int[] var6 = null;
        int var8 = 0;
        BitPacketBuffer var9 = null;
        int[] var10 = null;
        int[] var11 = null;
        var8 = StarCannon.field_A;
        try {
          boolean decompiledFrameRemainder0 = true;
          var9 = RichTextLayout.field_p;
          var2 = var9.readUnsignedByte(7909);
          var3 = var9.readUnsignedByte(7909);
          if (var2 == 0) {
            var4_ref_we = (AccountIdentifierAndBytePoolState) (LoginIdentifier.field_h.beginForward(param0 - 3804));
            if (var4_ref_we == null) {
              SignupAndLowGraphicsResources.closeGameSocket((byte) 27);
              return;
            }
            var5_int = -var9.position + SpriteBackedWidgetStyle.field_g;
            var11 = var4_ref_we.field_j;
            var10 = var11;
            var6 = var10;
            if (var11.length << 2 < var5_int) {
              var5_int = var11.length << 2;
            }
            for (var7 = 0; var5_int > var7; var7++) {
              var6[var7 >> 2] = var6[var7 >> 2] + (var9.readUnsignedByte(7909) << (StatefulWidgetTheme.bitwiseAnd(var7, 3) << 8));
            }
            var4_ref_we.unlink(4);
          } else {
            if (var2 == 1) {
              var4 = var9.readSignedSmart((byte) 43);
              var5 = (FullscreenCountdownAndTooltipState) (MatchingFieldValidator.field_k.beginForward(param0 ^ 3876));
              while (var5 != null) {
                if (var5.field_k != var3 ||
                  var5.field_f != var4) {
                  var5 = (FullscreenCountdownAndTooltipState) (MatchingFieldValidator.field_k.nextForward(-16913));
                  continue;
                }
                break;
              }
              if (var5 == null) {
                SignupAndLowGraphicsResources.closeGameSocket((byte) 27);
                return;
              }
              var5.unlink(4);
              decompiledFrameRemainder0 = false;
            }
            else {
              ClientErrorReportingAndSignupText.reportClientError((Throwable) null, "LR1: " + SocketConnector.formatIncomingPacketDiagnostic(59), (byte) 85);
              SignupAndLowGraphicsResources.closeGameSocket((byte) 27);
            }
          }
          if (param0 == -101) {
            return;
          }
          field_a = 71L;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "wa.D(" + param0 + ')');
        }
    }

    public HyperlinkRendererAndOfferParameters() {
        this.field_c = 1;
        this.field_d = 1;
        this.field_b = LogoMeshAndSoftwareDrawing.field_c;
    }

    HyperlinkRendererAndOfferParameters(BitmapFont param0, int param1, int param2) {
        try {
          this.field_b = param0;
          this.field_d = param1;
          this.field_c = param2;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "wa.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
    }
}
