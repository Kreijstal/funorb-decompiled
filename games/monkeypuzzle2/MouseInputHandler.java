/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseInputHandler implements java.awt.event.MouseListener, java.awt.event.MouseMotionListener, java.awt.event.FocusListener {
    static String[] field_c;
    static Sprite[] field_a;
    static int field_b;

    final static void queueAccountDialogAction(int param0, boolean param1) {
        VineDistanceConstraint.field_f = param0;
        if (!param1) {
          String var3 = (String) null;
          MouseInputHandler.pollAccountDetailsOrRegistration(-59, (AccountFormTextValue) null, -21, false, (AccountFormTextValue) null, 19, (String) null);
        }
    }

    public final synchronized void mouseExited(java.awt.event.MouseEvent param0) {
        try {
          if (UiWidget.field_n != null) {
            BeveledTextWidget.field_s = 0;
            CacheValueEntry.field_k = -1;
            ArchiveRetryAndInputState.field_b = -1;
            RasterCanvasAndPointerSupport.field_b = true;
          }
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "qh.mouseExited(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mouseMoved(java.awt.event.MouseEvent param0) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != UiWidget.field_n) {
            BeveledTextWidget.field_s = 0;
            CacheValueEntry.field_k = param0.getX();
            ArchiveRetryAndInputState.field_b = param0.getY();
            RasterCanvasAndPointerSupport.field_b = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("qh.mouseMoved(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 8) {
          return;
        }
        field_c = null;
        field_a = null;
    }

    public final synchronized void mouseEntered(java.awt.event.MouseEvent param0) {
        try {
          if (null != UiWidget.field_n) {
            BeveledTextWidget.field_s = 0;
            CacheValueEntry.field_k = param0.getX();
            ArchiveRetryAndInputState.field_b = param0.getY();
            RasterCanvasAndPointerSupport.field_b = true;
          }
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "qh.mouseEntered(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mouseDragged(java.awt.event.MouseEvent param0) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (UiWidget.field_n != null) {
            BeveledTextWidget.field_s = 0;
            CacheValueEntry.field_k = param0.getX();
            ArchiveRetryAndInputState.field_b = param0.getY();
            RasterCanvasAndPointerSupport.field_b = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("qh.mouseDragged(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static int pollAccountDetailsOrRegistration(int param0, AccountFormTextValue param1, int param2, boolean param3, AccountFormTextValue param4, int param5, String param6) {
        int var12 = 0;
        int stackIn_8_0 = 0;
        PacketBuffer stackIn_19_0 = null;
        String stackIn_20_1 = null;
        PacketBuffer stackIn_22_0 = null;
        String stackIn_23_1 = null;
        int stackIn_34_0 = 0;
        int stackIn_48_0 = 0;
        int stackIn_57_0 = 0;
        int stackIn_65_0 = 0;
        int stackIn_68_0 = 0;
        RuntimeException stackIn_71_0 = null;
        StringBuilder stackIn_71_1 = null;
        String stackIn_72_2 = null;
        StringBuilder stackIn_74_1 = null;
        String stackIn_75_2 = null;
        StringBuilder stackIn_77_1 = null;
        String stackIn_78_2 = null;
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
        String var11_ref_StringLifetime1;
        String var11_ref_StringLifetime2;
        String var11_ref_StringLifetime3;
        String var11_ref_StringLifetime4;
        int var10Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        var13 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param2 != -1) {
            field_a = (Sprite[]) null;
          }
          var14 = param4.getText((byte) -93);
          var11_ref_String = var14;
          var11_ref_StringLifetime1 = var14;
          var8 = param1.getText((byte) -77);
          var11_ref_StringLifetime2 = var8;
          var11_ref_StringLifetime3 = var8;
          if (null == IsaacRandom.field_g &&
            !GameSocketAndFontSupport.pollGameSocketConnection(-123, false)) {
            stackIn_8_0 = -1;
            return stackIn_8_0;
          }
          if (WidgetStyleProperties.field_r == TooltipAndWidgetTheme.field_h) {
            LoginCredentials.field_b = null;
            SectorCacheStore.field_c.position = 0;
            if (param6 == null) {
              RasterAndAppletSupport.field_a.position = 0;
              RasterAndAppletSupport.field_a.writeInt(-803539344, QuickChatPhraseDefinition.field_l.nextInt());
              RasterAndAppletSupport.field_a.writeInt(-803539344, QuickChatPhraseDefinition.field_l.nextInt());
              stackIn_19_0 = RasterAndAppletSupport.field_a;
              if (!param4.shouldIncludeText(0)) {
                stackIn_20_1 = "";
              } else {
                stackIn_20_1 = var14;
              }
              ((PacketBuffer) (Object) stackIn_19_0).writePrefixedString(stackIn_20_1, -84);
              stackIn_22_0 = RasterAndAppletSupport.field_a;
              if (!param1.shouldIncludeText(0)) {
                stackIn_23_1 = "";
              } else {
                stackIn_23_1 = var8;
              }
              ((PacketBuffer) (Object) stackIn_22_0).writePrefixedString(stackIn_23_1, 116);
              SectorCacheStore.field_c.writeByte(16, param2 - 49151);
              SectorCacheStore.field_c.position = SectorCacheStore.field_c.position + 1;
              var9 = SectorCacheStore.field_c.position;
              IntroAndAchievementSupport.appendEncryptedAccountBuffer(AccountNameEncodingAndStartupState.field_a, RadialSelectorWidget.field_F, (byte) 113, SectorCacheStore.field_c, RasterAndAppletSupport.field_a);
              SectorCacheStore.field_c.backpatchByteLength(SectorCacheStore.field_c.position - var9, (byte) -114);
            } else {
              var9 = 0;
              RasterAndAppletSupport.field_a.position = 0;
              if (param3) {
                var9 = var9 | 1;
              }
              RasterAndAppletSupport.field_a.writeInt(-803539344, QuickChatPhraseDefinition.field_l.nextInt());
              RasterAndAppletSupport.field_a.writeInt(param2 ^ 803539343, QuickChatPhraseDefinition.field_l.nextInt());
              RasterAndAppletSupport.field_a.writePrefixedString(var14, param2 ^ 103);
              RasterAndAppletSupport.field_a.writePrefixedString(var8, -64);
              var15 = (CharSequence) ((Object) param6);
              RasterAndAppletSupport.field_a.writePrefixedString(AccountNameAndNoticeHitTesting.normalizeRegistrationPassword(var15, 20), 122);
              RasterAndAppletSupport.field_a.writeShort(param0, 127);
              RasterAndAppletSupport.field_a.writeByte(param5, param2 - 49151);
              RasterAndAppletSupport.field_a.writeByte(var9, -49152);
              SectorCacheStore.field_c.writeByte(18, param2 - 49151);
              SectorCacheStore.field_c.position = SectorCacheStore.field_c.position + 2;
              var10 = SectorCacheStore.field_c.position;
              var11_ref_StringLifetime4 = UnderlinedLinkPainter.readSavedAppletSettings(WidgetStyleProperties.getActiveApplet(false), (byte) -89);
              if (var11_ref_StringLifetime4 == null) {
                var11_ref_StringLifetime4 = "";
              }
              SectorCacheStore.field_c.writeString(param2 + 69, var11_ref_StringLifetime4);
              IntroAndAchievementSupport.appendEncryptedAccountBuffer(AccountNameEncodingAndStartupState.field_a, RadialSelectorWidget.field_F, (byte) -112, SectorCacheStore.field_c, RasterAndAppletSupport.field_a);
              SectorCacheStore.field_c.backpatchShortLength(6903, SectorCacheStore.field_c.position - var10);
            }
            SocketConnector.flushGamePackets((byte) -71, -1);
            TooltipAndWidgetTheme.field_h = SecondaryNodeHashTable.field_e;
          }
          if (SecondaryNodeHashTable.field_e == TooltipAndWidgetTheme.field_h &&
            MonkeyPuzzleGame.pollIncomingBytes(1, true)) {
            var9Lifetime1 = MonkeyPuzzle2.field_D.readUnsignedByte((byte) 114);
            MonkeyPuzzle2.field_D.position = 0;
            if (var9Lifetime1 >= 100 &&
              105 >= var9Lifetime1) {
              NameSuggestionsPanel.field_E = new String[-100 + var9Lifetime1];
              TooltipAndWidgetTheme.field_h = MonkeyPuzzle2.field_C;
            } else {
              if (var9Lifetime1 == 248) {
                DelayedIncomingPacket.setAppletStartupMarker((byte) 99, WidgetStyleProperties.getActiveApplet(false));
                ImageProducerRasterBuffer.field_n = RichTextLayout.field_q;
                PacketBuffer.closeGameSocket(-1);
                DequeCursor.field_e = false;
                stackIn_34_0 = var9Lifetime1;
                return stackIn_34_0;
              }
              if (var9Lifetime1 == 99) {
                MonkeyPuzzleGame.pollIncomingBytes(VineDistanceConstraint.getEmailAvailabilityPayloadLength((byte) 57), true);
                LoginCredentials.field_b = new Boolean(NetworkGameClient.readBooleanByte((byte) 122, MonkeyPuzzle2.field_D));
                MonkeyPuzzle2.field_D.position = 0;
              } else {
                TooltipAndWidgetTheme.field_h = SceneDistortionAndSpriteSupport.field_d;
                TextAccountCredentials.field_f = -1;
                RadixParsingAndLoginState.field_a = var9Lifetime1;
              }
            }
          }
          if (MonkeyPuzzle2.field_C == TooltipAndWidgetTheme.field_h) {
            var9Lifetime2 = 2;
            if (MonkeyPuzzleGame.pollIncomingBytes(var9Lifetime2, true)) {
              var10Lifetime1 = MonkeyPuzzle2.field_D.readUnsignedShort(17277);
              MonkeyPuzzle2.field_D.position = 0;
              if (MonkeyPuzzleGame.pollIncomingBytes(var10Lifetime1, true)) {
                var11 = NameSuggestionsPanel.field_E.length;
                for (var12 = 0; var11 > var12; var12++) {
                  NameSuggestionsPanel.field_E[var12] = MonkeyPuzzle2.field_D.readPrefixedString((byte) 93);
                }
                PacketBuffer.closeGameSocket(-1);
                DequeCursor.field_e = false;
                stackIn_48_0 = 100 + var11;
                return stackIn_48_0;
              }
            }
          }
          if (TooltipAndWidgetTheme.field_h == SceneDistortionAndSpriteSupport.field_d &&
            VineDistanceConstraint.pollVariableLengthPacket(true)) {
            if (RadixParsingAndLoginState.field_a != 255) {
              ImageProducerRasterBuffer.field_n = MonkeyPuzzle2.field_D.readString(-1);
            } else {
              var9_ref_String = MonkeyPuzzle2.field_D.readNullableString(-1185292952);
              if (var9_ref_String != null) {
                HuffmanDecoder.writeAppletSettingsCookie(var9_ref_String, (byte) -108, WidgetStyleProperties.getActiveApplet(false));
              }
            }
            PacketBuffer.closeGameSocket(param2 ^ 0);
            DequeCursor.field_e = false;
            stackIn_57_0 = RadixParsingAndLoginState.field_a;
            return stackIn_57_0;
          }
          if (IsaacRandom.field_g == null) {
            if (DequeCursor.field_e) {
              if (PendingIntegerRecordWrite.getGameSocketIdleMillis(114) > 30000L) {
                ImageProducerRasterBuffer.field_n = ModalDialogHost.field_E;
              } else {
                ImageProducerRasterBuffer.field_n = AccountNameAvailabilityValidator.field_p;
              }
              DequeCursor.field_e = false;
              stackIn_65_0 = 249;
              return stackIn_65_0;
            }
            var9Lifetime3 = IntrusiveNodeHashTable.field_g;
            IntrusiveNodeHashTable.field_g = BufferedSocket.field_m;
            DequeCursor.field_e = true;
            BufferedSocket.field_m = var9Lifetime3;
          }
          stackIn_68_0 = -1;
          return stackIn_68_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_71_0 = var7;
          stackIn_71_1 = new StringBuilder().append("qh.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_72_2 = "null";
          } else {
            stackIn_72_2 = "{...}";
          }
          stackIn_74_1 = ((StringBuilder) (Object) stackIn_71_1).append(stackIn_72_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_75_2 = "null";
          } else {
            stackIn_75_2 = "{...}";
          }
          stackIn_77_1 = ((StringBuilder) (Object) stackIn_74_1).append(stackIn_75_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_78_2 = "null";
          } else {
            stackIn_78_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_71_0), ((StringBuilder) (Object) stackIn_77_1).append(stackIn_78_2).append(')').toString());
        }
    }

    final static void appendBoundedChatHistory(ChatMessage param0, int param1) {
        int dupTemp$3 = 0;
        int dupTemp$0 = 0;
        int var3 = 0;
        int incrementValue$2 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var5 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          for (var2_int = 0; var2_int < 3; var2_int++) {
            MouseAndClearanceState.field_d[var2_int] = 0;
          }
          for (var2_intLifetime1 = 0; CompressedChatTextSupport.field_c > var2_intLifetime1; var2_intLifetime1++) {
            if (ProxyAuthenticationRequiredException.field_e[var2_intLifetime1].field_i == param0.field_i) {
              dupTemp$3 = ProxyAuthenticationRequiredException.field_e[var2_intLifetime1].getChatMessageRetentionPriority(2147483647);
              MouseAndClearanceState.field_d[dupTemp$3] = MouseAndClearanceState.field_d[dupTemp$3] + 1;
            }
          }
          dupTemp$0 = param0.getChatMessageRetentionPriority(2147483647);
          MouseAndClearanceState.field_d[dupTemp$0] = MouseAndClearanceState.field_d[dupTemp$0] + 1;
          var2_intLifetime2 = 0;
          for (var3 = 0; CompressedChatTextSupport.field_c > var3; var3++) {
            boolean decompiledFrameRemainder0 = true;
            if (~param0.field_i == ~ProxyAuthenticationRequiredException.field_e[var3].field_i) {
              var4 = ProxyAuthenticationRequiredException.field_e[var3].getChatMessageRetentionPriority(2147483647);
              if (DiskCacheWorker.field_g < MouseAndClearanceState.field_d[var4]) {
                MouseAndClearanceState.field_d[var4] = MouseAndClearanceState.field_d[var4] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              incrementValue$2 = var2_intLifetime2;
              var2_intLifetime2++;
              ProxyAuthenticationRequiredException.field_e[incrementValue$2] = ProxyAuthenticationRequiredException.field_e[var3];
            }
          }
          CompressedChatTextSupport.field_c = var2_intLifetime2;
          if (param1 != 6191) {
            field_b = -73;
          }
          fieldTemp$1 = CompressedChatTextSupport.field_c;
          CompressedChatTextSupport.field_c = CompressedChatTextSupport.field_c + 1;
          ProxyAuthenticationRequiredException.field_e[fieldTemp$1] = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_23_0 = var2;
          stackIn_23_1 = new StringBuilder().append("qh.B(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void mouseClicked(java.awt.event.MouseEvent param0) {
        try {
          if (param0.isPopupTrigger()) {
            param0.consume();
          }
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "qh.mouseClicked(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mousePressed(java.awt.event.MouseEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (UiWidget.field_n != null) {
            BeveledTextWidget.field_s = 0;
            AccountServiceResult.field_d = param0.getX();
            MouseAndClearanceState.field_a = param0.getY();
            ClientClockAndRandomSupport.correctedCurrentTimeMillis(0);
            if (!javax.swing.SwingUtilities.isRightMouseButton(param0)) {
              AchievementNoticeAndErrorSupport.field_g = 1;
              ArchiveConnectionSupport.field_a = 1;
            } else {
              AchievementNoticeAndErrorSupport.field_g = 2;
              ArchiveConnectionSupport.field_a = 2;
            }
            var2_int = param0.getModifiers();
            if ((8 & var2_int) != 0) {
            }
            RasterCanvasAndPointerSupport.field_b = true;
            if ((var2_int & 16) == 0) {
            }
            if ((4 & var2_int) != 0) {
            }
          }
          if (param0.isPopupTrigger()) {
            param0.consume();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_13_0 = var2;
          stackIn_13_1 = new StringBuilder().append("qh.mousePressed(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != UiWidget.field_n) {
            ArchiveConnectionSupport.field_a = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("qh.focusLost(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final synchronized void mouseReleased(java.awt.event.MouseEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (UiWidget.field_n != null) {
            BeveledTextWidget.field_s = 0;
            ArchiveConnectionSupport.field_a = 0;
            RasterCanvasAndPointerSupport.field_b = true;
            var2_int = param0.getModifiers();
            if ((8 & var2_int) != 0) {
            }
            if (0 != (16 & var2_int)) {
            }
            if ((var2_int & 4) != 0) {
            }
          }
          if (param0.isPopupTrigger()) {
            param0.consume();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("qh.mouseReleased(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    static {
        field_c = new String[]{null, "to discard it and<nbsp>continue.", "to discard it and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue."};
    }
}
