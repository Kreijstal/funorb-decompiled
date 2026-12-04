/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelayedGamePacket extends IntrusiveNode {
    long field_f;
    int field_i;
    byte[] field_h;
    static LoginPacketKind field_g;
    static String field_j;
    static int field_k;

    final static Sprite copySpriteWithTransparentMask(Sprite param0, byte param1) {
        Sprite var2 = null;
        RuntimeException var2_ref = null;
        Sprite stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 112) {
            DelayedGamePacket.clearPacketAndNameResources(-13);
          }
          var2 = new Sprite(param0.field_n, param0.field_o);
          var2.bindAsRenderTarget();
          param0.drawSilhouette(0, 0, 65793);
          ProgressDialog.field_U.setAsRasterTarget((byte) 14);
          stackIn_3_0 = var2;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("bs.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearPacketAndNameResources(int param0) {
        field_j = null;
        field_g = null;
        if (param0 < 88) {
          Sprite var2 = (Sprite) null;
          DelayedGamePacket.copySpriteWithTransparentMask((Sprite) null, (byte) -55);
        }
    }

    final static void pollAccountStateRefresh(byte param0) {
        RuntimeException decompiledCaughtException = null;
        int[] var1 = null;
        RuntimeException var1_ref = null;
        int var3 = 0;
        int var4 = 0;
        Sprite var5 = null;
        int[] var6 = null;
        int[] var8 = null;
        int var10 = 0;
        int[] var11 = null;
        int[] var12 = null;
        int[] var13 = null;
        int[] var14 = null;
        int[] var17 = null;
        int[] var18 = null;
        int[] var1Lifetime1;
        int var3Lifetime1;
        var4 = BachelorFridge.field_y;
        try {
          if (GameSocketState.field_a) {
            return;
          }
          if (!GameSocketState.field_a &&
            null == TimedAreaAttackAnimation.field_x) {
            TimedAreaAttackAnimation.field_x = PlaceCreatureEffect.queueLobbyChatEntry((byte) -68, 4);
          }
          if (!GameSocketState.field_a &&
            TimedAreaAttackAnimation.field_x.field_j) {
            var13 = ZombiesSpecial.field_q;
            var11 = var13;
            var6 = var11;
            var1 = var6;
            var17 = TimedAreaAttackAnimation.field_x.field_m;
            for (var3 = 0; var3 < 8; var3++) {
              var6[var3] = MassPoisonSpecial.bitwiseOr(var13[var3], var17[var3]);
            }
            var14 = TextureLine.field_i;
            var12 = var14;
            var8 = var12;
            var1Lifetime1 = var8;
            var18 = TimedAreaAttackAnimation.field_x.field_m;
            var10 = 0;
            var3Lifetime1 = var10;
            while (var10 < 8) {
              var8[var10] = MissileLaunchTileReveal.bitwiseAnd(var14[var10], ~var18[var10]);
              var10++;
            }
            GameSocketState.field_a = true;
            TimedAreaAttackAnimation.field_x = null;
          }
          if (param0 > -106) {
            var5 = (Sprite) null;
            DelayedGamePacket.copySpriteWithTransparentMask((Sprite) null, (byte) 34);
          }
          if (GameSocketState.field_a) {
            SlowAllSpecial.refreshDialogAndFridgeState(115);
            TBomberAnimation.registerMultiplayerClientScreens(-122);
            if (OhNoEvent.field_s == 8 &&
              !CreaturePartAnimationSequence.hasEnabledOption(false, TextureLine.field_i)) {
              FramedMessageDialog.switchClientScreenMode(true, 0, false);
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1_ref), "bs.A(" + param0 + ')');
        }
    }

    DelayedGamePacket(long param0, int param1, byte[] param2) {
        try {
          this.field_h = param2;
          this.field_f = param0;
          this.field_i = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "bs.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_g = new LoginPacketKind(3);
        field_j = "Name";
        field_k = 256;
    }
}
