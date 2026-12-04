/*
 * Decompiled by CFR-JS 0.4.0.
 */
class SpriteImageTextureFilter extends TextureOperator {
    private int field_E;
    static String field_B;
    static String field_A;
    static IndexedSprite[] field_F;
    static MatchResultsRequest field_D;
    int field_C;
    int[] field_y;
    int field_z;

    final static IndexedSprite loadFirstIndexedSpriteById(Archive param0, int param1, int param2, int param3) {
        RuntimeException var4 = null;
        Archive var5 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 4080) {
            var5 = (Archive) null;
            SpriteImageTextureFilter.loadFirstIndexedSpriteById((Archive) null, 40, -33, -13);
          }
          if (SpriteSheetLoader.decodeSpriteSheetFromArchive(124, param3, param2, param0)) {
            return ClientWidgetTheme.createFirstDecodedIndexedSprite((byte) 9);
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("wh.A(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void decodeTextureParameter(byte param0, int param1, PacketBuffer param2) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          if (param1 == 0) {
            this.field_E = param2.readUnsignedShort((byte) -11);
          }
          if (param0 != 110) {
            this.loadTextureDefinitionIfReady(-43);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("wh.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final int getRequiredSpriteGroupId(byte param0) {
        if (param0 != -117) {
          this.field_C = -85;
        }
        return this.field_E;
    }

    int[][] getColorRow(int param0, int param1) {
        int incrementValue$0 = 0;
        int stackIn_6_0 = 0;
        int stackIn_7_1 = 0;
        int[][] var3;
        int[] var4;
        int[] var5;
        int[] var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int[][] var12;
        int[][] var13;
        int[][] var14;
        var11 = Vertigo2.field_L ? 1 : 0;
        var14 = this.field_v.getColorRow(param1, -2);
        var13 = var14;
        var12 = var13;
        var3 = var12;
        if (this.field_v.field_c &&
          this.loadTextureDefinitionIfReady(param0 ^ -27930)) {
          var4 = var14[0];
          var5 = var14[1];
          var6 = var14[2];
          stackIn_6_0 = this.field_z;
          if (this.field_C != QuickChatMenu.field_Vb) {
            stackIn_7_1 = this.field_C * param1 / QuickChatMenu.field_Vb;
          } else {
            stackIn_7_1 = param1;
          }
          var7 = stackIn_6_0 * stackIn_7_1;
          if (this.field_z != StripedProgressWidget.field_M) {
            for (var8 = 0; var8 < StripedProgressWidget.field_M; var8++) {
              var9 = var8 * this.field_z / StripedProgressWidget.field_M;
              var10 = this.field_y[var9 + var7];
              var6[var8] = PlayerContextMenu.bitwiseAnd(var10, 255) << 4;
              var5[var8] = PlayerContextMenu.bitwiseAnd(var10, 65280) >> 4;
              var4[var8] = PlayerContextMenu.bitwiseAnd(16711680, var10) >> 12;
            }
          } else {
            for (var8 = 0; var8 < StripedProgressWidget.field_M; var8++) {
              incrementValue$0 = var7;
              var7++;
              var9 = this.field_y[incrementValue$0];
              var6[var8] = PlayerContextMenu.bitwiseAnd(4080, var9 << 4);
              var5[var8] = PlayerContextMenu.bitwiseAnd(4080, var9 >> 4);
              var4[var8] = PlayerContextMenu.bitwiseAnd(var9, 16711680) >> 12;
            }
          }
        }
        if (param0 != -3780) {
          field_F = (IndexedSprite[]) null;
        }
        return var3;
    }

    public static void clearStaticReferences(int param0) {
        field_F = null;
        field_B = null;
        field_D = null;
        field_A = null;
        if (param0 != 9724) {
          SpriteImageTextureFilter.clearStaticReferences(21);
        }
    }

    public SpriteImageTextureFilter() {
        super(0, false);
        this.field_E = -1;
    }

    final boolean loadTextureDefinitionIfReady(int param0) {
        AlphaIndexedSprite var2 = null;
        if (null != this.field_y) {
          return true;
        }
        if (param0 != 25562) {
          field_D = (MatchResultsRequest) null;
        }
        if (this.field_E >= 0) {
          var2 = 0 > PlayerContextMenu.field_i ? AlphaIndexedSprite.loadFirstAlphaIndexedSprite(IconLabelWidget.field_Hb, this.field_E) : AlphaIndexedSprite.loadFirstAlphaIndexedSpriteByIds(IconLabelWidget.field_Hb, PlayerContextMenu.field_i, this.field_E);
          var2.expandToCanvas();
          this.field_y = var2.toArgbPixels();
          this.field_z = var2.field_h;
          this.field_C = var2.field_i;
          return true;
        }
        return false;
    }

    final void releaseTextureRowCaches(int param0) {
        if (param0 != 2) {
          return;
        }
        super.releaseTextureRowCaches(param0 ^ 0);
        this.field_y = null;
    }

    static {
        field_A = "The account name you use to access RuneScape and other Jagex.com games";
        field_B = "Your friend list is full. Max of 100 for free users, and 200 for members.";
        field_D = null;
    }
}
