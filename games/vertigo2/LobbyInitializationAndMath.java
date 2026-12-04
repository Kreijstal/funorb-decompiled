/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class LobbyInitializationAndMath {
    static Archive field_b;
    static String field_a;
    static Sprite[] field_c;

    final static void initializeLobbyWidgetsAndAssets(int param0, IndexedSprite[] param1, Archive param2, String[][] param3, byte[] param4, int param5, Sprite[][] param6, String[] param7, Sprite[][] param8, Archive param9, int[] param10, byte[] param11, String[][] param12, String[] param13, boolean param14, String[] param15, int[] param16, int param17, int param18, Archive param19) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        StringBuilder stackIn_36_1 = null;
        String stackIn_37_2 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        StringBuilder stackIn_42_1 = null;
        String stackIn_43_2 = null;
        StringBuilder stackIn_45_1 = null;
        String stackIn_46_2 = null;
        StringBuilder stackIn_48_1 = null;
        String stackIn_49_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var20 = null;
        int[] var21 = null;
        try {
          if (param17 != -23161) {
            var21 = (int[]) null;
            LobbyInitializationAndMath.buildEulerRotationTransform(-31, 4, 18, -94, (int[]) null, (byte) 4, 49);
          }
          DiskCacheWorker.loadLobbyInterfaceSprites(param1, param16, param19, param9, false);
          LobbyPlayerRow.initializeSocialListPanels(param9, -52);
          LoadingProgressBar.initializeLobbyGamePanels(param0, param6, param5, param12, param8, param7, param15, param18, param3, param17 + 23161, param10, param13, param4, param11, param9);
          MeshProjectionAndLobbyResources.initializeLobbyChatAssets(param14, param9, 4, param2);
          LobbyRosterAndAchievementLabels.initializeLobbyActionCaptions((byte) 13);
          DisplayNameSelectionPanel.initializeGameViewPanels(false);
          MusicPatchEnvelope.initializeChatPanelLayout(26780);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var20 = decompiledCaughtException;
          stackIn_6_0 = var20;
          stackIn_6_1 = new StringBuilder().append("mj.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param4 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',');
          if (param7 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param8 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',');
          if (param9 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',');
          if (param10 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',');
          if (param11 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          stackIn_36_1 = ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',');
          if (param12 == null) {
            stackIn_37_2 = "null";
          } else {
            stackIn_37_2 = "{...}";
          }
          stackIn_39_1 = ((StringBuilder) (Object) stackIn_36_1).append(stackIn_37_2).append(',');
          if (param13 == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          stackIn_42_1 = ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(',').append(param14).append(',');
          if (param15 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          stackIn_45_1 = ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(',');
          if (param16 == null) {
            stackIn_46_2 = "null";
          } else {
            stackIn_46_2 = "{...}";
          }
          stackIn_48_1 = ((StringBuilder) (Object) stackIn_45_1).append(stackIn_46_2).append(',').append(param17).append(',').append(param18).append(',');
          if (param19 == null) {
            stackIn_49_2 = "null";
          } else {
            stackIn_49_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_48_1).append(stackIn_49_2).append(')').toString());
        }
    }

    final static String decodeCp1252String(int param0, byte[] param1, int param2, int param3) {
        int incrementValue$0 = 0;
        char[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var9 = 0;
        char[] var10 = null;
        char[] var11 = null;
        char[] var12 = null;
        String stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4_ref = null;
        int var8 = 0;
        int var6Lifetime1;
        var9 = Vertigo2.field_L ? 1 : 0;
        try {
          var12 = new char[param3];
          var11 = var12;
          var10 = var11;
          var4 = var10;
          var5 = 0;
          for (var6 = 0; var6 < param3; var6++) {
            var7 = param1[var6 + param2] & 255;
            if (var7 != 0) {
              if (var7 >= 128 &&
                var7 < 160) {
                var8 = QueuedPlayerSlot.field_o[var7 - 128];
                if (var8 == 0) {
                  var8 = 63;
                }
                var7 = var8;
              }
              incrementValue$0 = var5;
              var5++;
              var10[incrementValue$0] = (char)var7;
            }
          }
          var6Lifetime1 = -75 / ((-72 - param0) / 34);
          stackIn_15_0 = new String(var12, 0, var5);
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_18_0 = var4_ref;
          stackIn_18_1 = new StringBuilder().append("mj.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static int nextBoundedRandomInt(int param0, Random param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_8_0 = 0;
        int stackIn_13_0 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 >= -101) {
            LobbyInitializationAndMath.openPublicChatComposer((byte) -110);
          }
          if (param2 <= 0) {
            throw new IllegalArgumentException();
          }
          if (NumericDateInputWidget.isZeroOrSingleBitSet((byte) -75, param2)) {
            stackIn_8_0 = (int)(((long)param1.nextInt() & 4294967295L) * (long)param2 >> 32);
            return stackIn_8_0;
          }
          var3_int = -2147483648 - (int)(4294967296L % (long)param2);
          do {
            var4 = param1.nextInt();
          } while (var4 >= var3_int);
          stackIn_13_0 = ProxyAuthenticationRequiredException.floorMod(57, var4, param2);
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_16_0 = var3;
          stackIn_16_1 = new StringBuilder().append("mj.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void buildEulerRotationTransform(int param0, int param1, int param2, int param3, int[] param4, byte param5, int param6) {
        int var7_int = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        try {
          var7_int = TriangleRasterizer.field_j[param2];
          var8 = TriangleRasterizer.field_h[param2];
          var9 = TriangleRasterizer.field_j[param3];
          var10 = TriangleRasterizer.field_h[param3];
          var11 = (var7_int >> 1) * (var9 >> 1) >> 14;
          var12 = (var9 >> 1) * (var8 >> 1) >> 14;
          if (param5 >= -13) {
            field_b = (Archive) null;
          }
          var13 = (var10 >> 1) * (var7_int >> 1) >> 14;
          param4[9] = var12;
          param4[4] = 0;
          param4[1] = param6;
          param4[0] = param0;
          param4[10] = -var7_int;
          param4[6] = var11;
          param4[8] = var13;
          param4[7] = var8;
          param4[3] = var10;
          param4[2] = param1;
          var14 = (var8 >> 1) * (var10 >> 1) >> 14;
          param4[5] = -var9;
          param4[11] = var14;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "mj.F(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ',' + param6 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 18641) {
          field_c = (Sprite[]) null;
        }
        field_a = null;
        field_b = null;
        field_c = null;
    }

    final static void openPublicChatComposer(byte param0) {
        TextureMaterialProperties.field_g = 0;
        if (param0 != 4) {
          byte[] var2 = (byte[]) null;
          LobbyInitializationAndMath.decodeCp1252String(31, (byte[]) null, -75, 56);
        }
        MouseWheelInput.field_a = true;
    }

    static {
        field_a = "<col=DE9200>total score:</col> <%0>";
    }
}
