/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SocialListPane extends UiPanel {
    UiPanel field_Hb;
    static String field_Jb;
    static String field_Ib;
    UiPanel field_Kb;
    UiPanel field_Mb;
    ScrollableWidgetPane field_Lb;

    public static void clearSharedClientText(int param0) {
        if (param0 != -1) {
          SocialListPane.drawClippedRectangleOutline(-82, 7, -96, 101, -2, -78);
        }
        field_Jb = null;
        field_Ib = null;
    }

    final void setSocialListBounds(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        this.field_wb = param5;
        this.field_db = param0;
        this.field_N = param7;
        if (param4 != 1) {
          field_Jb = (String) null;
        }
        this.field_Fb = param2;
        this.layoutSocialListControls(param6, true, param3, param1);
    }

    final void layoutSocialListControls(int param0, boolean param1, int param2, int param3) {
        int var5 = (param2 + this.field_Fb) / 2;
        int var6 = this.field_db - param3;
        this.field_Lb.setScrollPaneBounds(0, param2, param0, var6 - param2, 0, this.field_Fb, 3124);
        this.field_Hb.field_wb = 0;
        this.field_Hb.field_N = var6;
        this.field_Hb.field_Fb = var5 - param2;
        if (!param1) {
          SocialListPane.clearSharedClientText(-112);
        }
        this.field_Hb.field_db = param3;
        this.field_Kb.field_Fb = -var5 + this.field_Fb;
        this.field_Kb.field_N = var6;
        this.field_Kb.field_db = param3;
        this.field_Kb.field_wb = var5;
    }

    SocialListPane(long param0, SocialListPane param1, String param2, String param3) {
        this(param0, param1, param1.field_Lb.field_Lb, param1.field_Lb.field_Hb, param1.field_Hb, param2, param3);
    }

    final static void decodeLeaderboardResponse(int param0) {
        int var8_int = 0;
        String[][] dupTemp$0 = null;
        long[][] dupTemp$1 = null;
        int[][] dupTemp$2 = null;
        int var19 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        int incrementValue$5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        LeaderboardRequest var4 = null;
        long var4_long = 0L;
        int var5 = 0;
        int var6 = 0;
        CampaignScoreSubmission var6_ref_vi = null;
        int var7 = 0;
        String[][] var8 = null;
        String[][] var9 = null;
        long[][] var10 = null;
        int[][] var11 = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var20 = 0;
        String var21 = null;
        long var22 = 0L;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        BitPacketBuffer var27 = null;
        int var3Lifetime1;
        int var25Lifetime1;
        int var25Lifetime2;
        var26 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param0 != 0) {
            SocialListPane.fitPopupVerticalPosition(-79, 39, -11, -30);
          }
          var27 = SoundCache.field_f;
          var2 = var27.readUnsignedByte(-11);
          if (var2 == 0) {
            var3 = var27.readUnsignedShort((byte) -11);
            var4 = (LeaderboardRequest) (ModelAnimationPlayer.field_i.beginBackward((byte) 100));
            while (var4 != null) {
              if (var4.field_p != var3) {
                var4 = (LeaderboardRequest) (ModelAnimationPlayer.field_i.nextBackward(param0 + 110));
                continue;
              }
              break;
            }
            if (var4 == null) {
              TileTextureFilter.closeGameServiceSocket((byte) 122);
              return;
            }
            var5 = var27.readUnsignedByte(-11);
            if (var5 != 0) {
              var6 = var4.field_q;
              ArchiveRequest.field_w[0].field_m = false;
              var7 = var4.field_o;
              ArchiveRequest.field_w[0].field_i = null;
              ArchiveRequest.field_w[0].field_l = ValidationStatusWidget.field_V;
              for (var8_int = 1; var8_int < var5; var8_int++) {
                ArchiveRequest.field_w[var8_int].field_l = var27.readString(param0 + 128);
                ArchiveRequest.field_w[var8_int].field_m = false;
                if (var27.readUnsignedByte(-11) != 1) {
                  ArchiveRequest.field_w[var8_int].field_i = null;
                } else {
                  ArchiveRequest.field_w[var8_int].field_i = var27.readString(128);
                }
              }
              dupTemp$0 = new String[3][var6];
              var4.field_x = dupTemp$0;
              var8 = dupTemp$0;
              var9 = new String[3][var6];
              dupTemp$1 = new long[3][var6];
              var4.field_w = dupTemp$1;
              var10 = dupTemp$1;
              dupTemp$2 = new int[3][var6 * var7];
              var4.field_n = dupTemp$2;
              var11 = dupTemp$2;
              var12 = 0;
              var13 = 0;
              var14 = 0;
              var15 = 0;
              var16 = 0;
              var17 = 0;
              var18 = var27.readUnsignedByte(-11);
              if (var18 > 0) {
                for (var19 = 0; var19 < var18; var19++) {
                  var20 = var27.readUnsignedByte(-11);
                  var21 = ArchiveRequest.field_w[var20].field_l;
                  var22 = var27.readLong(param0 ^ -31016);
                  var24 = var27.position;
                  if (var6 > var19) {
                    var8[0][var12] = var21;
                    var9[0][var12] = ArchiveRequest.field_w[var20].field_i;
                    var10[0][var12] = var22;
                    for (var25 = 0; var7 > var25; var25++) {
                      incrementValue$3 = var15;
                      var15++;
                      var11[0][incrementValue$3] = var27.readInt(true);
                    }
                    var12++;
                  }
                  if (var21 != null &&
                    PasswordValidator.isCurrentPlayerName(var21, true)) {
                    var8[1][var13] = ValidationStatusWidget.field_V;
                    var9[1][var13] = null;
                    var10[1][var13] = var22;
                    var13++;
                    var27.position = var24;
                    for (var25Lifetime1 = 0; var7 > var25Lifetime1; var25Lifetime1++) {
                      incrementValue$4 = var16;
                      var16++;
                      var11[1][incrementValue$4] = var27.readInt(true);
                    }
                  }
                  if (var6 > var14 &&
                    !ArchiveRequest.field_w[var20].field_m) {
                    ArchiveRequest.field_w[var20].field_m = true;
                    var8[2][var14] = var21;
                    var9[2][var14] = ArchiveRequest.field_w[var20].field_i;
                    var10[2][var14] = var22;
                    var27.position = var24;
                    var14++;
                    for (var25Lifetime2 = 0; var25Lifetime2 < var7; var25Lifetime2++) {
                      incrementValue$5 = var17;
                      var17++;
                      var11[2][incrementValue$5] = var27.readInt(true);
                    }
                  }
                }
              }
            }
            var4.field_s = true;
            var4.unlink(param0 ^ 2);
            return;
          }
          if (var2 == 1) {
            var3Lifetime1 = var27.readUnsignedShort((byte) -11);
            var4_long = var27.readLong(-31016);
            var6_ref_vi = (CampaignScoreSubmission) (ClientWidgetTheme.field_i.beginBackward((byte) 100));
            while (var6_ref_vi != null) {
              if (var3Lifetime1 != var6_ref_vi.field_u) {
                var6_ref_vi = (CampaignScoreSubmission) (ClientWidgetTheme.field_i.nextBackward(param0 + 62));
                continue;
              }
              break;
            }
            if (var6_ref_vi == null) {
              TileTextureFilter.closeGameServiceSocket((byte) 107);
              return;
            }
            var6_ref_vi.field_r = var4_long;
            var6_ref_vi.unlink(param0 ^ 2);
            return;
          }
          HuffmanCodec.reportClientError((Throwable) null, "HS1: " + RotationQuaternion.formatIncomingPacketDiagnostics(param0 + 121), 0);
          TileTextureFilter.closeGameServiceSocket((byte) 5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1), "dm.G(" + param0 + ')');
        }
    }

    final static void drawClippedRectangleOutline(int param0, int param1, int param2, int param3, int param4, int param5) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int[] var9 = null;
        int var10 = 0;
        int[] var11 = null;
        int[] var12 = null;
        var10 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param2 <= WidgetContainer.field_D &&
            param5 >= LobbyStyleAndMessageResources.field_e) {
            if (param1 < CanvasInputAndMusicPatchSupport.field_e) {
              var6_int = 0;
              param1 = CanvasInputAndMusicPatchSupport.field_e;
            } else {
              if (BitAndTextureDimensions.field_a >= param1) {
                var6_int = 1;
              } else {
                param1 = BitAndTextureDimensions.field_a;
                var6_int = 0;
              }
            }
            if (CanvasInputAndMusicPatchSupport.field_e <= param3) {
              if (param3 > BitAndTextureDimensions.field_a) {
                param3 = BitAndTextureDimensions.field_a;
                var7 = 0;
              } else {
                var7 = 1;
              }
            } else {
              var7 = 0;
              param3 = CanvasInputAndMusicPatchSupport.field_e;
            }
            if (LobbyStyleAndMessageResources.field_e <= param2) {
              incrementValue$0 = param2;
              param2++;
              RasterSpanAndClientResources.fillRasterSpan(-93, param1, HighscoreSummaryRow.field_e[incrementValue$0], param3, param4);
            } else {
              param2 = LobbyStyleAndMessageResources.field_e;
            }
            if (param5 <= WidgetContainer.field_D) {
              incrementValue$1 = param5;
              param5--;
              RasterSpanAndClientResources.fillRasterSpan(-116, param1, HighscoreSummaryRow.field_e[incrementValue$1], param3, param4);
            } else {
              param5 = WidgetContainer.field_D;
            }
            if (var6_int != 0 &&
              var7 != 0) {
              for (var8 = param2; var8 <= param5; var8++) {
                var12 = HighscoreSummaryRow.field_e[var8];
                var11 = var12;
                var9 = var11;
                var12[param3] = param4;
                var9[param1] = param4;
              }
            } else {
              if (var6_int != 0) {
                for (var8 = param2; var8 <= param5; var8++) {
                  HighscoreSummaryRow.field_e[var8][param1] = param4;
                }
              } else {
                if (var7 != 0) {
                  for (var8 = param2; var8 <= param5; var8++) {
                    HighscoreSummaryRow.field_e[var8][param3] = param4;
                  }
                }
              }
            }
          }
          if (param0 != 0) {
            SocialListPane.clearSharedClientText(-21);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var6), "dm.F(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final static int fitPopupVerticalPosition(int param0, int param1, int param2, int param3) {
        if (!(param2 + (param3 + param0) > SoftwareRasterizer.field_j)) {
          return param0 + param3;
        }
        if (-param2 + param3 >= param1) {
          return param3 - param2;
        }
        return SoftwareRasterizer.field_j - param2;
    }

    SocialListPane(long param0, UiPanel param1, UiPanel param2, VerticalScrollbar param3, UiPanel param4, String param5, String param6) {
        super(param0, param1);
        try {
          this.field_Mb = new UiPanel(0L, (UiPanel) null);
          this.field_Lb = new ScrollableWidgetPane(0L, this.field_Mb, param2, param3);
          this.field_Hb = new UiPanel(0L, param4);
          this.field_Kb = new UiPanel(0L, param4);
          this.field_Hb.field_S = param5;
          this.field_Kb.field_S = param6;
          this.addChildWidget(this.field_Lb, 121);
          this.addChildWidget(this.field_Hb, 118);
          this.addChildWidget(this.field_Kb, 126);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "dm.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_Ib = "Ignore";
        field_Jb = "Offer draw";
    }
}
