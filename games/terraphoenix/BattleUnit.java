/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BattleUnit {
    int field_P;
    private int field_G;
    int field_F;
    int field_X;
    int field_d;
    int field_i;
    String field_K;
    int field_u;
    BattleIndicator field_g;
    static IntrusiveDeque field_j;
    private int field_e;
    private int field_D;
    boolean field_l;
    int field_gb;
    int field_C;
    EquipmentInstance field_b;
    EquipmentInstance field_nb;
    int field_ab;
    boolean field_s;
    static String field_lb;
    int field_w;
    int field_U;
    int field_fb;
    int field_n;
    int field_jb;
    boolean field_f;
    int field_x;
    boolean field_k;
    boolean field_ib;
    int field_N;
    EquipmentInstance field_eb;
    int field_R;
    int field_m;
    boolean field_ob;
    int field_p;
    private int field_hb;
    int field_H;
    private int field_I;
    int field_q;
    int field_t;
    int field_B;
    boolean field_db;
    int field_E;
    MapTile tile;
    int field_J;
    int field_z;
    boolean field_h;
    SquadMemberProfile field_Z;
    int field_T;
    static IntrusiveDeque field_Q;
    MovementPathStep field_r;
    int field_mb;
    int field_v;
    boolean field_S;
    boolean field_Y;
    BattleUnit field_a;
    int field_A;
    int field_y;
    int field_cb;
    private int field_L;
    static String field_o;
    static String field_kb;
    static IndexedSprite[] field_M;
    static String field_bb;
    static int field_V;
    static byte[] field_O;

    final void updateSquadSightDistances(byte param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        var7 = Terraphoenix.field_V;
        if (null == this.tile) {
          return;
        }
        if (null == this.field_Z) {
          return;
        }
        if (this.field_jb + this.field_q < this.getWeaponActionCost(false)) {
          return;
        }
        var2 = this.field_F;
        var3 = this.field_H;
        var4 = this.field_E;
        if (param0 != -27) {
          this.field_E = 24;
        }
        if (!this.field_k) {
          var2 = this.field_i;
          var4 = this.field_R;
          var3 = this.field_gb;
          if (!this.field_h) {
            return;
          }
        }
        var5 = 30;
        var6 = 0;
        while (var6 <= var5) {
          if (var7 != 0) {
            return;
          }
          if (this.field_U <= 1 ||
            this.field_U >= 6) {
            this.tile.map.recordGroundSightLine(false, var2 + var5, var4, var3, var2, var3 - var6);
          }
          if (this.field_U <= 2 ||
            this.field_U >= 7) {
            this.tile.map.recordGroundSightLine(false, var2 + var5, var4, var3, var2, var6 + var3);
          }
          if (3 >= this.field_U ||
            this.field_U == 0) {
            this.tile.map.recordGroundSightLine(false, var2 + var6, var4, var3, var2, var3 + var5);
          }
          if (this.field_U <= 4 &&
            1 <= this.field_U) {
            this.tile.map.recordGroundSightLine(false, var2 - var6, var4, var3, var2, var5 + var3);
          }
          if (this.field_U <= 5 &&
            this.field_U >= 2) {
            this.tile.map.recordGroundSightLine(false, var2 - var5, var4, var3, var2, var3 + var6);
          }
          if (6 >= this.field_U) {
            if (this.field_U >= 3) {
              this.tile.map.recordGroundSightLine(false, var2 - var5, var4, var3, var2, var3 - var6);
            }
            if (this.field_U <= 7 &&
              this.field_U >= 4) {
              this.tile.map.recordGroundSightLine(false, var2 - var6, var4, var3, var2, var3 - var5);
            }
          } else {
            if (this.field_U <= 7 &&
              this.field_U >= 4) {
              this.tile.map.recordGroundSightLine(false, var2 - var6, var4, var3, var2, var3 - var5);
            }
          }
          if (8 >= this.field_U &&
            this.field_U >= 5) {
            this.tile.map.recordGroundSightLine(false, var6 + var2, var4, var3, var2, -var5 + var3);
          }
          var6++;
        }
        return;
    }

    private final Sprite buildSquadUnitSprite(byte param0) {
        IndexedSprite[] stackIn_23_0 = null;
        int stackIn_25_1 = 0;
        IndexedSprite[] stackIn_31_0 = null;
        int stackIn_32_1 = 0;
        IndexedSprite[] stackIn_38_0 = null;
        int stackIn_39_1 = 0;
        IndexedSprite[] stackIn_45_0 = null;
        int stackIn_46_1 = 0;
        IndexedSprite[] stackIn_52_0 = null;
        int stackIn_52_1 = 0;
        int stackIn_52_2 = 0;
        int stackIn_54_3;
        IndexedSprite[] stackIn_60_0 = null;
        int stackIn_60_1 = 0;
        int stackIn_60_2 = 0;
        int stackIn_62_3;
        IndexedSprite[] stackIn_67_0 = null;
        int stackIn_67_1 = 0;
        int stackIn_67_2 = 0;
        int stackIn_69_3;
        IndexedSprite[] stackIn_75_0 = null;
        int stackIn_76_1 = 0;
        int stackIn_83_0 = 0;
        IndexedSprite[] stackIn_164_0 = null;
        int stackIn_164_1 = 0;
        int stackIn_165_2 = 0;
        IndexedSprite[] stackIn_169_0 = null;
        int stackIn_169_1 = 0;
        int stackIn_170_2 = 0;
        IndexedSprite[] stackIn_175_0 = null;
        int stackIn_175_1 = 0;
        int stackIn_176_2 = 0;
        IndexedSprite[] stackIn_190_0 = null;
        int stackIn_190_1 = 0;
        int stackIn_191_2 = 0;
        IndexedSprite[] stackIn_196_0 = null;
        int stackIn_196_1 = 0;
        int stackIn_196_2 = 0;
        int stackIn_197_3;
        IndexedSprite[] stackIn_202_0 = null;
        int stackIn_202_1 = 0;
        int stackIn_202_2 = 0;
        int stackIn_203_3;
        IndexedSprite[] stackIn_207_0 = null;
        int stackIn_207_1 = 0;
        int stackIn_208_2 = 0;
        IndexedSprite[] stackIn_212_0 = null;
        int stackIn_213_1 = 0;
        IndexedSprite[] stackIn_217_0 = null;
        int stackIn_217_1 = 0;
        int stackIn_218_2 = 0;
        IndexedSprite[] stackIn_223_0 = null;
        int stackIn_224_1 = 0;
        IndexedSprite[] stackIn_228_0 = null;
        int stackIn_228_1 = 0;
        int stackIn_228_2 = 0;
        int stackIn_229_3;
        IndexedSprite[] stackIn_234_0 = null;
        int stackIn_234_1 = 0;
        int stackIn_235_2 = 0;
        IndexedSprite[] stackIn_240_0 = null;
        int stackIn_240_1 = 0;
        int stackIn_240_2 = 0;
        int stackIn_241_3;
        IndexedSprite[] stackIn_245_0 = null;
        int stackIn_246_1 = 0;
        IndexedSprite[] stackIn_250_0 = null;
        int stackIn_250_1 = 0;
        int stackIn_251_2 = 0;
        IndexedSprite[] stackIn_256_0 = null;
        int stackIn_257_1 = 0;
        IndexedSprite[] stackIn_262_0 = null;
        int stackIn_262_1 = 0;
        int stackIn_262_2 = 0;
        int stackIn_263_3;
        IndexedSprite[] stackIn_268_0 = null;
        int stackIn_268_1 = 0;
        int stackIn_268_2 = 0;
        int stackIn_269_3;
        IndexedSprite[] stackIn_274_0 = null;
        int stackIn_275_1 = 0;
        IndexedSprite[] stackIn_282_0 = null;
        int stackIn_282_1 = 0;
        int stackIn_282_2 = 0;
        int stackIn_283_3;
        IndexedSprite[] stackIn_288_0 = null;
        int stackIn_288_1 = 0;
        int stackIn_289_2 = 0;
        IndexedSprite[] stackIn_294_0 = null;
        int stackIn_295_1 = 0;
        IndexedSprite[] stackIn_299_0 = null;
        int stackIn_300_1 = 0;
        IndexedSprite[] stackIn_305_0 = null;
        int stackIn_306_1 = 0;
        IndexedSprite[] stackIn_311_0 = null;
        int stackIn_311_1 = 0;
        int stackIn_312_2 = 0;
        IndexedSprite[] stackIn_317_0 = null;
        int stackIn_317_1 = 0;
        int stackIn_318_2 = 0;
        IndexedSprite[] stackIn_323_0 = null;
        int stackIn_324_1 = 0;
        IndexedSprite[] stackIn_332_0 = null;
        int stackIn_333_1 = 0;
        IndexedSprite[] stackIn_337_0 = null;
        int stackIn_337_1 = 0;
        int stackIn_338_2 = 0;
        IndexedSprite[] stackIn_343_0 = null;
        int stackIn_344_1 = 0;
        IndexedSprite[] stackIn_348_0 = null;
        int stackIn_348_1 = 0;
        int stackIn_349_2 = 0;
        IndexedSprite[] stackIn_353_0 = null;
        int stackIn_353_1 = 0;
        int stackIn_354_2 = 0;
        int var3;
        int var4;
        int var5;
        Object var6;
        int var7;
        int var8;
        int var9;
        int var10;
        Sprite var11;
        Sprite var12;
        int var9Lifetime1;
        boolean decompiledFrameRemainder0 = true;
        var10 = Terraphoenix.field_V;
        var12 = GameShell.field_p;
        var3 = 5;
        var4 = 0;
        if (this.field_nb.field_g != 0 &&
          this.field_nb.field_g != 3 &&
          this.field_nb.field_g != 8 &&
          this.field_nb.field_g != 12) {
          if (this.field_nb.field_g == 14 ||
            this.field_nb.field_g == 15 ||
            this.field_nb.field_g == 6) {
            var3 = 10;
            decompiledFrameRemainder0 = (this.field_B == 1);
            if ((decompiledFrameRemainder0) &&
              (decompiledFrameRemainder0 = !(!this.canCrouchInCover((byte) 117)))) {
              var4 = 0;
              decompiledFrameRemainder0 = (var10 != 0);
            }
          }
          if ((decompiledFrameRemainder0) &&
            (this.field_B == 1 &&
            this.canCrouchInCover((byte) 123))) {
            var4 = 11;
            if (var10 != 0) {
              var3 = 0;
              if (this.field_B == 1 &&
                this.canCrouchInCover((byte) 123)) {
                var4 = 11;
              }
            }
          }
        } else {
          var3 = 0;
          if (this.field_B == 1 &&
            this.canCrouchInCover((byte) 123)) {
            var4 = 11;
          }
        }
        var5 = this.field_x;
        var6 = null;
        if (this.field_U == 0) {
          stackIn_23_0 = DualLinkNode.field_k;
          if (1 == this.field_B &&
            this.canCrouchInCover((byte) -105)) {
            stackIn_25_1 = 15;
          } else {
            stackIn_25_1 = 0;
          }
          var6 = ((IndexedSprite) (Object) stackIn_23_0[stackIn_25_1 + var3 + 1]).copyFlippedHorizontal().toRgbSprite();
        }
        if (this.field_U == 1) {
          stackIn_31_0 = DualLinkNode.field_k;
          if (this.field_B == 1 &&
            this.canCrouchInCover((byte) 71)) {
            stackIn_32_1 = 15;
          } else {
            stackIn_32_1 = 0;
          }
          var6 = ((IndexedSprite) (Object) stackIn_31_0[stackIn_32_1 + 0 + var3]).toRgbSprite();
        }
        if (this.field_U == 2) {
          stackIn_38_0 = DualLinkNode.field_k;
          if (this.field_B == 1 &&
            this.canCrouchInCover((byte) 117)) {
            stackIn_39_1 = 15;
          } else {
            stackIn_39_1 = 0;
          }
          var6 = ((IndexedSprite) (Object) stackIn_38_0[stackIn_39_1 + 1 + var3]).toRgbSprite();
        }
        if (this.field_U == 3) {
          stackIn_45_0 = DualLinkNode.field_k;
          if (1 == this.field_B &&
            this.canCrouchInCover((byte) 120)) {
            stackIn_46_1 = 15;
          } else {
            stackIn_46_1 = 0;
          }
          var6 = ((IndexedSprite) (Object) stackIn_45_0[stackIn_46_1 + (2 + var3)]).toRgbSprite();
        }
        if (this.field_U == 4) {
          stackIn_52_0 = DualLinkNode.field_k;
          stackIn_52_1 = var3;
          stackIn_52_2 = 3;
          if (this.field_B == 1 &&
            this.canCrouchInCover((byte) -71)) {
            stackIn_54_3 = 15;
          } else {
            stackIn_54_3 = 0;
          }
          var6 = ((IndexedSprite) (Object) stackIn_52_0[stackIn_52_1 + (stackIn_52_2 + stackIn_54_3)]).toRgbSprite();
        }
        if (this.field_U == 5) {
          stackIn_60_0 = DualLinkNode.field_k;
          stackIn_60_1 = var3;
          stackIn_60_2 = 4;
          if (this.field_B == 1 &&
            this.canCrouchInCover((byte) -75)) {
            stackIn_62_3 = 15;
          } else {
            stackIn_62_3 = 0;
          }
          var6 = ((IndexedSprite) (Object) stackIn_60_0[stackIn_60_1 + (stackIn_60_2 + stackIn_62_3)]).toRgbSprite();
        }
        if (this.field_U == 6) {
          stackIn_67_0 = DualLinkNode.field_k;
          stackIn_67_1 = 3;
          stackIn_67_2 = var3;
          if (1 == this.field_B &&
            this.canCrouchInCover((byte) 127)) {
            stackIn_69_3 = 15;
          } else {
            stackIn_69_3 = 0;
          }
          var6 = ((IndexedSprite) (Object) stackIn_67_0[stackIn_67_1 + (stackIn_67_2 + stackIn_69_3)]).copyFlippedHorizontal().toRgbSprite();
        }
        if (this.field_U == 7) {
          stackIn_75_0 = DualLinkNode.field_k;
          if (this.field_B == 1 &&
            this.canCrouchInCover((byte) -113)) {
            stackIn_76_1 = 15;
          } else {
            stackIn_76_1 = 0;
          }
          var6 = ((IndexedSprite) (Object) stackIn_75_0[stackIn_76_1 + 2 + var3]).copyFlippedHorizontal().toRgbSprite();
        }
        if (this.field_B == 1) {
          stackIn_83_0 = (this.canCrouchInCover((byte) -117)) ? 1 : 0;
        } else {
          stackIn_83_0 = 0;
        }
        var7 = stackIn_83_0;
        var8 = this.field_U;
        if (this.field_S) {
          if (this.field_d == 1 ||
            this.field_d == 0 &&
            0 != this.field_Z.field_m.field_f) {
            var4 = 0;
            if (var3 == 5) {
              var3 = 4;
            }
            if (var3 == 10) {
              var3 = 8;
            }
            if (this.field_U == 0) {
              var6 = ByteStorage.field_a[12 - (-var3 - this.field_e)].copyFlippedHorizontal().toRgbSprite();
            }
            if (this.field_U == 1) {
              var6 = ByteStorage.field_a[0 + var3 + this.field_e].toRgbSprite();
            }
            if (this.field_U == 2) {
              var6 = ByteStorage.field_a[12 - (-var3 - this.field_e)].toRgbSprite();
            }
            if (this.field_U == 3) {
              var6 = ByteStorage.field_a[this.field_e + (var3 + 24)].toRgbSprite();
            }
            if (4 == this.field_U) {
              var6 = ByteStorage.field_a[this.field_e + 36 + var3].toRgbSprite();
            }
            if (this.field_U == 5) {
              var6 = ByteStorage.field_a[var3 + 48 + this.field_e].toRgbSprite();
            }
            if (6 == this.field_U) {
              var6 = ByteStorage.field_a[var3 + (36 + this.field_e)].copyFlippedHorizontal().toRgbSprite();
            }
            if (this.field_U == 7) {
              var6 = ByteStorage.field_a[24 + (var3 + this.field_e)].copyFlippedHorizontal().toRgbSprite();
            }
            var7 = 0;
          }
          if (this.field_d == 0 &&
            this.field_Z.field_m.field_f == 0) {
            if (var3 == 5) {
              var3 = 4;
            }
            var4 = 0;
            if (10 == var3) {
              var3 = 8;
            }
            if (0 == this.field_U) {
              var6 = ByteStorage.field_a[12 - (-var3 - this.field_e - 60)].copyFlippedHorizontal().toRgbSprite();
            }
            if (this.field_U == 1) {
              var6 = ByteStorage.field_a[60 + var3 + (0 + this.field_e)].toRgbSprite();
            }
            if (this.field_U == 2) {
              var6 = ByteStorage.field_a[this.field_e + var3 + 72].toRgbSprite();
            }
            if (this.field_U == 3) {
              var6 = ByteStorage.field_a[60 + (var3 + 24 + this.field_e)].toRgbSprite();
            }
            if (this.field_U == 4) {
              var6 = ByteStorage.field_a[60 + var3 + 36 + this.field_e].toRgbSprite();
            }
            if (5 == this.field_U) {
              var6 = ByteStorage.field_a[60 + (this.field_e + 48 + var3)].toRgbSprite();
            }
            if (this.field_U == 6) {
              var6 = ByteStorage.field_a[var3 + (36 + (this.field_e + 60))].copyFlippedHorizontal().toRgbSprite();
            }
            if (7 == this.field_U) {
              var6 = ByteStorage.field_a[this.field_e + (24 + (var3 + 60))].copyFlippedHorizontal().toRgbSprite();
            }
            var7 = 0;
          }
          if (this.field_d == 5) {
            var7 = 0;
            var8 = -1;
            var9 = 0;
            if (15 < this.field_A) {
              var9 = 1;
            }
            if (30 < this.field_A) {
              var9 = 2;
            }
            var11 = KeyboardState.field_e[var9].toRgbSprite();
            this.drawTintedUnitSprite(var5, 13, 25317, var11, -6);
            var6 = null;
          }
        }
        if (this.field_Z != null) {
          if (var3 == 4) {
            var3 = 5;
          }
          if (var3 == 8) {
            var3 = 10;
          }
          if (null != this.field_Z.field_b &&
            this.field_Z.field_b.field_g == 17) {
            if (var8 == 4) {
              stackIn_164_0 = TextFieldValidator.field_f;
              stackIn_164_1 = 3;
              stackIn_165_2 = (var7 != 0) ? 5 : 0;
              ((IndexedSprite) (Object) stackIn_164_0[stackIn_164_1 + stackIn_165_2]).draw(0, 0);
            }
            if (5 == var8) {
              stackIn_169_0 = TextFieldValidator.field_f;
              stackIn_169_1 = 4;
              stackIn_170_2 = (var7 == 0) ? 0 : 5;
              ((IndexedSprite) (Object) stackIn_169_0[stackIn_169_1 + stackIn_170_2]).draw(0, 0);
            }
            if (var8 == 6) {
              stackIn_175_0 = TextFieldValidator.field_f;
              stackIn_175_1 = 3;
              stackIn_176_2 = (var7 != 0) ? 5 : 0;
              ((IndexedSprite) (Object) stackIn_175_0[stackIn_175_1 + stackIn_176_2]).copyFlippedHorizontal().draw(0, 0);
            }
          }
        }
        if (var6 != null) {
          this.drawTintedUnitSprite(var5, 0, 25317, (Sprite) (var6), 0);
        }
        if (null != this.field_Z) {
          if (var3 == 4) {
            var3 = 5;
          }
          if (var3 == 8) {
            var3 = 10;
          }
          if (this.field_Z.field_m.field_f == 1) {
            if (var8 == 0) {
              stackIn_190_0 = ArmourAssetsAndSpriteOutlines.field_r;
              stackIn_190_1 = 1 + var3;
              stackIn_191_2 = (var7 != 0) ? 15 : 0;
              ((IndexedSprite) (Object) stackIn_190_0[stackIn_190_1 + stackIn_191_2]).copyFlippedHorizontal().draw(0, 0);
            }
            if (1 == var8) {
              stackIn_196_0 = ArmourAssetsAndSpriteOutlines.field_r;
              stackIn_196_1 = 0;
              stackIn_196_2 = var3;
              stackIn_197_3 = (var7 != 0) ? 15 : 0;
              ((IndexedSprite) (Object) stackIn_196_0[stackIn_196_1 + (stackIn_196_2 + stackIn_197_3)]).draw(0, 0);
            }
            if (2 == var8) {
              stackIn_202_0 = ArmourAssetsAndSpriteOutlines.field_r;
              stackIn_202_1 = var3;
              stackIn_202_2 = 1;
              stackIn_203_3 = (var7 == 0) ? 0 : 15;
              ((IndexedSprite) (Object) stackIn_202_0[stackIn_202_1 + (stackIn_202_2 + stackIn_203_3)]).draw(0, 0);
            }
            if (var8 == 3) {
              stackIn_207_0 = ArmourAssetsAndSpriteOutlines.field_r;
              stackIn_207_1 = var3 + 2;
              stackIn_208_2 = (var7 != 0) ? 15 : 0;
              ((IndexedSprite) (Object) stackIn_207_0[stackIn_207_1 + stackIn_208_2]).draw(0, 0);
            }
            if (var8 == 4) {
              stackIn_212_0 = ArmourAssetsAndSpriteOutlines.field_r;
              stackIn_213_1 = (var7 != 0) ? 15 : 0;
              ((IndexedSprite) (Object) stackIn_212_0[stackIn_213_1 + 3 + var3]).draw(0, 0);
            }
            if (5 == var8) {
              stackIn_217_0 = ArmourAssetsAndSpriteOutlines.field_r;
              stackIn_217_1 = var3 + 4;
              stackIn_218_2 = (var7 != 0) ? 15 : 0;
              ((IndexedSprite) (Object) stackIn_217_0[stackIn_217_1 + stackIn_218_2]).draw(0, 0);
            }
            if (var8 == 6) {
              stackIn_223_0 = ArmourAssetsAndSpriteOutlines.field_r;
              stackIn_224_1 = (var7 != 0) ? 15 : 0;
              ((IndexedSprite) (Object) stackIn_223_0[stackIn_224_1 + var3 + 3]).copyFlippedHorizontal().draw(0, 0);
            }
            if (var8 == 7) {
              stackIn_228_0 = ArmourAssetsAndSpriteOutlines.field_r;
              stackIn_228_1 = 2;
              stackIn_228_2 = var3;
              stackIn_229_3 = (var7 == 0) ? 0 : 15;
              ((IndexedSprite) (Object) stackIn_228_0[stackIn_228_1 + (stackIn_228_2 + stackIn_229_3)]).copyFlippedHorizontal().draw(0, 0);
            }
          }
          if (2 == this.field_Z.field_m.field_f) {
            if (var8 == 0) {
              stackIn_234_0 = RadialSelectorRenderer.field_i;
              stackIn_234_1 = 1 + var3;
              stackIn_235_2 = (var7 == 0) ? 0 : 15;
              ((IndexedSprite) (Object) stackIn_234_0[stackIn_234_1 + stackIn_235_2]).copyFlippedHorizontal().draw(0, 0);
            }
            if (var8 == 1) {
              stackIn_240_0 = RadialSelectorRenderer.field_i;
              stackIn_240_1 = 0;
              stackIn_240_2 = var3;
              stackIn_241_3 = (var7 != 0) ? 15 : 0;
              ((IndexedSprite) (Object) stackIn_240_0[stackIn_240_1 + (stackIn_240_2 + stackIn_241_3)]).draw(0, 0);
            }
            if (var8 == 2) {
              stackIn_245_0 = RadialSelectorRenderer.field_i;
              stackIn_246_1 = (var7 != 0) ? 15 : 0;
              ((IndexedSprite) (Object) stackIn_245_0[stackIn_246_1 + (1 + var3)]).draw(0, 0);
            }
            if (var8 == 3) {
              stackIn_250_0 = RadialSelectorRenderer.field_i;
              stackIn_250_1 = 2 + var3;
              stackIn_251_2 = (var7 != 0) ? 15 : 0;
              ((IndexedSprite) (Object) stackIn_250_0[stackIn_250_1 + stackIn_251_2]).draw(0, 0);
            }
            if (var8 == 4) {
              stackIn_256_0 = RadialSelectorRenderer.field_i;
              stackIn_257_1 = (var7 == 0) ? 0 : 15;
              ((IndexedSprite) (Object) stackIn_256_0[stackIn_257_1 + (var3 + 3)]).draw(0, 0);
            }
            if (var8 == 5) {
              stackIn_262_0 = RadialSelectorRenderer.field_i;
              stackIn_262_1 = var3;
              stackIn_262_2 = 4;
              stackIn_263_3 = (var7 == 0) ? 0 : 15;
              ((IndexedSprite) (Object) stackIn_262_0[stackIn_262_1 + (stackIn_262_2 + stackIn_263_3)]).draw(0, 0);
            }
            if (var8 == 6) {
              stackIn_268_0 = RadialSelectorRenderer.field_i;
              stackIn_268_1 = 3;
              stackIn_268_2 = -var3;
              stackIn_269_3 = (var7 == 0) ? 0 : 15;
              ((IndexedSprite) (Object) stackIn_268_0[stackIn_268_1 - (stackIn_268_2 - stackIn_269_3)]).copyFlippedHorizontal().draw(0, 0);
            }
            if (7 == var8) {
              stackIn_274_0 = RadialSelectorRenderer.field_i;
              stackIn_275_1 = (var7 == 0) ? 0 : 15;
              ((IndexedSprite) (Object) stackIn_274_0[stackIn_275_1 + var3 + 2]).copyFlippedHorizontal().draw(0, 0);
            }
          }
          if (this.field_Z.field_m.field_f == 3) {
            if (var8 == 0) {
              stackIn_282_0 = ArmorSelection.field_c;
              stackIn_282_1 = var3;
              stackIn_282_2 = 1;
              stackIn_283_3 = (var7 != 0) ? 15 : 0;
              ((IndexedSprite) (Object) stackIn_282_0[stackIn_282_1 + (stackIn_282_2 + stackIn_283_3)]).copyFlippedHorizontal().draw(0, 0);
            }
            if (1 == var8) {
              stackIn_288_0 = ArmorSelection.field_c;
              stackIn_288_1 = var3 + 0;
              stackIn_289_2 = (var7 != 0) ? 15 : 0;
              ((IndexedSprite) (Object) stackIn_288_0[stackIn_288_1 + stackIn_289_2]).draw(0, 0);
            }
            if (var8 == 2) {
              stackIn_294_0 = ArmorSelection.field_c;
              stackIn_295_1 = (var7 == 0) ? 0 : 15;
              ((IndexedSprite) (Object) stackIn_294_0[stackIn_295_1 + var3 + 1]).draw(0, 0);
            }
            if (var8 == 3) {
              stackIn_299_0 = ArmorSelection.field_c;
              stackIn_300_1 = (var7 == 0) ? 0 : 15;
              ((IndexedSprite) (Object) stackIn_299_0[stackIn_300_1 + (2 + var3)]).draw(0, 0);
            }
            if (var8 == 4) {
              stackIn_305_0 = ArmorSelection.field_c;
              stackIn_306_1 = (var7 == 0) ? 0 : 15;
              ((IndexedSprite) (Object) stackIn_305_0[stackIn_306_1 + var3 + 3]).draw(0, 0);
            }
            if (5 == var8) {
              stackIn_311_0 = ArmorSelection.field_c;
              stackIn_311_1 = var3 + 4;
              stackIn_312_2 = (var7 == 0) ? 0 : 15;
              ((IndexedSprite) (Object) stackIn_311_0[stackIn_311_1 + stackIn_312_2]).draw(0, 0);
            }
            if (var8 == 6) {
              stackIn_317_0 = ArmorSelection.field_c;
              stackIn_317_1 = 3 + var3;
              stackIn_318_2 = (var7 != 0) ? 15 : 0;
              ((IndexedSprite) (Object) stackIn_317_0[stackIn_317_1 + stackIn_318_2]).copyFlippedHorizontal().draw(0, 0);
            }
            if (var8 == 7) {
              stackIn_323_0 = ArmorSelection.field_c;
              stackIn_324_1 = (var7 != 0) ? 15 : 0;
              ((IndexedSprite) (Object) stackIn_323_0[stackIn_324_1 + (var3 + 2)]).copyFlippedHorizontal().draw(0, 0);
            }
          }
          if (this.field_Z.field_b != null &&
            this.field_Z.field_b.field_g == 17) {
            if (var8 == 0) {
              stackIn_332_0 = TextFieldValidator.field_f;
              stackIn_333_1 = (var7 == 0) ? 0 : 5;
              ((IndexedSprite) (Object) stackIn_332_0[stackIn_333_1 + 1]).copyFlippedHorizontal().draw(0, 0);
            }
            if (1 == var8) {
              stackIn_337_0 = TextFieldValidator.field_f;
              stackIn_337_1 = 0;
              stackIn_338_2 = (var7 != 0) ? 5 : 0;
              ((IndexedSprite) (Object) stackIn_337_0[stackIn_337_1 + stackIn_338_2]).draw(0, 0);
            }
            if (2 == var8) {
              stackIn_343_0 = TextFieldValidator.field_f;
              stackIn_344_1 = (var7 == 0) ? 0 : 5;
              ((IndexedSprite) (Object) stackIn_343_0[stackIn_344_1 + 1]).draw(0, 0);
            }
            if (var8 == 3) {
              stackIn_348_0 = TextFieldValidator.field_f;
              stackIn_348_1 = 2;
              stackIn_349_2 = (var7 == 0) ? 0 : 5;
              ((IndexedSprite) (Object) stackIn_348_0[stackIn_348_1 + stackIn_349_2]).draw(0, 0);
            }
            if (7 == var8) {
              stackIn_353_0 = TextFieldValidator.field_f;
              stackIn_353_1 = 2;
              stackIn_354_2 = (var7 == 0) ? 0 : 5;
              ((IndexedSprite) (Object) stackIn_353_0[stackIn_353_1 + stackIn_354_2]).copyFlippedHorizontal().draw(0, 0);
            }
          }
        }
        if (var8 == 0) {
          IntegerRecordRequest.field_l[1 + 5 * this.field_nb.field_g].copyFlippedHorizontal().draw(0, var4);
        }
        if (var8 == 1) {
          IntegerRecordRequest.field_l[this.field_nb.field_g * 5].draw(0, var4);
        }
        if (2 == var8) {
          IntegerRecordRequest.field_l[5 * this.field_nb.field_g + 1].draw(0, var4);
        }
        if (var8 == 3) {
          IntegerRecordRequest.field_l[this.field_nb.field_g * 5 + 2].draw(0, var4);
        }
        if (var8 == 4) {
          IntegerRecordRequest.field_l[5 * this.field_nb.field_g + 3].draw(0, var4);
        }
        if (5 == var8) {
          IntegerRecordRequest.field_l[this.field_nb.field_g * 5 + 4].draw(0, var4);
        }
        var9Lifetime1 = 124 / ((13 - param0) / 46);
        if (var8 == 6) {
          IntegerRecordRequest.field_l[5 * this.field_nb.field_g + 3].copyFlippedHorizontal().draw(0, var4);
        }
        if (var8 == 7) {
          IntegerRecordRequest.field_l[5 * this.field_nb.field_g + 2].copyFlippedHorizontal().draw(0, var4);
        }
        if (this == this.tile.map.state.field_q) {
          NodeHashTableIterator.outlineSpriteMask((byte) -86, var12, 16777215);
          NodeHashTableIterator.outlineSpriteMask((byte) -86, var12, 8421504);
          NodeHashTableIterator.outlineSpriteMask((byte) -86, var12, 4210752);
        }
        if (this.field_F == IntrusiveNode.field_c &&
          this.field_H == AccountCreationAndTokenLogin.field_a &&
          LoginMethodCode.field_d == this.field_E) {
          if (this.field_Z != null) {
            NodeHashTableIterator.outlineSpriteMask((byte) -86, var12, 255);
            NodeHashTableIterator.outlineSpriteMask((byte) -86, var12, 128);
            NodeHashTableIterator.outlineSpriteMask((byte) -86, var12, 64);
            if (var10 != 0) {
              NodeHashTableIterator.outlineSpriteMask((byte) -86, var12, 65280);
              NodeHashTableIterator.outlineSpriteMask((byte) -86, var12, 32768);
              NodeHashTableIterator.outlineSpriteMask((byte) -86, var12, 16384);
            }
          } else {
            NodeHashTableIterator.outlineSpriteMask((byte) -86, var12, 65280);
            NodeHashTableIterator.outlineSpriteMask((byte) -86, var12, 32768);
            NodeHashTableIterator.outlineSpriteMask((byte) -86, var12, 16384);
          }
        }
        DequeCursor.field_f.setAsRasterTarget(0);
        return var12;
    }

    private final void spawnEquipmentProjectile(int param0, byte param1) {
        double var4;
        double var6;
        double var8;
        int var10;
        int var11;
        Object var12;
        double var13;
        double var15;
        double var17;
        double var19;
        double var21;
        double var23;
        double var25;
        int var27;
        double var28;
        double var30;
        double var32;
        int var34;
        int var35;
        int var36;
        BattleProjectile var37;
        BattleProjectile var38;
        double var15Lifetime1;
        double var23Lifetime1;
        double var25Lifetime1;
        var37 = new BattleProjectile(this.tile.map.state);
        var38 = var37;
        this.field_gb = this.field_H;
        this.field_h = true;
        this.field_i = this.field_F;
        this.field_R = this.field_E;
        var4 = 1.04;
        if (0 == EquipmentCatalog.field_c[param0].field_c) {
          var4 = var4 / 16.0;
        }
        if (EquipmentCatalog.field_c[param0].field_c == 1) {
          var4 = var4 / 6.0;
        }
        if (2 == EquipmentCatalog.field_c[param0].field_c) {
          var4 = 0.0;
        }
        if (3 == EquipmentCatalog.field_c[param0].field_c) {
          var4 = var4 / 4.0;
        }
        if (4 == EquipmentCatalog.field_c[param0].field_c) {
          var4 = var4 / 16.0;
        }
        if (EquipmentCatalog.field_c[param0].field_c == 5) {
          var4 = var4 / 6.0;
        }
        var6 = (double)((this.field_X - this.field_F) * 100);
        var8 = (double)(100 * (-this.field_H + this.field_n));
        var10 = 100 * this.field_E + 87;
        if (this.field_B == 1 &&
          this.canCrouchInCover((byte) -89) &&
          this.field_N == this.field_E) {
          var10 = 66 + this.field_E * 100;
        }
        if (param0 == 0 ||
          param0 == 8 ||
          12 == param0 ||
          param0 == 3) {
          var10 = 75 + 100 * this.field_E;
          if (this.field_B == 1 &&
            this.canCrouchInCover((byte) -68) &&
            this.field_E == this.field_N) {
            var10 = 52 + 100 * this.field_E;
          }
        }
        if (param0 == 6 ||
          param0 == 14 ||
          15 == param0) {
          var10 = 54 + 100 * this.field_E;
        }
        if (this.field_N < this.field_E) {
          var10 = 87 + this.field_E * 100;
        }
        if (null != this.tile.field_C &&
          this.tile.field_C.field_v == 5) {
          var10 += 25;
        }
        var11 = 100 * this.field_N;
        var12 = null;
        if (null != this.tile.map.getTileAtLayer(-66, this.field_n, this.field_N, this.field_X)) {
          var12 = this.tile.map.getTileAtLayer(108, this.field_n, this.field_N, this.field_X).unit;
        }
        if (var12 != null) {
          var11 = 100 * ((BattleUnit) (var12)).field_E + 70;
          if (((BattleUnit) (var12)).field_E < this.field_E) {
            var11 = ((BattleUnit) (var12)).field_E * 100 + 55;
          }
          if (((BattleUnit) (var12)).field_E > this.field_E) {
            var11 = 85 + 100 * ((BattleUnit) (var12)).field_E;
          }
        }
        var13 = (double)(var11 - var10);
        var15 = Math.sqrt(var8 * var8 + var6 * var6 + var13 * var13);
        var17 = var15;
        if (var15 < 1.0) {
          var15 = 1.0;
        }
        var8 = var8 / var15;
        var13 = var13 / var15;
        var6 = var6 / var15;
        var19 = 25.0;
        var21 = 0.0;
        if (var4 != 0.0) {
          var23 = 1250.0;
          var25 = -(var15 * (var15 * (var4 * 16.0 * var4))) + var23 * 16.0 * var23;
          if (!(var25 > 0.0)) {
            var19 = Math.sqrt(var23 / 2.0);
            var21 = var19;
            if (Terraphoenix.field_V != 0) {
              var19 = Math.sqrt((Math.sqrt(var25) + var23 * 4.0) / 8.0);
              var21 = Math.sqrt((4.0 * var23 - Math.sqrt(var25)) / 8.0);
            }
          } else {
            var19 = Math.sqrt((Math.sqrt(var25) + var23 * 4.0) / 8.0);
            var21 = Math.sqrt((4.0 * var23 - Math.sqrt(var25)) / 8.0);
          }
        }
        var23Lifetime1 = this.computeWeaponAccuracy(false);
        var25Lifetime1 = -Math.sqrt((double)this.field_y * var23Lifetime1) + 100.0;
        if (5.0 > var25Lifetime1) {
          var25Lifetime1 = 5.0;
        }
        var27 = -36 % ((-79 - param1) / 32);
        var28 = 0.5 * (Math.random() * var25Lifetime1 - var25Lifetime1 / 2.0);
        var30 = (-(var25Lifetime1 / 2.0) + Math.random() * var25Lifetime1) * 0.5;
        var32 = 100.0;
        var15Lifetime1 = Math.sqrt(var28 * var28 + var30 * var30 + var32 * var32);
        var28 = var28 / var15Lifetime1;
        var30 = var30 / var15Lifetime1;
        var32 = var32 / var15Lifetime1;
        var34 = 20;
        if (0 == param0) {
          var34 = 20;
        }
        if (1 == param0) {
          var34 = 32;
        }
        if (param0 == 2) {
          var34 = 40;
        }
        if (param0 == 3) {
          var34 = 28;
        }
        if (param0 == 4) {
          var34 = 36;
        }
        if (param0 == 6) {
          var34 = 34;
        }
        if (param0 == 7) {
          var34 = 40;
        }
        if (param0 == 8) {
          var34 = 20;
        }
        if (9 == param0) {
          var34 = 33;
        }
        if (param0 == 10) {
          var34 = 35;
        }
        if (12 == param0) {
          var34 = 24;
        }
        if (param0 == 13) {
          var34 = 40;
        }
        if (param0 == 14) {
          var34 = 51;
        }
        if (param0 == 15) {
          var34 = 46;
        }
        if (param0 == 16) {
          var34 = 39;
        }
        if (param0 == 18) {
          var34 = 45;
        }
        var34 += 12;
        var34 = (int)((double)(var34 * 100) / Math.sqrt(2048.0));
        var37.field_o = EquipmentCatalog.field_c[param0].field_l;
        var37.field_s = EquipmentCatalog.field_c[param0].field_c;
        var38.field_b = var19 * (var28 * var6 + var32 * var8 - var30 * var13);
        var38.field_c = this.field_F;
        var38.field_m = this.field_H;
        var38.field_k = (var6 * var30 - var28 * var8 + var13 * var32) * var19 + var21;
        var38.field_i = var19 * (var30 * var8 + var32 * var6 + var13 * var28);
        var38.field_x = this.field_E;
        var35 = 0;
        var36 = 1;
        if (this.field_U == 0) {
          var35 = 1;
          var36 = 0;
        }
        if (this.field_U == 1) {
          var36 = 1;
          var35 = 1;
        }
        if (this.field_U == 2) {
          var35 = 0;
          var36 = 1;
        }
        if (this.field_U == 3) {
          var35 = -1;
          var36 = 1;
        }
        if (this.field_U == 4) {
          var36 = 0;
          var35 = -1;
        }
        if (5 == this.field_U) {
          var36 = -1;
          var35 = -1;
        }
        if (this.field_U == 6) {
          var35 = 0;
          var36 = -1;
        }
        if (this.field_U == 7) {
          var36 = -1;
          var35 = 1;
        }
        boolean decompiledFrameRemainder0 = true;
        var38.field_y = (double)var35 / Math.sqrt((double)(var35 * var35 + var36 * var36)) * (double)var34;
        var38.field_p = (double)var36 / Math.sqrt((double)(var35 * var35 + var36 * var36)) * (double)var34;
        var38.field_a = (int)(var17 / var19);
        var38.field_t = (double)(-(this.field_E * 100) + var10);
        var38.field_e = this.field_Z;
        var38.field_g.addActiveProjectile(var38, -51);
        if (0 != var38.field_s) {
          if (2 != var38.field_s) {
            if (var38.field_s != 4) {
              var38.advanceProjectile((byte) 11);
              decompiledFrameRemainder0 = false;
            }
            else {
              if (-50.0 >= var38.field_y &&
                (this.tile.field_e & 1) == 1) {
                var38.field_d = 5;
              }
            }
          } else {
            if (-50.0 >= var38.field_y &&
              (this.tile.field_e & 1) == 1) {
              var38.field_d = 5;
            }
          }
        } else {
          if (-50.0 >= var38.field_y &&
            (this.tile.field_e & 1) == 1) {
            var38.field_d = 5;
          }
        }
        if (decompiledFrameRemainder0) {
          if (-50.0 >= var38.field_p &&
            (this.tile.field_e & 2) == 2) {
            var38.field_d = 5;
          }
          if (var38.field_y >= 50.0 &&
            4 == (this.tile.field_e & 4)) {
            var38.field_d = 5;
          }
          if (50.0 <= var38.field_p &&
            (8 & this.tile.field_e) == 8) {
            var38.field_d = 5;
          }
          var38.advanceProjectile((byte) 11);
        }

    }

    private final Sprite buildEnemyUnitSprite(int param0) {
        Sprite var2;
        int var3;
        int var4;
        int var5;
        int var6;
        Sprite var7;
        int var8;
        var8 = Terraphoenix.field_V;
        var2 = GameShell.field_p;
        var3 = 0;
        if (this.field_t == 2) {
          var3 = 5;
        }
        var4 = 0;
        if (4 == this.field_t) {
          var3 = 15;
        }
        if (this.field_t == 5 ||
          this.field_t == 6) {
          var3 = 10;
        }
        if (6 == this.field_t) {
          var3 = 20;
        }
        var5 = 0;
        var6 = 0;
        if (this.field_U == 0) {
          var6 = 1;
          var5 = 1;
        }
        if (1 == this.field_U) {
          var6 = 0;
          var5 = 0;
        }
        if (2 == this.field_U) {
          var5 = 1;
          var6 = 0;
        }
        if (this.field_U == 3) {
          var5 = 2;
          var6 = 0;
        }
        if (this.field_U == 4) {
          var6 = 0;
          var5 = 3;
        }
        if (5 == this.field_U) {
          var6 = 0;
          var5 = 4;
        }
        if (6 == this.field_U) {
          var5 = 3;
          var6 = 1;
        }
        if (7 == this.field_U) {
          var5 = 2;
          var6 = 1;
        }
        if (this.field_U == 5) {
          GrowableIntArray.field_i[5 * this.field_nb.field_g + 4].draw(0, var4);
        }
        regionExit1: {
          if (!this.field_S) {
            field_M[var3 + var5].draw(0, 0);
            if (var8 == 0) {
              break regionExit1;
            }
          }
          if (this.field_d == 0 ||
            this.field_d == 1) {
            switch (var3) {
              case 0:
                FullscreenStatusDialog.field_W[this.field_e + 4 * var5].draw(-(FullscreenStatusDialog.field_W[0].field_f / 2) + 53, 77 - FullscreenStatusDialog.field_W[0].field_i);
                break;
              case 5:
                HighscorePlayerEntry.field_e[4 * var5 + this.field_e].draw(53 - FullscreenStatusDialog.field_W[0].field_f / 2, 77 - FullscreenStatusDialog.field_W[0].field_i);
                break;
              case 10:
                FullscreenStatusDialog.field_W[20 + this.field_e + var5 * 4].draw(53 - FullscreenStatusDialog.field_W[0].field_f / 2, -FullscreenStatusDialog.field_W[0].field_i + 77);
                break;
              case 15:
                HighscorePlayerEntry.field_e[this.field_e + 4 * var5 + 20].draw(53 - FullscreenStatusDialog.field_W[0].field_f / 2, 77 - FullscreenStatusDialog.field_W[0].field_i);
              default:
                break regionExit1;
              case 20:
                FullscreenStatusDialog.field_W[4 * var5 + this.field_e + 20].draw(53 - FullscreenStatusDialog.field_W[0].field_f / 2, -FullscreenStatusDialog.field_W[0].field_i + 77);
                if (var8 == 0) {
                  break regionExit1;
                }
                break;
            }
          }
          if (5 == this.field_d) {
            var5 = 0;
            if (this.field_A > 15) {
              var5 = 1;
            }
            if (this.field_A > 30) {
              var5 = 2;
            }
            switch (var3) {
              case 0:
                AdminCheatOverlay.field_a[8 + var5].draw(13, -6);
                break;
              case 5:
                AdminCheatOverlay.field_a[var5].draw(13, -6);
                break;
              case 10:
                AdminCheatOverlay.field_a[var5 + 12].draw(13, -6);
                break;
              case 15:
                AdminCheatOverlay.field_a[4 + var5].draw(13, -6);
              default:
                break regionExit1;
              case 20:
                AdminCheatOverlay.field_a[var5 + 12].draw(13, -6);
                if (var8 == 0) {
                  break regionExit1;
                }
                break;
            }
          }
          field_M[var3 + var5].draw(0, 0);
        }
        if (var6 != 0) {
          var7 = GameShell.field_p.copyMirroredHorizontally();
          var7.drawOpaque(0, 0);
        }
        if (this.field_U != 5 &&
          this.field_F == IntrusiveNode.field_c &&
          this.field_H == AccountCreationAndTokenLogin.field_a &&
          this.field_E == LoginMethodCode.field_d) {
          NodeHashTableIterator.outlineSpriteMask((byte) -86, GameShell.field_p, 16711680);
          NodeHashTableIterator.outlineSpriteMask((byte) -86, GameShell.field_p, 8388608);
          NodeHashTableIterator.outlineSpriteMask((byte) -86, GameShell.field_p, 4194304);
        }
        if (this.field_U == 0) {
          GrowableIntArray.field_i[1 + 5 * this.field_nb.field_g].drawFlippedHorizontal(0, var4);
        }
        if (this.field_U == 1) {
          GrowableIntArray.field_i[5 * this.field_nb.field_g].draw(0, var4);
        }
        if (param0 == this.field_U) {
          GrowableIntArray.field_i[this.field_nb.field_g * 5 + 1].draw(0, var4);
        }
        if (this.field_U == 3) {
          GrowableIntArray.field_i[2 + this.field_nb.field_g * 5].draw(0, var4);
        }
        if (this.field_U == 4) {
          GrowableIntArray.field_i[3 + this.field_nb.field_g * 5].draw(0, var4);
        }
        if (this.field_U == 6) {
          GrowableIntArray.field_i[5 * this.field_nb.field_g + 3].drawFlippedHorizontal(0, var4);
        }
        if (7 == this.field_U) {
          GrowableIntArray.field_i[5 * this.field_nb.field_g + 2].drawFlippedHorizontal(0, var4);
        }
        DequeCursor.field_f.setAsRasterTarget(param0 - 2);
        return var2;
    }

    final int getCollisionHalfWidth(int param0) {
        int var2 = 86 / ((-83 - param0) / 43);
        return 35;
    }

    final boolean canCrouchInCover(byte param0) {
        boolean stackIn_29_0 = false;
        int var2;
        if (null != this.field_nb && (this.field_nb.field_g == 6 ||
          this.field_nb.field_g == 14 ||
          this.field_nb.field_g == 15)) {
          return false;
        }
        if (1 == this.field_t) {
          return false;
        }
        if (2 == this.field_t) {
          return false;
        }
        if (this.field_t == 3) {
          return false;
        }
        if (this.field_t == 5) {
          return false;
        }
        if (this.field_t == 6) {
          return false;
        }
        if (this.field_t == 4) {
          return false;
        }
        var2 = -92 % ((2 - param0) / 62);
        if (this.field_B == 0) {
          return false;
        }
        if (this.tile == null) {
          return false;
        }
        stackIn_29_0 = !(this.tile.field_e < 16) || !(this.tile.field_v < 1);
        return stackIn_29_0;
    }

    private final Sprite buildZombieSprite(int param0) {
        Sprite var2;
        int var3;
        int var4;
        int var5;
        boolean decompiledFrameRemainder0 = true;
        var5 = Terraphoenix.field_V;
        var3 = this.field_x;
        var2 = GameShell.field_p;
        if (this.field_S) {
          if (1 != this.field_d) {
            if (this.field_d != 0) {
              if (this.field_d != 5) {
                if (this.field_U == 0) {
                  SquadInventory.field_e[this.field_e + 4].drawFlippedHorizontal(0, 0);
                }
                if (this.field_U == 1) {
                  SquadInventory.field_e[this.field_e + 0].drawOpaque(0, 0);
                }
                if (2 == this.field_U) {
                  SquadInventory.field_e[4 + this.field_e].drawOpaque(0, 0);
                }
                if (3 == this.field_U) {
                  SquadInventory.field_e[this.field_e + 8].drawOpaque(0, 0);
                }
                if (this.field_U == 4) {
                  SquadInventory.field_e[12 + this.field_e].drawOpaque(0, 0);
                }
                if (5 == this.field_U) {
                  SquadInventory.field_e[this.field_e + 16].drawOpaque(0, 0);
                }
                if (this.field_U == 6) {
                  SquadInventory.field_e[12 + this.field_e].drawFlippedHorizontal(0, 0);
                }
                decompiledFrameRemainder0 = (7 == this.field_U);
                if (decompiledFrameRemainder0) {
                  SquadInventory.field_e[this.field_e + 8].drawFlippedHorizontal(0, 0);
                  decompiledFrameRemainder0 = (var5 != 0);
                }
              }
              if (decompiledFrameRemainder0) {
                var4 = 0;
                if (this.field_A > 15) {
                  var4 = 1;
                }
                if (30 < this.field_A) {
                  var4 = 2;
                }
                ProxyAuthenticationRequiredException.field_h[var4].drawTinted(13, -6, var3);
                decompiledFrameRemainder0 = (var5 != 0);
              }
            }
            if (decompiledFrameRemainder0) {
              if (0 == this.field_U) {
                SquadInventory.field_e[24 + this.field_e].drawFlippedHorizontal(0, 0);
              }
              if (this.field_U == 1) {
                SquadInventory.field_e[20 + this.field_e].drawOpaque(0, 0);
              }
              if (2 == this.field_U) {
                SquadInventory.field_e[24 + this.field_e].drawOpaque(0, 0);
              }
              if (this.field_U == 3) {
                SquadInventory.field_e[this.field_e + 28].drawOpaque(0, 0);
              }
              if (this.field_U == 4) {
                SquadInventory.field_e[this.field_e + 32].drawOpaque(0, 0);
              }
              if (5 == this.field_U) {
                SquadInventory.field_e[36 + this.field_e].drawOpaque(0, 0);
              }
              if (this.field_U == 6) {
                SquadInventory.field_e[32 + this.field_e].drawFlippedHorizontal(0, 0);
              }
              decompiledFrameRemainder0 = (this.field_U == 7);
              if (decompiledFrameRemainder0) {
                SquadInventory.field_e[28 + this.field_e].drawFlippedHorizontal(0, 0);
                decompiledFrameRemainder0 = (var5 != 0);
              }
            }
          }
          if (decompiledFrameRemainder0) {
            if (this.field_U == 0) {
              SquadInventory.field_e[4 + this.field_e].drawFlippedHorizontal(0, 0);
            }
            if (this.field_U == 1) {
              SquadInventory.field_e[this.field_e + 0].drawOpaque(0, 0);
            }
            if (this.field_U == 2) {
              SquadInventory.field_e[4 + this.field_e].drawOpaque(0, 0);
            }
            if (this.field_U == 3) {
              SquadInventory.field_e[this.field_e + 8].drawOpaque(0, 0);
            }
            if (this.field_U == 4) {
              SquadInventory.field_e[12 + this.field_e].drawOpaque(0, 0);
            }
            if (5 == this.field_U) {
              SquadInventory.field_e[this.field_e + 16].drawOpaque(0, 0);
            }
            if (6 == this.field_U) {
              SquadInventory.field_e[12 + this.field_e].drawFlippedHorizontal(0, 0);
            }
            decompiledFrameRemainder0 = (7 == this.field_U);
            if (decompiledFrameRemainder0) {
              SquadInventory.field_e[8 + this.field_e].drawFlippedHorizontal(0, 0);
              decompiledFrameRemainder0 = (var5 != 0);
            }
          }
        }
        if (decompiledFrameRemainder0) {
          if (this.field_U == 0) {
            SquadInventory.field_e[this.field_e + 4].drawFlippedHorizontal(0, 0);
          }
          if (this.field_U == 1) {
            SquadInventory.field_e[0 + this.field_e].drawOpaque(0, 0);
          }
          if (this.field_U == 2) {
            SquadInventory.field_e[this.field_e + 4].drawOpaque(0, 0);
          }
          if (3 == this.field_U) {
            SquadInventory.field_e[8 + this.field_e].drawOpaque(0, 0);
          }
          if (4 == this.field_U) {
            SquadInventory.field_e[this.field_e + 12].drawOpaque(0, 0);
          }
          if (this.field_U == 5) {
            SquadInventory.field_e[this.field_e + 16].drawOpaque(0, 0);
          }
          if (this.field_U == 6) {
            SquadInventory.field_e[12 + this.field_e].drawFlippedHorizontal(0, 0);
          }
          if (this.field_U == 7) {
            SquadInventory.field_e[8 + this.field_e].drawFlippedHorizontal(0, 0);
          }
        }
        if (param0 != 32) {
          this.reserveReactionActionPoints(93);
        }
        if (IntrusiveNode.field_c == this.field_F &&
          this.field_H == AccountCreationAndTokenLogin.field_a &&
          LoginMethodCode.field_d == this.field_E) {
          NodeHashTableIterator.outlineSpriteMask((byte) -86, GameShell.field_p, 16711680);
          NodeHashTableIterator.outlineSpriteMask((byte) -86, GameShell.field_p, 8388608);
          NodeHashTableIterator.outlineSpriteMask((byte) -86, GameShell.field_p, 4194304);
        }
        this.drawTintedUnitSprite(var3, 0, param0 + 25285, GameShell.field_p, 0);
        DequeCursor.field_f.setAsRasterTarget(0);
        return var2;
    }

    final void applyDamage(byte param0, int param1) {
        this.applyArmorAndHealthDamage((byte) 123, param1, 0);
        if (param0 >= -8) {
          this.advanceUnitAction(false, (byte) -84);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_lb = null;
        field_kb = null;
        field_j = null;
        field_bb = null;
        if (param0 == 1) {
          field_o = null;
          field_O = null;
          field_Q = null;
          field_M = null;
          return;
        }
    }

    private final void executeThrow(int param0) {
        if (this.field_Z != null) {
          this.tile.map.state.client.field_Ab = false;
          this.tile.map.state.client.field_H = false;
        }
        if (!this.tile.map.hasTileLineOfSight(this.field_E, this.field_H, this.field_N, this.field_X, -17402, this.field_F, this.field_n)) {
          this.spawnLobbedProjectile((byte) -11);
        } else {
          this.spawnEquipmentProjectile(this.field_b.field_g, (byte) 73);
          if (Terraphoenix.field_V != 0) {
            this.spawnLobbedProjectile((byte) -11);
          }
        }
        this.field_b.field_d = this.field_b.field_d - 1;
        if (param0 != 6) {
          this.field_q = -127;
        }
        MusicPatch.playIndexedSoundEffectWithIntGuard(59, EquipmentCatalog.field_c[this.field_b.field_g].field_a);
        if (this.field_b.field_d <= 0) {
          this.field_b = null;
        }
    }

    private final Sprite buildGruntSprite(boolean param0) {
        IndexedSprite[] stackIn_28_0 = null;
        int stackIn_30_1 = 0;
        IndexedSprite[] stackIn_36_0 = null;
        int stackIn_36_1 = 0;
        int stackIn_38_2 = 0;
        IndexedSprite[] stackIn_43_0 = null;
        int stackIn_43_1 = 0;
        int stackIn_43_2 = 0;
        int stackIn_45_3;
        IndexedSprite[] stackIn_51_0 = null;
        int stackIn_52_1 = 0;
        IndexedSprite[] stackIn_58_0 = null;
        int stackIn_58_1 = 0;
        int stackIn_58_2 = 0;
        int stackIn_60_3;
        IndexedSprite[] stackIn_66_0 = null;
        int stackIn_68_1 = 0;
        IndexedSprite[] stackIn_73_0 = null;
        int stackIn_73_1 = 0;
        int stackIn_73_2 = 0;
        int stackIn_75_3;
        IndexedSprite[] stackIn_81_0 = null;
        int stackIn_81_1 = 0;
        int stackIn_83_2 = 0;
        IndexedSprite[] stackIn_92_0 = null;
        int stackIn_92_1 = 0;
        int stackIn_94_2 = 0;
        IndexedSprite[] stackIn_99_0 = null;
        int stackIn_99_1 = 0;
        int stackIn_100_2 = 0;
        IndexedSprite[] stackIn_105_0 = null;
        int stackIn_105_1 = 0;
        int stackIn_106_2 = 0;
        IndexedSprite[] stackIn_111_0 = null;
        int stackIn_111_1 = 0;
        int stackIn_113_2 = 0;
        IndexedSprite[] stackIn_119_0 = null;
        int stackIn_119_1 = 0;
        int stackIn_119_2 = 0;
        int stackIn_120_3;
        IndexedSprite[] stackIn_125_0 = null;
        int stackIn_125_1 = 0;
        int stackIn_125_2 = 0;
        int stackIn_127_3;
        IndexedSprite[] stackIn_133_0 = null;
        int stackIn_133_1 = 0;
        int stackIn_133_2 = 0;
        int stackIn_135_3;
        IndexedSprite[] stackIn_141_0 = null;
        int stackIn_141_1 = 0;
        int stackIn_141_2 = 0;
        int stackIn_143_3 = 0;
        Sprite var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        boolean decompiledFrameRemainder0 = true;
        var8 = Terraphoenix.field_V;
        var3 = 5;
        var4 = 0;
        if (0 == this.field_nb.field_g ||
          this.field_nb.field_g == 3 ||
          this.field_nb.field_g == 8 ||
          this.field_nb.field_g == 12) {
          var3 = 0;
          decompiledFrameRemainder0 = (this.field_B == 1);
          if ((decompiledFrameRemainder0) &&
            (decompiledFrameRemainder0 = !(!this.canCrouchInCover((byte) 110)))) {
            var4 = 11;
            decompiledFrameRemainder0 = (var8 != 0);
          }
        }
        if (decompiledFrameRemainder0) {
          if (this.field_nb.field_g != 4 &&
            18 != this.field_nb.field_g) {
            if (1 == this.field_B &&
              this.canCrouchInCover((byte) 75)) {
              var4 = 11;
              if (var8 != 0) {
                if (this.field_B == 1 &&
                  this.canCrouchInCover((byte) -78)) {
                  var4 = 11;
                }
                var3 = 10;
              }
            }
          } else {
            if (this.field_B == 1 &&
              this.canCrouchInCover((byte) -78)) {
              var4 = 11;
            }
            var3 = 10;
          }
        }
        var5 = this.field_x;
        if (param0) {
          field_O = (byte[]) null;
        }
        regionExit1: {
          var2 = GameShell.field_p;
          var6 = this.field_U;
          if (!this.field_S) {
            if (this.field_U == 0) {
              stackIn_28_0 = ModalDialogHost.field_N;
              if (this.field_B == 1 &&
                this.canCrouchInCover((byte) 67)) {
                stackIn_30_1 = 15;
              } else {
                stackIn_30_1 = 0;
              }
              ((IndexedSprite) (Object) stackIn_28_0[stackIn_30_1 + (1 + var3)]).drawFlippedHorizontal(0, 0);
            }
            if (this.field_U == 1) {
              stackIn_36_0 = ModalDialogHost.field_N;
              stackIn_36_1 = 0 + var3;
              if (this.field_B == 1 &&
                this.canCrouchInCover((byte) 89)) {
                stackIn_38_2 = 15;
              } else {
                stackIn_38_2 = 0;
              }
              ((IndexedSprite) (Object) stackIn_36_0[stackIn_36_1 + stackIn_38_2]).drawOpaque(0, 0);
            }
            if (this.field_U == 2) {
              stackIn_43_0 = ModalDialogHost.field_N;
              stackIn_43_1 = var3;
              stackIn_43_2 = 1;
              if (1 == this.field_B &&
                this.canCrouchInCover((byte) 90)) {
                stackIn_45_3 = 15;
              } else {
                stackIn_45_3 = 0;
              }
              ((IndexedSprite) (Object) stackIn_43_0[stackIn_43_1 + (stackIn_43_2 + stackIn_45_3)]).drawOpaque(0, 0);
            }
            if (this.field_U == 3) {
              stackIn_51_0 = ModalDialogHost.field_N;
              if (this.field_B == 1 &&
                this.canCrouchInCover((byte) 76)) {
                stackIn_52_1 = 15;
              } else {
                stackIn_52_1 = 0;
              }
              ((IndexedSprite) (Object) stackIn_51_0[stackIn_52_1 + (2 + var3)]).drawOpaque(0, 0);
            }
            if (this.field_U == 4) {
              stackIn_58_0 = ModalDialogHost.field_N;
              stackIn_58_1 = var3;
              stackIn_58_2 = 3;
              if (1 == this.field_B &&
                this.canCrouchInCover((byte) -111)) {
                stackIn_60_3 = 15;
              } else {
                stackIn_60_3 = 0;
              }
              ((IndexedSprite) (Object) stackIn_58_0[stackIn_58_1 + (stackIn_58_2 + stackIn_60_3)]).drawOpaque(0, 0);
            }
            if (this.field_U == 5) {
              stackIn_66_0 = ModalDialogHost.field_N;
              if (this.field_B == 1 &&
                this.canCrouchInCover((byte) -120)) {
                stackIn_68_1 = 15;
              } else {
                stackIn_68_1 = 0;
              }
              ((IndexedSprite) (Object) stackIn_66_0[stackIn_68_1 + 4 + var3]).drawOpaque(0, 0);
            }
            if (6 == this.field_U) {
              stackIn_73_0 = ModalDialogHost.field_N;
              stackIn_73_1 = var3;
              stackIn_73_2 = 3;
              if (1 == this.field_B &&
                this.canCrouchInCover((byte) -72)) {
                stackIn_75_3 = 15;
              } else {
                stackIn_75_3 = 0;
              }
              ((IndexedSprite) (Object) stackIn_73_0[stackIn_73_1 + (stackIn_73_2 + stackIn_75_3)]).drawFlippedHorizontal(0, 0);
            }
            if (this.field_U != 7) {
              break regionExit1;
            }
            stackIn_81_0 = ModalDialogHost.field_N;
            stackIn_81_1 = var3 + 2;
            if (this.field_B == 1 &&
              this.canCrouchInCover((byte) 111)) {
              stackIn_83_2 = 15;
            } else {
              stackIn_83_2 = 0;
            }
            ((IndexedSprite) (Object) stackIn_81_0[stackIn_81_1 + stackIn_83_2]).drawFlippedHorizontal(0, 0);
            if (var8 == 0) {
              break regionExit1;
            }
          }
          if (this.field_d != 1) {
            if (this.field_d != 0) {
              if (this.field_d != 5) {
                if (0 == this.field_U) {
                  stackIn_92_0 = ModalDialogHost.field_N;
                  stackIn_92_1 = var3 + 1;
                  if (this.field_B == 1 &&
                    this.canCrouchInCover((byte) -64)) {
                    stackIn_94_2 = 15;
                  } else {
                    stackIn_94_2 = 0;
                  }
                  ((IndexedSprite) (Object) stackIn_92_0[stackIn_92_1 + stackIn_94_2]).drawFlippedHorizontal(0, 0);
                }
                if (1 == this.field_U) {
                  stackIn_99_0 = ModalDialogHost.field_N;
                  stackIn_99_1 = var3 + 0;
                  if (this.field_B == 1 &&
                    this.canCrouchInCover((byte) -115)) {
                    stackIn_100_2 = 15;
                  } else {
                    stackIn_100_2 = 0;
                  }
                  ((IndexedSprite) (Object) stackIn_99_0[stackIn_99_1 + stackIn_100_2]).drawOpaque(0, 0);
                }
                if (this.field_U == 2) {
                  stackIn_105_0 = ModalDialogHost.field_N;
                  stackIn_105_1 = 1 + var3;
                  if (this.field_B == 1 &&
                    this.canCrouchInCover((byte) -72)) {
                    stackIn_106_2 = 15;
                  } else {
                    stackIn_106_2 = 0;
                  }
                  ((IndexedSprite) (Object) stackIn_105_0[stackIn_105_1 + stackIn_106_2]).drawOpaque(0, 0);
                }
                if (this.field_U == 3) {
                  stackIn_111_0 = ModalDialogHost.field_N;
                  stackIn_111_1 = var3 + 2;
                  if (this.field_B == 1 &&
                    this.canCrouchInCover((byte) -114)) {
                    stackIn_113_2 = 15;
                  } else {
                    stackIn_113_2 = 0;
                  }
                  ((IndexedSprite) (Object) stackIn_111_0[stackIn_111_1 + stackIn_113_2]).drawOpaque(0, 0);
                }
                if (this.field_U == 4) {
                  stackIn_119_0 = ModalDialogHost.field_N;
                  stackIn_119_1 = 3;
                  stackIn_119_2 = -var3;
                  if (1 == this.field_B &&
                    this.canCrouchInCover((byte) -79)) {
                    stackIn_120_3 = 15;
                  } else {
                    stackIn_120_3 = 0;
                  }
                  ((IndexedSprite) (Object) stackIn_119_0[stackIn_119_1 - (stackIn_119_2 - stackIn_120_3)]).drawOpaque(0, 0);
                }
                if (this.field_U == 5) {
                  stackIn_125_0 = ModalDialogHost.field_N;
                  stackIn_125_1 = 4;
                  stackIn_125_2 = -var3;
                  if (1 == this.field_B &&
                    this.canCrouchInCover((byte) 69)) {
                    stackIn_127_3 = 15;
                  } else {
                    stackIn_127_3 = 0;
                  }
                  ((IndexedSprite) (Object) stackIn_125_0[stackIn_125_1 - (stackIn_125_2 - stackIn_127_3)]).drawOpaque(0, 0);
                }
                if (6 == this.field_U) {
                  stackIn_133_0 = ModalDialogHost.field_N;
                  stackIn_133_1 = 3;
                  stackIn_133_2 = var3;
                  if (this.field_B == 1 &&
                    this.canCrouchInCover((byte) -122)) {
                    stackIn_135_3 = 15;
                  } else {
                    stackIn_135_3 = 0;
                  }
                  ((IndexedSprite) (Object) stackIn_133_0[stackIn_133_1 + (stackIn_133_2 + stackIn_135_3)]).drawFlippedHorizontal(0, 0);
                }
                if (this.field_U != 7) {
                  break regionExit1;
                }
                stackIn_141_0 = ModalDialogHost.field_N;
                stackIn_141_1 = var3;
                stackIn_141_2 = 2;
                if (1 == this.field_B &&
                  this.canCrouchInCover((byte) 125)) {
                  stackIn_143_3 = 15;
                } else {
                  stackIn_143_3 = 0;
                }
                ((IndexedSprite) (Object) stackIn_141_0[stackIn_141_1 + (stackIn_141_2 + stackIn_143_3)]).drawFlippedHorizontal(0, 0);
                if (var8 == 0) {
                  break regionExit1;
                }
              }
              var6 = -1;
              var7 = 0;
              if (this.field_A > 15) {
                var7 = 1;
              }
              if (this.field_A > 30) {
                var7 = 2;
              }
              if (var3 == 0) {
                KeyboardState.field_e[4 + var7].drawTinted(13, -6, var5);
              }
              if (var3 == 5) {
                KeyboardState.field_e[8 + var7].drawTinted(13, -6, var5);
              }
              if (var3 == 10) {
                KeyboardState.field_e[12 + var7].drawTinted(13, -6, var5);
              }
              if (var8 == 0) {
                break regionExit1;
              }
            }
            if (var3 == 5) {
              var3 = 4;
            }
            if (var3 == 10) {
              var3 = 8;
            }
            if (this.field_U == 0) {
              LoginCredentials.field_f[this.field_e + 72 + var3].drawFlippedHorizontal(0, 0);
            }
            if (this.field_U == 1) {
              LoginCredentials.field_f[60 - (-var3 - this.field_e)].drawOpaque(0, 0);
            }
            if (this.field_U == 2) {
              LoginCredentials.field_f[this.field_e + 72 + var3].drawOpaque(0, 0);
            }
            if (this.field_U == 3) {
              LoginCredentials.field_f[this.field_e + 84 + var3].drawOpaque(0, 0);
            }
            if (this.field_U == 4) {
              LoginCredentials.field_f[this.field_e + (96 + var3)].drawOpaque(0, 0);
            }
            if (5 == this.field_U) {
              LoginCredentials.field_f[this.field_e + (108 + var3)].drawOpaque(0, 0);
            }
            if (6 == this.field_U) {
              LoginCredentials.field_f[this.field_e + (var3 + 96)].drawFlippedHorizontal(0, 0);
            }
            if (this.field_U == 7) {
              LoginCredentials.field_f[var3 + 84 + this.field_e].drawFlippedHorizontal(0, 0);
            }
            var4 = 0;
            if (var8 == 0) {
              break regionExit1;
            }
          }
          if (var3 == 5) {
            var3 = 4;
          }
          if (10 == var3) {
            var3 = 8;
          }
          if (this.field_U == 0) {
            LoginCredentials.field_f[var3 + 12 + this.field_e].drawFlippedHorizontal(0, 0);
          }
          if (this.field_U == 1) {
            LoginCredentials.field_f[0 + var3 + this.field_e].drawOpaque(0, 0);
          }
          if (this.field_U == 2) {
            LoginCredentials.field_f[this.field_e + 12 + var3].drawOpaque(0, 0);
          }
          if (this.field_U == 3) {
            LoginCredentials.field_f[this.field_e + var3 + 24].drawOpaque(0, 0);
          }
          if (4 == this.field_U) {
            LoginCredentials.field_f[this.field_e + var3 + 36].drawOpaque(0, 0);
          }
          if (5 == this.field_U) {
            LoginCredentials.field_f[this.field_e + (var3 + 48)].drawOpaque(0, 0);
          }
          if (this.field_U == 6) {
            LoginCredentials.field_f[this.field_e + 36 + var3].drawFlippedHorizontal(0, 0);
          }
          if (7 == this.field_U) {
            LoginCredentials.field_f[this.field_e + (var3 + 24)].drawFlippedHorizontal(0, 0);
          }
          var4 = 0;
        }
        if (IntrusiveNode.field_c == this.field_F &&
          AccountCreationAndTokenLogin.field_a == this.field_H &&
          LoginMethodCode.field_d == this.field_E) {
          NodeHashTableIterator.outlineSpriteMask((byte) -86, GameShell.field_p, 16711680);
          NodeHashTableIterator.outlineSpriteMask((byte) -86, GameShell.field_p, 8388608);
          NodeHashTableIterator.outlineSpriteMask((byte) -86, GameShell.field_p, 4194304);
        }
        this.drawTintedUnitSprite(var5, 0, 25317, GameShell.field_p, 0);
        if (0 == var6) {
          IntegerRecordRequest.field_l[5 * this.field_nb.field_g + 1].copyFlippedHorizontal().draw(0, var4);
        }
        if (var6 == 1) {
          IntegerRecordRequest.field_l[this.field_nb.field_g * 5].draw(0, var4);
        }
        if (var6 == 2) {
          IntegerRecordRequest.field_l[1 + this.field_nb.field_g * 5].draw(0, var4);
        }
        if (var6 == 3) {
          IntegerRecordRequest.field_l[2 + 5 * this.field_nb.field_g].draw(0, var4);
        }
        if (var6 == 4) {
          IntegerRecordRequest.field_l[3 + this.field_nb.field_g * 5].draw(0, var4);
        }
        if (var6 == 5) {
          IntegerRecordRequest.field_l[5 * this.field_nb.field_g + 4].draw(0, var4);
        }
        if (var6 == 6) {
          IntegerRecordRequest.field_l[5 * this.field_nb.field_g + 3].copyFlippedHorizontal().draw(0, var4);
        }
        if (7 == var6) {
          IntegerRecordRequest.field_l[2 + 5 * this.field_nb.field_g].copyFlippedHorizontal().draw(0, var4);
        }
        DequeCursor.field_f.setAsRasterTarget(0);
        return var2;
    }

    final void drawBattleUnit(byte param0) {
        BattleIndicator stackIn_15_0 = null;
        int stackIn_15_1 = 0;
        int stackIn_16_2 = 0;
        int stackIn_31_0 = 0;
        BattleIndicator stackIn_93_0 = null;
        int stackIn_93_1 = 0;
        int stackIn_96_2 = 0;
        BattleIndicator stackIn_107_0 = null;
        int stackIn_107_1 = 0;
        int stackIn_110_2 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6_int;
        Object var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var5Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        var10 = Terraphoenix.field_V;
        if (null != this.tile &&
          this == this.tile.unit) {
          var2 = 320 - LoginDialogAndParagraphLayout.field_b;
          var3 = -ArmorDefinition.field_c + 240;
          var2 = var2 + 32 * (-this.field_H + this.field_F);
          var3 = var3 - this.field_E * 48;
          var3 = var3 + (this.field_F + this.field_H) * 16;
          var4 = 0;
          if (this.tile.field_C != null &&
            this.tile.field_C.field_v == 5) {
            var4 = 16;
            var3 -= 16;
          }
          if (this.field_h &&
            this.field_C == 1 &&
            !this.field_k &&
            !WidgetNode.field_tb) {
            var3 = -ArmorDefinition.field_c + (240 + this.field_i * 16 - (-(16 * this.field_gb) + 48 * this.field_R));
            var2 = 32 * this.field_i - LoginDialogAndParagraphLayout.field_b + 320 - 32 * this.field_gb;
            var5 = var2 - 320;
            var6_int = -64 + (var3 - 240);
            var5 += 304;
            var6_int += 224;
            stackIn_15_0 = this.field_g;
            stackIn_15_1 = var6_int;
            stackIn_16_2 = (this.field_s) ? 5 : 3;
            ((BattleIndicator) (Object) stackIn_15_0).setBattleIndicator(stackIn_15_1, stackIn_16_2, var5, -22899, this);
            FullscreenFocusCanvas.queueBattleIndicator(this.field_g, -31661);
          }
          if (!this.field_k &&
            1 == this.field_C &&
            !WidgetNode.field_tb) {
            var3 = 240 - ArmorDefinition.field_c;
            var2 = 320 - LoginDialogAndParagraphLayout.field_b;
            var3 = var3 - this.field_R * 48;
            var2 = var2 + (-this.field_gb + this.field_i) * 32;
            var3 = var3 + 16 * (this.field_gb + this.field_i);
            if (!this.field_h) {
              return;
            }
          }
          if (this.tile != null && (this.field_k ||
            this.field_C != 1)) {
            this.tile.field_a = true;
          }
          var5Lifetime1 = 42 / ((-1 - param0) / 42);
          var6 = null;
          stackIn_31_0 = (this.tile.getDirectionalMovementCost(-120, this.field_U) >= 1000) ? 0 : 1;
          var7 = stackIn_31_0;
          if (var7 == 0 &&
            this.tile.getDirectionalMovementCost(101, (this.field_U + 7) % 8) < 1000) {
            var7 = 1;
            this.field_U = (this.field_U - 1 + 8) % 8;
          }
          if (var7 == 0 &&
            this.tile.getDirectionalMovementCost(70, (1 + this.field_U + 8) % 8) < 1000) {
            this.field_U = (this.field_U + 1 + 8) % 8;
            var7 = 1;
          }
          if (var7 == 0 &&
            1000 > this.tile.getDirectionalMovementCost(47, (6 + this.field_U) % 8)) {
            var7 = 1;
            this.field_U = (this.field_U - 2 + 8) % 8;
          }
          if (var7 == 0 &&
            this.tile.getDirectionalMovementCost(29, (this.field_U + 10) % 8) < 1000) {
            this.field_U = (2 + this.field_U + 8) % 8;
            var7 = 1;
          }
          if (var7 == 0 &&
            this.tile.getDirectionalMovementCost(113, (8 + this.field_U - 3) % 8) < 1000) {
            var7 = 1;
            this.field_U = (this.field_U - 3 + 8) % 8;
          }
          if (var7 == 0 &&
            1000 > this.tile.getDirectionalMovementCost(-114, (3 + (this.field_U + 8)) % 8)) {
            var7 = 1;
            this.field_U = (8 + this.field_U + 3) % 8;
          }
          if (var7 == 0 &&
            this.tile.getDirectionalMovementCost(33, (-4 + (this.field_U + 8)) % 8) < 1000) {
            var7 = 1;
            this.field_U = (4 + this.field_U) % 8;
          }
          if (null != GameShell.field_p) {
            GameShell.field_p.bindAsRenderTarget();
            SoftwareRasterizer.fillRectangle(0, 0, GameShell.field_p.field_r, GameShell.field_p.field_t, 0);
            if (var10 != 0) {
              GameShell.field_p = new Sprite(ModalDialogHost.field_N[0].field_f, ModalDialogHost.field_N[0].field_i);
              GameShell.field_p.bindAsRenderTarget();
            }
          } else {
            GameShell.field_p = new Sprite(ModalDialogHost.field_N[0].field_f, ModalDialogHost.field_N[0].field_i);
            GameShell.field_p.bindAsRenderTarget();
          }
          if (this.field_t == 0) {
            var6 = this.buildGruntSprite(false);
          }
          if (this.field_t == 1 ||
            this.field_t == 2 ||
            this.field_t == 3 ||
            this.field_t == 4 ||
            5 == this.field_t ||
            this.field_t == 6) {
            var6 = this.buildEnemyUnitSprite(2);
          }
          if (null != this.field_Z ||
            this.field_t == 7) {
            var6 = this.buildSquadUnitSprite((byte) 69);
          }
          if (this.field_t == 9) {
            var6 = this.buildZombieSprite(32);
          }
          if (WhirlpoolHasher.field_l >= this.field_E &&
            var6 != null) {
            if (this.field_C == 1 &&
              this.field_k &&
              this.tile.map.state.field_L > 0) {
              NodeHashTableIterator.outlineSpriteMask((byte) -86, (Sprite) (var6), 16711680);
            }
            if (!this.field_k &&
              this.field_C == 1) {
              GrowableIntArray.writeUnitSilhouetteDepthMask(144 * this.field_E + var4, (Sprite) (var6), var2 - ((Sprite) (var6)).field_r / 2, var3, 0);
              if (var10 != 0) {
                BattleSpriteRasterizer.drawDepthTestedBattleSprite((Sprite) (var6), -5353, -this.field_G + 144 * this.field_E + var4, this.field_L + (var3 + this.field_G), -(((Sprite) (var6)).field_r / 2) + (var2 + this.field_hb));
              }
            } else {
              BattleSpriteRasterizer.drawDepthTestedBattleSprite((Sprite) (var6), -5353, -this.field_G + 144 * this.field_E + var4, this.field_L + (var3 + this.field_G), -(((Sprite) (var6)).field_r / 2) + (var2 + this.field_hb));
            }
            if (this.field_cb > 0) {
              ByteArrayPoolSupport.drawDepthTestedUnitShield(StartupLogoAndShieldArtwork.field_b, this.field_hb + (-(StartupLogoAndShieldArtwork.field_b.field_r / 2) + var2), (byte) 0, this.field_cb, this.field_G + this.field_L + var3, -this.field_G + (var4 + this.field_E * 144));
            }
          }
          if (this.field_C != 1) {
            var8 = this.field_hb + var2 - 320;
            var9 = this.field_L + (-240 + (-64 + var3));
            var8 += 304;
            var9 += 224;
            stackIn_93_0 = this.field_g;
            stackIn_93_1 = var9;
            if (!this.field_s) {
              if (null == this.field_Z) {
                stackIn_96_2 = 6;
              } else {
                stackIn_96_2 = 0;
              }
            } else {
              stackIn_96_2 = 4;
            }
            ((BattleIndicator) (Object) stackIn_93_0).setBattleIndicator(stackIn_93_1, stackIn_96_2, var8, -22899, this);
            FullscreenFocusCanvas.queueBattleIndicator(this.field_g, -31661);
            if (var10 == 0) {
              return;
            }
          }
          if (!this.field_k &&
            !WidgetNode.field_tb) {
            return;
          }
          if (this.field_Z == null &&
            this.field_k &&
            !WidgetNode.field_tb) {
            this.field_gb = this.field_H;
            this.field_h = true;
            this.field_R = this.field_E;
            this.field_i = this.field_F;
          }
          var8Lifetime1 = this.field_hb + (var2 - 320);
          var8Lifetime1 += 304;
          var9Lifetime1 = -240 + var3 + (-64 + this.field_L);
          var9Lifetime1 += 224;
          stackIn_107_0 = this.field_g;
          stackIn_107_1 = var9Lifetime1;
          if (!this.field_s) {
            if (0 == this.field_t) {
              stackIn_110_2 = 1;
            } else {
              stackIn_110_2 = 2;
            }
          } else {
            stackIn_110_2 = 5;
          }
          ((BattleIndicator) (Object) stackIn_107_0).setBattleIndicator(stackIn_107_1, stackIn_110_2, var8Lifetime1, -22899, this);
          if (this.field_t == 9) {
            this.field_g.field_b = 12;
          }
          FullscreenFocusCanvas.queueBattleIndicator(this.field_g, -31661);
          return;
        }
    }

    private final void drawTintedUnitSprite(int param0, int param1, int param2, Sprite param3, int param4) {
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var12Lifetime1;
        int var12Lifetime2;
        try {
          param4 = param4 + param3.field_v;
          param1 = param1 + param3.field_p;
          var6_int = SoftwareRasterizer.field_k * param4 + param1;
          var7 = 0;
          var8 = param3.field_t;
          var9 = param3.field_r;
          var10 = SoftwareRasterizer.field_k - var9;
          if (SoftwareRasterizer.field_d > param4) {
            var12 = SoftwareRasterizer.field_d - param4;
            var8 = var8 - var12;
            var7 = var7 + var9 * var12;
            param4 = SoftwareRasterizer.field_d;
            var6_int = var6_int + var12 * SoftwareRasterizer.field_k;
          }
          var11 = 0;
          if (param1 < SoftwareRasterizer.field_b) {
            var12Lifetime1 = -param1 + SoftwareRasterizer.field_b;
            var9 = var9 - var12Lifetime1;
            param1 = SoftwareRasterizer.field_b;
            var7 = var7 + var12Lifetime1;
            var6_int = var6_int + var12Lifetime1;
            var11 = var11 + var12Lifetime1;
            var10 = var10 + var12Lifetime1;
          }
          if (var8 + param4 > SoftwareRasterizer.field_c) {
            var8 = var8 - (-SoftwareRasterizer.field_c + param4 + var8);
          }
          if (SoftwareRasterizer.field_f < var9 + param1) {
            var12Lifetime2 = var9 + (param1 - SoftwareRasterizer.field_f);
            var10 = var10 + var12Lifetime2;
            var9 = var9 - var12Lifetime2;
            var11 = var11 + var12Lifetime2;
          }
          if (var9 > 0 &&
            0 < var8) {
            if (param2 != 25317) {
              return;
            }
            Bzip2State.blitWithGreyscaleTint(var11, param3.pixels, var8, 0, var6_int, var10, SoftwareRasterizer.field_i, 0, 0, param0, var9, true, var7);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_19_0 = var6;
          stackIn_19_1 = new StringBuilder().append("r.S(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param4).append(')').toString());
        }
    }

    final int getReadyModeActionCost(int param0) {
        int var2;
        if (EquipmentCatalog.field_c[this.field_nb.field_g].field_p != 0) {
          var2 = -EquipmentCatalog.field_c[this.field_nb.field_g].field_b[1] + EquipmentCatalog.field_c[this.field_nb.field_g].field_b[0];
          if (Terraphoenix.field_V != 0) {
            var2 = 25;
          }
        } else {
          var2 = 25;
        }
        if (param0 != 12384) {
          this.updateNearbyEnemyReactions(120, (byte) 65);
        }
        var2 = var2 * this.field_v / 100;
        if (0 == this.field_B) {
          var2 = var2 + var2 / 2;
        }
        return var2;
    }

    final void applyArmorAndHealthDamage(byte param0, int param1, int param2) {
        int var4;
        int var5;
        int var7;
        int[] var8;
        int[] var9;
        var7 = Terraphoenix.field_V;
        var4 = param1;
        var5 = (int)(Math.random() * (double)this.field_u + (double)this.field_u) / 2 + this.field_m;
        if (param2 == 2) {
          var5 = (int)(Math.random() * (double)this.field_u + (double)this.field_m);
        }
        if (var5 > param1) {
          var5 = param1;
        }
        this.field_cb = 128;
        param1 = param1 - var5;
        if (this.field_m > 0) {
          MusicPatch.playIndexedSoundEffectWithIntGuard(28, 38);
        }
        this.field_m = this.field_m - (int)(Math.random() * (double)var5);
        if (0 > this.field_m) {
          boolean decompiledFrameRemainder0 = true;
          if (this.field_u > 0) {
            if (this.field_Z != null) {
              if (this.field_Z.field_m.field_f == 0) {
                MusicPatch.playIndexedSoundEffectWithIntGuard(54, 37);
              }
              if (this.field_Z.field_m.field_f == 1) {
                MusicPatch.playIndexedSoundEffectWithIntGuard(56, 36);
              }
              if (this.field_Z.field_m.field_f == 2) {
                MusicPatch.playIndexedSoundEffectWithIntGuard(51, 35);
              }
              decompiledFrameRemainder0 = (this.field_Z.field_m.field_f == 3);
              if (decompiledFrameRemainder0) {
                MusicPatch.playIndexedSoundEffectWithIntGuard(80, 39);
                decompiledFrameRemainder0 = (var7 != 0);
              }
            }
            if (decompiledFrameRemainder0) {
              if (this.field_t == 0 ||
                7 == this.field_t) {
                MusicPatch.playIndexedSoundEffectWithIntGuard(52, 37);
                if (var7 != 0) {
                  if (this.field_t != 4 &&
                    this.field_t != 5 &&
                    6 != this.field_t) {
                    MusicPatch.playIndexedSoundEffectWithIntGuard(72, 35);
                    MusicPatch.playIndexedSoundEffectWithIntGuard(68, 39);
                  } else {
                    MusicPatch.playIndexedSoundEffectWithIntGuard(68, 39);
                  }
                }
              } else {
                if (this.field_t != 4 &&
                  this.field_t != 5 &&
                  6 != this.field_t) {
                  MusicPatch.playIndexedSoundEffectWithIntGuard(72, 35);
                  if (var7 != 0) {
                    MusicPatch.playIndexedSoundEffectWithIntGuard(68, 39);
                  }
                } else {
                  MusicPatch.playIndexedSoundEffectWithIntGuard(68, 39);
                }
              }
            }
          }
          this.field_u = this.field_u + this.field_m;
          if (this.field_u < 0) {
            this.field_u = 0;
          }
          this.field_m = 0;
        }
        if (0 >= param1) {
          return;
        }
        if (null != this.field_Z &&
          Math.random() * 100.0 > (double)this.field_Z.field_t) {
          this.field_Z.field_t = this.field_Z.field_t + 1;
        }
        if (null != this.field_Z &&
          100.0 * Math.random() > (double)this.field_Z.field_t) {
          this.field_Z.field_t = this.field_Z.field_t + 1;
        }
        if (null != this.field_Z &&
          Math.random() * 100.0 > (double)this.field_Z.field_t) {
          this.field_Z.field_t = this.field_Z.field_t + 1;
        }
        if (param0 >= 66) {
        }
        if (null != this.field_Z &&
          100.0 * Math.random() > (double)this.field_Z.field_t) {
          this.field_Z.field_t = this.field_Z.field_t + 1;
        }
        if (this.field_Z == null) {
          this.field_T = this.field_T + param1 / 2;
          this.field_P = this.field_P - param1;
          if (var7 != 0) {
            if (this.field_Z.field_h == 0) {
              this.field_T = this.field_T + param1;
              this.field_P = this.field_P - 3 * param1 / 2;
            }
            if (1 == this.field_Z.field_h) {
              this.field_P = this.field_P - param1;
              this.field_T = this.field_T + param1 / 2;
            }
            if (this.field_Z.field_h == 2) {
              this.field_P = this.field_P - param1 * 3 / 4;
              this.field_T = this.field_T + param1 / 4;
            }
            if (3 == this.field_Z.field_h) {
              this.field_T = this.field_T + param1 / 4;
              this.field_P = this.field_P - param1 * 2 / 4;
            }
          }
        } else {
          if (this.field_Z.field_h == 0) {
            this.field_T = this.field_T + param1;
            this.field_P = this.field_P - 3 * param1 / 2;
          }
          if (1 == this.field_Z.field_h) {
            this.field_P = this.field_P - param1;
            this.field_T = this.field_T + param1 / 2;
          }
          if (this.field_Z.field_h == 2) {
            this.field_P = this.field_P - param1 * 3 / 4;
            this.field_T = this.field_T + param1 / 4;
          }
          if (3 == this.field_Z.field_h) {
            this.field_T = this.field_T + param1 / 4;
            this.field_P = this.field_P - param1 * 2 / 4;
          }
        }
        if (0 >= this.field_P) {
          if (this.field_Z != null) {
            var8 = new int[]{8, 9, 4, 18, 19, 16};
            MusicPatch.playIndexedSoundEffectWithIntGuard(18, var8[(int)(Math.random() * (double)var8.length)]);
          }
          if (this.field_t != 0 &&
            this.field_t != 7 &&
            this.field_Z == null) {
            if (this.tile.field_z) {
              var9 = new int[]{6, 17};
              MusicPatch.playIndexedSoundEffectWithIntGuard(122, var9[(int)(Math.random() * (double)var9.length)]);
            }
            MusicPatch.playIndexedSoundEffectWithIntGuard(54, 83);
            if (var7 != 0) {
              MusicPatch.playIndexedSoundEffectWithIntGuard(32, 0);
            }
          } else {
            MusicPatch.playIndexedSoundEffectWithIntGuard(32, 0);
          }
          this.field_A = 0;
          this.field_S = true;
          this.field_d = 5;
          if (0 == Archive.field_a) {
            this.field_T = (int)(Math.random() * (double)this.field_T / 3.0) + 2 * this.field_T / 3;
          }
          if (Archive.field_a == 1) {
            this.field_T = (int)(Math.random() * (double)this.field_T / 2.0) + this.field_T / 2;
          }
          if (Archive.field_a == 2) {
            this.field_T = (int)(Math.random() * (double)this.field_T);
          }
          this.field_T = this.field_T + this.field_P;
          if (this.field_T < 0) {
            this.field_T = 0;
          }
          if (this.field_s) {
            GameApplet.field_m = true;
            this.tile.field_w = true;
            AdminCheatOverlay.field_f = this;
            this.field_s = false;
          }
          this.field_u = 0;
          this.field_P = 0;
          if ((null != this.field_b) &&
            (this.field_b.field_g == 11) &&
            (!(var4 < 40))) {
            this.field_N = this.field_E;
            this.field_X = this.field_F;
            this.field_n = this.field_H;
            if (this.field_U == 0) {
              this.field_X = this.field_X + 1;
            }
            if (this.field_U == 1) {
              this.field_X = this.field_X + 1;
              this.field_n = this.field_n + 1;
            }
            if (2 == this.field_U) {
              this.field_n = this.field_n + 1;
            }
            if (3 == this.field_U) {
              this.field_X = this.field_X - 1;
              this.field_n = this.field_n + 1;
            }
            if (4 == this.field_U) {
              this.field_X = this.field_X - 1;
            }
            if (this.field_U == 5) {
              this.field_X = this.field_X - 1;
              this.field_n = this.field_n - 1;
            }
            if (this.field_U == 6) {
              this.field_n = this.field_n - 1;
            }
            if (this.field_U == 7) {
              this.field_n = this.field_n - 1;
              this.field_X = this.field_X + 1;
            }
            this.spawnEquipmentProjectile(11, (byte) -33);
            if (var7 != 0) {
              if (null == this.field_Z &&
                this.field_t != 0 &&
                7 != this.field_t) {
                MusicPatch.playIndexedSoundEffectWithIntGuard(107, 82);
                MusicPatch.playIndexedSoundEffectWithIntGuard(101, 1);
              } else {
                MusicPatch.playIndexedSoundEffectWithIntGuard(101, 1);
              }
            }
          }
        } else {
          if (null == this.field_Z &&
            this.field_t != 0 &&
            7 != this.field_t) {
            MusicPatch.playIndexedSoundEffectWithIntGuard(107, 82);
            if (var7 != 0) {
              MusicPatch.playIndexedSoundEffectWithIntGuard(101, 1);
            }
          } else {
            MusicPatch.playIndexedSoundEffectWithIntGuard(101, 1);
          }
        }
        if (this.field_u < 0) {
          this.field_u = 0;
        }
    }

    final int getCollisionHeight(int param0) {
        if (param0 != 13) {
          return 122;
        }
        if (this.field_B == 1 &&
          this.canCrouchInCover((byte) -60)) {
          return 60;
        }
        return 95;
    }

    final void faceTile(boolean param0, int param1, int param2) {
        int var4;
        int var5;
        int var6;
        var6 = Terraphoenix.field_V;
        if (!param0) {
          this.field_t = -21;
        }
        var4 = param1 - this.field_F;
        var5 = -this.field_H + param2;
        if (Math.abs(var4) >= 2 * Math.abs(var5)) {
          if (var4 > 0) {
            this.field_U = 0;
            if (var6 == 0) {
              return;
            }
          }
          this.field_U = 4;
          return;
        }
        if (Math.abs(var5) >= Math.abs(var4) * 2) {
          if (var5 > 0) {
            this.field_U = 2;
            if (var6 == 0) {
              return;
            }
          }
          this.field_U = 6;
          return;
        }
        if (0 < var4 &&
          var5 > 0) {
          this.field_U = 1;
        }
        if (0 > var4 &&
          var5 > 0) {
          this.field_U = 3;
        }
        if (0 > var4 &&
          0 > var5) {
          this.field_U = 5;
        }
        if (var4 > 0 &&
          var5 < 0) {
          this.field_U = 7;
        }
    }

    private final void fireEquippedWeapon(int param0) {
        Sprite discarded$0 = null;
        int var2 = 0;
        int var3 = 0;
        int var2Lifetime1;
        var3 = Terraphoenix.field_V;
        if (null != this.field_Z) {
          if (4 != this.field_nb.field_g &&
            this.field_nb.field_g != 15) {
            this.tile.map.state.client.field_Ab = false;
          }
          if (this.field_nb.field_g != 0) {
            this.tile.map.state.client.field_H = false;
          }
          this.tile.map.state.client.field_E = false;
        }
        if (param0 != 5813) {
          discarded$0 = this.buildZombieSprite(88);
        }
        if (this.field_nb.field_c <= 0) {
          return;
        }
        if (this.field_nb.field_c < 500) {
          this.field_nb.field_c = this.field_nb.field_c - 1;
        }
        boolean decompiledFrameCompleted0 = true;
        boolean decompiledFrameRemainder0 = true;
        boolean decompiledFrameCompleted1 = true;
        this.spawnEquipmentProjectile(this.field_nb.field_g, (byte) 23);
        this.field_nb.field_a = true;
        if (this.field_nb.field_g == 1) {
          var2 = 0;
          while (var2 < 19) {
            this.spawnEquipmentProjectile(this.field_nb.field_g, (byte) -119);
            var2++;
            if (var3 != 0) {
              decompiledFrameCompleted1 = false;
              break;
            }
          }
        }
        if (decompiledFrameCompleted1) {
          decompiledFrameRemainder0 = (EquipmentCatalog.field_c[this.field_nb.field_g].field_c == 3);
        }
        if (decompiledFrameRemainder0) {
          var2Lifetime1 = 0;
          while (4 > var2Lifetime1) {
            this.spawnEquipmentProjectile(this.field_nb.field_g, (byte) -112);
            var2Lifetime1++;
            if (var3 != 0) {
              decompiledFrameCompleted0 = false;
              break;
            }
          }
        }
        if (decompiledFrameCompleted0) {
          MusicPatch.playIndexedSoundEffectWithIntGuard(84, EquipmentCatalog.field_c[this.field_nb.field_g].field_a);
        }

    }

    final void advanceUnitAction(boolean param0, byte param1) {
        int var3;
        int var4;
        int var5_int;
        BattleUnit var5;
        int var6;
        int var7;
        int var3Lifetime1;
        int var3Lifetime2;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var5_intLifetime1;
        int var5_intLifetime2;
        int var5_intLifetime3;
        int var6Lifetime1;
        int var6Lifetime2;
        int var4Lifetime2Lifetime1;
        int var4Lifetime2Lifetime2;
        int var5_intLifetime1Lifetime1;
        BattleUnit var5Lifetime1;
        int var5_intLifetime4;
        int var6Lifetime3;
        var7 = Terraphoenix.field_V;
        if (this.field_d != 5 &&
          this.field_P <= 0) {
          this.field_d = 5;
          this.field_A = 0;
        }
        if (this.tile.field_w &&
          this.field_P > 0) {
          this.tile.field_w = false;
          AdminCheatOverlay.field_f = null;
          this.field_s = true;
          GameApplet.field_m = false;
        }
        boolean decompiledFrameRemainder0 = true;
        if (null == this.field_Z) {
          if (!this.field_k &&
            0 != this.field_C) {
            if ((this.field_d == 0)) {
              this.field_D = this.field_D + 1;
              if (!(this.advanceUnitMovement(14019))) {
                this.field_S = false;
              }
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            if (this.field_ab != 0) {
              if ((this.field_d == 0)) {
                this.field_D = this.field_D + 1;
                if (!(this.advanceUnitMovement(14019))) {
                  this.field_S = false;
                }
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              if (ContactListEntry.field_Ib) {
                if ((this.field_d == 0)) {
                  this.field_D = this.field_D + 1;
                  if (!(this.advanceUnitMovement(14019))) {
                    this.field_S = false;
                  }
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                if (this.field_d != 0 &&
                  this.field_d != 1) {
                  if ((this.field_d == 0)) {
                    this.field_D = this.field_D + 1;
                    if (!(this.advanceUnitMovement(14019))) {
                      this.field_S = false;
                    }
                  }
                  decompiledFrameRemainder0 = false;
                }
                else {
                  if (!this.tile.map.state.field_J) {
                    var3 = this.field_F * 32 - 32 * this.field_H + this.field_hb;
                    var4 = 16 * this.field_H + this.field_F * 16 - (-this.field_L + this.field_E * 48);
                    AchievementUpdateRequest.field_p = this.field_E;
                    if (-1000 == LoginDialogAndParagraphLayout.field_b) {
                      ArmorDefinition.field_c = var4;
                      LoginDialogAndParagraphLayout.field_b = var3;
                    }
                    LoginDialogAndParagraphLayout.field_b = (LoginDialogAndParagraphLayout.field_b * 9 + var3) / 10;
                    ArmorDefinition.field_c = (9 * ArmorDefinition.field_c + var4) / 10;
                    if (Math.abs(var3 - LoginDialogAndParagraphLayout.field_b) <= 32 &&
                      Math.abs(-ArmorDefinition.field_c + var4) <= 32) {
                      if ((this.field_d == 0)) {
                        this.field_D = this.field_D + 1;
                        if (!(this.advanceUnitMovement(14019))) {
                          this.field_S = false;
                        }
                      }
                      decompiledFrameRemainder0 = false;
                    }
                    else {
                      ContactListEntry.field_Ib = true;
                      return;
                    }
                  }
                }
              }
            }
          }
        }
        if ((decompiledFrameRemainder0) &&
          (this.field_d == 0)) {
          this.field_D = this.field_D + 1;
          if (!this.advanceUnitMovement(14019)) {
            this.field_S = false;
          }
        }
        if (this.field_d == 1) {
          this.field_D = this.field_D + 2;
          if (!this.advanceUnitMovement(14019)) {
            this.field_S = false;
          }
        }
        if (this.field_D > 10) {
          this.field_D = this.field_D - 10;
          this.field_e = this.field_e + 1;
          if (4 <= this.field_e) {
            this.field_e = 0;
          }
          if (this.field_d == 0 ||
            this.field_d == 1) {
            if (0 != this.field_t &&
              7 != this.field_t &&
              this.field_Z == null) {
              if (2 == this.field_t ||
                this.field_t == 4) {
                MusicPatch.playIndexedSoundEffectWithIntGuard(78, 85);
                if (var7 != 0) {
                  MusicPatch.playIndexedSoundEffectWithIntGuard(91, 84);
                  MusicPatch.playIndexedSoundEffectWithIntGuard(82, 88);
                }
              } else {
                MusicPatch.playIndexedSoundEffectWithIntGuard(91, 84);
                if (var7 != 0) {
                  MusicPatch.playIndexedSoundEffectWithIntGuard(82, 88);
                }
              }
            } else {
              MusicPatch.playIndexedSoundEffectWithIntGuard(82, 88);
            }
          }
        }
        if (2 == this.field_d) {
          var3Lifetime1 = this.field_U;
          this.faceTile(true, this.field_X, this.field_n);
          var4Lifetime1 = this.getWeaponActionCost(false);
          if (Math.abs(-this.field_U + var3Lifetime1) >= 2 &&
            Math.abs(var3Lifetime1 - this.field_U) <= 6) {
            this.field_ab = 0;
          }
          boolean decompiledFrameRemainder2 = true;
          if (null == this.field_Z &&
            this.field_C == 1 &&
            !ContactListEntry.field_Ib &&
            !this.tile.map.state.field_J &&
            !this.field_f) {
            if ((this.field_A <= 10 &&
              !param0) &&
              (decompiledFrameRemainder2 = !(!this.tile.field_a))) {
              var5_int = this.field_F * 32 - 32 * this.field_H;
              AchievementUpdateRequest.field_p = this.field_E;
              var6 = 16 * this.field_H + (this.field_F * 16 - this.field_E * 48);
              if (-1000 == LoginDialogAndParagraphLayout.field_b) {
                ArmorDefinition.field_c = var6;
                LoginDialogAndParagraphLayout.field_b = var5_int;
              }
              LoginDialogAndParagraphLayout.field_b = (var5_int + LoginDialogAndParagraphLayout.field_b * 9) / 10;
              ArmorDefinition.field_c = (ArmorDefinition.field_c * 9 + var6) / 10;
              if (32 >= Math.abs(-LoginDialogAndParagraphLayout.field_b + var5_int) &&
                Math.abs(-ArmorDefinition.field_c + var6) <= 32) {
                decompiledFrameRemainder2 = (var7 != 0);
              } else {
                ContactListEntry.field_Ib = true;
                ClientScreenState.field_n = 10;
                return;
              }
            }
            if (decompiledFrameRemainder2) {
              var5_intLifetime4 = -(32 * this.field_n) + this.field_X * 32;
              var6Lifetime3 = this.field_X * 16 + 16 * this.field_n - this.field_N * 48;
              AchievementUpdateRequest.field_p = this.field_N;
              if (-1000 == LoginDialogAndParagraphLayout.field_b) {
                ArmorDefinition.field_c = var6Lifetime3;
                LoginDialogAndParagraphLayout.field_b = var5_intLifetime4;
              }
              LoginDialogAndParagraphLayout.field_b = (var5_intLifetime4 + 9 * LoginDialogAndParagraphLayout.field_b) / 10;
              ArmorDefinition.field_c = (var6Lifetime3 + 9 * ArmorDefinition.field_c) / 10;
              if (!(Math.abs(-LoginDialogAndParagraphLayout.field_b + var5_intLifetime4) <= 32) ||
                !(Math.abs(-ArmorDefinition.field_c + var6Lifetime3) <= 32)) {
                ContactListEntry.field_Ib = true;
                ClientScreenState.field_n = 2;
                return;
              }
            }
          }
          if (null == this.field_Z &&
            0 == this.field_C &&
            !ContactListEntry.field_Ib &&
            !this.tile.map.state.field_J &&
            !this.field_f) {
            var5_intLifetime2 = 32 * this.field_F - this.field_H * 32;
            var6Lifetime1 = -(this.field_E * 48) + 16 * this.field_H + 16 * this.field_F;
            AchievementUpdateRequest.field_p = this.field_N;
            if (LoginDialogAndParagraphLayout.field_b == -1000) {
              LoginDialogAndParagraphLayout.field_b = var5_intLifetime2;
              ArmorDefinition.field_c = var6Lifetime1;
            }
            ArmorDefinition.field_c = (var6Lifetime1 + ArmorDefinition.field_c * 9) / 10;
            LoginDialogAndParagraphLayout.field_b = (var5_intLifetime2 + LoginDialogAndParagraphLayout.field_b * 9) / 10;
            if (!(Math.abs(var5_intLifetime2 - LoginDialogAndParagraphLayout.field_b) <= 32) ||
              !(Math.abs(var6Lifetime1 - ArmorDefinition.field_c) <= 32)) {
              ClientScreenState.field_n = 10;
              ContactListEntry.field_Ib = true;
              return;
            }
          }
          this.field_A = this.field_A + 1;
          if (!this.field_f) {
            if (this.field_jb <= 0) {
              this.field_S = false;
              return;
            }
            this.updateNearbyEnemyReactions(1, (byte) -45);
            this.field_jb = this.field_jb - 1;
            if (var7 != 0) {
              this.field_q = this.field_q - 1;
            }
          } else {
            this.field_q = this.field_q - 1;
          }
          if (this.field_A == var4Lifetime1 &&
            var4Lifetime1 < 10 ||
            this.field_A == var4Lifetime1 - 10 &&
            20 <= var4Lifetime1 ||
            this.field_A == 10 &&
            10 <= var4Lifetime1 &&
            var4Lifetime1 < 20) {
            this.tile.field_a = true;
            if (ClientScreenState.field_n > 0) {
              ContactListEntry.field_Ib = true;
              this.field_A = this.field_A - 1;
              return;
            }
            this.fireEquippedWeapon(5813);
          }
          if (this.field_A >= var4Lifetime1) {
            var5_intLifetime3 = this.field_nb.field_g;
            if (EquipmentCatalog.field_c[var5_intLifetime3].field_p == 2) {
              var6Lifetime2 = (int)this.computeWeaponAccuracy(false) - this.field_ab;
              this.field_ab = this.field_ab + EquipmentCatalog.field_c[var5_intLifetime3].field_g[2];
              if (this.field_ab + var6Lifetime2 > EquipmentCatalog.field_c[var5_intLifetime3].field_g[4 - this.field_B]) {
                this.field_ab = EquipmentCatalog.field_c[var5_intLifetime3].field_g[4 - this.field_B] - var6Lifetime2;
              }
            }
            this.field_S = false;
          }
        }
        var3Lifetime2 = 41 % ((-59 - param1) / 62);
        if (4 == this.field_d) {
          this.faceTile(true, this.field_X, this.field_n);
          if (this.field_Z == null &&
            this.field_C == 1 &&
            !ContactListEntry.field_Ib &&
            !this.tile.map.state.field_J) {
            var4Lifetime2 = 32 * this.field_X - 32 * this.field_n;
            AchievementUpdateRequest.field_p = this.field_N;
            var5_intLifetime1 = -(this.field_N * 48) + this.field_X * 16 + this.field_n * 16;
            if (LoginDialogAndParagraphLayout.field_b == -1000) {
              LoginDialogAndParagraphLayout.field_b = var4Lifetime2;
              ArmorDefinition.field_c = var5_intLifetime1;
            }
            LoginDialogAndParagraphLayout.field_b = (9 * LoginDialogAndParagraphLayout.field_b + var4Lifetime2) / 10;
            ArmorDefinition.field_c = (var5_intLifetime1 + 9 * ArmorDefinition.field_c) / 10;
            if (!(32 >= Math.abs(-LoginDialogAndParagraphLayout.field_b + var4Lifetime2)) ||
              !(Math.abs(var5_intLifetime1 - ArmorDefinition.field_c) <= 32)) {
              ClientScreenState.field_n = 2;
              ContactListEntry.field_Ib = true;
              return;
            }
          }
          if (null == this.field_Z &&
            this.field_C == 0 &&
            !ContactListEntry.field_Ib &&
            !this.tile.map.state.field_J) {
            var4Lifetime2Lifetime1 = this.field_F * 32 - 32 * this.field_H;
            var5_intLifetime1Lifetime1 = this.field_F * 16 + 16 * this.field_H - this.field_E * 48;
            AchievementUpdateRequest.field_p = this.field_E;
            if (LoginDialogAndParagraphLayout.field_b == -1000) {
              LoginDialogAndParagraphLayout.field_b = var4Lifetime2Lifetime1;
              ArmorDefinition.field_c = var5_intLifetime1Lifetime1;
            }
            ArmorDefinition.field_c = (ArmorDefinition.field_c * 9 + var5_intLifetime1Lifetime1) / 10;
            LoginDialogAndParagraphLayout.field_b = (var4Lifetime2Lifetime1 + 9 * LoginDialogAndParagraphLayout.field_b) / 10;
            if (!(Math.abs(var4Lifetime2Lifetime1 - LoginDialogAndParagraphLayout.field_b) <= 32) ||
              !(Math.abs(-ArmorDefinition.field_c + var5_intLifetime1Lifetime1) <= 32)) {
              ClientScreenState.field_n = 10;
              ContactListEntry.field_Ib = true;
              return;
            }
          }
          boolean decompiledFrameRemainder1 = true;
          this.field_A = this.field_A + 1;
          if (this.field_f) {
            if (this.field_q <= 0) {
              this.field_S = false;
              return;
            }
            this.field_q = this.field_q - 1;
            decompiledFrameRemainder1 = (var7 != 0);
          }
          if (decompiledFrameRemainder1) {
            if (this.field_jb <= 0) {
              this.field_S = false;
              return;
            }
            this.updateNearbyEnemyReactions(1, (byte) -61);
            this.field_jb = this.field_jb - 1;
          }
          if (this.field_A != 15) {
            if (this.field_A >= 15) {
              this.field_S = false;
            }
            if (5 == this.field_d) {
              this.field_A = this.field_A + 3;
              if (this.field_A > 50) {
                this.field_S = false;
                this.tile.field_m = this.field_t;
                if (7 == this.tile.field_m) {
                  this.tile.field_m = 7;
                }
                boolean decompiledFrameCompleted1 = true;
                if (this.tile.field_m == 9) {
                  this.tile.field_m = 11;
                  var4Lifetime2Lifetime2 = 0;
                  while (var4Lifetime2Lifetime2 < 100) {
                    var5 = this.tile.map.state.units[var4Lifetime2Lifetime2];
                    if (var7 != 0) {
                      decompiledFrameCompleted1 = false;
                      break;
                    }
                    if (var5 != null &&
                      9 == var5.field_t &&
                      0 < var5.field_P) {
                      var5.field_mb = var5.field_mb + 3;
                      var5.field_P = var5.field_P + 3;
                    }
                    var4Lifetime2Lifetime2++;
                  }
                }
                if (decompiledFrameCompleted1) {
                  this.tile.unit = null;
                  this.tile.field_t = this.field_x;
                }
                if (this.tile.field_m == 0) {
                  this.tile.field_m = 9;
                  if (this.field_nb.field_g == 0 ||
                    this.field_nb.field_g == 3) {
                    this.tile.field_m = 8;
                  }
                  if (4 != this.field_nb.field_g &&
                    this.field_nb.field_g != 18) {
                    return;
                  }
                  this.tile.field_m = 10;
                }
              }
            }
            return;
          }
          if (ClientScreenState.field_n > 0) {
            ContactListEntry.field_Ib = true;
            return;
          }
          this.executeThrow(6);
          if (this.field_A >= 15) {
            this.field_S = false;
          }
        }
        if (5 == this.field_d) {
          this.field_A = this.field_A + 3;
          if (this.field_A > 50) {
            this.field_S = false;
            this.tile.field_m = this.field_t;
            if (7 == this.tile.field_m) {
              this.tile.field_m = 7;
            }
            boolean decompiledFrameCompleted0 = true;
            if (this.tile.field_m == 9) {
              this.tile.field_m = 11;
              var4Lifetime3 = 0;
              while (var4Lifetime3 < 100) {
                var5Lifetime1 = this.tile.map.state.units[var4Lifetime3];
                if (var7 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                if (var5Lifetime1 != null &&
                  9 == var5Lifetime1.field_t &&
                  0 < var5Lifetime1.field_P) {
                  var5Lifetime1.field_mb = var5Lifetime1.field_mb + 3;
                  var5Lifetime1.field_P = var5Lifetime1.field_P + 3;
                }
                var4Lifetime3++;
              }
            }
            if (decompiledFrameCompleted0) {
              this.tile.unit = null;
              this.tile.field_t = this.field_x;
            }
            if (this.tile.field_m == 0) {
              this.tile.field_m = 9;
              if (this.field_nb.field_g == 0 ||
                this.field_nb.field_g == 3) {
                this.tile.field_m = 8;
              }
              if (4 == this.field_nb.field_g ||
                this.field_nb.field_g == 18) {
                this.tile.field_m = 10;
              }
            }
          }
        }
    }

    final int getWeaponAccuracyPercent(byte param0) {
        if (param0 != -16) {
          return -29;
        }
        return (int)this.computeWeaponAccuracy(false);
    }

    final void updateNearbyEnemyReactions(int param0, byte param1) {
        int stackIn_14_0 = 0;
        int stackIn_15_1 = 0;
        BattleState var3;
        int var4;
        int var5;
        BattleUnit var6;
        int var7;
        int var8;
        int var9;
        BattleState var10;
        var9 = Terraphoenix.field_V;
        var10 = this.tile.map.state;
        var3 = var10;
        var4 = 0;
        var5 = 50;
        if (this.field_Z != null) {
          var5 = 50;
          var4 = 12;
        }
        if (param1 >= -37) {
          this.field_t = -86;
        }
        var7 = var4;
        while (var7 < var5) {
          var6 = var10.units[var7];
          if (var9 != 0) {
            return;
          }
          if (var6 != null &&
            var6.field_t != 9 &&
            this.field_C != var6.field_C &&
            var6.field_P > 0 &&
            this.field_E == var6.field_E) {
            stackIn_14_0 = 0;
            if (var6.field_S) {
              stackIn_15_1 = 0;
            } else {
              stackIn_15_1 = 1;
            }
            if (stackIn_14_0 != stackIn_15_1 &&
              Math.abs(-this.field_F + var6.field_F) <= 30 &&
              Math.abs(-this.field_H + var6.field_H) <= 30 &&
              this.tile.map.hasUnitLineOfSight((byte) -93, var6, this)) {
              var6.field_f = true;
              if (var6.field_f) {
                var8 = param0;
                if (this.field_B == 0) {
                  var8 = (int)((double)(var8 + 1) * Math.random());
                }
                if (var8 > var6.field_jb) {
                  var8 = var6.field_jb;
                }
                var6.field_q = var6.field_q + var8;
                var6.field_jb = var6.field_jb - var8;
                if (var6.field_q >= var6.getWeaponActionCost(false)) {
                  var6.field_S = true;
                  var6.field_n = this.field_H;
                  var6.field_q = var6.field_q + 10;
                  var6.field_N = this.field_E;
                  var6.field_d = 2;
                  var6.field_A = 0;
                  var6.field_X = this.field_F;
                  var6.field_A = var6.field_A - 10;
                }
              }
            }
          }
          var7++;
        }
        return;
    }

    final static String formatInboundPacketDiagnostic(int param0) {
        String stackIn_16_0 = null;
        String var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        String var6 = null;
        String var7 = null;
        String var8 = null;
        var5 = Terraphoenix.field_V;
        if (param0 != -15465) {
          BattleUnit.clearStaticReferences(-82);
        }
        boolean decompiledFrameCompleted0 = true;
        var6 = "(" + WeightedCacheEntry.field_r + " " + ReflectionCheckRequest.field_n + " " + BitPacketBuffer.field_r + ") " + WeightedObjectCache.field_b;
        var1 = var6;
        if (IncomingPacketState.field_d > 0) {
          var1 = var6 + ":";
          var2 = 0;
          while (!(var2 >= IncomingPacketState.field_d)) {
            stackIn_16_0 = var1 + ' ';
            if (var5 != 0) {
              decompiledFrameCompleted0 = false;
              break;
            }
            var7 = stackIn_16_0;
            var3 = LevelEditor.field_j.payload[var2] & 255;
            var4 = var3 >> 4;
            if (var4 >= 10) {
              var4 += 55;
            } else {
              var4 += 48;
            }
            var3 = var3 & 15;
            var8 = var7 + (char)var4;
            if (var3 >= 10) {
              var3 += 55;
            } else {
              var3 += 48;
            }
            var1 = var8 + (char)var3;
            var2++;
          }
        }
        if (decompiledFrameCompleted0) {
          stackIn_16_0 = var1;
        }
        return stackIn_16_0;
    }

    private final void spawnLobbedProjectile(byte param0) {
        double var3;
        double var5;
        int var7;
        double var8;
        double var10;
        double var12;
        double var14;
        double var16;
        double var18;
        double var20;
        double var22;
        BattleProjectile var24;
        BattleProjectile var25;
        double var10Lifetime1;
        var24 = new BattleProjectile(this.tile.map.state);
        var25 = var24;
        this.field_R = this.field_E;
        this.field_db = true;
        this.field_i = this.field_F;
        if (param0 != -11) {
          this.executeThrow(4);
        }
        boolean decompiledFrameRemainder0 = true;
        this.field_h = true;
        this.field_gb = this.field_H;
        var3 = (double)((this.field_X - this.field_F) * 100);
        var5 = (double)((-this.field_H + this.field_n) * 100);
        var7 = 87;
        if (this.field_B == 1) {
          if (this.canCrouchInCover((byte) 122)) {
            var7 = 66;
            if (this.tile.field_c == null) {
              if (((this.tile.field_C != null)) &&
                ((this.tile.field_C.field_v == 5))) {
                var7 += 25;
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              if (this.tile.field_c.field_v != 4) {
                if (((this.tile.field_C != null)) &&
                  ((this.tile.field_C.field_v == 5))) {
                  var7 += 25;
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                var7 -= 25;
              }
            }
          } else {
            if (this.tile.field_c == null) {
              if (((this.tile.field_C != null)) &&
                ((this.tile.field_C.field_v == 5))) {
                var7 += 25;
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              if (this.tile.field_c.field_v != 4) {
                if (((this.tile.field_C != null)) &&
                  ((this.tile.field_C.field_v == 5))) {
                  var7 += 25;
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                var7 -= 25;
              }
            }
          }
        } else {
          if (this.tile.field_c == null) {
            if (((this.tile.field_C != null)) &&
              ((this.tile.field_C.field_v == 5))) {
              var7 += 25;
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            if (this.tile.field_c.field_v != 4) {
              if (((this.tile.field_C != null)) &&
                ((this.tile.field_C.field_v == 5))) {
                var7 += 25;
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              var7 -= 25;
            }
          }
        }
        if ((decompiledFrameRemainder0) && (this.tile.field_C != null &&
          this.tile.field_C.field_v == 5)) {
          var7 += 25;
        }
        var8 = (double)((this.field_N - this.field_E) * 100);
        var10 = Math.sqrt(var8 * var8 + (var3 * var3 + var5 * var5));
        if (1.0 > var10) {
          var10 = 1.0;
        }
        var12 = var10;
        var3 = var3 / var10;
        var8 = var8 / var10;
        var5 = var5 / var10;
        var14 = Math.sqrt(var10 * 1.04 / 2.0);
        if (25.0 < var14) {
          var14 = 25.0;
        }
        var16 = -Math.sqrt((double)(100 * this.field_I)) + 100.0;
        if (5.0 > var16) {
          var16 = 5.0;
        }
        var18 = 0.5 * (-(var16 / 2.0) + Math.random() * var16);
        var20 = (-(var16 / 2.0) + var16 * Math.random()) * 0.5;
        var22 = 100.0;
        var10Lifetime1 = Math.sqrt(var18 * var18 + var20 * var20 + var22 * var22);
        var20 = var20 / var10Lifetime1;
        var24.field_o = EquipmentCatalog.field_c[this.field_b.field_g].field_l;
        var18 = var18 / var10Lifetime1;
        var22 = var22 / var10Lifetime1;
        var24.field_s = EquipmentCatalog.field_c[this.field_b.field_g].field_c;
        var25.field_x = this.field_E;
        var25.field_c = this.field_F;
        var25.field_i = var14 * (var8 * var18 + (var22 * var3 + var5 * var20));
        var25.field_m = this.field_H;
        var25.field_k = (var5 * var18 + var20 * var3 + var8 * var22) * var14 + var14;
        var25.field_b = (var3 * var18 + var5 * var22 + var20 * var8) * var14;
        var25.field_y = 90.0 * (var25.field_i / Math.sqrt(var25.field_b * var25.field_b + var25.field_i * var25.field_i));
        var25.field_p = var25.field_b / Math.sqrt(var25.field_i * var25.field_i + var25.field_b * var25.field_b) * 90.0;
        var25.field_a = (int)(var12 / var14);
        var25.field_t = (double)var7;
        var25.field_e = this.field_Z;
        var25.field_g.addActiveProjectile(var25, -51);
    }

    final void revealSurroundingTiles(boolean param0) {
        int stackIn_3_0 = 0;
        Object var2 = null;
        MapTile var2_ref = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        var7 = Terraphoenix.field_V;
        if (param0) {
          return;
        }
        var4 = this.field_F - 16;
        scanLoop1: while (true) {
          stackIn_3_0 = ~var4;
          if (stackIn_3_0 >= ~(16 + this.field_F)) {
            if (var7 != 0) {
              return;
            }
            var5 = -16 + this.field_H;
            while (16 + this.field_H >= var5) {
              stackIn_3_0 = -3 + this.field_E;
              var6 = stackIn_3_0;
              while (3 + this.field_E >= var6) {
                var2 = null;
                var2_ref = this.tile.map.getTileAtLayer(-34, var5, var6, var4);
                if (var2_ref != null &&
                  this.tile.map.hasTileLineOfSight(this.field_E, this.field_H, var6, var4, -17402, this.field_F, var5)) {
                  var2_ref.field_a = true;
                }
                var6++;
              }
              var5++;
            }
            var4++;
            continue scanLoop1;
          }
          break;
        }
        return;
    }

    final void resetUnitForTurn(int param0) {
        int stackIn_20_0 = 0;
        int var2;
        Sprite var3;
        this.field_l = false;
        if (this.field_Z != null &&
          this.field_jb <= 10 &&
          100.0 * Math.random() > (double)this.field_Z.field_w) {
          this.field_Z.field_w = this.field_Z.field_w + 1;
        }
        this.field_jb = this.field_jb + this.field_q;
        if (this.field_u > 0 &&
          this.field_J > this.field_m) {
          this.field_m = (this.field_m + this.field_J) / 2;
        }
        this.field_db = false;
        if (this.field_T > 0) {
          if (null == this.field_Z) {
            stackIn_20_0 = 10;
          } else {
            stackIn_20_0 = this.field_Z.field_v / 10;
          }
          var2 = stackIn_20_0;
          if (var2 > this.field_T) {
            this.field_T = this.field_T - var2;
            this.field_P = this.field_P + var2;
            if (Terraphoenix.field_V != 0) {
              this.field_P = this.field_P + this.field_T;
              this.field_T = 0;
            }
          } else {
            this.field_P = this.field_P + this.field_T;
            this.field_T = 0;
          }
        }
        if (EquipmentCatalog.field_c[this.field_nb.field_g].field_g[2] > 0 &&
          this.field_jb > this.getWeaponActionCost(false) / 2 &&
          this.field_ab == 0) {
          this.field_ab = 1;
        }
        this.field_jb = this.field_v;
        if (this.field_Z != null) {
          this.field_jb = this.field_Z.field_s;
        }
        this.field_q = -(int)(25.0 * Math.random());
        this.field_f = false;
        this.field_Y = false;
        this.field_k = false;
        this.field_B = 1;
        this.field_w = 0;
        if (param0 != 60) {
          var3 = (Sprite) null;
          this.drawTintedUnitSprite(-58, 102, -90, (Sprite) null, 103);
        }
        if (null != this.tile &&
          this.tile.map.state.client.field_Bb == 0 &&
          this.field_Z == null &&
          Archive.field_a < 2) {
          this.field_jb = this.field_v / 2;
        }
    }

    final void reserveReactionActionPoints(int param0) {
        int var2;
        this.field_l = false;
        if (this.field_q < 0) {
          this.field_jb = this.field_jb - this.field_q;
        }
        var2 = (int)(Math.random() * (double)this.field_jb);
        if (this.getWeaponActionCost(false) < var2) {
          var2 = this.getWeaponActionCost(false);
        }
        if (param0 < 61) {
          return;
        }
        this.field_jb = this.field_jb - var2;
        this.field_q = this.field_q + var2;
        if (this.tile != null &&
          0 == this.tile.map.state.client.field_Bb &&
          Archive.field_a < 2) {
          this.field_q = 0;
          this.field_jb = 0;
        }
    }

    final void updateForwardFieldOfView(byte param0, boolean param1) {
        int stackIn_4_0 = 0;
        int stackIn_4_1 = 0;
        MapTile stackIn_51_0 = null;
        boolean stackIn_52_1 = false;
        Object var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        MapTile var10 = null;
        var9 = Terraphoenix.field_V;
        if (param0 >= -1) {
          return;
        }
        var5 = -16 + this.field_F;
        scanLoop1: while (true) {
          stackIn_4_0 = 16 + this.field_F;
          stackIn_4_1 = var5;
          if (stackIn_4_0 >= stackIn_4_1) {
            if (var9 != 0) {
              return;
            }
            var6 = this.field_H - 16;
            while (16 + this.field_H >= var6) {
              var7 = 1;
              stackIn_4_0 = ~this.field_U;
              stackIn_4_1 = -1;
              if (stackIn_4_0 == stackIn_4_1 &&
                var5 - this.field_F < 0) {
                var7 = 0;
              }
              if (this.field_U == 1 &&
                -this.field_F + var5 + (-this.field_H + var6) < 0) {
                var7 = 0;
              }
              if (this.field_U == 2 &&
                0 > var6 - this.field_H) {
                var7 = 0;
              }
              if (this.field_U == 3 &&
                0 < this.field_H - (var6 + this.field_F - var5)) {
                var7 = 0;
              }
              if (4 == this.field_U &&
                var5 - this.field_F > 0) {
                var7 = 0;
              }
              if (this.field_U == 5 &&
                var5 + (-this.field_F - this.field_H) + var6 > 0) {
                var7 = 0;
              }
              if (this.field_U == 6 &&
                -this.field_H + var6 > 0) {
                var7 = 0;
              }
              if (this.field_U == 7 &&
                0 > -this.field_F + var5 + (-var6 + this.field_H)) {
                var7 = 0;
              }
              var8 = this.field_E - 3;
              while (3 + this.field_E >= var8) {
                var3 = null;
                var10 = this.tile.map.getTileAtLayer(104, var6, var8, var5);
                boolean decompiledFrameRemainder0 = true;
                if (var10 != null) {
                  if (var7 == 0) {
                    if ((param1)) {
                      var10.field_z = false;
                    }
                    decompiledFrameRemainder0 = false;
                  }
                  else {
                    var4 = this.tile.map.hasTileLineOfSight(this.field_E, this.field_H, var8, var5, -17402, this.field_F, var6) ? 1 : 0;
                    if (var4 != 0 ||
                      param1) {
                      stackIn_51_0 = var10;
                      stackIn_52_1 = (var4 != 0);
                      stackIn_51_0.field_z = stackIn_52_1;
                    }
                    var10.field_a = var10.field_a | var4 != 0;
                  }
                }
                var8++;
              }
              var6++;
            }
            var5++;
            continue scanLoop1;
          }
          break;
        }
        return;
    }

    private final boolean advanceUnitMovement(int param0) {
        int stackIn_3_0 = 0;
        int stackIn_111_0 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var3Lifetime1;
        int var4Lifetime1;
        int var3Lifetime2;
        int var4Lifetime2;
        int var4Lifetime1Lifetime1;
        var6 = Terraphoenix.field_V;
        this.field_ab = 0;
        stackIn_3_0 = (this.field_B != 0) ? 1 : 2;
        var2 = stackIn_3_0;
        if (0 != this.field_hb ||
          0 != this.field_L) {
          var3 = 0;
          var4 = 0;
          if (0 == this.field_hb &&
            0 != this.field_L) {
            var4Lifetime2 = Math.abs(this.field_L);
            var3Lifetime2 = Math.abs(this.field_L) - var2 * 2;
            if (var6 != 0) {
              if (0 == this.field_L) {
                var4Lifetime2 = Math.abs(this.field_hb);
                var3Lifetime2 = -(4 * var2) + Math.abs(this.field_hb);
                var4Lifetime2 = Math.abs(this.field_hb);
                var3Lifetime2 = -(2 * var2) + Math.abs(this.field_hb);
              } else {
                var4Lifetime2 = Math.abs(this.field_hb);
                var3Lifetime2 = -(2 * var2) + Math.abs(this.field_hb);
              }
            }
          } else {
            if (0 == this.field_L) {
              var4Lifetime2 = Math.abs(this.field_hb);
              var3Lifetime2 = -(4 * var2) + Math.abs(this.field_hb);
              if (var6 != 0) {
                var4Lifetime2 = Math.abs(this.field_hb);
                var3Lifetime2 = -(2 * var2) + Math.abs(this.field_hb);
              }
            } else {
              var4Lifetime2 = Math.abs(this.field_hb);
              var3Lifetime2 = -(2 * var2) + Math.abs(this.field_hb);
            }
          }
          if (this.field_hb == 0) {
            if (0 < this.field_L) {
              this.field_L = this.field_L - 1 * var2;
            }
            if (0 > this.field_L) {
              this.field_L = this.field_L + 1 * var2;
            }
          }
          this.field_G = this.field_G * var3Lifetime2 / var4Lifetime2;
          if (this.field_L == 0) {
            if (0 < this.field_hb) {
              this.field_hb = this.field_hb - 2 * var2;
            }
            if (0 > this.field_hb) {
              this.field_hb = this.field_hb + var2 * 2;
            }
          }
          if (this.field_L > 0) {
            this.field_L = this.field_L - var2 * 1;
          }
          if (this.field_L < 0) {
            this.field_L = this.field_L + 1 * var2;
          }
          if (this.field_hb > 0) {
            this.field_hb = this.field_hb - 2 * var2;
          }
          if (this.field_hb < 0) {
            this.field_hb = this.field_hb + 2 * var2;
          }
          if (this.field_hb != 0 &&
            this.field_L != 0 &&
            Math.abs(this.field_hb) != 2 * Math.abs(this.field_L)) {
            if (this.field_L > 0) {
              this.field_L = this.field_L - 1 * var2;
            }
            if (this.field_L < 0) {
              this.field_L = this.field_L + 1 * var2;
            }
          }
        }
        if (this.field_C == 1 &&
          !this.field_k) {
          this.field_hb = 0;
          this.field_G = 0;
          this.field_L = 0;
        }
        if (this.field_hb == 0 &&
          0 == this.field_L) {
          if (this.field_w < 0) {
            this.field_w = -this.field_w;
            return false;
          }
          var3Lifetime1 = 0;
          while (true) {
            if (var3Lifetime1 != 0) {
              stackIn_111_0 = this.field_r.field_c;
            } else {
              if (this.field_r != null) {
                var4Lifetime1 = this.field_E;
                if (this.tile.map.getTileAtLayer(-60, this.field_r.field_a + this.field_H, var4Lifetime1, this.field_r.field_b + this.field_F).field_v == 4) {
                  var4Lifetime1++;
                }
                if (5 == this.tile.map.getTileAtLayer(param0 ^ -13954, this.field_H + this.field_r.field_a, var4Lifetime1, this.field_r.field_b + this.field_F).field_v) {
                  var4Lifetime1--;
                }
                if (null != this.tile.map.getTileAtLayer(91, this.field_H + this.field_r.field_a, var4Lifetime1, this.field_r.field_b + this.field_F).unit) {
                  this.tile.map.getTileAtLayer(-33, this.field_r.field_a + this.field_H, var4Lifetime1, this.field_F + this.field_r.field_b).unit.field_k = true;
                  if (this.field_r.field_b == 1 &&
                    this.field_r.field_a == 0) {
                    this.field_U = 0;
                  }
                  if (1 == this.field_r.field_b &&
                    1 == this.field_r.field_a) {
                    this.field_U = 1;
                  }
                  if (0 == this.field_r.field_b &&
                    1 == this.field_r.field_a) {
                    this.field_U = 2;
                  }
                  if (this.field_r.field_b == -1 &&
                    this.field_r.field_a == 1) {
                    this.field_U = 3;
                  }
                  if (-1 == this.field_r.field_b &&
                    this.field_r.field_a == 0) {
                    this.field_U = 4;
                  }
                  if (this.field_r.field_b == -1 &&
                    this.field_r.field_a == -1) {
                    this.field_U = 5;
                  }
                  if (this.field_r.field_b == 0 &&
                    this.field_r.field_a == -1) {
                    this.field_U = 6;
                  }
                  if (this.field_r.field_b == 1 &&
                    this.field_r.field_a == -1) {
                    this.field_U = 7;
                  }
                  this.field_r = null;
                  this.field_S = false;
                  return false;
                }
              }
              var3Lifetime1 = 1;
              if (this.field_r == null) {
                boolean decompiledFrameRemainder0 = true;
                this.tile.unit = null;
                if (0 == this.field_C) {
                  this.field_r = this.tile.map.findRouteAcrossLayers(false, this.field_n, this.field_H, -88, true, this.field_N, this.field_E, this.field_X, this.field_F);
                  decompiledFrameRemainder0 = (var6 != 0);
                }
                if (decompiledFrameRemainder0) {
                  this.tile.map.refreshSquadVisibilityGrid((byte) -106);
                  this.field_r = this.tile.map.findCostedPathToTile(this.field_n, this.field_N, this.field_X, this.field_E, this.field_H, this.field_F, true);
                  if (this.field_r != null) {
                  }
                  if (~this.field_E != ~this.field_N &&
                    this.field_r == null) {
                    this.tile.unit = this;
                    this.field_Y = true;
                    return false;
                  }
                }
                this.tile.unit = this;
                var3Lifetime1 = 0;
              }
              if (this.field_r != null) {
                continue;
              }
              stackIn_111_0 = 0;
              if (var6 == 0) {
                return stackIn_111_0 != 0;
              }
            }
            if (stackIn_111_0 > this.field_jb) {
              this.field_Y = true;
              return false;
            }
            if (this.field_C == 1 &&
              !this.field_k &&
              this.tile.map.field_g[this.field_F][this.field_H] > 100 &&
              (this.field_v / 2) > this.field_jb &&
              this.tile.map.field_g[this.field_F + this.field_r.field_b][this.field_H + this.field_r.field_a] <= 100) {
              this.field_Y = true;
              return false;
            }
            var4Lifetime1Lifetime1 = this.field_E * 48;
            if (this.tile.field_C != null &&
              this.tile.field_C.field_v == 5) {
              var4Lifetime1Lifetime1 += 16;
            }
            this.field_hb = this.field_hb - 32 * (this.field_r.field_b - this.field_r.field_a);
            if (this.field_r.field_b == 1 &&
              0 == this.field_r.field_a) {
              this.field_U = 0;
            }
            this.field_G = this.field_G - var4Lifetime1Lifetime1;
            this.field_H = this.field_H + this.field_r.field_a;
            this.tile.unit = null;
            this.field_L = this.field_L - 16 * (this.field_r.field_a + this.field_r.field_b);
            this.field_F = this.field_F + this.field_r.field_b;
            if (this.field_r.field_b == 1 &&
              this.field_r.field_a == 1) {
              this.field_U = 1;
            }
            if (this.field_r.field_b == 0 &&
              this.field_r.field_a == 1) {
              this.field_U = 2;
            }
            if (this.field_r.field_b == -1 &&
              this.field_r.field_a == 1) {
              this.field_U = 3;
            }
            if (this.field_r.field_b == -1 &&
              this.field_r.field_a == 0) {
              this.field_U = 4;
            }
            if (this.field_r.field_b == -1 &&
              this.field_r.field_a == -1) {
              this.field_U = 5;
            }
            if (0 == this.field_r.field_b &&
              this.field_r.field_a == -1) {
              this.field_U = 6;
            }
            if (this.field_r.field_b == 0 &&
              this.field_r.field_a != 0) {
            }
            if (this.field_r.field_b == 1 &&
              this.field_r.field_a == -1) {
              this.field_U = 7;
            }
            if (this.field_r.field_b == 0 &&
              0 == this.field_r.field_a) {
              return false;
            }
            this.tile = this.tile.map.getTileAtLayer(-32, this.field_H, this.field_E, this.field_F);
            if (4 != this.tile.field_v) {
              if ((this.tile.field_v == 5 ||
                -1 == this.tile.field_v) && (this.tile.field_c != null)) {
                this.tile = this.tile.field_c;
                this.field_E = this.tile.field_r;
                AchievementUpdateRequest.field_p = this.field_E;
                if (var6 != 0) {
                  this.tile = this.tile.field_C;
                  this.field_E = this.tile.field_r;
                  AchievementUpdateRequest.field_p = this.field_E;
                }
              }
            } else {
              this.tile = this.tile.field_C;
              this.field_E = this.tile.field_r;
              AchievementUpdateRequest.field_p = this.field_E;
            }
            var5 = this.field_E * 48;
            if (this.tile.field_C != null &&
              this.tile.field_C.field_v == 5) {
              var5 += 16;
            }
            this.field_G = this.field_G + var5;
            this.tile.unit = this;
            this.field_jb = this.field_jb - this.field_r.field_c;
            this.updateNearbyEnemyReactions(this.field_r.field_c, (byte) -77);
            this.field_r = this.field_r.field_d;
            if (null != this.field_Z) {
              AchievementProgressRequest.field_i = true;
              if (var6 == 0) {
                break;
              }
            }
            if (!this.field_k &&
              this.field_C != 0) {
              if (!(Math.random() * (double)this.field_v > (double)this.field_jb)) {
                break;
              }
              if (this.field_k) {
                break;
              }
            }
            this.field_X = this.field_F;
            this.field_n = this.field_H;
            this.field_w = 0;
            this.field_r = null;
            break;
          }
        }
        if (param0 == 14019) {
        }
        return true;
    }

    final int getWeaponActionCost(boolean param0) {
        int var2;
        if (EquipmentCatalog.field_c[this.field_nb.field_g].field_p == 0) {
          var2 = EquipmentCatalog.field_c[this.field_nb.field_g].field_b[0];
          if (Terraphoenix.field_V != 0) {
            var2 = EquipmentCatalog.field_c[this.field_nb.field_g].field_b[1];
          }
        } else {
          var2 = EquipmentCatalog.field_c[this.field_nb.field_g].field_b[1];
        }
        if ((this.field_nb.field_g == 8 ||
          this.field_nb.field_g == 9) &&
          this.field_Z != null) {
          var2 = var2 * 2;
        }
        if (this.field_ab > 0) {
          var2 = EquipmentCatalog.field_c[this.field_nb.field_g].field_b[2];
        }
        if (param0) {
          field_bb = (String) null;
        }
        var2 = this.field_v * var2 / 100;
        if (this.field_B == 0) {
          var2 = var2 + var2 / 2;
        }
        if (1 > var2) {
          var2 = 1;
        }
        return var2;
    }

    private final double computeWeaponAccuracy(boolean param0) {
        double var2 = 0.0;
        if (1 == this.field_B) {
          var2 = (double)EquipmentCatalog.field_c[this.field_nb.field_g].field_g[0];
        }
        if (this.field_B == 0) {
          var2 = (double)EquipmentCatalog.field_c[this.field_nb.field_g].field_g[1];
        }
        if (param0) {
          this.applyDamage((byte) 27, 16);
        }
        if (EquipmentCatalog.field_c[this.field_nb.field_g].field_p == 2) {
          var2 = var2 + (double)this.field_ab;
        }
        if ((this.field_nb.field_g == 8 || this.field_nb.field_g == 9) &&
          null != this.field_Z) {
          var2 = var2 * 4.0 / 5.0;
        }
        if ((12 == this.field_nb.field_g || 13 == this.field_nb.field_g) &&
          null != this.field_Z) {
          var2 = var2 * 3.0 / 4.0;
        }
        if (14 == this.field_nb.field_g &&
          null != this.field_Z) {
          var2 = 2.0 * var2 / 3.0;
        }
        return var2;
    }

    BattleUnit(int param0, int param1) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        var8 = Terraphoenix.field_V;
        this.field_ib = false;
        this.field_p = 0;
        this.field_b = null;
        this.field_nb = null;
        this.field_Z = null;
        this.field_eb = null;
        this.field_g = new BattleIndicator();
        this.field_x = (int)(16777215.0 * Math.random());
        this.field_s = false;
        this.field_C = 1;
        var3 = Archive.field_a;
        this.field_t = param0;
        this.field_db = false;
        this.field_P = ArchiveIndex.field_q[this.field_t].field_c[var3];
        if (param1 == 0 &&
          null != AgeValidator.field_q) {
          this.field_P = ArchiveIndex.field_q[this.field_t].field_c[0];
        }
        this.field_T = 0;
        this.field_u = ArchiveIndex.field_q[this.field_t].field_g[var3];
        if (param1 == 0 &&
          null != AgeValidator.field_q) {
          this.field_u = 0;
        }
        regionExit1: {
          regionExit2: {
            regionExit3: {
              regionExit4: {
                regionExit5: {
                  regionExit6: {
                    regionExit7: {
                      boolean decompiledFrameRemainder0 = true;
                      this.field_m = ArchiveIndex.field_q[this.field_t].field_b[var3];
                      this.field_jb = ArchiveIndex.field_q[this.field_t].field_a[var3];
                      this.field_y = ArchiveIndex.field_q[this.field_t].field_e[var3];
                      this.field_I = ArchiveIndex.field_q[this.field_t].field_e[var3];
                      this.field_K = ArchiveIndex.field_q[this.field_t].field_d;
                      this.field_U = (int)(8.0 * Math.random());
                      this.field_z = 0;
                      this.field_X = 0;
                      this.field_Y = false;
                      this.field_k = false;
                      this.field_S = false;
                      this.field_d = 0;
                      this.field_q = 0;
                      this.field_A = 0;
                      this.field_n = 0;
                      this.field_w = 0;
                      this.field_r = null;
                      this.field_ab = 0;
                      var4 = 0;
                      this.field_B = 1;
                      var5 = 0;
                      var7 = param0;
                      if ((var7 != 0) &&
                        (decompiledFrameRemainder0 = (var7 != 1 ||
                        var8 != 0))) {
                        if (var7 == 2) {
                          break regionExit7;
                        }
                        if (var7 == 3 &&
                          var8 == 0) {
                          break regionExit6;
                        }
                        if (var7 == 4 &&
                          var8 == 0) {
                          break regionExit5;
                        }
                        if (var7 == 5 &&
                          var8 == 0) {
                          break regionExit5;
                        }
                        if (var7 == 6 &&
                          var8 == 0) {
                          break regionExit4;
                        }
                        if (7 == var7 &&
                          var8 == 0) {
                          break regionExit3;
                        }
                        if (var7 != 9) {
                          break regionExit1;
                        }
                        if (var8 == 0) {
                          break regionExit2;
                        }
                      }
                      if (decompiledFrameRemainder0) {
                        var4 = (int)(Math.random() * 2.0);
                        if (ClientStartupAndLoginServices.field_c + param1 >= 1 &&
                          50.0 > 100.0 * Math.random()) {
                          var4 = 3;
                        }
                        if (1 <= param1 + ClientStartupAndLoginServices.field_c &&
                          var4 != 3 &&
                          Math.random() * 100.0 < 20.0) {
                          var4 = 2;
                        }
                        if (param1 + ClientStartupAndLoginServices.field_c >= 3 &&
                          10.0 > Math.random() * 100.0) {
                          var4 = 4;
                        }
                        if (4 <= param1 + ClientStartupAndLoginServices.field_c) {
                          var5 = (int)(2.0 * Math.random());
                        }
                        if (param1 + ClientStartupAndLoginServices.field_c >= 5 &&
                          Math.random() * 100.0 < 50.0) {
                          var4 = 2;
                        }
                        if (param1 + ClientStartupAndLoginServices.field_c >= 6 &&
                          10.0 > Math.random() * 100.0) {
                          var4 = 18;
                        }
                        if (7 <= param1 + ClientStartupAndLoginServices.field_c &&
                          Math.random() * 100.0 < 25.0) {
                          var4 = 4;
                        }
                        if (ClientStartupAndLoginServices.field_c + param1 >= 8 &&
                          100.0 * Math.random() < 50.0) {
                          var4 = 2;
                        }
                        if (9 <= param1 + ClientStartupAndLoginServices.field_c) {
                          var5 = (int)(4.0 * Math.random());
                        }
                        if (ClientStartupAndLoginServices.field_c + param1 >= 10 &&
                          25.0 > 100.0 * Math.random()) {
                          var4 = 4;
                        }
                        if (var4 != 0 &&
                          var4 != 3) {
                          break regionExit1;
                        }
                        if (!(100.0 * Math.random() < 50.0)) {
                          break regionExit1;
                        }
                        var4 = 1;
                        if (var8 == 0) {
                          break regionExit1;
                        }
                      }
                      var4 = 8;
                      if (10.0 > Math.random() * 100.0 ||
                        6 <= param1) {
                        var4 = 9;
                      }
                      if ((var4 == 8 ||
                        var4 == 12) &&
                        param1 >= 5) {
                        var5 = (int)(Math.random() * 2.0);
                      }
                      this.field_z = 0;
                      if (var8 == 0) {
                        break regionExit1;
                      }
                    }
                    var4 = 8;
                    if (Math.random() * 100.0 < 10.0 ||
                      6 <= param1) {
                      var4 = 9;
                    }
                    if ((8 == var4 ||
                      var4 == 12) &&
                      5 <= param1) {
                      var5 = (int)(Math.random() * 2.0);
                    }
                    if (param1 >= 7 &&
                      var4 == 8) {
                      var4 = 12;
                    }
                    this.field_z = 0;
                    if (param1 < 8) {
                      break regionExit1;
                    }
                    if (var4 != 9) {
                      break regionExit1;
                    }
                    var4 = 13;
                    if (var8 == 0) {
                      break regionExit1;
                    }
                  }
                  var4 = 8;
                  if (param1 >= 7 &&
                    var4 == 8) {
                    var4 = 12;
                  }
                  var5 = (int)(Math.random() * 2.0);
                  this.field_z = 0;
                  if (var8 == 0) {
                    break regionExit1;
                  }
                }
                var4 = 13;
                if (50.0 > Math.random() * 100.0) {
                  var4 = 14;
                }
                if (Math.random() * 100.0 < 10.0) {
                  var4 = 15;
                }
                if (var4 == 13) {
                  var5 = (int)(2.0 * Math.random());
                }
                this.field_z = (int)(Math.random() * 2.0);
                if (var8 == 0) {
                  break regionExit1;
                }
              }
              this.field_s = true;
              this.field_z = 3;
              var4 = 14;
              if (var8 == 0) {
                break regionExit1;
              }
            }
            var4 = 2;
            this.field_C = 0;
            var6 = (int)(Math.random() * 12.0);
            if (0 == var6) {
              this.field_x = 16631189;
            }
            if (var6 == 1) {
              this.field_x = 16372667;
            }
            if (var6 == 2) {
              this.field_x = 13479061;
            }
            if (3 == var6) {
              this.field_x = 13874308;
            }
            if (var6 == 4) {
              this.field_x = 16765308;
            }
            if (var6 == 5) {
              this.field_x = 16761997;
            }
            if (6 == var6) {
              this.field_x = 16757368;
            }
            if (var6 == 7) {
              this.field_x = 16764575;
            }
            if (var6 == 8) {
              this.field_x = 7493177;
            }
            if (var6 == 9) {
              this.field_x = 16768405;
            }
            if (var6 == 10) {
              this.field_x = 9925196;
            }
            if (var6 != 11) {
              break regionExit1;
            }
            this.field_x = 15121038;
            if (var8 == 0) {
              break regionExit1;
            }
          }
          var4 = 20;
        }
        this.field_nb = new EquipmentInstance(var4);
        this.field_nb.field_c = 1000;
        if (var5 > 0) {
          if (param0 != 0) {
            this.field_b = new EquipmentInstance(11);
            this.field_b.field_d = var5;
          }
          if (param0 == 0) {
            this.field_b = new EquipmentInstance(5);
            this.field_b.field_d = var5;
          }
        }
        this.field_v = this.field_jb;
        this.field_mb = this.field_P;
        this.field_J = this.field_m;
        this.field_fb = this.field_u;
    }

    BattleUnit(SquadMemberProfile param0) {
        RuntimeException stackIn_40_0 = null;
        StringBuilder stackIn_40_1 = null;
        String stackIn_41_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        this.field_ib = false;
        this.field_p = 0;
        this.field_b = null;
        this.field_nb = null;
        this.field_Z = null;
        this.field_eb = null;
        try {
          this.field_g = new BattleIndicator();
          this.field_Z = param0;
          this.field_s = false;
          this.field_db = true;
          this.field_C = 0;
          this.field_P = this.field_Z.field_t;
          this.field_mb = this.field_P;
          this.field_u = LoginDialogAndParagraphLayout.field_a[this.field_Z.field_m.field_f].field_g;
          this.field_fb = this.field_u;
          this.field_m = LoginDialogAndParagraphLayout.field_a[this.field_Z.field_m.field_f].field_d;
          this.field_J = this.field_m;
          this.field_Z.recalculateEquipmentLoad((byte) 35);
          this.field_jb = this.field_Z.field_w;
          this.field_nb = this.field_Z.field_b;
          this.field_eb = this.field_Z.field_A;
          this.field_v = this.field_jb;
          this.field_U = (int)(Math.random() * 8.0);
          if (this.field_Z.field_d == 0) {
            this.field_x = 16631189;
          }
          if (this.field_Z.field_d == 1) {
            this.field_x = 16372667;
          }
          if (2 == this.field_Z.field_d) {
            this.field_x = 13479061;
          }
          if (this.field_Z.field_d == 3) {
            this.field_x = 13874308;
          }
          if (this.field_Z.field_d == 4) {
            this.field_x = 16765308;
          }
          if (5 == this.field_Z.field_d) {
            this.field_x = 16761997;
          }
          if (this.field_Z.field_d == 6) {
            this.field_x = 16757368;
          }
          if (this.field_Z.field_d == 7) {
            this.field_x = 16764575;
          }
          if (this.field_Z.field_d == 8) {
            this.field_x = 7493177;
          }
          if (9 == this.field_Z.field_d) {
            this.field_x = 16768405;
          }
          if (this.field_Z.field_d == 10) {
            this.field_x = 9925196;
          }
          this.field_ab = 0;
          this.field_k = true;
          this.field_X = 0;
          this.field_n = 0;
          this.field_Y = false;
          this.field_B = 1;
          this.field_r = null;
          this.field_q = 0;
          if (this.field_Z.field_d == 11) {
            this.field_x = 15121038;
          }
          this.field_d = 0;
          this.field_S = false;
          this.field_A = 0;
          if (this.field_Z.field_A == null) {
            this.field_Z.field_A = new EquipmentInstance(0);
            this.field_Z.field_A.field_d = 8;
          }
          if (this.field_nb == null) {
            this.field_eb = null;
            this.field_nb = this.field_Z.field_A;
          }
          this.field_t = 7;
          if (null != this.field_nb &&
            this.field_nb.field_g == 17) {
            this.field_J = this.field_J + 50;
            this.field_eb = null;
            this.field_m = this.field_m + 50;
            this.field_nb = this.field_Z.field_A;
          }
          if (null != this.field_nb) {
            this.field_nb.refillEquipmentAmmunition(0);
          }
          if (this.field_eb != null) {
            this.field_eb.refillEquipmentAmmunition(0);
          }
          this.field_y = this.field_Z.field_B;
          this.field_I = this.field_Z.field_q;
          this.field_K = this.field_Z.field_n + " " + this.field_Z.field_z;
          this.field_b = this.field_Z.field_i;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_40_0 = var2;
          stackIn_40_1 = new StringBuilder().append("r.<init>(");
          if (param0 == null) {
            stackIn_41_2 = "null";
          } else {
            stackIn_41_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_40_0), ((StringBuilder) (Object) stackIn_40_1).append(stackIn_41_2).append(')').toString());
        }
    }

    static {
        field_lb = "OK";
        field_o = "Accept";
        field_Q = new IntrusiveDeque();
        field_kb = "You currently do not have access to a research facility, so research on new equipment cannot be carried out.";
        field_V = 0;
        field_bb = "Service unavailable";
    }
}
