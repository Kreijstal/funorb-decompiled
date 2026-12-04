/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterTextOverlay {
    int field_j;
    int field_k;
    int field_c;
    static String field_i;
    private Sprite field_h;
    static AnimatedMenuBackdrop field_b;
    BitmapFont field_f;
    static String field_d;
    private int[] field_a;
    int field_g;
    private boolean field_e;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != 23744) {
          return;
        }
        field_d = null;
        field_i = null;
    }

    final static ClientException wrapClientException(Throwable param0, String param1) {
        ClientException var2 = null;
        if (param0 instanceof ClientException) {
          var2 = (ClientException) ((Object) param0);
          var2.field_e = var2.field_e + ' ' + param1;
        } else {
          var2 = new ClientException(param0, param1);
        }
        return var2;
    }

    final static void updateClosingChatPanel(int param0) {
        SectorCacheStore.collapseChatPanelTransition(-32739);
        if (param0 != -2618) {
          field_i = (String) null;
        }
        LoadingProgressBar.advanceLobbyPanelClosingTransitions((byte) 112);
    }

    final void renderTextToOverlay(int param0, byte param1, int param2, int param3, String param4, int param5) {
        int[] var7 = null;
        int var8 = 0;
        int var9 = 0;
        int[] var10 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7_ref = null;
        try {
          var10 = SoftwareRasterizer.field_l;
          var7 = var10;
          var8 = SoftwareRasterizer.field_e;
          var9 = SoftwareRasterizer.field_j;
          SoftwareRasterizer.saveClip(this.field_a);
          this.field_h.bindAsRenderTarget();
          SoftwareRasterizer.restoreClip(this.field_a);
          this.field_f.drawString(param4, param3, param5, param0, param2);
          SoftwareRasterizer.setRasterBuffer(var10, var8, var9);
          SoftwareRasterizer.restoreClip(this.field_a);
          this.field_e = true;
          if (param1 <= 51) {
            this.field_h = (Sprite) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_5_0 = var7_ref;
          stackIn_5_1 = new StringBuilder().append("wn.I(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param5).append(')').toString());
        }
    }

    final void compositePendingTextOverlay(int param0) {
        int[] var2_ref_int__ = null;
        int var3 = 0;
        int var4 = 0;
        if (this.field_e) {
          var2_ref_int__ = SoftwareRasterizer.field_l;
          var3 = SoftwareRasterizer.field_e;
          var4 = SoftwareRasterizer.field_j;
          SoftwareRasterizer.saveClip(this.field_a);
          this.field_h.bindAsRenderTarget();
          AnimatedMenuBackdrop.outlineOverlayTextRegion((byte) 41, 0, 640, 480, 0);
          SoftwareRasterizer.setRasterBuffer(var2_ref_int__, var3, var4);
          SoftwareRasterizer.restoreClip(this.field_a);
          this.field_h.draw(0, 0);
          this.field_h.bindAsRenderTarget();
          SoftwareRasterizer.clearRaster();
          TextLayout.field_g.setAsRasterTarget(-39);
          this.field_e = false;
        }
        int var2 = -117 % ((30 - param0) / 60);
    }

    final static void initializeLobbyInterface(String[] args, byte[] param1, int[] param2, String[][] param3, IndexedSprite[] param4, Archive param5, Archive param6, byte param7, Sprite[][] param8, String[][] param9, Archive param10, int param11, byte[] param12, Sprite[][] param13, int param14, int[] param15, boolean param16) {
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        StringBuilder stackIn_38_1 = null;
        String stackIn_39_2 = null;
        StringBuilder stackIn_41_1 = null;
        String stackIn_42_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var17 = null;
        int[] var18 = null;
        String[] var19 = null;
        try {
          var19 = (String[]) null;
          IconLabelWidget.configureLobbyInterfaceResources(param14, param9, param5, (byte) 58, param11, param1, param13, param3, args, param12, (String[]) null, param8, param10, param6, param2, 1, param16, param4, param15);
          if (param7 != -42) {
            var18 = (int[]) null;
            RasterTextOverlay.initializeLobbyInterface((String[]) null, (byte[]) null, (int[]) null, (String[][]) null, (IndexedSprite[]) null, (Archive) null, (Archive) null, (byte) -38, (Sprite[][]) null, (String[][]) null, (Archive) null, 49, (byte[]) null, (Sprite[][]) null, 77, (int[]) null, true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var17 = decompiledCaughtException;
          stackIn_5_0 = var17;
          stackIn_5_1 = new StringBuilder().append("wn.N(");
          if (args == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          stackIn_8_1 = ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param4 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',');
          if (param5 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param6 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',');
          if (param9 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',');
          if (param10 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          stackIn_35_1 = ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param11).append(',');
          if (param12 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          stackIn_38_1 = ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',');
          if (param13 == null) {
            stackIn_39_2 = "null";
          } else {
            stackIn_39_2 = "{...}";
          }
          stackIn_41_1 = ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(',').append(param14).append(',');
          if (param15 == null) {
            stackIn_42_2 = "null";
          } else {
            stackIn_42_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_41_1).append(stackIn_42_2).append(',').append(param16).append(')').toString());
        }
    }

    final int measureTextWidth(int param0, String param1) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 1) {
            stackIn_4_0 = this.field_f.stringWidth(param1);
            return stackIn_4_0;
          }
          stackIn_2_0 = -4;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("wn.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final void renderRightAlignedText(int param0, int param1, int param2, int param3, int param4, String param5) {
        try {
          this.renderTextToOverlay(param2, (byte) 52, param4, param0 - this.field_f.stringWidth(param5), param5, param3);
          if (param1 >= -7) {
            String var8 = (String) null;
            this.renderRightAlignedText(123, 84, -103, 23, -80, (String) null);
          }
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "wn.H(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    final static void initializeSocialListContainers(int param0, UiPanel param1, UiPanel param2) {
        try {
          if (param1.field_M == null) {
            param1.field_M = new IntrusiveDeque();
          }
          if (param2.field_M == null) {
            param2.field_M = new IntrusiveDeque();
          }
          if (SlopeMagnitudeTextureFilter.field_A == null) {
            SlopeMagnitudeTextureFilter.field_A = new SecondaryNodeHashTable(64);
          }
          if (param0 >= -43) {
            RasterTextOverlay.updateClosingChatPanel(-19);
          }
          if (QuickChatPhraseArchive.field_g == null) {
            QuickChatPhraseArchive.field_g = new SecondaryNodeHashTable(64);
          }
          DisplayNameSuggestionSupport.field_d = param2.field_M;
          PlayerListAndMusicLoadingResources.field_a = param1.field_M;
          LobbyConnectionState.clearLobbySessionState((byte) -22);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "wn.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void renderTextAlignedByWidthDivisor(String param0, int param1, int param2, int param3, int param4, int param5) {
        try {
          this.renderTextToOverlay(param1, (byte) 115, param2, param3 - this.field_f.stringWidth(param0) / param5, param0, param4);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "wn.J(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final static boolean containsCurrentPasswordIgnoringCase(String param0, int param1) {
        RuntimeException var2 = null;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null == CrossPatternTextureFilter.field_A) {
            return false;
          }
          if (param1 == 0) {
            stackIn_10_0 = !(param0.toLowerCase().indexOf(CrossPatternTextureFilter.field_A.toLowerCase()) < 0);
            return stackIn_10_0;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_13_0 = var2;
          stackIn_13_1 = new StringBuilder().append("wn.L(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void growOverlayTextOutline(int[] param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        int var9 = 0;
        param7--;
        while (param7 >= 0) {
          for (var9 = param6 - 1; var9 >= 0; var9--) {
            if (param0[param1] > 1) {
              param2 = param1 - 1;
              param3 = param1 + 1;
              param4 = param1 - SoftwareRasterizer.field_e;
              param5 = param1 + SoftwareRasterizer.field_e;
              if (param0[param4 + 1] == 0) {
                param0[param4 + 1] = 1;
              }
              if (param0[param5 + 1] == 0) {
                param0[param5 + 1] = 1;
              }
              if (param0[param4 - 1] == 0) {
                param0[param4 - 1] = 1;
              }
              if (param0[param5 - 1] == 0) {
                param0[param5 - 1] = 1;
              }
              if (param0[param2] == 0) {
                param0[param2] = 1;
              }
              if (param0[param3] == 0) {
                param0[param3] = 1;
              }
              if (param0[param4] == 0) {
                param0[param4] = 1;
              }
              if (param0[param5] == 0) {
                param0[param5] = 1;
              }
              if (param0[param2 - 1] == 0) {
                param0[param2 - 1] = 1;
              }
              if (param0[param3 + 1] == 0) {
                param0[param3 + 1] = 1;
              }
              if (param0[param4 - SoftwareRasterizer.field_e] == 0) {
                param0[param4 - SoftwareRasterizer.field_e] = 1;
              }
              if (param0[param5 + SoftwareRasterizer.field_e] == 0) {
                param0[param5 + SoftwareRasterizer.field_e] = 1;
              }
            }
            param1++;
          }
          param1 = param1 + param8;
          param7--;
        }
    }

    final static int pollAccountCreationProtocol(boolean param0, int param1, AccountFormValue param2, int param3, String param4, boolean param5, AccountFormValue param6) {
        int var12 = 0;
        int stackIn_5_0 = 0;
        PacketBuffer stackIn_16_0 = null;
        int stackIn_16_1 = 0;
        String stackIn_17_2 = null;
        PacketBuffer stackIn_19_0 = null;
        int stackIn_19_1 = 0;
        String stackIn_20_2 = null;
        int stackIn_30_0 = 0;
        int stackIn_44_0 = 0;
        int stackIn_55_0 = 0;
        int stackIn_63_0 = 0;
        int stackIn_66_0 = 0;
        RuntimeException stackIn_69_0 = null;
        StringBuilder stackIn_69_1 = null;
        String stackIn_70_2 = null;
        StringBuilder stackIn_72_1 = null;
        String stackIn_73_2 = null;
        StringBuilder stackIn_75_1 = null;
        String stackIn_76_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        String var8 = null;
        int var9 = 0;
        String var9_ref_String = null;
        int var10 = 0;
        String var11_ref_String = null;
        int var11 = 0;
        int var13 = 0;
        String var14 = null;
        CharSequence var15 = null;
        int var10Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        var13 = Vertigo2.field_L ? 1 : 0;
        try {
          var14 = param2.getSubmittedText(param0);
          var8 = param6.getSubmittedText(param0);
          if (WeightedObjectCache.field_k == null &&
            !DisplayNameAndLobbySupport.pollGameConnectionRequest((byte) 116, false)) {
            stackIn_5_0 = -1;
            return stackIn_5_0;
          }
          if (RasterStateSnapshot.field_w == ProxyAuthenticationRequiredException.field_d) {
            MouseSnapshotSupport.field_a = null;
            LobbyRoom.field_Wb.position = 0;
            if (param4 == null) {
              UiWidget.field_x.position = 0;
              UiWidget.field_x.writeInt(IncomingGamePacketReader.field_r.nextInt(), 0);
              UiWidget.field_x.writeInt(IncomingGamePacketReader.field_r.nextInt(), 0);
              stackIn_16_0 = UiWidget.field_x;
              stackIn_16_1 = 684868900;
              if (!param2.shouldSubmitText(113)) {
                stackIn_17_2 = "";
              } else {
                stackIn_17_2 = var14;
              }
              ((PacketBuffer) (Object) stackIn_16_0).writeCircumfixedString(stackIn_16_1, stackIn_17_2);
              stackIn_19_0 = UiWidget.field_x;
              stackIn_19_1 = 684868900;
              if (param6.shouldSubmitText(75)) {
                stackIn_20_2 = var8;
              } else {
                stackIn_20_2 = "";
              }
              ((PacketBuffer) (Object) stackIn_19_0).writeCircumfixedString(stackIn_19_1, stackIn_20_2);
              LobbyRoom.field_Wb.writeByte(16, -53);
              LobbyRoom.field_Wb.position = LobbyRoom.field_Wb.position + 1;
              var9 = LobbyRoom.field_Wb.position;
              StatefulWidgetRenderer.appendEncryptedPacketPayload(ColorGradientTextureFilter.field_H, LobbyRoom.field_Wb, ConstantMonochromeTextureFilter.field_E, 12, UiWidget.field_x);
              LobbyRoom.field_Wb.patchByteLength((byte) -97, LobbyRoom.field_Wb.position - var9);
            } else {
              var9 = 0;
              if (param5) {
                var9 = var9 | 1;
              }
              UiWidget.field_x.position = 0;
              UiWidget.field_x.writeInt(IncomingGamePacketReader.field_r.nextInt(), 0);
              UiWidget.field_x.writeInt(IncomingGamePacketReader.field_r.nextInt(), 0);
              UiWidget.field_x.writeCircumfixedString(684868900, var14);
              UiWidget.field_x.writeCircumfixedString(684868900, var8);
              var15 = (CharSequence) ((Object) param4);
              UiWidget.field_x.writeCircumfixedString(684868900, KaleidoscopeTextureFilter.normalizeAsciiAccountName(-99, var15));
              UiWidget.field_x.writeShort(param1, -1783);
              UiWidget.field_x.writeByte(param3, 80);
              UiWidget.field_x.writeByte(var9, 100);
              LobbyRoom.field_Wb.writeByte(18, -93);
              LobbyRoom.field_Wb.position = LobbyRoom.field_Wb.position + 2;
              var10 = LobbyRoom.field_Wb.position;
              var11_ref_String = Bzip2State.readSavedAppletSettings(LoginPanel.getActiveApplet((byte) 74), (byte) 114);
              if (var11_ref_String == null) {
                var11_ref_String = "";
              }
              LobbyRoom.field_Wb.writeString((byte) 0, var11_ref_String);
              StatefulWidgetRenderer.appendEncryptedPacketPayload(ColorGradientTextureFilter.field_H, LobbyRoom.field_Wb, ConstantMonochromeTextureFilter.field_E, 12, UiWidget.field_x);
              LobbyRoom.field_Wb.patchShortLength((byte) -120, -var10 + LobbyRoom.field_Wb.position);
            }
            HorizontalGradientTextureFilter.flushGamePacketsAndSendKeepalive(106, -1);
            ProxyAuthenticationRequiredException.field_d = SecondaryNodeHashTable.field_b;
          }
          if (SecondaryNodeHashTable.field_b == ProxyAuthenticationRequiredException.field_d &&
            AccountNameLoginRequest.pollGamePacketBytes(1, (byte) -104)) {
            var9Lifetime1 = SoundCache.field_f.readUnsignedByte(-11);
            SoundCache.field_f.position = 0;
            if (var9Lifetime1 >= 100 &&
              var9Lifetime1 <= 105) {
              ProxyAuthenticationRequiredException.field_d = RandomAccessCacheFile.field_f;
              AgeValidator.field_m = new String[-100 + var9Lifetime1];
            } else {
              if (248 == var9Lifetime1) {
                CrossfadingMidiPcmStream.setAppletStartupMarker(LoginPanel.getActiveApplet((byte) -77), 11514);
                IconLabelWidget.field_Kb = BirthDateChatEnableForm.field_K;
                TileTextureFilter.closeGameServiceSocket((byte) 117);
                LobbyAndLoginResources.field_d = false;
                stackIn_30_0 = var9Lifetime1;
                return stackIn_30_0;
              }
              if (99 != var9Lifetime1) {
                SpriteSheetDecoder.field_f = var9Lifetime1;
                ProxyAuthenticationRequiredException.field_d = NumericDateInputWidget.field_O;
                LobbyLayoutAndPacketState.field_b = -1;
              } else {
                AccountNameLoginRequest.pollGamePacketBytes(ArchiveNetworkClient.getSessionResponseLength(1), (byte) -104);
                MouseSnapshotSupport.field_a = new Boolean(CachedMaterialTextureSource.readAccountResponseFlag(SoundCache.field_f, 67));
                SoundCache.field_f.position = 0;
              }
            }
          }
          if (ProxyAuthenticationRequiredException.field_d == RandomAccessCacheFile.field_f) {
            var9Lifetime2 = 2;
            if (AccountNameLoginRequest.pollGamePacketBytes(var9Lifetime2, (byte) -104)) {
              var10Lifetime1 = SoundCache.field_f.readUnsignedShort((byte) -11);
              SoundCache.field_f.position = 0;
              if (AccountNameLoginRequest.pollGamePacketBytes(var10Lifetime1, (byte) -104)) {
                var11 = AgeValidator.field_m.length;
                for (var12 = 0; var12 < var11; var12++) {
                  AgeValidator.field_m[var12] = SoundCache.field_f.readCircumfixedString(true);
                }
                TileTextureFilter.closeGameServiceSocket((byte) -106);
                LobbyAndLoginResources.field_d = false;
                stackIn_44_0 = 100 + var11;
                return stackIn_44_0;
              }
            }
          }
          if (ProxyAuthenticationRequiredException.field_d == NumericDateInputWidget.field_O &&
            AccountResponseAndPendingRequests.pollVariableLengthGamePacket((byte) -72)) {
            if (255 != SpriteSheetDecoder.field_f) {
              IconLabelWidget.field_Kb = SoundCache.field_f.readString(128);
            } else {
              var9_ref_String = SoundCache.field_f.readNullableString(-116);
              if (var9_ref_String != null) {
                PendingIntegerArrayRequest.writeAppletSettingsCookie(var9_ref_String, -1, LoginPanel.getActiveApplet((byte) 106));
              }
            }
            TileTextureFilter.closeGameServiceSocket((byte) 95);
            LobbyAndLoginResources.field_d = false;
            stackIn_55_0 = SpriteSheetDecoder.field_f;
            return stackIn_55_0;
          }
          if (null == WeightedObjectCache.field_k) {
            if (LobbyAndLoginResources.field_d) {
              if (DraggableWidgetContainer.getElapsedConnectionMillis(false) <= 30000L) {
                IconLabelWidget.field_Kb = BirthDateValidationStatus.field_c;
              } else {
                IconLabelWidget.field_Kb = ChatPacketAndOverlaySupport.field_m;
              }
              LobbyAndLoginResources.field_d = false;
              stackIn_63_0 = 249;
              return stackIn_63_0;
            }
            var9Lifetime3 = DisplayMode.field_d;
            DisplayMode.field_d = DisplayNameSelectionPanel.field_P;
            LobbyAndLoginResources.field_d = true;
            DisplayNameSelectionPanel.field_P = var9Lifetime3;
          }
          stackIn_66_0 = -1;
          return stackIn_66_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_69_0 = var7;
          stackIn_69_1 = new StringBuilder().append("wn.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_70_2 = "null";
          } else {
            stackIn_70_2 = "{...}";
          }
          stackIn_72_1 = ((StringBuilder) (Object) stackIn_69_1).append(stackIn_70_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_73_2 = "null";
          } else {
            stackIn_73_2 = "{...}";
          }
          stackIn_75_1 = ((StringBuilder) (Object) stackIn_72_1).append(stackIn_73_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_76_2 = "null";
          } else {
            stackIn_76_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_69_0), ((StringBuilder) (Object) stackIn_75_1).append(stackIn_76_2).append(')').toString());
        }
    }

    final void renderWrappedTextToOverlay(int param0, int param1, String param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        int[] var16 = SoftwareRasterizer.field_l;
        int[] var15 = var16;
        int[] var14 = var15;
        int[] var11 = var14;
        int var12 = SoftwareRasterizer.field_e;
        int var13 = SoftwareRasterizer.field_j;
        SoftwareRasterizer.saveClip(this.field_a);
        this.field_h.bindAsRenderTarget();
        if (param6 != 1) {
          return;
        }
        try {
          SoftwareRasterizer.restoreClip(this.field_a);
          this.field_f.drawParagraph(param2, param5, param4, param7, param3, param9, param1, param0, param8, this.field_f.field_D + 4);
          SoftwareRasterizer.setRasterBuffer(var16, var12, var13);
          SoftwareRasterizer.restoreClip(this.field_a);
          this.field_e = true;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "wn.M(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ')');
        }
    }

    RasterTextOverlay(BitmapFont param0) {
        try {
          this.field_f = param0;
          this.field_h = new Sprite(640, 480);
          this.field_k = param0.field_D;
          this.field_g = param0.field_t;
          this.field_c = param0.field_M;
          this.field_a = new int[4];
          this.field_j = param0.field_z;
          this.field_e = false;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "wn.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_i = "Cancel";
    }
}
