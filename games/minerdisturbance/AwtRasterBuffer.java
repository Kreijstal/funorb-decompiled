/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class AwtRasterBuffer {
    static double field_k;
    java.awt.Image field_g;
    static BufferedSocket field_i;
    int field_c;
    int[] field_f;
    static byte[][] field_a;
    static String[][] field_h;
    int field_d;
    static AccountRequestState field_e;
    static String field_j;
    static boolean field_b;

    final static void detachCanvasInputListeners(java.awt.Canvas param0, int param1) {
        RuntimeException var2 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          EmailValidationError.detachKeyboardListeners(param1 ^ 2670, (java.awt.Component) ((Object) param0));
          CrossfadingMidiPcmStream.detachMouseListeners((byte) -106, (java.awt.Component) ((Object) param0));
          if (null != AccountTextInput.field_e) {
            AccountTextInput.field_e.detach(1000, (java.awt.Component) ((Object) param0));
          }
          if (param1 == 0) {
            return;
          }
          field_h = (String[][]) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("ci.E(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final static boolean canAttemptAutomaticReconnect(int param0) {
        if (param0 <= 36) {
          field_i = (BufferedSocket) null;
          if (ClientStartupState.field_b < 10) {
            return false;
          }
          if (!SecondaryNodeDeque.field_b) {
            return !MusicPatchPcmStream.isGameSocketLoggedIn((byte) -97) ? true : false;
          }
          return false;
        }
        if (ClientStartupState.field_b < 10) {
          return false;
        }
        if (!SecondaryNodeDeque.field_b) {
          return !MusicPatchPcmStream.isGameSocketLoggedIn((byte) -97) ? true : false;
        }
        return false;
    }

    abstract void drawImage(int param0, int param1, java.awt.Graphics param2, int param3);

    final void setAsRasterTarget(byte param0) {
        SoftwareRasterizer.setRasterBuffer(this.field_f, this.field_c, this.field_d);
        if (param0 != -45) {
          java.awt.Component var3 = (java.awt.Component) null;
          this.initialize((java.awt.Component) null, -30, 28, 18);
        }
    }

    public static void resetStaticState(int param0) {
        field_e = null;
        field_j = null;
        if (param0 == 0) {
          field_h = (String[][]) null;
          field_a = (byte[][]) null;
          field_i = null;
          return;
        }
        field_b = true;
        field_h = (String[][]) null;
        field_a = (byte[][]) null;
        field_i = null;
    }

    final static IndexedSprite copyIndexedSpriteWithPalette(IndexedSprite param0, byte param1, int[] param2) {
        IndexedSprite var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        IndexedSprite stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new IndexedSprite(0, 0, 0);
          var4 = 111 / ((param1 + 29) / 57);
          var3.field_k = param0.field_k;
          var3.field_n = param2;
          var3.field_a = param0.field_a;
          var3.field_f = param0.field_f;
          var3.field_b = param0.field_b;
          var3.field_m = param0.field_m;
          var3.field_j = param0.field_j;
          var3.field_e = param0.field_e;
          stackIn_1_0 = var3;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_4_0 = var3_ref;
          stackIn_4_1 = new StringBuilder().append("ci.C(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static boolean matchesLocalDisplayName(int param0, String param1) {
        RuntimeException var2 = null;
        CharSequence var3 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -27933) {
            return false;
          }
          var3 = (CharSequence) ((Object) param1);
          stackIn_4_0 = ClientTextSupport.field_b.equals(LoginPanel.normalizeAccountName(-95, var3));
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("ci.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    abstract void initialize(java.awt.Component param0, int param1, int param2, int param3);

    static {
        field_h = new String[][]{new String[]{"Your dynamite will not go off in water. Try draining the water away or placing the explosives somewhere dryer. Alternatively, buy a charge - that will work underwater."}};
        field_k = 0.0;
        field_e = new AccountRequestState();
        field_j = "You are not currently logged in to the service. To save your score, progress and Achievements, you must log in or create an account.";
    }
}
