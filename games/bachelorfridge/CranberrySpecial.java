/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CranberrySpecial extends SpecialOrder {
    static String field_p;

    final CreatureEvent createEvent(BattleState param0, int param1) {
        BattleCreature var3 = null;
        RuntimeException var3_ref = null;
        BattleCreature var4 = null;
        CranberryEvent var5 = null;
        LobbyChatEntry var6 = null;
        NoEffectSpecialEvent stackIn_4_0 = null;
        CranberryEvent stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = this.creature.resolveCreature(91, param0);
          var4 = this.field_j.resolveCreature(param1 ^ 35, param0);
          if (var4 != null &&
            !var4.isDown(-127)) {
            var5 = new CranberryEvent(this.moveId, new CreatureRef(var3), this.field_j);
            if (param1 != 3) {
              var6 = (LobbyChatEntry) null;
              CranberrySpecial.appendChatHistory((byte) -120, (LobbyChatEntry) null);
            }
            var5.effects.addLast(new DamageEffect(new CreatureRef(var4), false, 1, 0, 39), true);
            stackIn_8_0 = var5;
            return (CreatureEvent) ((Object) stackIn_8_0);
          }
          stackIn_4_0 = new NoEffectSpecialEvent(new CreatureRef(var3));
          return (CreatureEvent) ((Object) stackIn_4_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("ija.A(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    CranberrySpecial(int param0, BattleCreature param1, CreatureRef param2) {
        super(param0, param1);
        try {
          this.field_j = param2;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ija.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void appendChatHistory(byte param0, LobbyChatEntry param1) {
        int dupTemp$3 = 0;
        int dupTemp$0 = 0;
        int incrementValue$2 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        int var3Lifetime1;
        var5 = BachelorFridge.field_y;
        try {
          for (var2_int = 0; var2_int < 3; var2_int++) {
            ChatDisplayGroupCounts.field_a[var2_int] = 0;
          }
          for (var2_intLifetime1 = 0; var2_intLifetime1 < CreatureArtworkAndCatalogState.field_n; var2_intLifetime1++) {
            if (param1.field_p == LobbyChatHistoryState.field_k[var2_intLifetime1].field_p) {
              dupTemp$3 = LobbyChatHistoryState.field_k[var2_intLifetime1].getChatDisplayPriority((byte) 124);
              ChatDisplayGroupCounts.field_a[dupTemp$3] = ChatDisplayGroupCounts.field_a[dupTemp$3] + 1;
            }
          }
          dupTemp$0 = param1.getChatDisplayPriority((byte) 124);
          ChatDisplayGroupCounts.field_a[dupTemp$0] = ChatDisplayGroupCounts.field_a[dupTemp$0] + 1;
          var2_intLifetime2 = 0;
          for (var3 = 0; CreatureArtworkAndCatalogState.field_n > var3; var3++) {
            boolean decompiledFrameRemainder0 = true;
            if (LobbyChatHistoryState.field_k[var3].field_p == param1.field_p) {
              var4 = LobbyChatHistoryState.field_k[var3].getChatDisplayPriority((byte) 119);
              if (ChatDisplayGroupCounts.field_a[var4] > ProceduralTextureGraph.field_t) {
                ChatDisplayGroupCounts.field_a[var4] = ChatDisplayGroupCounts.field_a[var4] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              incrementValue$2 = var2_intLifetime2;
              var2_intLifetime2++;
              LobbyChatHistoryState.field_k[incrementValue$2] = LobbyChatHistoryState.field_k[var3];
            }
          }
          var3Lifetime1 = 16 / ((-12 - param0) / 59);
          CreatureArtworkAndCatalogState.field_n = var2_intLifetime2;
          fieldTemp$1 = CreatureArtworkAndCatalogState.field_n;
          CreatureArtworkAndCatalogState.field_n = CreatureArtworkAndCatalogState.field_n + 1;
          LobbyChatHistoryState.field_k[fieldTemp$1] = param1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_23_0 = var2;
          stackIn_23_1 = new StringBuilder().append("ija.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    public static void releaseStatics(int param0) {
        field_p = null;
        if (param0 != -4) {
          field_p = (String) null;
        }
    }

    static {
        field_p = "Email address is unavailable";
    }
}
