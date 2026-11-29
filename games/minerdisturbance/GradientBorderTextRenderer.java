/*
 * Decompiled by CFR-JS 0.4.0.
 */
class GradientBorderTextRenderer extends DefaultTextWidgetRenderer {
    static QuickChatParameterType field_s;

    public final void paintWidget(int param0, int param1, UiWidget param2, int param3, boolean param4) {
        try {
          if (param4) {
            MusicPatchEnvelope.drawGradientBorder(param2.field_q, param2.field_v, param0 - 12153, param1 + param2.field_u, param3 + param2.field_t);
          }
          super.paintWidget(param0, param1, param2, param3, param4);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "gk.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static AchievementQuery requestAchievementFlags(int param0, int param1) {
        AchievementQuery var2 = null;
        AchievementQuery var2Lifetime1;
        if (param1 == 1) {
          var2 = new AchievementQuery();
          StatefulWidgetRenderer.field_v.addLast((byte) 103, var2);
          MineEditorShortcut.writeSavedDataAvailabilityQuery(param1 + 0, param0);
          return var2;
        }
        GradientBorderTextRenderer.requestAchievementFlags(-117, -125);
        var2Lifetime1 = new AchievementQuery();
        StatefulWidgetRenderer.field_v.addLast((byte) 103, var2Lifetime1);
        MineEditorShortcut.writeSavedDataAvailabilityQuery(param1 + 0, param0);
        return var2Lifetime1;
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 > -49) {
          field_s = (QuickChatParameterType) null;
          field_s = null;
          return;
        }
        field_s = null;
    }

    GradientBorderTextRenderer(int param0) {
        this(FinishEditingAction.field_d, param0);
    }

    GradientBorderTextRenderer(BitmapFont param0, int param1) {
        super(param0, 4, 2, 2, 2, param1, -1, 0, 1, param0.field_I, -1, 2147483647, false);
    }

    final static HighscoreRequest getOrRequestHighscoreRows(int param0, int param1, int param2, int param3, int param4) {
        HighscoreRequest var5;
        int var6;
        int var7;
        HighscoreRequest var5Lifetime1;
        var7 = MinerDisturbance.field_ab;
        var5 = (HighscoreRequest) (LoginMethodPreference.field_g.beginForward(107));
        while (var5 != null) {
          if (~param2 == ~var5.field_q) {
            return var5;
          }
          var5 = (HighscoreRequest) (LoginMethodPreference.field_g.nextForward((byte) 56));
        }
        var5Lifetime1 = new HighscoreRequest();
        var5Lifetime1.field_q = param2;
        var5Lifetime1.field_r = param4;
        var5Lifetime1.field_v = param1;
        LoginMethodPreference.field_g.addLast((byte) -94, var5Lifetime1);
        var6 = 51 / ((50 - param3) / 50);
        HighscoreRequest.writeHighscoreRequestPacket((byte) 126, param0, var5Lifetime1);
        return var5Lifetime1;
    }

    static {
        field_s = new QuickChatParameterType(0, 2, 2, 1);
    }
}
