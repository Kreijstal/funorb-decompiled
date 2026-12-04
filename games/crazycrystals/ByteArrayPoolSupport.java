/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ByteArrayPoolSupport {
    static int field_b;
    static int field_a;
    static int field_c;
    static RgbSprite[] field_d;

    final static void decodeIndexedSpriteSheet(byte[] param0, boolean param1) {
        byte dupTemp$0 = 0;
        byte dupTemp$1 = 0;
        int stackIn_36_0 = 0;
        int stackIn_37_1 = 0;
        int stackIn_48_0 = 0;
        int stackIn_49_1 = 0;
        RuntimeException stackIn_54_0 = null;
        StringBuilder stackIn_54_1 = null;
        String stackIn_55_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        byte[] var8 = null;
        byte[] var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        PacketBuffer var16 = null;
        PacketBuffer var17 = null;
        byte[] var18 = null;
        byte[] var19 = null;
        byte[] var20 = null;
        byte[] var21 = null;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var4Lifetime5;
        var15 = CrazyCrystals.field_B;
        try {
          var16 = new PacketBuffer(param0);
          var17 = var16;
          var17.position = -2 + param0.length;
          LoginCredentials.field_a = var17.readUnsignedShort((byte) -7);
          MouseWheelInput.field_a = new int[LoginCredentials.field_a];
          PlayerExplosionAnimation.field_k = new int[LoginCredentials.field_a];
          PacketBuffer.field_g = new byte[LoginCredentials.field_a][];
          AccountFormValue.field_a = new boolean[LoginCredentials.field_a];
          SessionMenuAndScoreState.field_c = new int[LoginCredentials.field_a];
          DecodedSpritePixels.field_c = new byte[LoginCredentials.field_a][];
          PlayerExplosionAnimation.field_l = new int[LoginCredentials.field_a];
          var17.position = param0.length - (7 + LoginCredentials.field_a * 8);
          SecondaryIntrusiveDeque.field_c = var17.readUnsignedShort((byte) -7);
          if (!param1) {
            ByteArrayPoolSupport.acquireByteArray((byte) 24, 15);
          }
          CloneableTileOverlay.field_o = var17.readUnsignedShort((byte) -7);
          var3 = (255 & var17.readUnsignedByte(255)) + 1;
          for (var4 = 0; LoginCredentials.field_a > var4; var4++) {
            PlayerExplosionAnimation.field_k[var4] = var16.readUnsignedShort((byte) -7);
          }
          for (var4Lifetime1 = 0; LoginCredentials.field_a > var4Lifetime1; var4Lifetime1++) {
            MouseWheelInput.field_a[var4Lifetime1] = var17.readUnsignedShort((byte) -7);
          }
          for (var4Lifetime2 = 0; LoginCredentials.field_a > var4Lifetime2; var4Lifetime2++) {
            PlayerExplosionAnimation.field_l[var4Lifetime2] = var17.readUnsignedShort((byte) -7);
          }
          for (var4Lifetime3 = 0; var4Lifetime3 < LoginCredentials.field_a; var4Lifetime3++) {
            SessionMenuAndScoreState.field_c[var4Lifetime3] = var17.readUnsignedShort((byte) -7);
          }
          var17.position = -(LoginCredentials.field_a * 8) - 7 + (param0.length - var3 * 3 + 3);
          BouncyBall.field_z = new int[var3];
          for (var4Lifetime4 = 1; var3 > var4Lifetime4; var4Lifetime4++) {
            BouncyBall.field_z[var4Lifetime4] = var17.readUnsignedMedium(false);
            if (BouncyBall.field_z[var4Lifetime4] == 0) {
              BouncyBall.field_z[var4Lifetime4] = 1;
            }
          }
          var17.position = 0;
          for (var4Lifetime5 = 0; LoginCredentials.field_a > var4Lifetime5; var4Lifetime5++) {
            var5 = PlayerExplosionAnimation.field_l[var4Lifetime5];
            var6 = SessionMenuAndScoreState.field_c[var4Lifetime5];
            var7 = var5 * var6;
            var20 = new byte[var7];
            var18 = var20;
            var8 = var18;
            DecodedSpritePixels.field_c[var4Lifetime5] = var20;
            var21 = new byte[var7];
            var19 = var21;
            var9 = var19;
            PacketBuffer.field_g[var4Lifetime5] = var21;
            var10 = 0;
            var11 = var17.readUnsignedByte(255);
            if (0 == (1 & var11)) {
              for (var12 = 0; var12 < var7; var12++) {
                var8[var12] = var17.readByte((byte) 124);
              }
              if ((2 & var11) != 0) {
                for (var12 = 0; var7 > var12; var12++) {
                  dupTemp$0 = var17.readByte((byte) -113);
                  var9[var12] = dupTemp$0;
                  var13 = dupTemp$0;
                  stackIn_48_0 = var10;
                  if (var13 == -1) {
                    stackIn_49_1 = 0;
                  } else {
                    stackIn_49_1 = 1;
                  }
                  var10 = stackIn_48_0 | stackIn_49_1;
                }
              }
            } else {
              for (var12 = 0; var5 > var12; var12++) {
                for (var13 = 0; var13 < var6; var13++) {
                  var8[var12 + var13 * var5] = var17.readByte((byte) -33);
                }
              }
              if (0 != (2 & var11)) {
                for (var12 = 0; var5 > var12; var12++) {
                  for (var13 = 0; var6 > var13; var13++) {
                    dupTemp$1 = var17.readByte((byte) 119);
                    var9[var13 * var5 + var12] = dupTemp$1;
                    var14 = dupTemp$1;
                    stackIn_36_0 = var10;
                    if (var14 == -1) {
                      stackIn_37_1 = 0;
                    } else {
                      stackIn_37_1 = 1;
                    }
                    var10 = stackIn_36_0 | stackIn_37_1;
                  }
                }
              }
            }
            AccountFormValue.field_a[var4Lifetime5] = var10 != 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_54_0 = var2;
          stackIn_54_1 = new StringBuilder().append("h.C(");
          if (param0 == null) {
            stackIn_55_2 = "null";
          } else {
            stackIn_55_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_54_0), ((StringBuilder) (Object) stackIn_54_1).append(stackIn_55_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        if (param0 != 0) {
          ByteArrayPoolSupport.clearStaticReferences(-16);
        }
    }

    final synchronized static byte[] acquireByteArray(byte param0, int param1) {
        int fieldTemp$0 = 0;
        byte[][] fieldTemp$1 = null;
        int fieldTemp$2 = 0;
        int fieldTemp$3 = 0;
        int var2 = 0;
        int dupTemp$4 = 0;
        byte[][] arrayValue$5 = null;
        byte[] var2_ref_byte__;
        byte[] var3;
        byte[] var2_ref_byte__Lifetime1;
        byte[] var2_ref_byte__Lifetime2;
        if (param1 == 100 &&
          WhirlpoolLookupTables.field_e > 0) {
          fieldTemp$0 = WhirlpoolLookupTables.field_e - 1;
          WhirlpoolLookupTables.field_e = WhirlpoolLookupTables.field_e - 1;
          var2_ref_byte__ = KeyCountStep.field_i[fieldTemp$0];
          KeyCountStep.field_i[WhirlpoolLookupTables.field_e] = null;
          return var2_ref_byte__;
        }
        if (param1 == 5000 &&
          SessionMenuAndScoreState.field_e > 0) {
          fieldTemp$1 = StartupRasterAndLoginSupport.field_e;
          fieldTemp$2 = SessionMenuAndScoreState.field_e - 1;
          SessionMenuAndScoreState.field_e = SessionMenuAndScoreState.field_e - 1;
          var2_ref_byte__Lifetime1 = fieldTemp$1[fieldTemp$2];
          StartupRasterAndLoginSupport.field_e[SessionMenuAndScoreState.field_e] = null;
          return var2_ref_byte__Lifetime1;
        }
        if (param0 != 26) {
          field_d = (RgbSprite[]) null;
        }
        if (param1 == 30000 &&
          DropTargetWidgetContainer.field_z > 0) {
          fieldTemp$3 = DropTargetWidgetContainer.field_z - 1;
          DropTargetWidgetContainer.field_z = DropTargetWidgetContainer.field_z - 1;
          var2_ref_byte__Lifetime2 = NineSliceRenderer.field_a[fieldTemp$3];
          NineSliceRenderer.field_a[DropTargetWidgetContainer.field_z] = null;
          return var2_ref_byte__Lifetime2;
        }
        if (null != TextCountingAndTutorialAssets.field_a) {
          for (var2 = 0; FloatingScoreLabel.field_e.length > var2; var2++) {
            if (FloatingScoreLabel.field_e[var2] == param1 &&
              DialogMessagePane.field_K[var2] > 0) {
              dupTemp$4 = DialogMessagePane.field_K[var2] - 1;
              arrayValue$5 = TextCountingAndTutorialAssets.field_a[var2];
              DialogMessagePane.field_K[var2] = dupTemp$4;
              var3 = arrayValue$5[dupTemp$4];
              TextCountingAndTutorialAssets.field_a[var2][DialogMessagePane.field_K[var2]] = null;
              return var3;
            }
          }
        }
        return new byte[param1];
    }

    static {
        StrongCacheEntry.setScaledAnimationTiming(-82, 50);
    }
}
