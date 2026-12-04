/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FriendlyFirePenalty extends ScoreModifier {
    static String field_k;
    static boolean field_i;
    static String field_g;
    static BinaryBitmapFont field_l;
    static String field_j;
    static long field_h;

    final static void sortAndLimitRankingRows(int param0, int param1) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = CrazyCrystals.field_B;
        try {
          WallTile.sortRankingIndexRange(GuestPlayConfirmationForm.field_F, param0, SecondaryNodeDeque.field_c, true, PlayerExplosionAnimation.field_m, (byte) 119, 0);
          for (var2_int = 0; SecondaryNodeDeque.field_c > var2_int; var2_int++) {
            ClientErrorReporter.field_d[var2_int + param0] = var2_int;
          }
          if (param1 != 240) {
            return;
          }
          WallTile.sortRankingIndexRange(ResourceArchive.field_i, param0 + param0, SecondaryNodeDeque.field_c + param0, false, PlayerElectrocutionAnimation.field_i, (byte) 119, param0);
          if (param0 < SecondaryNodeDeque.field_c) {
            SecondaryNodeDeque.field_c = param0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "go.C(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_l = null;
        if (param0 < 48) {
          FriendlyFirePenalty.clearDeclaredStaticReferences((byte) -69);
        }
        field_g = null;
        field_j = null;
        field_k = null;
    }

    final int countPlayerApplications(int param0, byte param1) {
        int var3 = 45 % ((55 - param1) / 50);
        return PlayerResultState.field_a[param0].field_l;
    }

    FriendlyFirePenalty(String param0, int param1, int param2, int param3) {
        super(param0, param1, param2, param3);
    }

    final static void clearMeshDepthBucketCounts(int param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = CrazyCrystals.field_B;
        try {
          if (param0 != -21587) {
            return;
          }
          var5 = EditableTextField.field_J;
          var1 = var5;
          var2 = 0;
          var3 = var5.length;
          while (var2 < var3) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1_ref), "go.B(" + param0 + ')');
        }
    }

    final static void readAccountResponseAndClearFlag(int param0) {
        NameCheckAndPixelEffects.field_b = false;
        ConfirmedEmailAvailabilityValidator.field_n.readUnsignedByte(param0 ^ 287);
        if (param0 != 480) {
          field_l = (BinaryBitmapFont) null;
        }
    }

    final static void drawFramedBoardBackdrop(int param0, int param1, boolean param2) {
        int var3_int = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        RgbSprite var8 = null;
        int var9 = 0;
        int var10 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var9Lifetime1;
        int var9Lifetime2;
        var10 = CrazyCrystals.field_B;
        try {
          var3_int = 228 - 12 * param1;
          var4 = param1 * 12 + 252;
          var5 = 228 - 12 * param0;
          var6 = 12 * param0 + 252;
          SoftwareRasterizer.fillRectangleAlpha(0, 0, 480, var5, 0, 64);
          SoftwareRasterizer.fillRectangleAlpha(0, var5, var3_int, -var5 + var6, 0, 64);
          SoftwareRasterizer.fillRectangleAlpha(var3_int, var5, -var3_int + var4, -var5 + var6, 0, 192);
          SoftwareRasterizer.fillRectangleAlpha(var4, var5, 480 - var4, var6 - var5, 0, 64);
          SoftwareRasterizer.fillRectangleAlpha(0, var6, 480, 480 - var6, 0, 64);
          var7 = IntrusiveDequeIterator.field_d[0][0].getTileTerrainTheme((byte) -46);
          var8 = FirstTryBonus.field_g[var7][0];
          for (var9 = -1; param1 >= var9; var9++) {
            var8.drawScaled(-(param1 * 12) + (240 + 24 * var9), 234 - param0 * 12 - 24, 24, 36);
          }
          var9Lifetime1 = 0;
          if (param2) {
            field_l = (BinaryBitmapFont) null;
          }
          while (var9Lifetime1 < param0) {
            var8.drawScaled(-24 + (240 - param1 * 12), var9Lifetime1 * 24 + (-(param0 * 12) + 234), 24, 36);
            var8.drawScaled(240 + param1 * 12, 234 - 12 * param0 + var9Lifetime1 * 24, 24, 36);
            var9Lifetime1++;
          }
          for (var9Lifetime2 = -1; var9Lifetime2 <= param1; var9Lifetime2++) {
            var8.drawScaled(var9Lifetime2 * 24 + (240 - 12 * param1), 234 + 12 * param0, 24, 36);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var3), "go.E(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_k = "You cannot play this level yet.";
        field_g = "Your email address is used to identify this account";
        field_j = "Continue";
    }
}
