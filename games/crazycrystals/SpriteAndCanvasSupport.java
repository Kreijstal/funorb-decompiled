/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SpriteAndCanvasSupport {
    final static void detachCanvasInputListeners(java.awt.Canvas param0, boolean param1) {
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          LoginMethodToken.attachKeyboardListeners(!param1, (java.awt.Component) ((Object) param0));
          if (!param1) {
            SpriteAndCanvasSupport.countSetBits(-16, (byte) -13);
          }
          PasswordFieldRenderer.attachMouseListeners((byte) 60, (java.awt.Component) ((Object) param0));
          if (TextLinkRenderer.field_g != null) {
            TextLinkRenderer.field_g.attach(13212, (java.awt.Component) ((Object) param0));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("mm.B(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final static RgbSprite[] createDecodedRgbSprites(int param0) {
        int var3 = 0;
        byte[] var10 = null;
        int[] var11 = null;
        int[] var9 = null;
        int[] var5 = null;
        int var6 = 0;
        int var2 = 0;
        int var7 = CrazyCrystals.field_B;
        RgbSprite[] var1 = new RgbSprite[LoginCredentials.field_a];
        int var2Lifetime1;
        for (var2 = 0; var2 < LoginCredentials.field_a; var2++) {
          var3 = PlayerExplosionAnimation.field_l[var2] * SessionMenuAndScoreState.field_c[var2];
          var10 = DecodedSpritePixels.field_c[var2];
          var11 = new int[var3];
          var9 = var11;
          var5 = var9;
          for (var6 = 0; var3 > var6; var6++) {
            var5[var6] = BouncyBall.field_z[SpiderWebTile.bitwiseAnd((int) var10[var6], 255)];
          }
          var1[var2] = new RgbSprite(SecondaryIntrusiveDeque.field_c, CloneableTileOverlay.field_o, PlayerExplosionAnimation.field_k[var2], MouseWheelInput.field_a[var2], PlayerExplosionAnimation.field_l[var2], SessionMenuAndScoreState.field_c[var2], var11);
        }
        TextLinkRenderer.clearDecodedSpriteData(2188450);
        var2Lifetime1 = -46 % ((-74 - param0) / 50);
        return var1;
    }

    final static int countSetBits(int param0, byte param1) {
        param0 = (param0 >>> 1 & 1431655765) + (1431655765 & param0);
        param0 = (param0 >>> 2 & 1932735283) + (858993459 & param0);
        param0 = (param0 >>> 4) + param0 & 252645135;
        param0 = param0 + (param0 >>> 8);
        param0 = param0 + (param0 >>> 16);
        if (param1 >= -22) {
          return -82;
        }
        return param0 & 255;
    }

    static {
    }
}
