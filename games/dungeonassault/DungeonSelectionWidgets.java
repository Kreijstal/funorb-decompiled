/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DungeonSelectionWidgets {
    static DungeonImageButton field_a;
    static WidgetTransitionPhase field_b;
    static VerticalScrollbar field_c;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_a = null;
        field_b = null;
        if (param0 > -81) {
          field_c = (VerticalScrollbar) null;
        }
    }

    final static void refreshMasteryOrbWidgets(int param0) {
        RuntimeException var1 = null;
        int var2 = 0;
        MasteryOrbWidget var3 = null;
        RuntimeException decompiledCaughtException = null;
        var2 = DungeonAssault.field_K;
        try {
          if (null != KeyboardInput.field_e &&
            KeyboardInput.field_e.field_J != null) {
            var3 = (MasteryOrbWidget) (KeyboardInput.field_e.field_J.beginBackward(-24172));
            while (var3 != null) {
              var3.refreshMasteryOrbArtwork(255);
              var3 = (MasteryOrbWidget) (KeyboardInput.field_e.field_J.nextBackward(param0 + 3));
            }
            if (param0 == 1) {
              return;
            }
            field_c = (VerticalScrollbar) null;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1), "hi.A(" + param0 + ')');
        }
    }

    static {
        field_b = new WidgetTransitionPhase();
    }
}
