/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountOverlayLayout {
    static String field_c;
    static int field_b;
    static int field_a;

    public static void resetStaticState(int param0) {
        field_c = null;
        if (param0 != -2) {
          field_a = 49;
        }
    }

    final static void layoutAccountOverlayWidgets(int param0, int param1, int param2, int param3, int param4, int param5) {
        int var12 = 0;
        int var6_int = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var13 = 0;
        int var14 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7Lifetime1;
        var14 = Chess.field_G;
        try {
          var6_int = param0 + 493 + param3 + 2 + 8;
          DropTargetWidgetContainer.field_N.setWidgetBounds(3, -6 + var6_int, -2147483648, -6 + AccountNameAvailabilityValidator.field_m.field_pb, 3);
          var7 = -5 + DropTargetWidgetContainer.field_N.field_pb;
          IntrusiveDequeIterator.field_e.setWidgetBounds(5, 487 + (param3 + param0), -2147483648, param5, -param5 + var7);
          BoundedRandomAccessFile.field_f.setWidgetBounds(param3, -AccountResultAndMouseInputState.field_c.field_M + (-param3 + IntrusiveDequeIterator.field_e.field_M), -2147483648, param5, 0);
          AccountResultAndMouseInputState.field_c.setWidgetBounds(param3 + BoundedRandomAccessFile.field_f.field_M, AccountResultAndMouseInputState.field_c.field_M, -2147483648, param5, 0);
          var7 = var7 - (param5 + 2);
          ChessAchievementSubmission.field_j.setScrollablePanelBounds(2, -5 + var7, 5, -3, param0, 5, 2 + (param3 + 485) + param0);
          if (AccountRegistrationPanel.field_O != null) {
            AccountRegistrationPanel.field_O.setBounds(ChessAchievementSubmission.field_j.field_V, 34, ChessAchievementSubmission.field_j.field_pb, ChessAchievementSubmission.field_j.field_M, ChessAchievementSubmission.field_j.field_mb);
          }
          var8 = -param3 + AccountNameAvailabilityValidator.field_m.field_M - var6_int;
          var9 = var8 / 2;
          var10 = param2 + (var9 + param3);
          var11 = 0;
          if (param1 > -127) {
            return;
          }
          for (var12 = 0; var12 < 6; var12++) {
            if (var12 >= 5 ||
              null != DelegatingCanvas.field_d[var12]) {
              var13 = 3 + (-6 + AccountNameAvailabilityValidator.field_m.field_pb + 2) * var11 / (ChessScreenAndThemeSupport.field_d + 1);
              var11++;
              var7Lifetime1 = -var13 - 2 + 3 + (-6 + (AccountNameAvailabilityValidator.field_m.field_pb + 2)) * var11 / (1 + ChessScreenAndThemeSupport.field_d);
              if (var12 < 5) {
                DelegatingCanvas.field_d[var12].setWidgetBounds(var6_int, var8, -2147483648, var7Lifetime1, var13);
                NameSuggestionsPanel.field_K[var12].setWidgetBounds(param3, var9 - param3, -2147483648, var7Lifetime1, 0);
                ChessPieceAndFontSupport.field_i[var12].setWidgetBounds(var9, param2, -2147483648, -param4 + var7Lifetime1 - param4, param4);
                UiWidget.field_l[var12].setWidgetBounds(var10, -var10 + var8 - param3, -2147483648, -param4 + var7Lifetime1 - param4, param4);
              } else {
                ContentTransitionDialog.field_jb.setWidgetBounds(var6_int, var8, -2147483648, var7Lifetime1, var13);
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var6), "rn.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    static {
        field_c = "Change display name";
        field_b = 2;
        field_a = -1;
    }
}
