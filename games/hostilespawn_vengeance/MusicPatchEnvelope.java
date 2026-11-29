/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchEnvelope {
    static QuickChatParameterType field_q;
    byte[] field_m;
    static RgbSprite field_p;
    int field_d;
    static RgbSprite field_j;
    int field_c;
    int field_h;
    byte[] field_n;
    int field_b;
    int field_g;
    int field_o;
    static RgbSprite field_f;
    int field_e;
    static boolean field_l;
    static boolean field_k;
    static String field_a;
    static byte[][] field_i;

    public static void clearStaticReferences(boolean param0) {
        field_q = null;
        if (!param0) {
          return;
        }
        field_a = null;
        field_p = null;
        field_f = null;
        field_j = null;
        field_i = (byte[][]) null;
    }

    final static void buildStartupLogoGlowSprite(int param0) {
        RgbSprite var1 = null;
        RgbSprite var2 = null;
        int var3 = 0;
        int var4 = HostileSpawn.field_I ? 1 : 0;
        try {
          var1 = new RgbSprite(540, 140);
          RasterAndKeyboardOperations.pushSpriteRaster(var1, -118);
          RasterProjectionViewport.useRasterClip();
          SoftwareRasterizer.clearRaster();
          StartupAudioAndSamplePlayback.field_e = 0;
          StartupLogoMeshRenderer.drawStartupLogoMeshes(-40);
          var2 = var1.copy();
          if (param0 != -16183) {
            WorldEntity var5 = (WorldEntity) null;
            MusicPatchEnvelope.updateSpawnableEnemyState((byte) -53, (WorldEntity) null, -107);
          }
          for (var3 = 0; var3 < 15; var3++) {
            var2.drawSilhouette(-2, -2, 16777215);
            SoftwareRasterizer.blurRectangle(4, 4, 0, 0, 540, 140);
          }
          LinkTextWidgetRenderer.field_c.bindAsRenderTarget();
          var1.drawHalfSize(0, 0);
          RasterAndMixerState.popRasterState(false);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "pl.C(" + param0 + ')');
        }
    }

    final static void updateSpawnableEnemyState(byte param0, WorldEntity param1, int param2) {
        RuntimeException stackIn_33_0 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          boolean decompiledFrameRemainder0 = true;
          if (!param1.field_n && (!(0 >= AccountSessionSnapshot.field_a.field_i[param2]) ||
            !(0 >= AccountSessionSnapshot.field_a.field_i[-1 + param2]) ||
            !(AccountSessionSnapshot.field_a.field_i[-AccountSessionSnapshot.field_a.field_d + (param2 - 1)] <= 0))) {
            param1.field_n = true;
            decompiledFrameRemainder0 = false;
          }
          else {
            if (param1.field_n &&
              0 < MissionSelectAndCp1252Support.field_d) {
              if (ValidationStatusWidget.field_Q < 160) {
                ValidationStatusWidget.field_Q = ValidationStatusWidget.field_Q + 50;
                FullscreenStatusDialog.playSoundSampleVariant(3 * EncodedNameCredentials.field_i / 2, (byte) 69, 41, MeshFaceBucketsAndSoundEffects.field_c, 6);
              }
              param1.initializeEntity(false, 0, 21963, 1, MissionSelectionAndResourceAccess.field_c, param1.field_j);
              param1.field_l.setCoordinates(0.9, 0.9, 1);
              TextHotspotBounds.field_m[ProxySocketFactory.field_j] = new WorldEntity(param1.field_j, 232, MissionSelectionAndResourceAccess.field_c);
              TextHotspotBounds.field_m[ProxySocketFactory.field_j].field_e = 250;
              TextHotspotBounds.field_m[ProxySocketFactory.field_j].field_b = false;
              TextHotspotBounds.field_m[ProxySocketFactory.field_j].field_w = 0;
              ProxySocketFactory.field_j = ProxySocketFactory.field_j + 1;
              return;
            }
          }
          boolean decompiledFrameRemainder1 = true;
          if (param1.field_I <= 0 &&
            param1.field_w != 5) {
            if (ValidationStatusWidget.field_Q < 160) {
              ValidationStatusWidget.field_Q = ValidationStatusWidget.field_Q + 50;
              FullscreenStatusDialog.playSoundSampleVariant(EncodedNameCredentials.field_i * 3 / 2, (byte) 41, 41, MeshFaceBucketsAndSoundEffects.field_c, 6);
            }
            param1.field_z = 0;
            param1.field_w = 5;
            param1.onEntityDestroyed((byte) -49);
            if ((AccountSessionSnapshot.field_a.field_c[param2] == 4)) {
              AccountSessionSnapshot.field_a.field_c[param2] = 0;
            }
            decompiledFrameRemainder1 = false;
          }
          else {
            if (param1.field_I > 0 && (AccountSessionSnapshot.field_a.field_c[param2] == 0 ||
              1 == AccountSessionSnapshot.field_a.field_c[param2])) {
              AccountSessionSnapshot.field_a.field_c[param2] = 4;
            }
          }
          if (param0 < 101) {
            return;
          }
          if (param1.field_I <= 0 &&
            param1.field_i == 24) {
            param1.initializeEntity(false, 0, 21963, 1, MissionSelectionAndResourceAccess.field_c, param1.field_j);
            param1.field_l.setCoordinates(0.9, 0.9, 1);
            TextHotspotBounds.field_m[ProxySocketFactory.field_j] = new WorldEntity(param1.field_j, 232, MissionSelectionAndResourceAccess.field_c);
            TextHotspotBounds.field_m[ProxySocketFactory.field_j].field_e = 250;
            TextHotspotBounds.field_m[ProxySocketFactory.field_j].field_b = false;
            TextHotspotBounds.field_m[ProxySocketFactory.field_j].field_w = 0;
            ProxySocketFactory.field_j = ProxySocketFactory.field_j + 1;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_33_0 = var3;
          stackIn_33_1 = new StringBuilder().append("pl.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_33_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',').append(param2).append(')').toString());
        }
    }

    final static boolean hasValidAccountNameStructure(boolean param0, int param1, CharSequence param2) {
        int var6 = 0;
        RuntimeException stackIn_39_0 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        String var4 = null;
        int var5 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param2 == null) {
            return false;
          }
          var3_int = param2.length();
          if (1 > var3_int) {
            return false;
          }
          if (var3_int > 12) {
            return false;
          }
          var4 = AccountNameAndAchievementSupport.normalizeAccountName(false, param2);
          if (var4 != null &&
            var4.length() >= 1) {
            if (!IntHashTable.isAccountNameSeparator((byte) -109, var4.charAt(0)) &&
              !IntHashTable.isAccountNameSeparator((byte) -109, var4.charAt(-1 + var4.length()))) {
              var5 = 0;
              if (param1 != 12864) {
                field_f = (RgbSprite) null;
              }
              for (var6 = 0; param2.length() > var6; var6++) {
                var7 = param2.charAt(var6);
                if (!IntHashTable.isAccountNameSeparator((byte) -109, (char) var7)) {
                  var5 = 0;
                } else {
                  var5++;
                }
                if (2 <= var5 &&
                  !param0) {
                  return false;
                }
              }
              if (0 >= var5) {
                return true;
              }
              return false;
            }
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_39_0 = var3;
          stackIn_39_1 = new StringBuilder().append("pl.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_39_0), ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(')').toString());
        }
    }

    static {
        field_q = new QuickChatParameterType(9, 0, 4, 1);
        field_l = false;
        field_k = false;
        field_a = "Friends can be added in multiplayer<nbsp>games";
        field_i = new byte[250][];
    }
}
