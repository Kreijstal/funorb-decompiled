/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class HslAdjustTextureOperation extends TextureOperation {
    private int field_s;
    static int[] field_B;
    static int[] field_w;
    private int field_G;
    private int field_E;
    static double[] field_D;
    private int field_t;
    private int field_A;
    static double[] field_x;
    private int field_F;
    static java.security.SecureRandom field_y;
    private int field_z;
    static int[] field_C;
    private int field_v;
    private int field_u;

    final int[][] getColorRow(int param0, int param1) {
        int var11 = 0;
        int[][] var3;
        int[] var8;
        int[] var9;
        int[] var10;
        int var12;
        int[][] var13;
        int[][] var15;
        int[][] var20;
        int[][] var28;
        int[] var29;
        int[] var30;
        int[] var31;
        var12 = Torquing.field_u;
        if (param0 != -29116) {
          this.field_u = 7;
        }
        var20 = this.field_r.getRow(15142, param1);
        var15 = var20;
        var13 = var15;
        var3 = var13;
        if (this.field_r.field_b) {
          var28 = this.getColorInputRow(24066, param1, 0);
          var30 = var28[0];
          var31 = var28[1];
          var29 = var28[2];
          var8 = var20[0];
          var9 = var20[1];
          var10 = var20[2];
          for (var11 = 0; AccountValidationSupport.field_c > var11; var11++) {
            this.convertRgbToHsl(var29[var11], var30[var11], 117, var31[var11]);
            this.field_v = this.field_v + this.field_z;
            this.field_A = this.field_A + this.field_t;
            this.field_F = this.field_F + this.field_G;
            while (this.field_F < 0) {
              this.field_F = this.field_F + 4096;
            }
            if (0 > this.field_A) {
              this.field_A = 0;
            }
            while (this.field_F > 4096) {
              this.field_F = this.field_F - 4096;
            }
            if (this.field_v < 0) {
              this.field_v = 0;
            }
            if (this.field_A > 4096) {
              this.field_A = 4096;
            }
            if (4096 < this.field_v) {
              this.field_v = 4096;
            }
            this.convertHslToRgb(-4, this.field_A, this.field_v, this.field_F);
            var8[var11] = this.field_s;
            var9[var11] = this.field_u;
            var10[var11] = this.field_E;
          }
        }
        return var3;
    }

    final static boolean pollLobbySocketConnection(int param0, boolean param1) {
        try {
          IsaacPacketBuffer var4 = null;
          IsaacPacketBuffer var5 = null;
          if (null == NineSliceSpriteSupport.field_b) {
            NineSliceSpriteSupport.field_b = ConstantMonochromeTextureOperation.field_t.requestDirectSocket(TrackerModuleArchiveAccess.field_b, InvertTextureOperation.field_t, param0 ^ -369);
          }
          if (NineSliceSpriteSupport.field_b.status == 0) {
            return false;
          }
          if (param0 != 269) {
            HslAdjustTextureOperation.pollLobbySocketConnection(-117, true);
          }
          long dupTemp$0 = ClientClock.correctedCurrentTimeMillis(-1);
          ScaledLine.field_k = dupTemp$0;
          RichTextWidget.field_C = dupTemp$0;
          if (1 != NineSliceSpriteSupport.field_b.status) {
            Cp1252ExtensionTable.field_a = AlternateUsernameLoginCredentials.field_i;
          } else {
            try {
              CrossedWaveMaskTextureOperation.field_E = new BufferedSocket((java.net.Socket) (NineSliceSpriteSupport.field_b.result), ConstantMonochromeTextureOperation.field_t);
              OutgoingPacketState.field_d.position = 0;
              var4 = ScaledVectorShape.field_d;
              var5 = var4;
              var5.position = 0;
              Cp1252ExtensionTable.field_a = TextHotspotBounds.field_o;
              UrlRequest.field_d = !param1 ? -1 : -2;
              IntrusiveNodeHashTable.field_f = !param1 ? -1 : -2;
              ProceduralTextureArchive.field_h = !param1 ? -1 : -2;
              IntrusiveNode.writeUpdateHandshakeHeader(PlayerBall.field_j, 107, MonochromeRowCache.field_i, OutgoingPacketState.field_d, SocketConnector.field_d);
              DropTargetWidgetContainer.flushOutgoingClientPackets((byte) -95, -1);
            } catch (IOException iOException) {
              Cp1252ExtensionTable.field_a = AlternateUsernameLoginCredentials.field_i;
            }
          }
          NineSliceSpriteSupport.field_b = null;
          return true;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public HslAdjustTextureOperation() {
        super(1, false);
        this.field_t = 0;
        this.field_z = 0;
        this.field_G = 0;
    }

    final static int updateMembershipSlides(int param0, boolean param1) {
        int stackIn_63_0 = 0;
        int stackIn_66_0 = 0;
        int stackIn_72_0 = 0;
        int stackIn_75_0 = 0;
        int stackIn_79_0 = 0;
        int stackIn_81_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = Torquing.field_u;
        try {
          NameSuggestionsPanel.field_E = NameSuggestionsPanel.field_E + 65536;
          while (65536 <= SliderScaleRenderer.multiplyFixed16(NameSuggestionsPanel.field_E, (byte) -18, CachedTextureProvider.field_k)) {
            NameSuggestionsPanel.field_E = NameSuggestionsPanel.field_E - CachedTextureProvider.field_k;
            RankingMetricSupport.field_c = RankingMetricSupport.field_c + 1;
          }
          var2_int = -1;
          if (ScrollingCircleRenderer.field_d != null) {
            var2_int = ScrollingCircleRenderer.field_d.length;
          } else {
            if (ModalDialogHost.field_H != null) {
              var2_int = ModalDialogHost.field_H.length;
            }
          }
          if (-1 != var2_int) {
            boolean decompiledFrameRemainder0 = true;
            if (RangeRemapTextureOperation.field_t < CachedTextureProvider.field_q) {
              RangeRemapTextureOperation.field_t = RangeRemapTextureOperation.field_t + 1;
              if (RangeRemapTextureOperation.field_t > CachedTextureProvider.field_j && (ScrollingCircleRenderer.field_d == null ||
                null == ScrollingCircleRenderer.field_d[AccountIdentifierState.field_a])) {
                RangeRemapTextureOperation.field_t = RangeRemapTextureOperation.field_t - 1;
                decompiledFrameRemainder0 = false;
              }
              else {
                if (RangeRemapTextureOperation.field_t >= CachedTextureProvider.field_q &&
                  null == ScrollingCircleRenderer.field_d[(1 + AccountIdentifierState.field_a) % var2_int]) {
                  RangeRemapTextureOperation.field_t = RangeRemapTextureOperation.field_t - 1;
                }
              }
            }
            if (CachedTextureProvider.field_q <= RangeRemapTextureOperation.field_t) {
              TextFieldValidator.field_h = AccountIdentifierState.field_a;
              RangeRemapTextureOperation.field_t = RangeRemapTextureOperation.field_t - CachedTextureProvider.field_q;
              if (!FullscreenFocusCanvas.field_c) {
                AccountIdentifierState.field_a = AccountIdentifierState.field_a - 1;
                if (AccountIdentifierState.field_a < 0) {
                  AccountIdentifierState.field_a = AccountIdentifierState.field_a + var2_int;
                }
              } else {
                AccountIdentifierState.field_a = AccountIdentifierState.field_a + 1;
                if (AccountIdentifierState.field_a >= var2_int) {
                  AccountIdentifierState.field_a = AccountIdentifierState.field_a - var2_int;
                }
              }
            }
            if (RangeRemapTextureOperation.field_t > CachedTextureProvider.field_j) {
              FullscreenFocusCanvas.field_c = true;
            }
          }
          if (param0 != -457010900) {
            field_w = (int[]) null;
          }
          if (StandardContentDialog.field_db != null) {
            var3 = 357 - StandardContentDialog.field_db.field_u / 2;
            var4 = 0;
            if (0 != DualLinkNode.field_o &&
              IntrusiveDequeCursor.field_c > var3 &&
              IntrusiveDequeCursor.field_c < var3 + StandardContentDialog.field_db.field_t) {
              if (NormalMapTextureOperation.field_s > -StandardContentDialog.field_db.field_s + 269 &&
                NormalMapTextureOperation.field_s < 269) {
                FullscreenFocusCanvas.field_c = false;
                var4 = 1;
                RangeRemapTextureOperation.field_t = CachedTextureProvider.field_q;
              }
              if (NormalMapTextureOperation.field_s > 586 &&
                NormalMapTextureOperation.field_s < StandardContentDialog.field_db.field_s + 586) {
                FullscreenFocusCanvas.field_c = true;
                var4 = 1;
                RangeRemapTextureOperation.field_t = CachedTextureProvider.field_q;
              }
            }
            if (var4 == 0 &&
              CachedTextureProvider.field_j < RangeRemapTextureOperation.field_t &&
              QuickChatParameterKind.field_e > var3 &&
              var3 + StandardContentDialog.field_db.field_t > QuickChatParameterKind.field_e) {
              if (269 - StandardContentDialog.field_db.field_s < NoisePermutationEntry.field_t &&
                NoisePermutationEntry.field_t < 269) {
                RangeRemapTextureOperation.field_t = CachedTextureProvider.field_j;
              }
              if (586 < NoisePermutationEntry.field_t &&
                NoisePermutationEntry.field_t < 586 + StandardContentDialog.field_db.field_s) {
                RangeRemapTextureOperation.field_t = CachedTextureProvider.field_j;
              }
            }
          }
          if (!param1) {
            return 0;
          }
          WavePatternTextureOperation.field_s.updatePointerSelection(true, NoisePermutationEntry.findMembershipButtonAtPoint(NoisePermutationEntry.field_t, false, QuickChatParameterKind.field_e), NoisePermutationEntry.findMembershipButtonAtPoint(NormalMapTextureOperation.field_s, false, IntrusiveDequeCursor.field_c));
          if (WavePatternTextureOperation.field_s.isClickOrConfirmRequested((byte) -60)) {
            if (WavePatternTextureOperation.field_s.field_g == 0) {
              stackIn_63_0 = 3;
              return stackIn_63_0;
            }
            if (WavePatternTextureOperation.field_s.field_g == 1) {
              stackIn_66_0 = 2;
              return stackIn_66_0;
            }
          }
          while (true) {
            if (!NanoFrameTimer.pollKeyEvent((byte) -13)) {
              stackIn_81_0 = 0;
              return stackIn_81_0;
            }
            WavePatternTextureOperation.field_s.handleArrowNavigation((byte) 119, 0);
            if (WavePatternTextureOperation.field_s.isClickOrConfirmRequested((byte) -60)) {
              if (0 == WavePatternTextureOperation.field_s.field_g) {
                stackIn_72_0 = 3;
                return stackIn_72_0;
              }
              if (WavePatternTextureOperation.field_s.field_g == 1) {
                stackIn_75_0 = 1;
                return stackIn_75_0;
              }
            }
            if (UsernameLoginCredentials.field_f != 13) {
              continue;
            }
            break;
          }
          stackIn_79_0 = 1;
          return stackIn_79_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var2), "mo.E(" + param0 + ',' + param1 + ')');
        }
    }

    private final void convertRgbToHsl(int param0, int param1, int param2, int param3) {
        int stackIn_5_0 = 0;
        int stackIn_8_0 = 0;
        int stackIn_11_0 = 0;
        int stackIn_14_0 = 0;
        int stackIn_21_1 = 0;
        int stackIn_25_1 = 0;
        int stackIn_29_1 = 0;
        int stackIn_37_1 = 0;
        int stackIn_38_2 = 0;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var5Lifetime1;
        int var6Lifetime1;
        var11 = Torquing.field_u;
        if (param2 < 97) {
          field_C = (int[]) null;
        }
        stackIn_5_0 = (param1 > param3) ? param1 : param3;
        var5 = stackIn_5_0;
        stackIn_8_0 = (var5 < param0) ? param0 : var5;
        var5Lifetime1 = stackIn_8_0;
        stackIn_11_0 = (param1 < param3) ? param1 : param3;
        var6 = stackIn_11_0;
        stackIn_14_0 = (var6 > param0) ? param0 : var6;
        var6Lifetime1 = stackIn_14_0;
        this.field_v = (var6Lifetime1 + var5Lifetime1) / 2;
        var7 = -var6Lifetime1 + var5Lifetime1;
        if (var7 > 0) {
          var8 = (var5Lifetime1 - param1 << 12) / var7;
          var9 = (-param3 + var5Lifetime1 << 12) / var7;
          var10 = (var5Lifetime1 - param0 << 12) / var7;
          if (var5Lifetime1 == param1) {
            if (var6Lifetime1 == param3) {
              stackIn_29_1 = var10 + 20480;
            } else {
              stackIn_29_1 = -var9 + 4096;
            }
            this.field_F = stackIn_29_1;
          } else {
            if (var5Lifetime1 != param3) {
              if (var6Lifetime1 == param1) {
                stackIn_25_1 = 12288 + var9;
              } else {
                stackIn_25_1 = -var8 + 20480;
              }
              this.field_F = stackIn_25_1;
            } else {
              if (var6Lifetime1 != param0) {
                stackIn_21_1 = -var10 + 12288;
              } else {
                stackIn_21_1 = var8 + 4096;
              }
              this.field_F = stackIn_21_1;
            }
          }
          this.field_F = this.field_F / 6;
        } else {
          this.field_F = 0;
        }
        if (0 < this.field_v &&
          this.field_v < 4096) {
          stackIn_37_1 = var7 << 12;
          if (2048 < this.field_v) {
            stackIn_38_2 = 8192 - this.field_v * 2;
          } else {
            stackIn_38_2 = 2 * this.field_v;
          }
          this.field_A = stackIn_37_1 / stackIn_38_2;
        } else {
          this.field_A = 0;
        }
    }

    final void decodeParameter(PacketBuffer param0, int param1, int param2) {
        int var4_int = 0;
        int var5 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var5 = Torquing.field_u;
        try {
          var4_int = param2;
          if (var4_int == 0) {
            this.field_G = param0.readShort(param1 + 65501);
          } else {
            if (var4_int == 1) {
              this.field_t = (param0.readByte((byte) 23) << 12) / 100;
            } else {
              if (2 == var4_int) {
                this.field_z = (param0.readByte((byte) 77) << 12) / 100;
              }
            }
          }
          if (param1 != 35) {
            this.field_s = -80;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_13_0 = var4;
          stackIn_13_1 = new StringBuilder().append("mo.H(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final void convertHslToRgb(int param0, int param1, int param2, int param3) {
        int stackIn_5_0 = 0;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        var14 = Torquing.field_u;
        if (param0 != -4) {
          return;
        }
        if (param2 > 2048) {
          stackIn_5_0 = param2 + param1 - (param2 * param1 >> 12);
        } else {
          stackIn_5_0 = (param1 + 4096) * param2 >> 12;
        }
        var5 = stackIn_5_0;
        if (var5 > 0) {
          param3 = param3 * 6;
          var6 = -var5 + param2 + param2;
          var7 = (-var6 + var5 << 12) / var5;
          var8 = param3 >> 12;
          var9 = -(var8 << 12) + param3;
          var10 = var5;
          var10 = var7 * var10 >> 12;
          var10 = var9 * var10 >> 12;
          var11 = var6 + var10;
          var12 = -var10 + var5;
          var13 = var8;
          if (var13 != 0) {
            if (var13 == 1) {
              this.field_u = var5;
              this.field_E = var6;
              this.field_s = var12;
            } else {
              if (2 != var13) {
                if (var13 == 3) {
                  this.field_s = var6;
                  this.field_u = var12;
                  this.field_E = var5;
                } else {
                  if (4 == var13) {
                    this.field_u = var6;
                    this.field_E = var5;
                    this.field_s = var11;
                  } else {
                    if (var13 == 5) {
                      this.field_u = var6;
                      this.field_E = var12;
                      this.field_s = var5;
                    }
                  }
                }
              } else {
                this.field_s = var6;
                this.field_u = var5;
                this.field_E = var11;
              }
            }
          } else {
            this.field_E = var6;
            this.field_u = var11;
            this.field_s = var5;
          }
        } else {
          this.field_E = param2;
          this.field_u = param2;
          this.field_s = param2;
        }
        return;
    }

    final static void alignSpriteCanvasToFourPixels(Sprite param0, int param1) {
        int var7 = 0;
        int var8 = 0;
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var9 = 0;
        var9 = Torquing.field_u;
        try {
          if (0 == (3 & (param0.field_r | (param0.field_v | (param0.field_t | param0.field_s))))) {
            return;
          }
          var2_int = (3 & param0.field_v) + param0.field_s;
          var3 = param0.field_t + (3 & param0.field_r);
          var2_int = var2_int - (3 & var2_int) + 4;
          var3 = var3 + (-(3 & var3) + param1);
          var4 = new int[var2_int * var3];
          var5 = 0;
          var6 = (3 & param0.field_v) + var2_int * (param0.field_r & 3);
          for (var7 = 0; var7 < param0.field_t; var7++) {
            for (var8 = 0; var8 < param0.field_s; var8++) {
              incrementValue$0 = var6;
              var6++;
              incrementValue$1 = var5;
              var5++;
              var4[incrementValue$0] = param0.field_y[incrementValue$1];
            }
            var6 = var6 + (-param0.field_s + var2_int);
          }
          param0.field_r = param0.field_r & -4;
          param0.field_y = var4;
          param0.field_v = param0.field_v & -4;
          param0.field_t = var3;
          param0.field_s = var2_int;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("mo.A(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_B = null;
        field_x = null;
        field_D = null;
        field_C = null;
        field_w = null;
        field_y = null;
        if (param0 != -16) {
          field_C = (int[]) null;
        }
    }

    static {
        field_w = new int[4];
        field_x = new double[]{0.0, 1.0, 0.0, 0.5, 0.0, 1.5};
        field_D = new double[]{4.0, 4.0, 0.0, 4.0, 0.5, 4.0};
        field_C = new int[]{0, 1, 2, 3, 4, 5};
    }
}
