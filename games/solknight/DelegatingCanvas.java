/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelegatingCanvas extends java.awt.Canvas {
    static String field_a;
    static StarSpritesAndAccountText[] field_d;
    private java.awt.Component field_f;
    static String field_g;
    static int field_e;
    static long field_b;
    static Archive field_c;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_a = null;
        field_g = null;
        int var1 = -56 / ((param0 - 69) / 43);
        field_d = null;
    }

    final static AccountServiceResult createAccountSuggestionsResult(byte param0, String[] param1) {
        AccountServiceResult var2 = null;
        RuntimeException var2_ref = null;
        AccountServiceResult stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 17) {
            field_e = 88;
          }
          var2 = new AccountServiceResult(false);
          var2.suggestions = param1;
          stackIn_3_0 = var2;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("wk.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    DelegatingCanvas(java.awt.Component param0) {
        try {
          this.field_f = param0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "wk.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean pollKeyboardEvent(byte param0) {
        Object var1 = null;
        Object var1_ref = null;
        Throwable var2 = null;
        String[] var3 = null;
        boolean stackIn_7_0 = false;
        Throwable decompiledCaughtException = null;
        var1_ref = ModalDialogHost.field_J;
        synchronized (var1_ref) {
          if (SingleChildWidgetContainer.field_B == ArchiveDiskAndBenefitsResources.field_a) {
            return false;
          }
          MatchingFieldValidator.field_n = ProgressDialog.field_V[ArchiveDiskAndBenefitsResources.field_a];
          if (param0 != -56) {
            var3 = (String[]) null;
            DelegatingCanvas.createAccountSuggestionsResult((byte) -108, (String[]) null);
          }
          KeyQueueAndTickInterval.field_d = IsaacRandom.field_g[ArchiveDiskAndBenefitsResources.field_a];
          ArchiveDiskAndBenefitsResources.field_a = ArchiveDiskAndBenefitsResources.field_a + 1 & 127;
          stackIn_7_0 = true;
        }
        return stackIn_7_0;
    }

    final static int getKeyboardIdleTicks(int param0) {
        if (param0 != 0) {
          return 31;
        }
        return MouseWheelInput.field_c;
    }

    public final void paint(java.awt.Graphics param0) {
        try {
          this.field_f.paint(param0);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "wk.paint(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void update(java.awt.Graphics param0) {
        try {
          this.field_f.update(param0);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "wk.update(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = "Destroyed: <%0>%";
        field_g = "Create a free Account";
        field_e = 0;
    }
}
