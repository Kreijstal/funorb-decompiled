/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DirectionalCreatureSpriteReveal extends CreatureOverlayEffect {
    private int field_o;
    static int[][][] field_k;
    static String[] field_i;
    static boolean field_n;
    static char field_l;
    static volatile boolean field_j;
    static ModalDialogHost field_m;

    final boolean advanceCreatureOverlay(int param0) {
        int fieldTemp$0 = this.field_g - 2;
        this.field_g = this.field_g - 2;
        if (fieldTemp$0 <= 0) {
          return false;
        }
        if (param0 >= 0) {
          field_l = '\001';
          return true;
        }
        return true;
    }

    public static void clearCreatureRevealResources(int param0) {
        field_k = (int[][][]) null;
        field_i = null;
        if (param0 == 4177) {
          field_m = null;
          return;
        }
        String var2 = (String) null;
        DirectionalCreatureSpriteReveal.openExternalUrl(false, (java.applet.Applet) null, (String) null, -36);
        field_m = null;
    }

    final void drawCreatureOverlay(int param0, int param1, int param2) {
        String var6 = null;
        int var5 = BachelorFridge.field_y;
        String var6Lifetime1;
        String var6Lifetime2;
        String var6Lifetime1Lifetime1;
        if (this.field_o == 3) {
          SoftwareRasterizer.setClip(-128 + (param2 - 8), param0 - 32, 1024 - ((this.field_g << 3) + 16) + (param2 - 128), MusicPatchEnvelope.field_m.field_p + (param0 - 32));
          MusicPatchEnvelope.field_m.drawWithOpacity(param2 - 128 - 8, -32 + param0, this.field_g << 1);
          SoftwareRasterizer.resetClip();
          if (param1 != 25415) {
            var6 = (String) null;
            DirectionalCreatureSpriteReveal.openExternalUrl(false, (java.applet.Applet) null, (String) null, 115);
            return;
          }
          return;
        }
        if (this.field_o != 1) {
          if (this.field_o != 4) {
            if (this.field_o != 2) {
              if (param1 != 25415) {
                var6Lifetime1 = (String) null;
                DirectionalCreatureSpriteReveal.openExternalUrl(false, (java.applet.Applet) null, (String) null, 115);
                return;
              }
              return;
            }
            SoftwareRasterizer.setClip(OneSpecial.field_r.field_q + (-128 + (-8 + param2) - 1024 + (this.field_g << 3)), -32 + param0 - 64, OneSpecial.field_r.field_q + 16 + param2 - 128, OneSpecial.field_r.field_p - 32 + (param0 - 64));
            OneSpecial.field_r.drawWithOpacity(-8 + (param2 - 128), -96 + param0, this.field_g << 1);
            SoftwareRasterizer.resetClip();
            if (param1 == 25415) {
              return;
            }
            var6Lifetime1 = (String) null;
            DirectionalCreatureSpriteReveal.openExternalUrl(false, (java.applet.Applet) null, (String) null, 115);
            return;
          }
          SoftwareRasterizer.setClip(OneSpecial.field_r.field_q + param2 - (1056 - (this.field_g << 3)), param0 - 32, OneSpecial.field_r.field_q + (-128 + param2) + 96, -32 + (param0 + OneSpecial.field_r.field_p));
          OneSpecial.field_r.drawWithOpacity(param2 - 128 + 96, param0 - 32, this.field_g << 1);
          SoftwareRasterizer.resetClip();
          if (param1 == 25415) {
            return;
          }
          var6Lifetime1Lifetime1 = (String) null;
          DirectionalCreatureSpriteReveal.openExternalUrl(false, (java.applet.Applet) null, (String) null, 115);
          return;
        }
        SoftwareRasterizer.setClip(-8 + param2, -96 + param0, -(this.field_g << 3) - (-1024 - param2) - 16, MusicPatchEnvelope.field_m.field_p + param0 - 96);
        MusicPatchEnvelope.field_m.drawWithOpacity(param2 - 8, -32 + param0 - 64, this.field_g << 1);
        SoftwareRasterizer.resetClip();
        if (param1 == 25415) {
          return;
        }
        var6Lifetime2 = (String) null;
        DirectionalCreatureSpriteReveal.openExternalUrl(false, (java.applet.Applet) null, (String) null, 115);
    }

    DirectionalCreatureSpriteReveal(BattleScreen param0, CreatureActor param1, int param2) {
        super(param0, param1);
        try {
          this.field_g = 128;
          this.field_o = param2;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gja.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void setPendingDisplayName(String param0, byte param1) {
        if (param1 < 51) {
          return;
        }
        try {
          LoginExtraTextState.field_m = param0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gja.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static boolean isGameCanvasFocusedOrFullscreen(int param0) {
        if (param0 != -16103) {
          return false;
        }
        return GameOptionValueList.field_c != null ? true : SetMoveSlotCooldownEffect.field_i;
    }

    final static void openExternalUrl(boolean param0, java.applet.Applet param1, String param2, int param3) {
        try {
          java.net.MalformedURLException var4 = null;
          RuntimeException var4_ref = null;
          RuntimeException stackIn_11_0 = null;
          StringBuilder stackIn_11_1 = null;
          String stackIn_12_2 = null;
          StringBuilder stackIn_14_1 = null;
          String stackIn_15_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (PlatformTaskDispatcher.field_i.startsWith("win") &&
              BacteriumVerticalSlideAnimation.openHttpUrlOnWindows(param2, -126)) {
              return;
            }
            try {
              if (param3 != 38) {
                DirectionalCreatureSpriteReveal.isGameCanvasFocusedOrFullscreen(10);
              }
              param1.getAppletContext().showDocument(new java.net.URL(param2), "_blank");
              return;
            } catch (java.net.MalformedURLException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4 = (java.net.MalformedURLException) (Object) decompiledCaughtException;
              SpiltMilkEvent.reportClientError(1, "MGR1: " + param2, (Throwable) null);
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_11_0 = var4_ref;
            stackIn_11_1 = new StringBuilder().append("gja.F(").append(param0).append(',');
            if (param1 == null) {
              stackIn_12_2 = "null";
            } else {
              stackIn_12_2 = "{...}";
            }
            stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
            if (param2 == null) {
              stackIn_15_2 = "null";
            } else {
              stackIn_15_2 = "{...}";
            }
            throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param3).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_k = new int[][][]{new int[][]{new int[]{96, 24}}, new int[][]{new int[]{81, 34}, new int[]{110, 34}}, new int[][]{new int[]{72, 34}, new int[]{96, 24}, new int[]{119, 34}}, new int[][]{new int[]{58, 38}, new int[]{82, 26}, new int[]{110, 26}, new int[]{132, 38}}};
        field_i = new String[]{"Showing by rating", "Showing by win percentage"};
        field_l = '/';
        field_j = false;
    }
}
