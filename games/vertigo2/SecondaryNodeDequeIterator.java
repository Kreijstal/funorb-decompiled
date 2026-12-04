/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDequeIterator implements Iterator {
    private DualLinkNode field_c;
    private SecondaryNodeDeque field_e;
    private DualLinkNode field_d;
    static String field_b;
    static volatile int field_a;

    final static UiPanel getFriendsListRowsWidget(boolean param0) {
        if (!param0) {
          return (UiPanel) null;
        }
        return IncomingPlayerInputBatch.getFriendsListRowsWidget(-126);
    }

    final static boolean handleQuickChatMenuKey(int param0, int param1, int param2) {
        if (param0 != 31077) {
          return true;
        }
        if (DebouncedFieldValidator.field_f == 13) {
          LobbyThemeAndLeaderboardSupport.dismissQuickChatMenu(9110);
          return true;
        }
        if (DebouncedFieldValidator.field_f == 102) {
          TextureOperator.field_n.resetMenuSelection((byte) 34);
          return true;
        }
        if (TextureOperator.field_n == null) {
          return false;
        }
        if (TextureOperator.field_n.handleQuickChatMenuKey(param1, false, param2)) {
          return true;
        }
        return false;
    }

    final static void setChatChannelFilter(int param0, int param1, int param2, byte param3) {
        if (param3 < 47) {
          return;
        }
        if (param0 == 0 &&
          TileTextureFilter.field_B != param1) {
          TileTextureFilter.field_B = param1;
          CellularNoiseTextureFilter.field_B = true;
          ColorGradientTextureFilter.sendChatChannelFilterSettings(1, param2);
        }
        if (param0 == 1 &&
          param1 != ConfirmedEmailAvailabilityValidator.field_p) {
          ConfirmedEmailAvailabilityValidator.field_p = param1;
          CellularNoiseTextureFilter.field_B = true;
          ColorGradientTextureFilter.sendChatChannelFilterSettings(1, param2);
        }
        if (2 != param0) {
          return;
        }
        if (param1 == SpriteLookupAndChatRateLimit.field_b) {
          return;
        }
        SpriteLookupAndChatRateLimit.field_b = param1;
        CellularNoiseTextureFilter.field_B = true;
        ColorGradientTextureFilter.sendChatChannelFilterSettings(1, param2);
    }

    public final void remove() {
        if (null == this.field_c) {
          throw new IllegalStateException();
        }
        this.field_c.unlinkSecondary(-105);
        this.field_c = null;
    }

    public static void clearStaticReferences(int param0) {
        int var1 = 21 / ((36 - param0) / 55);
        field_b = null;
    }

    final static int parseDecimalInt(int param0, CharSequence param1) {
        RuntimeException var2 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > 68) {
            stackIn_4_0 = IntrusiveNode.parseIntInRadix(10, true, param1, true);
            return stackIn_4_0;
          }
          stackIn_2_0 = -31;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("cf.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public final Object next() {
        Object var1 = this.field_d;
        if (this.field_e.sentinel == var1) {
          this.field_d = null;
          var1 = null;
        } else {
          this.field_d = ((DualLinkNode) (var1)).secondaryPrevious;
        }
        this.field_c = (DualLinkNode) (var1);
        return var1;
    }

    final static int parseIntegerInRadix(int param0, CharSequence param1, byte param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = 83 % ((param2 - 8) / 48);
          stackIn_1_0 = IntrusiveNode.parseIntInRadix(param0, true, param1, true);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_4_0 = var3;
          stackIn_4_1 = new StringBuilder().append("cf.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param2).append(')').toString());
        }
    }

    public final boolean hasNext() {
        return this.field_e.sentinel != this.field_d;
    }

    SecondaryNodeDequeIterator(SecondaryNodeDeque param0) {
        this.field_c = null;
        try {
          this.field_e = param0;
          this.field_c = null;
          this.field_d = this.field_e.sentinel.secondaryPrevious;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "cf.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = 0;
        field_b = "Your request to join has been declined.";
    }
}
