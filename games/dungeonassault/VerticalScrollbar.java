/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class VerticalScrollbar extends DungeonWidget {
    int field_H;
    private int field_F;
    static FieldValidationState field_J;
    int field_D;
    int field_C;
    int field_z;
    static String field_E;
    static String field_B;
    static ConnectionStage field_A;
    static String field_G;

    final void handleWidgetMouseWheel(int param0, int param1) {
        this.field_z = this.field_z + this.field_H * param1;
        if (this.field_C < this.field_z) {
          this.field_z = this.field_C;
        }
        if (param0 != 1) {
          this.handleWidgetClick(-97, (byte) 28, -122);
        }
        if (0 > this.field_z) {
          this.field_z = 0;
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_B = null;
        field_G = null;
        field_A = null;
        field_E = null;
        if (param0 < 69) {
          return;
        }
        field_J = null;
    }

    final void handleWidgetDrag(int param0, int param1, int param2) {
        if (0 == this.field_F) {
          return;
        }
        int var4 = this.mapTrackCoordinateToScrollPosition(param2, true);
        if (var4 > this.field_C) {
          var4 = this.field_C;
        }
        if (var4 < 0) {
          var4 = 0;
        }
        this.field_z = var4;
        if (param1 != 128) {
          VerticalScrollbar.isPointerInsideTutorialPanel(57, 88, (byte) -82);
        }
    }

    final void setScrollbarRange(int param0, int param1) {
        if (param0 != 4973) {
          VerticalScrollbar.isPointerInsideTutorialPanel(-62, 37, (byte) -14);
        }
        this.configureScrollbarSteps(param1 >> 5, -18566, param1, param1 >> 4);
    }

    final static boolean isPointerInsideTutorialPanel(int param0, int param1, byte param2) {
        int var3;
        boolean stackIn_6_0 = false;
        var3 = -8 / ((param2 - 14) / 43);
        stackIn_6_0 = (ArchiveRequest.field_w - 16 <= param1) && (16 + (ArchiveRequest.field_w + 200) > param1) && (param0 >= -32 + MenuScreen.field_w) && (32 + (ProgressDialog.field_kb + MenuScreen.field_w) > param0);
        return stackIn_6_0;
    }

    private final void configureScrollbarSteps(int param0, int param1, int param2, int param3) {
        this.field_H = param0 <= 0 ? 1 : param0;
        if (param1 != -18566) {
          this.field_F = 45;
        }
        this.field_D = param3 > 0 ? param3 : 1;
        this.field_C = param2;
    }

    final static void detachCanvasInputListeners(java.awt.Canvas param0, int param1) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          IntroSequenceScreen.detachKeyboardInput((java.awt.Component) ((Object) param0), -1);
          TutorialMessagePage.detachMouseListeners((byte) 127, (java.awt.Component) ((Object) param0));
          if (param1 != -32) {
            field_B = (String) null;
          }
          if (ViewportSizingController.field_j != null) {
            ViewportSizingController.field_j.detach(false, (java.awt.Component) ((Object) param0));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("pd.R(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void clearAppletSessionAndReload(int param0, java.applet.Applet param1) {
        try {
          LogoMeshMaterial.writeAppletSessionCookie(param1, 31500, "");
          if (param0 != 5189) {
            VerticalScrollbar.isPointerInsideTutorialPanel(66, -39, (byte) -110);
          }
          RaidPartySelectionDialog.reloadAppletPage(param0 ^ 5137, param1);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "pd.L(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void resizeWidget(boolean param0, int param1, int param2) {
        if (67 > param2) {
          param2 = 47;
        }
        super.resizeWidget(param0, param1, param2);
        this.field_F = -20 + param2;
    }

    final void drawWidget(int param0, int param1, int param2) {
        int stackIn_15_0 = 0;
        int stackIn_19_0 = 0;
        int var4;
        int var5;
        int var6;
        int var7;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        var7 = DungeonAssault.field_K;
        var4 = param0 + this.field_t;
        var5 = this.field_i + param2;
        GrowableIntArray.drawClippedDarkeningMask(var5, AchievementIconEntry.field_q, var4, (byte) 99);
        GrowableIntArray.drawClippedDarkeningMask(this.field_F + var5 + 10, TextTooltip.field_f, var4, (byte) 99);
        for (var6 = 0; var6 < 7; var6++) {
          ProceduralTextureGenerator.drawVerticalNoiseLine(var6 + (6 + var4), var5 + 11, this.field_F - 2, DialogMessagePane.field_M);
        }
        for (var6Lifetime1 = 0; var6Lifetime1 < 3; var6Lifetime1++) {
          DungeonAssaultScreen.blendVerticalLine(-var6Lifetime1 + var4 + 5, 11 + var5, this.field_F - 2, 0, 192 - var6Lifetime1 * 64);
          DungeonAssaultScreen.blendVerticalLine(var6Lifetime1 + (13 + var4), var5 + 11, -2 + this.field_F, 0, (3 - var6Lifetime1) * 64);
        }
        for (var6Lifetime2 = 1; -1 + this.field_F > var6Lifetime2; var6Lifetime2++) {
          DungeonAssaultScreen.blendHorizontalLine(var4 + 7, var5 + 10 + var6Lifetime2, 5, 0, -(var6Lifetime2 * 80 / this.field_F) + 144);
        }
        SocialContactNode.field_Kb.draw(var4, var5);
        if (param1 != 8187) {
          return;
        }
        IntroSequenceScreen.field_y.draw(var4, this.field_F + var5 + 10);
        if (this.field_F < 2 * TriangleMesh.field_q.field_v) {
          if (0 == this.field_C) {
            stackIn_19_0 = 0;
          } else {
            stackIn_19_0 = this.field_z * (-23 + this.field_F) / this.field_C;
          }
          var6Lifetime3 = stackIn_19_0;
          SoftwareRasterizer.setClip(var4 + 4, var6Lifetime3 + var5 + 5, TriangleMesh.field_q.field_y + (4 + var4), TriangleMesh.field_q.field_v / 2 + (var6Lifetime3 + 10) + (var5 + 5));
          GrowableIntArray.drawClippedDarkeningMask(10 + var5 + var6Lifetime3, ModalDialogHost.field_G, var4 + 4, (byte) 99);
          GrowableIntArray.drawClippedDarkeningMask(var5 - (-10 - var6Lifetime3) - 23, ModalDialogHost.field_G, 4 + var4, (byte) 99);
          SoftwareRasterizer.resetClip();
          TriangleMesh.field_q.drawScaled(var4 + 4, var6Lifetime3 + var5 + 10, TriangleMesh.field_q.field_y, TriangleMesh.field_q.field_v / 2);
        } else {
          if (this.field_C == 0) {
            stackIn_15_0 = 0;
          } else {
            stackIn_15_0 = this.field_z * (this.field_F - 46) / this.field_C;
          }
          var6Lifetime3 = stackIn_15_0;
          GrowableIntArray.drawClippedDarkeningMask(var6Lifetime3 + (10 + var5), ModalDialogHost.field_G, 4 + var4, (byte) 99);
          TriangleMesh.field_q.draw(var4 + 4, var6Lifetime3 + 10 + var5);
        }
    }

    VerticalScrollbar(int param0, int param1, int param2, int param3, int param4, int param5) {
        super(param0, param1, 19, param3, param2);
        this.field_z = param5;
        this.field_F = param3 - 20;
        this.setScrollbarRange(4973, param4);
    }

    final void handleWidgetClick(int param0, byte param1, int param2) {
        int var4;
        if (param1 > -59) {
          return;
        }
        if (this.field_F == 0) {
          return;
        }
        var4 = this.mapTrackCoordinateToScrollPosition(param0, true);
        if (var4 > this.field_z) {
          this.field_z = this.field_z + this.field_D;
        } else {
          if (var4 < this.field_z) {
            this.field_z = this.field_z - this.field_D;
          }
        }
        if (this.field_C < this.field_z) {
          this.field_z = this.field_C;
        }
        if (this.field_z < 0) {
          this.field_z = 0;
        }
    }

    private final int mapTrackCoordinateToScrollPosition(int param0, boolean param1) {
        int var3 = 0;
        if (!param1) {
          this.drawWidget(34, -43, 108);
        }
        if (TriangleMesh.field_q.field_v * 2 > this.field_F) {
          var3 = (param0 - 16) * this.field_C / (-23 + this.field_F);
        } else {
          var3 = this.field_C * (-33 + param0) / (this.field_F - 46);
        }
        return var3;
    }

    static {
        field_J = new FieldValidationState();
        field_G = "Giant Spider";
        field_B = "Sound: ";
    }
}
