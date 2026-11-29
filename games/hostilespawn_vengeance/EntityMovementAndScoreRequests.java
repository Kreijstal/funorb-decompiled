/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EntityMovementAndScoreRequests extends IntrusiveNode {
    int field_j;
    int field_i;
    static byte[] field_h;
    static String field_m;
    static boolean[] field_k;
    static String field_n;
    static RgbSprite field_l;

    final static void writeAppletSessionCookie(String param0, java.applet.Applet param1, byte param2) {
        try {
          String var3 = null;
          String var4 = null;
          String var5 = null;
          RuntimeException stackIn_12_0 = null;
          StringBuilder stackIn_12_1 = null;
          String stackIn_13_2 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var3_ref = null;
          RuntimeException var3_ref2 = null;
          String var5Lifetime1;
          String var5Lifetime2;
          String var5Lifetime3;
          String var5Lifetime4;
          try {
            NineSliceFrame.field_c = param0;
            try {
              var3 = param1.getParameter("cookieprefix");
              var5 = var3;
              var5Lifetime1 = var3;
              var4 = param1.getParameter("cookiehost");
              var5Lifetime2 = var4;
              var5Lifetime3 = var4;
              if (param2 <= 47) {
                return;
              }
              var5Lifetime4 = var3 + "session=" + param0 + "; version=1; path=/; domain=" + var4;
              if (param0.length() == 0) {
                var5Lifetime4 = var5Lifetime4 + "; Expires=Thu, 01-Jan-1970 00:00:00 GMT; Max-Age=0";
              }
              JavaScriptBridge.evaluate(param1, 17467, "document.cookie=\"" + var5Lifetime4 + "\"");
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3_ref = decompiledCaughtException;
            }
            MembershipExpansionPanel.updateBrowserNavigationLinks(23148, param1);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var3_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_12_0 = var3_ref2;
            stackIn_12_1 = new StringBuilder().append("qj.D(");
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
            throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static RememberedLoginMethod readRememberedLoginMethod(java.applet.Applet param0, byte param1) {
        String var2 = null;
        RuntimeException var2_ref = null;
        RememberedLoginMethod[] var3 = null;
        int var4 = 0;
        RememberedLoginMethod var5 = null;
        int var6 = 0;
        RememberedLoginMethod stackIn_3_0 = null;
        RememberedLoginMethod stackIn_10_0 = null;
        RememberedLoginMethod stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = HostileSpawn.field_I ? 1 : 0;
        try {
          var2 = ArchiveRequest.getCookieValue(param0, "jagex-last-login-method", 0);
          if (var2 == null) {
            stackIn_3_0 = MidiPcmStream.field_S;
            return stackIn_3_0;
          }
          var3 = ProgressDialog.listRememberedLoginMethods(274);
          if (param1 > -29) {
            field_l = (RgbSprite) null;
          }
          var4 = 0;
          while (true) {
            if (var4 >= var3.length) {
              stackIn_13_0 = MidiPcmStream.field_S;
              return stackIn_13_0;
            }
            var5 = var3[var4];
            if (!var5.matchesValue(0, var2)) {
              var4++;
              continue;
            }
            break;
          }
          stackIn_10_0 = var5;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_16_0 = var2_ref;
          stackIn_16_1 = new StringBuilder().append("qj.F(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void resendPendingHighscoreRequests(byte param0, int param1) {
        int var3 = 0;
        PendingScoreSubmission var4 = null;
        PendingHighscoreLookup var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = HostileSpawn.field_I ? 1 : 0;
        try {
          var4 = (PendingScoreSubmission) (LoginPanelAndScoreState.field_a.beginForward(-48));
          while (var4 != null) {
            CanvasInputAndScoreSubmissionSupport.writeHighscoreSubmission(var4, param1, 70);
            var4 = (PendingScoreSubmission) (LoginPanelAndScoreState.field_a.nextForward(12684));
          }
          if (param0 != -21) {
            field_k = (boolean[]) null;
          }
          var5 = (PendingHighscoreLookup) (AudioPresetFader.field_p.beginForward(-41));
          while (var5 != null) {
            MissionSelectionAndResourceAccess.writeLeaderboardRequest(param1, var5, 746037954);
            var5 = (PendingHighscoreLookup) (AudioPresetFader.field_p.nextForward(12684));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2), "qj.C(" + param0 + ',' + param1 + ')');
        }
    }

    final static BinaryBitmapFont loadBinaryBitmapFont(ResourceArchive param0, ResourceArchive param1, int param2, int param3, int param4) {
        RuntimeException var5 = null;
        java.applet.Applet var6 = null;
        Object stackIn_4_0 = null;
        BinaryBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != -1) {
            var6 = (java.applet.Applet) null;
            EntityMovementAndScoreRequests.readRememberedLoginMethod((java.applet.Applet) null, (byte) 22);
          }
          if (MissionSelectionAndResourceAccess.decodeSpriteSheetFromArchive(2884, param1, param4, param3)) {
            stackIn_6_0 = ScrollableMenuPane.buildBitmapFontFromDecodedSprites(-5427, param0.getFile(false, param3, param4));
            return stackIn_6_0;
          }
          stackIn_4_0 = null;
          return (BinaryBitmapFont) (stackIn_4_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("qj.B(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void readPackedPlayerStatistics(PacketBuffer param0, byte param1) {
        int var2_int = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        try {
          ByteArrayPoolSupport.field_a = param0.readUnsignedShort(8) << 5;
          var2_int = param0.readUnsignedByte(32270);
          AwtRasterBuffer.field_g = (7 & var2_int) << 18;
          ByteArrayPoolSupport.field_a = ByteArrayPoolSupport.field_a + (var2_int >> 3);
          AwtRasterBuffer.field_g = AwtRasterBuffer.field_g + (param0.readUnsignedShort(8) << 2);
          var2_intLifetime1 = param0.readUnsignedByte(32270);
          AwtRasterBuffer.field_g = AwtRasterBuffer.field_g + (var2_intLifetime1 >> 6);
          AlphaWidgetContainer.field_J = var2_intLifetime1 << 15 & 2064384;
          AlphaWidgetContainer.field_J = AlphaWidgetContainer.field_J + (param0.readUnsignedByte(32270) << 7);
          if (param1 != -12) {
            PacketBuffer var3 = (PacketBuffer) null;
            EntityMovementAndScoreRequests.readPackedPlayerStatistics((PacketBuffer) null, (byte) -75);
          }
          var2_intLifetime2 = param0.readUnsignedByte(32270);
          AlphaWidgetContainer.field_J = AlphaWidgetContainer.field_J + (var2_intLifetime2 >> 1);
          AccountRequestIdentifier.field_e = (var2_intLifetime2 & 1) << 16;
          AccountRequestIdentifier.field_e = AccountRequestIdentifier.field_e + param0.readUnsignedShort(8);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "qj.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_n = null;
        if (param0 != -13206) {
          return;
        }
        field_k = null;
        field_l = null;
        field_h = null;
        field_m = null;
    }

    final static void updateMissionEntityMovement(int param0, int param1, GridPoint param2, GridPoint param3) {
        int stackIn_5_0 = 0;
        int stackIn_11_0 = 0;
        RuntimeException stackIn_36_0 = null;
        StringBuilder stackIn_36_1 = null;
        String stackIn_37_2 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        WorldEntity var5 = null;
        GridPoint var6 = null;
        WorldEntity var7 = null;
        GridPoint var8 = null;
        SubtilePosition var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        try {
          var4_int = AccountSessionSnapshot.field_a.field_d;
          var5 = TextHotspotBounds.field_m[0];
          var6 = var5.field_j;
          var7 = TextHotspotBounds.field_m[param1];
          var8 = var7.field_j;
          var9 = var7.field_l;
          if (param0 > -87) {
            field_m = (String) null;
          }
          var10 = var8.getClampedTileIndex(-4);
          stackIn_5_0 = (ResizableModalDialog.field_R > 0) ? 0 : 1;
          var11 = stackIn_5_0;
          if (var11 != 0) {
            stackIn_11_0 = (ScoreLookupAndRoutefindingState.field_c[var10] > 0) ? 1 : 0;
          } else {
            stackIn_11_0 = 0;
          }
          var12 = stackIn_11_0;
          var15 = var7.getMovementSpeed(3, var12 != 0);
          var16 = var7.field_E;
          var14 = (int)(24.0 * (-var9.field_a + ((double)(-var8.field_g) + (var5.field_l.field_a + (double)var6.field_g))));
          var17 = var7.field_r;
          var13 = (int)(24.0 * ((double)var6.field_e + var5.field_l.field_f - (double)var8.field_e - var9.field_f));
          if (1 == FullscreenFocusCanvas.field_d) {
            return;
          }
          if (ModalDialog.field_L > -1 &&
            10 > ModalDialog.field_L) {
            return;
          }
          if (var7.field_i == 27) {
            if (0 >= var7.field_I) {
              var7.field_I = 0;
              if (var7.field_s) {
                StartupAudioAndSamplePlayback.playSoundEffect(1, MeshFaceBucketsAndSoundEffects.field_c, 27, true);
              }
              var7.field_s = false;
            } else {
              if (var7.field_x == var7.field_I) {
                var7.field_s = true;
              }
            }
            if (!var7.field_s) {
              var17 = var17 * 8;
              var7.field_I = var7.field_I + 1;
            }
            if (var7.field_L > 0) {
              var7.field_I = var7.field_x;
              var7.field_L = var7.field_L - 1;
            }
          }
          if (1 == FieldValidationStatus.field_c &&
            -1 == MissionSelectionAndResourceAccess.field_c) {
            return;
          }
          DelayedPacket.updateEnemyCombatBehavior(var17, var16, var8, var11 != 0, var9, param3, var15, 6, var12 != 0, var7, var4_int, var13, var10, 81, 8, var14, var6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_36_0 = var4;
          stackIn_36_1 = new StringBuilder().append("qj.N(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_37_2 = "null";
          } else {
            stackIn_37_2 = "{...}";
          }
          stackIn_39_1 = ((StringBuilder) (Object) stackIn_36_1).append(stackIn_37_2).append(',');
          if (param3 == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_36_0), ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(')').toString());
        }
    }

    final static SocketFactory createProxySocketFactory(int param0, String param1, int param2) {
        ProxySocketFactory var3 = null;
        RuntimeException var3_ref = null;
        ProxySocketFactory stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 27) {
            field_m = (String) null;
          }
          var3 = new ProxySocketFactory();
          ((SocketFactory) ((Object) var3)).field_b = param2;
          ((SocketFactory) ((Object) var3)).field_a = param1;
          stackIn_3_0 = var3;
          return (SocketFactory) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("qj.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    private EntityMovementAndScoreRequests() throws Throwable {
        throw new Error();
    }

    static {
        field_m = "Enter a password for this account. Try to pick a strong password that can't easily be guessed.";
        field_n = "The account name you use to access RuneScape and other Jagex.com games";
    }
}
