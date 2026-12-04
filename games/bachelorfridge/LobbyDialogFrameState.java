/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyDialogFrameState {
    static String field_a;

    public static void releaseStatics(int param0) {
        field_a = null;
        if (param0 != -22089) {
          field_a = (String) null;
        }
    }

    final static void configureLobbyDialogFrame(int param0, InterfaceFrameSprites param1, int param2, boolean param3) {
        try {
          LabeledWidgetContainer.field_I = param0;
          DraggableWidgetContainer.field_I = param1;
          TransformedCreatureSpriteBank.field_j = param2;
          if (param3) {
            field_a = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "jn.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void playLobbyInterfaceSound(int param0) {
        EmailDomainAndSampleSupport.playSoundEffect(IconButtonMenuScreen.field_i[param0], true);
    }

    static {
        field_a = "The '<%0>' setting needs to be changed.";
    }
}
