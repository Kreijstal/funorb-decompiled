/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class NodeHashTableIterator implements Iterator {
    static String field_d;
    static String[] field_a;
    private int field_c;
    private IntrusiveNode field_f;
    private IterableNodeHashTable field_e;
    private IntrusiveNode field_b;

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          field_d = (String) null;
          field_a = null;
          field_d = null;
          return;
        }
        field_a = null;
        field_d = null;
    }

    final static void updateTooltipState(String param0, int param1) {
        int stackIn_16_0 = 0;
        RuntimeException stackIn_40_0 = null;
        StringBuilder stackIn_40_1 = null;
        String stackIn_41_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = Torquing.field_u;
        try {
          if (SpriteSheetLoader.field_a == -1 &&
            ConfirmedEmailAvailabilityValidator.field_n == -1) {
            ConfirmedEmailAvailabilityValidator.field_n = QuickChatParameterKind.field_e;
            SpriteSheetLoader.field_a = NoisePermutationEntry.field_t;
          }
          boolean decompiledFrameRemainder0 = true;
          AppletHostSupport.field_b = AppletHostSupport.field_b + 1;
          if (param0 != null) {
            decompiledFrameRemainder0 = !(param0.equals(SlopeMagnitudeTextureOperation.field_t));
          } else {
            decompiledFrameRemainder0 = (SlopeMagnitudeTextureOperation.field_t == null);
          }
          if (decompiledFrameRemainder0) {
            if (!DropTargetWidgetContainer.field_E) {
              if (AppletHostSupport.field_b >= MatchingFieldValidator.field_l) {
                stackIn_16_0 = (AppletHostSupport.field_b < TooltipPanel.field_g + MatchingFieldValidator.field_l) ? 1 : 0;
              } else {
                stackIn_16_0 = 0;
              }
            } else {
              stackIn_16_0 = 0;
            }
            var2_int = stackIn_16_0;
            if (param0 == null) {
              AppletHostSupport.field_b = 0;
            } else {
              if (DropTargetWidgetContainer.field_E) {
                AppletHostSupport.field_b = MatchingFieldValidator.field_l;
              } else {
                if (var2_int != 0) {
                  AppletHostSupport.field_b = MatchingFieldValidator.field_l;
                } else {
                  AppletHostSupport.field_b = 0;
                }
              }
            }
            FrameTimer.field_a = SpriteSheetLoader.field_a;
            ScaledRectangle.field_i = ConfirmedEmailAvailabilityValidator.field_n;
            if (param0 == null) {
              if (var2_int != 0) {
                DropTargetWidgetContainer.field_E = true;
              }
            } else {
              DropTargetWidgetContainer.field_E = false;
            }
          }
          SlopeMagnitudeTextureOperation.field_t = param0;
          if (!DropTargetWidgetContainer.field_E &&
            MatchingFieldValidator.field_l > AppletHostSupport.field_b &&
            LoginMethod.field_a) {
            ScaledRectangle.field_i = ConfirmedEmailAvailabilityValidator.field_n;
            AppletHostSupport.field_b = 0;
            FrameTimer.field_a = SpriteSheetLoader.field_a;
          }
          if (DropTargetWidgetContainer.field_E &&
            PacketBuffer.field_m == AppletHostSupport.field_b) {
            DropTargetWidgetContainer.field_E = false;
            AppletHostSupport.field_b = 0;
          }
          SpriteSheetLoader.field_a = param1;
          ConfirmedEmailAvailabilityValidator.field_n = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_40_0 = var2;
          stackIn_40_1 = new StringBuilder().append("dh.C(");
          if (param0 == null) {
            stackIn_41_2 = "null";
          } else {
            stackIn_41_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_40_0), ((StringBuilder) (Object) stackIn_40_1).append(stackIn_41_2).append(',').append(param1).append(')').toString());
        }
    }

    public final Object next() {
        int fieldTemp$0 = 0;
        IntrusiveNode var1;
        int var2;
        var2 = Torquing.field_u;
        if (this.field_b != this.field_e.field_a[-1 + this.field_c]) {
          var1 = this.field_b;
          this.field_b = var1.previous;
          this.field_f = var1;
          return var1;
        }
        do {
          if (this.field_c >= this.field_e.field_e) {
            return null;
          }
          fieldTemp$0 = this.field_c;
          this.field_c = this.field_c + 1;
          var1 = this.field_e.field_a[fieldTemp$0].previous;
        } while (this.field_e.field_a[-1 + this.field_c] == var1);
        this.field_b = var1.previous;
        this.field_f = var1;
        return var1;
    }

    public final boolean hasNext() {
        int fieldTemp$0 = 0;
        int var2;
        var2 = Torquing.field_u;
        if (this.field_e.field_a[-1 + this.field_c] != this.field_b) {
          return true;
        }
        while (true) {
          if (this.field_c >= this.field_e.field_e) {
            return false;
          }
          fieldTemp$0 = this.field_c;
          this.field_c = this.field_c + 1;
          if (this.field_e.field_a[fieldTemp$0].previous == this.field_e.field_a[this.field_c - 1]) {
            this.field_b = this.field_e.field_a[-1 + this.field_c];
            continue;
          }
          break;
        }
        this.field_b = this.field_e.field_a[this.field_c - 1].previous;
        return true;
    }

    public final void remove() {
        if (this.field_f == null) {
          throw new IllegalStateException();
        }
        this.field_f.unlink(0);
        this.field_f = null;
    }

    private final void reset(int param0) {
        this.field_b = this.field_e.field_a[param0].previous;
        this.field_c = 1;
        this.field_f = null;
    }

    NodeHashTableIterator(IterableNodeHashTable param0) {
        this.field_f = null;
        try {
          this.field_e = param0;
          this.reset(0);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "dh.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = "OK";
    }
}
