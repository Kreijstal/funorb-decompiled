/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetAppearance {
    RgbSprite field_k;
    private boolean field_i;
    private int field_d;
    private int field_g;
    static byte[] field_h;
    private int field_b;
    private int field_f;
    static int field_j;
    RgbSprite[] field_e;
    private int field_c;
    static String[] field_a;

    final static void processContactNamePrompt(boolean param0, int param1, int param2) {
        CharSequence var31 = null;
        Object var5 = null;
        String var4 = null;
        Object var16 = null;
        Object var17 = null;
        Object var18 = null;
        Object var19 = null;
        Object var20 = null;
        Object var21 = null;
        Object var22 = null;
        Object var23 = null;
        if (ContactRosterAndTextSupport.field_a == null) {
          if (param1 != 3) {
            WidgetAppearance.encodeCp1252Character((byte) 43, '�');
            return;
          }
          return;
        }
        int var3 = ContactRosterAndTextSupport.field_a.pollContactNamePrompt(3, param0);
        if (var3 == 0) {
          if (param1 == 3) {
            return;
          }
          WidgetAppearance.encodeCp1252Character((byte) 43, '�');
          return;
        }
        if (var3 == 2 &&
          null != ContactRosterAndTextSupport.field_a.field_db) {
          if (ContactRosterAndTextSupport.field_a.field_db.equals("")) {
            MatchPointerControl.field_b = -1;
            ContactRosterAndTextSupport.field_a = null;
            if (param1 != 3) {
              WidgetAppearance.encodeCp1252Character((byte) 43, '�');
              return;
            }
            return;
          }
          if (ContactRosterAndTextSupport.field_a.field_db.charAt(0) == 91) {
            var4 = ContactRosterAndTextSupport.field_a.field_db;
          } else {
            var31 = (CharSequence) ((Object) ContactRosterAndTextSupport.field_a.field_db);
            var4 = DualLinkDeque.normalizeDisplayName(var31, -2);
          }
          var5 = null;
          if (MatchPointerControl.field_b == 0) {
            var5 = ArchiveLoadingTask.requestAddFriend(param2, 79, var4);
          }
          if (MatchPointerControl.field_b == 1) {
            var5 = ArchiveRequest.removeFriendByName(param2, param1 + 21247, var4);
          }
          if (MatchPointerControl.field_b == 2) {
            var5 = FullscreenFocusCanvas.requestAddIgnore(param2, var4, (byte) 64);
          }
          if (3 == MatchPointerControl.field_b) {
            var5 = MenuSelectionInput.removeIgnoredPlayer(var4, param2, var4, -1);
          }
          if (var5 != null) {
            String var6 = (String) null;
            BufferedRandomAccessFile.addLocalChatMessage(var4, (String) null, 2, 0, (String) (var5), false);
            MatchPointerControl.field_b = -1;
            ContactRosterAndTextSupport.field_a = null;
            if (param1 != 3) {
              WidgetAppearance.encodeCp1252Character((byte) 43, '�');
              return;
            }
            return;
          }
        }
        MatchPointerControl.field_b = -1;
        ContactRosterAndTextSupport.field_a = null;
        if (param1 != 3) {
          WidgetAppearance.encodeCp1252Character((byte) 43, '�');
          return;
        }
    }

    final static byte encodeCp1252Character(byte param0, char param1) {
        int var2;
        int var3;
        var3 = Chess.field_G;
        if (param1 <= 0) {
          if (param1 >= 160 &&
            255 >= param1) {
            var2 = (byte)param1;
          } else {
            if (param1 == 8364) {
              var2 = -128;
              if (param0 != -43) {
                field_h = (byte[]) null;
              }
              return (byte) var2;
            }
            if (param1 == 8218) {
              var2 = -126;
              if (param0 == -43) {
                return (byte) var2;
              }
              field_h = (byte[]) null;
              return (byte) var2;
            }
            if (402 == param1) {
              var2 = -125;
              if (param0 == -43) {
                return (byte) var2;
              }
              field_h = (byte[]) null;
              return (byte) var2;
            }
            if (param1 != 8222) {
              if (param1 != 8230) {
                if (param1 == 8224) {
                  var2 = -122;
                  if (param0 == -43) {
                    return (byte) var2;
                  }
                  field_h = (byte[]) null;
                  return (byte) var2;
                }
                if (param1 == 8225) {
                  var2 = -121;
                  if (param0 == -43) {
                    return (byte) var2;
                  }
                  field_h = (byte[]) null;
                  return (byte) var2;
                }
                if (param1 == 710) {
                  var2 = -120;
                } else {
                  if (param1 != 8240) {
                    if (param1 == 352) {
                      var2 = -118;
                    } else {
                      if (8249 == param1) {
                        var2 = -117;
                      } else {
                        if (338 != param1) {
                          if (param1 == 381) {
                            var2 = -114;
                          } else {
                            if (8216 == param1) {
                              var2 = -111;
                            } else {
                              if (param1 == 8217) {
                                var2 = -110;
                              } else {
                                if (param1 == 8220) {
                                  var2 = -109;
                                } else {
                                  if (8221 != param1) {
                                    if (param1 != 8226) {
                                      if (8211 == param1) {
                                        var2 = -106;
                                      } else {
                                        if (8212 != param1) {
                                          if (param1 != 732) {
                                            if (8482 == param1) {
                                              var2 = -103;
                                            } else {
                                              if (param1 == 353) {
                                                var2 = -102;
                                              } else {
                                                if (param1 != 8250) {
                                                  if (339 == param1) {
                                                    var2 = -100;
                                                  } else {
                                                    if (param1 == 382) {
                                                      var2 = -98;
                                                    } else {
                                                      var2 = (param1 == 376) ? -97 : 63;
                                                    }
                                                  }
                                                } else {
                                                  var2 = -101;
                                                }
                                              }
                                            }
                                          } else {
                                            var2 = -104;
                                          }
                                        } else {
                                          var2 = -105;
                                        }
                                      }
                                    } else {
                                      var2 = -107;
                                    }
                                  } else {
                                    var2 = -108;
                                  }
                                }
                              }
                            }
                          }
                        } else {
                          var2 = -116;
                        }
                      }
                    }
                  } else {
                    var2 = -119;
                  }
                }
              } else {
                var2 = -123;
              }
            } else {
              var2 = -124;
            }
          }
        } else {
          if (128 > param1) {
            var2 = (byte)param1;
          } else {
            if (param1 >= 160 &&
              255 >= param1) {
              var2 = (byte)param1;
            } else {
              if (param1 == 8364) {
                var2 = -128;
                if (param0 == -43) {
                  return (byte) var2;
                }
                field_h = (byte[]) null;
                return (byte) var2;
              }
              if (param1 == 8218) {
                var2 = -126;
                if (param0 == -43) {
                  return (byte) var2;
                }
                field_h = (byte[]) null;
                return (byte) var2;
              }
              if (402 == param1) {
                var2 = -125;
                if (param0 == -43) {
                  return (byte) var2;
                }
                field_h = (byte[]) null;
                return (byte) var2;
              }
              if (param1 != 8222) {
                if (param1 != 8230) {
                  if (param1 == 8224) {
                    var2 = -122;
                    if (param0 == -43) {
                      return (byte) var2;
                    }
                    field_h = (byte[]) null;
                    return (byte) var2;
                  }
                  if (param1 == 8225) {
                    var2 = -121;
                    if (param0 == -43) {
                      return (byte) var2;
                    }
                    field_h = (byte[]) null;
                    return (byte) var2;
                  }
                  if (param1 == 710) {
                    var2 = -120;
                    if (param0 == -43) {
                      return (byte) var2;
                    }
                    field_h = (byte[]) null;
                    return (byte) var2;
                  }
                  if (param1 != 8240) {
                    if (param1 == 352) {
                      var2 = -118;
                      if (param0 == -43) {
                        return (byte) var2;
                      }
                      field_h = (byte[]) null;
                      return (byte) var2;
                    }
                    if (8249 == param1) {
                      var2 = -117;
                      if (param0 == -43) {
                        return (byte) var2;
                      }
                      field_h = (byte[]) null;
                      return (byte) var2;
                    }
                    if (338 != param1) {
                      if (param1 == 381) {
                        var2 = -114;
                        if (param0 == -43) {
                          return (byte) var2;
                        }
                        field_h = (byte[]) null;
                        return (byte) var2;
                      }
                      if (8216 == param1) {
                        var2 = -111;
                        if (param0 == -43) {
                          return (byte) var2;
                        }
                        field_h = (byte[]) null;
                        return (byte) var2;
                      }
                      if (param1 == 8217) {
                        var2 = -110;
                        if (param0 == -43) {
                          return (byte) var2;
                        }
                        field_h = (byte[]) null;
                        return (byte) var2;
                      }
                      if (param1 == 8220) {
                        var2 = -109;
                        if (param0 == -43) {
                          return (byte) var2;
                        }
                        field_h = (byte[]) null;
                        return (byte) var2;
                      }
                      if (8221 != param1) {
                        if (param1 != 8226) {
                          if (8211 == param1) {
                            var2 = -106;
                          } else {
                            if (8212 != param1) {
                              if (param1 != 732) {
                                if (8482 == param1) {
                                  var2 = -103;
                                } else {
                                  if (param1 == 353) {
                                    var2 = -102;
                                  } else {
                                    if (param1 != 8250) {
                                      if (339 == param1) {
                                        var2 = -100;
                                      } else {
                                        if (param1 == 382) {
                                          var2 = -98;
                                        } else {
                                          var2 = (param1 == 376) ? -97 : 63;
                                        }
                                      }
                                    } else {
                                      var2 = -101;
                                    }
                                  }
                                }
                              } else {
                                var2 = -104;
                              }
                            } else {
                              var2 = -105;
                            }
                          }
                        } else {
                          var2 = -107;
                        }
                      } else {
                        var2 = -108;
                      }
                    } else {
                      var2 = -116;
                    }
                  } else {
                    var2 = -119;
                  }
                } else {
                  var2 = -123;
                }
              } else {
                var2 = -124;
              }
            }
          }
        }
        if (param0 == -43) {
          return (byte) var2;
        }
        field_h = (byte[]) null;
        return (byte) var2;
    }

    final WidgetAppearance setFrameSprites(byte param0, RgbSprite[] param1) {
        RuntimeException var3 = null;
        WidgetAppearance stackIn_2_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_e = param1;
          if (param0 >= 72) {
            return this;
          }
          stackIn_2_0 = (WidgetAppearance) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("ai.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final WidgetAppearance setBaseAppearancePassEnabled(byte param0, boolean param1) {
        if (param0 >= -36) {
          return (WidgetAppearance) null;
        }
        this.field_i = param1 ? true : false;
        return this;
    }

    final WidgetAppearance setHorizontalContentOffset(int param0, int param1) {
        if (param1 != 26631) {
          return (WidgetAppearance) null;
        }
        this.field_g = param0;
        return this;
    }

    final void applyAppearanceOverrides(UiWidget param0, WidgetAppearance param1, int param2, int param3, StatefulWidgetRenderer param4, int param5) {
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        try {
          if (this.field_i) {
            param1.drawWidgetAppearance(param5, param4, param3 + 22057, param0, param2);
            param1.resetAppearanceDefaults((byte) 102);
          }
          if (this.field_e != null) {
            param1.field_e = this.field_e;
          }
          if (null != this.field_k) {
            param1.field_k = this.field_k;
          }
          if (this.field_d != -2147483648) {
            param1.field_d = this.field_d;
          }
          if (-1 <= this.field_b) {
            param1.field_b = this.field_b;
          }
          if (this.field_g != -2147483648) {
            param1.field_g = this.field_g;
          }
          if (param3 != -22160) {
            this.setHorizontalContentOffset(16, -69);
          }
          if (this.field_c != -2147483648) {
            param1.field_c = this.field_c;
          }
          if (this.field_f >= -1) {
            param1.field_f = this.field_f;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_24_0 = var7;
          stackIn_24_1 = new StringBuilder().append("ai.M(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',');
          if (param1 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param5).append(')').toString());
        }
    }

    final WidgetAppearance setVerticalContentOffset(byte param0, int param1) {
        if (param0 == -128) {
          this.field_c = param1;
          return this;
        }
        RgbSprite[] var4 = (RgbSprite[]) null;
        this.setFrameSprites((byte) 114, (RgbSprite[]) null);
        this.field_c = param1;
        return this;
    }

    final void copyStyleTo(WidgetAppearance param0, byte param1) {
        try {
          param0.field_d = this.field_d;
          param0.field_b = this.field_b;
          if (param1 != -103) {
            this.field_k = (RgbSprite) null;
          }
          param0.field_f = this.field_f;
          param0.field_g = this.field_g;
          param0.field_i = this.field_i;
          param0.field_c = this.field_c;
          param0.field_e = this.field_e;
          param0.field_k = this.field_k;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ai.H(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final WidgetAppearance setTextShadowColor(int param0, byte param1) {
        this.field_b = param0;
        if (param1 >= -31) {
          this.field_f = -126;
          return this;
        }
        return this;
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 >= -90) {
          field_h = (byte[]) null;
          field_h = null;
          return;
        }
        field_h = null;
    }

    final static RgbSprite[] loadTrimmedNineSliceFramesByName(int param0, String param1, String param2, ResourceArchive param3) {
        RgbSprite[] var4 = null;
        RuntimeException var4_ref = null;
        RgbSprite[] var5 = null;
        RgbSprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5 = HighscorePlayerEntry.loadSpriteFramesByName(param3, param1, param0 ^ 24985, param2);
          var4 = var5;
          if (param0 != 27176) {
            field_j = -12;
          }
          var5[1].field_v = var5[1].field_w;
          var5[3].field_u = var5[3].field_t;
          var5[5].field_u = var5[5].field_t;
          var5[7].field_v = var5[7].field_w;
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("ai.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final void resetAppearanceDefaults(byte param0) {
        this.field_d = 256;
        this.field_g = 0;
        this.field_k = null;
        this.field_f = 0;
        if (param0 == 102) {
          this.field_c = 0;
          this.field_b = -1;
          this.field_e = null;
          return;
        }
        this.setTextColor(69, false);
        this.field_c = 0;
        this.field_b = -1;
        this.field_e = null;
    }

    final WidgetAppearance setTextColor(int param0, boolean param1) {
        this.field_f = param0;
        if (param1) {
          this.field_g = 24;
          return this;
        }
        return this;
    }

    final void drawWidgetAppearance(int param0, StatefulWidgetRenderer param1, int param2, UiWidget param3, int param4) {
        BitmapFont stackIn_21_0;
        String stackIn_21_1;
        int stackIn_21_2;
        int stackIn_21_3;
        int stackIn_22_4 = 0;
        int stackIn_24_2;
        int stackIn_24_3;
        int stackIn_24_4;
        int stackIn_25_5 = 0;
        int stackIn_27_3;
        int stackIn_27_4;
        int stackIn_27_5;
        int stackIn_27_6;
        int stackIn_27_7;
        int stackIn_28_8;
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        String var6 = null;
        RuntimeException var6_ref = null;
        int var7 = 0;
        try {
          LogoMeshData.drawNineSliceFrame(param4 + param3.field_r, this.field_e, param3.field_y, param0 + param3.field_u, 24599, param3.field_C);
          if (null != this.field_k) {
            var6_int = this.field_g + (param3.field_u + param0);
            if (param1.field_l == 1) {
              var6_int = var6_int + (param3.field_y - this.field_k.field_v) / 2;
            }
            var7 = this.field_c + param4 + param3.field_r;
            if (param1.field_c == 1) {
              var7 = var7 + (param3.field_C - this.field_k.field_u) / 2;
            }
            if (param1.field_l == 2) {
              var6_int = var6_int + (param3.field_y - this.field_k.field_v);
            }
            if (param1.field_c == 2) {
              var7 = var7 + (-this.field_k.field_u + param3.field_C);
            }
            this.field_k.draw(var6_int, var7);
          }
          if (param2 > -51) {
            return;
          }
          var6 = param1.resolveDisplayText(-29558, param3);
          if (var6 != null &&
            null != param1.field_e &&
            0 <= this.field_f) {
            stackIn_21_0 = param1.field_e;
            stackIn_21_1 = var6;
            stackIn_21_2 = param1.field_r;
            stackIn_21_3 = param3.field_u + param0;
            if (-2147483648 == this.field_g) {
              stackIn_22_4 = 0;
            } else {
              stackIn_22_4 = this.field_g;
            }
            stackIn_24_2 = stackIn_21_2 + (stackIn_21_3 + stackIn_22_4);
            stackIn_24_3 = param3.field_r + param4;
            stackIn_24_4 = -param1.field_m;
            if (-2147483648 == this.field_c) {
              stackIn_25_5 = 0;
            } else {
              stackIn_25_5 = this.field_c;
            }
            stackIn_27_3 = stackIn_24_3 - (stackIn_24_4 - stackIn_25_5);
            stackIn_27_4 = -param1.field_n + param3.field_y - param1.field_r;
            stackIn_27_5 = -param1.field_m + param3.field_C - param1.field_k;
            stackIn_27_6 = this.field_f;
            stackIn_27_7 = this.field_b;
            if (this.field_d == -2147483648) {
              stackIn_28_8 = 256;
            } else {
              stackIn_28_8 = this.field_d;
            }
            ((BitmapFont) (Object) stackIn_21_0).drawParagraphAlpha(stackIn_21_1, stackIn_24_2, stackIn_27_3, stackIn_27_4, stackIn_27_5, stackIn_27_6, stackIn_27_7, stackIn_28_8, param1.field_l, param1.field_c, param1.field_j);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_32_0 = var6_ref;
          stackIn_32_1 = new StringBuilder().append("ai.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          stackIn_35_1 = ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',').append(param4).append(')').toString());
        }
    }

    WidgetAppearance() {
        this.field_g = -2147483648;
        this.field_b = -2;
        this.field_k = null;
        this.field_i = false;
        this.field_e = null;
        this.field_f = -2;
        this.field_c = -2147483648;
        this.field_d = -2147483648;
    }

    static {
        field_h = new byte[]{(byte)7};
        field_a = new String[]{"Promote a pawn to a queen in a Rated game", "Perform the king's castling move in a Rated game", "Win a Rated game in no more than six moves from both players combined", "Win a Rated game without losing any pieces", "Win a Rated game without taking any pieces", "Play 5 Rated games", "Play 10 Rated games", "Win 5 Rated games", "Win 10 Rated games", "Win 25 Rated games", "Win a Rated game with the Halloween set"};
    }
}
