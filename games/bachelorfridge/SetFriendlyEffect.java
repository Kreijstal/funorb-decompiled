/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SetFriendlyEffect extends EventEffect {
    private int field_j;
    static Sprite field_k;
    static String field_i;

    final static int findMenuOptionAtPoint(int param0, int param1, int param2) {
        int var3_int = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_8_0 = 0;
        int stackIn_14_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var8 = BachelorFridge.field_y;
        try {
          if (param2 > -118) {
            field_k = (Sprite) null;
          }
          var3_int = 0;
          var4 = HailSpecial.field_s;
          while (SingleButtonNoticeDialog.field_h.length > var3_int) {
            var5 = LobbyConnectionMessages.field_l[var3_int];
            if (0 > var5) {
              var4 = var4 + FlyAnimation.field_z;
            } else {
              var6 = FreezerPadlockSprite.measureMenuTextWidth(true, -103, SingleButtonNoticeDialog.field_h[var3_int]);
              var7 = CreatureBounceAnimation.field_k - (var6 >> 1);
              var4 = var4 + BagAndTileDropSprites.field_d;
              if (SleepAnimation.containsPointInRectangle((PasswordEmailWarningState.field_d << 1) + DialogMessagePane.field_D, param1, (CreatureSpriteParticleEmitter.field_k << 1) + var6, 1, var7 - CreatureSpriteParticleEmitter.field_k, var4, param0)) {
                stackIn_8_0 = var5;
                return stackIn_8_0;
              }
              var4 = var4 + (BagAndTileDropSprites.field_d + (PasswordEmailWarningState.field_d << 1) + DialogMessagePane.field_D);
            }
            var3_int++;
          }
          stackIn_14_0 = -1;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var3), "rla.D(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    SetFriendlyEffect(CreatureRef param0, int param1) {
        try {
          this.field_j = param1;
          this.target = param0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "rla.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void write(PacketBuffer param0, byte param1) {
        try {
          super.write(param0, (byte) -123);
          FlirtAnimation.writePackedCreatureReference(this.target, 117, param0);
          param0.writeByte(this.field_j, 0);
          int var3_int = -78 / ((34 - param1) / 58);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "rla.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void releaseStatics(byte param0) {
        field_k = null;
        if (param0 != 29) {
          field_k = (Sprite) null;
          field_i = null;
          return;
        }
        field_i = null;
    }

    final void apply(BattleCreature param0, BattleState param1, int param2) {
        BattleCreature var6 = this.target.resolveCreature(74, param1);
        BattleCreature var4 = var6;
        if (var6 == null) {
          return;
        }
        try {
          var6.friendly = this.field_j;
          if (param2 != 12) {
            PacketBuffer var5 = (PacketBuffer) null;
            this.write((PacketBuffer) null, (byte) -61);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "rla.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static int getRedComponent(boolean param0, int param1) {
        if (param0) {
          field_k = (Sprite) null;
          return 255 & param1 >> 16;
        }
        return 255 & param1 >> 16;
    }

    final static void drawModalOverlay(byte param0, boolean param1) {
        if (param0 == -1) {
          LobbyMenuButtonStyleState.drawDialogOverlay(param0 + 1, param1, true);
          return;
        }
        SetFriendlyEffect.findMenuOptionAtPoint(-108, -62, 102);
        LobbyMenuButtonStyleState.drawDialogOverlay(param0 + 1, param1, true);
    }

    static {
        field_i = "Loading extra data";
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static void drawModalOverlayWithIntGuard(int param0, boolean param1) {
        if (param0 == -1) {
          LobbyMenuButtonStyleState.drawDialogOverlay(param0 + 1, param1, true);
          return;
        }
        SetFriendlyEffect.findMenuOptionAtPoint(-108, -62, 102);
        LobbyMenuButtonStyleState.drawDialogOverlay(param0 + 1, param1, true);
    }
}
