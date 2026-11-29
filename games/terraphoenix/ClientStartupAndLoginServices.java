/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ClientStartupAndLoginServices {
    static byte[][] field_b;
    static int field_c;
    static IntrusiveDeque field_a;
    static java.util.zip.CRC32 field_d;
    static Sprite[] field_f;
    static String field_e;

    final static boolean useFullscreenStartupPresentation(byte param0) {
        if (param0 > -125) {
          return true;
        }
        return ClientSharedState.field_b == null ? CampaignSaveResponseAndMusic.field_c : true;
    }

    final static void blitScaledRgbSprite(int[] param0, int param1, int[] param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10) {
        int var11_int = 0;
        int var12 = 0;
        int incrementValue$1 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var11 = null;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        var15 = Terraphoenix.field_V;
        try {
          if (param7 != 16711680) {
            return;
          }
          for (var11_int = -param6; 0 > var11_int; var11_int++) {
            for (var12 = -param9; 0 > var12; var12++) {
              param8 = param2[param3++];
              if (param8 == 0) {
                param10++;
              } else {
                var13 = param4 * (16711935 & param8) & -16711936;
                var14 = 16711680 & (65280 & param8) * param4;
                incrementValue$1 = param10;
                param10++;
                param0[incrementValue$1] = ResizableModalDialog.bitwiseOr(ResizableModalDialog.bitwiseOr(var13, var14) >>> 8, 1);
              }
            }
            param10 = param10 + param1;
            param3 = param3 + param5;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var11 = decompiledCaughtException;
          stackIn_16_0 = var11;
          stackIn_16_1 = new StringBuilder().append("qc.H(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(')').toString());
        }
    }

    final static boolean passesPasswordRestrictions(byte param0, String param1, String param2) {
        RuntimeException var3 = null;
        String var4 = null;
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (NameSuggestionsPanel.containsNonAsciiAlphanumeric(param1, true)) {
            return false;
          }
          if (DisplayMode.isRepeatedCharacterString((byte) -77, param1)) {
            return false;
          }
          if (RadialSelectorRenderer.isPasswordLengthInvalid(param1, -113)) {
            return false;
          }
          if (param2.length() == 0) {
            return true;
          }
          if (param0 != 80) {
            var4 = (String) null;
            ClientStartupAndLoginServices.formatArchiveLoadStatus((String) null, (Archive) null, (String) null, (byte) -43);
          }
          if (BufferedRandomAccessFile.excludesTextAndItsReverse(param1, param2, false)) {
            return false;
          }
          if (ClientSharedState.containsNameOrReverseIgnoringUnderscores(param1, param0 - 136, param2)) {
            return false;
          }
          if (!EquipmentInstance.containsNameOrReverseWithoutUnderscores((byte) -88, param2, param1)) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_29_0 = var3;
          stackIn_29_1 = new StringBuilder().append("qc.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',');
          if (param2 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(')').toString());
        }
    }

    public static void clearClientServiceStatics(int param0) {
        field_f = null;
        field_e = null;
        field_b = (byte[][]) null;
        if (param0 == 16711680) {
          field_a = null;
          field_d = null;
          return;
        }
        AchievementUpdateRequest var2 = (AchievementUpdateRequest) null;
        ClientStartupAndLoginServices.writeAchievementUpdate(-108, (AchievementUpdateRequest) null, (byte) -24);
        field_a = null;
        field_d = null;
    }

    final static void writeAchievementUpdate(int param0, AchievementUpdateRequest param1, byte param2) {
        BitPacketBuffer var6 = null;
        int var4 = 0;
        try {
          var6 = TextFieldValidator.field_l;
          var6.writeCipheredByte(-17410, param0);
          var6.position = var6.position + 1;
          var4 = var6.position;
          var6.writeByte(1, -125);
          var6.writeByte(param1.field_o, -18);
          var6.writeByte(param1.field_l, -99);
          var6.writeInt(param1.field_q, 8959);
          var6.writeInt(param1.field_m, 8959);
          var6.writeInt(param1.field_i, 8959);
          var6.writeInt(param1.field_j, 8959);
          int var5 = 5 / ((param2 - 34) / 34);
          var6.appendCrc32(var4, 8600);
          var6.backpatchByteLength(var6.position - var4, -119);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "qc.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static FrameTimer createFrameClock(int param0) {
        if (param0 != -1) {
          return (FrameTimer) null;
        }
        return (FrameTimer) ((Object) new NanoFrameTimer());
    }

    final static void showLoginDialog(boolean param0, boolean param1, int param2) {
        String var4 = (String) null;
        LoginDialogAndParagraphLayout.showLoginDialogWithIntGuard(param1, 68, param0, (String) null);
        if (param2 <= 104) {
          ClientStartupAndLoginServices.showLoginDialog(false, true, 19);
        }
    }

    final static String formatArchiveLoadStatus(String param0, Archive param1, String param2, byte param3) {
        RuntimeException var4 = null;
        String stackIn_3_0 = null;
        String stackIn_6_0 = null;
        String stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1.ensureIndexLoaded(0)) {
            stackIn_3_0 = (String) (param2);
            return stackIn_3_0;
          }
          if (param3 > 76) {
            stackIn_8_0 = param0 + " - " + param1.getArchiveLoadPercent((byte) 127) + "%";
            return stackIn_8_0;
          }
          stackIn_6_0 = (String) null;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_11_0 = var4;
          stackIn_11_1 = new StringBuilder().append("qc.E(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_c = 0;
        field_a = new IntrusiveDeque();
        field_d = new java.util.zip.CRC32();
        field_e = "Continue saved game";
    }
}
