/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ChatHistoryAndTallySupport {
    static RgbSprite[] field_a;
    static int field_b;
    static String field_c;

    public static void clearStaticReferences(int param0) {
        if (param0 >= -90) {
          ChatHistoryAndTallySupport.clearStaticReferences(29);
        }
        field_a = null;
        field_c = null;
    }

    final static void clearScoreTallyTemporaryData(byte param0) {
        TallyAnimationData.field_b = null;
        HighscoreCategoryMenu.field_l = null;
        KeyTallyStep.field_g = null;
        LevelLostScene.field_i = null;
        WeightedCacheEntry.field_l = null;
        TextHotspotBounds.field_m = null;
        if (param0 <= 16) {
          return;
        }
        LaserBeamTile.field_n = null;
        ArchiveLoadingProgress.field_j = null;
    }

    final static void appendBoundedChatHistory(GameChatMessage param0, byte param1) {
        int dupTemp$3 = 0;
        int dupTemp$0 = 0;
        int var3 = 0;
        int incrementValue$2 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var5 = CrazyCrystals.field_B;
        try {
          if (param1 <= 3) {
            return;
          }
          for (var2_int = 0; var2_int < 3; var2_int++) {
            ScoreModifierRevealStep.field_j[var2_int] = 0;
          }
          for (var2_intLifetime1 = 0; ClientSessionPacketSupport.field_d > var2_intLifetime1; var2_intLifetime1++) {
            if (ModalDialogHost.field_D[var2_intLifetime1].field_f == param0.field_f) {
              dupTemp$3 = ModalDialogHost.field_D[var2_intLifetime1].getChatDisplayPriority(true);
              ScoreModifierRevealStep.field_j[dupTemp$3] = ScoreModifierRevealStep.field_j[dupTemp$3] + 1;
            }
          }
          dupTemp$0 = param0.getChatDisplayPriority(true);
          ScoreModifierRevealStep.field_j[dupTemp$0] = ScoreModifierRevealStep.field_j[dupTemp$0] + 1;
          var2_intLifetime2 = 0;
          for (var3 = 0; ClientSessionPacketSupport.field_d > var3; var3++) {
            boolean decompiledFrameRemainder0 = true;
            if (param0.field_f == ModalDialogHost.field_D[var3].field_f) {
              var4 = ModalDialogHost.field_D[var3].getChatDisplayPriority(true);
              if (Bomb.field_A < ScoreModifierRevealStep.field_j[var4]) {
                ScoreModifierRevealStep.field_j[var4] = ScoreModifierRevealStep.field_j[var4] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              incrementValue$2 = var2_intLifetime2;
              var2_intLifetime2++;
              ModalDialogHost.field_D[incrementValue$2] = ModalDialogHost.field_D[var3];
            }
          }
          ClientSessionPacketSupport.field_d = var2_intLifetime2;
          fieldTemp$1 = ClientSessionPacketSupport.field_d;
          ClientSessionPacketSupport.field_d = ClientSessionPacketSupport.field_d + 1;
          ModalDialogHost.field_D[fieldTemp$1] = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("kj.C(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_c = "Connection restored.";
        field_a = new RgbSprite[4];
    }
}
