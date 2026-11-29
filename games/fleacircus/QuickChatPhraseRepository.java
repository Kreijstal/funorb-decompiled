/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseRepository {
    static String field_b;
    static FadingTooltip[] field_a;
    private WeightedLruCache field_e;
    private ResourceArchive field_f;
    static int[] field_c;
    private ResourceArchive field_d;

    final static void drawHighlightedTileArea(int param0, int param1, int param2, byte param3, int param4, int param5) {
        param1 = param1 * 16;
        param0 = param0 * 16;
        param5 = param5 * 16;
        param4 = param4 * 16;
        SoftwareRasterizer.fillRectangleAlpha(param4, param1, param0, param5, 16711680, param2 + 96);
        SoftwareRasterizer.drawRectangleOutlineAlpha(param4, param1, param0, param5, 16711680, param2 + 128);
        int var6 = 1 / ((17 - param3) / 34);
    }

    final QuickChatPhraseDefinition getPhraseDefinition(int param0, int param1) {
        byte[] var4 = null;
        QuickChatPhraseDefinition var3 = (QuickChatPhraseDefinition) (this.field_e.get((byte) -92, (long)param1));
        if (var3 != null) {
          return var3;
        }
        if (param1 >= 32768) {
          var4 = this.field_f.getFile(1, (byte) 123, 32767 & param1);
        } else {
          var4 = this.field_d.getFile(1, (byte) 124, param1);
        }
        var3 = new QuickChatPhraseDefinition();
        if (var4 != null) {
          var3.decodePhraseDefinition(new PacketBuffer(var4), 4);
          if (param1 >= param0) {
            var3.markExtendedPhraseLinks(0);
            this.field_e.put(var3, (byte) -122, (long)param1);
            return var3;
          }
          this.field_e.put(var3, (byte) -122, (long)param1);
          return var3;
        }
        if (param1 < param0) {
          this.field_e.put(var3, (byte) -122, (long)param1);
          return var3;
        }
        var3.markExtendedPhraseLinks(0);
        this.field_e.put(var3, (byte) -122, (long)param1);
        return var3;
    }

    final static void startSelectedLevel(byte param0) {
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var4 = 0;
        var4 = fleas.field_A ? 1 : 0;
        try {
          RichTextLayout.field_f = MenuControl.field_p.field_b;
          if (fleas.field_E == 0 &&
            CurrentLevelState.field_a >= 15 && (DiskArchiveRequest.isOfflineMode((byte) 55) ||
            !(MusicPatch.field_q > 0))) {
            ImageProducerRasterBuffer.field_m = ValidatedTextField.field_V;
            PendingBinarySubmission.switchMenuScreen(7, false, -72);
            return;
          }
          var1_int = CurrentLevelState.field_a;
          if (CurrentLevelState.field_a >= LevelBackgroundSprites.field_c[fleas.field_E].length) {
            var1_int = -1 + LevelBackgroundSprites.field_c[fleas.field_E].length;
          }
          var2 = DisplayMode.field_e.length * var1_int / AwardListRequest.field_m[fleas.field_E].length;
          if (param0 != -39) {
            return;
          }
          BufferedRandomAccessFile.playBackgroundMusic(0, DisplayMode.field_e[var2]);
          StripedProgressWidget.field_D.field_k = false;
          TriangleMesh.field_y.field_k = true;
          EditableTextField.field_U = false;
          AwtRasterBuffer.loadCurrentLevelBoard((byte) 84);
          AlternateUsernameLoginCredentials.resetFleaSpawnState(4);
          ProxyAuthenticationRequiredException.field_b = 6000;
          ClientNoticeContent.field_e = new int[100];
          PendingBinarySubmission.field_n = true;
          Cp1252BufferSupport.field_f = -60;
          DiskArchiveRequest.field_y = -250;
          ProxySocketConnector.field_l = 0;
          CorrectedClock.field_c = new int[100];
          GzipDecompressor.field_d = -1;
          TypeDescriptorResolver.field_a = new int[100];
          ArchiveSourceManager.field_h = 0;
          PasswordTextPainter.field_u = 1;
          for (var3 = 0; 100 > var3; var3++) {
            TypeDescriptorResolver.field_a[var3] = -1000;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var1), "ej.A(" + param0 + ')');
        }
    }

    final static void showAccountNoticeInLoginDialog(int param0) {
        AccountCreationStage.field_a.replaceContent(new GuestPlayConfirmationForm(), 26034);
        if (param0 != 16) {
          QuickChatPhraseRepository.showAccountNoticeInLoginDialog(17);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        if (param0 != 1) {
          return;
        }
        field_c = null;
    }

    private QuickChatPhraseRepository() throws Throwable {
        throw new Error();
    }

    static {
        field_b = "You are unable to access this level yet.";
        field_a = new FadingTooltip[15];
        field_c = new int[8192];
    }
}
