/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EllipseTexturePrimitive extends TextureDrawingPrimitive {
    static String field_p;
    static Sprite field_h;
    private int field_m;
    static int field_q;
    static boolean field_i;
    static int field_n;
    private int field_l;
    private int field_o;
    static String field_j;
    private int field_k;

    public static void clearStaticReferences(boolean param0) {
        field_j = null;
        if (!param0) {
          return;
        }
        field_h = null;
        field_p = null;
    }

    final void drawScaledFillAndOutline(int param0, byte param1, int param2) {
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        if (param1 >= 26) {
          var4 = param0 * this.field_k >> 12;
          var5 = param0 * this.field_l >> 12;
          var6 = param2 * this.field_m >> 12;
          var7 = param2 * this.field_o >> 12;
          FixedPointTrigAndRasterSupport.fillClippedBorderedEllipse(var4, var7, var6, this.field_a, 16711680, this.field_f, this.field_g, var5);
          return;
        }
    }

    final static int finishServiceProbeConnection(byte param0, int param1) {
        int var3 = Vertigo2.field_L ? 1 : 0;
        MusicPatch.field_t = 0;
        IntHashTable.field_f = null;
        HashNoiseTextureFilter.field_y = null;
        int var2 = MatchingFieldValidator.field_l;
        if (param0 != 11) {
          field_j = (String) null;
          MatchingFieldValidator.field_l = RandomLineTextureFilter.field_D;
          CheckboxSpriteStyle.field_e.field_m = CheckboxSpriteStyle.field_e.field_m + 1;
          RandomLineTextureFilter.field_D = var2;
          if (param1 != 51) {
            if (param1 != 50) {
              CheckboxSpriteStyle.field_e.field_j = 1;
              if (CheckboxSpriteStyle.field_e.field_m < 2) {
                if (CheckboxSpriteStyle.field_e.field_m < 2) {
                  if (!(CheckboxSpriteStyle.field_e.field_m < 4)) {
                    return 1;
                  }
                  return -1;
                }
                if (50 == param1) {
                  return 5;
                }
                if (!(CheckboxSpriteStyle.field_e.field_m < 4)) {
                  return 1;
                }
                return -1;
              }
              if (param1 == 51) {
                return 2;
              }
              if (CheckboxSpriteStyle.field_e.field_m >= 2 &&
                50 == param1) {
                return 5;
              }
              if (!(CheckboxSpriteStyle.field_e.field_m < 4)) {
                return 1;
              }
              return -1;
            }
            CheckboxSpriteStyle.field_e.field_j = 5;
            if (CheckboxSpriteStyle.field_e.field_m < 2) {
              if (CheckboxSpriteStyle.field_e.field_m >= 2 &&
                50 == param1) {
                return 5;
              }
              if (!(CheckboxSpriteStyle.field_e.field_m < 4)) {
                return 1;
              }
              return -1;
            }
            if (param1 == 51) {
              return 2;
            }
            if (CheckboxSpriteStyle.field_e.field_m >= 2 &&
              50 == param1) {
              return 5;
            }
            if (!(CheckboxSpriteStyle.field_e.field_m < 4)) {
              return 1;
            }
            return -1;
          }
          CheckboxSpriteStyle.field_e.field_j = 2;
          if (CheckboxSpriteStyle.field_e.field_m < 2) {
            if (CheckboxSpriteStyle.field_e.field_m >= 2 &&
              50 == param1) {
              return 5;
            }
            if (!(CheckboxSpriteStyle.field_e.field_m < 4)) {
              return 1;
            }
            return -1;
          }
          if (param1 == 51) {
            return 2;
          }
          if (CheckboxSpriteStyle.field_e.field_m >= 2 &&
            50 == param1) {
            return 5;
          }
          if (!(CheckboxSpriteStyle.field_e.field_m < 4)) {
            return 1;
          }
          return -1;
        }
        MatchingFieldValidator.field_l = RandomLineTextureFilter.field_D;
        CheckboxSpriteStyle.field_e.field_m = CheckboxSpriteStyle.field_e.field_m + 1;
        RandomLineTextureFilter.field_D = var2;
        if (param1 != 51) {
          if (param1 != 50) {
            CheckboxSpriteStyle.field_e.field_j = 1;
            if (CheckboxSpriteStyle.field_e.field_m >= 2 &&
              param1 == 51) {
              return 2;
            }
            if (CheckboxSpriteStyle.field_e.field_m >= 2 &&
              50 == param1) {
              return 5;
            }
            if (!(CheckboxSpriteStyle.field_e.field_m < 4)) {
              return 1;
            }
            return -1;
          }
          CheckboxSpriteStyle.field_e.field_j = 5;
          if (CheckboxSpriteStyle.field_e.field_m >= 2 &&
            param1 == 51) {
            return 2;
          }
          if (CheckboxSpriteStyle.field_e.field_m >= 2 &&
            50 == param1) {
            return 5;
          }
          if (!(CheckboxSpriteStyle.field_e.field_m < 4)) {
            return 1;
          }
          return -1;
        }
        CheckboxSpriteStyle.field_e.field_j = 2;
        if (CheckboxSpriteStyle.field_e.field_m >= 2 &&
          param1 == 51) {
          return 2;
        }
        if (CheckboxSpriteStyle.field_e.field_m >= 2 &&
          50 == param1) {
          return 5;
        }
        if (!(CheckboxSpriteStyle.field_e.field_m < 4)) {
          return 1;
        }
        return -1;
    }

    final void drawScaledFill(int param0, byte param1, int param2) {
        int var6 = 0;
        int var7 = 0;
        int var4 = param2 * this.field_k >> 12;
        int var5 = param2 * this.field_l >> 12;
        if (param1 < -31) {
          var6 = param0 * this.field_m >> 12;
          var7 = this.field_o * param0 >> 12;
          LinearRemapTextureFilter.fillClippedEllipse(var7, var6, this.field_g, (byte) 116, var5, var4);
          return;
        }
    }

    final void drawScaledOutline(int param0, int param1, int param2) {
        if (param2 != 45) {
          EllipseTexturePrimitive.finishServiceProbeConnection((byte) -97, -32);
        }
    }

    EllipseTexturePrimitive(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        super(param4, param5, param6);
        this.field_m = param1;
        this.field_o = param3;
        this.field_l = param2;
        this.field_k = param0;
    }

    static {
        field_j = "Orb points: ";
        field_p = "More suggestions";
        field_h = new Sprite(270, 70);
    }
}
