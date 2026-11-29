/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenStatusDialog extends ResizableModalDialog implements WidgetActivationListener {
    private InteractiveWidget field_gb;
    static int field_db;
    static RgbSprite field_cb;
    static int field_ab;
    static String field_bb;
    static RgbSprite[][] field_eb;
    static int field_fb;

    final static void resendPendingServerRequests(int param0, int param1) {
        int var3 = 0;
        byte[] var4 = null;
        PendingServerRequest var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = HostileSpawn.field_I ? 1 : 0;
        try {
          var5 = (PendingServerRequest) (PendingIntegerRecordUpdate.field_q.beginForward(-101));
          while (var5 != null) {
            DualLinkNode.writeServerRequest(var5, param0, 10);
            var5 = (PendingServerRequest) (PendingIntegerRecordUpdate.field_q.nextForward(12684));
          }
          if (param1 >= -82) {
            var4 = (byte[]) null;
            FullscreenStatusDialog.decodeIndexedSpriteSheet(116, (byte[]) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2), "jh.O(" + param0 + ',' + param1 + ')');
        }
    }

    final static void enqueueAchievementScoreLookup(int param0, int param1, PendingAchievementScoreLookup param2) {
        try {
          SocketArchiveNetworkClient.field_x.addLast(param2, 98);
          int var3_int = -116 / ((param0 - 59) / 53);
          MouseInput.writeAchievementScoreLookup(param1, 2, param2);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "jh.P(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean tryLoadAllArchiveGroups(int param0, ResourceArchive param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        boolean stackIn_1_0 = false;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = 107 % ((param0 + 6) / 59);
          stackIn_1_0 = param1.tryLoadAllGroups(0);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("jh.T(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    public static void clearFullscreenStatusStatics(byte param0) {
        field_cb = null;
        if (param0 > -100) {
          FullscreenStatusDialog.resendPendingServerRequests(-41, -92);
        }
        field_eb = (RgbSprite[][]) null;
        field_bb = null;
    }

    public final void onWidgetActivated(int param0, int param1, int param2, InteractiveWidget param3, byte param4) {
        try {
          if (this.field_gb == param3) {
            this.closeStatusNotice((byte) -86);
          }
          int var6_int = 64 % ((-63 - param4) / 52);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "jh.E(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    final static void decodeIndexedSpriteSheet(int param0, byte[] param1) {
        byte dupTemp$0 = 0;
        byte dupTemp$1 = 0;
        int stackIn_36_0 = 0;
        int stackIn_37_1 = 0;
        int stackIn_48_0 = 0;
        int stackIn_49_1 = 0;
        RuntimeException stackIn_54_0 = null;
        StringBuilder stackIn_54_1 = null;
        String stackIn_55_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        byte[] var8 = null;
        byte[] var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        ResourceArchive var16 = null;
        PacketBuffer var17 = null;
        PacketBuffer var18 = null;
        byte[] var19 = null;
        byte[] var20 = null;
        byte[] var21 = null;
        byte[] var22 = null;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var4Lifetime5;
        var15 = HostileSpawn.field_I ? 1 : 0;
        try {
          var17 = new PacketBuffer(param1);
          var18 = var17;
          var18.field_i = param1.length - 2;
          AsyncUrlDownload.field_c = var18.readUnsignedShort(8);
          NineSliceFrame.field_a = new byte[AsyncUrlDownload.field_c][];
          StartupResourceLoadTracker.field_e = new byte[AsyncUrlDownload.field_c][];
          ScrollableMenuPane.field_Jb = new int[AsyncUrlDownload.field_c];
          ConfirmedEmailAvailabilityValidator.field_r = new int[AsyncUrlDownload.field_c];
          TextInputField.field_X = new int[AsyncUrlDownload.field_c];
          if (param0 != -26869) {
            var16 = (ResourceArchive) null;
            FullscreenStatusDialog.tryLoadAllArchiveGroups(-126, (ResourceArchive) null);
          }
          LabeledWidgetContainer.field_O = new int[AsyncUrlDownload.field_c];
          EntityMovementAndScoreRequests.field_k = new boolean[AsyncUrlDownload.field_c];
          var18.field_i = -(AsyncUrlDownload.field_c * 8) + (-7 + param1.length);
          RadialSelectorRenderer.field_a = var18.readUnsignedShort(param0 + 26877);
          GameCanvas.field_e = var18.readUnsignedShort(8);
          var3 = 1 + (255 & var18.readUnsignedByte(32270));
          for (var4 = 0; AsyncUrlDownload.field_c > var4; var4++) {
            ScrollableMenuPane.field_Jb[var4] = var17.readUnsignedShort(FieldValidationStatus.bitwiseXor(param0, -26877));
          }
          for (var4Lifetime1 = 0; var4Lifetime1 < AsyncUrlDownload.field_c; var4Lifetime1++) {
            LabeledWidgetContainer.field_O[var4Lifetime1] = var18.readUnsignedShort(8);
          }
          for (var4Lifetime2 = 0; var4Lifetime2 < AsyncUrlDownload.field_c; var4Lifetime2++) {
            TextInputField.field_X[var4Lifetime2] = var18.readUnsignedShort(FieldValidationStatus.bitwiseXor(param0, -26877));
          }
          for (var4Lifetime3 = 0; var4Lifetime3 < AsyncUrlDownload.field_c; var4Lifetime3++) {
            ConfirmedEmailAvailabilityValidator.field_r[var4Lifetime3] = var18.readUnsignedShort(8);
          }
          var18.field_i = 3 - var3 * 3 + param1.length - (7 + 8 * AsyncUrlDownload.field_c);
          WhirlpoolHasher.field_d = new int[var3];
          for (var4Lifetime4 = 1; var4Lifetime4 < var3; var4Lifetime4++) {
            WhirlpoolHasher.field_d[var4Lifetime4] = var18.readUnsignedMedium(92);
            if (0 == WhirlpoolHasher.field_d[var4Lifetime4]) {
              WhirlpoolHasher.field_d[var4Lifetime4] = 1;
            }
          }
          var18.field_i = 0;
          for (var4Lifetime5 = 0; var4Lifetime5 < AsyncUrlDownload.field_c; var4Lifetime5++) {
            var5 = TextInputField.field_X[var4Lifetime5];
            var6 = ConfirmedEmailAvailabilityValidator.field_r[var4Lifetime5];
            var7 = var5 * var6;
            var21 = new byte[var7];
            var19 = var21;
            var8 = var19;
            StartupResourceLoadTracker.field_e[var4Lifetime5] = var21;
            var22 = new byte[var7];
            var20 = var22;
            var9 = var20;
            NineSliceFrame.field_a[var4Lifetime5] = var22;
            var10 = 0;
            var11 = var18.readUnsignedByte(32270);
            if ((1 & var11) == 0) {
              for (var12 = 0; var7 > var12; var12++) {
                var8[var12] = var18.readSignedByte(0);
              }
              if ((2 & var11) != 0) {
                for (var12 = 0; var7 > var12; var12++) {
                  dupTemp$0 = var18.readSignedByte(0);
                  var9[var12] = dupTemp$0;
                  var13 = dupTemp$0;
                  stackIn_48_0 = var10;
                  if (var13 == -1) {
                    stackIn_49_1 = 0;
                  } else {
                    stackIn_49_1 = 1;
                  }
                  var10 = stackIn_48_0 | stackIn_49_1;
                }
              }
            } else {
              for (var12 = 0; var5 > var12; var12++) {
                for (var13 = 0; var13 < var6; var13++) {
                  var8[var5 * var13 + var12] = var18.readSignedByte(0);
                }
              }
              if ((2 & var11) != 0) {
                for (var12 = 0; var5 > var12; var12++) {
                  for (var13 = 0; var6 > var13; var13++) {
                    dupTemp$1 = var18.readSignedByte(0);
                    var9[var5 * var13 + var12] = dupTemp$1;
                    var14 = dupTemp$1;
                    stackIn_36_0 = var10;
                    if (var14 == -1) {
                      stackIn_37_1 = 0;
                    } else {
                      stackIn_37_1 = 1;
                    }
                    var10 = stackIn_36_0 | stackIn_37_1;
                  }
                }
              }
            }
            EntityMovementAndScoreRequests.field_k[var4Lifetime5] = var10 != 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_54_0 = var2;
          stackIn_54_1 = new StringBuilder().append("jh.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_55_2 = "null";
          } else {
            stackIn_55_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_54_0), ((StringBuilder) (Object) stackIn_54_1).append(stackIn_55_2).append(')').toString());
        }
    }

    private final void closeStatusNotice(byte param0) {
        if (!this.field_F) {
          return;
        }
        if (param0 != -86) {
          return;
        }
        this.field_F = false;
    }

    final static void playSoundSampleVariant(int param0, byte param1, int param2, PcmSample[] param3, int param4) {
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (PendingByteArrayRead.field_l == 1) {
            if (param4 > 1) {
              param2 = param2 + (int)(Math.random() * (double)param4);
            }
            if (param3 == MeshFaceBucketsAndSoundEffects.field_c &&
              param2 >= 1 &&
              param2 < 9) {
              param0 = param0 * 2;
            }
            RasterAndMixerState.field_c.playSample(param3[param2], 100, param0);
          }
          if (param1 <= 28) {
            field_ab = 106;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_15_0 = var5;
          stackIn_15_1 = new StringBuilder().append("jh.Q(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param4).append(')').toString());
        }
    }

    private final InteractiveWidget createCloseButton(WidgetEventListener param0, String param1, byte param2) {
        InteractiveWidget var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        PcmSample[] var6 = null;
        InteractiveWidget stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new InteractiveWidget(param1, param0);
          var4.field_h = (WidgetRenderer) ((Object) new ThemedButtonRenderer());
          var5 = this.field_x - 6;
          this.field_x = this.field_x + 38;
          var4.setBounds(-30 + this.field_s, var5, 0, 15, 30);
          if (param2 != 50) {
            var6 = (PcmSample[]) null;
            FullscreenStatusDialog.playSoundSampleVariant(113, (byte) 58, 125, (PcmSample[]) null, 37);
          }
          this.addChild(param2 + 51398, var4);
          this.refreshLayout(0);
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("jh.G(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(')').toString());
        }
    }

    FullscreenStatusDialog(ModalDialogHost param0, FullscreenNoticeType param1) {
        super(param0, 200, 150);
        Object var3 = null;
        Object stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        UiWidget var4 = null;
        try {
          var3 = null;
          if (param1 == MissionMap.field_s) {
            var3 = MissionMusicFader.field_z;
          } else {
            if (ByteArrayPoolSupport.field_g != param1) {
              if (param1 == RadialSelectorWidget.field_M) {
                var3 = InteractiveWidget.field_y;
                this.field_x = this.field_x + 30;
              }
            } else {
              this.field_x = this.field_x + 10;
              var3 = StatefulWidgetRenderer.field_y;
              if (CrossfadingMidiPcmStream.canAdaptViewportSize((byte) -114)) {
                this.field_x = this.field_x + 20;
                var3 = ByteStorage.field_b;
              }
            }
          }
          var4 = new UiWidget((String) (var3), (WidgetEventListener) null);
          var4.field_s = this.field_s;
          var4.field_x = 80;
          var4.field_v = 0;
          var4.field_m = 50;
          var4.field_h = (WidgetRenderer) ((Object) new DefaultTextWidgetRenderer(AlphaWidgetContainer.field_G, 10, 10, 0, 10, 16777215, -1, 1, 0, 16, 0, 0, true));
          this.addChild(51448, var4);
          this.field_gb = this.createCloseButton((WidgetEventListener) (this), IsaacGenerator.field_n, (byte) 50);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("jh.<init>(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) (stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static RgbSprite[] trimSpriteArray(RgbSprite[] param0, int param1, int param2) {
        RgbSprite[] var3 = null;
        RuntimeException var3_ref = null;
        RgbSprite[] stackIn_2_0 = null;
        RgbSprite[] stackIn_5_0 = null;
        RgbSprite[] stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0.length == param2) {
            stackIn_2_0 = (RgbSprite[]) (param0);
            return stackIn_2_0;
          }
          if (param1 != 150) {
            stackIn_5_0 = (RgbSprite[]) null;
            return stackIn_5_0;
          }
          var3 = new RgbSprite[param2];
          ArrayBlockSupport.copyObjectRange(param0, 0, var3, 0, param2);
          stackIn_7_0 = var3;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("jh.A(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static String formatMinutesAndSeconds(byte param0, int param1) {
        StringBuilder discarded$0 = null;
        StringBuilder discarded$11 = null;
        StringBuilder var2 = new StringBuilder(5);
        if (param1 < 0) {
          param1 = -param1;
          discarded$0 = var2.append('-');
        }
        StringBuilder discarded$1 = var2.append(param1 / 60);
        param1 = param1 % 60;
        if (param0 >= -60) {
          field_eb = (RgbSprite[][]) null;
        }
        StringBuilder discarded$10 = var2.append(':');
        if (param1 < 10) {
          discarded$11 = var2.append('0');
        }
        StringBuilder discarded$12 = var2.append(param1);
        return var2.toString();
    }

    static {
        field_bb = "End game";
        field_db = 0;
        field_ab = 1;
    }
}
