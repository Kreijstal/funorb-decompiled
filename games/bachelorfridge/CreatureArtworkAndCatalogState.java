/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreatureArtworkAndCatalogState extends LobbySpectateAndArchiveState {
    static int field_o;
    static Sprite[][] field_l;
    static UiComponent field_m;
    static int field_n;

    final static String[][] readStringTable(boolean param0, PacketBuffer param1) {
        int var5 = 0;
        int var6 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        String[][] var4 = null;
        int var7 = 0;
        String[][] stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = BachelorFridge.field_y;
        try {
          if (param0) {
            field_l = (Sprite[][]) null;
          }
          var2_int = param1.readUnsignedShort((byte) 117);
          var3 = param1.readUnsignedShort((byte) 95);
          var4 = new String[var2_int][var3];
          for (var5 = 0; var5 < var2_int; var5++) {
            for (var6 = 0; var6 < var3; var6++) {
              var4[var5][var6] = param1.readLegacyUtf8String((byte) 120);
            }
          }
          stackIn_10_0 = var4;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_13_0 = var2;
          stackIn_13_1 = new StringBuilder().append("qs.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static void buildCatalogNameLookup(boolean param0) {
        int var1_int = 0;
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = BachelorFridge.field_y;
        try {
          SoundCache.field_h = new IntrusiveNodeHashTable(16);
          var1_int = 0;
          if (param0) {
            field_l = (Sprite[][]) null;
          }
          while (StampedeAnimation.field_C.length > var1_int) {
            SoundCache.field_h.put((long)StampedeAnimation.field_C[var1_int].toLowerCase().hashCode(), (byte) 127, new IntegerValueNode(var1_int));
            var1_int++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "qs.B(" + param0 + ')');
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 != -5232) {
          return;
        }
        field_m = null;
        field_l = (Sprite[][]) null;
    }

    final static void decrementLobbyTransitionTimers(int param0) {
        int var2 = BachelorFridge.field_y;
        if (CrossedSineBandsOperator.field_q > 0) {
          CrossedSineBandsOperator.field_q = CrossedSineBandsOperator.field_q - 1;
        } else {
          if (CreatureActionPanelState.field_p > 0) {
            CreatureActionPanelState.field_p = CreatureActionPanelState.field_p - 1;
          } else {
            if (!(FridgeFontState.field_m <= 0)) {
              FridgeFontState.field_m = FridgeFontState.field_m - 1;
            }
          }
        }
        if (CrossedSineBandsOperator.field_q > 0) {
          IncomingAnimation.layoutSlidingLobbyControls(param0 + 11100);
        }
        if (CreatureActionPanelState.field_p > 0) {
          TabbedWidgetContainer.layoutLobbyTabTransition(CreatureActionPanelState.field_p, false);
        }
        if (!(FridgeFontState.field_m <= 0)) {
          TabbedWidgetContainer.layoutLobbyTabTransition(FridgeFontState.field_m, false);
        }
        if (param0 != -10901) {
          PacketBuffer var3 = (PacketBuffer) null;
          CreatureArtworkAndCatalogState.readStringTable(false, (PacketBuffer) null);
        }
    }

    static {
    }
}
