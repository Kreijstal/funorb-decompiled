/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyChatEntry {
    UiComponent field_h;
    int field_b;
    boolean field_i;
    int field_m;
    int field_p;
    static IntrusiveDeque field_l;
    int field_j;
    String field_k;
    String field_g;
    String field_n;
    static FridgeInterface field_f;
    int field_d;
    long field_a;
    static int[] field_c;
    int[] field_o;
    String field_e;

    public static void releaseStatics(int param0) {
        field_c = null;
        if (param0 != 0) {
          return;
        }
        field_f = null;
        field_l = null;
    }

    final static byte[] copyBytes(byte param0, byte[] param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        byte[] var3 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = param1.length;
          var3 = new byte[var2_int];
          ArrayOperations.copy(param1, 0, var3, 0, var2_int);
          if (param0 < 118) {
            LobbyChatEntry.releaseStatics(-47);
          }
          stackIn_3_0 = var3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("gs.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final int getChatDisplayPriority(byte param0) {
        if (this.field_i) {
          return 2;
        }
        if (this.field_p == 2 &&
          this.field_b > 0) {
          return 2;
        }
        if (~this.field_a == ~LabeledWidgetContainer.field_F) {
          return 1;
        }
        if (PasswordEmailWarningState.field_c == 2 &&
          BirthDateValidator.isPlayerOnFriendList(3, this.field_g)) {
          return 1;
        }
        if (param0 >= 117) {
          return 0;
        }
        this.field_h = (UiComponent) null;
        return 0;
    }

    LobbyChatEntry(boolean param0) {
        this.field_m = CreatureActor.field_g;
        this.field_i = OneAnimation.field_x;
        this.field_e = AxisScrollbar.field_yb;
        this.field_b = TextLayout.field_d;
        this.field_k = ArenaOverlaySpriteAndLabelState.field_a;
        this.field_d = BacteriumVerticalStepAnimation.field_m;
        this.field_g = GameConnectionPhase.field_b;
        this.field_n = EdgeDetectOperator.field_n;
        this.field_p = MoveAnimationTimingAndSessionType.field_a;
        this.field_j = DisableAnimation.field_w;
        if (param0) {
          this.field_o = PrivateChatRecipientState.field_a;
        } else {
          this.field_o = null;
        }
        this.field_a = MusicVolumeAndLocalizedStartupState.field_a;
    }

    LobbyChatEntry(int param0, String param1, int param2, String param3, String param4) {
        try {
          this.field_k = param3;
          this.field_i = true;
          this.field_e = param1;
          this.field_b = 0;
          this.field_a = 0L;
          this.field_j = 0;
          this.field_o = null;
          this.field_d = param2;
          this.field_n = param4;
          this.field_m = 0;
          this.field_g = param1;
          this.field_p = param0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gs.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final static EventEffect decodeAllCreatureHealthEffect(boolean param0, PacketBuffer param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        EventEffect stackIn_2_0 = null;
        ChangeAllCreaturesHealthEffect stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            stackIn_2_0 = (EventEffect) null;
            return stackIn_2_0;
          }
          var2_int = param1.readUnsignedShort((byte) 113);
          stackIn_4_0 = new ChangeAllCreaturesHealthEffect(var2_int);
          return (EventEffect) ((Object) stackIn_4_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("gs.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    static {
        field_l = new IntrusiveDeque();
        field_c = new int[24];
    }
}
