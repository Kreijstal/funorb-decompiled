/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CanvasInputAndScoreSubmissionSupport {
    static String field_b;
    static String[] field_f;
    static int field_c;
    static String[] field_a;
    static float field_d;
    static RgbSprite field_e;

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          return;
        }
        field_f = null;
        field_b = null;
        field_a = null;
        field_e = null;
    }

    final static void attachCanvasInputListeners(java.awt.Canvas param0, int param1) {
        RuntimeException var2 = null;
        java.awt.Canvas var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          ContentTransitionDialog.attachKeyboardListeners((java.awt.Component) ((Object) param0), 118);
          StartupLogoAndProgressDisplay.attachMouseListeners((java.awt.Component) ((Object) param0), (byte) 48);
          if (null != TickedSliderRenderer.field_b) {
            TickedSliderRenderer.field_b.attach((java.awt.Component) ((Object) param0), (byte) 86);
          }
          if (param1 == 0) {
            return;
          }
          var3 = (java.awt.Canvas) null;
          CanvasInputAndScoreSubmissionSupport.attachCanvasInputListeners((java.awt.Canvas) null, 44);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("ea.A(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void detachKeyboardListeners(int param0, java.awt.Component param1) {
        try {
          param1.removeKeyListener(ByteStorage.field_c);
          if (param0 != 1) {
            java.awt.Component var3 = (java.awt.Component) null;
            CanvasInputAndScoreSubmissionSupport.detachKeyboardListeners(-106, (java.awt.Component) null);
          }
          param1.removeFocusListener(ByteStorage.field_c);
          StartupLogoMeshRenderer.field_b = -1;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ea.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void writeHighscoreSubmission(PendingScoreSubmission param0, int param1, int param2) {
        CipherPacketBuffer var7 = null;
        CipherPacketBuffer var8 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = HostileSpawn.field_I ? 1 : 0;
        try {
          var7 = AccountRequestIdentifier.field_b;
          var8 = var7;
          var8.writeCipheredByte(19319, param1);
          var8.field_i = var8.field_i + 1;
          var4 = var8.field_i;
          var8.writeByte(103, 1);
          var8.writeShort((byte) -121, param0.field_u);
          var8.writeShort((byte) -126, param0.field_t);
          var8.writeShort((byte) -127, param0.field_j);
          var8.writeInt(param0.field_r, 25251);
          var8.writeInt(param0.field_n, 25251);
          var8.writeInt(param0.field_p, 25251);
          var8.writeInt(param0.field_m, 25251);
          var8.writeByte(119, param0.field_w.length);
          for (var5 = 0; param0.field_w.length > var5; var5++) {
            var7.writeInt(param0.field_w[var5], 25251);
          }
          var8.appendCrc32(var4, 108);
          if (param2 <= 33) {
            field_e = (RgbSprite) null;
          }
          var8.patchByteLength(var8.field_i - var4, -19720);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ea.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_f = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        field_b = "Get to the lift before the charges detonate!";
        field_d = 0.0f;
    }
}
