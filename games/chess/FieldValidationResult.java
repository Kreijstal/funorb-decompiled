/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FieldValidationResult {
    static ProgressDialog field_e;
    static int field_c;
    static long field_b;
    static int field_a;
    static int[] field_d;

    final static boolean hasActiveFullscreenDialog(int param0) {
        boolean stackIn_6_0 = false;
        if (param0 <= 107) {
          FieldValidationResult.clearStaticReferences((byte) -116);
        }
        stackIn_6_0 = (null != DropTargetWidgetContainer.field_V) && (DropTargetWidgetContainer.field_V.getTopOpenDialog(-120) != null);
        return stackIn_6_0;
    }

    final static Boolean takePendingAccountValidationResult(int param0) {
        if (param0 != -28850) {
          return (Boolean) null;
        }
        Boolean var1 = AccountResultAndMouseInputState.field_b;
        AccountResultAndMouseInputState.field_b = null;
        return var1;
    }

    final static void updateLobbyGameRows(int param0, int param1, boolean param2, byte param3, int param4, int param5, boolean param6) {
        int var18_int = 0;
        int var22_int = 0;
        LobbyWidget dupTemp$0 = null;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        StringBuilder discarded$4 = null;
        ScrollableLobbyPanel stackIn_3_0 = null;
        boolean stackIn_4_1 = false;
        int stackIn_11_0 = 0;
        LobbyTableRow stackIn_13_0;
        LobbyWidget stackIn_13_1;
        LobbyWidget stackIn_13_2;
        long stackIn_13_3;
        LobbyWidget stackIn_14_1 = null;
        LobbyWidget stackIn_14_2 = null;
        LobbyWidget stackIn_14_4 = null;
        LobbyTableRow stackIn_32_0;
        LobbyWidget stackIn_32_1;
        LobbyWidget stackIn_32_2;
        long stackIn_32_3;
        LobbyWidget stackIn_33_1;
        LobbyWidget stackIn_33_2;
        LobbyWidget stackIn_33_4;
        int stackIn_37_0 = 0;
        int stackIn_72_0 = 0;
        int stackIn_81_0 = 0;
        RgbSprite[] stackIn_83_0 = null;
        int stackIn_84_1 = 0;
        RgbSprite[] stackIn_89_0 = null;
        int stackIn_92_1 = 0;
        String stackIn_157_0 = null;
        String stackIn_165_0 = null;
        String stackIn_170_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        IntrusiveDeque var8 = null;
        long var9 = 0L;
        Object var11 = null;
        LobbyTableRow var12 = null;
        int var13 = 0;
        int var14 = 0;
        LobbyWidget var18 = null;
        LobbyWidget var19 = null;
        LobbyWidget var20 = null;
        LobbyWidget var21 = null;
        LobbyWidget var22 = null;
        LobbyWidget var23 = null;
        LobbyWidget var24 = null;
        LobbyWidget var25 = null;
        LobbyWidget var26 = null;
        LobbyWidget var27 = null;
        LobbyWidget var28 = null;
        LobbyWidget var29 = null;
        LobbyWidget var30 = null;
        int var31 = 0;
        String var32 = null;
        int var33_int = 0;
        String var33 = null;
        int var34_int = 0;
        String var34 = null;
        Object var35 = null;
        int var36 = 0;
        int var37_int = 0;
        StringBuilder var37 = null;
        int var38_int = 0;
        String var38 = null;
        int var39 = 0;
        int var40 = 0;
        int var41 = 0;
        RgbSprite var42 = null;
        LobbyWidget var43 = null;
        LobbyWidget var44 = null;
        LobbyWidget var45 = null;
        LobbyWidget var46 = null;
        LobbyWidget var47 = null;
        LobbyWidget var48 = null;
        LobbyWidget var49 = null;
        Object var50 = null;
        RgbSprite var50_ref = null;
        Object var51 = null;
        RgbSprite var51_ref = null;
        Object var52 = null;
        RgbSprite var52_ref = null;
        Object var53 = null;
        RgbSprite var53_ref = null;
        RgbSprite var54 = null;
        int var14Lifetime1;
        int var33_intLifetime1;
        int var34_intLifetime1;
        int var34_intLifetime2;
        int var36Lifetime1;
        int var36Lifetime2;
        int var37_intLifetime1;
        int var38_intLifetime1;
        int var39Lifetime1;
        var50 = null;
        var51 = null;
        var52 = null;
        var53 = null;
        var41 = Chess.field_G;
        try {
          stackIn_3_0 = LobbyWidget.field_zb;
          stackIn_4_1 = (LobbyWidget.field_zb == ClientClockAndDisplaySupport.field_d);
          var7_int = ((ScrollableLobbyPanel) (Object) stackIn_3_0).updateScrollablePanel(stackIn_4_1, param2, 2, param5 * (SoundCache.field_g + 2) * 4, 2 * (SoundCache.field_g + 2), 0) ? 1 : 0;
          var8 = LobbyWidget.field_zb.field_Kb.field_I;
          var9 = ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2);
          if (param3 >= -63) {
            field_d = (int[]) null;
          }
          var11 = null;
          var12 = (LobbyTableRow) (var8.beginBackward(-18110));
          while (var12 != null) {
            var13 = 0;
            if (var12.field_I == null) {
              var12.field_Qb = new LobbyWidget(0L, TypeZeroEncodedNameCredentials.field_v);
              stackIn_11_0 = param4 | param1;
              var14 = stackIn_11_0;
              var12.addChildWidget((byte) 127, var12.field_Qb);
              var12.field_Qb.field_fb = 1;
              var12.field_uc = new LobbyWidget(0L, QuickChatParameterType.field_f);
              var12.addChildWidget((byte) 125, var12.field_uc);
              var12.field_Zb = new LobbyWidget(0L, TypeZeroEncodedNameCredentials.field_v);
              var12.addChildWidget((byte) 126, var12.field_Zb);
              var12.field_Zb.field_z = 0;
              var12.field_nc = new LobbyWidget(0L, TypeZeroEncodedNameCredentials.field_v);
              var12.addChildWidget((byte) 125, var12.field_nc);
              var12.field_nc.field_z = 0;
              var12.field_tc = new LobbyWidget(0L, QuickChatParameterType.field_f);
              var12.addChildWidget((byte) 123, var12.field_tc);
              var12.field_tc.field_fb = 2;
              stackIn_13_0 = var12;
              stackIn_13_1 = null;
              stackIn_13_2 = null;
              stackIn_13_3 = 0L;
              if (AccountSessionState.field_c) {
                stackIn_14_1 = null;
                stackIn_14_2 = null;
                stackIn_14_4 = TypeZeroEncodedNameCredentials.field_v;
              } else {
                stackIn_14_1 = null;
                stackIn_14_2 = null;
                stackIn_14_4 = QuickChatParameterType.field_f;
              }
              stackIn_13_0.field_fc = new LobbyWidget(stackIn_13_3, stackIn_14_4);
              var12.addChildWidget((byte) 123, var12.field_fc);
              var12.field_Ob = new LobbyWidget[LobbySessionSupport.field_e];
              var12.field_kc = new LobbyWidget(0L, (LobbyWidget) null);
              if (0 != (var14 & 1 << BufferedSocket.field_p)) {
                var12.field_fc.addChildWidget((byte) 125, var12.field_kc);
              }
              var12.field_Eb = new LobbyWidget(0L, (LobbyWidget) null);
              if ((1 << IntrusiveDequeIterator.field_f & var14) != 0) {
                var12.field_fc.addChildWidget((byte) 125, var12.field_Eb);
              }
              var12.field_Ib = new LobbyWidget(0L, (LobbyWidget) null);
              if ((1 << SocketArchiveNetworkClient.field_t & var14) != 0) {
                var12.field_fc.addChildWidget((byte) 125, var12.field_Ib);
              }
              var12.field_Wb = new LobbyWidget(0L, (LobbyWidget) null);
              if ((1 << IsaacCipher.field_d & var14) != 0) {
                var12.field_fc.addChildWidget((byte) 124, var12.field_Wb);
              }
              var45 = var12.field_kc;
              var44 = var12.field_Wb;
              var43 = var12.field_Eb;
              var12.field_Ib.field_cb = 1;
              var43.field_cb = 1;
              var44.field_cb = 1;
              var45.field_cb = 1;
              for (var18_int = 0; LobbySessionSupport.field_e > var18_int; var18_int++) {
                var12.field_Ob[var18_int] = new LobbyWidget(0L, (LobbyWidget) null);
                if ((1 << BoundedRandomAccessFile.field_h + var18_int & var14) != 0) {
                  var12.field_fc.addChildWidget((byte) 125, var12.field_Ob[var18_int]);
                }
                var12.field_Ob[var18_int].field_cb = 1;
              }
              stackIn_32_0 = var12;
              stackIn_32_1 = null;
              stackIn_32_2 = null;
              stackIn_32_3 = 0L;
              if (!AccountSessionState.field_c) {
                stackIn_33_1 = null;
                stackIn_33_2 = null;
                stackIn_33_4 = TypeZeroEncodedNameCredentials.field_v;
              } else {
                stackIn_33_1 = null;
                stackIn_33_2 = null;
                stackIn_33_4 = QuickChatParameterType.field_f;
              }
              stackIn_32_0.field_gc = new LobbyWidget(stackIn_32_3, stackIn_33_4);
              var12.addChildWidget((byte) 124, var12.field_gc);
              var12.field_gc.field_fb = 2;
              var12.field_Nb = new LobbyWidget(0L, QuickChatParameterType.field_f);
              var12.addChildWidget((byte) 127, var12.field_Nb);
              var12.field_mc = new LobbyWidget(0L, MarkerSliderRenderer.field_k);
              var12.addChildWidget((byte) 127, var12.field_mc);
              var12.field_Lb = new LobbyWidget(0L, MarkerSliderRenderer.field_k);
              var12.addChildWidget((byte) 127, var12.field_Lb);
              var12.field_Sb = new LobbyWidget(0L, EditableTextField.field_P);
              var12.addChildWidget((byte) 123, var12.field_Sb);
              var12.hideDescendantAppearances(0);
              var12.field_Rb = new LobbyWidget(0L, BrowserLoginMethod.field_b);
              var13 = 1;
              var12.addChildWidget((byte) 124, var12.field_Rb);
            }
            var12.field_Qb.field_db = null;
            stackIn_37_0 = (!var12.field_Vb) ? param4 : param1;
            var14Lifetime1 = stackIn_37_0;
            var12.field_Qb.field_pb = 0;
            var46 = var12.field_Qb;
            var46.field_M = 0;
            var12.field_Rb.field_db = null;
            var12.field_Rb.field_pb = 0;
            var47 = var12.field_Rb;
            var47.field_M = 0;
            var12.field_uc.field_db = null;
            var48 = var12.field_uc;
            var12.field_uc.field_pb = 0;
            var12.field_Zb.field_db = null;
            var48.field_M = 0;
            var12.field_Zb.field_pb = 0;
            var18 = var12.field_Zb;
            var18.field_M = 0;
            var12.field_nc.field_db = null;
            var19 = var12.field_nc;
            var12.field_nc.field_pb = 0;
            var19.field_M = 0;
            var12.field_tc.field_db = null;
            var20 = var12.field_tc;
            var12.field_tc.field_pb = 0;
            var12.field_fc.field_db = null;
            var20.field_M = 0;
            var12.field_fc.field_pb = 0;
            var21 = var12.field_fc;
            var21.field_M = 0;
            for (var22_int = 0; var22_int < LobbySessionSupport.field_e; var22_int++) {
              var12.field_Ob[var22_int].field_jb = null;
              var23 = var12.field_Ob[var22_int];
              var12.field_Ob[var22_int].field_pb = 0;
              var23.field_M = 0;
            }
            var12.field_kc.field_jb = null;
            var12.field_kc.field_pb = 0;
            var22 = var12.field_kc;
            var22.field_M = 0;
            var12.field_Wb.field_jb = null;
            var49 = var12.field_Wb;
            var12.field_Wb.field_pb = 0;
            var12.field_Eb.field_jb = null;
            var49.field_M = 0;
            var24 = var12.field_Eb;
            var12.field_Eb.field_pb = 0;
            var24.field_M = 0;
            var12.field_Ib.field_jb = null;
            var25 = var12.field_Ib;
            var12.field_Ib.field_pb = 0;
            var12.field_gc.field_db = null;
            var25.field_M = 0;
            var26 = var12.field_gc;
            var12.field_gc.field_pb = 0;
            var26.field_M = 0;
            var12.field_Nb.field_db = null;
            var12.field_Nb.field_pb = 0;
            var27 = var12.field_Nb;
            var12.field_mc.field_db = null;
            var27.field_M = 0;
            var28 = var12.field_mc;
            var12.field_mc.field_pb = 0;
            var12.field_Lb.field_db = null;
            var28.field_M = 0;
            var12.field_Lb.field_pb = 0;
            var29 = var12.field_Lb;
            var12.field_Sb.field_db = null;
            var29.field_M = 0;
            var30 = var12.field_Sb;
            var12.field_Sb.field_pb = 0;
            var30.field_M = 0;
            var12.field_M = LobbyWidget.field_zb.field_Kb.field_M;
            var31 = 0;
            var32 = var12.field_Gb;
            if (!var12.isTableOutsideSecondaryList(-23901)) {
              boolean decompiledFrameRemainder1 = true;
              if (var12.field_Vb) {
                if (var12.field_pc >= 0) {
                  var12.field_Qb.field_db = LeaderboardQuery.field_n;
                } else {
                  if (var12.field_ac && (var12.field_Pb ||
                    var12.field_dc)) {
                    var12.field_Rb.field_db = LobbyActionAndBoardResources.field_b;
                    decompiledFrameRemainder1 = false;
                  }
                  else {
                    if (var12.field_Mb == 2) {
                      var12.field_Rb.field_db = IsaacCipher.field_l;
                    } else {
                      var12.field_Qb.field_db = LogoMaterialRecord.field_d;
                    }
                  }
                }
              } else {
                if (!var12.field_Pb &&
                  !var12.field_dc) {
                  if (var12.field_Yb) {
                    var12.field_Qb.field_db = AudioVolumeAndLobbyText.field_a;
                  } else {
                    var12.field_Qb.field_db = FullscreenAndMenuSupport.field_h;
                  }
                  decompiledFrameRemainder1 = false;
                }
                else {
                  var12.field_Rb.field_db = LobbyActionAndBoardResources.field_b;
                }
              }
              if (null != var12.field_Rb.field_db) {
                var12.field_Rb.setWidgetBounds(0, 68, -2147483648, SoundCache.field_g, var31);
              } else {
                var12.field_Qb.setWidgetBounds(0, 68, -2147483648, SoundCache.field_g, var31);
              }
              var12.field_uc.field_db = BitmapFont.truncateWithEllipsis(var12.field_uc.field_xb, var32, 78);
              var12.field_uc.setWidgetBounds(70, 78, -2147483648, SoundCache.field_g, var31);
              if (var12.field_uc.field_F &&
                !var12.field_uc.field_db.equals(var32)) {
                ReportPlayerPanel.field_Mb = var32;
              }
              var12.field_Zb.field_db = Integer.toString(var12.field_Xb);
              if (!var12.field_ac) {
                var12.field_Zb.field_fb = 1;
                var12.field_Zb.setWidgetBounds(150, 48, -2147483648, SoundCache.field_g, var31);
              } else {
                var12.field_Zb.field_fb = 2;
                var12.field_nc.field_db = "/" + var12.field_hc;
                var33_int = (-var12.field_nc.field_xb.stringWidth("/") + 348) / 2;
                var12.field_Zb.setWidgetBounds(150, var33_int - 150, -2147483648, SoundCache.field_g, var31);
                var12.field_nc.setWidgetBounds(var33_int, -var33_int + 198, -2147483648, SoundCache.field_g, var31);
              }
              var12.field_tc.field_db = Integer.toString(var12.field_Ub);
              var12.field_tc.setWidgetBounds(200, 48, -2147483648, SoundCache.field_g, var31);
              stackIn_72_0 = (AccountSessionState.field_c) ? 250 : 200;
              var33_intLifetime1 = stackIn_72_0;
              var12.field_fc.setWidgetBounds(var33_intLifetime1, -var33_intLifetime1 + 365 - 2, -2147483648, SoundCache.field_g, var31);
              var34_int = QuickChatPhraseCache.field_e;
              if ((var14Lifetime1 & 1 << BufferedSocket.field_p) != 0) {
                var50_ref = AccountAndArchiveBootstrapSupport.field_b[var12.field_ic];
                var12.field_kc.field_jb = var50_ref;
                var12.field_kc.setWidgetBounds(var34_int, var50_ref.field_v, -2147483648, var12.field_fc.field_pb, 0);
                var34_int = var34_int + (var50_ref.field_v + QuickChatPhraseCache.field_e);
              }
              if ((var14Lifetime1 & 1 << IntrusiveDequeIterator.field_f) != 0) {
                if (!var12.field_Pb) {
                  stackIn_81_0 = (var12.field_dc) ? 1 : 0;
                } else {
                  stackIn_81_0 = 1;
                }
                var36 = stackIn_81_0;
                stackIn_83_0 = EmailSyntaxResult.field_c;
                if (var36 == 0) {
                  stackIn_84_1 = 0;
                } else {
                  stackIn_84_1 = 1;
                }
                var51_ref = stackIn_83_0[stackIn_84_1];
                var12.field_Eb.field_jb = var51_ref;
                var12.field_Eb.setWidgetBounds(var34_int, var51_ref.field_v, -2147483648, var12.field_fc.field_pb, 0);
                var34_int = var34_int + (QuickChatPhraseCache.field_e + var51_ref.field_v);
              }
              if ((1 << SocketArchiveNetworkClient.field_t & var14Lifetime1) != 0) {
                var52_ref = NoticeStyleAndSpriteSupport.field_c[-1 + var12.field_Mb];
                var12.field_Ib.field_jb = var52_ref;
                var12.field_Ib.setWidgetBounds(var34_int, var52_ref.field_v, -2147483648, var12.field_fc.field_pb, 0);
                var34_int = var34_int + (var52_ref.field_v + QuickChatPhraseCache.field_e);
              }
              if ((var14Lifetime1 & 1 << IsaacCipher.field_d) != 0) {
                stackIn_89_0 = DualLinkDeque.field_c;
                if (var12.field_lc) {
                  stackIn_92_1 = 1;
                } else {
                  stackIn_92_1 = 0;
                }
                var53_ref = stackIn_89_0[stackIn_92_1];
                var12.field_Wb.field_jb = var53_ref;
                var12.field_Wb.setWidgetBounds(var34_int, var53_ref.field_v, -2147483648, var12.field_fc.field_pb, 0);
                var34_int = var34_int + (var53_ref.field_v + QuickChatPhraseCache.field_e);
              }
              if (null != ClientContextException.field_b) {
                for (var36Lifetime1 = 0; LobbySessionSupport.field_e > var36Lifetime1; var36Lifetime1++) {
                  if (ClientContextException.field_b[var36Lifetime1] != null &&
                    (1 << BoundedRandomAccessFile.field_h + var36Lifetime1 & var14Lifetime1) != 0) {
                    var42 = ClientContextException.field_b[var36Lifetime1][255 & var12.field_sc[var36Lifetime1]];
                    var54 = var42;
                    var12.field_Ob[var36Lifetime1].field_jb = var42;
                    var12.field_Ob[var36Lifetime1].setWidgetBounds(var34_int, var54.field_v, -2147483648, var12.field_fc.field_pb, 0);
                    var34_int = var34_int + (var54.field_v + QuickChatPhraseCache.field_e);
                  }
                }
              }
              var36Lifetime2 = (var12.field_fc.field_M - var34_int) / 2;
              if (var36Lifetime2 > 0) {
                var12.field_kc.field_mb = var12.field_kc.field_mb + var36Lifetime2;
                var12.field_Eb.field_mb = var12.field_Eb.field_mb + var36Lifetime2;
                var12.field_Ib.field_mb = var12.field_Ib.field_mb + var36Lifetime2;
                var12.field_Wb.field_mb = var12.field_Wb.field_mb + var36Lifetime2;
                for (var37_int = 0; LobbySessionSupport.field_e > var37_int; var37_int++) {
                  dupTemp$0 = var12.field_Ob[var37_int];
                  dupTemp$0.field_mb = dupTemp$0.field_mb + var36Lifetime2;
                }
              }
              if (var12.field_Vb) {
                var37_intLifetime1 = var12.field_pc;
                if (var37_intLifetime1 < 0) {
                  var37_intLifetime1 = (int)(-var12.field_Jb + var9);
                }
                var38_int = var37_intLifetime1 / 1000;
                var39 = var38_int / 60;
                var38_int = var38_int % 60;
                if (var39 >= 60) {
                  var40 = var39 / 60;
                  var39 = var39 % 60;
                  var12.field_gc.field_db = var40 + ":" + var39 / 10 + var39 % 10 + ":" + var38_int / 10 + var38_int % 10;
                } else {
                  var12.field_gc.field_db = var39 + ":" + var38_int / 10 + var38_int % 10;
                }
              }
              var12.field_gc.setWidgetBounds(365, -365 + var12.field_M, -2147483648, SoundCache.field_g, var31);
              var31 = var31 + SoundCache.field_g;
              if (var12.field_ec != null) {
                var31 += 2;
                var37 = new StringBuilder(64);
                discarded$1 = var37.append(ClientContextException.field_i);
                discarded$2 = var37.append(var12.field_ec[0]);
                for (var38_intLifetime1 = 1; var12.field_Xb > var38_intLifetime1; var38_intLifetime1++) {
                  discarded$3 = var37.append(", ");
                  discarded$4 = var37.append(var12.field_ec[var38_intLifetime1]);
                }
                var38 = var37.toString();
                var12.field_Nb.field_db = var38;
                var39Lifetime1 = var12.field_Nb.field_xb.lineCount(var38, var12.field_M - 2 * var12.field_Nb.field_z);
                var12.field_Nb.setWidgetBounds(0, var12.field_M, -2147483648, var39Lifetime1 * SoundCache.field_g, var31);
                var31 = var31 + SoundCache.field_g * var39Lifetime1;
              }
              if (var12.field_dc) {
                var12.field_mc.field_db = MatchingFieldValidator.substituteIndexedPlaceholders(FullscreenFocusCanvas.field_j, new String[]{var32}, (byte) -53);
                var12.field_mc.setWidgetBounds(BirthDateValidator.field_g, -(2 * BirthDateValidator.field_g) + var12.field_M, -2147483648, SoundCache.field_g, var31);
                var31 = var31 + SoundCache.field_g;
              }
              if (var12.field_Tb) {
                var12.field_Lb.field_db = MatchingFieldValidator.substituteIndexedPlaceholders(QuickChatHelpOverlay.field_Hb, new String[]{var32}, (byte) -105);
                var12.field_Lb.setWidgetBounds(BirthDateValidator.field_g, -(2 * BirthDateValidator.field_g) + var12.field_M, -2147483648, SoundCache.field_g, var31);
                var31 = var31 + SoundCache.field_g;
              }
            }
            var33 = FullscreenFocusCanvas.getLobbyGameClosureMessage(var12.field_jc, var32, -3);
            if (var33 != null) {
              var34_intLifetime1 = var12.field_Sb.field_xb.lineCount(var33, var12.field_M - BirthDateValidator.field_g - BirthDateValidator.field_g);
              var12.field_Sb.field_db = var33;
              var12.field_Sb.field_eb = var12.field_Hb * 256 / ChessPieceAndFontSupport.field_g;
              var12.field_Sb.setWidgetBounds(BirthDateValidator.field_g, -(BirthDateValidator.field_g * 2) + var12.field_M, -2147483648, var34_intLifetime1 * SoundCache.field_g, var31);
              var31 = var31 + SoundCache.field_g * var34_intLifetime1;
            }
            if (var7_int == 0) {
              var12.field_N = var31 - var12.field_pb;
            }
            if (var13 != 0) {
              LobbyWidget.field_zb.field_Kb.positionWidgetBelow(true, (LobbyWidget) (var11), 2, var12);
            }
            for (var34_intLifetime2 = 0; LobbySessionSupport.field_e > var34_intLifetime2; var34_intLifetime2++) {
              if (var12.field_Ob[var34_intLifetime2].field_F) {
                if (FullscreenAndMenuSupport.field_f == null) {
                  var35 = null;
                } else {
                  if (FullscreenAndMenuSupport.field_f[var34_intLifetime2] != null) {
                    var35 = FullscreenAndMenuSupport.field_f[var34_intLifetime2][var12.field_sc[var34_intLifetime2] & 255];
                  } else {
                    var35 = null;
                  }
                }
                if (var35 == null) {
                  ReportPlayerPanel.field_Mb = MidiNoteMask.field_n[var34_intLifetime2];
                } else {
                  ReportPlayerPanel.field_Mb = MidiNoteMask.field_n[var34_intLifetime2] + " - " + (String) (var35);
                }
              }
            }
            if (var12.field_kc.field_F) {
              if (var12.field_ic == 1) {
                var34 = BufferedRandomAccessFile.field_g;
              } else {
                var34 = ModelResourceBase.field_a[var12.field_ic];
              }
              ReportPlayerPanel.field_Mb = ChessBoardRenderer.field_R + " - " + var34;
            }
            if (var12.field_Wb.field_F) {
              if (!var12.field_lc) {
                stackIn_157_0 = BrowserLoginMethod.field_h;
              } else {
                stackIn_157_0 = LoginBootstrapSupport.field_h;
              }
              ReportPlayerPanel.field_Mb = stackIn_157_0;
            }
            if (var12.field_Eb.field_F) {
              if (!var12.field_Pb &&
                !var12.field_dc) {
                if (!var12.field_ac) {
                  stackIn_165_0 = QuickChatParameterAndSpriteSupport.field_c;
                } else {
                  stackIn_165_0 = FrameTimer.field_a;
                }
              } else {
                stackIn_165_0 = SecondaryNodeHashTable.field_l;
              }
              ReportPlayerPanel.field_Mb = stackIn_165_0;
            }
            if (var12.field_Ib.field_F) {
              if (2 == var12.field_Mb) {
                stackIn_170_0 = TextFieldFrameRenderer.field_G;
              } else {
                stackIn_170_0 = LobbyAndAccountResources.field_b;
              }
              ReportPlayerPanel.field_Mb = stackIn_170_0;
            }
            boolean decompiledFrameRemainder0 = true;
            if (var12.field_L != 0) {
              if (var12.isTableOutsideSecondaryList(-23901)) {
                var12 = (LobbyTableRow) (var8.nextBackward((byte) -126));
                continue;
              }
              if (0 != var12.field_Rb.field_L) {
                if (var12.field_Vb && (!var12.field_ac ||
                  !var12.field_Pb &&
                  !var12.field_dc)) {
                  AccountAndClientServiceSupport.writeSpectateTableRequest(param0, (byte) 126, var12.getLobbyTableId((byte) -98));
                  decompiledFrameRemainder0 = false;
                }
                else {
                  TextLineMetrics.writeAcceptTableInvitation(param0, 3, var12.getLobbyTableId((byte) -125));
                }
              } else {
                GrowableIntArray.openLobbyTableContextMenu(var32, var12, (byte) 94, param6);
              }
            }
            var12 = (LobbyTableRow) (var8.nextBackward((byte) -126));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var7), "mk.E(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_e = null;
        if (param0 > -51) {
          field_d = (int[]) null;
        }
    }

    final static boolean isStartupLogoAnimationFinished(byte param0) {
        int var1 = -115 % ((param0 + 25) / 51);
        return LobbyActionAndBoardResources.field_a > 250 ? true : false;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_b = 0L;
        IntrusiveDeque discarded$0 = new IntrusiveDeque();
    }
}
