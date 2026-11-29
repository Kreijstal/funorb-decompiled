/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameProgressQuery extends IntrusiveNode {
    boolean field_l;
    int field_j;
    static String field_m;
    static volatile int field_h;
    int[] field_k;
    static RgbSprite[] field_i;

    public static void clearLoginSpriteReferences(int param0) {
        if (param0 != -1) {
          String var2 = (String) null;
          GameProgressQuery.pollGameLogin(11, -55, true, (String) null, (String) null, false);
        }
        field_m = null;
        field_i = null;
    }

    final static int pollGameLogin(int param0, int param1, boolean param2, String param3, String param4, boolean param5) {
        try {
          int stackIn_4_0 = 0;
          int stackIn_31_0 = 0;
          boolean stackIn_43_0 = false;
          boolean stackIn_46_0 = false;
          int stackIn_75_0 = 0;
          int stackIn_85_0 = 0;
          int stackIn_87_0 = 0;
          int stackIn_96_0 = 0;
          int stackIn_98_0 = 0;
          RuntimeException stackIn_101_0 = null;
          StringBuilder stackIn_101_1 = null;
          String stackIn_102_2 = null;
          StringBuilder stackIn_104_1 = null;
          String stackIn_105_2 = null;
          Throwable decompiledCaughtException = null;
          int var6_int = 0;
          RuntimeException var6 = null;
          int var7 = 0;
          String var7_ref_String = null;
          int var8 = 0;
          int var9 = 0;
          Throwable var9_ref_Throwable = null;
          int var10 = 0;
          String var11 = null;
          CharSequence var12 = null;
          int var7Lifetime1;
          int var7Lifetime2;
          int var9Lifetime1;
          var10 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
          try {
            if (PendingPayloadRequest.field_j == null &&
              !RasterStateSnapshot.pollClientSocketConnection(true, param2)) {
              stackIn_4_0 = -1;
              return stackIn_4_0;
            }
            var6_int = -105 % ((param1 - 4) / 34);
            if (ActCompletionArtwork.field_b == MarkerSliderWidget.field_O) {
              if (param2) {
                var11 = (String) null;
                AlphaWidgetContainer.field_H = IterableNodeHashTable.createLoginCredentials(GameMenuPage.field_b, param3, (String) null, 0, false);
              } else {
                AlphaWidgetContainer.field_H = AccountAndArchiveServices.createLoginCredentialsFromText(param4, 7957, false, param3);
              }
              WhirlpoolHasher.field_p.position = 0;
              WhirlpoolHasher.field_p.writeByte(14, (byte) -107);
              WhirlpoolHasher.field_p.writeByte(AlphaWidgetContainer.field_H.getLoginMethod((byte) -98).field_c, (byte) -115);
              OutgoingClientTraffic.flushOutgoingClientPackets(-1, 14656);
              MarkerSliderWidget.field_O = ClientPacketSupport.field_b;
            }
            if (ClientPacketSupport.field_b == MarkerSliderWidget.field_O &&
              NameSuggestionsPanel.pollIncomingBytes(1, 5929)) {
              var7 = LabeledWidgetContainer.field_N.readUnsignedByte(31760);
              if (var7 == 0) {
                MarkerSliderWidget.field_O = ModalDialog.field_T;
              } else {
                StartupProgressPainter.field_b = var7;
                LevelProjectile.field_C = -1;
                MarkerSliderWidget.field_O = ProgressDialog.field_qb;
              }
              LabeledWidgetContainer.field_N.position = 0;
            }
            if (MarkerSliderWidget.field_O == ModalDialog.field_T &&
              NameSuggestionsPanel.pollIncomingBytes(8, 5929)) {
              StartupPresentation.field_c = LabeledWidgetContainer.field_N.readLong((byte) -53);
              LabeledWidgetContainer.field_N.position = 0;
              GameLoginPacketSupport.writeGameLoginPacket(AlphaWidgetContainer.field_H, param5, param0, param2, 16);
              MarkerSliderWidget.field_O = ResourceLoadingStep.field_c;
            }
            boolean decompiledFrameRemainder0 = true;
            if (MarkerSliderWidget.field_O == ResourceLoadingStep.field_c &&
              NameSuggestionsPanel.pollIncomingBytes(1, 5929)) {
              var7Lifetime1 = LabeledWidgetContainer.field_N.readUnsignedByte(31760);
              LabeledWidgetContainer.field_N.position = 0;
              GameplayPresentationSupport.field_i = null;
              StartupProgressPainter.field_b = var7Lifetime1;
              if (0 != var7Lifetime1 &&
                var7Lifetime1 != 1) {
                if (var7Lifetime1 != 8) {
                  MarkerSliderWidget.field_O = ProgressDialog.field_qb;
                  LevelProjectile.field_C = -1;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  ClientSocketSupport.closeClientSocket((byte) 126);
                  ClientInputAndLoginState.field_b = false;
                  stackIn_31_0 = var7Lifetime1;
                  return stackIn_31_0;
                }
              }
              if (decompiledFrameRemainder0) {
                MarkerSliderWidget.field_O = AppletSessionSupport.field_d;
                LevelProjectile.field_C = -1;
              }
            }
            if (AppletSessionSupport.field_d == MarkerSliderWidget.field_O &&
              GameAppletShell.pollLengthPrefixedAccountPacket(-29427)) {
              GameMenuPage.field_b = LabeledWidgetContainer.field_N.readLong((byte) -53);
              WhirlpoolHasher.field_j = LabeledWidgetContainer.field_N.readUnsignedByte(31760);
              LabeledWidgetContainer.field_N.readUnsignedByte(31760);
              CheckboxPainter.field_g = LabeledWidgetContainer.field_N.readUnsignedShort(-788751192);
              var7_ref_String = LabeledWidgetContainer.field_N.readNullableString(715718304);
              var8 = LabeledWidgetContainer.field_N.readUnsignedByte(31760);
              if ((1 & var8) != 0) {
                DialogTransitionPhase.storeLoginRandomSeed(4);
              }
              if (!param2) {
                stackIn_43_0 = (0 != (8 & var8));
                DisplayMode.field_i = stackIn_43_0;
                stackIn_46_0 = (0 != (var8 & 4));
                ProxySocketConnector.field_r = stackIn_46_0;
                if (!DisplayMode.field_i) {
                }
              }
              if (ViewportSizingController.field_d) {
                LabeledWidgetContainer.field_N.readUnsignedByte(31760);
                LabeledWidgetContainer.field_N.readUnsignedByte(31760);
                LabeledWidgetContainer.field_N.readInt(-108);
                ProxySocketConnector.field_n = LabeledWidgetContainer.field_N.readUnsignedShort(-788751192);
                SoundCache.field_b = new byte[ProxySocketConnector.field_n];
                for (var9 = 0; var9 < ProxySocketConnector.field_n; var9++) {
                  SoundCache.field_b[var9] = LabeledWidgetContainer.field_N.readByte(-82);
                }
              }
              SecondaryNodeDequeIterator.field_d = LabeledWidgetContainer.field_N.readString((byte) -64);
              var12 = (CharSequence) ((Object) SecondaryNodeDequeIterator.field_d);
              ProgressDialog.field_pb = DequeCursor.normalizeDisplayName(117, var12);
              DequeCursor.field_a = LabeledWidgetContainer.field_N.readUnsignedByte(31760);
              MarkerSliderWidget.field_O = SectorCacheStore.field_d;
              if (AlphaWidgetContainer.field_H.getLoginMethod((byte) -98) == AlternateUsernameLoginCredentials.field_p) {
                Cp1252TextSupport.field_d.rememberLoginMethod(AppletAccess.getActiveApplet(108), (byte) -50);
              } else {
                if (AlphaWidgetContainer.field_H.getLoginMethod((byte) -98) == SingleChildWidgetContainer.field_A) {
                  ProxySocketConnector.field_q.rememberLoginMethod(AppletAccess.getActiveApplet(124), (byte) -50);
                }
              }
              ClientInputAndLoginState.field_b = false;
              if (var7_ref_String != null) {
                MouseInput.writeAppletSettingsCookie(AppletAccess.getActiveApplet(113), 110, var7_ref_String);
              }
              if (CheckboxPainter.field_g <= 0 &&
                !ProxySocketConnector.field_r) {
                try {
                  JavaScriptBridge.callWithoutArguments("unzap", AppletAccess.getActiveApplet(-114), true);
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var9_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments(AppletAccess.getActiveApplet(-128), -11455, new Object[]{Base37TextSupport.decodeBase37DisplayName(GameMenuPage.field_b, (byte) 105)}, "zap");
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var9_ref_Throwable = decompiledCaughtException;
                }
              }
              if (0 < CheckboxPainter.field_g) {
                ModalDialog.field_N = true;
              }
              WhirlpoolHasher.field_p.setCipherSeed((byte) -101, PcmOutputWorker.field_b);
              for (var9Lifetime1 = 0; 4 > var9Lifetime1; var9Lifetime1++) {
                PcmOutputWorker.field_b[var9Lifetime1] = PcmOutputWorker.field_b[var9Lifetime1] + 50;
              }
              LabeledWidgetContainer.field_N.setCipherSeed((byte) -105, PcmOutputWorker.field_b);
              stackIn_75_0 = StartupProgressPainter.field_b;
              return stackIn_75_0;
            }
            if (MarkerSliderWidget.field_O == ProgressDialog.field_qb &&
              GameAppletShell.pollLengthPrefixedAccountPacket(-29427)) {
              ClientSocketSupport.closeClientSocket((byte) 126);
              if (StartupProgressPainter.field_b == 7 &&
                !ClientInputAndLoginState.field_b) {
                ClientInputAndLoginState.field_b = true;
                stackIn_87_0 = -1;
                return stackIn_87_0;
              }
              if (StartupProgressPainter.field_b == 7) {
                StartupProgressPainter.field_b = 3;
              }
              MusicPatchNode.field_p = LabeledWidgetContainer.field_N.readString((byte) -107);
              ClientInputAndLoginState.field_b = false;
              stackIn_85_0 = StartupProgressPainter.field_b;
              return stackIn_85_0;
            }
            if (null == PendingPayloadRequest.field_j) {
              if (ClientInputAndLoginState.field_b) {
                if (30000L < ConnectionTimingSupport.getConnectionIdleMillis((byte) -96)) {
                  MusicPatchNode.field_p = SecondaryNodeDeque.field_a;
                } else {
                  MusicPatchNode.field_p = Base37TextSupport.field_f;
                }
                ClientInputAndLoginState.field_b = false;
                stackIn_96_0 = 3;
                return stackIn_96_0;
              }
              var7Lifetime2 = TextFieldValidator.field_o;
              TextFieldValidator.field_o = FullscreenNoticeType.field_c;
              ClientInputAndLoginState.field_b = true;
              FullscreenNoticeType.field_c = var7Lifetime2;
            }
            stackIn_98_0 = -1;
            return stackIn_98_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_101_0 = var6;
            stackIn_101_1 = new StringBuilder().append("f.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_102_2 = "null";
            } else {
              stackIn_102_2 = "{...}";
            }
            stackIn_104_1 = ((StringBuilder) (Object) stackIn_101_1).append(stackIn_102_2).append(',');
            if (param4 == null) {
              stackIn_105_2 = "null";
            } else {
              stackIn_105_2 = "{...}";
            }
            throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_101_0), ((StringBuilder) (Object) stackIn_104_1).append(stackIn_105_2).append(',').append(param5).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    GameProgressQuery() {
        this.field_l = false;
    }

    static {
        field_h = 0;
        field_m = "Back";
    }
}
