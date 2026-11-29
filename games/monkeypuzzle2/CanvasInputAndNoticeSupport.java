/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CanvasInputAndNoticeSupport {
    static int field_d;
    static String field_b;
    static Sprite field_e;
    static int field_c;
    static IntrusiveDeque field_a;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 > 116) {
          field_e = null;
          field_b = null;
          return;
        }
        Sprite[] var2 = (Sprite[]) null;
        CanvasInputAndNoticeSupport.configureNoticePanelFrame(-67, (Sprite[]) null, -37, -110);
        field_e = null;
        field_b = null;
    }

    final static void attachCanvasInputListeners(int param0, java.awt.Canvas param1) {
        RuntimeException var2 = null;
        java.awt.Canvas var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          LabeledWidgetContainer.attachKeyboardListeners(-104, (java.awt.Component) ((Object) param1));
          PcmResampler.attachMouseListeners((java.awt.Component) ((Object) param1), true);
          if (DisplayNameSelectionPanel.field_A != null) {
            DisplayNameSelectionPanel.field_A.attach((java.awt.Component) ((Object) param1), -8206);
          }
          if (param0 == 20) {
            return;
          }
          var3 = (java.awt.Canvas) null;
          CanvasInputAndNoticeSupport.attachCanvasInputListeners(-123, (java.awt.Canvas) null);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("af.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void configureNoticePanelFrame(int param0, Sprite[] param1, int param2, int param3) {
        try {
          AccountNameAvailabilityValidator.field_u = new NineSliceFrame(param1);
          VineParticle.field_h = param0;
          SocialContactEntry.field_cb = param2;
          int var4_int = 69 / ((param3 + 60) / 41);
          ClientNoticeAndLevelHeaderSupport.drawClientNoticeFrame((byte) -123);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "af.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_d = 20;
        field_b = "Cancel";
        field_a = new IntrusiveDeque();
    }
}
