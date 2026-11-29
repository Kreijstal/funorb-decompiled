/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ModalDialog extends WidgetContainer {
    static String field_O;
    static String field_L;
    private int field_G;
    static String field_K;
    static String field_I;
    private ModalDialogHost field_N;
    static String field_M;
    static String[] field_H;
    static String[] field_F;
    boolean field_J;

    abstract void drawDialogBackground(int param0, int param1, byte param2);

    ModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(-param1 + AccountDialogInput.field_c >> 1, -param2 + StrongCacheEntry.field_v >> 1, param1, param2, (WidgetActionListener) null);
        try {
          this.field_J = false;
          this.field_G = 0;
          this.field_N = param0;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "kh.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        if (this.field_G == 0) {
          return;
        }
        if (this.field_G >= 256) {
          if (0 == param2) {
            this.drawDialogBackground(this.x + param0, param3 + this.y, (byte) 82);
            super.drawWidget(param0, -124, param2, param3);
            return;
          }
          return;
        }
        if (StatefulWidgetStyle.field_y == null) {
          StatefulWidgetStyle.field_y = new Sprite(this.width, this.height);
          if (param1 <= -106) {
            IntrusiveNodeHashTable.pushSpriteRenderTarget(1, StatefulWidgetStyle.field_y);
            SoftwareRasterizer.clearRaster();
            this.drawDialogBackground(0, 0, (byte) 82);
            super.drawWidget(-param0 - this.x, -127, param2, -param3 - this.y);
            MessageKeys.popRasterState(false);
            StatefulWidgetStyle.field_y.drawWithOpacity(param0 + this.x, param3 + this.y, this.field_G);
            return;
          }
          this.field_G = 14;
          IntrusiveNodeHashTable.pushSpriteRenderTarget(1, StatefulWidgetStyle.field_y);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, 0, (byte) 82);
          super.drawWidget(-param0 - this.x, -127, param2, -param3 - this.y);
          MessageKeys.popRasterState(false);
          StatefulWidgetStyle.field_y.drawWithOpacity(param0 + this.x, param3 + this.y, this.field_G);
          return;
        }
        if (this.width > StatefulWidgetStyle.field_y.field_r) {
          StatefulWidgetStyle.field_y = new Sprite(this.width, this.height);
          if (param1 <= -106) {
            IntrusiveNodeHashTable.pushSpriteRenderTarget(1, StatefulWidgetStyle.field_y);
            SoftwareRasterizer.clearRaster();
            this.drawDialogBackground(0, 0, (byte) 82);
            super.drawWidget(-param0 - this.x, -127, param2, -param3 - this.y);
            MessageKeys.popRasterState(false);
            StatefulWidgetStyle.field_y.drawWithOpacity(param0 + this.x, param3 + this.y, this.field_G);
            return;
          }
          this.field_G = 14;
          IntrusiveNodeHashTable.pushSpriteRenderTarget(1, StatefulWidgetStyle.field_y);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, 0, (byte) 82);
          super.drawWidget(-param0 - this.x, -127, param2, -param3 - this.y);
          MessageKeys.popRasterState(false);
          StatefulWidgetStyle.field_y.drawWithOpacity(param0 + this.x, param3 + this.y, this.field_G);
          return;
        }
        if (this.height > StatefulWidgetStyle.field_y.field_t) {
          StatefulWidgetStyle.field_y = new Sprite(this.width, this.height);
          if (param1 <= -106) {
            IntrusiveNodeHashTable.pushSpriteRenderTarget(1, StatefulWidgetStyle.field_y);
            SoftwareRasterizer.clearRaster();
            this.drawDialogBackground(0, 0, (byte) 82);
            super.drawWidget(-param0 - this.x, -127, param2, -param3 - this.y);
            MessageKeys.popRasterState(false);
            StatefulWidgetStyle.field_y.drawWithOpacity(param0 + this.x, param3 + this.y, this.field_G);
            return;
          }
          this.field_G = 14;
          IntrusiveNodeHashTable.pushSpriteRenderTarget(1, StatefulWidgetStyle.field_y);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, 0, (byte) 82);
          super.drawWidget(-param0 - this.x, -127, param2, -param3 - this.y);
          MessageKeys.popRasterState(false);
          StatefulWidgetStyle.field_y.drawWithOpacity(param0 + this.x, param3 + this.y, this.field_G);
          return;
        }
        if (param1 <= -106) {
          IntrusiveNodeHashTable.pushSpriteRenderTarget(1, StatefulWidgetStyle.field_y);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, 0, (byte) 82);
          super.drawWidget(-param0 - this.x, -127, param2, -param3 - this.y);
          MessageKeys.popRasterState(false);
          StatefulWidgetStyle.field_y.drawWithOpacity(param0 + this.x, param3 + this.y, this.field_G);
          return;
        }
        this.field_G = 14;
        IntrusiveNodeHashTable.pushSpriteRenderTarget(1, StatefulWidgetStyle.field_y);
        SoftwareRasterizer.clearRaster();
        this.drawDialogBackground(0, 0, (byte) 82);
        super.drawWidget(-param0 - this.x, -127, param2, -param3 - this.y);
        MessageKeys.popRasterState(false);
        StatefulWidgetStyle.field_y.drawWithOpacity(param0 + this.x, param3 + this.y, this.field_G);
    }

    private final int getTargetAlpha(int param0) {
        if (param0 == 0) {
          return !this.field_J ? 0 : this.field_N.getTopOpenDialog(true) != this ? 0 : 256;
        }
        this.field_N = (ModalDialogHost) null;
        return !this.field_J ? 0 : this.field_N.getTopOpenDialog(true) != this ? 0 : 256;
    }

    boolean snapDialogAnimation(int param0) {
        this.field_G = this.getTargetAlpha(0);
        int var2 = 17 / ((param0 + 2) / 63);
        if (0 != this.field_G) {
          return false;
        }
        if (!this.field_J) {
          return true;
        }
        return false;
    }

    final static char normalizeAccountNameCharacter(char param0, byte param1) {
        int var2;
        int var3;
        int var2Lifetime1;
        var3 = Terraphoenix.field_V;
        if (param1 < -125) {
          var2 = param0;
          if (var2 != 32 &&
            160 != var2) {
            if (var2 == 95) {
              return '_';
            }
            if (var2 != 45) {
              if (var2 != 91 &&
                93 != var2 &&
                var2 != 35) {
                if (var2 == 224) {
                  return 'a';
                }
                if (var2 != 225) {
                  if (var2 == 226) {
                    return 'a';
                  }
                  if (var2 != 228 &&
                    var2 != 227) {
                    if (var2 == 192) {
                      return 'a';
                    }
                    if (var2 != 193 &&
                      var2 != 194 &&
                      196 != var2 &&
                      var2 != 195) {
                      if (var2 != 232 &&
                        233 != var2 &&
                        var2 != 234 &&
                        var2 != 235 &&
                        var2 != 200 &&
                        201 != var2 &&
                        var2 != 202 &&
                        203 != var2) {
                        if (237 != var2 &&
                          238 != var2 &&
                          var2 != 239 &&
                          var2 != 205 &&
                          var2 != 206 &&
                          var2 != 207) {
                          if (242 != var2 &&
                            243 != var2 &&
                            var2 != 244 &&
                            var2 != 246 &&
                            245 != var2 &&
                            var2 != 210 &&
                            var2 != 211 &&
                            var2 != 212 &&
                            var2 != 214 &&
                            var2 != 213) {
                            if (var2 != 249 &&
                              250 != var2 &&
                              var2 != 251 &&
                              var2 != 252) {
                              if (217 == var2) {
                                return 'u';
                              }
                              if (var2 != 218 &&
                                var2 != 219 &&
                                var2 != 220) {
                                if (231 == var2) {
                                  return 'c';
                                }
                                if (var2 == 199) {
                                  return 'c';
                                }
                                if (var2 == 255) {
                                  return 'y';
                                }
                                if (376 == var2) {
                                  return 'y';
                                }
                                if (var2 == 241) {
                                  return 'n';
                                }
                                if (209 == var2) {
                                  return 'n';
                                }
                                if (var2 == 223) {
                                  return 'b';
                                }
                                return Character.toLowerCase(param0);
                              }
                            }
                            return 'u';
                          }
                          return 'o';
                        }
                        return 'i';
                      }
                      return 'e';
                    }
                  }
                }
                return 'a';
              }
              return param0;
            }
          }
          return '_';
        }
        ModalDialog.normalizeAccountNameCharacter('￥', (byte) -127);
        var2Lifetime1 = param0;
        if (var2Lifetime1 != 32 &&
          160 != var2Lifetime1) {
          if (var2Lifetime1 == 95) {
            return '_';
          }
          if (var2Lifetime1 != 45) {
            if (var2Lifetime1 != 91 &&
              93 != var2Lifetime1 &&
              var2Lifetime1 != 35) {
              if (var2Lifetime1 != 224 &&
                var2Lifetime1 != 225 &&
                var2Lifetime1 != 226 &&
                var2Lifetime1 != 228 &&
                var2Lifetime1 != 227 &&
                var2Lifetime1 != 192 &&
                var2Lifetime1 != 193 &&
                var2Lifetime1 != 194 &&
                196 != var2Lifetime1 &&
                var2Lifetime1 != 195) {
                if (var2Lifetime1 != 232 &&
                  233 != var2Lifetime1) {
                  if (var2Lifetime1 == 234) {
                    return 'e';
                  }
                  if (var2Lifetime1 != 235) {
                    if (var2Lifetime1 == 200) {
                      return 'e';
                    }
                    if (201 == var2Lifetime1) {
                      return 'e';
                    }
                    if (var2Lifetime1 == 202) {
                      return 'e';
                    }
                    if (203 == var2Lifetime1) {
                      return 'e';
                    }
                    if (237 == var2Lifetime1) {
                      return 'i';
                    }
                    if (238 != var2Lifetime1 &&
                      var2Lifetime1 != 239 &&
                      var2Lifetime1 != 205 &&
                      var2Lifetime1 != 206) {
                      if (var2Lifetime1 == 207) {
                        return 'i';
                      }
                      if (242 == var2Lifetime1) {
                        return 'o';
                      }
                      if (243 != var2Lifetime1 &&
                        var2Lifetime1 != 244 &&
                        var2Lifetime1 != 246) {
                        if (245 == var2Lifetime1) {
                          return 'o';
                        }
                        if (var2Lifetime1 == 210) {
                          return 'o';
                        }
                        if (var2Lifetime1 != 211 &&
                          var2Lifetime1 != 212) {
                          if (var2Lifetime1 == 214) {
                            return 'o';
                          }
                          if (var2Lifetime1 != 213) {
                            if (var2Lifetime1 != 249 &&
                              250 != var2Lifetime1 &&
                              var2Lifetime1 != 251) {
                              if (var2Lifetime1 == 252) {
                                return 'u';
                              }
                              if (217 == var2Lifetime1) {
                                return 'u';
                              }
                              if (var2Lifetime1 != 218 &&
                                var2Lifetime1 != 219 &&
                                var2Lifetime1 != 220) {
                                if (231 == var2Lifetime1) {
                                  return 'c';
                                }
                                if (var2Lifetime1 == 199) {
                                  return 'c';
                                }
                                if (var2Lifetime1 == 255) {
                                  return 'y';
                                }
                                if (376 == var2Lifetime1) {
                                  return 'y';
                                }
                                if (var2Lifetime1 == 241) {
                                  return 'n';
                                }
                                if (209 == var2Lifetime1) {
                                  return 'n';
                                }
                                if (var2Lifetime1 == 223) {
                                  return 'b';
                                }
                                return Character.toLowerCase(param0);
                              }
                            }
                            return 'u';
                          }
                        }
                      }
                      return 'o';
                    }
                    return 'i';
                  }
                }
                return 'e';
              }
              return 'a';
            }
            return param0;
          }
        }
        return '_';
    }

    final UiWidget getFocusedChild(byte param0) {
        UiWidget var2 = super.getFocusedChild(param0);
        if (var2 != null) {
          return var2;
        }
        return (UiWidget) (this);
    }

    boolean advanceDialogAnimation(byte param0) {
        boolean stackIn_10_0 = false;
        boolean stackIn_20_0 = false;
        boolean stackIn_32_0 = false;
        boolean stackIn_41_0 = false;
        int var2;
        int var3;
        int var3Lifetime1;
        var2 = this.getTargetAlpha(0);
        if (param0 != -121) {
          this.field_N = (ModalDialogHost) null;
          var3 = -this.field_G + var2;
          if (0 >= var3) {
            if (var3 < 0) {
              this.field_G = this.field_G + (-16 + (var3 + 1)) / 16;
            }
            if (this.field_G != 0) {
              return false;
            }
            if (var2 != 0) {
              return false;
            }
            stackIn_20_0 = !(this.field_J);
            return stackIn_20_0;
          }
          this.field_G = this.field_G + (var3 + 7) / 8;
          if (var3 < 0) {
            this.field_G = this.field_G + (-16 + (var3 + 1)) / 16;
          }
          stackIn_10_0 = (this.field_G == 0) && (var2 == 0) && (!this.field_J);
          return stackIn_10_0;
        }
        var3Lifetime1 = -this.field_G + var2;
        if (0 >= var3Lifetime1) {
          if (var3Lifetime1 < 0) {
            this.field_G = this.field_G + (-16 + (var3Lifetime1 + 1)) / 16;
          }
          stackIn_32_0 = (this.field_G == 0) && (var2 == 0) && (!this.field_J);
          return stackIn_32_0;
        }
        this.field_G = this.field_G + (var3Lifetime1 + 7) / 8;
        if (var3Lifetime1 < 0) {
          this.field_G = this.field_G + (-16 + (var3Lifetime1 + 1)) / 16;
        }
        stackIn_41_0 = (this.field_G == 0) && (var2 == 0) && (!this.field_J);
        return stackIn_41_0;
    }

    public static void clearStaticReferences(int param0) {
        field_H = null;
        field_L = null;
        if (param0 == -195) {
          field_F = null;
          field_I = null;
          field_O = null;
          field_M = null;
          field_K = null;
          return;
        }
    }

    final void setCenteredSize(int param0, int param1, int param2) {
        this.setBounds(StrongCacheEntry.field_v - param1 >> 1, (byte) 80, param2, AccountDialogInput.field_c - param2 >> 1, param1);
        if (param0 != 98) {
          this.drawDialogBackground(-2, -19, (byte) -5);
        }
    }

    static {
        field_O = "PMGG-2";
        field_I = "Quit";
        field_K = "Fire TQ: ";
        field_L = "Mission ";
        field_F = new String[16];
        field_H = new String[]{"Combat Jacket", "Combat Armour", "Battle Armour", "Shielded Armour"};
        field_M = "Passwords must be between 5 and 20 characters long";
    }
}
