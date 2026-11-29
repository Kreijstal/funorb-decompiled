/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameScenarioRepository {
    private ResourceArchive field_f;
    private ResourceArchive field_e;
    private WeightedLruCache field_c;
    static int[][] field_a;
    static boolean field_b;
    static int field_d;

    final static void applyPackedChatFilters(int param0, int param1) {
        UpdateHandshakeAndSpriteResources.field_f = (param1 & 57) >> 4;
        ValidatedTextField.field_O = param1 >> 2 & 3;
        if (!(UpdateHandshakeAndSpriteResources.field_f <= 2)) {
          UpdateHandshakeAndSpriteResources.field_f = 2;
        }
        if (!(param0 >= ValidatedTextField.field_O)) {
          ValidatedTextField.field_O = 2;
        }
        ReflectionCheckRequest.field_n = 3 & param1;
        if (ReflectionCheckRequest.field_n > 2) {
          ReflectionCheckRequest.field_n = 2;
        }
    }

    final static int advanceGameLoginHandshake(int param0, int param1, String param2, boolean param3, boolean param4, String param5) {
        try {
          int stackIn_4_0 = 0;
          int stackIn_31_0 = 0;
          boolean stackIn_43_0 = false;
          boolean stackIn_46_0 = false;
          int stackIn_73_0 = 0;
          int stackIn_79_0 = 0;
          int stackIn_84_0 = 0;
          int stackIn_92_0 = 0;
          int stackIn_94_0 = 0;
          RuntimeException stackIn_97_0 = null;
          StringBuilder stackIn_97_1 = null;
          String stackIn_98_2 = null;
          StringBuilder stackIn_100_1 = null;
          String stackIn_101_2 = null;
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
          int var6_intLifetime1;
          int var7Lifetime1;
          int var9Lifetime1;
          var10 = Transmogrify.field_A ? 1 : 0;
          try {
            if (null == LoginCredentialType.field_b &&
              !UpdateHandshakeAndSpriteResources.advanceUpdateSocketHandshake(param4, -23)) {
              stackIn_4_0 = -1;
              return stackIn_4_0;
            }
            if (GuestPlayConfirmationForm.field_y == InteractiveWidget.field_z) {
              if (param4) {
                var11 = (String) null;
                FullscreenStatusDialog.field_V = ArchiveSourceManager.createLoginCredentials((String) null, EmailLoginCredentials.field_j, false, param2, 126);
              } else {
                FullscreenStatusDialog.field_V = CheckboxWidget.createLoginCredentials(param5, (byte) 41, false, param2);
              }
              LoginPanel.field_D.position = 0;
              LoginPanel.field_D.writeByte(6389, 14);
              LoginPanel.field_D.writeByte(6389, FullscreenStatusDialog.field_V.getCredentialType(-184).field_a);
              GamePacketSupport.flushGamePacketBuffer(-1, -377);
              InteractiveWidget.field_z = DropTargetWidgetContainer.field_y;
            }
            if (DropTargetWidgetContainer.field_y == InteractiveWidget.field_z &&
              TextLayout.tryReadGameConnectionBytes(1, 0)) {
              var6_int = WordLanguage.field_l.readUnsignedByte((byte) 125);
              if (var6_int == 0) {
                InteractiveWidget.field_z = AccountInputAndLoginState.field_e;
              } else {
                DebouncedFieldValidator.field_e = var6_int;
                DisplayNameAndMenuLayout.field_a = -1;
                InteractiveWidget.field_z = AccountAndGraphicsLoadingResources.field_e;
              }
              WordLanguage.field_l.position = 0;
            }
            if (InteractiveWidget.field_z == AccountInputAndLoginState.field_e &&
              TextLayout.tryReadGameConnectionBytes(8, 0)) {
              MenuPageLayouts.field_g = WordLanguage.field_l.readLong((byte) -115);
              WordLanguage.field_l.position = 0;
              LoginPacketAndOverlayResources.sendLoginPacket(FullscreenStatusDialog.field_V, param0, param3, param4, 122);
              InteractiveWidget.field_z = DisplayNameSelectionPanel.field_I;
            }
            boolean decompiledFrameRemainder0 = true;
            var6_intLifetime1 = -17 / ((-59 - param1) / 55);
            if (InteractiveWidget.field_z == DisplayNameSelectionPanel.field_I &&
              TextLayout.tryReadGameConnectionBytes(1, 0)) {
              var7 = WordLanguage.field_l.readUnsignedByte((byte) 110);
              DebouncedFieldValidator.field_e = var7;
              SoftwareMesh.field_I = null;
              WordLanguage.field_l.position = 0;
              if (var7 != 0 &&
                var7 != 1) {
                if (var7 != 8) {
                  InteractiveWidget.field_z = AccountAndGraphicsLoadingResources.field_e;
                  DisplayNameAndMenuLayout.field_a = -1;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  NamedSpriteLoader.closeGameConnection(1);
                  MusicPatchPcmStream.field_k = false;
                  stackIn_31_0 = var7;
                  return stackIn_31_0;
                }
              }
              if (decompiledFrameRemainder0) {
                InteractiveWidget.field_z = NetworkArchiveRequest.field_w;
                DisplayNameAndMenuLayout.field_a = -1;
              }
            }
            if (InteractiveWidget.field_z == NetworkArchiveRequest.field_w &&
              GameKeyHandler.tryReadVariableLengthGamePacket(0)) {
              EmailLoginCredentials.field_j = WordLanguage.field_l.readLong((byte) 117);
              ConfirmedEmailAvailabilityValidator.field_j = WordLanguage.field_l.readUnsignedByte((byte) 58);
              WordLanguage.field_l.readUnsignedByte((byte) 93);
              UsernameLoginCredentials.field_o = WordLanguage.field_l.readUnsignedShort((byte) -118);
              var7_ref_String = WordLanguage.field_l.readNullableString(-1640531527);
              var8 = WordLanguage.field_l.readUnsignedByte((byte) 82);
              if ((1 & var8) != 0) {
                GamePacketSupport.saveClientSeedFromPacket((byte) -114);
              }
              if (!param4) {
                stackIn_43_0 = ((var8 & 4) != 0);
                ArchiveIndex.field_g = stackIn_43_0;
                stackIn_46_0 = ((8 & var8) != 0);
                StartupLogoCompositor.field_d = stackIn_46_0;
                if (!StartupLogoCompositor.field_d) {
                }
              }
              if (MusicPatchNode.field_D) {
                WordLanguage.field_l.readUnsignedByte((byte) 63);
                WordLanguage.field_l.readUnsignedByte((byte) 33);
                WordLanguage.field_l.readInt((byte) -119);
                UpdateServerConnector.field_c = WordLanguage.field_l.readUnsignedShort((byte) -119);
                FrameTimer.field_c = new byte[UpdateServerConnector.field_c];
                for (var9 = 0; var9 < UpdateServerConnector.field_c; var9++) {
                  FrameTimer.field_c[var9] = WordLanguage.field_l.readByte(true);
                }
              }
              NodeHashTableIterator.field_a = WordLanguage.field_l.readString(12248);
              var12 = (CharSequence) ((Object) NodeHashTableIterator.field_a);
              NanoFrameTimer.field_e = BitPacketBuffer.normalizePlayerName((byte) -128, var12);
              IntHashTable.field_d = WordLanguage.field_l.readUnsignedByte((byte) 123);
              InteractiveWidget.field_z = FullscreenStatusDialog.field_Q;
              if (FullscreenStatusDialog.field_V.getCredentialType(-184) != DialWidget.field_I) {
                if (FullscreenStatusDialog.field_V.getCredentialType(-184) == ValidatedTextField.field_G) {
                  DisplayNameAndTextResources.field_f.rememberLoginMethod(AppletHostLookup.getActiveApplet(101), 0);
                }
              } else {
                AccountAndGraphicsLoadingResources.field_d.rememberLoginMethod(AppletHostLookup.getActiveApplet(95), 0);
              }
              MusicPatchPcmStream.field_k = false;
              if (var7_ref_String != null) {
                AppletNavigationAndCookies.writeAppletSettingsCookie(0, var7_ref_String, AppletHostLookup.getActiveApplet(121));
              }
              if (0 >= UsernameLoginCredentials.field_o &&
                !ArchiveIndex.field_g) {
                try {
                  JavaScriptBridge.callWithoutArguments(AppletHostLookup.getActiveApplet(87), false, "unzap");
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var9_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments(22102, "zap", new Object[]{IntrusiveDequeIterator.decodeBase37DisplayName(11468, EmailLoginCredentials.field_j)}, AppletHostLookup.getActiveApplet(106));
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var9_ref_Throwable = decompiledCaughtException;
                }
              }
              if (UsernameLoginCredentials.field_o > 0) {
                MidiNoteMask.field_g = true;
              }
              LoginPanel.field_D.setCipherSeed((byte) -68, DisplayNameAndSessionState.field_c);
              for (var9Lifetime1 = 0; var9Lifetime1 < 4; var9Lifetime1++) {
                DisplayNameAndSessionState.field_c[var9Lifetime1] = DisplayNameAndSessionState.field_c[var9Lifetime1] + 50;
              }
              WordLanguage.field_l.setCipherSeed((byte) -74, DisplayNameAndSessionState.field_c);
              stackIn_73_0 = DebouncedFieldValidator.field_e;
              return stackIn_73_0;
            }
            if (AccountAndGraphicsLoadingResources.field_e == InteractiveWidget.field_z &&
              GameKeyHandler.tryReadVariableLengthGamePacket(0)) {
              NamedSpriteLoader.closeGameConnection(1);
              if (DebouncedFieldValidator.field_e == 7 &&
                !MusicPatchPcmStream.field_k) {
                MusicPatchPcmStream.field_k = true;
                stackIn_79_0 = -1;
                return stackIn_79_0;
              }
              if (7 == DebouncedFieldValidator.field_e) {
                DebouncedFieldValidator.field_e = 3;
              }
              Transmogrify.field_B = WordLanguage.field_l.readString(12248);
              MusicPatchPcmStream.field_k = false;
              stackIn_84_0 = DebouncedFieldValidator.field_e;
              return stackIn_84_0;
            }
            if (null == LoginCredentialType.field_b) {
              if (MusicPatchPcmStream.field_k) {
                if (CountdownAndDialogAssets.getMillisSinceLastPacketRead(true) <= 30000L) {
                  Transmogrify.field_B = AlternateUsernameLoginCredentials.field_s;
                } else {
                  Transmogrify.field_B = LoadingCanvasPresenter.field_h;
                }
                MusicPatchPcmStream.field_k = false;
                stackIn_92_0 = 3;
                return stackIn_92_0;
              }
              var7Lifetime1 = WeightedLruCache.field_c;
              WeightedLruCache.field_c = NanoFrameTimer.field_p;
              NanoFrameTimer.field_p = var7Lifetime1;
              MusicPatchPcmStream.field_k = true;
            }
            stackIn_94_0 = -1;
            return stackIn_94_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_97_0 = var6;
            stackIn_97_1 = new StringBuilder().append("wc.A(").append(param0).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_98_2 = "null";
            } else {
              stackIn_98_2 = "{...}";
            }
            stackIn_100_1 = ((StringBuilder) (Object) stackIn_97_1).append(stackIn_98_2).append(',').append(param3).append(',').append(param4).append(',');
            if (param5 == null) {
              stackIn_101_2 = "null";
            } else {
              stackIn_101_2 = "{...}";
            }
            throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_97_0), ((StringBuilder) (Object) stackIn_100_1).append(stackIn_101_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private GameScenarioRepository() throws Throwable {
        throw new Error();
    }

    final static RasterBuffer createComponentRasterBuffer(int param0, java.awt.Component param1, int param2, int param3) {
        try {
          Class var4 = null;
          Throwable var4_ref = null;
          RuntimeException var4_ref2 = null;
          RasterBuffer var5 = null;
          ImageProducerRasterBuffer var5_ref = null;
          RasterBuffer stackIn_2_0 = null;
          RasterBuffer stackIn_4_0 = null;
          ImageProducerRasterBuffer stackIn_6_0 = null;
          RuntimeException stackIn_9_0 = null;
          StringBuilder stackIn_9_1 = null;
          String stackIn_10_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              var4 = Class.forName("BufferedImageRasterBuffer");
              if (param0 != 4) {
                stackIn_2_0 = (RasterBuffer) null;
                return stackIn_2_0;
              }
              var5 = (RasterBuffer) (var4.newInstance());
              var5.initialize(param3, param2, param1, (byte) -126);
              stackIn_4_0 = var5;
              return stackIn_4_0;
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4_ref = decompiledCaughtException;
              var5_ref = new ImageProducerRasterBuffer();
              ((RasterBuffer) ((Object) var5_ref)).initialize(param3, param2, param1, (byte) -6);
              stackIn_6_0 = var5_ref;
              return (RasterBuffer) ((Object) stackIn_6_0);
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_9_0 = var4_ref2;
            stackIn_9_1 = new StringBuilder().append("wc.D(").append(param0).append(',');
            if (param1 == null) {
              stackIn_10_2 = "null";
            } else {
              stackIn_10_2 = "{...}";
            }
            throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final GameScenarioDefinition loadScenario(int param0, int param1) {
        byte[] var4 = null;
        GameScenarioDefinition var3 = (GameScenarioDefinition) (this.field_c.get(17699, (long)param1));
        if (var3 != null) {
          return var3;
        }
        if (param1 >= 32768) {
          var4 = this.field_e.getFile((byte) -93, 32767 & param1, 1);
        } else {
          var4 = this.field_f.getFile((byte) -93, param1, 1);
        }
        var3 = new GameScenarioDefinition();
        if (var4 != null) {
          var3.decodeScenario(new PacketBuffer(var4), param0 ^ -2);
        }
        if (32768 <= param1) {
          var3.markExtendedScenarioValues((byte) 52);
        }
        if (param0 != 1) {
          field_d = 125;
        }
        this.field_c.put(var3, -22137, (long)param1);
        return var3;
    }

    public static void clearStaticReferences(int param0) {
        field_a = (int[][]) null;
        if (param0 != 7) {
          java.awt.Component var2 = (java.awt.Component) null;
          GameScenarioRepository.createComponentRasterBuffer(60, (java.awt.Component) null, -102, -105);
        }
    }

    final static void handleLeaderboardRankingPacket(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        LoadingCanvasPresenter var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7_int = 0;
        String[][] var7 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        BitPacketBuffer var14 = null;
        int var15 = 0;
        BitPacketBuffer var16 = null;
        int[][] var20 = null;
        int var7_intLifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        var13 = Transmogrify.field_A ? 1 : 0;
        try {
          var14 = WordLanguage.field_l;
          var16 = var14;
          var2 = var16.readUnsignedByte((byte) 108);
          var3 = (LoadingCanvasPresenter) (NanoFrameTimer.field_o.beginForward((byte) -95));
          while (var3 != null) {
            if (var2 != var3.field_m) {
              var3 = (LoadingCanvasPresenter) (NanoFrameTimer.field_o.nextForward(true));
              continue;
            }
            break;
          }
          if (var3 == null) {
            NamedSpriteLoader.closeGameConnection(1);
            return;
          }
          var5 = -102 % ((77 - param0) / 39);
          var4 = var16.readUnsignedByte((byte) 78);
          if (0 != var4) {
            var6 = var3.field_k;
            NanoFrameTimer.field_k[0] = NodeHashTableIterator.field_a;
            for (var7_int = 1; var4 > var7_int; var7_int++) {
              NanoFrameTimer.field_k[var7_int] = var14.readString(12248);
            }
            PendingServiceAcknowledgement.prepareLeaderboardWorkingArrays(var6, var4, 24070);
            for (var7_intLifetime1 = 0; var7_intLifetime1 < var4; var7_intLifetime1++) {
              LeaderboardAndShuffleText.readPackedScoreRow(101, var16);
              if (0 != var7_intLifetime1) {
                EmailFormatValidator.appendScoreSummarySample(BoundedRandomAccessFile.field_e, IsaacRandom.field_b, DiskArchiveRequest.field_x, RasterStateSnapshot.field_j, var7_intLifetime1, false);
              } else {
                EmailFormatValidator.appendScoreSummarySample(BoundedRandomAccessFile.field_e, IsaacRandom.field_b, DiskArchiveRequest.field_x, RasterStateSnapshot.field_j, var7_intLifetime1, false);
              }
            }
            SoundEffectsAndDateLabels.prepareLeaderboardRankingRows((byte) -93, var6);
            var7 = new String[2][var6];
            var20 = new int[2][var6 * 4];
            var9 = MatchingFieldValidator.field_l;
            var10 = 0;
            var11 = 0;
            while (var9 > var10) {
              var12 = ClientClockAndArchiveSupport.field_d[var10];
              var7[0][var11] = NanoFrameTimer.field_k[var12];
              var20[0][var11 * 4] = ArchiveSourceManager.field_k[var12];
              var20[0][1 + var11 * 4] = WeekdayNamesAndMenuAssets.field_a[var12];
              var20[0][2 + 4 * var11] = AccountRequestState.field_a[var12];
              var20[0][var11 * 4 + 3] = PasswordValidator.field_j[var12];
              if (UiWidget.isLocalPlayerName(NanoFrameTimer.field_k[var12], (byte) -128) &&
                AccountRequestState.field_a[var12] + WeekdayNamesAndMenuAssets.field_a[var12] + PasswordValidator.field_j[var12] == 0) {
                var7[0][var11] = null;
                var11--;
              }
              var11++;
              var10++;
            }
            var10Lifetime1 = 0;
            var15 = 0;
            var11Lifetime1 = var15;
            while (var10Lifetime1 < var9) {
              var12Lifetime1 = ClientClockAndArchiveSupport.field_d[var10Lifetime1 + var6];
              var7[1][var15] = NanoFrameTimer.field_k[var12Lifetime1];
              var20[1][var15 * 4] = ArchiveSourceManager.field_k[var12Lifetime1];
              var20[1][var15 * 4 + 1] = WeekdayNamesAndMenuAssets.field_a[var12Lifetime1];
              var20[1][2 + var15 * 4] = AccountRequestState.field_a[var12Lifetime1];
              var20[1][3 + var15 * 4] = PasswordValidator.field_j[var12Lifetime1];
              if (UiWidget.isLocalPlayerName(NanoFrameTimer.field_k[var12Lifetime1], (byte) -111) &&
                PasswordValidator.field_j[var12Lifetime1] + (WeekdayNamesAndMenuAssets.field_a[var12Lifetime1] + AccountRequestState.field_a[var12Lifetime1]) == 0) {
                var7[1][var15] = null;
                var15--;
              }
              var10Lifetime1++;
              var15++;
            }
            var3.unlink(5);
            return;
          }
          var3.unlink(5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1), "wc.C(" + param0 + ')');
        }
    }

    static {
        field_d = 0;
        field_b = true;
    }
}
