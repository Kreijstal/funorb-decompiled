/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RankingRequest extends IntrusiveNode {
    int field_j;
    static String field_l;
    static String field_o;
    int field_m;
    static EmailValidationError field_i;
    static int[] field_q;
    static PcmSample field_n;
    static PcmSample field_k;
    static String[] field_p;

    final static boolean hasUniformCharactersFromOffset(String param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = fleas.field_A ? 1 : 0;
        try {
          var2_int = param0.charAt(0);
          var3 = param1;
          while (true) {
            if (var3 >= param0.length()) {
              return true;
            }
            if (var2_int == param0.charAt(var3)) {
              var3++;
              continue;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_11_0 = var2;
          stackIn_11_1 = new StringBuilder().append("hg.C(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void updateScoreVerificationCounters(int param0) {
        int fieldTemp$0 = 0;
        PendingControlRequest.field_o = PendingControlRequest.field_o ^ PacketBuffer.field_j;
        Cp1252BufferSupport.field_d = Cp1252BufferSupport.field_d ^ PacketBuffer.field_j;
        if (null != GameAudioResources.field_f.beginForward((byte) 47)) {
          fieldTemp$0 = AchievementUnlockRequest.field_q + 1;
          AchievementUnlockRequest.field_q = AchievementUnlockRequest.field_q + 1;
          if (fieldTemp$0 == 335) {
            AchievementUnlockRequest.field_q = 0;
            GameAudioResources.field_f.removeFirst(-22033);
          }
        }
        if (param0 > -74) {
          RankingRequest.updateScoreVerificationCounters(15);
        }
        ReconnectOverlaySupport.field_d = ReconnectOverlaySupport.field_d - WeightedLruCache.field_f;
        TerrainBackdropSprites.field_b = TerrainBackdropSprites.field_b + WeightedLruCache.field_f;
    }

    public static void clearStaticReferences(byte param0) {
        field_i = null;
        field_p = null;
        field_k = null;
        field_l = null;
        field_o = null;
        if (param0 < 104) {
          field_n = (PcmSample) null;
        }
        field_q = null;
        field_n = null;
    }

    final static void unlockAward(int param0, int param1, int param2, int param3) {
        int var4 = 1 << param1;
        if (param0 != -25389) {
          RankingRequest.unlockAward(72, -8, -103, 2);
        }
        if (0 != (LevelDefinition.field_b & var4)) {
          return;
        }
        fleas.field_L = fleas.field_L | var4;
        LevelDefinition.field_b = LevelDefinition.field_b | var4;
        GameAudioResources.field_f.addLast(false, new RecentAwardUnlock(param1));
        LevelSelectionArtwork.field_e.addLast(false, new AchievementUnlockRequest(param1, param2, CorrectedClock.field_h, TerrainBackdropSprites.field_b, ReconnectOverlaySupport.field_d, DefaultTextWidgetRenderer.field_b));
    }

    final static void setTextLayoutMetrics(int param0, int param1, int param2, int param3, int param4) {
        LevelDefinition.field_g = param4;
        if (param0 != 0) {
          RankingRequest.updateScoreVerificationCounters(127);
        }
        StatefulWidgetPainter.field_t = param1;
        IndexedSpriteState.field_f = param3;
        SpriteGeometry.field_y = param2;
    }

    private RankingRequest() throws Throwable {
        throw new Error();
    }

    static {
        field_l = "Menu";
        field_o = "Start level";
        field_i = new EmailValidationError();
        field_p = new String[]{"Waiting for text", "Warte auf Text", "En attente du texte", "Aguardando textos", "Op tekst wachten", "Esperando a texto"};
    }
}
