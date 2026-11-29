/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class InterfaceThemeAndRosterSupport {
    static IndexedSprite field_a;
    static int field_b;

    final static RgbSprite[] loadTrimmedNineSliceFramesByName(String param0, ResourceArchive param1, String param2, int param3) {
        RgbSprite[] var4 = null;
        RuntimeException var4_ref = null;
        RgbSprite[] stackIn_4_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = SocketArchiveNetworkClient.loadRgbSpriteFramesByName(param0, param1, -124, param2);
          var4[3].field_C = var4[3].field_w;
          var4[1].field_z = var4[1].field_y;
          var4[7].field_z = var4[7].field_y;
          if (param3 >= -14) {
            field_b = -117;
          }
          var4[5].field_C = var4[5].field_w;
          stackIn_4_0 = var4;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_8_0 = var4_ref;
          stackIn_8_1 = new StringBuilder().append("la.D(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearThemeSupportSprite(byte param0) {
        try {
          field_a = null;
          if (param0 != 0) {
            InterfaceThemeAndRosterSupport.configureMenuThemeFromSprites((BitmapFont) null, -9, true, -84, (byte) -88, -64, -25, (RgbSprite[]) null, 62, (RgbSprite[]) null, -111, 124, -88, -112, (BitmapFont) null, -41);
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "la.A(" + param0 + ')');
        }
    }

    final static void configureOverlayLayout(int param0, int param1, NineSliceFrame param2, int param3, NineSliceFrame param4, int param5) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          MusicPatch.field_h = param0;
          if (param1 != 2) {
            field_a = (IndexedSprite) null;
          }
          SecondaryNodeDeque.field_d = param5;
          ValidationIndicatorPainter.field_a = param2;
          ArchiveProvider.field_c = param4;
          LoginPanel.field_N = param3;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_8_0 = var6;
          stackIn_8_1 = new StringBuilder().append("la.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param5).append(')').toString());
        }
    }

    final static void configureMenuThemeFromSprites(BitmapFont param0, int param1, boolean param2, int param3, byte param4, int param5, int param6, RgbSprite[] param7, int param8, RgbSprite[] param9, int param10, int param11, int param12, int param13, BitmapFont param14, int param15) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var16 = null;
        try {
          SecondaryNodeHashTable.configureInterfaceTheme(param3, param10, ScriptFontResources.field_a, AccountCredentialValue.field_i, param11, param14, DequeWidgetContainer.field_E, 480, param5, new NineSliceFrame(param9), AchievementArtwork.field_d, new NineSliceFrame(param7), param0, ArchiveSourceManager.field_h, false, param15, param12, param13, param6, RankingQuery.field_h, param1);
          DropTargetWidgetContainer.showClientPopupMenu((byte) 49, param2, param8);
          if (param4 >= -36) {
            InterfaceThemeAndRosterSupport.handleContactRosterPacket(-76);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var16 = decompiledCaughtException;
          stackIn_6_0 = var16;
          stackIn_6_1 = new StringBuilder().append("la.F(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param8).append(',');
          if (param9 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param10).append(',').append(param11).append(',').append(param12).append(',').append(param13).append(',');
          if (param14 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param15).append(')').toString());
        }
    }

    final synchronized static long correctedCurrentTimeMillis(boolean param0) {
        long var1_long = 0L;
        RuntimeException var1 = null;
        long stackIn_8_0 = 0L;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            field_b = 108;
          }
          var1_long = System.currentTimeMillis();
          if (var1_long < ArchiveContainerDecoder.field_f) {
            StartupPresentation.field_b = StartupPresentation.field_b + (ArchiveContainerDecoder.field_f - var1_long);
          }
          ArchiveContainerDecoder.field_f = var1_long;
          stackIn_8_0 = StartupPresentation.field_b + var1_long;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1), "la.C(" + param0 + ')');
        }
    }

    final static void handleContactRosterPacket(int param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int stackIn_12_0 = 0;
        SocialContact stackIn_58_0 = null;
        int stackIn_58_1 = 0;
        SocialContact stackIn_58_2 = null;
        RuntimeException decompiledCaughtException = null;
        BitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3_int = 0;
        Object var3 = null;
        String var4_ref_String = null;
        int var4 = 0;
        SocialContact var5 = null;
        String var5_ref = null;
        String var6 = null;
        SocialContact var6_ref = null;
        String var7 = null;
        SocialContact var7_ref = null;
        int var8 = 0;
        Object var3Lifetime1;
        String var4_ref_StringLifetime1;
        var8 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var1 = LabeledWidgetContainer.field_N;
          var2 = var1.readUnsignedByte(31760);
          if (var2 == 0) {
            if (UiWidget.field_j == null) {
              UiWidget.field_j = new SecondaryNodeHashTable(128);
              ChatMessage.field_j = 0;
            }
            stackIn_12_0 = (var1.readUnsignedByte(31760) != 1) ? 0 : 1;
            var3_int = stackIn_12_0;
            var4_ref_String = var1.readString((byte) -100);
            if (var3_int != 0) {
              var1.readString((byte) -128);
            }
            var5 = PasswordValidator.findIgnoredContactByName(var4_ref_String, -122);
            var6 = var1.readString((byte) -79);
            var7 = DequeCursor.normalizeDisplayName(-77, (CharSequence) ((Object) var4_ref_String));
            if (null == var7) {
              var7 = var4_ref_String;
            }
            if (null == var5) {
              var5 = PasswordValidator.findIgnoredContactByName(var6, param0 - 115);
              if (var5 != null) {
                UiWidget.field_j.put((long)var7.hashCode(), param0 ^ -13, var5);
              }
            }
            if (var5 == null) {
              var5 = new SocialContact();
              UiWidget.field_j.put((long)var7.hashCode(), -25, var5);
              fieldTemp$0 = ChatMessage.field_j;
              ChatMessage.field_j = ChatMessage.field_j + 1;
              var5.field_tb = fieldTemp$0;
              PcmOutputWorker.field_g.addLast(var5, 255);
            }
            var5.field_V = var4_ref_String;
            return;
          }
          if (var2 != param0) {
            if (var2 == 2) {
              if (1 == ConnectionTimingSupport.field_v) {
                ConnectionTimingSupport.field_v = 2;
              }
              return;
            }
            if (var2 == 3) {
              if (ConnectionTimingSupport.field_v == 2) {
                ConnectionTimingSupport.field_v = 1;
              }
              return;
            }
            if (var2 != 4) {
              ArchiveNetworkClient.reportClientError((Throwable) null, "F1: " + ClientResourceFactories.formatInboundPacketDiagnostic(-56), 10);
              ClientSocketSupport.closeClientSocket((byte) 126);
              return;
            }
            ConnectionTimingSupport.field_v = 1;
            var3 = var1.readString((byte) -101);
            RankingAndProgressState.field_e = ((String) (var3)).intern();
            var4 = var1.readUnsignedByte(31760);
            LabeledWidgetContainer.unpackChatFilterSettings(var4, 57);
            return;
          }
          if (LevelProjectile.field_r == null) {
            LevelProjectile.field_r = new SecondaryNodeHashTable(128);
            ClientResourceFactories.field_f = 0;
          }
          var3Lifetime1 = var1.readString((byte) -34);
          if (((String) (var3Lifetime1)).equals("")) {
            var3Lifetime1 = null;
          }
          var4_ref_StringLifetime1 = var1.readString((byte) -29);
          var5_ref = var1.readString((byte) -118);
          var6_ref = DisplayNameSupport.findFriendByName(var4_ref_StringLifetime1, (byte) 67);
          if (var6_ref == null) {
            var6_ref = DisplayNameSupport.findFriendByName(var5_ref, (byte) 67);
            if (var6_ref != null) {
              LevelProjectile.field_r.put((long)DequeCursor.normalizeDisplayName(param0 + 116, (CharSequence) ((Object) var4_ref_StringLifetime1)).hashCode(), 126, var6_ref);
            }
          }
          if (null == var6_ref) {
            var6_ref = new SocialContact();
            LevelProjectile.field_r.put((long)DequeCursor.normalizeDisplayName(-30, (CharSequence) ((Object) var4_ref_StringLifetime1)).hashCode(), 124, var6_ref);
            fieldTemp$1 = ClientResourceFactories.field_f;
            ClientResourceFactories.field_f = ClientResourceFactories.field_f + 1;
            var6_ref.field_tb = fieldTemp$1;
            ClientOverlayState.field_a.addLast(var6_ref, 255);
          }
          if (null != var3Lifetime1) {
            var3Lifetime1 = ((String) (var3Lifetime1)).intern();
          }
          var6_ref.field_V = var4_ref_StringLifetime1;
          var6_ref.field_qb = (String) (var3Lifetime1);
          var6_ref.unlink(param0 - 16176);
          var7_ref = (SocialContact) (ClientOverlayState.field_a.beginForward(param0 ^ -11152));
          scanLoop1: while (true) {
            boolean decompiledFrameRemainder0 = true;
            if (var7_ref != null) {
              stackIn_58_0 = var7_ref;
              stackIn_58_1 = -95;
              stackIn_58_2 = var6_ref;
              decompiledFrameRemainder0 = (var8 == 0);
              if ((decompiledFrameRemainder0) &&
                (AwtRasterBuffer.shouldAdvancePastRosterEntryWithIntGuard(stackIn_58_0, stackIn_58_1, stackIn_58_2))) {
                var7_ref = (SocialContact) (ClientOverlayState.field_a.nextForward(0));
                continue;
              }
            }
            if (decompiledFrameRemainder0) {
              if (var7_ref == null) {
                break scanLoop1;
              }
              stackIn_58_0 = var6_ref;
              stackIn_58_1 = 16709;
              stackIn_58_2 = var7_ref;
            }
            ProgressDialog.insertNodeBefore(stackIn_58_0, stackIn_58_1, stackIn_58_2);
            if (var8 == 0) {
              return;
            }
            break;
          }
          ClientOverlayState.field_a.addLast(var6_ref, 255);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1_ref), "la.E(" + param0 + ')');
        }
    }

    static {
    }
}
