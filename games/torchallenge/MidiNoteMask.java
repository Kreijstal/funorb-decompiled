/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class MidiNoteMask extends IntrusiveNode {
    static boolean field_m;
    static int[] field_k;
    static String[] field_j;
    static int[] field_l;
    static String field_p;
    static int[] field_q;
    byte[] field_o;
    static int[] field_i;
    static Sprite[] field_n;

    final static Sprite[] loadRgbOrArgbSpriteFramesByName(ResourceArchive param0, String param1, int param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        Sprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 0) {
            field_j = (String[]) null;
          }
          var4_int = param0.getGroupIdByName(param1, 73);
          var5 = param0.getFileIdByName(var4_int, param3, (byte) 116);
          stackIn_3_0 = MarkerSliderWidget.loadRgbOrArgbSpriteFramesById(var5, var4_int, param0, param2 ^ 2147483647);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("s.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static boolean pollGameSocketConnection(boolean param0, boolean param1) {
        try {
          long dupTemp$1 = 0L;
          IOException var2 = null;
          IsaacPacketBuffer var4 = null;
          IsaacPacketBuffer var5 = null;
          int stackIn_11_0 = 0;
          Throwable decompiledCaughtException = null;
          if (null == MatchingFieldValidator.field_o) {
            MatchingFieldValidator.field_o = OfflineSessionAndSaveSupport.field_a.requestSocket(HighscoreQuery.field_x, FullscreenNoticeType.field_f, 431890200);
          }
          if (MatchingFieldValidator.field_o.status == 0) {
            return false;
          }
          if (param0) {
            field_k = (int[]) null;
          }
          dupTemp$1 = ClientTimingAndPlayback.correctedCurrentTimeMillis(256);
          AccountNameAvailabilityValidator.field_q = dupTemp$1;
          LoginAndClientSupport.field_e = dupTemp$1;
          if (MatchingFieldValidator.field_o.status != 1) {
            AccountAndRankingSupport.field_c = BenefitsAndVictoryAssets.field_b;
          } else {
            try {
              MenuFontResources.field_a = new BufferedSocket((java.net.Socket) (MatchingFieldValidator.field_o.result), OfflineSessionAndSaveSupport.field_a);
              TooltipAndWidgetTheme.field_s.position = 0;
              var4 = ClientTimingAndPacketState.field_b;
              var5 = var4;
              AccountAndRankingSupport.field_c = InteractiveWidget.field_A;
              var5.position = 0;
              stackIn_11_0 = (param1) ? -2 : -1;
              AchievementPopupEntry.field_j = stackIn_11_0;
              RadialSelectorWidget.field_X = stackIn_11_0;
              NodeHashTableIterator.field_i = stackIn_11_0;
              ClientClockAndInterfaceSupport.writeUpdateServerHandshake(TooltipAndWidgetTheme.field_s, 12, MarkedSliderRenderer.field_e, NetworkArchiveRequest.field_y, AssetAndAccountSupport.field_a);
              ConnectionAndVolumeSupport.flushOutgoingGamePackets(-1, -1);
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = (IOException) (Object) decompiledCaughtException;
              AccountAndRankingSupport.field_c = BenefitsAndVictoryAssets.field_b;
              MatchingFieldValidator.field_o = null;
              return true;
            }
          }
          MatchingFieldValidator.field_o = null;
          return true;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_n = null;
        field_q = null;
        field_j = null;
        field_k = null;
        field_l = null;
        field_i = null;
        field_p = null;
        if (param0 != 2) {
          field_p = (String) null;
        }
    }

    MidiNoteMask(byte[] param0) {
        try {
          this.field_o = param0;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "s.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_k = new int[]{-20, -20, -20, -20, -20, -20, 1, 1, 1};
        field_j = new String[]{"All scores", "My scores", "Best each"};
        field_q = new int[]{3, 2, 1, 3};
        field_p = "Log in";
        field_l = new int[]{1, 1, 1, 2, 1};
        field_i = new int[]{2, 3, 3};
    }
}
