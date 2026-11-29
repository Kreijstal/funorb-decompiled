/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelData extends LevelGrid {
    static String[] field_u;
    int field_r;
    String name;
    static IntrusiveDeque field_t;
    static String field_y;
    int levelIndex;
    static int[] field_w;
    int field_v;
    static IntrusiveDeque field_s;
    static String field_p;

    LevelData(int param0, String param1) {
        super(true, 0, 0);
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int var8 = 0;
        int incrementValue$6 = 0;
        int incrementValue$7 = 0;
        int incrementValue$8 = 0;
        int incrementValue$5 = 0;
        int incrementValue$2 = 0;
        char dupTemp$3 = 0;
        StringBuilder discarded$4 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var9_int = 0;
        StringBuilder var9 = null;
        int var10 = 0;
        String var11 = null;
        byte[][] var22 = null;
        int[][] var23 = null;
        int[][] var24 = null;
        Object var25 = null;
        Object var26 = null;
        CharSequence var27 = null;
        CharSequence var28 = null;
        int var5Lifetime1;
        int var9_intLifetime1;
        int var10Lifetime1;
        int var10Lifetime2;
        var25 = null;
        var26 = null;
        try {
          this.levelIndex = param0;
          var3_int = 16;
          var4 = 16;
          var5 = 0;
          if (param1.charAt(var5) == 42) {
            var5++;
            incrementValue$0 = var5;
            var5++;
            var3_int = DraggableWidgetContainer.decodeBase62Digit(-48, (int) param1.charAt(incrementValue$0));
            incrementValue$1 = var5;
            var5++;
            var4 = DraggableWidgetContainer.decodeBase62Digit(-48, (int) param1.charAt(incrementValue$1));
          }
          var22 = new byte[var3_int][var4];
          var23 = new int[var3_int][var4];
          for (var8 = 0; var8 < var3_int; var8++) {
            for (var9_int = 0; var4 > var9_int; var9_int += 2) {
              incrementValue$6 = var5;
              var5++;
              var10 = DraggableWidgetContainer.decodeBase62Digit(-48, (int) param1.charAt(incrementValue$6));
              var22[var8][var9_int] = (byte)(var10 >> 3);
              incrementValue$7 = var5;
              var5++;
              var23[var8][var9_int] = ByteStorage.decodeLevelTileCharacter(0, (int) param1.charAt(incrementValue$7));
              if (var4 > (1 + var9_int)) {
                var22[var8][var9_int + 1] = (byte)RandomAccessCacheFile.bitwiseAnd(7, var10);
                incrementValue$8 = var5;
                var5++;
                var23[var8][var9_int + 1] = ByteStorage.decodeLevelTileCharacter(0, (int) param1.charAt(incrementValue$8));
              }
            }
          }
          var24 = new int[8][6];
          for (var9_intLifetime1 = 0; var9_intLifetime1 < 8; var9_intLifetime1++) {
            for (var10Lifetime1 = 0; 6 > var10Lifetime1; var10Lifetime1++) {
              incrementValue$5 = var5;
              var5++;
              var24[var9_intLifetime1][var10Lifetime1] = ByteStorage.decodeLevelTileCharacter(0, (int) param1.charAt(incrementValue$5));
            }
          }
          this.setGrids(var23, (byte) 50, var24, var22);
          var9 = new StringBuilder(12);
          while (true) {
            incrementValue$2 = var5;
            var5++;
            dupTemp$3 = param1.charAt(incrementValue$2);
            var10Lifetime2 = dupTemp$3;
            if (dupTemp$3 != 32) {
              discarded$4 = var9.append((char) var10Lifetime2);
              continue;
            }
            break;
          }
          this.name = var9.toString();
          var11 = param1.substring(var5);
          var5Lifetime1 = var11.indexOf('/');
          var27 = (CharSequence) ((Object) var11.substring(0, var5Lifetime1));
          this.field_r = InboundPacketAndTextSupport.parseDecimalInteger(var27, 10);
          var28 = (CharSequence) ((Object) var11.substring(1 + var5Lifetime1));
          this.field_v = InboundPacketAndTextSupport.parseDecimalInteger(var28, 10);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_24_0 = var3;
          stackIn_24_1 = new StringBuilder().append("ea.<init>(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    final static void initializeLogoRasterization(boolean param0) {
        int var1_int = 0;
        double var2 = 0.0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var1_intLifetime1;
        var4 = TrackController.field_F ? 1 : 0;
        try {
          if (param0) {
            field_p = (String) null;
          }
          RasterProjectionViewport.syncViewportToRasterClip();
          ArchiveSource.field_b = 11;
          Base37LoginCredentials.field_d = new int[260];
          for (var1_int = 0; 256 > var1_int; var1_int++) {
            var2 = 15.0;
            Base37LoginCredentials.field_d[var1_int] = (int)(Math.pow((double)((float)var1_int / 256.0f), var2) * 255.0);
          }
          var5 = 256;
          var1_intLifetime1 = var5;
          while (var5 < Base37LoginCredentials.field_d.length) {
            Base37LoginCredentials.field_d[var5] = 255;
            var5++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1), "ea.O(" + param0 + ')');
        }
    }

    final int findPlayerStartColumn(byte param0) {
        int var2 = 0;
        int var3 = 0;
        int var4 = TrackController.field_F ? 1 : 0;
        if (param0 <= 86) {
          return 116;
        }
        for (var2 = 0; 16 > var2; var2++) {
          for (var3 = 0; var3 < 16; var3++) {
            if (this.tileFlags[var2][var3] == 38) {
              return var3;
            }
          }
        }
        throw new IllegalStateException();
    }

    final int findPlayerStartRow(int param0) {
        int var2 = 0;
        int var3 = 0;
        int var4 = TrackController.field_F ? 1 : 0;
        if (param0 != -8299) {
          LevelData.bitLength(true, 12);
        }
        for (var2 = 0; 16 > var2; var2++) {
          for (var3 = 0; var3 < 16; var3++) {
            if (38 == this.tileFlags[var2][var3]) {
              return var2;
            }
          }
        }
        throw new IllegalStateException();
    }

    final static int bitLength(boolean param0, int param1) {
        if (param0) {
          LevelData.clearStaticReferences((byte) 81);
        }
        int var2 = 0;
        if (0 > param1 ||
          param1 >= 65536) {
          param1 = param1 >>> 16;
          var2 += 16;
        }
        if (param1 >= 256) {
          param1 = param1 >>> 8;
          var2 += 8;
        }
        if (16 <= param1) {
          var2 += 4;
          param1 = param1 >>> 4;
        }
        if (param1 >= 4) {
          var2 += 2;
          param1 = param1 >>> 2;
        }
        if (1 <= param1) {
          var2++;
          param1 = param1 >>> 1;
        }
        return param1 + var2;
    }

    public static void clearStaticReferences(byte param0) {
        field_y = null;
        field_w = null;
        field_t = null;
        field_p = null;
        if (param0 != 96) {
          return;
        }
        field_s = null;
        field_u = null;
    }

    static {
        field_u = new String[]{"Waiting for text", "Warte auf Text", "En attente du texte", "Aguardando textos", "Op tekst wachten", "Esperando a texto"};
        field_w = new int[8192];
        field_y = "To server list";
        field_t = new IntrusiveDeque();
        field_s = new IntrusiveDeque();
        field_p = "Back";
    }
}
