/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DualLinkNodeDeque {
    static int[] field_d;
    static String field_c;
    static String field_f;
    static int field_e;
    private DualLinkNode field_a;
    private DualLinkNode field_b;

    final static void showLoginPanel(boolean param0, boolean param1, int param2) {
        String var4 = (String) null;
        RotationQuaternion.openLoginDialog((String) null, param0, 65536, param1);
        if (param2 != 3) {
          DualLinkNodeDeque.showLoginPanel(false, true, -39);
        }
    }

    final DualLinkNode beginBackward(byte param0) {
        DualLinkNode var2 = null;
        DualLinkNode var2Lifetime1;
        if (param0 != -50) {
          field_e = -33;
          var2 = this.field_a.secondaryPrevious;
          if (this.field_a == var2) {
            this.field_b = null;
            return null;
          }
          this.field_b = var2.secondaryPrevious;
          return var2;
        }
        var2Lifetime1 = this.field_a.secondaryPrevious;
        if (this.field_a == var2Lifetime1) {
          this.field_b = null;
          return null;
        }
        this.field_b = var2Lifetime1.secondaryPrevious;
        return var2Lifetime1;
    }

    final int size(byte param0) {
        DualLinkNode var3 = null;
        int var4 = Vertigo2.field_L ? 1 : 0;
        int var2 = 0;
        DualLinkNode var3Lifetime1;
        if (param0 >= 6) {
          var3 = this.field_a.secondaryPrevious;
          while (var3 != this.field_a) {
            var3 = var3.secondaryPrevious;
            var2++;
          }
          return var2;
        }
        DualLinkNodeDeque.clearStaticReferences(24);
        var3Lifetime1 = this.field_a.secondaryPrevious;
        while (var3Lifetime1 != this.field_a) {
          var3Lifetime1 = var3Lifetime1.secondaryPrevious;
          var2++;
        }
        return var2;
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        int var1 = 118 % ((64 - param0) / 40);
        field_f = null;
        field_c = null;
    }

    final void addLast(boolean param0, DualLinkNode param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != param1.secondaryNext) {
            param1.unlinkSecondary(-125);
          }
          param1.secondaryPrevious = this.field_a;
          param1.secondaryNext = this.field_a.secondaryNext;
          param1.secondaryNext.secondaryPrevious = param1;
          param1.secondaryPrevious.secondaryNext = param1;
          if (!param0) {
            return;
          }
          this.size((byte) 76);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("ak.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final static boolean isActivePrivateChatRecipient(int param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        CharSequence var3 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!MouseWheelInput.field_a) {
            return false;
          }
          var2_int = 83 / ((14 - param0) / 60);
          if (TextureMaterialProperties.field_g == 2 &&
            ToggleOptionWidget.field_Kb != null) {
            var3 = (CharSequence) ((Object) param1);
            if (!ToggleOptionWidget.field_Kb.equals(PlayerNameAndMenuSupport.normalizePlayerName(var3, 320))) {
              return false;
            }
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_13_0 = var2;
          stackIn_13_1 = new StringBuilder().append("ak.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    public DualLinkNodeDeque() {
        this.field_a = new DualLinkNode();
        this.field_a.secondaryPrevious = this.field_a;
        this.field_a.secondaryNext = this.field_a;
    }

    final DualLinkNode removeLast(int param0) {
        if (param0 > -8) {
          return (DualLinkNode) null;
        }
        DualLinkNode var2 = this.field_a.secondaryPrevious;
        if (var2 != this.field_a) {
          var2.unlinkSecondary(-122);
          return var2;
        }
        return null;
    }

    final DualLinkNode nextBackward(boolean param0) {
        DualLinkNode var2 = this.field_b;
        if (var2 == this.field_a) {
          this.field_b = null;
          return null;
        }
        if (param0) {
          this.field_b = var2.secondaryPrevious;
          return var2;
        }
        field_e = 54;
        this.field_b = var2.secondaryPrevious;
        return var2;
    }

    static {
        field_d = new int[4];
        field_f = "Your email address is used to identify this account";
        field_c = "You must play 1 more rated game before playing with the current options.";
        field_e = 3;
    }
}
