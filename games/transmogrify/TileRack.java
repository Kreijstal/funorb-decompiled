/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class TileRack {
    static int field_b;
    static String field_a;
    int originY;
    int originX;
    LetterTile[] tiles;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 > -117) {
          TileRack.clearStaticReferences((byte) 18);
        }
    }

    final void shuffle(int param0) {
        int incrementValue$1 = 0;
        int var2;
        int var3;
        LetterTile var4;
        int var5;
        int var2Lifetime1;
        var5 = Transmogrify.field_A ? 1 : 0;
        if (param0 != -10874) {
          field_a = (String) null;
        }
        var2 = this.tiles.length;
        while (var2 > 1) {
          incrementValue$1 = var2;
          var2--;
          var3 = AccountNameAvailabilityValidator.nextIntBelowBound(incrementValue$1, LeaderboardRequest.field_o, false);
          var4 = this.tiles[var3];
          this.tiles[var3] = this.tiles[var2];
          this.tiles[var2] = var4;
        }
        for (var2Lifetime1 = 0; var2Lifetime1 < this.tiles.length; var2Lifetime1++) {
          if (this.tiles[var2Lifetime1] != null) {
            this.tiles[var2Lifetime1].slot = var2Lifetime1;
            this.tiles[var2Lifetime1].destinationX = var2Lifetime1 * 32 + this.originX;
            if (this.tiles[var2Lifetime1].previousRack == this) {
              this.tiles[var2Lifetime1].previousSlot = var2Lifetime1;
            }
          }
        }
    }

    final void clear(boolean param0) {
        int var2;
        int var3;
        var3 = Transmogrify.field_A ? 1 : 0;
        var2 = 0;
        if (!param0) {
          this.clear(false);
        }
        while (this.tiles.length > var2) {
          if (this.tiles[var2] != null) {
            this.tiles[var2].recycleTile(1);
            this.tiles[var2] = null;
          }
          var2++;
        }
    }

    final void drawTilesInClipRegions(boolean param0, int param1, int param2, int[][] param3, int param4) {
        int var7 = 0;
        int var10 = 0;
        boolean stackIn_13_0 = false;
        boolean stackIn_14_1 = false;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int[][] var6 = null;
        RuntimeException var6_ref = null;
        int[] var8 = null;
        LetterTile[] var9 = null;
        LetterTile var11 = null;
        int var12 = 0;
        int[][] var13 = null;
        var12 = Transmogrify.field_A ? 1 : 0;
        try {
          SoftwareRasterizer.saveClip(PasswordFieldPainter.field_p);
          if (param2 != 3) {
            this.clear(false);
          }
          var13 = param3;
          var6 = var13;
          for (var7 = 0; var13.length > var7; var7++) {
            var8 = var13[var7];
            SoftwareRasterizer.intersectClip(var8[0], var8[1], var8[2], var8[3]);
            var9 = this.tiles;
            for (var10 = 0; var9.length > var10; var10++) {
              var11 = var9[var10];
              if (var11 != null) {
                stackIn_13_0 = param0;
                stackIn_14_1 = (var11.destinationX == var11.x) && (var11.y == var11.destinationY);
                if (stackIn_13_0 ^ stackIn_14_1) {
                  var11.draw(param1, param4, param2 - 2, 0);
                }
              }
            }
            SoftwareRasterizer.restoreClip(PasswordFieldPainter.field_p);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_22_0 = var6_ref;
          stackIn_22_1 = new StringBuilder().append("j.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param4).append(')').toString());
        }
    }

    TileRack(int param0, int param1, int param2) {
        this.originY = param2;
        this.originX = param1;
        this.tiles = new LetterTile[param0];
    }

    static {
        field_b = 0;
        field_a = "Loading...";
    }
}
