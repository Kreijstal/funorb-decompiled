/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MidiNoteMask extends IntrusiveNode {
    static Sprite field_p;
    static int field_j;
    static String field_k;
    static String field_n;
    static int[] field_m;
    static IntrusiveDeque field_h;
    static String field_l;
    static int field_i;
    byte[] field_o;

    public static void clearStaticReferences(byte param0) {
        field_n = null;
        field_m = null;
        field_p = null;
        field_k = null;
        field_h = null;
        field_l = null;
        if (param0 != 29) {
          field_h = (IntrusiveDeque) null;
        }
    }

    final static CoverageBitmapFont buildDecodedCoverageBitmapFont(boolean param0, byte[] param1) {
        CoverageBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        CoverageBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            MidiNoteMask.clearStaticReferences((byte) -62);
          }
          if (param1 == null) {
            return null;
          }
          var2 = new CoverageBitmapFont(param1, ConfirmedEmailAvailabilityValidator.field_s, DropTargetWidgetContainer.field_K, field_m, ArchiveRequest.field_p, ProxyAuthenticationRequiredException.field_a, ClientStartupAndLoginServices.field_b);
          SocketConnector.clearDecodedSpriteSheet((byte) 95);
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("sb.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    MidiNoteMask(byte[] param0) {
        try {
          this.field_o = param0;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "sb.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_k = "Research this topic";
        field_n = "ACT I, Reconstruction";
        field_l = "Members' Benefits";
    }
}
