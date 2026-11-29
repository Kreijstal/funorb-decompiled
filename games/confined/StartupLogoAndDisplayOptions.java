/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupLogoAndDisplayOptions {
    static long[] field_c;
    static int[] field_b;
    static boolean field_a;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_b = null;
        if (param0 != 99) {
          field_b = (int[]) null;
        }
    }

    final static int pollDisplayOptionsAction(int param0) {
        int var1_int = 0;
        int var2 = 0;
        int var7 = 0;
        int stackIn_26_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var3 = 0;
        long var4 = 0L;
        int var6 = 0;
        var7 = Confined.field_J ? 1 : 0;
        try {
          var1_int = 0;
          var2 = 0;
          while (BeamSoundSource.pollKeyboardEvent((byte) -96)) {
            SkeletalAnimationRig.field_q.handleVerticalNavigation(-1);
            if (SkeletalAnimationRig.field_q.isActivationRequested((byte) 55)) {
              var1_int = 1;
            }
            if (13 != SpatialSoundSource.field_r) {
              continue;
            }
            var2 = 1;
          }
          SkeletalAnimationRig.field_q.updatePointerSelection(true, MenuHitAndAudioSupport.findMenuActionAtPointer(0, ChargeCannonProjectile.field_hb, SoundCache.field_a), MenuHitAndAudioSupport.findMenuActionAtPointer(param0 ^ param0, IndexedSpriteState.field_l, RadialSelectorWidget.field_R));
          if (SkeletalAnimationRig.field_q.isActivationRequested((byte) 55)) {
            var1_int = 1;
          }
          var3 = 0;
          if (var1_int != 0 &&
            0 <= SkeletalAnimationRig.field_q.field_i) {
            var3 = ClusterMine.field_ab[SkeletalAnimationRig.field_q.field_i];
            if (2 == var3 ||
              var3 == 5) {
              FrameTimer.clearOverlayMenuText(15229);
            }
          } else {
            if (var2 != 0 &&
              2 != FaceNormal.field_a) {
              FrameTimer.clearOverlayMenuText(15229);
            }
          }
          if (var3 == 0 &&
            2 == FaceNormal.field_a) {
            var4 = ClientTimeAndListSupport.correctedCurrentTimeMillis(-3) - DequeWidgetContainer.field_M;
            var6 = (int)((10999L - var4) / 1000L);
            if (var6 <= 0) {
              var3 = 2;
              NanoFrameTimer.openGameOverlayMenu(5, true, (byte) -98);
            }
          }
          stackIn_26_0 = var3;
          return stackIn_26_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var1), "of.B(" + param0 + ')');
        }
    }

    final static void drawStartupLogoMeshes(boolean param0) {
        int var15 = 0;
        int var17_int = 0;
        int var18 = 0;
        int var1_int = 0;
        int[] var2 = null;
        int var3 = 0;
        StartupLogoMesh var4_ref_rm = null;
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
        StartupLogoMesh var17 = null;
        int var19 = 0;
        int[] var20 = null;
        int[] var21 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        StartupLogoMesh var17Lifetime1;
        StartupLogoMesh var17Lifetime2;
        int var3Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        double var10Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        var19 = Confined.field_J ? 1 : 0;
        try {
          AccountNameAndFrameSupport.field_c = new int[]{0, 0, -8144, 65536, 0, 0, 0, -65536, 0, 0, 0, 65536};
          var1_int = Confined.field_K.length;
          var21 = new int[var1_int];
          var20 = var21;
          var2 = var20;
          for (var3 = 0; var3 < var1_int; var3++) {
            var4_ref_rm = Confined.field_K[var3];
            var17 = var4_ref_rm;
            var17Lifetime2 = var4_ref_rm;
            var4_ref_rm.computeBoundsIfNeeded(27915);
            QuickChatPhraseArchive.updateStartupLogoMeshRotation(var3, 91);
            var5 = var4_ref_rm.field_I + var4_ref_rm.field_O >> 1;
            var6 = var4_ref_rm.field_L + var4_ref_rm.field_e >> 1;
            var7 = var4_ref_rm.field_t + var4_ref_rm.field_s >> 1;
            var8 = AccountNameAndFrameSupport.field_c[9] >> 2;
            var9 = AccountNameAndFrameSupport.field_c[10] >> 2;
            var10_int = AccountNameAndFrameSupport.field_c[11] >> 2;
            var11 = var9 * ProgressMarkerRequest.field_m[4] + (ProgressMarkerRequest.field_m[3] * var8 + ProgressMarkerRequest.field_m[5] * var10_int) >> 14;
            var12 = ProgressMarkerRequest.field_m[8] * var10_int + (ProgressMarkerRequest.field_m[6] * var8 + ProgressMarkerRequest.field_m[7] * var9) >> 14;
            var13 = var10_int * ProgressMarkerRequest.field_m[11] + (ProgressMarkerRequest.field_m[9] * var8 + var9 * ProgressMarkerRequest.field_m[10]) >> 14;
            var2[var3] = var7 * var13 + var11 * var5 + var6 * var12 >> 16;
          }
          if (param0) {
            field_c = (long[]) null;
          }
          var3Lifetime1 = AccountNameAndFrameSupport.field_c[9] >> 8;
          var4 = AccountNameAndFrameSupport.field_c[10] >> 8;
          var5Lifetime1 = AccountNameAndFrameSupport.field_c[11] >> 8;
          var6Lifetime1 = GuestPlayConfirmationForm.field_H << 4;
          var7Lifetime1 = 0;
          var8Lifetime1 = CursorNodeHashTable.sampleFixedPointSine(21872, var6Lifetime1) >> 8;
          var9Lifetime1 = LoginPacketMethod.sampleFixedPointCosine(var6Lifetime1, -125) >> 8;
          if (IndexedSpriteState.field_l != -1 &&
            -1 != RadialSelectorWidget.field_R) {
            var7Lifetime1 = IndexedSpriteState.field_l - 320;
            var9Lifetime1 = -128;
            var8Lifetime1 = 240 - RadialSelectorWidget.field_R;
          }
          var10 = 256.0 / Math.sqrt((double)(var7Lifetime1 * var7Lifetime1 + var8Lifetime1 * var8Lifetime1 + var9Lifetime1 * var9Lifetime1));
          var8Lifetime1 = (int)((double)var8Lifetime1 * var10);
          var7Lifetime1 = (int)((double)var7Lifetime1 * var10);
          var9Lifetime1 = (int)((double)var9Lifetime1 * var10);
          var12Lifetime1 = var7Lifetime1 - var3Lifetime1;
          var13Lifetime1 = var8Lifetime1 - var4;
          var14 = -var5Lifetime1 + var9Lifetime1;
          var10Lifetime1 = 256.0 / Math.sqrt((double)(var12Lifetime1 * var12Lifetime1 - (-(var13Lifetime1 * var13Lifetime1) - var14 * var14)));
          var13Lifetime1 = (int)((double)var13Lifetime1 * var10Lifetime1);
          var14 = (int)((double)var14 * var10Lifetime1);
          var12Lifetime1 = (int)((double)var12Lifetime1 * var10Lifetime1);
          for (var15 = 0; var15 < Confined.field_K.length; var15++) {
            var16 = 0;
            for (var17_int = 1; var17_int < Confined.field_K.length; var17_int++) {
              if (var21[var16] < var21[var17_int]) {
                var16 = var17_int;
              }
            }
            var21[var16] = -2147483648;
            var17Lifetime1 = Confined.field_K[var16];
            QuickChatPhraseArchive.updateStartupLogoMeshRotation(var16, -128);
            for (var18 = 0; 3 > var18; var18++) {
              ProgressMarkerRequest.field_m[var18] = ProgressMarkerRequest.field_m[var18] + AccountServiceResult.field_b[var15][var18];
            }
            MouseWheelInput.projectMeshAndBucketFaces(AccountNameAndFrameSupport.field_c, 109, false, ProgressMarkerRequest.field_m, false, true, var17Lifetime1);
            GrowableIntArray.drawLitMeshFaces(var8Lifetime1, 126, var14, var12Lifetime1, var9Lifetime1, var17Lifetime1, var7Lifetime1, var13Lifetime1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var1), "of.C(" + param0 + ')');
        }
    }

    static {
        field_c = new long[32];
        field_a = false;
        field_b = new int[]{1, 2, 1, 2, 3, 3, 4};
    }
}
