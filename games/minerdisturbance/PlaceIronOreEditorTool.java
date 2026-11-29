/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlaceIronOreEditorTool implements MineEditorAction {
    static int[] field_c;
    static PcmSample[] field_a;
    static int field_b;
    static int field_d;

    final static void groupBucketedFacesByPriority(int param0, byte[] param1, int[] param2, int param3, int param4) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        byte dupTemp$2 = 0;
        int dupTemp$3 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        var7 = MinerDisturbance.field_ab;
        try {
          var5_int = param0;
          while (true) {
            if (TextLineMetrics.field_e.length <= var5_int) {
              return;
            }
            param4 = TextLineMetrics.field_e[var5_int];
            var6 = var5_int << 4;
            while (true) {
              incrementValue$0 = param4;
              param4--;
              if (incrementValue$0 == 0) {
                var5_int++;
                break;
              }
              incrementValue$1 = var6;
              var6++;
              param3 = IntrusiveDeque.field_d[incrementValue$1];
              dupTemp$2 = param1[param3];
              dupTemp$3 = param2[dupTemp$2];
              param2[dupTemp$2] = dupTemp$3 + 1;
              IntrusiveDeque.field_d[dupTemp$3] = param3;
            }
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("re.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public final void activateEditorAction(boolean param0) {
        PlaceGoldOreEditorTool.field_a = 1;
        MusicPatchPcmStream.field_x = 0;
        if (param0) {
          String var3 = (String) null;
          PlaceIronOreEditorTool.pollGameLoginHandshake(-10, false, true, (String) null, false, (String) null);
        }
    }

    final static String reverseString(String param0, int param1) {
        int var4 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        char[] var3 = null;
        int var5 = 0;
        String stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = MinerDisturbance.field_ab;
        try {
          var2_int = param0.length();
          var3 = new char[var2_int];
          for (var4 = param1; var4 < var2_int; var4++) {
            var3[-1 + var2_int - var4] = param0.charAt(var4);
          }
          stackIn_5_0 = new String(var3);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("re.E(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final static int pollGameLoginHandshake(int param0, boolean param1, boolean param2, String param3, boolean param4, String param5) {
        try {
          int stackIn_6_0 = 0;
          int stackIn_29_0 = 0;
          boolean stackIn_42_0 = false;
          boolean stackIn_45_0 = false;
          int stackIn_72_0 = 0;
          int stackIn_75_0 = 0;
          int stackIn_81_0 = 0;
          int stackIn_86_0 = 0;
          int stackIn_94_0 = 0;
          int stackIn_97_0 = 0;
          RuntimeException stackIn_100_0 = null;
          StringBuilder stackIn_100_1 = null;
          String stackIn_101_2 = null;
          StringBuilder stackIn_103_1 = null;
          String stackIn_104_2 = null;
          Throwable decompiledCaughtException = null;
          int var6_int = 0;
          RuntimeException var6 = null;
          int var7 = 0;
          int var8 = 0;
          Throwable var8_ref_Throwable = null;
          int var9 = 0;
          String var10 = null;
          String var11 = null;
          CharSequence var12 = null;
          int var6_intLifetime1;
          int var6_intLifetime2;
          int var8Lifetime1;
          var9 = MinerDisturbance.field_ab;
          try {
            if (null == AwtRasterBuffer.field_i &&
              !AccountServiceResult.pollLoginSocketConnection(param4, (byte) -126)) {
              stackIn_6_0 = -1;
              return stackIn_6_0;
            }
            if (GuestPlayConfirmationForm.field_Q == AchievementPopupEntry.field_p) {
              if (param4) {
                var10 = (String) null;
                PlaceGoldOreEditorTool.field_d = DialWidgetRenderer.createLoginCredentials(MarkerSlider.field_Q, param5, 0, (String) null, false);
              } else {
                PlaceGoldOreEditorTool.field_d = AchievementSubmission.createLoginCredentialsFromText((byte) 86, param3, param5, false);
              }
              OutgoingGamePacketState.field_c.position = 0;
              OutgoingGamePacketState.field_c.writeByte(14, 25564);
              OutgoingGamePacketState.field_c.writeByte(PlaceGoldOreEditorTool.field_d.getCredentialKind(0).field_a, 25564);
              ArchiveSourceManager.flushOutgoingPackets((byte) -104, -1);
              GuestPlayConfirmationForm.field_Q = AccountNameRules.field_c;
            }
            if (GuestPlayConfirmationForm.field_Q == AccountNameRules.field_c &&
              IntrusiveDeque.readIncomingBytes(0, 1)) {
              var6_int = IncomingGamePacketState.field_a.readUnsignedByte((byte) -54);
              IncomingGamePacketState.field_a.position = 0;
              if (var6_int == 0) {
                GuestPlayConfirmationForm.field_Q = FillWaterEditorTool.field_d;
              } else {
                AlphaWidgetContainer.field_K = var6_int;
                GuestPlayConfirmationForm.field_Q = FullscreenStatusDialog.field_bb;
                PlaceRockEditorTool.field_d = -1;
              }
            }
            if (GuestPlayConfirmationForm.field_Q == FillWaterEditorTool.field_d &&
              IntrusiveDeque.readIncomingBytes(0, 8)) {
              MusicPatchPcmStream.field_s = IncomingGamePacketState.field_a.readLong(81);
              IncomingGamePacketState.field_a.position = 0;
              AchievementPopupEntry.writeLoginHandshakePacket((byte) 6, param4, param0, PlaceGoldOreEditorTool.field_d, param2);
              GuestPlayConfirmationForm.field_Q = MenuSelectionInput.field_m;
            }
            boolean decompiledFrameRemainder0 = true;
            if (GuestPlayConfirmationForm.field_Q == MenuSelectionInput.field_m &&
              IntrusiveDeque.readIncomingBytes(0, 1)) {
              var6_intLifetime1 = IncomingGamePacketState.field_a.readUnsignedByte((byte) -54);
              MineHintAndSpriteState.field_d = null;
              AlphaWidgetContainer.field_K = var6_intLifetime1;
              IncomingGamePacketState.field_a.position = 0;
              if (0 != var6_intLifetime1 &&
                var6_intLifetime1 != 1) {
                if (var6_intLifetime1 != 8) {
                  GuestPlayConfirmationForm.field_Q = FullscreenStatusDialog.field_bb;
                  PlaceRockEditorTool.field_d = -1;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  ClientConnectionSupport.closeGameConnection(-67);
                  FrameTimer.field_c = false;
                  stackIn_29_0 = var6_intLifetime1;
                  return stackIn_29_0;
                }
              }
              if (decompiledFrameRemainder0) {
                PlaceRockEditorTool.field_d = -1;
                GuestPlayConfirmationForm.field_Q = TintedButtonRenderer.field_s;
              }
            }
            if (GuestPlayConfirmationForm.field_Q == TintedButtonRenderer.field_s &&
              IncomingGamePacketState.readPendingPacketPayload(-9319)) {
              MarkerSlider.field_Q = IncomingGamePacketState.field_a.readLong(71);
              AgeValidator.field_j = IncomingGamePacketState.field_a.readUnsignedByte((byte) -54);
              IncomingGamePacketState.field_a.readUnsignedByte((byte) -54);
              PlaceMythEditorTool.field_a = IncomingGamePacketState.field_a.readUnsignedShort(-96);
              var11 = IncomingGamePacketState.field_a.readNullableString(103);
              var7 = IncomingGamePacketState.field_a.readUnsignedByte((byte) -54);
              if ((1 & var7) != 0) {
                MineMenuBackdrop.persistClientRandomSeed((byte) 89);
              }
              if (!param4) {
                stackIn_42_0 = ((8 & var7) != 0);
                AccountRequestState.field_b = stackIn_42_0;
                stackIn_45_0 = ((4 & var7) != 0);
                SessionTransitionSupport.field_b = stackIn_45_0;
                if (AccountRequestState.field_b) {
                }
              }
              if (NameSuggestionsPanel.field_L) {
                IncomingGamePacketState.field_a.readUnsignedByte((byte) -54);
                IncomingGamePacketState.field_a.readUnsignedByte((byte) -54);
                IncomingGamePacketState.field_a.readInt((byte) 33);
                ArchiveIndex.field_k = IncomingGamePacketState.field_a.readUnsignedShort(-47);
                MineHintTimingNode.field_v = new byte[ArchiveIndex.field_k];
                for (var8 = 0; ArchiveIndex.field_k > var8; var8++) {
                  MineHintTimingNode.field_v[var8] = IncomingGamePacketState.field_a.readByte(4);
                }
              }
              CheckboxWidget.field_J = IncomingGamePacketState.field_a.readString(false);
              var12 = (CharSequence) ((Object) CheckboxWidget.field_J);
              ClientTextSupport.field_b = LoginPanel.normalizeAccountName(-95, var12);
              MineScoreAndPlayerAssets.field_d = IncomingGamePacketState.field_a.readUnsignedByte((byte) -54);
              GuestPlayConfirmationForm.field_Q = SoftwareMesh.field_c;
              if (PlaceGoldOreEditorTool.field_d.getCredentialKind(0) == WeightedLruCache.field_i) {
                RequiredMineHintGate.field_b.rememberLoginMethod(RichTextLayout.getActiveApplet(-122), 447616545);
              } else {
                if (PlaceGoldOreEditorTool.field_d.getCredentialKind(0) == EncodedNameLoginSupport.field_a) {
                  ArchiveLoadRequirement.field_e.rememberLoginMethod(RichTextLayout.getActiveApplet(-116), 447616545);
                }
              }
              FrameTimer.field_c = false;
              if (var11 != null) {
                UnderlinedLinkRenderer.writeAppletSettingsCookie(RichTextLayout.getActiveApplet(-93), var11, (byte) 78);
              }
              if (0 >= PlaceMythEditorTool.field_a &&
                !SessionTransitionSupport.field_b) {
                try {
                  JavaScriptBridge.callWithoutArguments((byte) 18, "unzap", RichTextLayout.getActiveApplet(-96));
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments("zap", RichTextLayout.getActiveApplet(-111), 16715, new Object[]{StrongCacheValueEntry.decodeBase37DisplayName(MarkerSlider.field_Q, 95)});
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              }
              if (PlaceMythEditorTool.field_a > 0) {
                PlaceBonesEditorTool.field_e = true;
              }
              OutgoingGamePacketState.field_c.setCipherSeed(PlaceBonesEditorTool.field_b, -97);
              for (var8Lifetime1 = 0; 4 > var8Lifetime1; var8Lifetime1++) {
                PlaceBonesEditorTool.field_b[var8Lifetime1] = PlaceBonesEditorTool.field_b[var8Lifetime1] + 50;
              }
              IncomingGamePacketState.field_a.setCipherSeed(PlaceBonesEditorTool.field_b, 107);
              stackIn_72_0 = AlphaWidgetContainer.field_K;
              return stackIn_72_0;
            }
            if (param1) {
              stackIn_75_0 = -33;
              return stackIn_75_0;
            }
            if (FullscreenStatusDialog.field_bb == GuestPlayConfirmationForm.field_Q &&
              IncomingGamePacketState.readPendingPacketPayload(-9319)) {
              ClientConnectionSupport.closeGameConnection(-110);
              if (7 == AlphaWidgetContainer.field_K &&
                !FrameTimer.field_c) {
                FrameTimer.field_c = true;
                stackIn_81_0 = -1;
                return stackIn_81_0;
              }
              if (7 == AlphaWidgetContainer.field_K) {
                AlphaWidgetContainer.field_K = 3;
              }
              TextLayout.field_g = IncomingGamePacketState.field_a.readString(false);
              FrameTimer.field_c = false;
              stackIn_86_0 = AlphaWidgetContainer.field_K;
              return stackIn_86_0;
            }
            if (null == AwtRasterBuffer.field_i) {
              if (FrameTimer.field_c) {
                if (ClientPlatformState.getConnectionElapsedMillis(-125) > 30000L) {
                  TextLayout.field_g = StripedProgressWidget.field_K;
                } else {
                  TextLayout.field_g = FullscreenFocusCanvas.field_a;
                }
                FrameTimer.field_c = false;
                stackIn_94_0 = 3;
                return stackIn_94_0;
              }
              var6_intLifetime2 = SingleChildWidgetContainer.field_E;
              SingleChildWidgetContainer.field_E = ProxySocketConnector.field_h;
              FrameTimer.field_c = true;
              ProxySocketConnector.field_h = var6_intLifetime2;
            }
            stackIn_97_0 = -1;
            return stackIn_97_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_100_0 = var6;
            stackIn_100_1 = new StringBuilder().append("re.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_101_2 = "null";
            } else {
              stackIn_101_2 = "{...}";
            }
            stackIn_103_1 = ((StringBuilder) (Object) stackIn_100_1).append(stackIn_101_2).append(',').append(param4).append(',');
            if (param5 == null) {
              stackIn_104_2 = "null";
            } else {
              stackIn_104_2 = "{...}";
            }
            throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_100_0), ((StringBuilder) (Object) stackIn_103_1).append(stackIn_104_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != -10887) {
          field_a = (PcmSample[]) null;
        }
        field_c = null;
    }

    public final String getEditorActionLabel(byte param0) {
        int var2 = -121 % ((-33 - param0) / 62);
        return "Make Ore Iron";
    }

    static {
        int var0 = 0;
        field_c = new int[10];
        for (var0 = 0; field_c.length > var0; var0++) {
          if (var0 != 0) {
            field_c[var0] = 51 * (var0 + 1) << 16;
          } else {
            field_c[var0] = 20 * var0 + 20 << 16;
          }
          if (2 < var0) {
            field_c[var0] = SpriteState.bitwiseOr(field_c[var0], (-2 + var0) * 22 << 8);
          }
        }
        field_d = 0;
    }
}
