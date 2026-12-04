/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyboardSnapshotUpdater {
    static InterfaceFrameSprites field_a;

    final static void updateKeyboardSnapshot(int param0) {
        int var2 = 0;
        int var4 = 0;
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        RuntimeException var1_ref = null;
        int var5 = 0;
        var4 = BachelorFridge.field_y;
        try {
          var1 = TextLayout.field_e;
          synchronized (var1) {
            ChargeAttackEvent.field_x = ChargeAttackEvent.field_x + 1;
            DefaultWidgetRenderer.field_q = HazmatEvent.field_s;
            if (param0 < 82) {
              return;
            }
            if (0 > CreaturePartTransform.field_c) {
              var5 = 0;
              var2 = var5;
              while (var5 < 112) {
                InvincibleEvent.field_q[var5] = false;
                var5++;
              }
              CreaturePartTransform.field_c = BattleUpdate.field_i;
            } else {
              while (BattleUpdate.field_i != CreaturePartTransform.field_c) {
                var2 = WidgetStyle.field_x[BattleUpdate.field_i];
                BattleUpdate.field_i = 1 + BattleUpdate.field_i & 127;
                if (var2 < 0) {
                  InvincibleEvent.field_q[~var2] = false;
                  continue;
                }
                InvincibleEvent.field_q[var2] = true;
              }
            }
            HazmatEvent.field_s = ClamsAnimation.field_x;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = (RuntimeException) (Object) decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1_ref), "hi.A(" + param0 + ')');
        }
    }

    final static void calculateRightAlignedColumnBounds(boolean param0, int[] param1) {
        int var4 = 0;
        int var2_int = 0;
        int var3 = 0;
        int var5 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var5 = BachelorFridge.field_y;
        try {
          var2_int = param1.length;
          PlayerContextMenu.field_d = new int[2 + var2_int];
          PlayerContextMenu.field_d[0] = 50;
          var3 = 590;
          PlayerContextMenu.field_d[1 + var2_int] = var3;
          if (!param0) {
            field_a = (InterfaceFrameSprites) null;
          }
          for (var4 = var2_int; 0 < var4; var4--) {
            var3 = var3 - param1[var4 - 1];
            PlayerContextMenu.field_d[var4] = var3;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("hi.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 < 17) {
          KeyboardSnapshotUpdater.clearStaticReferences((byte) -70);
        }
    }

    static {
    }
}
