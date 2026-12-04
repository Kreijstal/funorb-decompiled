/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ActiveBattleScreenState {
    static String field_a;
    static UiComponent field_d;
    static BattleScreen field_c;
    static String field_b;

    public static void clearStaticReferences(byte param0) {
        if (param0 != -75) {
          ActiveBattleScreenState.clearStaticReferences((byte) 111);
        }
        field_a = null;
        field_c = null;
        field_d = null;
        field_b = null;
    }

    final static void assembleLobbyChatWidgets(int param0, boolean param1) {
        BitPacketBuffer.field_n = !param1 ? new LobbyTabPanel(WidgetWrapper.field_B, ByteStorage.field_f) : new LobbyTabPanel(ArenaBasicsTutorialLesson.field_l, MusicVolumeAndLocalizedStartupState.field_b);
        DisableMoveSlotEffect.field_i = new UiComponent(0L, (UiComponent) null);
        DisableMoveSlotEffect.field_i.addChildComponent(-1, BitPacketBuffer.field_n.field_a);
        DisableMoveSlotEffect.field_i.addChildComponent(param0 - 1, IndexedGameOptionWidget.field_wb);
        ClientCanvasLayoutState.field_b = new UiComponent(0L, BoundedRandomAccessFile.field_d);
        ArchiveIndex.field_q = new UiComponent((long)param0, (UiComponent) null);
        ClientCanvasLayoutState.field_b.addChildComponent(-1, FridgeInterface.field_f);
        ClientCanvasLayoutState.field_b.addChildComponent(param0 - 1, ArchiveIndex.field_q);
        ArchiveIndex.field_q.addChildComponent(-1, CreatureMovementDefinition.field_o);
        ArchiveIndex.field_q.addChildComponent(-1, FloatingNotice.field_h);
        BacteriumAnimation.layoutLobbyPanels(param1, true);
    }

    final static boolean hasAllowedDisplayNameCharacters(boolean param0, int param1, CharSequence param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = BachelorFridge.field_y;
        try {
          if (!DamageTileEffect.hasValidDisplayNameStructure(param0, (byte) 125, param2)) {
            return false;
          }
          for (var3_int = 0; var3_int < param2.length(); var3_int++) {
            if (!BacteriumBubbleAnimation.isAllowedDisplayNameCharacter((byte) 117, param2.charAt(var3_int))) {
              return false;
            }
          }
          if (param1 == -15437) {
            return true;
          }
          field_c = (BattleScreen) null;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_17_0 = var3;
          stackIn_17_1 = new StringBuilder().append("dj.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    static {
        field_a = "Open Fridge";
        field_b = "Only available to members.";
    }
}
