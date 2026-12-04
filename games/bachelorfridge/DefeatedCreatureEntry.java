/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DefeatedCreatureEntry extends MatchResultCreatureEntry {
    static char field_j;
    CreatureRef field_n;
    static char[] field_i;
    static UiComponent field_k;
    static String field_m;
    static PcmStreamMixer field_l;

    final void writeMatchResultCreature(int param0, PacketBuffer param1) {
        try {
          FlirtAnimation.writePackedCreatureReference(this.field_n, 122, param1);
          int var3_int = 126 % ((param0 + 53) / 50);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "dla.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void applyMatchResultEntry(BattleState param0, int param1) {
        try {
          if (param1 != -26281) {
            PacketBuffer var4 = (PacketBuffer) null;
            this.writeMatchResultCreature(-110, (PacketBuffer) null);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "dla.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void showPrefilledLoginPanel(int param0) {
        if (param0 != 0) {
          return;
        }
        DuplicateFriendMessageState.replaceLoginPanel(BattleResultsTutorialLesson.field_n, (String) null, param0 + 9);
    }

    public static void releaseStatics(int param0) {
        field_i = null;
        field_l = null;
        if (param0 != 1097) {
          return;
        }
        field_m = null;
        field_k = null;
    }

    final static void groupMeshFacesByRenderPriority(int param0, int[] param1, int param2, byte[] param3, int param4) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        byte dupTemp$2 = 0;
        int dupTemp$3 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var6Lifetime1;
        var7 = BachelorFridge.field_y;
        try {
          var5_int = 0;
          while (true) {
            if (WelcomeTutorialLesson.field_m.length <= var5_int) {
              var6 = -20 / ((8 - param2) / 33);
              return;
            }
            param4 = WelcomeTutorialLesson.field_m[var5_int];
            var6Lifetime1 = var5_int << 4;
            while (true) {
              incrementValue$0 = param4;
              param4--;
              if (incrementValue$0 == 0) {
                var5_int++;
                break;
              }
              incrementValue$1 = var6Lifetime1;
              var6Lifetime1++;
              param0 = PizzaPartySpecial.field_q[incrementValue$1];
              dupTemp$2 = param3[param0];
              dupTemp$3 = param1[dupTemp$2];
              param1[dupTemp$2] = dupTemp$3 + 1;
              PizzaPartySpecial.field_q[dupTemp$3] = param0;
            }
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("dla.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param4).append(')').toString());
        }
    }

    DefeatedCreatureEntry(CreatureRef param0) {
        try {
          this.field_n = param0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "dla.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    DefeatedCreatureEntry(PacketBuffer param0) {
        try {
          this.field_n = CreatureReferenceAndRemovalState.readPackedCreatureReference(param0, (byte) 81);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "dla.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_i = new char[128];
        field_m = "Account created successfully!";
    }
}
