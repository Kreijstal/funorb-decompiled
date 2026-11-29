/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NameSuggestionsPanel extends DequeWidgetContainer implements WidgetActivationListener {
    private NameSuggestionListener field_N;
    static int[] field_P;
    static LobbyWidget[] field_K;
    static boolean field_Q;
    static boolean[][] field_L;
    static int[] field_M;
    private String[] field_O;
    private InteractiveWidget[] field_R;

    final static void updateLobbyGameOptionControls(LobbyTableRow param0, boolean param1, int param2, boolean param3) {
        LobbyTextIconWidget dupTemp$0 = null;
        int var17_int = 0;
        int var24 = 0;
        int stackIn_5_0 = 0;
        int stackIn_12_0 = 0;
        LobbyTextIconWidget stackIn_23_0 = null;
        boolean stackIn_24_1 = false;
        LobbyTextIconWidget stackIn_29_0 = null;
        boolean stackIn_30_1 = false;
        int stackIn_43_0 = 0;
        int stackIn_51_0 = 0;
        int stackIn_59_0 = 0;
        LobbyTextIconWidget stackIn_76_0 = null;
        boolean stackIn_76_1 = false;
        boolean stackIn_77_2 = false;
        LobbyTextIconWidget stackIn_79_0 = null;
        int stackIn_79_1 = 0;
        int stackIn_79_2 = 0;
        int stackIn_79_3 = 0;
        boolean stackIn_82_1 = false;
        LobbyTextIconWidget stackIn_85_0 = null;
        boolean stackIn_86_1 = false;
        LobbyTextIconWidget stackIn_90_0 = null;
        boolean stackIn_91_1 = false;
        int stackIn_95_0 = 0;
        LobbyTextIconWidget stackIn_109_0 = null;
        boolean stackIn_110_1 = false;
        LobbyTextIconWidget stackIn_114_0 = null;
        boolean stackIn_115_1 = false;
        LobbyTextIconWidget stackIn_118_0 = null;
        boolean stackIn_119_1 = false;
        LobbyTextIconWidget stackIn_122_0 = null;
        boolean stackIn_123_1 = false;
        String stackIn_141_0 = null;
        LobbyTextIconWidget stackIn_145_0 = null;
        boolean stackIn_146_1 = false;
        LobbyTextIconWidget stackIn_148_0 = null;
        boolean stackIn_149_1 = false;
        int stackIn_155_0 = 0;
        int stackIn_192_0 = 0;
        int stackIn_215_0 = 0;
        LobbyTextIconWidget stackIn_318_0 = null;
        boolean stackIn_318_1 = false;
        boolean stackIn_319_2 = false;
        LobbyTextIconWidget stackIn_321_0 = null;
        int stackIn_321_1 = 0;
        byte stackIn_321_2 = 0;
        int stackIn_321_3 = 0;
        boolean stackIn_324_1 = false;
        LobbyTextIconWidget stackIn_328_0 = null;
        boolean stackIn_329_1 = false;
        LobbyTextIconWidget stackIn_333_0 = null;
        boolean stackIn_334_1 = false;
        RuntimeException stackIn_343_0 = null;
        StringBuilder stackIn_343_1 = null;
        String stackIn_344_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8_int = 0;
        String var8 = null;
        LobbyTextIconWidget[] var8_array = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        LobbyTextIconWidget var17 = null;
        int var18 = 0;
        Object var18_ref = null;
        Object var19 = null;
        Object var20 = null;
        Object var21 = null;
        Object var22 = null;
        int var22_int = 0;
        int var23 = 0;
        Object var25 = null;
        String var25_ref = null;
        int var26 = 0;
        int var27 = 0;
        LobbyTextIconWidget var28 = null;
        LobbyTextIconWidget var29 = null;
        LobbyTextIconWidget[] var30 = null;
        String var31 = null;
        String var32 = null;
        String var33 = null;
        Object var25Lifetime1;
        Object var25Lifetime1Lifetime1;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var6Lifetime4;
        int var8_intLifetime1;
        int var16Lifetime1;
        int var18Lifetime1;
        int var16Lifetime2;
        var26 = Chess.field_G;
        try {
          if (!param1) {
            if (LobbyWidget.isLocalLobbyTableHost(-48)) {
              stackIn_12_0 = (!param0.field_Vb) ? 1 : 0;
            } else {
              stackIn_12_0 = 0;
            }
            var4_int = stackIn_12_0;
          } else {
            stackIn_5_0 = (ClientClockAndDisplaySupport.field_b) ? 0 : 1;
            var4_int = stackIn_5_0;
          }
          var5 = 0;
          if (!param1) {
            for (var6 = 0; 5 > var6; var6++) {
              if (var4_int != 0 &&
                RegistrationAgreementPane.field_P[0][1 + var6].field_L != 0 &&
                param0.field_ic != var6) {
                var5 = 1;
                param0.field_ic = var6;
              }
              stackIn_23_0 = RegistrationAgreementPane.field_P[0][var6 + 1];
              stackIn_24_1 = (var4_int != 0);
              stackIn_23_0.field_tb = stackIn_24_1;
              if (!AccountSessionState.field_c &&
                var6 == 3) {
                RegistrationAgreementPane.field_P[0][var6 + 1].field_tb = false;
              }
              stackIn_29_0 = RegistrationAgreementPane.field_P[0][1 + var6];
              stackIn_30_1 = (var6 == param0.field_ic);
              stackIn_29_0.field_gb = stackIn_30_1;
            }
            if (RegistrationAgreementPane.field_P[0][2].field_Db) {
              if (LobbyWidget.isLocalLobbyTableHost(-48)) {
                ReportPlayerPanel.field_Mb = QuickChatCacheSupport.field_f;
              } else {
                ReportPlayerPanel.field_Mb = MatchingFieldValidator.substituteIndexedPlaceholders(BrowserLoginMethod.field_e, new String[]{LobbyScrollbar.field_Rb.field_Gb}, (byte) -54);
              }
            }
          }
          if (SocketConnector.field_d.length >= 2) {
            if (param1) {
              stackIn_43_0 = (MusicPatchEnvelope.field_n != -1) ? 1 : 0;
            } else {
              stackIn_43_0 = 0;
            }
            var6Lifetime1 = stackIn_43_0;
            if (var6Lifetime1 != 0) {
              var7 = MusicPatchEnvelope.field_n;
              for (var8_int = 0; DelegatingCanvas.field_f.length > var8_int; var8_int++) {
                DelegatingCanvas.field_f[var8_int] = (byte) 0;
              }
              DelegatingCanvas.field_f[var7 / 8] = (byte)DisplayNameSelectionPanel.bitwiseOr((int) DelegatingCanvas.field_f[var7 / 8], 1 << var7 % 8);
            }
            stackIn_51_0 = (!param1) ? 0 : -1;
            for (var7 = stackIn_51_0; SocketConnector.field_d.length > var7; var7++) {
              if (var6Lifetime1 != 0) {
                stackIn_59_0 = (MusicPatchEnvelope.field_n != var7) ? 1 : 0;
              } else {
                stackIn_59_0 = 0;
              }
              var8_intLifetime1 = stackIn_59_0;
              if (var4_int != 0 &&
                0 != RegistrationAgreementPane.field_P[1][1 + var7].field_L) {
                if (param1) {
                  if (var6Lifetime1 == 0) {
                    if (var7 == -1) {
                      for (var9 = 0; DelegatingCanvas.field_f.length > var9; var9++) {
                        DelegatingCanvas.field_f[var9] = (byte) 0;
                      }
                    } else {
                      DelegatingCanvas.field_f[var7 / 8] = (byte)LoginCredentials.bitwiseXor((int) DelegatingCanvas.field_f[var7 / 8], 1 << ChatContextAndLeaderboardSupport.bitwiseAnd(var7, 7));
                    }
                  }
                } else {
                  var9 = SocketConnector.field_d[var7];
                  if (param0.field_hc != var9) {
                    param0.field_hc = var9;
                    var5 = 1;
                  }
                }
              }
              if (!param1) {
                var9 = SocketConnector.field_d[var7];
                stackIn_85_0 = RegistrationAgreementPane.field_P[1][var7 + 1];
                stackIn_86_1 = (param0.field_hc == var9);
                stackIn_85_0.field_gb = stackIn_86_1;
              } else {
                if (var7 == -1) {
                  RegistrationAgreementPane.field_P[1][var7 + 1].field_gb = true;
                  for (var9 = 0; var9 < SocketConnector.field_d.length; var9++) {
                    dupTemp$0 = RegistrationAgreementPane.field_P[1][var7 + 1];
                    stackIn_76_0 = dupTemp$0;
                    stackIn_76_1 = dupTemp$0.field_gb;
                    stackIn_77_2 = ((DelegatingCanvas.field_f[var9 / 8] & 1 << (7 & var9)) == 0);
                    stackIn_76_0.field_gb = stackIn_76_1 & stackIn_77_2;
                  }
                } else {
                  stackIn_79_0 = RegistrationAgreementPane.field_P[1][var7 + 1];
                  stackIn_79_1 = -1;
                  stackIn_79_2 = DelegatingCanvas.field_f[var7 / 8] & 1 << (7 & var7);
                  stackIn_79_3 = -1;
                  stackIn_82_1 = (stackIn_79_1 != (stackIn_79_2 ^ stackIn_79_3));
                  stackIn_79_0.field_gb = stackIn_82_1;
                }
              }
              stackIn_90_0 = RegistrationAgreementPane.field_P[1][1 + var7];
              stackIn_91_1 = (var4_int != 0) && (var8_intLifetime1 == 0);
              stackIn_90_0.field_tb = stackIn_91_1;
            }
          }
          stackIn_95_0 = (!param1) ? 1 : 0;
          for (var6Lifetime2 = stackIn_95_0; var6Lifetime2 < 3; var6Lifetime2++) {
            var28 = RegistrationAgreementPane.field_P[2][var6Lifetime2];
            if (var4_int != 0 &&
              var28.field_L != 0) {
              if (param1) {
                if (var6Lifetime2 == 0) {
                  PacketBuffer.field_n = 0;
                } else {
                  PacketBuffer.field_n = PacketBuffer.field_n ^ var6Lifetime2;
                }
              } else {
                if (param0.field_Mb != var6Lifetime2) {
                  param0.field_Mb = var6Lifetime2;
                  var5 = 1;
                }
              }
            }
            if (param1) {
              if (var6Lifetime2 != 0) {
                stackIn_118_0 = var28;
                stackIn_119_1 = ((var6Lifetime2 & PacketBuffer.field_n) != 0);
                stackIn_118_0.field_gb = stackIn_119_1;
              } else {
                stackIn_114_0 = var28;
                stackIn_115_1 = (PacketBuffer.field_n == 0);
                stackIn_114_0.field_gb = stackIn_115_1;
              }
            } else {
              stackIn_109_0 = var28;
              stackIn_110_1 = (0 != (param0.field_Mb & var6Lifetime2));
              stackIn_109_0.field_gb = stackIn_110_1;
            }
            stackIn_122_0 = var28;
            stackIn_123_1 = (var4_int != 0);
            stackIn_122_0.field_tb = stackIn_123_1;
          }
          if (!param3) {
            NameSuggestionsPanel.clearDeclaredStaticReferences(107);
          }
          if (param1 &&
            1 < ChessMatchSession.field_q) {
            for (var6Lifetime3 = 0; 1 + ChessMatchSession.field_q > var6Lifetime3; var6Lifetime3++) {
              var29 = RegistrationAgreementPane.field_P[3][var6Lifetime3];
              if (var4_int != 0 &&
                var29.field_L != 0) {
                MusicPatchNode.field_u = var6Lifetime3;
              }
              if (var29.field_Db &&
                var6Lifetime3 > 0) {
                if (ConfirmedEmailAvailabilityValidator.field_m == null) {
                  stackIn_141_0 = null;
                } else {
                  stackIn_141_0 = ConfirmedEmailAvailabilityValidator.field_m[var6Lifetime3 - 1];
                }
                var8 = stackIn_141_0;
                if (var8 != null) {
                  ReportPlayerPanel.field_Mb = var8;
                }
              }
              stackIn_145_0 = var29;
              stackIn_146_1 = (MusicPatchNode.field_u == var6Lifetime3);
              stackIn_145_0.field_gb = stackIn_146_1;
              stackIn_148_0 = var29;
              stackIn_149_1 = (var4_int != 0);
              stackIn_148_0.field_tb = stackIn_149_1;
            }
          }
          var6Lifetime4 = 0;
          for (var7 = 0; var7 < LobbySessionSupport.field_e; var7++) {
            var30 = RegistrationAgreementPane.field_P[var7 + 4];
            var8_array = var30;
            stackIn_155_0 = (!param1) ? 0 : -1;
            for (var9 = stackIn_155_0; var9 < var30.length - 1; var9++) {
              var10 = 0;
              var11 = 0;
              var12 = 0;
              var13 = 0;
              var14 = 0;
              var15 = 0;
              if (var4_int != 0 &&
                var9 >= 0) {
                if (null != BitPacketBuffer.field_r &&
                  null != BitPacketBuffer.field_r[var7] &&
                  (BitPacketBuffer.field_r[var7][var9] & ~VertexNormalAccumulator.field_c) > 0) {
                  var15 = LobbyAndLogoSupport.highestOneBit(BitPacketBuffer.field_r[var7][var9] & ~VertexNormalAccumulator.field_c, (byte) -59);
                  var14 = 1;
                }
                if (field_L != null &&
                  field_L[var7] != null &&
                  0 >= AudioAndLogoMaterialSupport.field_d &&
                  field_L[var7][var9]) {
                  var10 = 1;
                }
                if (null != ProgressReplyAndPointerSupport.field_k &&
                  ProgressReplyAndPointerSupport.field_k[var7] != null) {
                  var16 = ProgressReplyAndPointerSupport.field_k[var7][var9];
                  if (var16 > 0 &&
                    var16 > ModalDialogHost.field_W) {
                    var12 = 1;
                  }
                  if (var16 != 0 &&
                    !AlphaWidgetContainer.field_U &&
                    0 >= AudioAndLogoMaterialSupport.field_d) {
                    var10 = 1;
                  }
                }
                if (param1) {
                  if (IntrusiveDeque.field_g != null) {
                    if (IntrusiveDeque.field_g[var7] != null) {
                      stackIn_192_0 = (!IntrusiveDeque.field_g[var7][var9]) ? 0 : 1;
                    } else {
                      stackIn_192_0 = 0;
                    }
                  } else {
                    stackIn_192_0 = 0;
                  }
                } else {
                  stackIn_192_0 = 0;
                }
                var13 = stackIn_192_0;
                if (null != ClientLoadingAndRosterSupport.field_b &&
                  null != ClientLoadingAndRosterSupport.field_b[var7]) {
                  var16Lifetime2 = ClientLoadingAndRosterSupport.field_b[var7][var9];
                  if (var16Lifetime2 > 0 &&
                    var16Lifetime2 > ChessMenuAndNotationSupport.field_b) {
                    var11 = 1;
                  }
                  if (var16Lifetime2 != 0 &&
                    !AlphaWidgetContainer.field_U &&
                    0 >= AudioAndLogoMaterialSupport.field_d) {
                    var10 = 1;
                  }
                }
              }
              if (TypeZeroEncodedNameCredentials.field_t >= 2 &&
                ScrollableLobbyPane.field_Jb[12]) {
                var11 = 0;
                var13 = 0;
                var10 = 0;
                var14 = 0;
                var12 = 0;
              }
              if (var10 == 0 &&
                var11 == 0 &&
                var12 == 0 &&
                var13 == 0) {
                if (var14 == 0) {
                  stackIn_215_0 = 0;
                } else {
                  stackIn_215_0 = 1;
                }
              } else {
                stackIn_215_0 = 1;
              }
              var16Lifetime1 = stackIn_215_0;
              MatchPointerControl.field_g = true;
              if (var16Lifetime1 == 0 &&
                var9 >= 0 &&
                IndexedSpriteState.field_n != null && (!param1 ||
                !ClientClockAndDisplaySupport.field_b)) {
                LobbyTabbedPanel.field_Gb = false;
                if (null == LobbyTabbedPanel.field_Jb) {
                  StartupArchiveAndPanelStyle.field_d = new boolean[LobbySessionSupport.field_e];
                  LobbyTabbedPanel.field_Jb = new byte[LobbySessionSupport.field_e];
                }
                MatchPointerControl.field_g = false;
                for (var17_int = 0; var7 > var17_int; var17_int++) {
                  StartupArchiveAndPanelStyle.field_d[var17_int] = false;
                }
                SpriteDecodeAndDisplaySupport.searchAllowedGameOptions(var9, -78, 0, -1, var7, -1, param0, param1);
                if (TypeZeroEncodedNameCredentials.field_t >= 2 &&
                  ScrollableLobbyPane.field_Jb[12]) {
                  MatchPointerControl.field_g = true;
                }
                if (!MatchPointerControl.field_g) {
                  var16Lifetime1 = 1;
                }
              }
              var17 = var8_array[1 + var9];
              if (var4_int != 0 &&
                var17.field_L != 0) {
                if (!param1) {
                  if (var16Lifetime1 == 0 &&
                    param0.field_sc[var7] != (byte)var9) {
                    param0.field_sc[var7] = (byte)var9;
                    var5 = 1;
                  }
                } else {
                  if (var9 == -1) {
                    for (var18 = var6Lifetime4; var18 < var30.length + var6Lifetime4 - 1; var18++) {
                      SoundCache.field_d[var18 / 8] = (byte)ChatContextAndLeaderboardSupport.bitwiseAnd((int) SoundCache.field_d[var18 / 8], ~(1 << ChatContextAndLeaderboardSupport.bitwiseAnd(var18, 7)));
                    }
                  } else {
                    SoundCache.field_d[(var9 + var6Lifetime4) / 8] = (byte)LoginCredentials.bitwiseXor((int) SoundCache.field_d[(var9 + var6Lifetime4) / 8], 1 << ChatContextAndLeaderboardSupport.bitwiseAnd(var9 + var6Lifetime4, 7));
                  }
                }
              }
              if (param1 &&
                var16Lifetime1 != 0) {
                SoundCache.field_d[(var9 + var6Lifetime4) / 8] = (byte)ChatContextAndLeaderboardSupport.bitwiseAnd((int) SoundCache.field_d[(var9 + var6Lifetime4) / 8], ~(1 << ChatContextAndLeaderboardSupport.bitwiseAnd(var6Lifetime4 + var9, 7)));
              }
              if (var9 >= 0 &&
                var17.field_Db) {
                if (null == LobbyTableRow.field_qc) {
                  var18_ref = null;
                } else {
                  if (null == LobbyTableRow.field_qc[var7]) {
                    var18_ref = null;
                  } else {
                    var18_ref = LobbyTableRow.field_qc[var7][var9];
                  }
                }
                if (null == FullscreenAndMenuSupport.field_f) {
                  var19 = null;
                } else {
                  if (null != FullscreenAndMenuSupport.field_f[var7]) {
                    var19 = FullscreenAndMenuSupport.field_f[var7][var9];
                  } else {
                    var19 = null;
                  }
                }
                var20 = null;
                if (var19 != null &&
                  !((String) (var19)).equals(var18_ref)) {
                  var20 = var19;
                }
                var21 = null;
                if (var13 != 0) {
                  var21 = LobbyAndAccountResources.field_a;
                  var22 = var21;
                  var25 = var22;
                  var22 = var25;
                  var21 = var22;
                  var22 = var21;
                } else {
                  if (var10 == 0) {
                    if (var11 != 0) {
                      var22_int = ClientLoadingAndRosterSupport.field_b[var7][var9] - ChessMenuAndNotationSupport.field_b;
                      if (var22_int == 1) {
                        var21 = DefaultWidgetThemeSupport.field_a;
                      } else {
                        var21 = MatchingFieldValidator.substituteIndexedPlaceholders(LobbyNoticeAndLoadingText.field_b, new String[]{Integer.toString(var22_int)}, (byte) -119);
                      }
                    }
                    if (var12 != 0) {
                      var31 = MatchingFieldValidator.substituteIndexedPlaceholders(CachedArchiveSource.field_B, new String[]{Integer.toString(ModalDialogHost.field_W), Integer.toString(ProgressReplyAndPointerSupport.field_k[var7][var9])}, (byte) -74);
                      var22 = var31;
                      var25 = var22;
                      var22 = var25;
                      var21 = var22;
                      var22 = var31;
                      if (var21 != null) {
                        var21 = (String) (var21) + "<br>" + var31;
                      } else {
                        var21 = var31;
                      }
                    }
                    if (var14 != 0) {
                      var22 = ProgressMessageDialog.field_Eb;
                      if (var15 > 0 &&
                        null != AccountAndClientServiceSupport.field_b &&
                        var15 <= AccountAndClientServiceSupport.field_b.length &&
                        AccountAndClientServiceSupport.field_b[var15 - 1] != null) {
                        var22 = AccountAndClientServiceSupport.field_b[-1 + var15][0];
                      }
                      if (var21 != null) {
                        var21 = (String) (var21) + "<br>" + (String) (var22);
                      } else {
                        var21 = var22;
                      }
                    }
                  } else {
                    var21 = AlphaWidgetContainer.field_Q;
                  }
                }
                if (var4_int != 0 &&
                  !MatchPointerControl.field_g) {
                  var22 = null;
                  if (LobbyTabbedPanel.field_Gb) {
                    var22 = "</col>" + DisplayMode.field_h + "<col=A00000>";
                    var25Lifetime1 = var22;
                    var22 = var25Lifetime1;
                    var25Lifetime1Lifetime1 = var22;
                    var22 = var25Lifetime1Lifetime1;
                    var21 = var22;
                  }
                  var23 = 0;
                  for (var24 = 0; var24 < var7; var24++) {
                    if (StartupArchiveAndPanelStyle.field_d[var24]) {
                      var25_ref = "</col>" + MidiNoteMask.field_n[var24] + "<col=A00000>";
                      var22 = var25_ref;
                      var21 = var22;
                      var22 = var25_ref;
                      if (var22 == null) {
                        var22 = var25_ref;
                        var21 = var22;
                        var21 = var22;
                      } else {
                        var23 = 1;
                        var22 = (String) (var22) + ", " + var25_ref;
                      }
                    }
                  }
                  if (var23 != 0) {
                    var21 = RoundedTextButton.field_G + (String) (var22);
                  } else {
                    var21 = MatchingFieldValidator.substituteIndexedPlaceholders(TextLineMetrics.field_b, new String[]{(String) (var22)}, (byte) -100);
                  }
                }
                if (var21 != null) {
                  var32 = "<col=A00000>" + (String) (var21);
                  var33 = Bzip2State.replaceAllLiteral("<br>", "<br><col=A00000>", var32, (byte) 107);
                  if (var20 != null) {
                    var20 = (String) (var20) + "<br>" + var33;
                  } else {
                    var20 = var33;
                  }
                }
                if (var20 != null) {
                  ReportPlayerPanel.field_Mb = (String) (var20);
                }
              }
              if (!param1) {
                stackIn_328_0 = var17;
                stackIn_329_1 = (MatchPointerControl.field_g) && (param0.field_sc[var7] == (byte)var9);
                stackIn_328_0.field_gb = stackIn_329_1;
              } else {
                if (-1 == var9) {
                  var17.field_gb = true;
                  var27 = var6Lifetime4;
                  var18Lifetime1 = var27;
                  while (var27 < var30.length + (var6Lifetime4 - 1)) {
                    stackIn_318_0 = var17;
                    stackIn_318_1 = var17.field_gb;
                    stackIn_319_2 = ((SoundCache.field_d[var27 / 8] & 1 << (7 & var27)) == 0);
                    stackIn_318_0.field_gb = stackIn_318_1 & stackIn_319_2;
                    var27++;
                  }
                } else {
                  stackIn_321_0 = var17;
                  stackIn_321_1 = 0;
                  stackIn_321_2 = SoundCache.field_d[(var6Lifetime4 + var9) / 8];
                  stackIn_321_3 = 1 << (var6Lifetime4 + var9 & 7);
                  stackIn_324_1 = (stackIn_321_1 != (stackIn_321_2 & stackIn_321_3));
                  stackIn_321_0.field_gb = stackIn_324_1;
                }
              }
              stackIn_333_0 = var17;
              stackIn_334_1 = (var4_int != 0) && (var16Lifetime1 == 0);
              stackIn_333_0.field_tb = stackIn_334_1;
            }
            var6Lifetime4 = var6Lifetime4 + (255 & NamedSpriteAndAccountUiSupport.field_e[var7]);
          }
          if (var5 != 0) {
            if (param1) {
              return;
            }
            ImageProducerRasterBuffer.writeLobbyTableOptions(126, param2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_343_0 = var4;
          stackIn_343_1 = new StringBuilder().append("t.C(");
          if (param0 == null) {
            stackIn_344_2 = "null";
          } else {
            stackIn_344_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_343_0), ((StringBuilder) (Object) stackIn_343_1).append(stackIn_344_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        super.drawWidget(param0, param1, -89, param3);
        if (0 != param1) {
          return;
        }
        if (param2 > -80) {
          UiWidget var6 = (UiWidget) null;
          this.handleKey('￩', -83, 68, (UiWidget) null);
        }
        BitmapFont var5 = AccountUiAndPackedDataSupport.field_b;
        if (null != this.field_O) {
          var5.drawParagraph(LobbyFrameAndArchiveSupport.field_f, this.field_u + param3, param0 + this.field_r, this.field_y, 20, 16777215, -1, 0, 0, var5.field_t + var5.field_C);
        }
    }

    NameSuggestionsPanel(NameSuggestionListener param0) {
        super(0, 0, 0, 0, (WidgetRenderer) null);
        try {
          this.field_N = param0;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "t.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final void setNameSuggestions(String[] param0, int param1) {
        int var4_int = 0;
        int var5 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        WidgetTextLinkRenderer var4 = null;
        int var6 = 0;
        var6 = Chess.field_G;
        try {
          this.field_I.clear(-31023);
          if (param0 != null &&
            0 != param0.length) {
            var3_int = param0.length;
            this.field_O = new String[var3_int];
            for (var4_int = 0; var3_int > var4_int; var4_int++) {
              this.field_O[var4_int] = MouseInputHandler.canonicalizeDisplayName((CharSequence) ((Object) param0[var4_int]), (byte) -70).replace(' ', ' ');
            }
            if (param1 != -1) {
              field_P = (int[]) null;
            }
            var4 = new WidgetTextLinkRenderer(AccountUiAndPackedDataSupport.field_b, 0, 1);
            this.field_R = new InteractiveWidget[1 + var3_int];
            for (var5 = 0; var3_int > var5; var5++) {
              this.field_R[var5] = new InteractiveWidget(this.field_O[var5], (WidgetEventListener) (this));
              this.field_R[var5].field_n = (WidgetRenderer) ((Object) var4);
              this.field_R[var5].field_j = NumericDateInputWidget.field_Y;
              this.field_R[var5].setBounds(var5 * 16 + 20, 34, 15, 80, 0);
              this.addChild(this.field_R[var5], 95);
            }
            this.field_R[var3_int] = new InteractiveWidget(SecondaryNodeDeque.field_d, (WidgetEventListener) (this));
            this.field_R[var3_int].field_n = (WidgetRenderer) ((Object) var4);
            this.field_R[var3_int].setBounds((var3_int + 1) * 16 + 20, 34, 15, 100, 0);
            this.addChild(this.field_R[var3_int], 95);
            return;
          }
          this.field_O = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_18_0 = var3;
          stackIn_18_1 = new StringBuilder().append("t.A(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, int param4) {
        int var6_int = 0;
        int var7 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = Chess.field_G;
        try {
          if (param4 != -24221) {
            this.drawWidget(59, -126, 113, 15);
          }
          for (var6_int = 0; this.field_O.length > var6_int; var6_int++) {
            if (param0 == this.field_R[var6_int]) {
              this.field_N.onNameSuggestionSelected(this.field_O[var6_int], (byte) -121);
            }
          }
          if (this.field_R[this.field_O.length] == param0) {
            this.field_N.onNameSuggestionsRefreshRequested(120);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_14_0 = var6;
          stackIn_14_1 = new StringBuilder().append("t.DA(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 != 8) {
          return;
        }
        field_P = null;
        field_K = null;
        field_M = null;
        field_L = (boolean[][]) null;
    }

    final boolean handleKey(char param0, int param1, int param2, UiWidget param3) {
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_9_0 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (param1 == 98) {
            stackIn_6_0 = this.focusPreviousChild(param3, 27964);
            return stackIn_6_0;
          }
          if (param1 != 99) {
            return false;
          }
          stackIn_9_0 = this.focusNextChild(param3, (byte) -73);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("t.KA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    static {
        field_P = new int[]{64, 48};
        field_Q = true;
        field_M = new int[8192];
    }
}
