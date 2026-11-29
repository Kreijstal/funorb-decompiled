/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountReplyAndRasterState {
    private boolean field_k;
    int[] field_g;
    int field_j;
    int field_i;
    private long field_f;
    private int field_d;
    String field_e;
    static int[] field_b;
    private String field_h;
    static Sprite[] field_c;
    int field_a;

    final static void rasterizeGouraudTriangleWithHalfBlend(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int[] param12, int param13, int param14, int param15, int param16) {
        int var17_int = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        int var30 = 0;
        int var31 = 0;
        int var32 = 0;
        int var33 = 0;
        int var34 = 0;
        int var35 = 0;
        int var36 = 0;
        int var37 = 0;
        int var38 = 0;
        int var39 = 0;
        int var40 = 0;
        int var41 = 0;
        int var42 = 0;
        RuntimeException stackIn_77_0 = null;
        StringBuilder stackIn_77_1 = null;
        String stackIn_78_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var17 = null;
        int var35Lifetime1;
        int var36Lifetime1;
        int var37Lifetime1;
        int var38Lifetime1;
        int var39Lifetime1;
        int var40Lifetime1;
        int var36Lifetime2;
        int var36Lifetime3;
        int var37Lifetime2;
        int var38Lifetime2;
        int var39Lifetime2;
        int var40Lifetime2;
        var42 = SolKnight.field_L ? 1 : 0;
        try {
          if (param8 >= 0 &&
            RasterProjectionTables.field_a > param4) {
            if (param0 < 0 &&
              param9 < 0 &&
              param10 < 0) {
              return;
            }
            if (param0 >= RasterProjectionTables.field_i &&
              RasterProjectionTables.field_i <= param9 &&
              param10 >= RasterProjectionTables.field_i) {
              return;
            }
            var34 = param8 - param4;
            if (param4 == param16) {
              if (param8 != param4) {
                var35 = param8 - param16;
                if (param9 <= param0) {
                  var22 = param2 << 16;
                  var25 = param7 << 16;
                  var26 = param14 << 16;
                  var21 = param5 << 16;
                  var23 = (param3 - param5 << 16) / var35;
                  var32 = (-param1 + param11 << 16) / var34;
                  var30 = param1 << 16;
                  var28 = (-param14 + param15 << 16) / var34;
                  var24 = (param3 - param2 << 16) / var34;
                  var19 = (param10 - param9 << 16) / var35;
                  var27 = (param15 - param7 << 16) / var35;
                  var18 = param0 << 16;
                  var31 = (param11 - param13 << 16) / var35;
                  var29 = param13 << 16;
                  var17_int = param9 << 16;
                  var20 = (param10 - param0 << 16) / var34;
                } else {
                  var19 = (param10 - param0 << 16) / var34;
                  var23 = (-param2 + param3 << 16) / var34;
                  var32 = (param11 - param13 << 16) / var35;
                  var28 = (-param7 + param15 << 16) / var35;
                  var20 = (-param9 + param10 << 16) / var35;
                  var27 = (param15 - param14 << 16) / var34;
                  var24 = (param3 - param5 << 16) / var35;
                  var21 = param2 << 16;
                  var31 = (-param1 + param11 << 16) / var34;
                  var17_int = param0 << 16;
                  var22 = param5 << 16;
                  var18 = param9 << 16;
                  var26 = param7 << 16;
                  var30 = param13 << 16;
                  var29 = param1 << 16;
                  var25 = param14 << 16;
                }
              } else {
                var32 = 0;
                var26 = param7;
                var25 = param14;
                var31 = 0;
                var19 = 0;
                var30 = param13;
                var27 = 0;
                var18 = param9 << 16;
                var24 = 0;
                var17_int = param0 << 16;
                var28 = 0;
                var20 = 0;
                var29 = param1;
                var22 = param5;
                var21 = param2;
                var23 = 0;
              }
              var33 = 0;
              if (param4 < 0) {
                param4 = Math.min(-param4, param16 - param4);
                var30 = var30 + var32 * param4;
                var22 = var22 + param4 * var24;
                var29 = var29 + var31 * param4;
                var18 = var18 + var20 * param4;
                var17_int = var17_int + var19 * param4;
                var25 = var25 + var27 * param4;
                var21 = var21 + var23 * param4;
                var26 = var26 + param4 * var28;
                param4 = 0;
              }
            } else {
              var18 = param0 << 16;
              var17_int = param0 << 16;
              var22 = param2 << 16;
              var21 = param2 << 16;
              var30 = param1 << 16;
              var29 = param1 << 16;
              var26 = param14 << 16;
              var25 = param14 << 16;
              var35 = -param4 + param16;
              var19 = (-param0 + param9 << 16) / var35;
              var20 = (-param0 + param10 << 16) / var34;
              if (var20 <= var19) {
                var36 = var19;
                var19 = var20;
                var20 = var36;
                var33 = 1;
                var23 = (param3 - param2 << 16) / var34;
                var28 = (param7 - param14 << 16) / var35;
                var31 = (-param1 + param11 << 16) / var34;
                var24 = (param5 - param2 << 16) / var35;
                var32 = (-param1 + param13 << 16) / var35;
                var27 = (param15 - param14 << 16) / var34;
              } else {
                var28 = (param15 - param14 << 16) / var34;
                var27 = (param7 - param14 << 16) / var35;
                var23 = (-param2 + param5 << 16) / var35;
                var33 = 0;
                var32 = (param11 - param1 << 16) / var34;
                var24 = (-param2 + param3 << 16) / var34;
                var31 = (-param1 + param13 << 16) / var35;
              }
              boolean decompiledFrameRemainder0 = true;
              if (param4 < 0) {
                if (0 > param16) {
                  param4 = -param4 + param16;
                  var21 = var21 + param4 * var23;
                  var22 = var22 + param4 * var24;
                  var25 = var25 + var27 * param4;
                  var30 = var30 + var32 * param4;
                  var18 = var18 + param4 * var20;
                  var26 = var26 + param4 * var28;
                  var29 = var29 + param4 * var31;
                  var17_int = var17_int + param4 * var19;
                  param4 = param16;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  param4 = -param4;
                  var18 = var18 + var20 * param4;
                  var25 = var25 + var27 * param4;
                  var29 = var29 + param4 * var31;
                  var22 = var22 + var24 * param4;
                  var21 = var21 + param4 * var23;
                  var17_int = var17_int + param4 * var19;
                  var26 = var26 + var28 * param4;
                  var30 = var30 + param4 * var32;
                  param4 = 0;
                }
              }
              if (decompiledFrameRemainder0) {
                var36Lifetime2 = RasterProjectionTables.field_d[param4];
                while (param4 < param16) {
                  var37 = var17_int >> 16;
                  if (RasterProjectionTables.field_i > var37) {
                    var38 = -(var17_int >> 16) + (var18 >> 16);
                    if (var38 == 0) {
                      if (var37 >= 0 &&
                        var37 < RasterProjectionTables.field_i) {
                        Archive.blendHalfRgbGradientSpan(var38, 26, param12, 0, 0, 0, var25, var36Lifetime2 + var37, var29, var21);
                      }
                    } else {
                      var39 = (-var21 + var22) / var38;
                      var40 = (-var25 + var26) / var38;
                      var41 = (var30 - var29) / var38;
                      if (var37 + var38 >= RasterProjectionTables.field_i) {
                        var38 = -1 + (-var37 + RasterProjectionTables.field_i);
                      }
                      if (var37 < 0) {
                        Archive.blendHalfRgbGradientSpan(var37 + var38, param6 ^ 1517200866, param12, var40, var41, var39, -(var37 * var40) + var25, var36Lifetime2, -(var41 * var37) + var29, -(var39 * var37) + var21);
                      } else {
                        Archive.blendHalfRgbGradientSpan(var38, 88, param12, var40, var41, var39, var25, var37 + var36Lifetime2, var29, var21);
                      }
                    }
                  }
                  param4++;
                  if (RasterProjectionTables.field_a <= param4) {
                    return;
                  }
                  var22 = var22 + var24;
                  var30 = var30 + var32;
                  var25 = var25 + var27;
                  var36Lifetime2 = var36Lifetime2 + SoftwareRasterizer.field_a;
                  var21 = var21 + var23;
                  var17_int = var17_int + var19;
                  var26 = var26 + var28;
                  var18 = var18 + var20;
                  var29 = var29 + var31;
                }
              }
              var36Lifetime3 = -param16 + param8;
              if (var36Lifetime3 == 0) {
                var32 = 0;
                var28 = 0;
                var23 = 0;
                var27 = 0;
                var24 = 0;
                var20 = 0;
                var19 = 0;
                var31 = 0;
              } else {
                var37Lifetime2 = param10 << 16;
                var38Lifetime2 = param3 << 16;
                var39Lifetime2 = param15 << 16;
                var40Lifetime2 = param11 << 16;
                if (var33 == 0) {
                  var17_int = param9 << 16;
                  var29 = param13 << 16;
                  var25 = param7 << 16;
                  var21 = param5 << 16;
                } else {
                  var18 = param9 << 16;
                  var22 = param5 << 16;
                  var26 = param7 << 16;
                  var30 = param13 << 16;
                }
                var32 = (var40Lifetime2 - var30) / var36Lifetime3;
                var27 = (-var25 + var39Lifetime2) / var36Lifetime3;
                var28 = (-var26 + var39Lifetime2) / var36Lifetime3;
                var31 = (var40Lifetime2 - var29) / var36Lifetime3;
                var20 = (-var18 + var37Lifetime2) / var36Lifetime3;
                var24 = (-var22 + var38Lifetime2) / var36Lifetime3;
                var23 = (-var21 + var38Lifetime2) / var36Lifetime3;
                var19 = (-var17_int + var37Lifetime2) / var36Lifetime3;
              }
            }
            if (param6 != 1517200784) {
              field_c = (Sprite[]) null;
            }
            if (param4 < 0) {
              param4 = -param4;
              var21 = var21 + param4 * var23;
              var29 = var29 + var31 * param4;
              var26 = var26 + var28 * param4;
              var30 = var30 + var32 * param4;
              var22 = var22 + var24 * param4;
              var25 = var25 + param4 * var27;
              var18 = var18 + param4 * var20;
              var17_int = var17_int + var19 * param4;
              param4 = 0;
            }
            var35Lifetime1 = RasterProjectionTables.field_d[param4];
            while (param4 < param8) {
              var36Lifetime1 = var17_int >> 16;
              if (RasterProjectionTables.field_i > var36Lifetime1) {
                var37Lifetime1 = -(var17_int >> 16) + (var18 >> 16);
                if (var37Lifetime1 != 0) {
                  var38Lifetime1 = (var22 - var21) / var37Lifetime1;
                  var39Lifetime1 = (var26 - var25) / var37Lifetime1;
                  var40Lifetime1 = (-var29 + var30) / var37Lifetime1;
                  if (RasterProjectionTables.field_i <= var36Lifetime1 + var37Lifetime1) {
                    var37Lifetime1 = RasterProjectionTables.field_i - var36Lifetime1 - 1;
                  }
                  if (var36Lifetime1 >= 0) {
                    Archive.blendHalfRgbGradientSpan(var37Lifetime1, param6 ^ 1517200837, param12, var39Lifetime1, var40Lifetime1, var38Lifetime1, var25, var36Lifetime1 + var35Lifetime1, var29, var21);
                  } else {
                    Archive.blendHalfRgbGradientSpan(var37Lifetime1 + var36Lifetime1, 112, param12, var39Lifetime1, var40Lifetime1, var38Lifetime1, -(var36Lifetime1 * var39Lifetime1) + var25, var35Lifetime1, var29 - var36Lifetime1 * var40Lifetime1, -(var38Lifetime1 * var36Lifetime1) + var21);
                  }
                } else {
                  if (var36Lifetime1 >= 0 &&
                    var36Lifetime1 < RasterProjectionTables.field_i) {
                    Archive.blendHalfRgbGradientSpan(var37Lifetime1, param6 - 1517200669, param12, 0, 0, 0, var25, var36Lifetime1 + var35Lifetime1, var29, var21);
                  }
                }
              }
              param4++;
              if (param4 >= RasterProjectionTables.field_a) {
                return;
              }
              var29 = var29 + var31;
              var21 = var21 + var23;
              var18 = var18 + var20;
              var17_int = var17_int + var19;
              var26 = var26 + var28;
              var35Lifetime1 = var35Lifetime1 + SoftwareRasterizer.field_a;
              var22 = var22 + var24;
              var25 = var25 + var27;
              var30 = var30 + var32;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var17 = decompiledCaughtException;
          stackIn_77_0 = var17;
          stackIn_77_1 = new StringBuilder().append("hf.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',');
          if (param12 == null) {
            stackIn_78_2 = "null";
          } else {
            stackIn_78_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_77_0), ((StringBuilder) (Object) stackIn_77_1).append(stackIn_78_2).append(',').append(param13).append(',').append(param14).append(',').append(param15).append(',').append(param16).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          return;
        }
        field_b = null;
        field_c = null;
    }

    final int getChatRetentionGroup(int param0) {
        if (!this.field_k && (this.field_i != 2 ||
          this.field_d <= 0)) {
          if (~this.field_f == ~IntrusiveDeque.field_f) {
            return 1;
          }
          if (MusicPatchPcmStream.field_p == 2 &&
            BufferedSocket.hasSecondaryContactByName((byte) -105, this.field_h)) {
            return 1;
          }
          if (param0 == 1910696752) {
            return 0;
          }
          this.getChatRetentionGroup(13);
          return 0;
        }
        return 2;
    }

    final static void showInitialLoginDialog(boolean param0, int param1, boolean param2, String param3) {
        try {
          RegistrationAndAchievementState.resetAccountRequestState((byte) -35);
          AccountControlsAndOrbCoinResources.field_b.closeAllDialogs(param1 ^ 17073);
          ClientException.field_a = new LoginPanel(SoundCache.field_h, (String) null, RegistrationAndAchievementState.field_b, param0, param2);
          if (param1 != 17072) {
            String var5 = (String) null;
            AccountReplyAndRasterState.showInitialLoginDialog(false, -42, false, (String) null);
          }
          ContentTransitionDialog.field_cb = new StandardContentDialog(AccountControlsAndOrbCoinResources.field_b, ClientException.field_a);
          AccountControlsAndOrbCoinResources.field_b.showDialog(ContentTransitionDialog.field_cb, param1 ^ 17105);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "hf.D(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    AccountReplyAndRasterState(boolean param0) {
        this.field_d = DropTargetWidgetContainer.field_I;
        this.field_a = AccountAndGameInputState.field_c;
        this.field_j = MenuAndCacheResources.field_b;
        this.field_k = SimpleModeAndTextSupport.field_e;
        this.field_e = SavedAccountTextState.field_a;
        if (param0) {
          this.field_g = RegistrationAgreementPane.field_G;
        } else {
          this.field_g = null;
        }
        this.field_h = MenuScreensAndTextLoading.field_a;
        this.field_i = ProxySocketConnector.field_m;
        this.field_f = WhirlpoolAndAccountRequestState.field_b;
    }

    static {
        field_b = new int[8192];
    }
}
