/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LabeledWidgetContainer extends SingleChildWidgetContainer {
    static String field_C;
    private BitmapFont field_E;
    private int field_A;
    static long field_H;
    private String field_J;
    private boolean field_I;
    private int field_K;
    static DiskCacheWorker field_F;
    static volatile int field_B;
    private int field_G;

    public static void clearStaticReferences(byte param0) {
        if (param0 < 118) {
          field_C = (String) null;
          field_C = null;
          field_F = null;
          return;
        }
        field_C = null;
        field_F = null;
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        int stackIn_7_0 = 0;
        BitmapFont stackIn_9_0;
        String stackIn_9_1;
        int stackIn_9_2;
        int stackIn_9_3;
        int stackIn_9_4;
        int stackIn_9_5;
        int stackIn_9_6;
        int stackIn_9_7;
        int stackIn_10_8 = 0;
        int stackIn_17_0 = 0;
        BitmapFont stackIn_19_0;
        String stackIn_19_1;
        int stackIn_19_2;
        int stackIn_19_3;
        int stackIn_19_4;
        int stackIn_19_5;
        int stackIn_19_6;
        int stackIn_19_7;
        int stackIn_20_8 = 0;
        int var5;
        int var6;
        int var7;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        if (param2 > 33) {
          var5 = param3 + this.field_r;
          var6 = param1 + this.field_i;
          super.drawWidget(param0, param1, 64, param3);
          if (param0 != 0) {
            return;
          }
          if (!this.field_I) {
            stackIn_17_0 = 0;
          } else {
            stackIn_17_0 = this.field_k + (-this.field_G - this.field_K * 2);
          }
          var7 = stackIn_17_0;
          stackIn_19_0 = this.field_E;
          stackIn_19_1 = this.field_J;
          stackIn_19_2 = var5 + (var7 + this.field_K);
          stackIn_19_3 = var6 + this.field_K;
          stackIn_19_4 = -this.field_K + this.field_G;
          stackIn_19_5 = this.field_m - this.field_K * 2;
          stackIn_19_6 = this.field_A;
          stackIn_19_7 = -1;
          stackIn_20_8 = (!this.field_I) ? 2 : 0;
          ((BitmapFont) (Object) stackIn_19_0).drawParagraph(stackIn_19_1, stackIn_19_2, stackIn_19_3, stackIn_19_4, stackIn_19_5, stackIn_19_6, stackIn_19_7, stackIn_20_8, 1, this.field_E.field_s);
          return;
        }
        this.field_K = 125;
        var5Lifetime1 = param3 + this.field_r;
        var6Lifetime1 = param1 + this.field_i;
        super.drawWidget(param0, param1, 64, param3);
        if (param0 != 0) {
          return;
        }
        if (!this.field_I) {
          stackIn_7_0 = 0;
        } else {
          stackIn_7_0 = this.field_k + (-this.field_G - this.field_K * 2);
        }
        var7Lifetime1 = stackIn_7_0;
        stackIn_9_0 = this.field_E;
        stackIn_9_1 = this.field_J;
        stackIn_9_2 = var5Lifetime1 + (var7Lifetime1 + this.field_K);
        stackIn_9_3 = var6Lifetime1 + this.field_K;
        stackIn_9_4 = -this.field_K + this.field_G;
        stackIn_9_5 = this.field_m - this.field_K * 2;
        stackIn_9_6 = this.field_A;
        stackIn_9_7 = -1;
        stackIn_10_8 = (!this.field_I) ? 2 : 0;
        ((BitmapFont) (Object) stackIn_9_0).drawParagraph(stackIn_9_1, stackIn_9_2, stackIn_9_3, stackIn_9_4, stackIn_9_5, stackIn_9_6, stackIn_9_7, stackIn_10_8, 1, this.field_E.field_s);
    }

    LabeledWidgetContainer(int param0, int param1, int param2, int param3, UiWidget param4, boolean param5, int param6, int param7, BitmapFont param8, int param9, String param10) {
        super(param0, param1, param2, param3, (WidgetRenderer) null, (WidgetEventListener) null);
        boolean stackIn_4_1 = false;
        int stackIn_10_0 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var12_int = 0;
        RuntimeException var12 = null;
        int var13 = 0;
        int var14 = 0;
        try {
          this.field_K = param7;
          stackIn_4_1 = (param5);
          this.field_I = stackIn_4_1;
          this.field_G = param6;
          this.field_x = param4;
          this.field_E = param8;
          this.field_A = param9;
          this.field_J = param10;
          var12_int = this.field_G - this.field_K;
          var13 = this.field_E.textHeight(param10, var12_int, this.field_E.field_s) + 2 * this.field_K;
          if (var13 <= param3) {
            var13 = param3;
          } else {
            this.setBounds(var13, 80, param2, param0, param1);
          }
          if (!this.field_I) {
            stackIn_10_0 = this.field_K * 2 + this.field_G;
          } else {
            stackIn_10_0 = 0;
          }
          var14 = stackIn_10_0;
          this.field_x.setBounds(param3 - 2 * this.field_K, 80, -this.field_G + (param2 - this.field_K * 3), var14, (var13 - param3 >> 1) + this.field_K);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var12 = decompiledCaughtException;
          stackIn_14_0 = var12;
          stackIn_14_1 = new StringBuilder().append("hb.<init>(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param9).append(',');
          if (param10 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final static void handleGameServiceResponsePacket(int param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int[] var3 = null;
        int[] var4 = null;
        CipherPacketBuffer var5 = null;
        int var6 = 0;
        int var8 = 0;
        int[] var9 = null;
        int[] var10 = null;
        AchievementSubmission var11 = null;
        CipherPacketBuffer var12 = null;
        AchievementStatusRequest var13 = null;
        int[] var14 = null;
        AchievementStatusRequest var15 = null;
        int[] var16 = null;
        var8 = Bounce.field_N;
        try {
          var12 = TaggedServerDataRequest.field_g;
          if (param0 != 1790) {
            LabeledWidgetContainer.clearLeaderboardPanelState((byte) 109);
          }
          var2 = var12.readUnsignedByte((byte) -92);
          if (0 == var2) {
            var10 = QuickChatCommandType.createResponseValueArray(param0 ^ -1674);
            var16 = var10;
            var14 = var16;
            var3 = var14;
            var9 = var10;
            var4 = var9;
            var5 = var12;
            var6 = ((PacketBuffer) ((Object) var5)).readUnsignedByte((byte) -77);
            for (var7 = 0; var6 > var7; var7++) {
              var9[var7] = ((PacketBuffer) ((Object) var5)).readInt(Slime.xorIntegers(param0, -1789));
            }
            var15 = (AchievementStatusRequest) (QuickChatPhraseDefinition.field_r.beginForward((byte) -86));
            if (var15 == null) {
              ClientConnectionSupport.closeGameConnection((byte) 18);
              return;
            }
            var15.field_g = true;
            var15.field_i = var3;
            var15.field_k = var16[0];
            var15.unlink(2);
            return;
          }
          if (1 == var2) {
            var11 = (AchievementSubmission) (IntrusiveNodeHashTable.field_d.beginForward((byte) -72));
            if (var11 != null) {
              var11.unlink(2);
              return;
            }
            ClientConnectionSupport.closeGameConnection((byte) 18);
            return;
          }
          if (var2 != 2) {
            ValidatedTextField.reportClientError((Throwable) null, (byte) 100, "A1: " + ValidationStatusIcon.formatPacketDiagnostics(-106));
            ClientConnectionSupport.closeGameConnection((byte) 18);
            return;
          }
          var13 = (AchievementStatusRequest) (QuickChatPhraseDefinition.field_r.beginForward((byte) -118));
          if (var13 == null) {
            ClientConnectionSupport.closeGameConnection((byte) 18);
            return;
          }
          var13.field_i = QuickChatCommandType.createResponseValueArray(-117);
          var13.field_k = var13.field_i[0];
          var13.field_g = true;
          var13.unlink(2);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var1), "hb.A(" + param0 + ')');
        }
    }

    final static void openSupportPage(byte param0, java.applet.Applet param1) {
        try {
          java.net.URL var2 = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          int var3 = 0;
          RuntimeException stackIn_6_0 = null;
          StringBuilder stackIn_6_1 = null;
          String stackIn_7_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              var2 = new java.net.URL(param1.getCodeBase(), "tosupport.ws");
              param1.getAppletContext().showDocument(AppletNavigation.rewriteAppletNavigationUrl(param1, var2, false), "_top");
              var3 = -43 % ((param0 + 73) / 44);
              return;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_6_0 = var2_ref2;
            stackIn_6_1 = new StringBuilder().append("hb.C(").append(param0).append(',');
            if (param1 == null) {
              stackIn_7_2 = "null";
            } else {
              stackIn_7_2 = "{...}";
            }
            throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void clearLeaderboardPanelState(byte param0) {
        IntrusiveDequeCursor.field_f = false;
        int var1 = -60 % ((-45 - param0) / 61);
        StrongCacheEntry.field_r = null;
        RegistrationAgreementPane.field_E = null;
        FlatCheckboxStyle.field_k = null;
        StripedProgressWidget.field_E = null;
    }

    final String getTooltipText(int param0) {
        int var2 = this.field_x.field_g ? 1 : 0;
        this.field_x.field_g = this.field_g;
        String var3 = this.field_x.getTooltipText(param0 ^ param0);
        this.field_x.field_g = var2 != 0 ? true : false;
        return var3;
    }

    static {
        field_C = "Email address is unavailable";
        field_H = 20000000L;
        field_B = 0;
    }
}
