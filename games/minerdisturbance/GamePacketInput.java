/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GamePacketInput {
    static AudioOutput field_b;
    static int field_c;
    static ChatHistoryEntry[] field_a;

    final static void setExpansionPanelArchives(ResourceArchive param0, byte param1, ResourceArchive param2) {
        try {
          AccountCreationResultPanel.field_xb = param2;
          if (param1 <= 68) {
            GamePacketInput.clearStaticReferences(-65);
          }
          ExpansionPanelState.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "im.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 6776) {
          return;
        }
        field_b = null;
    }

    final static boolean pollIncomingGamePacket(int[] param0, int param1) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_37_0 = null;
        StringBuilder stackIn_37_1 = null;
        String stackIn_38_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        DelayedGamePacket var4_ref_jn = null;
        int var4 = 0;
        DelayedGamePacket var5 = null;
        int var7 = 0;
        var7 = MinerDisturbance.field_ab;
        try {
          if (GuestPlayConfirmationForm.field_Q != SoftwareMesh.field_c) {
            return false;
          }
          var2_long = MonotonicClientClock.correctedCurrentTimeMillis((byte) 116);
          if (SecondaryNodeDeque.field_f != param1 &&
            CheckboxWidgetRenderer.field_a < 0) {
            var4_ref_jn = (DelayedGamePacket) (MinerMarket.field_m.beginForward(74));
            if (var4_ref_jn != null &&
              var2_long > var4_ref_jn.field_o) {
              var4_ref_jn.unlink(34);
              PlaceRockEditorTool.field_d = var4_ref_jn.field_s.length;
              IncomingGamePacketState.field_a.position = 0;
              for (var5_int = 0; PlaceRockEditorTool.field_d > var5_int; var5_int++) {
                IncomingGamePacketState.field_a.payload[var5_int] = var4_ref_jn.field_s[var5_int];
              }
              HighscoreRequest.field_s = AppletStartupSupport.field_a;
              AppletStartupSupport.field_a = MeshMaterial.field_a;
              MeshMaterial.field_a = AlphaWidgetContainer.field_K;
              AlphaWidgetContainer.field_K = var4_ref_jn.field_q;
              return true;
            }
          }
          while (true) {
            if (0 > CheckboxWidgetRenderer.field_a) {
              IncomingGamePacketState.field_a.position = 0;
              if (!IntrusiveDeque.readIncomingBytes(param1 ^ 0, 1)) {
                return false;
              }
              CheckboxWidgetRenderer.field_a = IncomingGamePacketState.field_a.readCipheredByte((byte) 0);
              IncomingGamePacketState.field_a.position = 0;
              PlaceRockEditorTool.field_d = param0[CheckboxWidgetRenderer.field_a];
            }
            if (!IncomingGamePacketState.readPendingPacketPayload(-9319)) {
              return false;
            }
            if (0 == SecondaryNodeDeque.field_f) {
              HighscoreRequest.field_s = AppletStartupSupport.field_a;
              AppletStartupSupport.field_a = MeshMaterial.field_a;
              MeshMaterial.field_a = AlphaWidgetContainer.field_K;
              AlphaWidgetContainer.field_K = CheckboxWidgetRenderer.field_a;
              CheckboxWidgetRenderer.field_a = -1;
              return true;
            }
            var4 = SecondaryNodeDeque.field_f;
            if (AwtRasterBuffer.field_k != 0.0) {
              var4 = (int)((double)var4 + ClientSocketRequestState.field_a.nextGaussian() * AwtRasterBuffer.field_k);
              if (0 > var4) {
                var4 = 0;
              }
            }
            var5 = new DelayedGamePacket((long)var4 + var2_long, CheckboxWidgetRenderer.field_a, new byte[PlaceRockEditorTool.field_d]);
            for (var6 = 0; PlaceRockEditorTool.field_d > var6; var6++) {
              var5.field_s[var6] = IncomingGamePacketState.field_a.payload[var6];
            }
            MinerMarket.field_m.addLast((byte) 50, var5);
            CheckboxWidgetRenderer.field_a = -1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_37_0 = var2;
          stackIn_37_1 = new StringBuilder().append("im.G(");
          if (param0 == null) {
            stackIn_38_2 = "null";
          } else {
            stackIn_38_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_37_0), ((StringBuilder) (Object) stackIn_37_1).append(stackIn_38_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void initializeAccountDialogs(byte param0) {
        AccountRequestState.field_c = AchievementSubmission.getDefaultWidgetTheme(105);
        if (param0 != 79) {
          return;
        }
        AccountDialogHostState.field_b = new ModalDialogHost();
        MineDebrisParticles.openLoginPanelWithMode(true, true, -57);
    }

    final static boolean excludesTextAndItsReverse(String param0, int param1, String param2) {
        String var3 = null;
        boolean stackIn_12_0 = false;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          var3 = PlaceIronOreEditorTool.reverseString(param2, 0);
          if (~param0.indexOf(param2) == param1 &&
            param0.indexOf(var3) == -1) {
            stackIn_12_0 = (param0.startsWith(param2)) || (param0.startsWith(var3)) || (param0.endsWith(param2)) || (param0.endsWith(var3));
            return stackIn_12_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("im.B(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final static LoginMethodPreference[] getLoginMethodPreferences(int param0) {
        if (param0 <= 103) {
          return (LoginMethodPreference[]) null;
        }
        return new LoginMethodPreference[]{RequiredMineHintGate.field_b, ArchiveLoadRequirement.field_e, ToggleEndGameScreenAction.field_d};
    }

    final static void decodeIndexedSpriteSheet(int param0, byte[] param1) {
        byte dupTemp$1 = 0;
        byte dupTemp$0 = 0;
        int stackIn_32_0 = 0;
        int stackIn_33_1 = 0;
        int stackIn_48_0 = 0;
        int stackIn_49_1 = 0;
        RuntimeException stackIn_55_0 = null;
        StringBuilder stackIn_55_1 = null;
        String stackIn_56_2 = null;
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
        PacketBuffer var16 = null;
        PacketBuffer var17 = null;
        byte[] var18 = null;
        byte[] var19 = null;
        byte[] var20 = null;
        byte[] var21 = null;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var4Lifetime5;
        var15 = MinerDisturbance.field_ab;
        try {
          var16 = new PacketBuffer(param1);
          var17 = var16;
          var17.position = -2 + param1.length;
          BeveledFrameFactory.field_d = var17.readUnsignedShort(-120);
          ClientException.field_b = new byte[BeveledFrameFactory.field_d][];
          ContentTransitionDialog.field_gb = new boolean[BeveledFrameFactory.field_d];
          EmailLoginCredentials.field_e = new int[BeveledFrameFactory.field_d];
          QuickChatParameterType.field_d = new int[BeveledFrameFactory.field_d];
          MusicPatchEnvelope.field_e = new int[BeveledFrameFactory.field_d];
          SpriteDecodeWidths.field_b = new int[BeveledFrameFactory.field_d];
          AwtRasterBuffer.field_a = new byte[BeveledFrameFactory.field_d][];
          var17.position = -(8 * BeveledFrameFactory.field_d) + param1.length - 7;
          AccountTextInput.field_c = var17.readUnsignedShort(-72);
          SpriteAndAccountValidationState.field_a = var17.readUnsignedShort(-68);
          var3 = 1 + (var17.readUnsignedByte((byte) -54) & 255);
          for (var4 = 0; BeveledFrameFactory.field_d > var4; var4++) {
            QuickChatParameterType.field_d[var4] = var16.readUnsignedShort(-89);
          }
          for (var4Lifetime1 = 0; var4Lifetime1 < BeveledFrameFactory.field_d; var4Lifetime1++) {
            EmailLoginCredentials.field_e[var4Lifetime1] = var17.readUnsignedShort(-43);
          }
          if (param0 > -4) {
            field_a = (ChatHistoryEntry[]) null;
          }
          for (var4Lifetime2 = 0; var4Lifetime2 < BeveledFrameFactory.field_d; var4Lifetime2++) {
            SpriteDecodeWidths.field_b[var4Lifetime2] = var17.readUnsignedShort(-120);
          }
          for (var4Lifetime3 = 0; BeveledFrameFactory.field_d > var4Lifetime3; var4Lifetime3++) {
            MusicPatchEnvelope.field_e[var4Lifetime3] = var17.readUnsignedShort(-118);
          }
          var17.position = -(var3 * 3) + (3 + (-(BeveledFrameFactory.field_d * 8) + param1.length) - 7);
          SavedDataReadRequest.field_p = new int[var3];
          for (var4Lifetime4 = 1; var4Lifetime4 < var3; var4Lifetime4++) {
            SavedDataReadRequest.field_p[var4Lifetime4] = var17.readUnsignedMedium(71);
            if (SavedDataReadRequest.field_p[var4Lifetime4] == 0) {
              SavedDataReadRequest.field_p[var4Lifetime4] = 1;
            }
          }
          var17.position = 0;
          for (var4Lifetime5 = 0; BeveledFrameFactory.field_d > var4Lifetime5; var4Lifetime5++) {
            var5 = SpriteDecodeWidths.field_b[var4Lifetime5];
            var6 = MusicPatchEnvelope.field_e[var4Lifetime5];
            var7 = var5 * var6;
            var20 = new byte[var7];
            var18 = var20;
            var8 = var18;
            ClientException.field_b[var4Lifetime5] = var20;
            var21 = new byte[var7];
            var19 = var21;
            var9 = var19;
            AwtRasterBuffer.field_a[var4Lifetime5] = var21;
            var10 = 0;
            var11 = var17.readUnsignedByte((byte) -54);
            if ((var11 & 1) == 0) {
              for (var12 = 0; var7 > var12; var12++) {
                var8[var12] = var17.readByte(4);
              }
              if ((2 & var11) != 0) {
                for (var12 = 0; var7 > var12; var12++) {
                  dupTemp$1 = var17.readByte(4);
                  var9[var12] = dupTemp$1;
                  var13 = dupTemp$1;
                  stackIn_32_0 = var10;
                  if (var13 == -1) {
                    stackIn_33_1 = 0;
                  } else {
                    stackIn_33_1 = 1;
                  }
                  var10 = stackIn_32_0 | stackIn_33_1;
                }
              }
            } else {
              for (var12 = 0; var12 < var5; var12++) {
                for (var13 = 0; var13 < var6; var13++) {
                  var8[var12 + var5 * var13] = var17.readByte(4);
                }
              }
              if ((var11 & 2) != 0) {
                for (var12 = 0; var5 > var12; var12++) {
                  for (var13 = 0; var13 < var6; var13++) {
                    dupTemp$0 = var17.readByte(4);
                    var9[var5 * var13 + var12] = dupTemp$0;
                    var14 = dupTemp$0;
                    stackIn_48_0 = var10;
                    if (var14 == -1) {
                      stackIn_49_1 = 0;
                    } else {
                      stackIn_49_1 = 1;
                    }
                    var10 = stackIn_48_0 | stackIn_49_1;
                  }
                }
              }
            }
            ContentTransitionDialog.field_gb[var4Lifetime5] = var10 != 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_55_0 = var2;
          stackIn_55_1 = new StringBuilder().append("im.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_56_2 = "null";
          } else {
            stackIn_56_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_55_0), ((StringBuilder) (Object) stackIn_55_1).append(stackIn_56_2).append(')').toString());
        }
    }

    static {
        field_c = -1;
    }
}
