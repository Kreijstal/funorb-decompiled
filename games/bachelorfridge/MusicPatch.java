/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatch extends IntrusiveNode {
    PcmSample[] field_m;
    byte[] field_f;
    static String field_o;
    MusicPatchEnvelope[] field_l;
    byte[] field_i;
    static IndexedSprite[][] field_g;
    int field_h;
    short[] field_n;
    byte[] field_j;
    private int[] field_k;

    final static void checkStartupProgressGuard(byte param0) {
        if (param0 != -69) {
          MusicPatch.lookupCatalogEffectIndex((byte) 30, 108);
        }
    }

    public static void clearMusicPatchSharedAssets(int param0) {
        if (param0 <= 116) {
          MusicPatch.checkStartupProgressGuard((byte) 21);
        }
        field_g = (IndexedSprite[][]) null;
        field_o = null;
    }

    final boolean prepareSamples(byte[] param0, int param1, SoundCache param2, int[] param3) {
        int var8 = 0;
        int stackIn_21_0 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        Object var7 = null;
        int var9 = 0;
        int var10 = 0;
        var10 = BachelorFridge.field_y;
        try {
          var5_int = 1;
          var6 = 0;
          var7 = null;
          if (param1 != 1436234146) {
            field_o = (String) null;
          }
          for (var8 = 0; var8 < 128; var8++) {
            if (param0 == null ||
              param0[var8] != 0) {
              var9 = this.field_k[var8];
              if (0 != var9) {
                if (var6 != var9) {
                  var6 = var9;
                  var9--;
                  if (0 != (var9 & 1)) {
                    var7 = param2.loadMusicSampleById(var9 >> 2, (byte) 15, param3);
                  } else {
                    var7 = param2.loadSoundEffectById(-52, param3, var9 >> 2);
                  }
                  if (var7 == null) {
                    var5_int = 0;
                  }
                }
                if (var7 != null) {
                  this.field_m[var8] = (PcmSample) (var7);
                  this.field_k[var8] = 0;
                }
              }
            }
          }
          stackIn_21_0 = var5_int;
          return stackIn_21_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_24_0 = var5;
          stackIn_24_1 = new StringBuilder().append("eka.C(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',');
          if (param3 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(')').toString());
        }
    }

    final static int lookupCatalogEffectIndex(byte param0, int param1) {
        if (param0 <= 81) {
          field_g = (IndexedSprite[][]) null;
        }
        String var2 = TextInputWidget.field_E[param1][6];
        var2 = var2.toLowerCase();
        var2 = var2.trim();
        IntegerValueNode var3 = (IntegerValueNode) (PizzaArenaTheme.field_i.get(true, (long)var2.hashCode()));
        return var3.field_h;
    }

    MusicPatch(byte[] param0) {
        int var11_int = 0;
        int incrementValue$0 = 0;
        MusicPatchEnvelope dupTemp$8 = null;
        int incrementValue$6 = 0;
        int var25_int = 0;
        int incrementValue$4 = 0;
        byte[] stackIn_39_0 = null;
        byte[] stackIn_42_0 = null;
        RuntimeException stackIn_207_0 = null;
        StringBuilder stackIn_207_1 = null;
        String stackIn_208_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        byte[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        byte[] var7 = null;
        int var8 = 0;
        int var9 = 0;
        byte[] var10 = null;
        byte[] var11 = null;
        int var12 = 0;
        int var13_int = 0;
        MusicPatchEnvelope[] var13 = null;
        int var14 = 0;
        int var15_int = 0;
        byte[] var15 = null;
        MusicPatchEnvelope var15_ref = null;
        byte[] var16 = null;
        int var16_int = 0;
        int var17 = 0;
        byte[] var18 = null;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        Object var25 = null;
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
        int var37 = 0;
        PacketBuffer var38 = null;
        byte[] var39 = null;
        MusicPatchEnvelope var40 = null;
        byte[] var41 = null;
        byte[] var42 = null;
        byte[] var43 = null;
        byte[] var44 = null;
        MusicPatchEnvelope var45 = null;
        byte[] var46 = null;
        byte[] var47 = null;
        MusicPatchEnvelope var48 = null;
        MusicPatchEnvelope var49 = null;
        MusicPatchEnvelope var50 = null;
        MusicPatchEnvelope var51 = null;
        MusicPatchEnvelope var52 = null;
        byte[] var53 = null;
        byte[] var54 = null;
        byte[] var55 = null;
        byte[] var56 = null;
        byte[] var57 = null;
        byte[] var58 = null;
        int var5Lifetime1;
        int var8Lifetime1;
        int var19Lifetime1;
        int var19Lifetime2;
        int var19Lifetime3;
        int var19Lifetime4;
        int var19Lifetime5;
        int var19Lifetime6;
        int var20Lifetime1;
        int var20Lifetime2;
        int var20Lifetime3;
        int var20Lifetime4;
        int var20Lifetime5;
        int var20Lifetime6;
        int var21Lifetime1;
        int var21Lifetime2;
        int var21Lifetime3;
        int var21Lifetime4;
        int var23Lifetime1;
        int var24Lifetime1;
        int var26Lifetime1;
        int var27Lifetime1;
        int var27Lifetime2;
        int var27Lifetime3;
        int var27Lifetime4;
        int var27Lifetime5;
        int var27Lifetime6;
        int var27Lifetime7;
        int var27Lifetime8;
        int var27Lifetime9;
        int var27Lifetime10;
        int var27Lifetime11;
        int var27Lifetime12;
        int var28Lifetime1;
        int var29Lifetime1;
        int var29Lifetime2;
        int var29Lifetime3;
        int var29Lifetime4;
        int var30Lifetime1;
        int var31Lifetime1;
        int var32Lifetime1;
        int var33Lifetime1;
        int var34Lifetime1;
        int var14Lifetime1;
        int var14Lifetime2;
        int var14Lifetime3;
        int var16_intLifetime1;
        int var29Lifetime5;
        int var30Lifetime2;
        int var27Lifetime6Lifetime1;
        int var27Lifetime7Lifetime1;
        int var29Lifetime3Lifetime1;
        int var29Lifetime4Lifetime1;
        int var30Lifetime1Lifetime1;
        int var30Lifetime1Lifetime2;
        int var31Lifetime1Lifetime1;
        try {
          this.field_m = new PcmSample[128];
          this.field_l = new MusicPatchEnvelope[128];
          this.field_i = new byte[128];
          this.field_j = new byte[128];
          this.field_k = new int[128];
          this.field_f = new byte[128];
          this.field_n = new short[128];
          var38 = new PacketBuffer(param0);
          for (var3 = 0; 0 != var38.payload[var3 + var38.position]; var3++) {
          }
          var55 = new byte[var3];
          var42 = var55;
          var4 = var42;
          for (var5 = 0; var5 < var3; var5++) {
            var4[var5] = var38.readByte(true);
          }
          var3++;
          var38.position = var38.position + 1;
          var5Lifetime1 = var38.position;
          var38.position = var38.position + var3;
          for (var6 = 0; var38.payload[var38.position + var6] != 0; var6++) {
          }
          var56 = new byte[var6];
          var43 = var56;
          var7 = var43;
          for (var8 = 0; var6 > var8; var8++) {
            var7[var8] = var38.readByte(true);
          }
          var6++;
          var38.position = var38.position + 1;
          var8Lifetime1 = var38.position;
          var38.position = var38.position + var6;
          for (var9 = 0; var38.payload[var38.position + var9] != 0; var9++) {
          }
          var57 = new byte[var9];
          var44 = var57;
          var10 = var44;
          for (var11_int = 0; var9 > var11_int; var11_int++) {
            var10[var11_int] = var38.readByte(true);
          }
          var9++;
          var38.position = var38.position + 1;
          var53 = new byte[var9];
          var39 = var53;
          var11 = var39;
          if (var9 > 1) {
            var53[1] = (byte) 1;
            var12 = 2;
            var13_int = 1;
            for (var14 = 2; var14 < var9; var14++) {
              var15_int = var38.readUnsignedByte(16711935);
              if (var15_int == 0) {
                incrementValue$0 = var12;
                var12++;
                var13_int = incrementValue$0;
              } else {
                if (var15_int <= var13_int) {
                  var15_int--;
                }
                var13_int = var15_int;
              }
              var11[var14] = (byte)var13_int;
            }
          } else {
            var12 = var9;
          }
          var13 = new MusicPatchEnvelope[var12];
          for (var14Lifetime1 = 0; var13.length > var14Lifetime1; var14Lifetime1++) {
            dupTemp$8 = new MusicPatchEnvelope();
            var13[var14Lifetime1] = dupTemp$8;
            var40 = dupTemp$8;
            var15_ref = var40;
            var16_int = var38.readUnsignedByte(16711935);
            if (0 < var16_int) {
              var15_ref.field_j = new byte[2 * var16_int];
            }
            var16_intLifetime1 = var38.readUnsignedByte(16711935);
            if (var16_intLifetime1 > 0) {
              var15_ref.field_b = new byte[2 + 2 * var16_intLifetime1];
              var40.field_b[1] = (byte)64;
            }
          }
          var14Lifetime2 = var38.readUnsignedByte(16711935);
          if (var14Lifetime2 > 0) {
            stackIn_39_0 = new byte[2 * var14Lifetime2];
          } else {
            stackIn_39_0 = null;
          }
          var58 = stackIn_39_0;
          var46 = var58;
          var15 = var46;
          var14Lifetime3 = var38.readUnsignedByte(16711935);
          if (0 >= var14Lifetime3) {
            stackIn_42_0 = null;
          } else {
            stackIn_42_0 = new byte[var14Lifetime3 * 2];
          }
          var47 = stackIn_42_0;
          var16 = var47;
          for (var17 = 0; var38.payload[var38.position + var17] != 0; var17++) {
          }
          var54 = new byte[var17];
          var41 = var54;
          var18 = var41;
          for (var19 = 0; var19 < var17; var19++) {
            var18[var19] = var38.readByte(true);
          }
          var17++;
          var38.position = var38.position + 1;
          var19Lifetime1 = 0;
          for (var20 = 0; var20 < 128; var20++) {
            var19Lifetime1 = var19Lifetime1 + var38.readUnsignedByte(16711935);
            this.field_n[var20] = (short)var19Lifetime1;
          }
          var19Lifetime2 = 0;
          for (var20Lifetime1 = 0; var20Lifetime1 < 128; var20Lifetime1++) {
            var19Lifetime2 = var19Lifetime2 + var38.readUnsignedByte(16711935);
            this.field_n[var20Lifetime1] = (short)(this.field_n[var20Lifetime1] + (var19Lifetime2 << 8));
          }
          var20Lifetime2 = 0;
          var21 = 0;
          var22 = 0;
          for (var23 = 0; var23 < 128; var23++) {
            if (var20Lifetime2 == 0) {
              if (var54.length > var21) {
                var20Lifetime2 = var18[var21++];
              } else {
                var20Lifetime2 = -1;
              }
              var22 = var38.readVarInt(-1);
            }
            this.field_n[var23] = (short)(this.field_n[var23] + (MissileLaunchTileReveal.bitwiseAnd(2, var22 - 1) << 14));
            var20Lifetime2--;
            this.field_k[var23] = var22;
          }
          var20Lifetime3 = 0;
          var21Lifetime1 = 0;
          var23Lifetime1 = 0;
          for (var24 = 0; var24 < 128; var24++) {
            if (this.field_k[var24] != 0) {
              if (var20Lifetime3 == 0) {
                if (var55.length <= var21Lifetime1) {
                  var20Lifetime3 = -1;
                } else {
                  var20Lifetime3 = var4[var21Lifetime1++];
                }
                incrementValue$6 = var5Lifetime1;
                var5Lifetime1++;
                var23Lifetime1 = var38.payload[incrementValue$6] - 1;
              }
              this.field_j[var24] = (byte)var23Lifetime1;
              var20Lifetime3--;
            }
          }
          var21Lifetime2 = 0;
          var20Lifetime4 = 0;
          var24Lifetime1 = 0;
          for (var25_int = 0; var25_int < 128; var25_int++) {
            if (this.field_k[var25_int] != 0) {
              if (var20Lifetime4 == 0) {
                if (var56.length <= var21Lifetime2) {
                  var20Lifetime4 = -1;
                } else {
                  var20Lifetime4 = var7[var21Lifetime2++];
                }
                incrementValue$4 = var8Lifetime1;
                var8Lifetime1++;
                var24Lifetime1 = var38.payload[incrementValue$4] + 16 << 2;
              }
              this.field_f[var25_int] = (byte)var24Lifetime1;
              var20Lifetime4--;
            }
          }
          var21Lifetime3 = 0;
          var20Lifetime5 = 0;
          var25 = null;
          for (var26 = 0; var26 < 128; var26++) {
            if (this.field_k[var26] != 0) {
              if (var20Lifetime5 == 0) {
                var25 = var13[var53[var21Lifetime3]];
                if (var21Lifetime3 >= var57.length) {
                  var20Lifetime5 = -1;
                } else {
                  var20Lifetime5 = var10[var21Lifetime3++];
                }
              }
              this.field_l[var26] = (MusicPatchEnvelope) (var25);
              var20Lifetime5--;
            }
          }
          var21Lifetime4 = 0;
          var20Lifetime6 = 0;
          var26Lifetime1 = 0;
          for (var27 = 0; 128 > var27; var27++) {
            if (var20Lifetime6 == 0) {
              if (var21Lifetime4 >= var54.length) {
                var20Lifetime6 = -1;
              } else {
                var20Lifetime6 = var18[var21Lifetime4++];
              }
              if (0 < this.field_k[var27]) {
                var26Lifetime1 = var38.readUnsignedByte(16711935) + 1;
              }
            }
            var20Lifetime6--;
            this.field_i[var27] = (byte)var26Lifetime1;
          }
          this.field_h = var38.readUnsignedByte(16711935) + 1;
          for (var27Lifetime1 = 0; var12 > var27Lifetime1; var27Lifetime1++) {
            var45 = var13[var27Lifetime1];
            if (null != var45.field_j) {
              for (var29 = 1; var45.field_j.length > var29; var29 += 2) {
                var45.field_j[var29] = var38.readByte(true);
              }
            }
            if (null != var45.field_b) {
              for (var29Lifetime5 = 3; var29Lifetime5 < var45.field_b.length - 2; var29Lifetime5 += 2) {
                var45.field_b[var29Lifetime5] = var38.readByte(true);
              }
            }
          }
          if (null != var15) {
            for (var27Lifetime2 = 1; var27Lifetime2 < var58.length; var27Lifetime2 += 2) {
              var15[var27Lifetime2] = var38.readByte(true);
            }
          }
          if (var16 != null) {
            for (var27Lifetime3 = 1; var27Lifetime3 < var47.length; var27Lifetime3 += 2) {
              var16[var27Lifetime3] = var38.readByte(true);
            }
          }
          for (var27Lifetime4 = 0; var12 > var27Lifetime4; var27Lifetime4++) {
            var48 = var13[var27Lifetime4];
            if (var48.field_b != null) {
              var19Lifetime3 = 0;
              for (var29Lifetime1 = 2; var48.field_b.length > var29Lifetime1; var29Lifetime1 += 2) {
                var19Lifetime3 = var19Lifetime3 + (1 + var38.readUnsignedByte(16711935));
                var48.field_b[var29Lifetime1] = (byte)var19Lifetime3;
              }
            }
          }
          for (var27Lifetime5 = 0; var27Lifetime5 < var12; var27Lifetime5++) {
            var49 = var13[var27Lifetime5];
            if (var49.field_j != null) {
              var19Lifetime4 = 0;
              for (var29Lifetime2 = 2; var29Lifetime2 < var49.field_j.length; var29Lifetime2 += 2) {
                var19Lifetime4 = var38.readUnsignedByte(16711935) + var19Lifetime4 + 1;
                var49.field_j[var29Lifetime2] = (byte)var19Lifetime4;
              }
            }
          }
          if (var15 != null) {
            var19Lifetime5 = var38.readUnsignedByte(16711935);
            var15[0] = (byte)var19Lifetime5;
            for (var27Lifetime6 = 2; var58.length > var27Lifetime6; var27Lifetime6 += 2) {
              var19Lifetime5 = var38.readUnsignedByte(16711935) + var19Lifetime5 + 1;
              var15[var27Lifetime6] = (byte)var19Lifetime5;
            }
            var27Lifetime6Lifetime1 = var58[0];
            var28 = var58[1];
            for (var29Lifetime3 = 0; var29Lifetime3 < var27Lifetime6Lifetime1; var29Lifetime3++) {
              this.field_i[var29Lifetime3] = (byte)(32 + var28 * this.field_i[var29Lifetime3] >> 6);
            }
            var29Lifetime3Lifetime1 = 2;
            while (var29Lifetime3Lifetime1 < var58.length) {
              var30 = var58[var29Lifetime3Lifetime1];
              var31 = var15[var29Lifetime3Lifetime1 + 1];
              var32 = (var30 - var27Lifetime6Lifetime1) / 2 + var28 * (var30 - var27Lifetime6Lifetime1);
              for (var33 = var27Lifetime6Lifetime1; var33 < var30; var33++) {
                var34 = PointerYAndBoardTileState.floorDivide(var30 - var27Lifetime6Lifetime1, false, var32);
                this.field_i[var33] = (byte)(var34 * this.field_i[var33] + 32 >> 6);
                var32 = var32 + (var31 - var28);
              }
              var28 = var31;
              var29Lifetime3Lifetime1 += 2;
              var27Lifetime6Lifetime1 = var30;
            }
            for (var30Lifetime2 = var27Lifetime6Lifetime1; var30Lifetime2 < 128; var30Lifetime2++) {
              this.field_i[var30Lifetime2] = (byte)(var28 * this.field_i[var30Lifetime2] + 32 >> 6);
            }
            var15 = null;
          }
          if (var16 != null) {
            var19Lifetime6 = var38.readUnsignedByte(16711935);
            var16[0] = (byte)var19Lifetime6;
            for (var27Lifetime7 = 2; var47.length > var27Lifetime7; var27Lifetime7 += 2) {
              var19Lifetime6 = var38.readUnsignedByte(16711935) + 1 + var19Lifetime6;
              var16[var27Lifetime7] = (byte)var19Lifetime6;
            }
            var27Lifetime7Lifetime1 = var47[0];
            var28Lifetime1 = var47[1] << 1;
            for (var29Lifetime4 = 0; var29Lifetime4 < var27Lifetime7Lifetime1; var29Lifetime4++) {
              var30Lifetime1 = var28Lifetime1 + (255 & this.field_f[var29Lifetime4]);
              if (var30Lifetime1 < 0) {
                var30Lifetime1 = 0;
              }
              if (var30Lifetime1 > 128) {
                var30Lifetime1 = 128;
              }
              this.field_f[var29Lifetime4] = (byte)var30Lifetime1;
            }
            var29Lifetime4Lifetime1 = 2;
            while (var47.length > var29Lifetime4Lifetime1) {
              var30Lifetime1Lifetime1 = var47[var29Lifetime4Lifetime1];
              var31Lifetime1 = var16[var29Lifetime4Lifetime1 + 1] << 1;
              var32Lifetime1 = (-var27Lifetime7Lifetime1 + var30Lifetime1Lifetime1) / 2 + (var30Lifetime1Lifetime1 - var27Lifetime7Lifetime1) * var28Lifetime1;
              var37 = var27Lifetime7Lifetime1;
              var33Lifetime1 = var37;
              while (var30Lifetime1Lifetime1 > var37) {
                var34Lifetime1 = PointerYAndBoardTileState.floorDivide(-var27Lifetime7Lifetime1 + var30Lifetime1Lifetime1, false, var32Lifetime1);
                var35 = (255 & this.field_f[var37]) + var34Lifetime1;
                if (var35 < 0) {
                  var35 = 0;
                }
                if (128 < var35) {
                  var35 = 128;
                }
                var32Lifetime1 = var32Lifetime1 + (var31Lifetime1 - var28Lifetime1);
                this.field_f[var37] = (byte)var35;
                var37++;
              }
              var29Lifetime4Lifetime1 += 2;
              var28Lifetime1 = var31Lifetime1;
              var27Lifetime7Lifetime1 = var30Lifetime1Lifetime1;
            }
            for (var30Lifetime1Lifetime2 = var27Lifetime7Lifetime1; var30Lifetime1Lifetime2 < 128; var30Lifetime1Lifetime2++) {
              var31Lifetime1Lifetime1 = var28Lifetime1 + (255 & this.field_f[var30Lifetime1Lifetime2]);
              if (var31Lifetime1Lifetime1 < 0) {
                var31Lifetime1Lifetime1 = 0;
              }
              if (var31Lifetime1Lifetime1 > 128) {
                var31Lifetime1Lifetime1 = 128;
              }
              this.field_f[var30Lifetime1Lifetime2] = (byte)var31Lifetime1Lifetime1;
            }
            var16 = null;
          }
          for (var27Lifetime8 = 0; var12 > var27Lifetime8; var27Lifetime8++) {
            var13[var27Lifetime8].field_e = var38.readUnsignedByte(16711935);
          }
          for (var27Lifetime9 = 0; var27Lifetime9 < var12; var27Lifetime9++) {
            var50 = var13[var27Lifetime9];
            if (var50.field_j != null) {
              var50.field_d = var38.readUnsignedByte(16711935);
            }
            if (null != var50.field_b) {
              var50.field_k = var38.readUnsignedByte(16711935);
            }
            if (var50.field_e > 0) {
              var50.field_h = var38.readUnsignedByte(16711935);
            }
          }
          for (var27Lifetime10 = 0; var12 > var27Lifetime10; var27Lifetime10++) {
            var13[var27Lifetime10].field_c = var38.readUnsignedByte(16711935);
          }
          for (var27Lifetime11 = 0; var27Lifetime11 < var12; var27Lifetime11++) {
            var51 = var13[var27Lifetime11];
            if (0 < var51.field_c) {
              var51.field_l = var38.readUnsignedByte(16711935);
            }
          }
          for (var27Lifetime12 = 0; var12 > var27Lifetime12; var27Lifetime12++) {
            var52 = var13[var27Lifetime12];
            if (var52.field_l > 0) {
              var52.field_g = var38.readUnsignedByte(16711935);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_207_0 = var2;
          stackIn_207_1 = new StringBuilder().append("eka.<init>(");
          if (param0 == null) {
            stackIn_208_2 = "null";
          } else {
            stackIn_208_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_207_0), ((StringBuilder) (Object) stackIn_207_1).append(stackIn_208_2).append(')').toString());
        }
    }

    final void releaseSampleIds(boolean param0) {
        this.field_k = null;
        if (param0) {
          MusicPatch.clearMusicPatchSharedAssets(-113);
        }
    }

    final static void initializeSocialListContainers(UiComponent param0, int param1, UiComponent param2) {
        if (param2.children == null) {
          param2.children = new IntrusiveDeque();
        }
        if (param0.children == null) {
          param0.children = new IntrusiveDeque();
        }
        if (null == EquipmentRequirementAndFriendIndexState.field_m) {
          EquipmentRequirementAndFriendIndexState.field_m = new DualLinkNodeHashTable(64);
        }
        if (HomingMissileSpecial.field_s == null) {
          HomingMissileSpecial.field_s = new DualLinkNodeHashTable(64);
        }
        if (param1 > -45) {
          return;
        }
        try {
          FridgeStainPlacement.field_j = param2.children;
          HazmatAnimation.field_v = param0.children;
          DualLinkNode.clearSocialLists(-55);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "eka.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_o = "You are invited to <%0>'s game.";
    }
}
