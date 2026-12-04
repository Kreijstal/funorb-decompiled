/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TemporaryTileEffectAndLobbyState extends TileEffect {
    private int field_f;
    static LobbyRosterPanel field_g;

    final boolean advanceTileEffect(int param0) {
        int fieldTemp$0 = this.field_f - 1;
        this.field_f = this.field_f - 1;
        if (0 > fieldTemp$0) {
          this.field_e.field_h.markTileHidden(-1, this.field_c, this.field_d);
          return true;
        }
        if (param0 > 21) {
          return false;
        }
        this.advanceTileEffect(-23);
        return false;
    }

    final static void recordPendingQuickChatSelection(long param0, byte param1, int param2, int param3, String param4) {
        try {
          ChatInputPrompt.field_vb = param3;
          EmailFormatValidator.field_h = param2;
          PasswordValidator.field_g = true;
          PitHazardTutorialState.field_b = param0;
          StripeOperator.field_l = param4;
          if (param1 != -47) {
            TemporaryTileEffectAndLobbyState.releaseStatics(0);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ob.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        if (param1 != 0) {
          this.advanceTileEffect(1);
        }
    }

    TemporaryTileEffectAndLobbyState(BattleScreen param0, int param1, int param2) {
        super(param0, param1, param2);
        try {
          this.field_f = 100;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ob.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 != 0) {
          field_g = (LobbyRosterPanel) null;
          field_g = null;
          return;
        }
        field_g = null;
    }

    final static void registerCreatureType(String param0, int param1, int[] param2, String param3, int param4, byte param5, int param6, String param7, GameOptionValueList param8, int[] param9) {
        try {
          CreaturePartTransform.field_a[param4] = new CreatureType(param6, param0, param7, param2, param9, param1, param8, param3);
          if (param5 != 22) {
            String var11 = (String) null;
            TemporaryTileEffectAndLobbyState.recordPendingQuickChatSelection(-114L, (byte) -127, -69, -33, (String) null);
          }
          param4++;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ob.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ',' + (param7 != null ? "{...}" : "null") + ',' + (param8 != null ? "{...}" : "null") + ',' + (param9 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        if (param1) {
          LobbyOptionAndEffectSprites.field_b[4].drawWithOpacity(param2, -64 + param0, (100 - this.field_f) * 192 / 100);
          return;
        }
    }

    static {
    }
}
