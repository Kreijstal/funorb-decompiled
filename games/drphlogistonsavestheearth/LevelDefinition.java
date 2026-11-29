/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelDefinition {
    static IndexedSprite[] field_g;
    static String field_b;
    static IndexedSprite[] field_f;
    static String field_a;
    int[] field_h;
    LevelActor[] field_c;
    static IndexedSprite[] field_e;
    static String field_d;

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          return;
        }
        field_d = null;
        field_b = null;
        field_g = null;
        field_f = null;
        field_e = null;
        field_a = null;
    }

    final static void prepareSortedRankingRows(int param0, int param1) {
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          FullscreenStatusDialog.sortRankingRowIndices(1, BoundedRandomAccessFile.field_f, MusicPatchNode.field_B, BranchingArcEffect.field_b, true, 0, param1);
          var3 = 77 / ((param0 - 21) / 63);
          for (var2_int = 0; BranchingArcEffect.field_b > var2_int; var2_int++) {
            ProgressPacketAndFixedPointSupport.field_a[var2_int + param1] = var2_int;
          }
          FullscreenStatusDialog.sortRankingRowIndices(1, LevelArchiveSupport.field_b, AlienBackgroundArtwork.field_c, BranchingArcEffect.field_b + param1, false, param1, param1 + param1);
          if (BranchingArcEffect.field_b > param1) {
            BranchingArcEffect.field_b = param1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var2), "mk.A(" + param0 + ',' + param1 + ')');
        }
    }

    LevelDefinition() {
        this.field_c = new LevelActor[8000];
    }

    LevelDefinition(byte[] param0, int param1) {
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        PacketBuffer var14 = null;
        PacketBuffer var15 = null;
        int var7Lifetime1;
        this.field_c = new LevelActor[8000];
        try {
          var14 = new PacketBuffer(param0);
          var15 = var14;
          var4 = var15.readUnsignedByte(31760);
          if (0 == var4) {
            var5 = var15.readInt(-123);
            var6 = var15.readInt(-91);
            this.field_h = new int[var5];
            var15.readByte(-75);
            for (var7 = 0; var7 < var5; var7++) {
              this.field_h[var7] = var14.readUnsignedShort(-788751192);
            }
            for (var7Lifetime1 = 0; var6 > var7Lifetime1; var7Lifetime1++) {
              var8 = var15.readByte(89);
              var9 = var15.readByte(118);
              var11 = var15.readInt(102);
              if (param1 != 0 && (var8 == 5 ||
                11 == var8 ||
                var8 == 17 ||
                var8 == 18 ||
                42 == var8)) {
                var9 = param1;
              }
              var10 = 0;
              var12 = var15.readUnsignedShort(-788751192);
              if (var8 >= 0) {
                this.field_c[var7Lifetime1] = new LevelActor(var8, var9, var10, var11, var12, false);
              }
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_20_0 = var3;
          stackIn_20_1 = new StringBuilder().append("mk.<init>(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_b = "If you do nothing the game will revert to normal view in <%0> second.";
        field_g = new IndexedSprite[8];
        field_a = "Cycle weapon";
        field_d = "Creating your account";
    }
}
