/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

final class GasCloudAnimation extends EventAnimation {
    private int field_A;
    private int field_F;
    private int[][] field_D;
    private int field_y;
    static Random field_I;
    private int field_x;
    private int field_G;
    private GasCloudEvent field_w;
    static String[] field_v;
    private int field_z;
    static int field_C;
    static String field_B;
    static Sprite[] field_H;

    final boolean isFinished(byte param0) {
        int var3 = 0;
        int var2;
        int var7;
        int var4;
        int var5;
        TemporaryTileEffectAndLobbyState var6;
        int var2Lifetime1;
        var7 = BachelorFridge.field_y;
        if (this.field_l == 100) {
          for (var2 = 0; this.field_z > var2; var2++) {
            for (var3 = 0; var3 < this.field_x; var3++) {
              if (this.field_D[var2][var3] == 1) {
                var4 = -this.field_A + (var2 + this.field_F);
                var5 = this.field_G - (this.field_y - var3);
                if (var4 >= 0 &&
                  this.screen.field_h.width > var4 &&
                  var5 >= 0 &&
                  var5 < this.screen.field_h.height) {
                  var6 = new TemporaryTileEffectAndLobbyState(this.screen, var4, var5);
                  ((TileEffect) ((Object) var6)).attachTileEffect(0);
                }
              }
            }
          }
          MusicPatchPcmStream.playBattleSampleWithGain(256, -1, 23);
        }
        int fieldTemp$0 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (0 <= fieldTemp$0) {
          return false;
        }
        var2Lifetime1 = -32 / ((param0 - 71) / 47);
        this.checkGasCloudAnimationGuard(69);
        return true;
    }

    public static void releaseStatics(byte param0) {
        field_B = null;
        field_I = null;
        field_v = null;
        if (param0 != -40) {
          field_B = (String) null;
        }
        field_H = null;
    }

    final static Sprite[] createStatusIconFrameSprites(byte param0, int param1, int param2) {
        int var3 = -126 % ((param0 - 14) / 52);
        return ChatComposerAndPacketNode.createUniformNineSliceFrame(param2, 1, (byte) 106, param1);
    }

    final static String formatCompactExceptionTrace(int param0, Throwable param1) throws IOException {
        String var2;
        PrintWriter var4;
        String var5;
        BufferedReader var6;
        String var7;
        String var8;
        int var9;
        int var10;
        String var11;
        int var12;
        int var13;
        ClientException var14;
        StringWriter var15;
        String var16;
        String var17;
        String var18;
        String var19;
        String var2Lifetime1;
        String var2Lifetime2;
        String var2Lifetime3;
        String var11Lifetime1;
        String var11Lifetime2;
        String var11Lifetime3;
        String var2Lifetime3Lifetime1;
        String var2Lifetime3Lifetime2;
        String var2Lifetime3Lifetime3;
        String var2Lifetime3Lifetime4;
        String var2Lifetime3Lifetime5;
        String var2Lifetime3Lifetime6;
        String var2Lifetime3Lifetime7;
        String var2Lifetime3Lifetime8;
        String var2Lifetime3Lifetime9;
        String var2Lifetime3Lifetime10;
        String var2Lifetime3Lifetime11;
        String var2Lifetime3Lifetime12;
        String var11Lifetime3Lifetime1;
        var13 = BachelorFridge.field_y;
        if (!(param1 instanceof ClientException)) {
          var2 = "";
          var11 = var2;
        } else {
          var14 = (ClientException) ((Object) param1);
          var2 = var14.context + " | ";
          param1 = var14.cause;
        }
        var15 = new StringWriter();
        var4 = new PrintWriter((Writer) ((Object) var15));
        param1.printStackTrace(var4);
        if (param0 <= 92) {
          GasCloudAnimation.updateLobbyRosterPanel(false, true, 92, -95, -6, -4, -5);
        }
        var4.close();
        var5 = var15.toString();
        var2Lifetime1 = var5;
        var11Lifetime1 = var5;
        var6 = new BufferedReader((Reader) ((Object) new StringReader(var5)));
        var7 = var6.readLine();
        var2Lifetime2 = var7;
        var11Lifetime2 = var7;
        while (true) {
          var8 = var6.readLine();
          var2Lifetime3 = var8;
          var11Lifetime3 = var8;
          var2Lifetime3Lifetime1 = var11Lifetime3;
          if (var8 == null) {
            var2Lifetime3Lifetime2 = var11Lifetime3;
            var11Lifetime3 = var2Lifetime3Lifetime2;
            var2Lifetime3Lifetime2 = var11Lifetime3;
            var2Lifetime3Lifetime2 = var2Lifetime3Lifetime2 + "| " + var7;
            return var2Lifetime3Lifetime2;
          }
          var9 = var8.indexOf('(');
          var10 = var8.indexOf(')', var9 + 1);
          if (var9 == -1) {
            var11Lifetime3Lifetime1 = var8;
            var2Lifetime3Lifetime3 = var11Lifetime3Lifetime1;
            var2Lifetime3Lifetime3 = var11Lifetime3Lifetime1;
          } else {
            var11Lifetime3Lifetime1 = var8.substring(0, var9);
          }
          var16 = var11Lifetime3Lifetime1.trim();
          var2Lifetime3Lifetime4 = var16;
          var2Lifetime3Lifetime5 = var16;
          var17 = var16.substring(1 + var16.lastIndexOf(' '));
          var2Lifetime3Lifetime6 = var17;
          var2Lifetime3Lifetime7 = var17;
          var18 = var17.substring(var17.lastIndexOf('\t') + 1);
          var2Lifetime3Lifetime8 = var18;
          var2Lifetime3Lifetime9 = var18;
          var19 = var2Lifetime3Lifetime9 + var18;
          var2Lifetime3Lifetime10 = var19;
          var2Lifetime3Lifetime11 = var19;
          var2Lifetime3Lifetime12 = var19;
          if (var9 != -1) {
            if (var10 == -1) {
              var2Lifetime3Lifetime12 = var2Lifetime3Lifetime12 + ' ';
              continue;
            }
            var12 = var8.indexOf(".java:", var9);
            if (var12 >= 0) {
              var2Lifetime3Lifetime12 = var19 + var8.substring(var12 + 5, var10);
            }
          }
          var2Lifetime3Lifetime12 = var2Lifetime3Lifetime12 + ' ';
        }
    }

    final static void updateLobbyRosterPanel(boolean param0, boolean param1, int param2, int param3, int param4, int param5, int param6) {
        int var19_int = 0;
        int var23_int = 0;
        UiComponent dupTemp$0 = null;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        StringBuilder discarded$4 = null;
        VerticalScrollPane stackIn_3_0;
        int stackIn_3_1;
        int stackIn_3_2;
        int stackIn_3_3;
        boolean stackIn_4_4;
        int stackIn_8_0 = 0;
        int stackIn_8_1 = 0;
        LobbyGameRosterEntry stackIn_10_0;
        UiComponent stackIn_10_1;
        UiComponent stackIn_10_2;
        long stackIn_10_3;
        UiComponent stackIn_11_1 = null;
        UiComponent stackIn_11_2 = null;
        UiComponent stackIn_11_4 = null;
        LobbyGameRosterEntry stackIn_30_0;
        UiComponent stackIn_30_1;
        UiComponent stackIn_30_2;
        long stackIn_30_3;
        UiComponent stackIn_31_1;
        UiComponent stackIn_31_2;
        UiComponent stackIn_31_4;
        int stackIn_35_0 = 0;
        int stackIn_70_0 = 0;
        int stackIn_79_0 = 0;
        Sprite[] stackIn_81_0 = null;
        int stackIn_82_1 = 0;
        Sprite[] stackIn_89_0 = null;
        int stackIn_90_1 = 0;
        String stackIn_154_0 = null;
        String stackIn_163_0 = null;
        String stackIn_169_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        IntrusiveDeque var9 = null;
        long var10 = 0L;
        Object var12 = null;
        LobbyGameRosterEntry var13 = null;
        int var14 = 0;
        int var15 = 0;
        UiComponent var19 = null;
        UiComponent var20 = null;
        UiComponent var21 = null;
        UiComponent var22 = null;
        UiComponent var23 = null;
        UiComponent var24 = null;
        UiComponent var25 = null;
        UiComponent var26 = null;
        UiComponent var27 = null;
        UiComponent var28 = null;
        UiComponent var29 = null;
        UiComponent var30 = null;
        UiComponent var31 = null;
        int var32 = 0;
        String var33 = null;
        int var34_int = 0;
        String var34 = null;
        int var35_int = 0;
        String var35 = null;
        Object var36 = null;
        int var37 = 0;
        int var38_int = 0;
        StringBuilder var38 = null;
        int var39_int = 0;
        String var39 = null;
        int var40 = 0;
        int var41 = 0;
        int var42 = 0;
        Sprite var43 = null;
        UiComponent var44 = null;
        UiComponent var45 = null;
        UiComponent var46 = null;
        UiComponent var47 = null;
        UiComponent var48 = null;
        UiComponent var49 = null;
        UiComponent var50 = null;
        Object var51 = null;
        Sprite var51_ref = null;
        Object var52 = null;
        Sprite var52_ref = null;
        Object var53 = null;
        Sprite var53_ref = null;
        Object var54 = null;
        Sprite var54_ref = null;
        Sprite var55 = null;
        int var15Lifetime1;
        int var34_intLifetime1;
        int var35_intLifetime1;
        int var35_intLifetime2;
        int var37Lifetime1;
        int var37Lifetime2;
        int var38_intLifetime1;
        int var39_intLifetime1;
        int var40Lifetime1;
        var51 = null;
        var52 = null;
        var53 = null;
        var54 = null;
        var42 = BachelorFridge.field_y;
        try {
          var8 = -121 % ((51 - param2) / 45);
          stackIn_3_0 = LobbyJoinActionState.field_n;
          stackIn_3_1 = 2 * (LeaderboardRequestAndNoticeState.field_h + 2);
          stackIn_3_2 = 2;
          stackIn_3_3 = param3 * (LeaderboardRequestAndNoticeState.field_h * 4 + 8);
          stackIn_4_4 = (QuickChatAndRetryState.field_m == LobbyJoinActionState.field_n);
          var7_int = ((VerticalScrollPane) (Object) stackIn_3_0).handleVerticalScrollInput(stackIn_3_1, stackIn_3_2, stackIn_3_3, stackIn_4_4, param1, true) ? 1 : 0;
          var9 = LobbyJoinActionState.field_n.field_vb.children;
          var10 = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
          var12 = null;
          var13 = (LobbyGameRosterEntry) (var9.beginForward((byte) 90));
          while (var13 != null) {
            var14 = 0;
            if (var13.children == null) {
              stackIn_8_0 = param6;
              stackIn_8_1 = param4;
              var15 = stackIn_8_0 | stackIn_8_1;
              var13.field_hc = new UiComponent(0L, CreatureTypeCatalogAndRowStyle.field_l);
              var13.addChildComponent(-1, var13.field_hc);
              var13.field_hc.field_N = 1;
              var13.field_Hb = new UiComponent(0L, ClientException.field_c);
              var13.addChildComponent(-1, var13.field_Hb);
              var13.field_yb = new UiComponent(0L, CreatureTypeCatalogAndRowStyle.field_l);
              var13.addChildComponent(-1, var13.field_yb);
              var13.field_yb.field_L = 0;
              var13.field_Yb = new UiComponent(0L, CreatureTypeCatalogAndRowStyle.field_l);
              var13.addChildComponent(-1, var13.field_Yb);
              var13.field_Yb.field_L = 0;
              var13.field_vb = new UiComponent(0L, ClientException.field_c);
              var13.addChildComponent(-1, var13.field_vb);
              var13.field_vb.field_N = 2;
              stackIn_10_0 = var13;
              stackIn_10_1 = null;
              stackIn_10_2 = null;
              stackIn_10_3 = 0L;
              if (IntrusiveDeque.field_c) {
                stackIn_11_1 = null;
                stackIn_11_2 = null;
                stackIn_11_4 = CreatureTypeCatalogAndRowStyle.field_l;
              } else {
                stackIn_11_1 = null;
                stackIn_11_2 = null;
                stackIn_11_4 = ClientException.field_c;
              }
              stackIn_10_0.field_Db = new UiComponent(stackIn_10_3, stackIn_11_4);
              var13.addChildComponent(-1, var13.field_Db);
              var13.field_Ab = new UiComponent[CreatureActionPanelState.field_q];
              var13.field_xb = new UiComponent(0L, (UiComponent) null);
              if ((1 << LoginPacketKind.field_c & var15) != 0) {
                var13.field_Db.addChildComponent(-1, var13.field_xb);
              }
              var13.field_wb = new UiComponent(0L, (UiComponent) null);
              if ((var15 & 1 << ParticleRandomAndLobbyLayoutState.field_b) != 0) {
                var13.field_Db.addChildComponent(-1, var13.field_wb);
              }
              var13.field_Qb = new UiComponent(0L, (UiComponent) null);
              if ((var15 & 1 << TileSpriteParticleAnimation.field_l) != 0) {
                var13.field_Db.addChildComponent(-1, var13.field_Qb);
              }
              var13.field_fc = new UiComponent(0L, (UiComponent) null);
              if ((var15 & 1 << FridgeRoutePlanner.field_r) != 0) {
                var13.field_Db.addChildComponent(-1, var13.field_fc);
              }
              var46 = var13.field_xb;
              var45 = var13.field_fc;
              var13.field_Qb.field_Y = 1;
              var44 = var13.field_wb;
              var44.field_Y = 1;
              var45.field_Y = 1;
              var46.field_Y = 1;
              for (var19_int = 0; var19_int < CreatureActionPanelState.field_q; var19_int++) {
                var13.field_Ab[var19_int] = new UiComponent(0L, (UiComponent) null);
                if (0 != (var15 & 1 << ClamsEvent.field_v + var19_int)) {
                  var13.field_Db.addChildComponent(-1, var13.field_Ab[var19_int]);
                }
                var13.field_Ab[var19_int].field_Y = 1;
              }
              stackIn_30_0 = var13;
              stackIn_30_1 = null;
              stackIn_30_2 = null;
              stackIn_30_3 = 0L;
              if (IntrusiveDeque.field_c) {
                stackIn_31_1 = null;
                stackIn_31_2 = null;
                stackIn_31_4 = ClientException.field_c;
              } else {
                stackIn_31_1 = null;
                stackIn_31_2 = null;
                stackIn_31_4 = CreatureTypeCatalogAndRowStyle.field_l;
              }
              stackIn_30_0.field_Gb = new UiComponent(stackIn_30_3, stackIn_31_4);
              var13.addChildComponent(-1, var13.field_Gb);
              var13.field_Gb.field_N = 2;
              var13.field_cc = new UiComponent(0L, ClientException.field_c);
              var13.addChildComponent(-1, var13.field_cc);
              var13.field_Tb = new UiComponent(0L, DefeatedCreatureEntry.field_k);
              var13.addChildComponent(-1, var13.field_Tb);
              var13.field_Ib = new UiComponent(0L, DefeatedCreatureEntry.field_k);
              var13.addChildComponent(-1, var13.field_Ib);
              var13.field_ac = new UiComponent(0L, CreatureArtworkAndCatalogState.field_m);
              var13.addChildComponent(-1, var13.field_ac);
              var13.markChildComponentsDirty((byte) 119);
              var13.field_Ub = new UiComponent(0L, CreaturePoseEffect.field_k);
              var14 = 1;
              var13.addChildComponent(-1, var13.field_Ub);
            }
            var13.field_hc.field_Z = null;
            stackIn_35_0 = (var13.field_Zb) ? param6 : param4;
            var15Lifetime1 = stackIn_35_0;
            var47 = var13.field_hc;
            var13.field_hc.field_p = 0;
            var13.field_Ub.field_Z = null;
            var47.field_sb = 0;
            var48 = var13.field_Ub;
            var13.field_Ub.field_p = 0;
            var13.field_Hb.field_Z = null;
            var48.field_sb = 0;
            var13.field_Hb.field_p = 0;
            var49 = var13.field_Hb;
            var13.field_yb.field_Z = null;
            var49.field_sb = 0;
            var19 = var13.field_yb;
            var13.field_yb.field_p = 0;
            var13.field_Yb.field_Z = null;
            var19.field_sb = 0;
            var13.field_Yb.field_p = 0;
            var20 = var13.field_Yb;
            var20.field_sb = 0;
            var13.field_vb.field_Z = null;
            var21 = var13.field_vb;
            var13.field_vb.field_p = 0;
            var21.field_sb = 0;
            var13.field_Db.field_Z = null;
            var22 = var13.field_Db;
            var13.field_Db.field_p = 0;
            var22.field_sb = 0;
            for (var23_int = 0; CreatureActionPanelState.field_q > var23_int; var23_int++) {
              var13.field_Ab[var23_int].field_v = null;
              var24 = var13.field_Ab[var23_int];
              var13.field_Ab[var23_int].field_p = 0;
              var24.field_sb = 0;
            }
            var13.field_xb.field_v = null;
            var23 = var13.field_xb;
            var13.field_xb.field_p = 0;
            var23.field_sb = 0;
            var13.field_fc.field_v = null;
            var13.field_fc.field_p = 0;
            var50 = var13.field_fc;
            var50.field_sb = 0;
            var13.field_wb.field_v = null;
            var25 = var13.field_wb;
            var13.field_wb.field_p = 0;
            var25.field_sb = 0;
            var13.field_Qb.field_v = null;
            var26 = var13.field_Qb;
            var13.field_Qb.field_p = 0;
            var13.field_Gb.field_Z = null;
            var26.field_sb = 0;
            var13.field_Gb.field_p = 0;
            var27 = var13.field_Gb;
            var13.field_cc.field_Z = null;
            var27.field_sb = 0;
            var13.field_cc.field_p = 0;
            var28 = var13.field_cc;
            var13.field_Tb.field_Z = null;
            var28.field_sb = 0;
            var13.field_Tb.field_p = 0;
            var29 = var13.field_Tb;
            var13.field_Ib.field_Z = null;
            var29.field_sb = 0;
            var30 = var13.field_Ib;
            var13.field_Ib.field_p = 0;
            var30.field_sb = 0;
            var13.field_ac.field_Z = null;
            var31 = var13.field_ac;
            var13.field_ac.field_p = 0;
            var31.field_sb = 0;
            var13.field_sb = LobbyJoinActionState.field_n.field_vb.field_sb;
            var32 = 0;
            var33 = var13.field_Jb;
            if (!var13.isUnlinkedLobbyGame(74)) {
              boolean decompiledFrameRemainder1 = true;
              if (var13.field_Zb) {
                if (var13.field_Nb >= 0) {
                  var13.field_hc.field_Z = InterfaceFontState.field_b;
                } else {
                  if (var13.field_Fb && (var13.field_zb ||
                    var13.field_Wb)) {
                    var13.field_Ub.field_Z = BattleEffectParticle.field_f;
                    decompiledFrameRemainder1 = false;
                  }
                  else {
                    if (2 != var13.field_Lb) {
                      var13.field_hc.field_Z = TileSpriteParticleAnimation.field_h;
                    } else {
                      var13.field_Ub.field_Z = LobbySpectateAndArchiveState.field_k;
                    }
                  }
                }
              } else {
                if (!var13.field_zb &&
                  !var13.field_Wb) {
                  if (var13.field_Bb) {
                    var13.field_hc.field_Z = BoardTileType.field_g;
                  } else {
                    var13.field_hc.field_Z = SpriteTileOperator.field_s;
                  }
                  decompiledFrameRemainder1 = false;
                }
                else {
                  var13.field_Ub.field_Z = BattleEffectParticle.field_f;
                }
              }
              if (var13.field_Ub.field_Z == null) {
                var13.field_hc.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, 68, 0, var32);
              } else {
                var13.field_Ub.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, 68, 0, var32);
              }
              var13.field_Hb.field_Z = BitmapFont.truncateWithEllipsis(var13.field_Hb.field_jb, var33, 78);
              var13.field_Hb.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, 78, 70, var32);
              if (var13.field_Hb.field_T &&
                !var13.field_Hb.field_Z.equals(var33)) {
                MusicPatchPcmStream.field_m = var33;
              }
              var13.field_yb.field_Z = Integer.toString(var13.field_Rb);
              if (!var13.field_Fb) {
                var13.field_yb.field_N = 1;
                var13.field_yb.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, 48, 150, var32);
              } else {
                var13.field_Yb.field_Z = "/" + var13.field_Pb;
                var13.field_yb.field_N = 2;
                var34_int = (-var13.field_Yb.field_jb.stringWidth("/") + 348) / 2;
                var13.field_yb.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, var34_int - 150, 150, var32);
                var13.field_Yb.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, -var34_int + 198, var34_int, var32);
              }
              var13.field_vb.field_Z = Integer.toString(var13.field_bc);
              var13.field_vb.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, 48, 200, var32);
              stackIn_70_0 = (IntrusiveDeque.field_c) ? 250 : 200;
              var34_intLifetime1 = stackIn_70_0;
              var13.field_Db.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, -var34_intLifetime1 + 363, var34_intLifetime1, var32);
              var35_int = LobbyTabPanel.field_d;
              if ((1 << LoginPacketKind.field_c & var15Lifetime1) != 0) {
                var51_ref = DirectionalCreatureParticleSweep.field_r[var13.field_Kb];
                var13.field_xb.field_v = var51_ref;
                var13.field_xb.setBounds(var13.field_Db.field_p, 31407, var51_ref.field_n, var35_int, 0);
                var35_int = var35_int + (var51_ref.field_n + LobbyTabPanel.field_d);
              }
              if ((var15Lifetime1 & 1 << ParticleRandomAndLobbyLayoutState.field_b) != 0) {
                if (!var13.field_zb) {
                  stackIn_79_0 = (var13.field_Wb) ? 1 : 0;
                } else {
                  stackIn_79_0 = 1;
                }
                var37 = stackIn_79_0;
                stackIn_81_0 = (Sprite[]) (field_H);
                if (var37 != 0) {
                  stackIn_82_1 = 1;
                } else {
                  stackIn_82_1 = 0;
                }
                var52_ref = stackIn_81_0[stackIn_82_1];
                var13.field_wb.field_v = var52_ref;
                var13.field_wb.setBounds(var13.field_Db.field_p, 31407, var52_ref.field_n, var35_int, 0);
                var35_int = var35_int + (LobbyTabPanel.field_d + var52_ref.field_n);
              }
              if (0 != (var15Lifetime1 & 1 << TileSpriteParticleAnimation.field_l)) {
                var53_ref = EffectBatch.field_k[var13.field_Lb - 1];
                var13.field_Qb.field_v = var53_ref;
                var13.field_Qb.setBounds(var13.field_Db.field_p, 31407, var53_ref.field_n, var35_int, 0);
                var35_int = var35_int + (LobbyTabPanel.field_d + var53_ref.field_n);
              }
              if ((var15Lifetime1 & 1 << FridgeRoutePlanner.field_r) != 0) {
                stackIn_89_0 = AxisScrollbar.field_Db;
                if (!var13.field_dc) {
                  stackIn_90_1 = 0;
                } else {
                  stackIn_90_1 = 1;
                }
                var54_ref = stackIn_89_0[stackIn_90_1];
                var13.field_fc.field_v = var54_ref;
                var13.field_fc.setBounds(var13.field_Db.field_p, 31407, var54_ref.field_n, var35_int, 0);
                var35_int = var35_int + (var54_ref.field_n + LobbyTabPanel.field_d);
              }
              if (null != LobbyGameRosterEntry.field_Xb) {
                for (var37Lifetime1 = 0; var37Lifetime1 < CreatureActionPanelState.field_q; var37Lifetime1++) {
                  if (LobbyGameRosterEntry.field_Xb[var37Lifetime1] != null &&
                    0 != (1 << var37Lifetime1 + ClamsEvent.field_v & var15Lifetime1)) {
                    var43 = LobbyGameRosterEntry.field_Xb[var37Lifetime1][255 & var13.field_Eb[var37Lifetime1]];
                    var55 = var43;
                    var13.field_Ab[var37Lifetime1].field_v = var43;
                    var13.field_Ab[var37Lifetime1].setBounds(var13.field_Db.field_p, 31407, var55.field_n, var35_int, 0);
                    var35_int = var35_int + (var55.field_n + LobbyTabPanel.field_d);
                  }
                }
              }
              var37Lifetime2 = (var13.field_Db.field_sb - var35_int) / 2;
              if (0 < var37Lifetime2) {
                var13.field_xb.field_kb = var13.field_xb.field_kb + var37Lifetime2;
                var13.field_wb.field_kb = var13.field_wb.field_kb + var37Lifetime2;
                var13.field_Qb.field_kb = var13.field_Qb.field_kb + var37Lifetime2;
                var13.field_fc.field_kb = var13.field_fc.field_kb + var37Lifetime2;
                for (var38_int = 0; var38_int < CreatureActionPanelState.field_q; var38_int++) {
                  dupTemp$0 = var13.field_Ab[var38_int];
                  dupTemp$0.field_kb = dupTemp$0.field_kb + var37Lifetime2;
                }
              }
              if (var13.field_Zb) {
                var38_intLifetime1 = var13.field_Nb;
                if (var38_intLifetime1 < 0) {
                  var38_intLifetime1 = (int)(var10 - var13.field_Ob);
                }
                var39_int = var38_intLifetime1 / 1000;
                var40 = var39_int / 60;
                var39_int = var39_int % 60;
                if (var40 >= 60) {
                  var41 = var40 / 60;
                  var40 = var40 % 60;
                  var13.field_Gb.field_Z = var41 + ":" + var40 / 10 + var40 % 10 + ":" + var39_int / 10 + var39_int % 10;
                } else {
                  var13.field_Gb.field_Z = var40 + ":" + var39_int / 10 + var39_int % 10;
                }
              }
              var13.field_Gb.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, -365 + var13.field_sb, 365, var32);
              var32 = var32 + LeaderboardRequestAndNoticeState.field_h;
              if (var13.field_Cb != null) {
                var32 += 2;
                var38 = new StringBuilder(64);
                discarded$1 = var38.append(CreaturePartTransform.field_k);
                discarded$2 = var38.append(var13.field_Cb[0]);
                for (var39_intLifetime1 = 1; var39_intLifetime1 < var13.field_Rb; var39_intLifetime1++) {
                  discarded$3 = var38.append(", ");
                  discarded$4 = var38.append(var13.field_Cb[var39_intLifetime1]);
                }
                var39 = var38.toString();
                var13.field_cc.field_Z = var39;
                var40Lifetime1 = var13.field_cc.field_jb.lineCount(var39, -(var13.field_cc.field_L * 2) + var13.field_sb);
                var13.field_cc.setBounds(LeaderboardRequestAndNoticeState.field_h * var40Lifetime1, 31407, var13.field_sb, 0, var32);
                var32 = var32 + var40Lifetime1 * LeaderboardRequestAndNoticeState.field_h;
              }
              if (var13.field_Wb) {
                var13.field_Tb.field_Z = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var33}, MusicPatch.field_o);
                var13.field_Tb.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, var13.field_sb - 2 * AxisScrollbar.field_Bb, AxisScrollbar.field_Bb, var32);
                var32 = var32 + LeaderboardRequestAndNoticeState.field_h;
              }
              if (var13.field_gc) {
                var13.field_Ib.field_Z = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var33}, CreatureStatusCallout.field_l);
                var13.field_Ib.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, var13.field_sb - 2 * AxisScrollbar.field_Bb, AxisScrollbar.field_Bb, var32);
                var32 = var32 + LeaderboardRequestAndNoticeState.field_h;
              }
            }
            var34 = NetworkArchiveRequest.getLocalizedLoginError(var13.field_ec, var33, -83);
            if (var34 != null) {
              var35_intLifetime1 = var13.field_ac.field_jb.lineCount(var34, -AxisScrollbar.field_Bb + (var13.field_sb - AxisScrollbar.field_Bb));
              var13.field_ac.field_Z = var34;
              var13.field_ac.field_cb = var13.field_Mb * 256 / DiveBomberAnimation.field_x;
              var13.field_ac.setBounds(LeaderboardRequestAndNoticeState.field_h * var35_intLifetime1, 31407, var13.field_sb - 2 * AxisScrollbar.field_Bb, AxisScrollbar.field_Bb, var32);
              var32 = var32 + LeaderboardRequestAndNoticeState.field_h * var35_intLifetime1;
            }
            if (var7_int == 0) {
              var13.field_hb = var32 - var13.field_p;
            }
            if (var14 != 0) {
              LobbyJoinActionState.field_n.field_vb.positionComponentBelow(false, var13, (UiComponent) (var12), 2);
            }
            for (var35_intLifetime2 = 0; var35_intLifetime2 < CreatureActionPanelState.field_q; var35_intLifetime2++) {
              if (var13.field_Ab[var35_intLifetime2].field_T) {
                if (ChatComposerState.field_c == null) {
                  var36 = null;
                } else {
                  if (null != ChatComposerState.field_c[var35_intLifetime2]) {
                    var36 = ChatComposerState.field_c[var35_intLifetime2][var13.field_Eb[var35_intLifetime2] & 255];
                  } else {
                    var36 = null;
                  }
                }
                if (var36 != null) {
                  MusicPatchPcmStream.field_m = ClientSurfaceAndLobbyLabels.field_k[var35_intLifetime2] + " - " + (String) (var36);
                } else {
                  MusicPatchPcmStream.field_m = ClientSurfaceAndLobbyLabels.field_k[var35_intLifetime2];
                }
              }
            }
            if (var13.field_xb.field_T) {
              if (1 == var13.field_Kb) {
                var35 = ClanLabelAndArtworkState.field_c;
              } else {
                var35 = QuickChatCategoryArchive.field_d[var13.field_Kb];
              }
              MusicPatchPcmStream.field_m = CreaturePoseAnimation.field_j + " - " + var35;
            }
            if (var13.field_fc.field_T) {
              if (var13.field_dc) {
                stackIn_154_0 = RatedGameAndSuddenDeathLabels.field_d;
              } else {
                stackIn_154_0 = UnratedGameLabelState.field_a;
              }
              MusicPatchPcmStream.field_m = stackIn_154_0;
            }
            if (var13.field_wb.field_T) {
              if (!var13.field_zb &&
                !var13.field_Wb) {
                if (var13.field_Fb) {
                  stackIn_163_0 = ShoppingBagTutorialLesson.field_m;
                } else {
                  stackIn_163_0 = RestoreBaseTileFlags.field_p;
                }
              } else {
                stackIn_163_0 = LobbyTabPanel.field_c;
              }
              MusicPatchPcmStream.field_m = stackIn_163_0;
            }
            if (var13.field_Qb.field_T) {
              if (var13.field_Lb != 2) {
                stackIn_169_0 = SpectatorListState.field_n;
              } else {
                stackIn_169_0 = StatusEffectInfo.field_h;
              }
              MusicPatchPcmStream.field_m = stackIn_169_0;
            }
            boolean decompiledFrameRemainder0 = true;
            if (0 != var13.field_R &&
              !var13.isUnlinkedLobbyGame(73)) {
              if (var13.field_Ub.field_R == 0) {
                CreatureEvent.openLobbyGameContextMenu(var33, param0, -3, var13);
              } else {
                if (var13.field_Zb && (!var13.field_Fb ||
                  !var13.field_zb &&
                  !var13.field_Wb)) {
                  CreatureOrder.writeLobbyGameSelectionRequest(param5, var13.getLobbyGameId((byte) -91), false);
                  decompiledFrameRemainder0 = false;
                }
                else {
                  FridgeDirtLevelState.writeSpectateLobbyGameRequest(false, param5, var13.getLobbyGameId((byte) -79));
                }
              }
            }
            var13 = (LobbyGameRosterEntry) (var9.nextForward(0));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var7), "sma.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    GasCloudAnimation(BattleScreen param0, GasCloudEvent param1) {
        super(param0, param1);
        this.field_x = 17;
        this.field_y = -1 + this.field_x >> 1;
        this.field_z = 17;
        this.field_A = -1 + this.field_z >> 1;
        try {
          this.field_w = param1;
          this.field_D = this.field_w.createGasCloudAreaPattern((byte) -108);
          this.field_G = this.field_w.field_s;
          this.field_F = this.field_w.field_r;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "sma.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static int getClientInputTick(int param0) {
        if (param0 != 30) {
          field_I = (Random) null;
        }
        return ChargeAttackEvent.field_x;
    }

    private final void checkGasCloudAnimationGuard(int param0) {
        if (param0 <= 38) {
          this.field_D = (int[][]) null;
        }
    }

    final static void loadLobbyInterfaceArtwork(int param0, IndexedSprite[] param1, ResourceArchive param2, ResourceArchive param3, int[] param4) {
        Sprite[] dupTemp$0 = null;
        Sprite[] dupTemp$1 = null;
        Sprite[] dupTemp$2 = null;
        Sprite[] dupTemp$3 = null;
        IndexedSprite[] var5 = null;
        IndexedSprite[] var6 = null;
        int[] var6_array = null;
        int var7_int = 0;
        int var18 = 0;
        int[] var20 = null;
        IndexedSprite[] var21 = null;
        int[] var22 = null;
        int[] var23 = null;
        int[] var24 = null;
        int[] var25 = null;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        BinaryBitmapFont var7 = null;
        UiComponent var8 = null;
        UiComponent var9 = null;
        UiComponent var10 = null;
        UiComponent var11 = null;
        Sprite[] var12 = null;
        Sprite[] var13 = null;
        Sprite[] var14 = null;
        UiComponent var15 = null;
        Sprite[] var16 = null;
        Sprite[] var17 = null;
        int[] var19 = null;
        int var7_intLifetime1;
        int var7_intLifetime2;
        int var7_intLifetime3;
        var18 = BachelorFridge.field_y;
        try {
          var21 = RageSpecial.loadIndexedSpriteFramesByName(29611, "lobby", "crowns", param2);
          var5 = var21;
          DropTargetWidgetContainer.field_E = var21.length;
          if (param1 != null) {
            var6 = new IndexedSprite[DropTargetWidgetContainer.field_E + param1.length];
            for (var7_int = 0; DropTargetWidgetContainer.field_E > var7_int; var7_int++) {
              var6[var7_int] = var21[var7_int];
            }
            var5 = var6;
            for (var7_intLifetime3 = 0; var7_intLifetime3 < param1.length; var7_intLifetime3++) {
              var6[var7_intLifetime3 + DropTargetWidgetContainer.field_E] = param1[var7_intLifetime3];
            }
          }
          var24 = new int[var5.length];
          var22 = var24;
          var20 = var22;
          var25 = var20;
          var23 = var25;
          var6_array = var23;
          for (var7_intLifetime1 = 0; var7_intLifetime1 < DropTargetWidgetContainer.field_E; var7_intLifetime1++) {
            var24[var7_intLifetime1] = 10;
          }
          if (param1 != null) {
            if (param4 != null) {
              for (var7_intLifetime2 = 0; param1.length > var7_intLifetime2; var7_intLifetime2++) {
                var6_array[var7_intLifetime2 + DropTargetWidgetContainer.field_E] = param4[var7_intLifetime2];
              }
            } else {
              for (var7_intLifetime2 = 0; param1.length > var7_intLifetime2; var7_intLifetime2++) {
                var6_array[DropTargetWidgetContainer.field_E + var7_intLifetime2] = param1[var7_intLifetime2].field_b;
              }
            }
          }
          LobbyTabPanel.field_d = 2;
          MultiplayerAccessMessages.field_l = 2;
          LeaderboardRequestAndNoticeState.field_h = 15;
          AxisScrollbar.field_Bb = 4;
          MoveEvent.field_r = 11;
          var7 = ClamsSpecial.loadNamedArchiveResource("largefont", param2, 76, "lobby", param3);
          ArchiveSocketHandshakeState.field_l = ClamsSpecial.loadNamedArchiveResource("generalfont", param2, -15, "lobby", param3);
          AlphaWidgetContainer.field_H = ClamsSpecial.loadNamedArchiveResource("chatfont", param2, -62, "lobby", param3);
          var7.setInlineSprites(var5, var25);
          ArchiveSocketHandshakeState.field_l.setInlineSprites(var5, var25);
          AlphaWidgetContainer.field_H.setInlineSprites(var5, var25);
          var8 = new UiComponent(0L, (UiComponent) null);
          var8.field_gb = 16777215;
          var8.field_B = LeaderboardRequestAndNoticeState.field_h;
          var8.field_jb = (BitmapFont) ((Object) var7);
          var8.field_Y = 1;
          var9 = var8;
          var9.field_N = 1;
          var10 = new UiComponent(0L, (UiComponent) null);
          var10.field_jb = (BitmapFont) ((Object) ArchiveSocketHandshakeState.field_l);
          var10.field_gb = 16777215;
          var10.field_B = LeaderboardRequestAndNoticeState.field_h;
          var11 = var10;
          var10.field_Y = 1;
          var11.field_N = 1;
          LobbyJoinActionState.field_o = new UiComponent(0L, var8);
          LobbyJoinActionState.field_o.field_eb = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "heading", param2, -74), (byte) 104);
          ByteStorage.field_c = new UiComponent(0L, (UiComponent) null);
          ByteStorage.field_c.field_eb = LobbyFrameSpriteFactory.createGradientTabSprites(false, 8421504, 1, false, 120, 4210752);
          FoodItemPacketAndAudioSupport.field_c = new UiComponent(0L, (UiComponent) null);
          FoodItemPacketAndAudioSupport.field_c.field_eb = FridgePlayerProfile.createRoundedPanelBorderSprites(6316128, 3, 114, 6316128, 1, (byte) 17);
          PendingFoodItemCount.field_i = new UiComponent(0L, (UiComponent) null);
          PendingFoodItemCount.field_i.field_eb = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "popup", param2, -54), (byte) -56);
          var12 = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "popup_mouseover", param2, param0 - 30913), (byte) 125);
          var13 = CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "button", param2, -96);
          var14 = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "tab_active", param2, -128), (byte) -29);
          FridgeFoodListState.field_c = new UiComponent(0L, var8);
          FridgeFoodListState.field_c.field_eb = var14;
          SlowAllEvent.field_s = new UiComponent(0L, (UiComponent) null);
          SlowAllEvent.field_s.field_v = BoardMessagePanel.loadFirstRgbSpriteByName("lobby", param2, -39, "closebutton");
          SlowAllEvent.field_s.field_U = BoardMessagePanel.loadFirstRgbSpriteByName("lobby", param2, param0 - 30996, "closebutton_mouseover");
          LobbyMenuButtonStyleState.field_a = new UiComponent(0L, var8);
          LobbyMenuButtonStyleState.field_a.field_eb = LobbyFrameSpriteFactory.createGradientTabSprites(true, 3815994, 1, true, 40, 2039583);
          EliminateBattleTeamChange.field_m = new UiComponent(0L, var10);
          EliminateBattleTeamChange.field_m.field_L = 2;
          EliminateBattleTeamChange.field_m.field_eb = LobbyFrameSpriteFactory.createGradientTabSprites(false, 3815994, param0 ^ 30868, true, 30, 2039583);
          DisableAnimation.field_z = new UiComponent(0L, var10);
          DisableAnimation.field_z.field_L = 2;
          DisableAnimation.field_z.field_eb = LobbyFrameSpriteFactory.createGradientTabSprites(false, 3815994, param0 ^ 30868, false, 30, 2039583);
          GameConnectionBootstrap.field_a = new UiComponent(0L, var10);
          GameConnectionBootstrap.field_a.field_L = 2;
          GameConnectionBootstrap.field_a.field_eb = LobbyFrameSpriteFactory.createGradientTabSprites(true, 3815994, 1, false, 30, 2039583);
          CreatureArtworkAndCatalogState.field_m = new UiComponent(0L, (UiComponent) null);
          CreatureArtworkAndCatalogState.field_m.field_Y = 1;
          CreatureArtworkAndCatalogState.field_m.field_gb = 13421772;
          CreatureArtworkAndCatalogState.field_m.field_B = LeaderboardRequestAndNoticeState.field_h;
          CreatureArtworkAndCatalogState.field_m.field_jb = (BitmapFont) ((Object) ArchiveSocketHandshakeState.field_l);
          DefeatedCreatureEntry.field_k = new UiComponent(0L, CreatureArtworkAndCatalogState.field_m);
          DefeatedCreatureEntry.field_k.field_w = 16777215;
          DefeatedCreatureEntry.field_k.field_gb = 16764006;
          DefeatedCreatureEntry.field_k.field_G = 16777215;
          DefeatedCreatureEntry.field_k.field_o = 8421504;
          DefeatedCreatureEntry.field_k.field_ab = 16777215;
          var15 = new UiComponent(0L, DefeatedCreatureEntry.field_k);
          var15.field_B = LeaderboardRequestAndNoticeState.field_h;
          var15.field_jb = (BitmapFont) ((Object) var7);
          var15.field_gb = 16777215;
          BattleEffectParticle.field_g = new UiComponent(0L, CreatureArtworkAndCatalogState.field_m);
          BattleEffectParticle.field_g.field_eb = LobbyFrameSpriteFactory.createGradientTabSprites(false, 2236962, 1, false, 16, 2236962);
          BattleEffectParticle.field_g.field_L = 2;
          AchievementsMenu.field_n = new UiComponent(0L, CreatureArtworkAndCatalogState.field_m);
          AchievementsMenu.field_n.field_eb = LobbyFrameSpriteFactory.createGradientTabSprites(false, 1513239, 1, false, 16, 1513239);
          AchievementsMenu.field_n.field_L = 2;
          CreatureTypeCatalogAndRowStyle.field_l = new UiComponent(0L, BattleEffectParticle.field_g);
          CreatureTypeCatalogAndRowStyle.field_l.inheritComponentStyle(DefeatedCreatureEntry.field_k, param0 ^ 30944);
          ClientException.field_c = new UiComponent(0L, AchievementsMenu.field_n);
          ClientException.field_c.inheritComponentStyle(DefeatedCreatureEntry.field_k, 41);
          var16 = CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "button_mouseover", param2, param0 - 30928);
          SpecialOrder.field_o = new LobbyActionMenu(PendingFoodItemCount.field_i, var12, CreatureArtworkAndCatalogState.field_m, DefeatedCreatureEntry.field_k, 3, 2, LobbyTabPanel.field_d, 3, LeaderboardRequestAndNoticeState.field_h);
          WidgetStyle.field_v = new UiComponent(0L, DefeatedCreatureEntry.field_k);
          WidgetStyle.field_v.field_V = 1;
          WidgetStyle.field_v.field_lb = 1;
          WidgetStyle.field_v.field_r = 1;
          WidgetStyle.field_v.field_ob = 1;
          WidgetStyle.field_v.field_A = var16;
          WidgetStyle.field_v.field_eb = var13;
          WidgetStyle.field_v.field_db = CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "button_mouseheld", param2, -32);
          WidgetStyle.field_v.field_K = CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "button_active", param2, param0 - 30961);
          WidgetStyle.field_v.field_X = CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "button_disabled", param2, -85);
          WidgetStyle.field_v.field_N = 1;
          CreatureActor.field_q = new UiComponent(0L, DefeatedCreatureEntry.field_k);
          CreatureActor.field_q.field_N = 1;
          CreatureActor.field_q.field_eb = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "tab_inactive", param2, -80), (byte) 106);
          CreatureActor.field_q.field_A = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "tab_mouseover", param2, -44), (byte) 103);
          CreatureActor.field_q.field_K = var14;
          FridgeCreature.field_f = new UiComponent(0L, (UiComponent) null);
          FridgeCreature.field_f.field_eb = FridgePlayerProfile.createRoundedPanelBorderSprites(1856141, 3, 206, 1127256, -1, (byte) 17);
          SlowAllAnimation.field_v = new UiComponent(0L, (UiComponent) null);
          SlowAllAnimation.field_v.field_eb = FridgePlayerProfile.createRoundedPanelBorderSprites(11579568, 3, 290, 6052956, -1, (byte) 17);
          TextureShape.field_b = new UiComponent(0L, var15);
          TextureShape.field_b.field_ob = 1;
          TextureShape.field_b.field_N = 1;
          TextureShape.field_b.field_r = 1;
          TextureShape.field_b.field_lb = 1;
          TextureShape.field_b.field_V = 1;
          LoginRetryGate.field_l = new UiComponent(0L, TextureShape.field_b);
          SleepingStatusVisual.field_k = new UiComponent(0L, DefeatedCreatureEntry.field_k);
          SleepingStatusVisual.field_k.field_r = 1;
          SleepingStatusVisual.field_k.field_ob = 1;
          SleepingStatusVisual.field_k.field_lb = 1;
          SleepingStatusVisual.field_k.field_N = 1;
          SleepingStatusVisual.field_k.field_V = 1;
          CreaturePoseEffect.field_k = new UiComponent(0L, SleepingStatusVisual.field_k);
          JaggrabDownloader.field_c = new UiComponent(0L, SleepingStatusVisual.field_k);
          LobbyEntryStyleAndIconState.field_a = new UiComponent(0L, TextureShape.field_b);
          if (param0 != 30869) {
            var19 = (int[]) null;
            GasCloudAnimation.loadLobbyInterfaceArtwork(93, (IndexedSprite[]) null, (ResourceArchive) null, (ResourceArchive) null, (int[]) null);
          }
          CreaturePartTransform.field_f = new UiComponent(0L, SleepingStatusVisual.field_k);
          TileDamageParticleCloud.field_i = new UiComponent(0L, SleepingStatusVisual.field_k);
          HailEvent.field_r = new UiComponent(0L, SleepingStatusVisual.field_k);
          SleepingStatusVisual.field_k.field_eb = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "smallbutton", param2, -111), (byte) -65);
          SleepingStatusVisual.field_k.field_A = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "smallbutton_mouseover", param2, -76), (byte) -1);
          dupTemp$0 = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "smallbutton_active", param2, -67), (byte) -9);
          SleepingStatusVisual.field_k.field_K = dupTemp$0;
          SleepingStatusVisual.field_k.field_db = dupTemp$0;
          SleepingStatusVisual.field_k.field_X = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "smallbutton_disabled", param2, -85), (byte) 114);
          LoginRetryGate.field_l.field_eb = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "mediumbutton", param2, -34), (byte) 107);
          LoginRetryGate.field_l.field_A = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "mediumbutton_mouseover", param2, param0 ^ -30959), (byte) 126);
          LoginRetryGate.field_l.field_db = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "mediumbutton_mouseheld", param2, -61), (byte) -90);
          TextureShape.field_b.field_eb = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "bigbutton", param2, -125), (byte) -81);
          TextureShape.field_b.field_A = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "bigbutton_mouseover", param2, -68), (byte) -32);
          TextureShape.field_b.field_db = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "bigbutton_mouseheld", param2, -68), (byte) 114);
          TextureShape.field_b.field_X = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "bigbutton_disabled", param2, -128), (byte) -40);
          CreaturePoseEffect.field_k.field_eb = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "greenbutton", param2, -118), (byte) 123);
          CreaturePoseEffect.field_k.field_A = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "greenbutton_mouseover", param2, -53), (byte) 114);
          CreaturePoseEffect.field_k.field_db = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "greenbutton_mouseheld", param2, param0 - 30984), (byte) 120);
          JaggrabDownloader.field_c.field_eb = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "redbutton", param2, param0 ^ -30894), (byte) 123);
          JaggrabDownloader.field_c.field_A = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "redbutton_mouseover", param2, -84), (byte) -70);
          JaggrabDownloader.field_c.field_db = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "redbutton_mouseheld", param2, -88), (byte) -106);
          LobbyEntryStyleAndIconState.field_a.field_eb = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "backbutton", param2, -83), (byte) 106);
          LobbyEntryStyleAndIconState.field_a.field_A = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "backbutton_mouseover", param2, -104), (byte) -72);
          LobbyEntryStyleAndIconState.field_a.field_db = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "backbutton_mouseheld", param2, -80), (byte) -82);
          LobbyEntryStyleAndIconState.field_a.field_X = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "backbutton_disabled", param2, -38), (byte) -92);
          HailEvent.field_r.field_eb = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "gameoptionbutton", param2, -67), (byte) -26);
          HailEvent.field_r.field_A = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "gameoptionbutton_mouseover", param2, -50), (byte) -61);
          dupTemp$1 = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "gameoptionbutton_active", param2, param0 ^ -30958), (byte) 109);
          HailEvent.field_r.field_K = dupTemp$1;
          HailEvent.field_r.field_db = dupTemp$1;
          HailEvent.field_r.field_X = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "gameoptionbutton_disabled", param2, -68), (byte) -34);
          CreaturePartTransform.field_f.field_eb = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "chatbutton", param2, -83), (byte) 114);
          CreaturePartTransform.field_f.field_A = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "chatbutton_mouseover", param2, -107), (byte) 118);
          dupTemp$2 = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "chatbutton_active", param2, -64), (byte) -127);
          CreaturePartTransform.field_f.field_K = dupTemp$2;
          CreaturePartTransform.field_f.field_db = dupTemp$2;
          TileDamageParticleCloud.field_i.field_eb = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "chatfilterbutton", param2, -74), (byte) 122);
          TileDamageParticleCloud.field_i.field_A = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "chatfilterbutton_mouseover", param2, -69), (byte) -79);
          dupTemp$3 = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "chatfilterbutton_active", param2, -125), (byte) 107);
          TileDamageParticleCloud.field_i.field_K = dupTemp$3;
          TileDamageParticleCloud.field_i.field_db = dupTemp$3;
          var17 = CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "checkbox", param2, -76);
          RageAnimation.field_v = new StackedReportNoticeWidget(0L, var17[1], var17[0], 1, DefeatedCreatureEntry.field_k, (String) null);
          ClampOperator.field_n = new UiComponent(0L, (UiComponent) null);
          ClampOperator.field_n.field_eb = TextFieldValidator.createCenterOnlyFrameSprites(BoardMessagePanel.loadFirstRgbSpriteByName("lobby", param2, -56, "slideregion"), true);
          ClampOperator.field_n.field_A = TextFieldValidator.createCenterOnlyFrameSprites(BoardMessagePanel.loadFirstRgbSpriteByName("lobby", param2, 110, "slideregion_mouseover"), true);
          ClampOperator.field_n.field_db = TextFieldValidator.createCenterOnlyFrameSprites(BoardMessagePanel.loadFirstRgbSpriteByName("lobby", param2, 81, "slideregion_mouseheld"), true);
          ClampOperator.field_n.field_X = TextFieldValidator.createCenterOnlyFrameSprites(BoardMessagePanel.loadFirstRgbSpriteByName("lobby", param2, param0 - 30970, "slideregion_disabled"), true);
          ActiveBattleScreenState.field_d = new UiComponent(0L, (UiComponent) null);
          ActiveBattleScreenState.field_d.field_eb = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "dragbar", param2, param0 - 30977), (byte) -94);
          ActiveBattleScreenState.field_d.field_A = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "dragbar_mouseover", param2, -125), (byte) -82);
          ActiveBattleScreenState.field_d.field_db = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "dragbar_mouseheld", param2, -78), (byte) -92);
          ActiveBattleScreenState.field_d.field_X = ShapeRasterState.resetSpriteOffsetsAndCanvasSizes(CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "dragbar_disabled", param2, -76), (byte) -22);
          LinkTextWidget.field_F = new UiComponent(0L, (UiComponent) null);
          LinkTextWidget.field_F.field_v = BoardMessagePanel.loadFirstRgbSpriteByName("lobby", param2, 82, "upbutton");
          LinkTextWidget.field_F.field_U = BoardMessagePanel.loadFirstRgbSpriteByName("lobby", param2, 107, "upbutton_mouseover");
          LinkTextWidget.field_F.field_y = BoardMessagePanel.loadFirstRgbSpriteByName("lobby", param2, -36, "upbutton_mouseheld");
          LinkTextWidget.field_F.field_H = BoardMessagePanel.loadFirstRgbSpriteByName("lobby", param2, 74, "upbutton_disabled");
          FoodBasketInterface.field_l = new UiComponent(0L, (UiComponent) null);
          FoodBasketInterface.field_l.field_v = BoardMessagePanel.loadFirstRgbSpriteByName("lobby", param2, 114, "downbutton");
          FoodBasketInterface.field_l.field_U = BoardMessagePanel.loadFirstRgbSpriteByName("lobby", param2, 120, "downbutton_mouseover");
          FoodBasketInterface.field_l.field_y = BoardMessagePanel.loadFirstRgbSpriteByName("lobby", param2, param0 ^ -30859, "downbutton_mouseheld");
          FoodBasketInterface.field_l.field_H = BoardMessagePanel.loadFirstRgbSpriteByName("lobby", param2, param0 ^ -30898, "downbutton_disabled");
          MoveEventAnimation.field_y = new VerticalScrollbar(0L, LinkTextWidget.field_F, FoodBasketInterface.field_l, ClampOperator.field_n, ActiveBattleScreenState.field_d);
          TemporaryTileEffectAndLobbyState.field_g = new LobbyRosterPanel(0L, (UiComponent) null, MatchResultBattleUpdate.field_k, MoveEventAnimation.field_y, SleepingStatusVisual.field_k, (String) null, (String) null);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_26_0 = var5_ref;
          stackIn_26_1 = new StringBuilder().append("sma.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',');
          if (param2 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',');
          if (param3 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          stackIn_35_1 = ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',');
          if (param4 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(')').toString());
        }
    }

    static {
        field_v = new String[]{null, "Or click", "Or click", "Or click", "Or click", "Or click", "Or click", "Or click"};
        field_I = new Random();
        field_B = "Hide game chat";
    }
}
