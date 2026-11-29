/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class BitmapFont extends DualLinkNode {
    private byte[] field_H;
    private static StringBuilder field_w;
    private int[] field_v;
    private int[] field_u;
    private int[] field_F;
    private static int field_B;
    private static int field_n;
    int field_x;
    private int[] field_D;
    private int[] field_J;
    private static int field_C;
    private static int field_t;
    private static int field_L;
    private static int field_s;
    private int[] field_y;
    int field_r;
    int field_p;
    private IndexedSpriteState[] field_M;
    private static int field_I;
    private static int field_z;
    private static int field_o;
    private static String[] field_K;
    private static int field_G;
    int field_q;

    final void drawCentredAlpha(String param0, int param1, int param2, int param3, int param4, int param5) {
        if (param0 == null) {
          return;
        }
        this.setColoursAlpha(param3, param4, param5);
        this.drawTextRun(param0, param1 - this.stringWidth(param0) / 2, param2);
    }

    final int wrapText(String param0, int[] param1, String[] param2) {
        int var13 = 0;
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        int stackIn_69_0 = 0;
        int[] stackIn_69_1 = null;
        int stackIn_70_2 = 0;
        Throwable decompiledCaughtException = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var14 = 0;
        String var15 = null;
        int var16_int = 0;
        Exception var16 = null;
        Object var17 = null;
        CharSequence var18 = null;
        var17 = null;
        if (param0 == null) {
          return 0;
        }
        EmailFormatValidator.resizeBuilderWithPadding(0, ' ', field_w, 31917);
        var4 = 0;
        var5 = 0;
        var6 = -1;
        var7 = 0;
        var8 = 0;
        var9 = -1;
        var10 = 0;
        var11 = 0;
        var12 = param0.length();
        for (var13 = 0; var13 < var12; var13++) {
          var14 = param0.charAt(var13);
          if (var14 != 60) {
            if (var14 == 62 &&
              var9 != -1) {
              var15 = param0.substring(var9 + 1, var13).toLowerCase();
              var9 = -1;
              discarded$0 = field_w.append('<');
              discarded$1 = field_w.append(var15);
              discarded$2 = field_w.append('>');
              if (!var15.equals("br")) {
                if (!var15.equals("lt")) {
                  if (!var15.equals("gt")) {
                    if (!var15.equals("nbsp")) {
                      if (!var15.equals("shy")) {
                        if (!var15.equals("times")) {
                          if (!var15.equals("euro")) {
                            if (!var15.equals("copy")) {
                              if (!var15.equals("reg")) {
                                if (var15.startsWith("img=")) {
                                  try {
                                    var18 = (CharSequence) ((Object) var15.substring(4));
                                    var16_int = AccountFeedbackMessages.parseSignedDecimalInt(var18, 10);
                                    var4 = var4 + this.field_M[var16_int].field_k;
                                    var10 = 0;
                                  } catch (java.lang.Exception decompiledCaughtParameter0) {
                                    decompiledCaughtException = decompiledCaughtParameter0;
                                    var16 = (Exception) (Object) decompiledCaughtException;
                                  }
                                }
                              } else {
                                var4 = var4 + this.charWidth('®');
                                if (this.field_H != null &&
                                  var10 != 0) {
                                  var4 = var4 + this.field_H[(var10 << 8) + 174];
                                }
                                var10 = 174;
                              }
                            } else {
                              var4 = var4 + this.charWidth('©');
                              if (this.field_H != null &&
                                var10 != 0) {
                                var4 = var4 + this.field_H[(var10 << 8) + 169];
                              }
                              var10 = 169;
                            }
                          } else {
                            var4 = var4 + this.charWidth('€');
                            if (this.field_H != null &&
                              var10 != 0) {
                              var4 = var4 + this.field_H[(var10 << 8) + 128];
                            }
                            var10 = 8364;
                          }
                        } else {
                          var4 = var4 + this.charWidth('×');
                          if (this.field_H != null &&
                            var10 != 0) {
                            var4 = var4 + this.field_H[(var10 << 8) + 215];
                          }
                          var10 = 215;
                        }
                      } else {
                        var4 = var4 + this.charWidth('­');
                        if (this.field_H != null &&
                          var10 != 0) {
                          var4 = var4 + this.field_H[(var10 << 8) + 173];
                        }
                        var10 = 173;
                      }
                    } else {
                      var4 = var4 + this.charWidth(' ');
                      if (this.field_H != null &&
                        var10 != 0) {
                        var4 = var4 + this.field_H[(var10 << 8) + 160];
                      }
                      var10 = 160;
                    }
                  } else {
                    var4 = var4 + this.charWidth('>');
                    if (this.field_H != null &&
                      var10 != 0) {
                      var4 = var4 + this.field_H[(var10 << 8) + 62];
                    }
                    var10 = 62;
                  }
                } else {
                  var4 = var4 + this.charWidth('<');
                  if (this.field_H != null &&
                    var10 != 0) {
                    var4 = var4 + this.field_H[(var10 << 8) + 60];
                  }
                  var10 = 60;
                }
              } else {
                param2[var11] = field_w.toString().substring(var5, field_w.length());
                var11++;
                var5 = field_w.length();
                var4 = 0;
                var6 = -1;
                var10 = 0;
              }
              var14 = 0;
            }
            if (var9 == -1) {
              if (var14 != 0) {
                discarded$3 = field_w.append((char) var14);
                var14 = (char)(LoginIdentifier.encodeCp1252Character(-127, (char) var14) & 255);
                var4 = var4 + this.field_v[var14];
                if (this.field_H != null &&
                  var10 != 0) {
                  var4 = var4 + this.field_H[(var10 << 8) + var14];
                }
                var10 = var14;
              }
              if (var14 == 32) {
                var6 = field_w.length();
                var7 = var4;
                var8 = 1;
              }
              if (param1 != null) {
                stackIn_69_0 = var4;
                stackIn_69_1 = (int[]) (param1);
                if (var11 >= param1.length) {
                  stackIn_70_2 = param1.length - 1;
                } else {
                  stackIn_70_2 = var11;
                }
                if (stackIn_69_0 > stackIn_69_1[stackIn_70_2] &&
                  var6 >= 0) {
                  param2[var11] = field_w.toString().substring(var5, var6 - var8);
                  var11++;
                  var5 = var6;
                  var6 = -1;
                  var4 = var4 - var7;
                  var10 = 0;
                }
              }
              if (var14 == 45) {
                var6 = field_w.length();
                var7 = var4;
                var8 = 0;
              }
            }
          } else {
            var9 = var13;
          }
        }
        if (field_w.length() > var5) {
          param2[var11] = field_w.toString().substring(var5, field_w.length());
          var11++;
        }
        return var11;
    }

    final void drawRightAligned(String param0, int param1, int param2, int param3, int param4) {
        if (param0 == null) {
          return;
        }
        this.setColours(param3, param4);
        this.drawTextRun(param0, param1 - this.stringWidth(param0), param2);
    }

    private final void drawTextRun(String param0, int param1, int param2) {
        int var7 = 0;
        int stackIn_27_0 = 0;
        Throwable decompiledCaughtException = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var8 = 0;
        String var9_ref_String = null;
        int var9 = 0;
        int var10 = 0;
        Exception var10_ref_Exception = null;
        IndexedSpriteState var11_ref_ne = null;
        int var11 = 0;
        int var12 = 0;
        CharSequence var13 = null;
        param2 = param2 - this.field_x;
        var4 = -1;
        var5 = 0;
        var6 = param0.length();
        for (var7 = 0; var7 < var6; var7++) {
          boolean decompiledFrameRemainder0 = true;
          var8 = param0.charAt(var7);
          if (var8 != 60) {
            if (var8 == 62 &&
              var4 != -1) {
              var9_ref_String = param0.substring(var4 + 1, var7).toLowerCase();
              var4 = -1;
              if (!var9_ref_String.equals("lt")) {
                if (!var9_ref_String.equals("gt")) {
                  if (!var9_ref_String.equals("nbsp")) {
                    if (!var9_ref_String.equals("shy")) {
                      if (!var9_ref_String.equals("times")) {
                        if (!var9_ref_String.equals("euro")) {
                          if (!var9_ref_String.equals("copy")) {
                            if (!var9_ref_String.equals("reg")) {
                              if (!var9_ref_String.startsWith("img=")) {
                                this.applyTag(var9_ref_String);
                              } else {
                                try {
                                  var13 = (CharSequence) ((Object) var9_ref_String.substring(4));
                                  var10 = AccountFeedbackMessages.parseSignedDecimalInt(var13, 10);
                                  var11_ref_ne = this.field_M[var10];
                                  if (this.field_u == null) {
                                    stackIn_27_0 = var11_ref_ne.field_e;
                                  } else {
                                    stackIn_27_0 = this.field_u[var10];
                                  }
                                  var12 = stackIn_27_0;
                                  if (field_z != 256) {
                                    var11_ref_ne.drawAlpha(param1, param2 + this.field_x - var12, field_z);
                                  } else {
                                    var11_ref_ne.draw(param1, param2 + this.field_x - var12);
                                  }
                                  param1 = param1 + var11_ref_ne.field_k;
                                  var5 = 0;
                                } catch (java.lang.Exception decompiledCaughtParameter0) {
                                  decompiledCaughtException = decompiledCaughtParameter0;
                                  var10_ref_Exception = (Exception) (Object) decompiledCaughtException;
                                }
                              }
                              decompiledFrameRemainder0 = false;
                            }
                            else {
                              var8 = 174;
                            }
                          } else {
                            var8 = 169;
                          }
                        } else {
                          var8 = 8364;
                        }
                      } else {
                        var8 = 215;
                      }
                    } else {
                      var8 = 173;
                    }
                  } else {
                    var8 = 160;
                  }
                } else {
                  var8 = 62;
                }
              } else {
                var8 = 60;
              }
            }
            if ((decompiledFrameRemainder0) &&
              (var4 == -1)) {
              var8 = (char)(LoginIdentifier.encodeCp1252Character(-128, (char) var8) & 255);
              if (this.field_H != null &&
                var5 != 0) {
                param1 = param1 + this.field_H[(var5 << 8) + var8];
              }
              var9 = this.field_F[var8];
              var10 = this.field_D[var8];
              var11 = param1;
              if (var8 == 32) {
                if (field_s > 0) {
                  field_n = field_n + field_s;
                  param1 = param1 + (field_n >> 8);
                  field_n = field_n & 255;
                }
              } else {
                if (field_z != 256) {
                  if (field_I != -1) {
                    this.drawGlyphAlpha(var8, param1 + this.field_J[var8] + 1, param2 + this.field_y[var8] + 1, var9, var10, field_I, field_z, true);
                  }
                  this.drawGlyphAlpha(var8, param1 + this.field_J[var8], param2 + this.field_y[var8], var9, var10, field_G, field_z, false);
                } else {
                  if (field_I != -1) {
                    this.drawGlyph(var8, param1 + this.field_J[var8] + 1, param2 + this.field_y[var8] + 1, var9, var10, field_I, true);
                  }
                  this.drawGlyph(var8, param1 + this.field_J[var8], param2 + this.field_y[var8], var9, var10, field_G, false);
                }
              }
              param1 = param1 + this.field_v[var8];
              if (field_B != -1) {
                SoftwareRasterizer.drawHorizontalLine(var11, param2 + (int)((double)this.field_x * 0.7), param1 - var11, field_B);
              }
              if (field_C != -1) {
                SoftwareRasterizer.drawHorizontalLine(var11, param2 + this.field_x + 1, param1 - var11, field_C);
              }
              var5 = var8;
            }
          } else {
            var4 = var7;
          }
        }
    }

    final int charWidth(char param0) {
        return this.field_v[LoginIdentifier.encodeCp1252Character(-127, param0) & 255];
    }

    final int lineCount(String param0, int param1) {
        return this.wrapText(param0, new int[]{param1}, field_K);
    }

    private final void setColours(int param0, int param1) {
        field_B = -1;
        field_C = -1;
        field_t = param1;
        field_I = param1;
        field_L = param0;
        field_G = param0;
        field_o = 256;
        field_z = 256;
        field_s = 0;
        field_n = 0;
    }

    final void drawString(String param0, int param1, int param2, int param3, int param4) {
        if (param0 == null) {
          return;
        }
        this.setColours(param3, param4);
        this.drawTextRun(param0, param1, param2);
    }

    final int drawParagraphAlpha(String param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10) {
        int[] var12;
        int var13;
        int var14;
        int var15;
        int var15Lifetime1;
        if (param0 == null) {
          return 0;
        }
        this.setColoursAlpha(param5, param6, param7);
        if (param10 == 0) {
          param10 = this.field_x;
        }
        var12 = new int[]{param3};
        if (param4 < this.field_p + this.field_q + param10 &&
          param4 < param10 + param10) {
          var12 = null;
        }
        var13 = this.wrapText(param0, var12, field_K);
        if (param9 == 3 &&
          var13 == 1) {
          param9 = 1;
        }
        if (param9 != 0) {
          if (param9 != 1) {
            if (param9 != 2) {
              var15 = (param4 - this.field_p - this.field_q - (var13 - 1) * param10) / (var13 + 1);
              if (var15 < 0) {
                var15 = 0;
              }
              var14 = param2 + this.field_p + var15;
              param10 = param10 + var15;
            } else {
              var14 = param2 + param4 - this.field_q - (var13 - 1) * param10;
            }
          } else {
            var14 = param2 + this.field_p + (param4 - this.field_p - this.field_q - (var13 - 1) * param10) / 2;
          }
        } else {
          var14 = param2 + this.field_p;
        }
        for (var15Lifetime1 = 0; var15Lifetime1 < var13; var15Lifetime1++) {
          if (param8 != 0) {
            if (param8 != 1) {
              if (param8 != 2) {
                if (var15Lifetime1 != var13 - 1) {
                  this.computeJustifySpacing(field_K[var15Lifetime1], param3);
                  this.drawTextRun(field_K[var15Lifetime1], param1, var14);
                  field_s = 0;
                } else {
                  this.drawTextRun(field_K[var15Lifetime1], param1, var14);
                }
                var14 = var14 + param10;
              } else {
                this.drawTextRun(field_K[var15Lifetime1], param1 + param3 - this.stringWidth(field_K[var15Lifetime1]), var14);
                var14 = var14 + param10;
              }
            } else {
              this.drawTextRun(field_K[var15Lifetime1], param1 + (param3 - this.stringWidth(field_K[var15Lifetime1])) / 2, var14);
              var14 = var14 + param10;
            }
          } else {
            this.drawTextRun(field_K[var15Lifetime1], param1, var14);
            var14 = var14 + param10;
          }
        }
        return var13;
    }

    private final void decodeMetrics(byte[] param0) {
        int var3_int = 0;
        int incrementValue$6 = 0;
        int incrementValue$5 = 0;
        int incrementValue$4 = 0;
        int var6_int = 0;
        byte[] array$2 = null;
        int incrementValue$3 = 0;
        byte[] array$0 = null;
        int var9 = 0;
        int incrementValue$1 = 0;
        int var2;
        int[] var3;
        int[] var4;
        int var5_int;
        byte[][] var5;
        byte[][] var6;
        int var7;
        int var8;
        int[] var10;
        byte[][] var11;
        byte[][] var12;
        int[] var13;
        int[] var14;
        byte[][] var15;
        byte[][] var16;
        int[] var17;
        int var5_intLifetime1;
        int var8Lifetime1;
        int var8Lifetime2;
        int var7Lifetime1;
        int var7Lifetime2;
        this.field_v = new int[256];
        if (param0.length == 257) {
          for (var2 = 0; var2 < this.field_v.length; var2++) {
            this.field_v[var2] = param0[var2] & 255;
          }
          this.field_x = param0[256] & 255;
        } else {
          var2 = 0;
          for (var3_int = 0; var3_int < 256; var3_int++) {
            incrementValue$6 = var2;
            var2++;
            this.field_v[var3_int] = param0[incrementValue$6] & 255;
          }
          var14 = new int[256];
          var10 = var14;
          var3 = var10;
          var17 = new int[256];
          var13 = var17;
          var4 = var13;
          for (var5_int = 0; var5_int < 256; var5_int++) {
            incrementValue$5 = var2;
            var2++;
            var3[var5_int] = param0[incrementValue$5] & 255;
          }
          for (var5_intLifetime1 = 0; var5_intLifetime1 < 256; var5_intLifetime1++) {
            incrementValue$4 = var2;
            var2++;
            var4[var5_intLifetime1] = param0[incrementValue$4] & 255;
          }
          var15 = new byte[256][];
          var11 = var15;
          var5 = var11;
          for (var6_int = 0; var6_int < 256; var6_int++) {
            array$2 = new byte[var14[var6_int]];
            var5[var6_int] = array$2;
            var7 = 0;
            for (var8 = 0; var8 < var15[var6_int].length; var8++) {
              incrementValue$3 = var2;
              var2++;
              var7 = (byte)(var7 + param0[incrementValue$3]);
              var15[var6_int][var8] = (byte)var7;
            }
          }
          var16 = new byte[256][];
          var12 = var16;
          var6 = var12;
          for (var7Lifetime1 = 0; var7Lifetime1 < 256; var7Lifetime1++) {
            array$0 = new byte[var14[var7Lifetime1]];
            var6[var7Lifetime1] = array$0;
            var8Lifetime1 = 0;
            for (var9 = 0; var9 < var16[var7Lifetime1].length; var9++) {
              incrementValue$1 = var2;
              var2++;
              var8Lifetime1 = (byte)(var8Lifetime1 + param0[incrementValue$1]);
              var16[var7Lifetime1][var9] = (byte)var8Lifetime1;
            }
          }
          this.field_H = new byte[65536];
          for (var7Lifetime2 = 0; var7Lifetime2 < 256; var7Lifetime2++) {
            if (var7Lifetime2 != 32 &&
              var7Lifetime2 != 160) {
              for (var8Lifetime2 = 0; var8Lifetime2 < 256; var8Lifetime2++) {
                if (var8Lifetime2 != 32 &&
                  var8Lifetime2 != 160) {
                  this.field_H[(var7Lifetime2 << 8) + var8Lifetime2] = (byte)BitmapFont.computeKerning(var15, var16, var17, this.field_v, var14, var7Lifetime2, var8Lifetime2);
                }
              }
            }
          }
          this.field_x = var17[32] + var14[32];
        }
    }

    private final void setColoursAlpha(int param0, int param1, int param2) {
        field_B = -1;
        field_C = -1;
        field_t = param1;
        field_I = param1;
        field_L = param0;
        field_G = param0;
        field_o = param2;
        field_z = param2;
        field_s = 0;
        field_n = 0;
    }

    private final void applyTag(String param0) {
        Throwable decompiledCaughtException = null;
        Exception var2 = null;
        CharSequence var3 = null;
        CharSequence var4 = null;
        CharSequence var5 = null;
        CharSequence var6 = null;
        CharSequence var7 = null;
        try {
          if (!param0.startsWith("col=")) {
            if (!param0.equals("/col")) {
              if (!param0.startsWith("trans=")) {
                if (!param0.equals("/trans")) {
                  if (!param0.startsWith("str=")) {
                    if (!param0.equals("str")) {
                      if (!param0.equals("/str")) {
                        if (!param0.startsWith("u=")) {
                          if (!param0.equals("u")) {
                            if (!param0.equals("/u")) {
                              if (!param0.startsWith("shad=")) {
                                if (!param0.equals("shad")) {
                                  if (!param0.equals("/shad")) {
                                    if (param0.equals("br")) {
                                      this.setColoursAlpha(field_L, field_t, field_o);
                                    }
                                  } else {
                                    field_I = field_t;
                                  }
                                } else {
                                  field_I = 0;
                                }
                              } else {
                                var7 = (CharSequence) ((Object) param0.substring(5));
                                field_I = RankedRowsAndReconnectState.parseSignedIntInRadix(16, var7, 18097);
                              }
                            } else {
                              field_C = -1;
                            }
                          } else {
                            field_C = 0;
                          }
                        } else {
                          var6 = (CharSequence) ((Object) param0.substring(2));
                          field_C = RankedRowsAndReconnectState.parseSignedIntInRadix(16, var6, 18097);
                        }
                      } else {
                        field_B = -1;
                      }
                    } else {
                      field_B = 8388608;
                    }
                  } else {
                    var5 = (CharSequence) ((Object) param0.substring(4));
                    field_B = RankedRowsAndReconnectState.parseSignedIntInRadix(16, var5, 18097);
                  }
                } else {
                  field_z = field_o;
                }
              } else {
                var4 = (CharSequence) ((Object) param0.substring(6));
                field_z = AccountFeedbackMessages.parseSignedDecimalInt(var4, 10);
              }
            } else {
              field_G = field_L;
            }
          } else {
            var3 = (CharSequence) ((Object) param0.substring(4));
            field_G = RankedRowsAndReconnectState.parseSignedIntInRadix(16, var3, 18097);
          }
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = (Exception) (Object) decompiledCaughtException;
        }
    }

    private final static int computeKerning(byte[][] param0, byte[][] param1, int[] param2, int[] param3, int[] param4, int param5, int param6) {
        int var18 = 0;
        int incrementValue$6 = 0;
        int incrementValue$7 = 0;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        byte[] var14;
        byte[] var15;
        int var16;
        int var17;
        int var19;
        var7 = param2[param5];
        var8 = var7 + param4[param5];
        var9 = param2[param6];
        var10 = var9 + param4[param6];
        var11 = var7;
        if (var9 > var7) {
          var11 = var9;
        }
        var12 = var8;
        if (var10 < var8) {
          var12 = var10;
        }
        var13 = param3[param5];
        if (param3[param6] < var13) {
          var13 = param3[param6];
        }
        var14 = param1[param5];
        var15 = param0[param6];
        var16 = var11 - var7;
        var17 = var11 - var9;
        for (var18 = var11; var18 < var12; var18++) {
          incrementValue$6 = var16;
          var16++;
          incrementValue$7 = var17;
          var17++;
          var19 = var14[incrementValue$6] + var15[incrementValue$7];
          if (var19 < var13) {
            var13 = var19;
          }
        }
        return -var13;
    }

    final int drawParagraph(String param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        return this.drawParagraphAlpha(param0, param1, param2, param3, param4, param5, param6, 256, param7, param8, param9);
    }

    abstract void drawGlyph(int param0, int param1, int param2, int param3, int param4, int param5, boolean param6);

    final int stringWidth(String param0) {
        int var6 = 0;
        Throwable decompiledCaughtException = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var7 = 0;
        String var8 = null;
        int var9_int = 0;
        Exception var9 = null;
        CharSequence var10 = null;
        if (param0 == null) {
          return 0;
        }
        var2 = -1;
        var3 = 0;
        var4 = 0;
        var5 = param0.length();
        for (var6 = 0; var6 < var5; var6++) {
          boolean decompiledFrameRemainder0 = true;
          var7 = param0.charAt(var6);
          if (var7 != 60) {
            if (var7 == 62 &&
              var2 != -1) {
              var8 = param0.substring(var2 + 1, var6).toLowerCase();
              var2 = -1;
              if (!var8.equals("lt")) {
                if (!var8.equals("gt")) {
                  if (!var8.equals("nbsp")) {
                    if (!var8.equals("shy")) {
                      if (!var8.equals("times")) {
                        if (!var8.equals("euro")) {
                          if (!var8.equals("copy")) {
                            if (!var8.equals("reg")) {
                              if (!(!var8.startsWith("img="))) {
                                try {
                                  var10 = (CharSequence) ((Object) var8.substring(4));
                                  var9_int = AccountFeedbackMessages.parseSignedDecimalInt(var10, 10);
                                  var4 = var4 + this.field_M[var9_int].field_k;
                                  var3 = 0;
                                } catch (java.lang.Exception decompiledCaughtParameter0) {
                                  decompiledCaughtException = decompiledCaughtParameter0;
                                  var9 = (Exception) (Object) decompiledCaughtException;
                                }
                              }
                              decompiledFrameRemainder0 = false;
                            }
                            else {
                              var7 = 174;
                            }
                          } else {
                            var7 = 169;
                          }
                        } else {
                          var7 = 8364;
                        }
                      } else {
                        var7 = 215;
                      }
                    } else {
                      var7 = 173;
                    }
                  } else {
                    var7 = 160;
                  }
                } else {
                  var7 = 62;
                }
              } else {
                var7 = 60;
              }
            }
            if ((decompiledFrameRemainder0) &&
              (var2 == -1)) {
              var7 = (char)(LoginIdentifier.encodeCp1252Character(-128, (char) var7) & 255);
              var4 = var4 + this.field_v[var7];
              if (this.field_H != null &&
                var3 != 0) {
                var4 = var4 + this.field_H[(var3 << 8) + var7];
              }
              var3 = var7;
            }
          } else {
            var2 = var6;
          }
        }
        return var4;
    }

    public static void clearStaticReferences() {
        field_w = null;
        field_K = null;
    }

    final int textHeight(String param0, int param1, int param2) {
        if (param2 == 0) {
          param2 = this.field_x;
        }
        int var4 = this.wrapText(param0, new int[]{param1}, field_K);
        int var5 = (var4 - 1) * param2;
        return this.field_p + var5 + this.field_q;
    }

    final int maxLineWidth(String param0, int param1) {
        int var5 = 0;
        int var3;
        int var4;
        int var6;
        var3 = this.wrapText(param0, new int[]{param1}, field_K);
        var4 = 0;
        for (var5 = 0; var5 < var3; var5++) {
          var6 = this.stringWidth(field_K[var5]);
          if (var6 > var4) {
            var4 = var6;
          }
        }
        return var4;
    }

    final void drawCentred(String param0, int param1, int param2, int param3, int param4) {
        if (param0 == null) {
          return;
        }
        this.setColours(param3, param4);
        this.drawTextRun(param0, param1 - this.stringWidth(param0) / 2, param2);
    }

    abstract void drawGlyphAlpha(int param0, int param1, int param2, int param3, int param4, int param5, int param6, boolean param7);

    private final void computeJustifySpacing(String param0, int param1) {
        int var6 = 0;
        int var3;
        int var4;
        int var5;
        int var7;
        var3 = 0;
        var4 = 0;
        var5 = param0.length();
        for (var6 = 0; var6 < var5; var6++) {
          var7 = param0.charAt(var6);
          if (var7 != 60) {
            if (var7 != 62) {
              if (var4 == 0 &&
                var7 == 32) {
                var3++;
              }
            } else {
              var4 = 0;
            }
          } else {
            var4 = 1;
          }
        }
        if (var3 > 0) {
          field_s = (param1 - this.stringWidth(param0) << 8) / var3;
        }
    }

    final void setInlineSprites(IndexedSpriteState[] param0, int[] param1) {
        if (param1 != null &&
          param1.length != param0.length) {
          throw new IllegalArgumentException();
        }
        this.field_M = param0;
        this.field_u = param1;
    }

    BitmapFont(byte[] param0, int[] param1, int[] param2, int[] param3, int[] param4) {
        int var8 = 0;
        int var6;
        int var7;
        this.field_x = 0;
        this.field_J = param1;
        this.field_y = param2;
        this.field_F = param3;
        this.field_D = param4;
        this.decodeMetrics(param0);
        var6 = 2147483647;
        var7 = -2147483648;
        for (var8 = 0; var8 < 256; var8++) {
          if (this.field_y[var8] < var6 &&
            this.field_D[var8] != 0) {
            var6 = this.field_y[var8];
          }
          if (this.field_y[var8] + this.field_D[var8] > var7) {
            var7 = this.field_y[var8] + this.field_D[var8];
          }
        }
        this.field_p = this.field_x - var6;
        this.field_q = var7 - this.field_x;
        this.field_r = this.field_x - this.field_y[88];
    }

    static {
        field_w = new StringBuilder(100);
        field_t = -1;
        field_C = -1;
        field_s = 0;
        field_I = -1;
        field_B = -1;
        field_L = 0;
        field_K = new String[100];
        field_n = 0;
        field_G = 0;
        field_o = 256;
        field_z = 256;
    }
}
