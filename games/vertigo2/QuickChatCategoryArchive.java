/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatCategoryArchive {
    static String field_d;
    private Archive field_b;
    private WeightedObjectCache field_i;
    private Archive field_a;
    static int field_h;
    static GzipDecompressor field_g;
    static String field_c;
    static ArgbSprite field_e;
    static byte[][] field_f;
    static String field_j;

    final static ClientWidgetTheme getLoginWidgetTheme(int param0) {
        if (null == CellularNoiseTextureFilter.field_P) {
          CellularNoiseTextureFilter.field_P = new ClientWidgetTheme();
          CellularNoiseTextureFilter.field_P.initializeDefaultWidgetTheme(WeightedCacheEntry.field_x, -2);
          CellularNoiseTextureFilter.field_P.field_l = 5;
          CellularNoiseTextureFilter.field_P.field_n = LevelSelectionList.field_N;
          CellularNoiseTextureFilter.field_P.field_o = 14;
          CellularNoiseTextureFilter.field_P.field_r = 0;
          CellularNoiseTextureFilter.field_P.field_m = 6;
          CellularNoiseTextureFilter.field_P.field_a = 4;
          CellularNoiseTextureFilter.field_P.field_b = 7697781;
          CellularNoiseTextureFilter.field_P.field_d = 2763306;
        }
        int var1 = 98 / ((param0 - 63) / 43);
        return CellularNoiseTextureFilter.field_P;
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 104 % ((-58 - param0) / 49);
        field_j = null;
        field_f = (byte[][]) null;
        field_e = null;
        field_g = null;
        field_c = null;
        field_d = null;
    }

    final static void updateLobbyRoomListRows(int param0, int param1, int param2, boolean param3, boolean param4, int param5, int param6) {
        int var18_int = 0;
        int var22_int = 0;
        UiPanel dupTemp$0 = null;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        StringBuilder discarded$4 = null;
        ScrollableWidgetPane stackIn_3_0;
        int stackIn_3_1;
        int stackIn_3_2;
        boolean stackIn_3_3;
        boolean stackIn_4_4 = false;
        LobbyRoom stackIn_11_0;
        UiPanel stackIn_11_1;
        UiPanel stackIn_11_2;
        long stackIn_11_3;
        UiPanel stackIn_12_1 = null;
        UiPanel stackIn_12_2 = null;
        UiPanel stackIn_12_4 = null;
        LobbyRoom stackIn_28_0;
        UiPanel stackIn_28_1;
        UiPanel stackIn_28_2;
        long stackIn_28_3;
        UiPanel stackIn_29_1;
        UiPanel stackIn_29_2;
        UiPanel stackIn_29_4;
        int stackIn_33_0 = 0;
        int stackIn_66_0 = 0;
        int stackIn_77_0 = 0;
        Sprite[] stackIn_79_0 = null;
        int stackIn_80_1 = 0;
        Sprite[] stackIn_87_0 = null;
        int stackIn_88_1 = 0;
        String stackIn_153_0 = null;
        String stackIn_162_0 = null;
        String stackIn_167_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        IntrusiveDeque var8 = null;
        long var9 = 0L;
        Object var11 = null;
        LobbyRoom var12 = null;
        int var13 = 0;
        int var14 = 0;
        UiPanel var18 = null;
        UiPanel var19 = null;
        UiPanel var20 = null;
        UiPanel var21 = null;
        UiPanel var22 = null;
        UiPanel var23 = null;
        UiPanel var24 = null;
        UiPanel var25 = null;
        UiPanel var26 = null;
        UiPanel var27 = null;
        UiPanel var28 = null;
        UiPanel var29 = null;
        UiPanel var30 = null;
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
        Sprite var42 = null;
        UiPanel var43 = null;
        UiPanel var44 = null;
        UiPanel var45 = null;
        UiPanel var46 = null;
        UiPanel var47 = null;
        UiPanel var48 = null;
        UiPanel var49 = null;
        Object var50 = null;
        Sprite var50_ref = null;
        Object var51 = null;
        Sprite var51_ref = null;
        Object var52 = null;
        Sprite var52_ref = null;
        Object var53 = null;
        Sprite var53_ref = null;
        Sprite var54 = null;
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
        var41 = Vertigo2.field_L ? 1 : 0;
        try {
          stackIn_3_0 = CachedArchiveSource.field_v;
          stackIn_3_1 = param5 * (8 + Archive.field_f * 4);
          stackIn_3_2 = 2;
          stackIn_3_3 = param3;
          stackIn_4_4 = (AlphaWidgetContainer.field_M == CachedArchiveSource.field_v);
          var7_int = ((ScrollableWidgetPane) (Object) stackIn_3_0).layoutContentAndPollScroll(stackIn_3_1, stackIn_3_2, stackIn_3_3, stackIn_4_4, -56, (Archive.field_f + 2) * 2) ? 1 : 0;
          var8 = CachedArchiveSource.field_v.field_Nb.field_M;
          var9 = SpriteArchiveAndClientClock.correctedCurrentTimeMillis(param6 + 109);
          var11 = null;
          if (param6 != 0) {
            return;
          }
          var12 = (LobbyRoom) (var8.beginBackward((byte) 100));
          while (var12 != null) {
            var13 = 0;
            if (null == var12.field_M) {
              var14 = param1 | param0;
              var12.field_rc = new UiPanel(0L, PlayerListAndMusicLoadingResources.field_b);
              var12.addChildWidget(var12.field_rc, param6 + 120);
              var12.field_rc.field_O = 1;
              var12.field_Vb = new UiPanel(0L, IterableNodeHashTable.field_b);
              var12.addChildWidget(var12.field_Vb, 124);
              var12.field_cc = new UiPanel(0L, PlayerListAndMusicLoadingResources.field_b);
              var12.addChildWidget(var12.field_cc, 124);
              var12.field_cc.field_R = 0;
              var12.field_ac = new UiPanel(0L, PlayerListAndMusicLoadingResources.field_b);
              var12.addChildWidget(var12.field_ac, param6 + 124);
              var12.field_ac.field_R = 0;
              var12.field_gc = new UiPanel(0L, IterableNodeHashTable.field_b);
              var12.addChildWidget(var12.field_gc, 122);
              var12.field_gc.field_O = 2;
              stackIn_11_0 = var12;
              stackIn_11_1 = null;
              stackIn_11_2 = null;
              stackIn_11_3 = 0L;
              if (MidiPcmStream.field_S) {
                stackIn_12_1 = null;
                stackIn_12_2 = null;
                stackIn_12_4 = PlayerListAndMusicLoadingResources.field_b;
              } else {
                stackIn_12_1 = null;
                stackIn_12_2 = null;
                stackIn_12_4 = IterableNodeHashTable.field_b;
              }
              stackIn_11_0.field_pc = new UiPanel(stackIn_11_3, stackIn_12_4);
              var12.addChildWidget(var12.field_pc, 124);
              var12.field_Zb = new UiPanel[BrickPatternTextureFilter.field_A];
              var12.field_jc = new UiPanel(0L, (UiPanel) null);
              if ((1 << DiskCacheWorker.field_b & var14) != 0) {
                var12.field_pc.addChildWidget(var12.field_jc, param6 + 124);
              }
              var12.field_ec = new UiPanel(0L, (UiPanel) null);
              if ((var14 & 1 << QuickChatPhraseArchive.field_c) != 0) {
                var12.field_pc.addChildWidget(var12.field_ec, param6 + 118);
              }
              var12.field_wc = new UiPanel(0L, (UiPanel) null);
              if (0 != (1 << ContactListInput.field_a & var14)) {
                var12.field_pc.addChildWidget(var12.field_wc, param6 ^ 126);
              }
              var12.field_Kb = new UiPanel(0L, (UiPanel) null);
              if (0 != (var14 & 1 << RadialSelectorWidget.field_K)) {
                var12.field_pc.addChildWidget(var12.field_Kb, 127);
              }
              var45 = var12.field_jc;
              var44 = var12.field_Kb;
              var12.field_wc.field_ab = 1;
              var43 = var12.field_ec;
              var43.field_ab = 1;
              var44.field_ab = 1;
              var45.field_ab = 1;
              for (var18_int = 0; BrickPatternTextureFilter.field_A > var18_int; var18_int++) {
                var12.field_Zb[var18_int] = new UiPanel(0L, (UiPanel) null);
                if ((1 << RectangleTexturePrimitive.field_n + var18_int & var14) != 0) {
                  var12.field_pc.addChildWidget(var12.field_Zb[var18_int], 121);
                }
                var12.field_Zb[var18_int].field_ab = 1;
              }
              stackIn_28_0 = var12;
              stackIn_28_1 = null;
              stackIn_28_2 = null;
              stackIn_28_3 = 0L;
              if (!MidiPcmStream.field_S) {
                stackIn_29_1 = null;
                stackIn_29_2 = null;
                stackIn_29_4 = PlayerListAndMusicLoadingResources.field_b;
              } else {
                stackIn_29_1 = null;
                stackIn_29_2 = null;
                stackIn_29_4 = IterableNodeHashTable.field_b;
              }
              stackIn_28_0.field_Ob = new UiPanel(stackIn_28_3, stackIn_29_4);
              var12.addChildWidget(var12.field_Ob, 126);
              var12.field_Ob.field_O = 2;
              var12.field_Jb = new UiPanel(0L, IterableNodeHashTable.field_b);
              var12.addChildWidget(var12.field_Jb, param6 + 127);
              var12.field_Ib = new UiPanel(0L, LobbyTabAndPlayerListState.field_e);
              var12.addChildWidget(var12.field_Ib, 121);
              var12.field_bc = new UiPanel(0L, LobbyTabAndPlayerListState.field_e);
              var12.addChildWidget(var12.field_bc, 118);
              var12.field_Rb = new UiPanel(0L, AccountRequestState.field_b);
              var12.addChildWidget(var12.field_Rb, param6 + 125);
              var12.inheritParentDrawStateInChildren(-2147483648);
              var12.field_nc = new UiPanel(0L, YawTransformConfiguration.field_c);
              var12.addChildWidget(var12.field_nc, param6 ^ 122);
              var13 = 1;
            }
            stackIn_33_0 = (var12.field_kc) ? param0 : param1;
            var14Lifetime1 = stackIn_33_0;
            var12.field_rc.field_S = null;
            var12.field_rc.field_db = 0;
            var46 = var12.field_rc;
            var12.field_nc.field_S = null;
            var46.field_Fb = 0;
            var12.field_nc.field_db = 0;
            var47 = var12.field_nc;
            var47.field_Fb = 0;
            var12.field_Vb.field_S = null;
            var12.field_Vb.field_db = 0;
            var48 = var12.field_Vb;
            var48.field_Fb = 0;
            var12.field_cc.field_S = null;
            var18 = var12.field_cc;
            var12.field_cc.field_db = 0;
            var12.field_ac.field_S = null;
            var18.field_Fb = 0;
            var12.field_ac.field_db = 0;
            var19 = var12.field_ac;
            var12.field_gc.field_S = null;
            var19.field_Fb = 0;
            var12.field_gc.field_db = 0;
            var20 = var12.field_gc;
            var12.field_pc.field_S = null;
            var20.field_Fb = 0;
            var12.field_pc.field_db = 0;
            var21 = var12.field_pc;
            var21.field_Fb = 0;
            for (var22_int = 0; BrickPatternTextureFilter.field_A > var22_int; var22_int++) {
              var12.field_Zb[var22_int].field_Db = null;
              var23 = var12.field_Zb[var22_int];
              var12.field_Zb[var22_int].field_db = 0;
              var23.field_Fb = 0;
            }
            var12.field_jc.field_Db = null;
            var12.field_jc.field_db = 0;
            var22 = var12.field_jc;
            var12.field_Kb.field_Db = null;
            var22.field_Fb = 0;
            var12.field_Kb.field_db = 0;
            var49 = var12.field_Kb;
            var49.field_Fb = 0;
            var12.field_ec.field_Db = null;
            var12.field_ec.field_db = 0;
            var24 = var12.field_ec;
            var24.field_Fb = 0;
            var12.field_wc.field_Db = null;
            var25 = var12.field_wc;
            var12.field_wc.field_db = 0;
            var25.field_Fb = 0;
            var12.field_Ob.field_S = null;
            var26 = var12.field_Ob;
            var12.field_Ob.field_db = 0;
            var12.field_Jb.field_S = null;
            var26.field_Fb = 0;
            var12.field_Jb.field_db = 0;
            var27 = var12.field_Jb;
            var12.field_Ib.field_S = null;
            var27.field_Fb = 0;
            var28 = var12.field_Ib;
            var12.field_Ib.field_db = 0;
            var28.field_Fb = 0;
            var12.field_bc.field_S = null;
            var29 = var12.field_bc;
            var12.field_bc.field_db = 0;
            var12.field_Rb.field_S = null;
            var29.field_Fb = 0;
            var12.field_Rb.field_db = 0;
            var30 = var12.field_Rb;
            var30.field_Fb = 0;
            var12.field_Fb = CachedArchiveSource.field_v.field_Nb.field_Fb;
            var31 = 0;
            var32 = var12.field_Nb;
            if (!var12.isUnlinkedLobbyRoom(param6 + 4043)) {
              boolean decompiledFrameRemainder1 = true;
              if (var12.field_kc) {
                if (0 > var12.field_Yb) {
                  if (var12.field_vc && (var12.field_dc ||
                    var12.field_Sb)) {
                    var12.field_nc.field_S = LobbyAndChatMessages.field_e;
                    decompiledFrameRemainder1 = false;
                  }
                  else {
                    if (var12.field_xc != 2) {
                      var12.field_rc.field_S = RotationQuaternion.field_h;
                    } else {
                      var12.field_nc.field_S = ThreeSliceButtonStyle.field_C;
                    }
                  }
                } else {
                  var12.field_rc.field_S = QuickChatHelpPanel.field_Mb;
                }
              } else {
                if (!var12.field_dc &&
                  !var12.field_Sb) {
                  if (!var12.field_Mb) {
                    var12.field_rc.field_S = LinearRemapTextureFilter.field_B;
                  } else {
                    var12.field_rc.field_S = MouseWheelInput.field_i;
                  }
                  decompiledFrameRemainder1 = false;
                }
                else {
                  var12.field_nc.field_S = LobbyAndChatMessages.field_e;
                }
              }
              if (var12.field_nc.field_S == null) {
                var12.field_rc.setBoundsAndResetScroll(116, 68, Archive.field_f, var31, 0);
              } else {
                var12.field_nc.setBoundsAndResetScroll(77, 68, Archive.field_f, var31, 0);
              }
              var12.field_Vb.field_S = BitmapFont.truncateWithEllipsis(var12.field_Vb.field_z, var32, 78);
              var12.field_Vb.setBoundsAndResetScroll(77, 78, Archive.field_f, var31, 70);
              if (var12.field_Vb.field_pb &&
                !var12.field_Vb.field_S.equals(var32)) {
                NumericDateInputWidget.field_S = var32;
              }
              var12.field_cc.field_S = Integer.toString(var12.field_Qb);
              if (!var12.field_vc) {
                var12.field_cc.field_O = 1;
                var12.field_cc.setBoundsAndResetScroll(param6 ^ 111, 48, Archive.field_f, var31, 150);
              } else {
                var12.field_ac.field_S = "/" + var12.field_uc;
                var12.field_cc.field_O = 2;
                var33_int = (-var12.field_ac.field_z.stringWidth("/") + 348) / 2;
                var12.field_cc.setBoundsAndResetScroll(param6 ^ 99, var33_int - 150, Archive.field_f, var31, 150);
                var12.field_ac.setBoundsAndResetScroll(118, 198 - var33_int, Archive.field_f, var31, var33_int);
              }
              var12.field_gc.field_S = Integer.toString(var12.field_tc);
              var12.field_gc.setBoundsAndResetScroll(param6 + 101, 48, Archive.field_f, var31, 200);
              stackIn_66_0 = (MidiPcmStream.field_S) ? 250 : 200;
              var33_intLifetime1 = stackIn_66_0;
              var12.field_pc.setBoundsAndResetScroll(83, -2 + (-var33_intLifetime1 + 365), Archive.field_f, var31, var33_intLifetime1);
              var34_int = Archive.field_j;
              if ((var14Lifetime1 & 1 << DiskCacheWorker.field_b) != 0) {
                var50_ref = SocketArchiveNetworkClient.field_r[var12.field_Ub];
                var12.field_jc.field_Db = var50_ref;
                var12.field_jc.setBoundsAndResetScroll(92, var50_ref.field_x, var12.field_pc.field_db, 0, var34_int);
                var34_int = var34_int + (Archive.field_j + var50_ref.field_x);
              }
              if ((var14Lifetime1 & 1 << QuickChatPhraseArchive.field_c) != 0) {
                if (!var12.field_dc) {
                  stackIn_77_0 = (var12.field_Sb) ? 1 : 0;
                } else {
                  stackIn_77_0 = 1;
                }
                var36 = stackIn_77_0;
                stackIn_79_0 = LobbyInitializationAndMath.field_c;
                if (var36 == 0) {
                  stackIn_80_1 = 0;
                } else {
                  stackIn_80_1 = 1;
                }
                var51_ref = stackIn_79_0[stackIn_80_1];
                var12.field_ec.field_Db = var51_ref;
                var12.field_ec.setBoundsAndResetScroll(param6 ^ 90, var51_ref.field_x, var12.field_pc.field_db, 0, var34_int);
                var34_int = var34_int + (Archive.field_j + var51_ref.field_x);
              }
              if ((var14Lifetime1 & 1 << ContactListInput.field_a) != 0) {
                var52_ref = MedalTimeAndNameStatus.field_a[-1 + var12.field_xc];
                var12.field_wc.field_Db = var52_ref;
                var12.field_wc.setBoundsAndResetScroll(78, var52_ref.field_x, var12.field_pc.field_db, 0, var34_int);
                var34_int = var34_int + (var52_ref.field_x + Archive.field_j);
              }
              if ((var14Lifetime1 & 1 << RadialSelectorWidget.field_K) != 0) {
                stackIn_87_0 = DisplayNameSelectionPanel.field_I;
                if (!var12.field_Tb) {
                  stackIn_88_1 = 0;
                } else {
                  stackIn_88_1 = 1;
                }
                var53_ref = stackIn_87_0[stackIn_88_1];
                var12.field_Kb.field_Db = var53_ref;
                var12.field_Kb.setBoundsAndResetScroll(84, var53_ref.field_x, var12.field_pc.field_db, 0, var34_int);
                var34_int = var34_int + (Archive.field_j + var53_ref.field_x);
              }
              if (null != TextureDrawingPrimitive.field_c) {
                for (var36Lifetime1 = 0; var36Lifetime1 < BrickPatternTextureFilter.field_A; var36Lifetime1++) {
                  if (null != TextureDrawingPrimitive.field_c[var36Lifetime1] &&
                    (var14Lifetime1 & 1 << RectangleTexturePrimitive.field_n + var36Lifetime1) != 0) {
                    var42 = TextureDrawingPrimitive.field_c[var36Lifetime1][255 & var12.field_fc[var36Lifetime1]];
                    var54 = var42;
                    var12.field_Zb[var36Lifetime1].field_Db = var42;
                    var12.field_Zb[var36Lifetime1].setBoundsAndResetScroll(90, var54.field_x, var12.field_pc.field_db, 0, var34_int);
                    var34_int = var34_int + (Archive.field_j + var54.field_x);
                  }
                }
              }
              var36Lifetime2 = (var12.field_pc.field_Fb - var34_int) / 2;
              if (var36Lifetime2 > 0) {
                var12.field_jc.field_wb = var12.field_jc.field_wb + var36Lifetime2;
                var12.field_ec.field_wb = var12.field_ec.field_wb + var36Lifetime2;
                var12.field_wc.field_wb = var12.field_wc.field_wb + var36Lifetime2;
                var12.field_Kb.field_wb = var12.field_Kb.field_wb + var36Lifetime2;
                for (var37_int = 0; var37_int < BrickPatternTextureFilter.field_A; var37_int++) {
                  dupTemp$0 = var12.field_Zb[var37_int];
                  dupTemp$0.field_wb = dupTemp$0.field_wb + var36Lifetime2;
                }
              }
              if (var12.field_kc) {
                var37_intLifetime1 = var12.field_Yb;
                if (var37_intLifetime1 < 0) {
                  var37_intLifetime1 = (int)(var9 - var12.field_Pb);
                }
                var38_int = var37_intLifetime1 / 1000;
                var39 = var38_int / 60;
                var38_int = var38_int % 60;
                if (var39 >= 60) {
                  var40 = var39 / 60;
                  var39 = var39 % 60;
                  var12.field_Ob.field_S = var40 + ":" + var39 / 10 + var39 % 10 + ":" + var38_int / 10 + var38_int % 10;
                } else {
                  var12.field_Ob.field_S = var39 + ":" + var38_int / 10 + var38_int % 10;
                }
              }
              var12.field_Ob.setBoundsAndResetScroll(124, var12.field_Fb - 365, Archive.field_f, var31, 365);
              var31 = var31 + Archive.field_f;
              if (var12.field_Hb != null) {
                var31 += 2;
                var37 = new StringBuilder(64);
                discarded$1 = var37.append(ScrollableWidgetPane.field_Ib);
                discarded$2 = var37.append(var12.field_Hb[0]);
                for (var38_intLifetime1 = 1; var12.field_Qb > var38_intLifetime1; var38_intLifetime1++) {
                  discarded$3 = var37.append(", ");
                  discarded$4 = var37.append(var12.field_Hb[var38_intLifetime1]);
                }
                var38 = var37.toString();
                var12.field_Jb.field_S = var38;
                var39Lifetime1 = var12.field_Jb.field_z.lineCount(var38, var12.field_Fb - var12.field_Jb.field_R * 2);
                var12.field_Jb.setBoundsAndResetScroll(param6 + 73, var12.field_Fb, Archive.field_f * var39Lifetime1, var31, 0);
                var31 = var31 + Archive.field_f * var39Lifetime1;
              }
              if (var12.field_Sb) {
                var12.field_Ib.field_S = Vertigo2.substituteIndexedPlaceholders(new String[]{var32}, FaceNormal.field_e, 111);
                var12.field_Ib.setBoundsAndResetScroll(101, var12.field_Fb - 2 * NetworkArchiveRequest.field_G, Archive.field_f, var31, NetworkArchiveRequest.field_G);
                var31 = var31 + Archive.field_f;
              }
              if (var12.field_qc) {
                var12.field_bc.field_S = Vertigo2.substituteIndexedPlaceholders(new String[]{var32}, FractalNoiseTextureFilter.field_I, 81);
                var12.field_bc.setBoundsAndResetScroll(117, -(NetworkArchiveRequest.field_G * 2) + var12.field_Fb, Archive.field_f, var31, NetworkArchiveRequest.field_G);
                var31 = var31 + Archive.field_f;
              }
            }
            var33 = ArchiveRequest.getLobbyRoomStatusMessage((byte) -27, var32, var12.field_Lb);
            if (var33 != null) {
              var34_intLifetime1 = var12.field_Rb.field_z.lineCount(var33, -NetworkArchiveRequest.field_G + var12.field_Fb - NetworkArchiveRequest.field_G);
              var12.field_Rb.field_U = 256 * var12.field_ic / ConstantMonochromeTextureFilter.field_D;
              var12.field_Rb.field_S = var33;
              var12.field_Rb.setBoundsAndResetScroll(param6 + 100, var12.field_Fb - NetworkArchiveRequest.field_G * 2, var34_intLifetime1 * Archive.field_f, var31, NetworkArchiveRequest.field_G);
              var31 = var31 + var34_intLifetime1 * Archive.field_f;
            }
            if (var7_int == 0) {
              var12.field_kb = var31 - var12.field_db;
            }
            if (var13 != 0) {
              CachedArchiveSource.field_v.field_Nb.positionWidgetBelow((byte) 109, (UiPanel) (var11), var12, 2);
            }
            for (var34_intLifetime2 = 0; BrickPatternTextureFilter.field_A > var34_intLifetime2; var34_intLifetime2++) {
              if (var12.field_Zb[var34_intLifetime2].field_pb) {
                if (AnimatedMenuBackdrop.field_f == null) {
                  var35 = null;
                } else {
                  if (AnimatedMenuBackdrop.field_f[var34_intLifetime2] == null) {
                    var35 = null;
                  } else {
                    var35 = AnimatedMenuBackdrop.field_f[var34_intLifetime2][255 & var12.field_fc[var34_intLifetime2]];
                  }
                }
                if (var35 != null) {
                  NumericDateInputWidget.field_S = RandomLineTextureFilter.field_C[var34_intLifetime2] + " - " + (String) (var35);
                } else {
                  NumericDateInputWidget.field_S = RandomLineTextureFilter.field_C[var34_intLifetime2];
                }
              }
            }
            if (var12.field_jc.field_pb) {
              if (var12.field_Ub == 1) {
                var34 = WavePatternTextureFilter.field_z;
              } else {
                var34 = AccountNameAndModeSupport.field_c[var12.field_Ub];
              }
              NumericDateInputWidget.field_S = LobbyAndLoginResources.field_c + " - " + var34;
            }
            if (var12.field_Kb.field_pb) {
              if (!var12.field_Tb) {
                stackIn_153_0 = WeaveTextureFilter.field_y;
              } else {
                stackIn_153_0 = SavedLoginMethod.field_d;
              }
              NumericDateInputWidget.field_S = stackIn_153_0;
            }
            if (var12.field_ec.field_pb) {
              if (!var12.field_dc &&
                !var12.field_Sb) {
                if (var12.field_vc) {
                  stackIn_162_0 = ServerReplyDispatcher.field_a;
                } else {
                  stackIn_162_0 = NetworkArchiveRequest.field_E;
                }
              } else {
                stackIn_162_0 = TileTextureFilter.field_E;
              }
              NumericDateInputWidget.field_S = stackIn_162_0;
            }
            if (var12.field_wc.field_pb) {
              if (var12.field_xc == 2) {
                stackIn_167_0 = SpectatorOverlayResources.field_c;
              } else {
                stackIn_167_0 = ChatHistoryAndClientUi.field_e;
              }
              NumericDateInputWidget.field_S = stackIn_167_0;
            }
            boolean decompiledFrameRemainder0 = true;
            if (var12.field_tb != 0 &&
              !var12.isUnlinkedLobbyRoom(4043)) {
              if (var12.field_nc.field_tb != 0) {
                if (var12.field_kc && (!var12.field_vc ||
                  !var12.field_dc &&
                  !var12.field_Sb)) {
                  LobbyPlayerRow.sendSpectateGameRequest(param2, (byte) -47, var12.getLobbyRoomId((byte) -38));
                  decompiledFrameRemainder0 = false;
                }
                else {
                  AccountNameAvailabilityValidator.sendJoinRoomRequest(param2, (byte) 60, var12.getLobbyRoomId((byte) -38));
                }
              } else {
                QuickChatParameterType.openLobbyRoomContextMenu((byte) 117, var12, var32, param4);
              }
            }
            var12 = (LobbyRoom) (var8.nextBackward(param6 ^ 61));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var7), "uo.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    final QuickChatCategoryDefinition getQuickChatCategory(int param0, boolean param1) {
        byte[] var4 = null;
        QuickChatCategoryDefinition var3 = (QuickChatCategoryDefinition) (this.field_i.getAndRefreshRecency((long)param0, (byte) 96));
        if (!param1) {
          return (QuickChatCategoryDefinition) null;
        }
        if (var3 != null) {
          return var3;
        }
        if (param0 < 32768) {
          var4 = this.field_a.getFile(0, param0, (byte) -12);
        } else {
          var4 = this.field_b.getFile(0, 32767 & param0, (byte) -57);
        }
        var3 = new QuickChatCategoryDefinition();
        if (var4 != null) {
          var3.decodeCategoryDefinition(new PacketBuffer(var4), -1);
        }
        if (param0 >= 32768) {
          var3.markCategoryLinksAsShared((byte) 89);
        }
        this.field_i.putValue((long)param0, var3, (byte) -89);
        return var3;
    }

    QuickChatCategoryArchive(int param0, Archive param1, Archive param2) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        this.field_i = new WeightedObjectCache(64);
        try {
          this.field_a = param1;
          this.field_b = param2;
          if (null != this.field_a) {
            this.field_a.getFileCapacity(0, (byte) -59);
          }
          if (null != this.field_b) {
            this.field_b.getFileCapacity(0, (byte) -61);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_8_0 = runtimeException;
          stackIn_8_1 = new StringBuilder().append("uo.<init>(").append(param0).append(',');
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
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    static {
        field_c = "(<%0> players want to join)";
        field_g = new GzipDecompressor();
        field_f = new byte[50][];
        field_j = "Friends";
    }
}
