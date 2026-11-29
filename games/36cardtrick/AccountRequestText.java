/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRequestText {
    static DialogTransitionPhase field_b;
    static ResourceArchive field_c;
    private boolean field_f;
    private String field_e;
    static PlatformTaskDispatcher field_a;
    static String[] field_d;

    final String getText(int param0) {
        if (param0 != 0) {
          AccountRequestText.showAccountCreationForm(false);
          return this.field_e;
        }
        return this.field_e;
    }

    final static void showAccountCreationForm(boolean param0) {
        CheckboxRenderer.field_a = new AccountRegistrationPanel();
        IntrusiveNodeHashTable.field_h.replaceContent(CheckboxRenderer.field_a, (byte) 48);
        if (param0) {
          AccountRequestText.clearStaticReferences((byte) 87);
        }
    }

    AccountRequestText(String param0) {
        this(param0, false);
    }

    final boolean shouldSubmitText(boolean param0) {
        if (!param0) {
          this.field_f = false;
          return this.field_f;
        }
        return this.field_f;
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_b = null;
        field_d = null;
        if (param0 != -63) {
          field_b = (DialogTransitionPhase) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    AccountRequestText(String param0, boolean param1) {
        RuntimeException var3 = null;
        boolean stackIn_6_1 = false;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_e = param0;
          if (null == this.field_e) {
            this.field_e = "";
          }
          stackIn_6_1 = (param1);
          this.field_f = stackIn_6_1;
          if (this.field_e.length() != 0) {
            return;
          }
          this.field_f = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("jk.<init>(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_b = new DialogTransitionPhase();
        field_d = new String[]{"All scores", "My scores", "Best each"};
    }
}
