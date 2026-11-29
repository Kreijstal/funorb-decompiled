/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SoundEffectPlayback extends IntrusiveNode {
    RawPcmStream field_n;
    int field_l;
    static int[][] field_p;
    IntrusiveNode field_k;
    static int field_m;
    static String field_i;
    static volatile int field_o;
    static String field_j;

    final static int nextGameRandomInt(byte param0, int param1) {
        if (param0 != 57) {
          SoundEffectPlayback.clearSpriteAndSoundReferences((byte) -85);
        }
        return ArchiveSourceManager.nextBoundedRandomInt((byte) -126, param1, EmailAndAppletSupport.field_d);
    }

    final static Sprite createSolidColorSquare(int param0, int param1, byte param2) {
        int var5 = TorChallenge.field_F ? 1 : 0;
        Sprite var3 = new Sprite(param1, param1);
        int var4 = 0;
        if (param2 > -44) {
          SoundEffectPlayback.nextGameRandomInt((byte) -104, 50);
        }
        while (var4 < var3.pixels.length) {
          var3.pixels[var4] = param0;
          var4++;
        }
        return var3;
    }

    final static void buildCharacterPreviewGlowSprites(byte param0, int param1) {
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var5 = 0;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          CommonInterfaceAssets.field_d = new Sprite[3];
          if (param0 > -20) {
            SoundEffectPlayback.clearSpriteAndSoundReferences((byte) 64);
          }
          var2_int = 0;
          var3 = 0;
          for (var4 = 0; var4 < 3; var4++) {
            CommonInterfaceAssets.field_d[var4] = new Sprite(AsyncUrlDownload.field_m[1 + var4].fullWidth + param1 * 2, 2 * param1 + AsyncUrlDownload.field_m[var4 + 1].fullHeight);
            if (AsyncUrlDownload.field_m[1 + var4].fullWidth > var2_int) {
              var2_int = AsyncUrlDownload.field_m[var4 + 1].fullWidth;
            }
            if (var3 < AsyncUrlDownload.field_m[var4 + 1].fullHeight) {
              var3 = AsyncUrlDownload.field_m[1 + var4].fullHeight;
            }
            CommonInterfaceAssets.field_d[var4].bindAsRenderTarget();
            if (0 == var4) {
              SoftwareRasterizer.saveClip(DebouncedFieldValidator.field_f);
              SoftwareRasterizer.intersectClip(0, 0, -(2 * param1) + SoftwareRasterizer.width, SoftwareRasterizer.height);
            }
            AsyncUrlDownload.field_m[1 + var4].drawMask(param1, param1, 16777215);
            if (var4 == 0) {
              SoftwareRasterizer.restoreClip(DebouncedFieldValidator.field_f);
            }
            SoftwareRasterizer.blurRectangle(param1, param1, 0, 0, SoftwareRasterizer.width, SoftwareRasterizer.height);
            SectorCacheStore.field_f.bindAsTarget(-32);
            CommonInterfaceAssets.field_d[var4].trimTransparentBorders();
          }
          TowerAndMenuAssets.field_g = new Sprite(var2_int, var3);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "e.C(" + param0 + ',' + param1 + ')');
        }
    }

    SoundEffectPlayback(RawPcmStream param0, IntrusiveNode param1) {
        try {
          this.field_n = param0;
          this.field_l = param0.getTargetVolume();
          this.field_k = param1;
          this.field_n.setVolume(128 + this.field_l * ArchiveRequest.field_r >> 8);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "e.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void resendPendingRankingQueries(int param0, int param1) {
        int var3 = 0;
        RankingQuery var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 != -1) {
            field_j = (String) null;
          }
          var4 = (RankingQuery) (TowerLevelSession.field_b.first((byte) -29));
          while (var4 != null) {
            HighscoreSubmission.writeRankingQuery((byte) 92, param1, var4);
            var4 = (RankingQuery) (TowerLevelSession.field_b.next(-270));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "e.E(" + param0 + ',' + param1 + ')');
        }
    }

    final static Sprite[] buildBeveledNineSliceSprites(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        int var14 = 0;
        int var9;
        Sprite[] var10;
        Sprite[] var11_ref_ka__;
        int var11;
        int var12;
        Sprite var13;
        int var15;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var12Lifetime1;
        int var12Lifetime2;
        int var12Lifetime3;
        int var12Lifetime4;
        var15 = TorChallenge.field_F ? 1 : 0;
        var9 = param4 + param2 + param8;
        var10 = new Sprite[]{new Sprite(var9, var9), new Sprite(param0, var9), new Sprite(var9, var9), new Sprite(var9, param0), new Sprite(64, 64), new Sprite(var9, param0), new Sprite(var9, var9), new Sprite(param0, var9), new Sprite(var9, var9)};
        var11_ref_ka__ = var10;
        for (var12 = 0; var11_ref_ka__.length > var12; var12++) {
          var13 = var11_ref_ka__[var12];
          for (var14 = 0; var13.pixels.length > var14; var14++) {
            var13.pixels[var14] = param5;
          }
        }
        for (var11 = 0; var11 < param2; var11++) {
          for (var12Lifetime1 = 0; var9 > var12Lifetime1; var12Lifetime1++) {
            var10[6].pixels[var12Lifetime1 + (-1 + var9 - var11) * var9] = param6;
            var10[8].pixels[var12Lifetime1 + (-var11 + (var9 - 1)) * var9] = param6;
            var10[2].pixels[-var11 + (var9 + (-1 + var12Lifetime1 * var9))] = param6;
            var10[8].pixels[var9 * var12Lifetime1 - (var11 + 1 - var9)] = param6;
          }
        }
        for (var11Lifetime1 = 0; param2 > var11Lifetime1; var11Lifetime1++) {
          for (var12Lifetime2 = 0; var12Lifetime2 < var9; var12Lifetime2++) {
            var10[0].pixels[var12Lifetime2 + var9 * var11Lifetime1] = param1;
            var10[0].pixels[var11Lifetime1 + var9 * var12Lifetime2] = param1;
            if (var9 - var11Lifetime1 > var12Lifetime2) {
              var10[2].pixels[var12Lifetime2 + var9 * var11Lifetime1] = param1;
              var10[6].pixels[var11Lifetime1 + var12Lifetime2 * var9] = param1;
            }
          }
        }
        if (param3 != 1065) {
          SoundEffectPlayback.buildBeveledNineSliceSprites(32, -20, -114, -96, -32, 54, -99, -97, 73);
        }
        for (var11Lifetime2 = 0; param0 > var11Lifetime2; var11Lifetime2++) {
          for (var12Lifetime3 = 0; var12Lifetime3 < param2; var12Lifetime3++) {
            var10[7].pixels[var11Lifetime2 + param0 * (-1 + (-var12Lifetime3 + var9))] = param6;
            var10[5].pixels[-1 + (var9 - (var12Lifetime3 - var11Lifetime2 * var9))] = param6;
            var10[1].pixels[param0 * var12Lifetime3 + var11Lifetime2] = param1;
            var10[3].pixels[var11Lifetime2 * var9 + var12Lifetime3] = param1;
          }
        }
        for (var11Lifetime3 = 0; param0 >> 1 > var11Lifetime3; var11Lifetime3++) {
          for (var12Lifetime4 = 0; var12Lifetime4 < param8; var12Lifetime4++) {
            var10[1].pixels[var11Lifetime3 + (-1 + var9 - var12Lifetime4) * param0] = param7;
            var10[3].pixels[var9 * var11Lifetime3 + (-1 + (var9 - var12Lifetime4))] = param7;
            var10[7].pixels[param0 * var12Lifetime4 + var11Lifetime3] = param7;
            var10[5].pixels[var9 * var11Lifetime3 + var12Lifetime4] = param7;
          }
        }
        return var10;
    }

    public static void clearSpriteAndSoundReferences(byte param0) {
        field_p = (int[][]) null;
        if (param0 != -83) {
          SoundEffectPlayback.buildBeveledNineSliceSprites(-61, 114, -62, 9, 74, -72, 46, -127, -48);
        }
        field_j = null;
        field_i = null;
    }

    static {
        field_j = "Friends can be added in multiplayer<nbsp>games";
        field_o = 0;
    }
}
