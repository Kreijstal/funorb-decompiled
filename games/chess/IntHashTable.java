/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntHashTable {
    static RoundedTextButton field_b;
    static int[] field_e;
    static String field_d;
    static ArchiveNetworkClient field_c;
    static int field_g;
    private int[] field_f;
    static int field_a;

    public static void clearStaticReferences(int param0) {
        field_e = null;
        if (param0 > -92) {
          field_c = (ArchiveNetworkClient) null;
        }
        field_b = null;
        field_c = null;
        field_d = null;
    }

    final static void configureClientNoticeScreen(boolean param0, boolean param1, int param2) {
        int stackIn_66_0 = 0;
        int stackIn_69_0 = 0;
        String[] stackIn_76_0 = null;
        int stackIn_76_1 = 0;
        String stackIn_77_2 = null;
        String[] stackIn_81_0 = null;
        int stackIn_81_1 = 0;
        int stackIn_81_2 = 0;
        int stackIn_81_3 = 0;
        String stackIn_84_2 = null;
        boolean stackIn_93_0 = false;
        int stackIn_116_0 = 0;
        int stackIn_117_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        String[] var4_ref_String__ = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        String[] var10 = null;
        String var11 = null;
        String var12 = null;
        String[] var4_ref_String__Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var6Lifetime1;
        int var8Lifetime1;
        int var3_intLifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime2;
        int var8Lifetime3;
        int var5Lifetime2Lifetime1;
        int var7Lifetime1Lifetime1;
        var9 = Chess.field_G;
        try {
          DraggableWidgetContainer.field_S = true;
          FrameTimer.field_f = param2;
          if (FrameTimer.field_f == 0) {
            var3_int = TextFieldValidator.wrapTextToBalancedLines(AgeValidator.field_m, -9224, AwtRasterBuffer.field_d, LoginBootstrapSupport.field_d, FieldValidationResult.field_a);
            var4 = 3 + var3_int;
            VertexNormalAccumulator.field_k = new int[var4];
            FramedTextWidgetRenderer.field_g = new String[var4];
            for (var5 = 0; var5 < var4; var5++) {
              VertexNormalAccumulator.field_k[var5] = -1;
            }
            ContextMenuOverlayState.field_c = new int[2];
            for (var5 = 0; var3_int > var5; var5++) {
              FramedTextWidgetRenderer.field_g[var5] = LoginBootstrapSupport.field_d[var5];
            }
            FramedTextWidgetRenderer.field_g[-3 + var4] = "";
            FramedTextWidgetRenderer.field_g[-2 + var4] = EncodedNameLoginCredentials.field_m;
            VertexNormalAccumulator.field_k[var4 - 2] = 0;
            ContextMenuOverlayState.field_c[0] = 4;
            FramedTextWidgetRenderer.field_g[var4 - 1] = MarkerSliderRenderer.field_m;
            VertexNormalAccumulator.field_k[var4 - 1] = 1;
            ContextMenuOverlayState.field_c[1] = 5;
          } else if (FrameTimer.field_f == 1) {
            var3_int = TextFieldValidator.wrapTextToBalancedLines(AgeValidator.field_m, -9224, AwtRasterBuffer.field_d, LoginBootstrapSupport.field_d, FieldValidationResult.field_a);
            var4 = var3_int + 2;
            VertexNormalAccumulator.field_k = new int[var4];
            FramedTextWidgetRenderer.field_g = new String[var4];
            for (var5 = 0; var4 > var5; var5++) {
              VertexNormalAccumulator.field_k[var5] = -1;
            }
            ContextMenuOverlayState.field_c = new int[1];
            for (var5 = 0; var5 < var3_int; var5++) {
              FramedTextWidgetRenderer.field_g[var5] = LoginBootstrapSupport.field_d[var5];
            }
            FramedTextWidgetRenderer.field_g[-2 + var4] = "";
            FramedTextWidgetRenderer.field_g[var4 - 1] = MarkerSliderRenderer.field_m;
            VertexNormalAccumulator.field_k[var4 - 1] = 0;
            ContextMenuOverlayState.field_c[0] = 5;
          } else if (FrameTimer.field_f != 2) {
            if (3 == FrameTimer.field_f) {
              if (MatchingFieldValidator.field_l.privilegedTasksEnabled) {
                var3_int = TextFieldValidator.wrapTextToBalancedLines(DefaultTextWidgetRenderer.field_a, -9224, AwtRasterBuffer.field_d, LoginBootstrapSupport.field_d, FieldValidationResult.field_a);
              } else {
                var3_int = TextFieldValidator.wrapTextToBalancedLines(Chess.field_D, -9224, AwtRasterBuffer.field_d, LoginBootstrapSupport.field_d, FieldValidationResult.field_a);
              }
              var4 = 2 + var3_int;
              VertexNormalAccumulator.field_k = new int[var4];
              FramedTextWidgetRenderer.field_g = new String[var4];
              for (var5 = 0; var4 > var5; var5++) {
                VertexNormalAccumulator.field_k[var5] = -1;
              }
              ContextMenuOverlayState.field_c = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                FramedTextWidgetRenderer.field_g[var5] = LoginBootstrapSupport.field_d[var5];
              }
              FramedTextWidgetRenderer.field_g[var4 - 2] = "";
              FramedTextWidgetRenderer.field_g[-1 + var4] = MarkerSliderRenderer.field_m;
              VertexNormalAccumulator.field_k[-1 + var4] = 0;
              ContextMenuOverlayState.field_c[0] = 5;
            } else if (FrameTimer.field_f == 4) {
              var3_int = TextFieldValidator.wrapTextToBalancedLines(NineSlicePanelSprites.field_c, -9224, AwtRasterBuffer.field_d, LoginBootstrapSupport.field_d, FieldValidationResult.field_a);
              var4 = var3_int + 2;
              VertexNormalAccumulator.field_k = new int[var4];
              FramedTextWidgetRenderer.field_g = new String[var4];
              for (var5 = 0; var5 < var4; var5++) {
                VertexNormalAccumulator.field_k[var5] = -1;
              }
              ContextMenuOverlayState.field_c = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                FramedTextWidgetRenderer.field_g[var5] = LoginBootstrapSupport.field_d[var5];
              }
              FramedTextWidgetRenderer.field_g[var4 - 2] = "";
              FramedTextWidgetRenderer.field_g[-1 + var4] = MarkerSliderRenderer.field_m;
              VertexNormalAccumulator.field_k[var4 - 1] = 0;
              ContextMenuOverlayState.field_c[0] = 5;
            } else {
              if (FrameTimer.field_f != 5) {
                throw new IllegalArgumentException();
              }
              var3_int = TextFieldValidator.wrapTextToBalancedLines(AccountCreationResultPanel.field_Gb, -9224, AwtRasterBuffer.field_d, LoginBootstrapSupport.field_d, FieldValidationResult.field_a);
              var4 = 3 + var3_int;
              VertexNormalAccumulator.field_k = new int[var4];
              FramedTextWidgetRenderer.field_g = new String[var4];
              for (var5 = 0; var4 > var5; var5++) {
                VertexNormalAccumulator.field_k[var5] = -1;
              }
              ContextMenuOverlayState.field_c = new int[2];
              for (var5 = 0; var5 < var3_int; var5++) {
                FramedTextWidgetRenderer.field_g[var5] = LoginBootstrapSupport.field_d[var5];
              }
              FramedTextWidgetRenderer.field_g[var4 - 3] = "";
              FramedTextWidgetRenderer.field_g[-2 + var4] = AccountAndLobbyOverlaySupport.field_d;
              VertexNormalAccumulator.field_k[var4 - 2] = 0;
              ContextMenuOverlayState.field_c[0] = 3;
              FramedTextWidgetRenderer.field_g[-1 + var4] = MarkerSliderRenderer.field_m;
              VertexNormalAccumulator.field_k[var4 - 1] = 1;
              ContextMenuOverlayState.field_c[1] = 5;
            }
          } else {
            var3_int = TextFieldValidator.wrapTextToBalancedLines(MatchingFieldValidator.substituteIndexedPlaceholders(LoginProgressAndTextSupport.field_a, new String[]{"<br><%0><br>"}, (byte) -110), -9224, AwtRasterBuffer.field_d, LoginBootstrapSupport.field_d, FieldValidationResult.field_a);
            var4 = -1;
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(LoginBootstrapSupport.field_d[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            NodeHashTableIterator.field_a = new String[var4];
            ArrayBlockSupport.copyObjectRange(LoginBootstrapSupport.field_d, 0, NodeHashTableIterator.field_a, 0, var4);
            EmailFormatValidator.field_p = new String[-var4 + (var3_int - 1)];
            ArrayBlockSupport.copyObjectRange(LoginBootstrapSupport.field_d, 1 + var4, EmailFormatValidator.field_p, 0, var3_int - var4 - 1);
            var4 = -1;
            var3_int = TextFieldValidator.wrapTextToBalancedLines(MatchingFieldValidator.substituteIndexedPlaceholders(ConnectionStageAndAccountUiSupport.field_e, new String[]{"<br><%0><br>"}, (byte) -105), -9224, AwtRasterBuffer.field_d, LoginBootstrapSupport.field_d, FieldValidationResult.field_a);
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(LoginBootstrapSupport.field_d[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            ArchiveSourceManager.field_l = new String[var4];
            ArrayBlockSupport.copyObjectRange(LoginBootstrapSupport.field_d, 0, ArchiveSourceManager.field_l, 0, var4);
            LogoMeshData.field_m = new String[-1 - var4 + var3_int];
            ArrayBlockSupport.copyObjectRange(LoginBootstrapSupport.field_d, 1 + var4, LogoMeshData.field_m, 0, -1 + (-var4 + var3_int));
            if (ArchiveSourceManager.field_l.length > NodeHashTableIterator.field_a.length) {
              stackIn_66_0 = ArchiveSourceManager.field_l.length;
            } else {
              stackIn_66_0 = NodeHashTableIterator.field_a.length;
            }
            var5 = stackIn_66_0;
            if (LogoMeshData.field_m.length > EmailFormatValidator.field_p.length) {
              stackIn_69_0 = LogoMeshData.field_m.length;
            } else {
              stackIn_69_0 = EmailFormatValidator.field_p.length;
            }
            var6 = stackIn_69_0;
            var7 = var5 + 7 + var6;
            FramedTextWidgetRenderer.field_g = new String[var7];
            VertexNormalAccumulator.field_k = new int[var7];
            for (var8 = 0; var7 > var8; var8++) {
              VertexNormalAccumulator.field_k[var8] = -1;
            }
            FramedTextWidgetRenderer.field_g[1] = ClientAudioAndRenderSupport.field_a;
            ContextMenuOverlayState.field_c = new int[2];
            FramedTextWidgetRenderer.field_g[0] = MarkerSliderRenderer.field_a;
            VertexNormalAccumulator.field_k[1] = 0;
            VertexNormalAccumulator.field_k[3] = 1;
            FramedTextWidgetRenderer.field_g[2] = FixedPointAndSpriteSupport.field_b;
            FramedTextWidgetRenderer.field_g[4] = LobbyInterfaceSupport.field_a;
            ContextMenuOverlayState.field_c[1] = 2;
            FramedTextWidgetRenderer.field_g[3] = StartupProgressSupport.field_b;
            ContextMenuOverlayState.field_c[0] = 5;
            FramedTextWidgetRenderer.field_g[5] = "";
            for (var8Lifetime2 = 0; var5 > var8Lifetime2; var8Lifetime2++) {
              stackIn_76_0 = FramedTextWidgetRenderer.field_g;
              stackIn_76_1 = var8Lifetime2 + 6;
              if (0 > -var5 + ArchiveSourceManager.field_l.length + var8Lifetime2) {
                stackIn_77_2 = "";
              } else {
                stackIn_77_2 = ArchiveSourceManager.field_l[-var5 + (ArchiveSourceManager.field_l.length + var8Lifetime2)];
              }
              stackIn_76_0[stackIn_76_1] = stackIn_77_2;
            }
            FramedTextWidgetRenderer.field_g[var5 + 6] = null;
            VertexNormalAccumulator.field_k[6 + var5] = -2;
            for (var8Lifetime3 = 0; var8Lifetime3 < var6; var8Lifetime3++) {
              stackIn_81_0 = FramedTextWidgetRenderer.field_g;
              stackIn_81_1 = var8Lifetime3 + 7 + var5;
              stackIn_81_2 = ~LogoMeshData.field_m.length;
              stackIn_81_3 = ~var8Lifetime3;
              if (stackIn_81_2 >= stackIn_81_3) {
                stackIn_84_2 = "";
              } else {
                stackIn_84_2 = LogoMeshData.field_m[var8Lifetime3];
              }
              stackIn_81_0[stackIn_81_1] = stackIn_84_2;
            }
            BirthDateChatEnableForm.field_M = ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2);
          }
          AccountRegistrationPanel.field_R.field_f = ContextMenuOverlayState.field_c.length;
          if (param0) {
            return;
          }
          var3_intLifetime1 = 0;
          for (var4Lifetime1 = 0; FramedTextWidgetRenderer.field_g.length > var4Lifetime1; var4Lifetime1++) {
            stackIn_93_0 = !(VertexNormalAccumulator.field_k[var4Lifetime1] < 0);
            var5Lifetime1 = SingleChildWidgetContainer.measureSelectedFontTextWidth(stackIn_93_0, false, FramedTextWidgetRenderer.field_g[var4Lifetime1]);
            if (var5Lifetime1 > var3_intLifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
          }
          if (2 == FrameTimer.field_f) {
            var10 = NodeHashTableIterator.field_a;
            var4_ref_String__ = var10;
            for (var5Lifetime2 = 0; var5Lifetime2 < var10.length; var5Lifetime2++) {
              var11 = var10[var5Lifetime2];
              var7Lifetime1 = SingleChildWidgetContainer.measureSelectedFontTextWidth(false, false, var11);
              if (var3_intLifetime1 < var7Lifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            var4_ref_String__Lifetime1 = EmailFormatValidator.field_p;
            for (var5Lifetime2Lifetime1 = 0; var5Lifetime2Lifetime1 < var4_ref_String__Lifetime1.length; var5Lifetime2Lifetime1++) {
              var12 = var4_ref_String__Lifetime1[var5Lifetime2Lifetime1];
              var7Lifetime1Lifetime1 = SingleChildWidgetContainer.measureSelectedFontTextWidth(false, param0, var12);
              if (var7Lifetime1Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          LobbyRosterAndInterfaceSupport.field_j = -(var3_intLifetime1 >> 1) + (var3_intLifetime1 + SocketArchiveNetworkClient.field_C);
          WidgetAppearance.field_j = SocketArchiveNetworkClient.field_C - (var3_intLifetime1 >> 1);
          FullscreenAndMenuSupport.field_i = (IntrusiveNodeHashTable.field_i + MouseWheelInput.field_b << 1) * AccountRegistrationPanel.field_R.field_f;
          for (var4Lifetime2 = 0; FramedTextWidgetRenderer.field_g.length > var4Lifetime2; var4Lifetime2++) {
            stackIn_116_0 = FullscreenAndMenuSupport.field_i;
            if (VertexNormalAccumulator.field_k[var4Lifetime2] < 0) {
              stackIn_117_1 = HighscoreQuery.field_n;
            } else {
              stackIn_117_1 = LobbyOutputAndQuickChatSupport.field_c;
            }
            FullscreenAndMenuSupport.field_i = stackIn_116_0 + stackIn_117_1;
          }
          ChessMatchStatsSubmission.field_j = ContactNamePrompt.field_Hb - (FullscreenAndMenuSupport.field_i >> 1);
          VertexNormalAccumulator.field_h = new int[FramedTextWidgetRenderer.field_g.length][];
          var4Lifetime3 = 0;
          var5Lifetime3 = ChessMatchStatsSubmission.field_j;
          while (var4Lifetime3 < FramedTextWidgetRenderer.field_g.length) {
            var6Lifetime1 = VertexNormalAccumulator.field_k[var4Lifetime3];
            if (var6Lifetime1 >= 0) {
              var7Lifetime2 = SingleChildWidgetContainer.measureSelectedFontTextWidth(true, param0, FramedTextWidgetRenderer.field_g[var4Lifetime3]);
              var5Lifetime3 = var5Lifetime3 + MouseWheelInput.field_b;
              var8Lifetime1 = SocketArchiveNetworkClient.field_C - (var7Lifetime2 >> 1);
              VertexNormalAccumulator.field_h[var4Lifetime3] = new int[4];
              VertexNormalAccumulator.field_h[var4Lifetime3][0] = -ChessBoardAndScoreSupport.field_d + var8Lifetime1;
              VertexNormalAccumulator.field_h[var4Lifetime3][1] = var5Lifetime3;
              VertexNormalAccumulator.field_h[var4Lifetime3][2] = (ChessBoardAndScoreSupport.field_d << 1) + var7Lifetime2;
              var5Lifetime3 = var5Lifetime3 + ((IntrusiveNodeHashTable.field_i << 1) - (-MouseWheelInput.field_b - LobbyOutputAndQuickChatSupport.field_c));
              VertexNormalAccumulator.field_h[var4Lifetime3][3] = LobbyOutputAndQuickChatSupport.field_c + (IntrusiveNodeHashTable.field_i << 1);
            } else {
              var5Lifetime3 = var5Lifetime3 + HighscoreQuery.field_n;
            }
            var4Lifetime3++;
          }
          if (FrameTimer.field_f == 2) {
            AccountRegistrationPanel.field_R.initializeSelection(-1, -1, param1, 0);
          } else {
            AccountRegistrationPanel.field_R.initializeSelection(0, SoundCache.findMenuActionAt(BufferedSocket.field_k, 1, ClientAudioAndRenderSupport.field_b), param1, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var3), "qh.C(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final int findIndex(int param0, byte param1) {
        int var3;
        int var4;
        int var5;
        var3 = (this.field_f.length >> 1) - 1;
        if (param1 != 17) {
          IntHashTable.configureClientNoticeScreen(true, false, 96);
        }
        var4 = param0 & var3;
        while (true) {
          var5 = this.field_f[var4 + (var4 + 1)];
          if (var5 == -1) {
            return -1;
          }
          if (this.field_f[var4 + var4] == param0) {
            return var5;
          }
          var4 = var3 & var4 + 1;
        }
    }

    IntHashTable(int[] param0) {
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3Lifetime1;
        try {
          var2_int = 1;
          while ((param0.length >> 1) + param0.length >= var2_int) {
            var2_int = var2_int << 1;
          }
          this.field_f = new int[var2_int + var2_int];
          for (var3 = 0; var3 < var2_int + var2_int; var3++) {
            this.field_f[var3] = -1;
          }
          for (var3Lifetime1 = 0; var3Lifetime1 < param0.length; var3Lifetime1++) {
            var4 = var2_int - 1 & param0[var3Lifetime1];
            while (this.field_f[var4 + var4 + 1] != -1) {
              var4 = -1 + var2_int & 1 + var4;
            }
            this.field_f[var4 + var4] = param0[var3Lifetime1];
            this.field_f[1 + var4 + var4] = var3Lifetime1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("qh.<init>(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    static {
        field_d = "Security";
        field_e = new int[8192];
    }
}
