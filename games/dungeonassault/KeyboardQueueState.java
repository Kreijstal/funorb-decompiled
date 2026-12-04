/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyboardQueueState {
    static String field_c;
    static int field_b;
    static String field_a;

    final static MusicPatch loadMusicPatch(byte param0, int param1, ResourceArchive param2) {
        byte[] var3 = null;
        RuntimeException var3_ref = null;
        byte[] var4 = null;
        MusicPatch stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 71) {
            KeyboardQueueState.recordArchiveConnectionFailure(-15, -114);
          }
          var4 = param2.getFlatFile(-6635, param1);
          var3 = var4;
          if (var4 == null) {
            return null;
          }
          stackIn_6_0 = new MusicPatch(var4);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_9_0 = var3_ref;
          stackIn_9_1 = new StringBuilder().append("dl.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 == 51) {
          field_c = null;
          return;
        }
        ResourceArchive var2 = (ResourceArchive) null;
        KeyboardQueueState.loadMusicPatch((byte) -53, -32, (ResourceArchive) null);
        field_c = null;
    }

    final static int recordArchiveConnectionFailure(int param0, int param1) {
        int var2;
        int var3;
        var3 = DungeonAssault.field_K;
        RememberedLoginMethod.field_f = 0;
        IterableNodeHashTable.field_e = null;
        QueuedAchievementQuery.field_l = null;
        var2 = MasteryOrbWidget.field_T;
        MasteryOrbWidget.field_T = GlowingOrbAnimation.field_k;
        if (param1 == 51) {
          Raider.field_a.field_c = 2;
          Raider.field_a.field_h = Raider.field_a.field_h + 1;
          GlowingOrbAnimation.field_k = var2;
          if (Raider.field_a.field_h >= 2 &&
            51 == param1) {
            return 2;
          }
          if (Raider.field_a.field_h >= 2 &&
            50 == param1) {
            return 5;
          }
        } else {
          if (param1 != 50) {
            Raider.field_a.field_c = 1;
            Raider.field_a.field_h = Raider.field_a.field_h + 1;
            GlowingOrbAnimation.field_k = var2;
            if (Raider.field_a.field_h >= 2 &&
              51 == param1) {
              return 2;
            }
            if (Raider.field_a.field_h >= 2 &&
              50 == param1) {
              return 5;
            }
            if (~Raider.field_a.field_h <= param0) {
              return 1;
            }
            return -1;
          }
          Raider.field_a.field_c = 5;
          Raider.field_a.field_h = Raider.field_a.field_h + 1;
          GlowingOrbAnimation.field_k = var2;
          if (Raider.field_a.field_h >= 2) {
            if (51 == param1) {
              return 2;
            }
            if (Raider.field_a.field_h >= 2 &&
              50 == param1) {
              return 5;
            }
            if (~Raider.field_a.field_h <= param0) {
              return 1;
            }
            return -1;
          }
          if (Raider.field_a.field_h < 2) {
            if (~Raider.field_a.field_h <= param0) {
              return 1;
            }
            return -1;
          }
          if (50 == param1) {
            return 5;
          }
        }
        if (~Raider.field_a.field_h > param0) {
          return -1;
        }
        return 1;
    }

    static {
        field_c = "<col=FF0000>Defence -1</col>";
        field_b = 0;
        field_a = "Password is valid";
    }
}
