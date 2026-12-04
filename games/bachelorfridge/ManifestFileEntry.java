/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ManifestFileEntry extends IntrusiveNode {
    static ResourceArchive field_h;
    boolean field_f;
    int field_g;

    final static void initializeLobbyTabContents(int param0) {
        SetMoveSlotCooldownEffect.field_m = new UiComponent(0L, (UiComponent) null);
        if (IntrusiveDeque.field_c) {
          SetMoveSlotCooldownEffect.field_m.addChildComponent(-1, ArenaBasicsTutorialLesson.field_m);
        }
        SetMoveSlotCooldownEffect.field_m.addChildComponent(-1, CreatureMovementDefinition.field_o);
        if (param0 == 2048) {
          ChangeHealthAndStatusEffect.field_j = new LobbyTabPanel(FlyEvent.field_r, SetMoveSlotCooldownEffect.field_m);
          MoveInfoPanel.field_e = new UiComponent(0L, (UiComponent) null);
          MoveInfoPanel.field_e.addChildComponent(-1, ChangeHealthAndStatusEffect.field_j.field_a);
          MoveInfoPanel.field_e.addChildComponent(-1, LobbyAcceptActionState.field_g);
          ParticleRandomAndLobbyLayoutState.layoutLobbyMainPanel((byte) -6);
          return;
        }
        ManifestFileEntry.initializeLobbyTabContents(93);
        ChangeHealthAndStatusEffect.field_j = new LobbyTabPanel(FlyEvent.field_r, SetMoveSlotCooldownEffect.field_m);
        MoveInfoPanel.field_e = new UiComponent(0L, (UiComponent) null);
        MoveInfoPanel.field_e.addChildComponent(-1, ChangeHealthAndStatusEffect.field_j.field_a);
        MoveInfoPanel.field_e.addChildComponent(-1, LobbyAcceptActionState.field_g);
        ParticleRandomAndLobbyLayoutState.layoutLobbyMainPanel((byte) -6);
    }

    final static void reopenLoginAfterBackAction(byte param0) {
        if (ChatPasswordWarningState.field_c) {
          ChangeHealthAndStatusEffect.field_i = true;
          int var1 = -76 % ((param0 - 32) / 42);
          OneAnimation.showLoginDialog(false, 19626);
          DirectionalCreatureParticleBurst.field_j = 0;
          return;
        }
        throw new IllegalStateException();
    }

    private final void decodeManifestEntry(PacketBuffer param0, int param1) {
        RuntimeException var3 = null;
        boolean stackIn_3_1 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_g = param0.readInt(-95);
          stackIn_3_1 = (param0.readUnsignedByte(16711935) != 0);
          this.field_f = stackIn_3_1;
          if (param1 == -26011) {
            return;
          }
          ManifestFileEntry.lookupFixedPointCosine(-71, (byte) 7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("ft.D(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void releaseStatics(byte param0) {
        field_h = null;
        int var1 = -81 / ((param0 - 3) / 50);
    }

    final static int lookupFixedPointCosine(int param0, byte param1) {
        if (param1 > -127) {
          return -124;
        }
        param0 = param0 & 8191;
        if (4096 <= param0) {
          return param0 >= 6144 ? QuarterWaveTrigTable.field_b[param0 - 6144] : -QuarterWaveTrigTable.field_b[6144 - param0];
        }
        return 2048 > param0 ? QuarterWaveTrigTable.field_b[2048 - param0] : -QuarterWaveTrigTable.field_b[-2048 + param0];
    }

    ManifestFileEntry(PacketBuffer param0) {
        try {
          this.decodeManifestEntry(param0, -26011);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ft.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
