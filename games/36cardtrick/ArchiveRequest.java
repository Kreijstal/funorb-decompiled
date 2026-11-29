/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveRequest extends DualLinkNode {
    static int[] field_m;
    boolean field_o;
    static RgbSprite field_k;
    volatile boolean field_n;
    boolean field_l;

    abstract byte[] getData(boolean param0);

    abstract int getProgressPercent(boolean param0);

    public static void clearStaticReferences(byte param0) {
        field_m = null;
        if (param0 < 12) {
          return;
        }
        field_k = null;
    }

    final static boolean containsNameOrReverseWithoutUnderscores(String param0, byte param1, String param2) {
        String var3 = null;
        boolean stackIn_8_0 = false;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          param0 = BoundedRandomAccessFile.replaceCharacter('_', 63, param0, "");
          if (param1 != -115) {
            return true;
          }
          var3 = SoundPlaybackNode.reverseString(98, param2);
          stackIn_8_0 = (-1 != param0.indexOf(param2)) || (-1 != param0.indexOf(var3));
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("la.F(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    ArchiveRequest() {
        this.field_n = true;
    }

    static {
        field_m = new int[8192];
    }
}
