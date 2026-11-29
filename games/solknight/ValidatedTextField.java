/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidatedTextField extends EditableTextField implements FieldValidatorProvider {
    private FieldValidator field_Y;
    static int[] field_ab;
    static Archive field_cb;
    private int field_Z;
    static LoginCredentialType field_L;
    static String field_X;
    static String[] field_W;
    static String field_bb;

    final void setFieldValidator(FieldValidator param0, boolean param1) {
        try {
          if (param1) {
            this.notifyTextChanged(68);
          }
          this.field_Y = param0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "qb.QA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static FinalScoreAndPlayfieldState registerSoundEffectPlayback(boolean param0, RawPcmStream param1) {
        FinalScoreAndPlayfieldState var2 = null;
        RuntimeException var2_ref = null;
        FinalScoreAndPlayfieldState stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            field_ab = (int[]) null;
          }
          var2 = new FinalScoreAndPlayfieldState(param1, param1);
          RegistrationTextAndFrameState.field_j.addFirst(var2, -7044);
          HighscoreMenuResources.field_f.addChildStream(param1);
          stackIn_3_0 = var2;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("qb.PA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final void notifyTextChanged(int param0) {
        super.notifyTextChanged(-115);
        if (null != this.field_Y) {
          this.field_Y.recordInputChange((byte) -127);
        }
        int var2 = 82 % ((param0 + 67) / 44);
    }

    final String getTooltipText(byte param0) {
        if (!this.field_v) {
          return null;
        }
        if (null != this.field_z) {
          if (param0 <= 14) {
            this.getFieldValidator(-32);
          }
          MainMenuSpriteAndAccountReset.setMenuTextOffsets(BufferedSocket.field_m, PacketBuffer.field_j + this.field_t - this.field_Z, (byte) -41);
          return this.field_z;
        }
        return null;
    }

    ValidatedTextField(String param0, WidgetEventListener param1, int param2) {
        super(param0, param1, param2);
    }

    final void updatePointer(int param0, int param1, int param2, UiWidget param3) {
        try {
          super.updatePointer(param0, param1, param2, param3);
          this.field_Z = -this.field_m + PacketBuffer.field_j - param0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "qb.JA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    public final FieldValidator getFieldValidator(int param0) {
        if (param0 <= 22) {
          return (FieldValidator) null;
        }
        return this.field_Y;
    }

    final static void fillHalfBlendedTriangleRows(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int[] param7, int param8) {
        RuntimeException stackIn_94_0 = null;
        StringBuilder stackIn_94_1 = null;
        String stackIn_95_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var9_int = 0;
        RuntimeException var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var15Lifetime1;
        int var16Lifetime1;
        int var17Lifetime1;
        int var16Lifetime2;
        int var16Lifetime3;
        int var17Lifetime2;
        var19 = SolKnight.field_L ? 1 : 0;
        try {
          if (0 <= param1 &&
            RasterProjectionTables.field_a > param0) {
            if (param5 < 0 &&
              0 > param2 &&
              param4 < 0) {
              return;
            }
            if (RasterProjectionTables.field_i <= param5 &&
              param2 >= RasterProjectionTables.field_i &&
              RasterProjectionTables.field_i <= param4) {
              return;
            }
            var14 = param1 - param0;
            if (param0 != param8) {
              var10 = param5 << 16;
              var9_int = param5 << 16;
              var15 = -param0 + param8;
              var12 = (param4 - param5 << 16) / var14;
              var11 = (-param5 + param2 << 16) / var15;
              if (var12 > var11) {
                var13 = 0;
              } else {
                var13 = 1;
                var16 = var11;
                var11 = var12;
                var12 = var16;
              }
              if (0 <= param0) {
                var16Lifetime2 = RasterProjectionTables.field_d[param0];
                while (param8 > param0) {
                  var17 = var9_int >> 16;
                  if (var17 < RasterProjectionTables.field_i) {
                    var18 = -(var9_int >> 16) + (var10 >> 16);
                    if (0 == var18) {
                      if (var17 >= 0 &&
                        var17 < RasterProjectionTables.field_i) {
                        ArchiveSource.blendHalfRgbSpan(0, var16Lifetime2 + var17, var18, param3, param7);
                      }
                    } else {
                      if (var18 + var17 >= RasterProjectionTables.field_i) {
                        var18 = RasterProjectionTables.field_i + (-var17 - 1);
                      }
                      if (var17 >= 0) {
                        ArchiveSource.blendHalfRgbSpan(0, var17 + var16Lifetime2, var18, param3, param7);
                      } else {
                        ArchiveSource.blendHalfRgbSpan(0, var16Lifetime2, var17 + var18, param3, param7);
                      }
                    }
                  }
                  param0++;
                  if (param0 >= RasterProjectionTables.field_a) {
                    return;
                  }
                  var9_int = var9_int + var11;
                  var16Lifetime2 = var16Lifetime2 + SoftwareRasterizer.field_a;
                  var10 = var10 + var12;
                }
              } else if (param8 >= 0) {
                param0 = -param0;
                var9_int = var9_int + param0 * var11;
                var10 = var10 + var12 * param0;
                param0 = 0;
                var16Lifetime2 = RasterProjectionTables.field_d[param0];
                while (param8 > param0) {
                  var17 = var9_int >> 16;
                  if (var17 < RasterProjectionTables.field_i) {
                    var18 = -(var9_int >> 16) + (var10 >> 16);
                    if (0 == var18) {
                      if (var17 >= 0 &&
                        var17 < RasterProjectionTables.field_i) {
                        ArchiveSource.blendHalfRgbSpan(0, var16Lifetime2 + var17, var18, param3, param7);
                      }
                    } else {
                      if (var18 + var17 >= RasterProjectionTables.field_i) {
                        var18 = RasterProjectionTables.field_i + (-var17 - 1);
                      }
                      if (var17 >= 0) {
                        ArchiveSource.blendHalfRgbSpan(0, var17 + var16Lifetime2, var18, param3, param7);
                      } else {
                        ArchiveSource.blendHalfRgbSpan(0, var16Lifetime2, var17 + var18, param3, param7);
                      }
                    }
                  }
                  param0++;
                  if (param0 >= RasterProjectionTables.field_a) {
                    return;
                  }
                  var9_int = var9_int + var11;
                  var16Lifetime2 = var16Lifetime2 + SoftwareRasterizer.field_a;
                  var10 = var10 + var12;
                }
              } else {
                param0 = -param0 + param8;
                var10 = var10 + param0 * var12;
                var9_int = var9_int + param0 * var11;
                param0 = param8;
              }
              var16Lifetime3 = param1 - param8;
              if (var16Lifetime3 == 0) {
                var11 = 0;
                var12 = 0;
              } else {
                if (var13 != 0) {
                  var10 = param2 << 16;
                } else {
                  var9_int = param2 << 16;
                }
                var17Lifetime2 = param4 << 16;
                var11 = (-var9_int + var17Lifetime2) / var16Lifetime3;
                var12 = (-var10 + var17Lifetime2) / var16Lifetime3;
              }
            } else {
              if (param1 != param0) {
                var15 = -param8 + param1;
                if (param2 > param5) {
                  var9_int = param5 << 16;
                  var12 = (-param2 + param4 << 16) / var15;
                  var10 = param2 << 16;
                  var11 = (-param5 + param4 << 16) / var14;
                } else {
                  var9_int = param2 << 16;
                  var11 = (-param2 + param4 << 16) / var15;
                  var12 = (-param5 + param4 << 16) / var14;
                  var10 = param5 << 16;
                }
              } else {
                var11 = 0;
                var10 = param2 << 16;
                var9_int = param5 << 16;
                var12 = 0;
              }
              if (param0 < 0) {
                param0 = Math.min(-param0, param8 - param0);
                var9_int = var9_int + var11 * param0;
                var10 = var10 + var12 * param0;
                param0 = 0;
              }
              var13 = 0;
            }
            if (param6 < 31) {
              return;
            }
            if (param0 < 0) {
              param0 = -param0;
              var9_int = var9_int + var11 * param0;
              var10 = var10 + var12 * param0;
              param0 = 0;
            }
            var15Lifetime1 = RasterProjectionTables.field_d[param0];
            while (param1 > param0) {
              var16Lifetime1 = var9_int >> 16;
              if (var16Lifetime1 < RasterProjectionTables.field_i) {
                var17Lifetime1 = (var10 >> 16) - (var9_int >> 16);
                if (var17Lifetime1 != 0) {
                  if (var17Lifetime1 + var16Lifetime1 >= RasterProjectionTables.field_i) {
                    var17Lifetime1 = -1 + RasterProjectionTables.field_i - var16Lifetime1;
                  }
                  if (0 <= var16Lifetime1) {
                    ArchiveSource.blendHalfRgbSpan(0, var16Lifetime1 + var15Lifetime1, var17Lifetime1, param3, param7);
                  } else {
                    ArchiveSource.blendHalfRgbSpan(0, var15Lifetime1, var17Lifetime1 + var16Lifetime1, param3, param7);
                  }
                } else {
                  if (0 <= var16Lifetime1 &&
                    RasterProjectionTables.field_i > var16Lifetime1) {
                    ArchiveSource.blendHalfRgbSpan(0, var16Lifetime1 + var15Lifetime1, var17Lifetime1, param3, param7);
                  }
                }
              }
              param0++;
              if (param0 >= RasterProjectionTables.field_a) {
                return;
              }
              var10 = var10 + var12;
              var9_int = var9_int + var11;
              var15Lifetime1 = var15Lifetime1 + SoftwareRasterizer.field_a;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_94_0 = var9;
          stackIn_94_1 = new StringBuilder().append("qb.EB(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_95_2 = "null";
          } else {
            stackIn_95_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_94_0), ((StringBuilder) (Object) stackIn_94_1).append(stackIn_95_2).append(',').append(param8).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_cb = null;
        int var1 = 113 / ((-12 - param0) / 49);
        field_L = null;
        field_X = null;
        field_ab = null;
        field_bb = null;
        field_W = null;
    }

    static {
        field_ab = new int[8192];
        field_L = new LoginCredentialType(2);
        field_X = "COMBO<br>BONUS";
        field_bb = "Loading fonts";
        field_W = new String[]{"Loading text", "Lade Text", "Chargement du texte", "Carregando textos", "Tekst laden", "Cargando texto"};
    }
}
