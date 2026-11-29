/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusIcon extends ButtonWidget {
    private FieldValidator field_I;
    static ActiveLevel field_L;
    static String field_K;
    private int field_J;

    final String getTooltipText(int param0) {
        if (this.field_q) {
          return this.field_I.getValidationMessage(15914);
        }
        if (param0 != 0) {
          this.getTooltipText(-5);
          return null;
        }
        return null;
    }

    final boolean takeFocus(byte param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 < -104) {
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("ua.QA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 > -109) {
          ValidationStatusIcon.clearStaticReferences(37);
          field_L = null;
          field_K = null;
          return;
        }
        field_L = null;
        field_K = null;
    }

    final void updatePointer(int param0, int param1, byte param2, UiWidget param3) {
        try {
          this.field_J = this.field_J + 1;
          super.updatePointer(param0, param1, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ua.EA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        int var5;
        int var6;
        OverlayAndLoadingStatus var8;
        int var9;
        int var10;
        int var11;
        Sprite var13;
        Sprite var14;
        Sprite var15;
        Sprite var16;
        int var9Lifetime1;
        int var10Lifetime1;
        var11 = TrackController.field_F ? 1 : 0;
        super.drawWidget(param0, param1, param2, param3);
        if (param0 != 0) {
          return;
        }
        var5 = param1 + this.field_p + (this.field_x >> 1);
        var6 = (this.field_u >> 1) + this.field_m + param2;
        var8 = this.field_I.getValidationStatus((byte) -58);
        if (DiskArchiveRequest.field_x == var8) {
          var16 = TrackController.field_D[0];
          var9 = var16.field_s << 1;
          var10 = var16.field_v << 1;
          if (LoginMethod.field_a == null) {
            LoginMethod.field_a = new Sprite(var9, var10);
            SecondaryNodeQueueWithCursor.pushSpriteRasterTarget((byte) 122, LoginMethod.field_a);
          } else {
            if (var9 > LoginMethod.field_a.field_t) {
              LoginMethod.field_a = new Sprite(var9, var10);
              SecondaryNodeQueueWithCursor.pushSpriteRasterTarget((byte) 122, LoginMethod.field_a);
            } else {
              if (LoginMethod.field_a.field_q >= var10) {
                SecondaryNodeQueueWithCursor.pushSpriteRasterTarget((byte) -103, LoginMethod.field_a);
                SoftwareRasterizer.clearRaster();
              } else {
                LoginMethod.field_a = new Sprite(var9, var10);
                SecondaryNodeQueueWithCursor.pushSpriteRasterTarget((byte) 122, LoginMethod.field_a);
              }
            }
          }
          var16.drawRotatedAbout(112, 144, var16.field_s << 4, var16.field_v << 4, -this.field_J << 10, 4096);
          GameShell.restoreRasterState(-74);
          LoginMethod.field_a.drawAdditiveWithIntensity(-var16.field_s + var5, -var16.field_v + var6, 256);
          return;
        }
        if (AsyncRequest.field_t != var8) {
          if (var8 == StartupLogoModels.field_b) {
            var13 = TrackController.field_D[2];
            var13.drawAdditiveWithIntensity(-(var13.field_t >> 1) + var5, var6 - (var13.field_q >> 1), 256);
            return;
          }
          if (TrackController.field_G != var8) {
            return;
          }
          var14 = TrackController.field_D[1];
          var14.drawAdditiveWithIntensity(-(var14.field_t >> 1) + var5, -(var14.field_q >> 1) + var6, 256);
          return;
        }
        var15 = TrackController.field_D[0];
        var9Lifetime1 = var15.field_s << 1;
        var10Lifetime1 = var15.field_v << 1;
        if (LoginMethod.field_a == null) {
          LoginMethod.field_a = new Sprite(var9Lifetime1, var10Lifetime1);
          SecondaryNodeQueueWithCursor.pushSpriteRasterTarget((byte) 122, LoginMethod.field_a);
        } else {
          if (var9Lifetime1 > LoginMethod.field_a.field_t) {
            LoginMethod.field_a = new Sprite(var9Lifetime1, var10Lifetime1);
            SecondaryNodeQueueWithCursor.pushSpriteRasterTarget((byte) 122, LoginMethod.field_a);
          } else {
            if (LoginMethod.field_a.field_q >= var10Lifetime1) {
              SecondaryNodeQueueWithCursor.pushSpriteRasterTarget((byte) -103, LoginMethod.field_a);
              SoftwareRasterizer.clearRaster();
            } else {
              LoginMethod.field_a = new Sprite(var9Lifetime1, var10Lifetime1);
              SecondaryNodeQueueWithCursor.pushSpriteRasterTarget((byte) 122, LoginMethod.field_a);
            }
          }
        }
        var15.drawRotatedAbout(112, 144, var15.field_s << 4, var15.field_v << 4, -this.field_J << 10, 4096);
        GameShell.restoreRasterState(-74);
        LoginMethod.field_a.drawAdditiveWithIntensity(-var15.field_s + var5, -var15.field_v + var6, 256);
    }

    ValidationStatusIcon(FieldValidator param0) {
        try {
          this.field_I = param0;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ua.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_K = "Fullscreen";
    }
}
