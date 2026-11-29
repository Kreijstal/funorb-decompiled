/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordTextWidgetRenderer extends PanelTextWidgetRenderer {
    static RgbSprite[] field_y;
    static RgbSprite field_z;
    static RgbSprite[] field_A;
    static String field_x;

    final static void drawTintedHorizontalThreeSlice(int param0, int param1, int param2, RgbSprite[] param3, int param4, int param5) {
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param3 != null &&
            param2 > 0) {
            var6_int = param3[0].field_u;
            var7 = param3[2].field_u;
            var8 = param3[1].field_u;
            param3[0].drawTintedGray(param1, param0, param4);
            param3[2].drawTintedGray(-var7 + param2 + param1, param0, param4);
            SoftwareRasterizer.saveClip(MissionCheckpointState.field_i);
            SoftwareRasterizer.intersectClip(param1 + var6_int, param0, param2 + (param1 - var7), param0 + param3[1].field_r);
            var9 = param1 + var6_int;
            if (param5 <= 107) {
              return;
            }
            var10 = param1 + param2 - var7;
            for (param1 = var9; var10 > param1; param1 = param1 + var8) {
              param3[1].drawTintedGray(param1, param0, param4);
            }
            SoftwareRasterizer.restoreClip(MissionCheckpointState.field_i);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_13_0 = var6;
          stackIn_13_1 = new StringBuilder().append("km.AA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static void writeIntegerLookupRequest(PendingScoreLookup param0, int param1, int param2) {
        CipherPacketBuffer var3 = null;
        String var4 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          var3 = AccountRequestIdentifier.field_b;
          var3.writeCipheredByte(19319, param2);
          var3.writeByte(96, 2);
          var3.writeByte(param1 ^ -19825, 0);
          var3.writeByte(param1 ^ -19780, param0.field_l);
          if (param1 != -19746) {
            var4 = (String) null;
            PasswordTextWidgetRenderer.showLoadingProgressDialog((String) null, true, -0.6628716588020325f, (byte) -73);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_5_0 = var3_ref;
          stackIn_5_1 = new StringBuilder().append("km.CA(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_x = null;
        field_z = null;
        if (param0 <= 46) {
          return;
        }
        field_y = null;
        field_A = null;
    }

    final static void showLoadingProgressDialog(String param0, boolean param1, float param2, byte param3) {
        try {
          if (null == QuickChatPhraseDefinition.field_t) {
            QuickChatPhraseDefinition.field_t = new ProgressDialog(ModalDialogUiState.field_e, GameAppletShell.field_g);
            ModalDialogUiState.field_e.showDialog(QuickChatPhraseDefinition.field_t, 98);
          }
          QuickChatPhraseDefinition.field_t.setProgress(param2, param1, 127, param0);
          SoftwareRasterizer.clearRaster();
          if (param3 <= 122) {
            int[] var5 = (int[]) null;
            PasswordTextWidgetRenderer.drawTaperedGradientStroke((byte) -37, 35, -17, (int[]) null, 25, -125, (byte) 42, 124, 121, 123, 63);
          }
          AmbientSoundLoop.drawModalDialogLayers((byte) 80, true);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "km.W(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    PasswordTextWidgetRenderer(int param0) {
        this(PendingScoreSubmission.field_s, param0);
    }

    final String resolveDisplayText(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        RgbSprite[] var4 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 3) {
            var4 = (RgbSprite[]) null;
            PasswordTextWidgetRenderer.drawTintedHorizontalThreeSlice(-66, -3, -19, (RgbSprite[]) null, -48, -1);
          }
          stackIn_3_0 = ValidationStatusIcon.buildCharacterFilledString(param0.field_n.length(), 512, '*');
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("km.V(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void drawTaperedGradientStroke(byte param0, int param1, int param2, int[] param3, int param4, int param5, byte param6, int param7, int param8, int param9, int param10) {
        int var15 = 0;
        int var20 = 0;
        RuntimeException stackIn_39_0 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var11_int = 0;
        RuntimeException var11 = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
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
        var31 = HostileSpawn.field_I ? 1 : 0;
        try {
          param1 = param1 & -4;
          param10 = param10 & -4;
          param8 = param8 & -4;
          param2 = param2 & -4;
          param5 = param5 & -4;
          param4 = param4 & -4;
          MissionSelectionAndResourceAccess.setStrokeClipBounds(-19104, param10, param4, param1, param2, param8, param5);
          var11_int = -PendingBinarySubmission.field_q + EntityTypeAndRenderSupport.field_f;
          var12 = -PositionalAmbientSoundLoop.field_n + MissionMapEditor.field_e;
          var13 = var11_int * var11_int + var12 * var12 >> 2;
          if (var13 == 0) {
            return;
          }
          var14 = (int)(Math.sqrt((double)((float)var13 / 4.0f)) * 4.0);
          if (param7 < 77) {
            return;
          }
          for (var15 = MissionTextPrompt.field_g; var15 < BufferedRandomAccessFile.field_p; var15 += 4) {
            var16 = var15 - PositionalAmbientSoundLoop.field_n;
            var17 = -MissionMapEditor.field_e + var15;
            var18 = var12 * var16;
            var19 = var16 * var11_int;
            for (var20 = PlanetsideMissionScript.field_m; DefaultTextWidgetRenderer.field_r > var20; var20 += 4) {
              var21 = -PendingBinarySubmission.field_q + var20;
              var22 = var20 - EntityTypeAndRenderSupport.field_f;
              var23 = var18 + var11_int * var21 >> 2;
              if ((param0 != 0 ||
                !(CipherPacketBuffer.field_s * var16 + var21 * StartupProgressAndMeshMaterials.field_h < 0)) && (param6 != 0 ||
                !(var17 * DebouncedFieldValidator.field_d + var22 * PendingHighscoreLookup.field_n >= 0))) {
                if (param0 != 2 &&
                  var23 < 0) {
                  var24 = (int)Math.sqrt((double)(var21 * var21 + var16 * var16));
                  if (var24 <= param10) {
                    var25 = var20 >> 2;
                    var26 = var15 >> 2;
                    var27 = -(param3[-(param9 * var24 / param10) + param9] & 255) + 256;
                    var28 = var25 + var26 * SoftwareRasterizer.field_e;
                    var29 = SoftwareRasterizer.field_i[var28];
                    SoftwareRasterizer.field_i[var28] = AccountValidationError.bitwiseOr(PcmOutputWorker.bitwiseAnd(16711680, var27 * PcmOutputWorker.bitwiseAnd(var29, 65280)) >> 8, PcmOutputWorker.bitwiseAnd(16711935, var27 * PcmOutputWorker.bitwiseAnd(16711935, var29) >> 8));
                  }
                } else if (param6 != 2 &&
                  var13 < var23) {
                  var24 = (int)Math.sqrt((double)(var22 * var22 + var17 * var17));
                  if (param4 >= var24) {
                    var25 = var20 >> 2;
                    var26 = var15 >> 2;
                    var27 = -(param3[-(var24 * param9 / param4) + param9] & 255) + 256;
                    var28 = var25 + var26 * SoftwareRasterizer.field_e;
                    var29 = SoftwareRasterizer.field_i[var28];
                    SoftwareRasterizer.field_i[var28] = AccountValidationError.bitwiseOr(PcmOutputWorker.bitwiseAnd(var27 * PcmOutputWorker.bitwiseAnd(var29, 65280) >> 8, 65280), PcmOutputWorker.bitwiseAnd(PcmOutputWorker.bitwiseAnd(var29, 16711935) * var27 >> 8, 16711935));
                  }
                } else {
                  var24 = var21 * var12 - var19 >> 2;
                  if (var24 < 0) {
                    var24 = -var24;
                  }
                  var25 = (param10 * (var13 - var23) + var23 * param4) / var13;
                  if (var25 * var14 >> 2 > var24) {
                    var26 = var20 >> 2;
                    var27 = var15 >> 2;
                    var28 = -(param3[param9 - (var24 << 2) * param9 / var25 / var14] & 255) + 256;
                    var29 = var26 + SoftwareRasterizer.field_e * var27;
                    var30 = SoftwareRasterizer.field_i[var29];
                    SoftwareRasterizer.field_i[var29] = AccountValidationError.bitwiseOr(PcmOutputWorker.bitwiseAnd(var28 * PcmOutputWorker.bitwiseAnd(65280, var30) >> 8, 65280), PcmOutputWorker.bitwiseAnd(var28 * PcmOutputWorker.bitwiseAnd(var30, 16711935) >> 8, 16711935));
                  }
                }
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var11 = decompiledCaughtException;
          stackIn_39_0 = var11;
          stackIn_39_1 = new StringBuilder().append("km.BA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_39_0), ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(')').toString());
        }
    }

    private PasswordTextWidgetRenderer(BitmapFont param0, int param1) {
        super(param0, param1);
    }

    static {
    }
}
