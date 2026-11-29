/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ClientStartupAndDialogSupport {
    static String field_c;
    static AsyncUrlDownload field_e;
    static ResourceArchive field_a;
    static Calendar field_b;
    static int field_d;

    final static int pollAccountDialogAction(int param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int stackIn_7_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_13_0 = 0;
        int stackIn_16_0 = 0;
        int stackIn_20_0 = 0;
        int stackIn_23_0 = 0;
        int stackIn_25_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var2 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          VineParticle.field_j.processPointerInput(LevelArchiveAndAudioSupport.field_a, TextAccountCredentials.field_g, true, true);
          VineParticle.field_j.advanceDialogs(126);
          while (AwtRasterBuffer.pollKeyboardEvent(param0 - 2)) {
            VineParticle.field_j.processKeyInput(DropTargetWidgetContainer.field_H, 109, MatchingFieldValidator.field_p);
          }
          if (-1 != VineDistanceConstraint.field_f) {
            var1_int = VineDistanceConstraint.field_f;
            MouseInputHandler.queueAccountDialogAction(-1, true);
            stackIn_7_0 = var1_int;
            return stackIn_7_0;
          }
          if (HighscoreAndArchiveState.field_h) {
            stackIn_10_0 = 3;
            return stackIn_10_0;
          }
          if (ConnectionAndSpriteSupport.field_b == LogoMeshMaterial.field_c) {
            stackIn_13_0 = 1;
            return stackIn_13_0;
          }
          if (param0 != 1) {
            stackIn_16_0 = -20;
            return stackIn_16_0;
          }
          if (!EmailQueryState.field_a.isComplete(0)) {
            stackIn_20_0 = 1;
            return stackIn_20_0;
          }
          if (BufferedRandomAccessFile.field_d != ConnectionAndSpriteSupport.field_b) {
            stackIn_25_0 = -1;
            return stackIn_25_0;
          }
          stackIn_23_0 = 2;
          return stackIn_23_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "ec.D(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != 123) {
          field_b = (Calendar) null;
        }
        field_e = null;
        field_a = null;
        field_b = null;
        field_c = null;
    }

    final static void drawStartupLogoMeshes(int param0) {
        int var15 = 0;
        int var17_int = 0;
        int var18 = 0;
        int var1_int = 0;
        int[] var2 = null;
        int var3 = 0;
        ModelMesh var4_ref_sj = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10_int = 0;
        double var10 = 0.0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var16 = 0;
        ModelMesh var17 = null;
        int var19 = 0;
        int[] var20 = null;
        int[] var21 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var3Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        double var10Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        var19 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          SceneDistortionAndSpriteSupport.field_c = new int[]{0, 0, -8144, 65536, 0, 0, 0, -65536, 0, 0, 0, 65536};
          var1_int = WidgetContainer.field_x.length;
          var21 = new int[var1_int];
          var20 = var21;
          var2 = var20;
          for (var3 = 0; var3 < var1_int; var3++) {
            var4_ref_sj = WidgetContainer.field_x[var3];
            var4_ref_sj.computeBoundsIfNeeded(74);
            AccountRegistrationPanel.updateStartupLogoMeshRotation(var3, 82);
            var5 = var4_ref_sj.field_q + var4_ref_sj.field_G >> 1;
            var6 = var4_ref_sj.field_b + var4_ref_sj.field_j >> 1;
            var7 = var4_ref_sj.field_t + var4_ref_sj.field_x >> 1;
            var8 = SceneDistortionAndSpriteSupport.field_c[9] >> 2;
            var9 = SceneDistortionAndSpriteSupport.field_c[10] >> 2;
            var10_int = SceneDistortionAndSpriteSupport.field_c[11] >> 2;
            var11 = var9 * SpriteState.field_i[4] + (var8 * SpriteState.field_i[3] + SpriteState.field_i[5] * var10_int) >> 14;
            var12 = SpriteState.field_i[6] * var8 + (SpriteState.field_i[7] * var9 + var10_int * SpriteState.field_i[8]) >> 14;
            var13 = var10_int * SpriteState.field_i[11] + (SpriteState.field_i[9] * var8 + SpriteState.field_i[10] * var9) >> 14;
            var2[var3] = var7 * var13 + var11 * var5 + var12 * var6 >> 16;
          }
          var3Lifetime1 = SceneDistortionAndSpriteSupport.field_c[9] >> 8;
          var4 = SceneDistortionAndSpriteSupport.field_c[10] >> 8;
          var5Lifetime1 = SceneDistortionAndSpriteSupport.field_c[11] >> 8;
          var6Lifetime1 = DiskCacheWorker.field_i << 4;
          var7Lifetime1 = 0;
          var8Lifetime1 = RichTextLayout.sampleFixedPointSine((byte) 79, var6Lifetime1) >> 8;
          var9Lifetime1 = FullscreenFocusCanvas.sampleFixedPointCosine((byte) 71, var6Lifetime1) >> 8;
          if (PointerAndAppletSupport.field_a != -1 &&
            HighscoreAndAccountResponseSupport.field_a != -1) {
            var8Lifetime1 = 240 - HighscoreAndAccountResponseSupport.field_a;
            var7Lifetime1 = -320 + PointerAndAppletSupport.field_a;
            var9Lifetime1 = -128;
          }
          var10 = 256.0 / Math.sqrt((double)(var8Lifetime1 * var8Lifetime1 + (var7Lifetime1 * var7Lifetime1 + var9Lifetime1 * var9Lifetime1)));
          var8Lifetime1 = (int)((double)var8Lifetime1 * var10);
          var9Lifetime1 = (int)((double)var9Lifetime1 * var10);
          var7Lifetime1 = (int)((double)var7Lifetime1 * var10);
          var12Lifetime1 = -var3Lifetime1 + var7Lifetime1;
          var13Lifetime1 = -var4 + var8Lifetime1;
          if (param0 != -128) {
            field_b = (Calendar) null;
          }
          var14 = -var5Lifetime1 + var9Lifetime1;
          var10Lifetime1 = 256.0 / Math.sqrt((double)(var14 * var14 + var12Lifetime1 * var12Lifetime1 + var13Lifetime1 * var13Lifetime1));
          var12Lifetime1 = (int)((double)var12Lifetime1 * var10Lifetime1);
          var13Lifetime1 = (int)((double)var13Lifetime1 * var10Lifetime1);
          var14 = (int)((double)var14 * var10Lifetime1);
          for (var15 = 0; WidgetContainer.field_x.length > var15; var15++) {
            var16 = 0;
            for (var17_int = 1; WidgetContainer.field_x.length > var17_int; var17_int++) {
              if (var21[var16] < var21[var17_int]) {
                var16 = var17_int;
              }
            }
            var21[var16] = -2147483648;
            var17 = WidgetContainer.field_x[var16];
            AccountRegistrationPanel.updateStartupLogoMeshRotation(var16, param0 + 255);
            for (var18 = 0; var18 < 3; var18++) {
              SpriteState.field_i[var18] = SpriteState.field_i[var18] + StartupLogoMeshCenters.field_a[var15][var18];
            }
            CacheValueEntry.projectMeshAndQueueFaces(SpriteState.field_i, false, SceneDistortionAndSpriteSupport.field_c, false, var17, (byte) -91, true);
            RegistrationAgreementPane.drawLitMeshFaces(var14, var9Lifetime1, 46, var13Lifetime1, var8Lifetime1, var17, var12Lifetime1, var7Lifetime1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "ec.B(" + param0 + ')');
        }
    }

    final static String formatArchiveLoadingStatus(ResourceArchive param0, String param1, String param2, int param3) {
        RuntimeException var4 = null;
        String stackIn_2_0 = null;
        String stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0.ensureIndexLoaded(param3 ^ 65)) {
            stackIn_2_0 = (String) (param1);
            return stackIn_2_0;
          }
          if (param3 != 0) {
            field_b = (Calendar) null;
          }
          stackIn_6_0 = param2 + " - " + param0.getArchiveLoadPercent(true) + "%";
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("ec.C(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_c = "Password: ";
        field_b = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
    }
}
