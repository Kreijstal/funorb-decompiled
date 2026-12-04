/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PacketDelayAndLobbyResources {
    static BirthDateValidationStatus field_a;
    static ConnectionPhase field_c;
    static int field_d;
    static int[] field_e;
    static String field_b;
    static int field_f;

    public static void clearStaticReferences(boolean param0) {
        field_e = null;
        field_b = null;
        field_a = null;
        if (param0) {
          field_e = (int[]) null;
          field_c = null;
          return;
        }
        field_c = null;
    }

    final static boolean areStartupUiAssetsReady(int param0, Archive param1, Archive param2, Archive param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param2.ensureIndexLoaded(0)) {
            return false;
          }
          if (!param2.tryLoadGroupByName("commonui", 0)) {
            return false;
          }
          if (param1.ensureIndexLoaded(0) &&
            param1.tryLoadGroupByName("commonui", 0)) {
            var4_int = -20 % ((param0 - 12) / 63);
            if (param3.ensureIndexLoaded(0) &&
              param3.tryLoadGroupByName("button.gif", 0)) {
              return true;
            }
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_19_0 = var4;
          stackIn_19_1 = new StringBuilder().append("ir.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',');
          if (param2 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',');
          if (param3 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    final static void applyPackedChatChannelFilters(int param0, byte param1) {
        Archive var3 = null;
        Archive var3Lifetime1;
        TileTextureFilter.field_B = (param0 & 63) >> 4;
        ConfirmedEmailAvailabilityValidator.field_p = param0 >> 2 & 3;
        if (!(TileTextureFilter.field_B <= 2)) {
          TileTextureFilter.field_B = 2;
        }
        SpriteLookupAndChatRateLimit.field_b = param0 & 3;
        if (2 < ConfirmedEmailAvailabilityValidator.field_p) {
          ConfirmedEmailAvailabilityValidator.field_p = 2;
          if (param1 == -65) {
            if (SpriteLookupAndChatRateLimit.field_b <= 2) {
              return;
            }
            SpriteLookupAndChatRateLimit.field_b = 2;
            return;
          }
          var3 = (Archive) null;
          PacketDelayAndLobbyResources.areStartupUiAssetsReady(50, (Archive) null, (Archive) null, (Archive) null);
          if (SpriteLookupAndChatRateLimit.field_b > 2) {
            SpriteLookupAndChatRateLimit.field_b = 2;
            return;
          }
          return;
        }
        if (param1 != -65) {
          var3Lifetime1 = (Archive) null;
          PacketDelayAndLobbyResources.areStartupUiAssetsReady(50, (Archive) null, (Archive) null, (Archive) null);
          if (SpriteLookupAndChatRateLimit.field_b <= 2) {
            return;
          }
          SpriteLookupAndChatRateLimit.field_b = 2;
          return;
        }
        if (SpriteLookupAndChatRateLimit.field_b <= 2) {
          return;
        }
        SpriteLookupAndChatRateLimit.field_b = 2;
    }

    final static void printClientErrorWithLineBreaks(int param0, String param1) {
        if (param0 == -8957) {
          System.out.println("Error: " + MouseSnapshotSupport.replaceAllOccurrences("%0a", (byte) -48, "\n", param1));
          return;
        }
        field_c = (ConnectionPhase) null;
        System.out.println("Error: " + MouseSnapshotSupport.replaceAllOccurrences("%0a", (byte) -48, "\n", param1));
    }

    final static void setChatHeaderText(String param0, int param1, String param2, int param3, int param4) {
        try {
          SharedPanelAndClientSettingsResources.field_d.field_Fb = SharedPanelAndClientSettingsResources.field_d.field_Fb + TextureMaterialProperties.field_b.field_Fb;
          SharedPanelAndClientSettingsResources.field_d.field_S = param2;
          SharedPanelAndClientSettingsResources.field_d.field_J = param0;
          SharedPanelAndClientSettingsResources.field_d.field_A = param1;
          TextureMaterialProperties.field_b.field_wb = TextureMaterialProperties.field_b.field_wb + TextureMaterialProperties.field_b.field_Fb;
          TextureMaterialProperties.field_b.field_Fb = param3;
          SharedPanelAndClientSettingsResources.field_d.field_Fb = SharedPanelAndClientSettingsResources.field_d.field_Fb - TextureMaterialProperties.field_b.field_Fb;
          if (param4 != 0) {
            PacketDelayAndLobbyResources.clearStaticReferences(true);
          }
          TextureMaterialProperties.field_b.field_wb = TextureMaterialProperties.field_b.field_wb - TextureMaterialProperties.field_b.field_Fb;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ir.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    static {
        field_a = new BirthDateValidationStatus();
        field_c = new ConnectionPhase();
        field_e = new int[]{7};
        field_f = 16777215;
        field_d = 0;
        field_b = "This option cannot be combined with the current '<%0>' setting.";
    }
}
