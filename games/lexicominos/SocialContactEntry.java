/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SocialContactEntry extends WidgetStyleProperties {
    String field_jb;
    int field_hb;
    static int field_db;
    static ResourceArchive field_eb;
    static int field_fb;
    static ResourceArchive field_gb;
    static String[] field_ib;
    static String field_kb;
    String field_R;

    final static int pollAccountRequest(int param0, int param1, AccountRequestValue param2, int param3, AccountRequestValue param4, String param5, boolean param6) {
        int var12 = 0;
        int stackIn_5_0 = 0;
        PacketBuffer stackIn_11_0 = null;
        int stackIn_11_1 = 0;
        String stackIn_12_2 = null;
        PacketBuffer stackIn_14_0 = null;
        int stackIn_14_1 = 0;
        String stackIn_15_2 = null;
        int stackIn_33_0 = 0;
        int stackIn_47_0 = 0;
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
        int var10Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        var13 = Lexicominos.field_L ? 1 : 0;
        try {
          var14 = param4.getText(25545);
          var8 = param2.getText(25545);
          if (null == DelegatingCanvas.field_b &&
            !ClientStateMarker.pollDirectSocketRequest(false, true)) {
            stackIn_5_0 = -1;
            return stackIn_5_0;
          }
          if (AgeValidator.field_m == RadialSelectorWidget.field_E) {
            SpriteGeometry.field_q.position = 0;
            NineSliceFrame.field_d = null;
            if (param5 != null) {
              var9 = 0;
              TileDropGraphBuilder.field_a.position = 0;
              if (param6) {
                var9 = var9 | 1;
              }
              TileDropGraphBuilder.field_a.writeInt(IndexedSpriteState.field_a.nextInt(), -32287);
              TileDropGraphBuilder.field_a.writeInt(IndexedSpriteState.field_a.nextInt(), -32287);
              TileDropGraphBuilder.field_a.writePrefixedString((byte) -38, var14);
              TileDropGraphBuilder.field_a.writePrefixedString((byte) -38, var8);
              var15 = (CharSequence) ((Object) param5);
              TileDropGraphBuilder.field_a.writePrefixedString((byte) -38, ImageProducerRasterBuffer.normalizeAsciiAccountIdentifier(var15, param3 + 30742));
              TileDropGraphBuilder.field_a.writeShort(param3 + 30884, param1);
              TileDropGraphBuilder.field_a.writeByte(param0, -1);
              TileDropGraphBuilder.field_a.writeByte(var9, param3 + 30761);
              SpriteGeometry.field_q.writeByte(18, -1);
              SpriteGeometry.field_q.position = SpriteGeometry.field_q.position + 2;
              var10 = SpriteGeometry.field_q.position;
              var11_ref_String = ArchiveSourceManager.readSavedAppletSettings(RichTextLayout.getHostApplet(param3 + 16715), (byte) -28);
              if (var11_ref_String == null) {
                var11_ref_String = "";
              }
              SpriteGeometry.field_q.writeTerminatedString(var11_ref_String, (byte) 0);
              EncryptedBufferWriter.writeEncryptedBuffer(ArchiveNetworkClient.field_m, SpriteGeometry.field_q, ContentTransitionDialog.field_T, (byte) 111, TileDropGraphBuilder.field_a);
              SpriteGeometry.field_q.backpatchShortLength(SpriteGeometry.field_q.position - var10, (byte) 26);
            } else {
              TileDropGraphBuilder.field_a.position = 0;
              TileDropGraphBuilder.field_a.writeInt(IndexedSpriteState.field_a.nextInt(), param3 ^ 1591);
              TileDropGraphBuilder.field_a.writeInt(IndexedSpriteState.field_a.nextInt(), -32287);
              stackIn_11_0 = TileDropGraphBuilder.field_a;
              stackIn_11_1 = -38;
              if (!param4.shouldIncludeValue(15738)) {
                stackIn_12_2 = "";
              } else {
                stackIn_12_2 = var14;
              }
              ((PacketBuffer) (Object) stackIn_11_0).writePrefixedString((byte) stackIn_11_1, stackIn_12_2);
              stackIn_14_0 = TileDropGraphBuilder.field_a;
              stackIn_14_1 = -38;
              if (param2.shouldIncludeValue(15738)) {
                stackIn_15_2 = var8;
              } else {
                stackIn_15_2 = "";
              }
              ((PacketBuffer) (Object) stackIn_14_0).writePrefixedString((byte) stackIn_14_1, stackIn_15_2);
              SpriteGeometry.field_q.writeByte(16, -1);
              SpriteGeometry.field_q.position = SpriteGeometry.field_q.position + 1;
              var9 = SpriteGeometry.field_q.position;
              EncryptedBufferWriter.writeEncryptedBuffer(ArchiveNetworkClient.field_m, SpriteGeometry.field_q, ContentTransitionDialog.field_T, (byte) 111, TileDropGraphBuilder.field_a);
              SpriteGeometry.field_q.backpatchByteLength(SpriteGeometry.field_q.position - var9, (byte) -128);
            }
            WhirlpoolHasher.flushGameSocketWrites(-1, param3 ^ 30761);
            AgeValidator.field_m = TextLayout.field_e;
          }
          if (param3 != -30762) {
            SocialContactEntry.releaseDeclaredStaticReferences(-12);
          }
          if (AgeValidator.field_m == TextLayout.field_e &&
            EmailLoginCredentials.pollIncomingBytes(1, 10343)) {
            var9Lifetime1 = IntroAnimationDecoder.field_a.readUnsignedByte(true);
            IntroAnimationDecoder.field_a.position = 0;
            if (var9Lifetime1 >= 100 &&
              var9Lifetime1 <= 105) {
              WordBoard.field_S = new String[var9Lifetime1 - 100];
              AgeValidator.field_m = GameMenuController.field_l;
            } else {
              if (var9Lifetime1 == 248) {
                ArchiveLoadStep.setAppletStartupMarker((byte) 108, RichTextLayout.getHostApplet(-14047));
                MusicPatch.field_p = IntHashTable.field_d;
                ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-88);
                CheckboxLabelPainter.field_p = false;
                stackIn_33_0 = var9Lifetime1;
                return stackIn_33_0;
              }
              if (var9Lifetime1 != 99) {
                EmailLoginCredentials.field_c = -1;
                ArchiveSourceManager.field_d = var9Lifetime1;
                AgeValidator.field_m = RichTextWidget.field_F;
              } else {
                EmailLoginCredentials.pollIncomingBytes(AsyncUrlDownload.getAccountBooleanReplySize(param3 ^ -19296), 10343);
                NineSliceFrame.field_d = new Boolean(PendingRankingRequest.readBooleanByte(IntroAnimationDecoder.field_a, 25444));
                IntroAnimationDecoder.field_a.position = 0;
              }
            }
          }
          if (AgeValidator.field_m == GameMenuController.field_l) {
            var9Lifetime2 = 2;
            if (EmailLoginCredentials.pollIncomingBytes(var9Lifetime2, 10343)) {
              var10Lifetime1 = IntroAnimationDecoder.field_a.readUnsignedShort(-1698573656);
              IntroAnimationDecoder.field_a.position = 0;
              if (EmailLoginCredentials.pollIncomingBytes(var10Lifetime1, 10343)) {
                var11 = WordBoard.field_S.length;
                for (var12 = 0; var12 < var11; var12++) {
                  WordBoard.field_S[var12] = IntroAnimationDecoder.field_a.readPrefixedString(0);
                }
                ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-36);
                CheckboxLabelPainter.field_p = false;
                stackIn_47_0 = 100 + var11;
                return stackIn_47_0;
              }
            }
          }
          if (RichTextWidget.field_F == AgeValidator.field_m &&
            NetworkArchiveRequest.pollPacketPayload(2)) {
            if (ArchiveSourceManager.field_d == 255) {
              var9_ref_String = IntroAnimationDecoder.field_a.readNullableString((byte) -49);
              if (var9_ref_String != null) {
                MouseWheelInput.writeAppletSettingsCookie(var9_ref_String, -11971, RichTextLayout.getHostApplet(-14047));
              }
            } else {
              MusicPatch.field_p = IntroAnimationDecoder.field_a.readString(false);
            }
            ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-85);
            CheckboxLabelPainter.field_p = false;
            stackIn_57_0 = ArchiveSourceManager.field_d;
            return stackIn_57_0;
          }
          if (null == DelegatingCanvas.field_b) {
            if (CheckboxLabelPainter.field_p) {
              if (ClientSocketTiming.getMillisSinceInboundActivity(-116) <= 30000L) {
                MusicPatch.field_p = ArchiveLoadStep.field_h;
              } else {
                MusicPatch.field_p = NetworkGameClient.field_t;
              }
              CheckboxLabelPainter.field_p = false;
              stackIn_65_0 = 249;
              return stackIn_65_0;
            }
            var9Lifetime3 = LogoMaterial.field_a;
            LogoMaterial.field_a = SingleChildWidgetContainer.field_y;
            SingleChildWidgetContainer.field_y = var9Lifetime3;
            CheckboxLabelPainter.field_p = true;
          }
          stackIn_68_0 = -1;
          return stackIn_68_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_71_0 = var7;
          stackIn_71_1 = new StringBuilder().append("hc.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_72_2 = "null";
          } else {
            stackIn_72_2 = "{...}";
          }
          stackIn_74_1 = ((StringBuilder) (Object) stackIn_71_1).append(stackIn_72_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_75_2 = "null";
          } else {
            stackIn_75_2 = "{...}";
          }
          stackIn_77_1 = ((StringBuilder) (Object) stackIn_74_1).append(stackIn_75_2).append(',');
          if (param5 == null) {
            stackIn_78_2 = "null";
          } else {
            stackIn_78_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_71_0), ((StringBuilder) (Object) stackIn_77_1).append(stackIn_78_2).append(',').append(param6).append(')').toString());
        }
    }

    final static PalettedBitmapFont loadCoverageBitmapFontById(byte param0, ResourceArchive param1, ResourceArchive param2, int param3, int param4) {
        RuntimeException var5 = null;
        Object stackIn_2_0 = null;
        PalettedBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!DequeWidgetContainer.decodeArchivedSpriteSheet(param4, param3, (byte) 124, param1)) {
            stackIn_2_0 = null;
            return (PalettedBitmapFont) (stackIn_2_0);
          }
          if (param0 < 97) {
            field_eb = (ResourceArchive) null;
          }
          stackIn_6_0 = CoverageFontBuilder.buildDecodedCoverageBitmapFont(param2.getFile(param4, -27493, param3), (byte) -116);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("hc.P(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static int getOverlayDialogHeight(int param0) {
        if (param0 != -1980) {
          field_eb = (ResourceArchive) null;
        }
        return FloatingScoreLabel.field_o - QuickChatPhrase.field_v;
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_ib = null;
        if (param0 != -1) {
          field_gb = (ResourceArchive) null;
        }
        field_eb = null;
        field_gb = null;
        field_kb = null;
    }

    final static void clearMouseInputHandler(int param0) {
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        if (DraggableWidgetContainer.field_M != null) {
          var1 = DraggableWidgetContainer.field_M;
          synchronized (var1) {
            DraggableWidgetContainer.field_M = null;
          }
        }
        if (param0 != 249) {
          field_ib = (String[]) null;
        }
    }

    SocialContactEntry() {
        super(0L, (WidgetStyleProperties) null);
    }

    static {
        field_ib = new String[]{"Make a 5-letter word", "Make a 6-letter word", "Make a 7-letter word", "Make an 8-letter word", "Get a x3 multiplier", "Get a x4 multiplier", "Get a x5 multiplier", "Get a x6 multiplier", "Build a 3-part chain", "Build a 4-part chain", "Build a 5-part chain", "Reach level 5", "Reach level 10", "Reach level 15", "Reach level 20", "Recover from a panic situation"};
        field_kb = "Player Name: ";
    }
}
