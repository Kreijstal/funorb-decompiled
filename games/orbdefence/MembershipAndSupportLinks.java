/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MembershipAndSupportLinks {
    final static int findMembershipButtonAt(int param0, int param1, int param2) {
        if (param0 != 24316) {
          return -37;
        }
        if (WidgetTheme.field_n == null) {
          return -1;
        }
        if (WeightedLruCache.field_d > param1) {
          if (GamePacketAndEffectsSupport.field_a > param1) {
            return -1;
          }
          if (param1 >= WidgetTheme.field_n.field_o + GamePacketAndEffectsSupport.field_a) {
            return -1;
          }
          if (param2 < MatchingFieldValidator.field_q) {
            return -1;
          }
          if (param2 >= MatchingFieldValidator.field_q + WidgetTheme.field_n.field_k) {
            return -1;
          }
          return 1;
        }
        if (param1 >= WeightedLruCache.field_d + WidgetTheme.field_n.field_o) {
          if (GamePacketAndEffectsSupport.field_a > param1) {
            return -1;
          }
          if (param1 >= WidgetTheme.field_n.field_o + GamePacketAndEffectsSupport.field_a) {
            return -1;
          }
          if (param2 < MatchingFieldValidator.field_q) {
            return -1;
          }
          if (param2 >= MatchingFieldValidator.field_q + WidgetTheme.field_n.field_k) {
            return -1;
          }
          return 1;
        }
        if (param2 >= AccountNameAndSpriteSupport.field_c &&
          WidgetTheme.field_n.field_k + AccountNameAndSpriteSupport.field_c > param2) {
          return 0;
        }
        if (GamePacketAndEffectsSupport.field_a > param1) {
          return -1;
        }
        if (param1 >= WidgetTheme.field_n.field_o + GamePacketAndEffectsSupport.field_a) {
          return -1;
        }
        if (param2 < MatchingFieldValidator.field_q) {
          return -1;
        }
        if (param2 < MatchingFieldValidator.field_q + WidgetTheme.field_n.field_k) {
          return 1;
        }
        return -1;
    }

    final static void openSupportPage(java.applet.Applet param0, int param1) {
        try {
          java.net.URL var2 = null;
          RuntimeException var2_ref = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref2 = null;
          try {
            try {
              var2 = new java.net.URL(param0.getCodeBase(), "tosupport.ws");
              param0.getAppletContext().showDocument(DefenceRun.applyAppletSessionSettingsToUrl(param0, var2, 120), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref2 = (Exception) (Object) decompiledCaughtException;
              var2_ref2.printStackTrace();
            }
            if (param1 == 1) {
              return;
            }
            MembershipAndSupportLinks.findMembershipButtonAt(-76, -42, -14);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref;
            stackIn_8_1 = new StringBuilder().append("ka.B(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
    }
}
