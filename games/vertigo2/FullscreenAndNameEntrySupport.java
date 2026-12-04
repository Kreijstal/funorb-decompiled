/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenAndNameEntrySupport {
    static String field_b;
    static String field_a;
    static int field_c;

    final static boolean shouldShowStartupScreen(int param0) {
        int var1 = -123 / ((param0 - 52) / 44);
        if (WeightedCacheEntry.field_A < 20) {
          return true;
        }
        if (!ArchiveNetworkClient.isClientStartupReady((byte) -38)) {
          return true;
        }
        if (0 >= PlayerNameAndMenuSupport.field_b) {
          return false;
        }
        if (!DisplayNameSelectionPanel.passesStartupReadinessCheck(0)) {
          return true;
        }
        return false;
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 65 / ((-65 - param0) / 61);
        field_a = null;
        field_b = null;
    }

    final static boolean isAllowedPlayerNameCharacter(byte param0, char param1) {
        char[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        char[] var6 = null;
        RuntimeException decompiledCaughtException = null;
        char[] var2Lifetime1;
        int var3Lifetime1;
        int var4Lifetime1;
        var5 = Vertigo2.field_L ? 1 : 0;
        try {
          if (Character.isISOControl(param1)) {
            return false;
          }
          if (InteractiveWidget.isAsciiAlphanumeric(param1, param0 - 62)) {
            return true;
          }
          if (param0 != 64) {
            return false;
          }
          var6 = CachedMaterialTextureSource.field_o;
          var2 = var6;
          for (var3 = 0; var6.length > var3; var3++) {
            var4 = var6[var3];
            if (~var4 == ~param1) {
              return true;
            }
          }
          var2Lifetime1 = StartupLogoLightingResources.field_b;
          var3Lifetime1 = 0;
          while (true) {
            if (var2Lifetime1.length <= var3Lifetime1) {
              return false;
            }
            var4Lifetime1 = var2Lifetime1[var3Lifetime1];
            if (param1 != var4Lifetime1) {
              var3Lifetime1++;
              continue;
            }
            break;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2_ref), "cp.B(" + param0 + ',' + param1 + ')');
        }
    }

    final static void leaveAlternateDisplayFrame(byte param0) {
        if (CellularNoiseTextureFilter.field_L == null) {
          return;
        }
        Vertigo2.detachCanvasInputListeners(CellularNoiseTextureFilter.field_L, (byte) -35);
        CellularNoiseTextureFilter.field_L.leaveFullscreen(ClientRuntimeState.field_s, 30210);
        CellularNoiseTextureFilter.field_L = null;
        if (param0 <= 122) {
          field_a = (String) null;
          if (null != DiskCacheWorker.field_m) {
            DiskCacheWorker.field_m.restoreWindowedSize((byte) 118);
            DisplayNameSelectionPanel.field_F.requestFocus();
            return;
          }
          DisplayNameSelectionPanel.field_F.requestFocus();
          return;
        }
        if (null == DiskCacheWorker.field_m) {
          DisplayNameSelectionPanel.field_F.requestFocus();
          return;
        }
        DiskCacheWorker.field_m.restoreWindowedSize((byte) 118);
        DisplayNameSelectionPanel.field_F.requestFocus();
    }

    static {
        field_b = "    ";
        field_c = -1;
        field_a = "Unpacking models";
    }
}
