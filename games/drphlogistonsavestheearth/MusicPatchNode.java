/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchNode extends IntrusiveNode {
    static String field_p;
    int field_F;
    int field_A;
    int field_k;
    int field_t;
    int field_j;
    int field_u;
    int field_n;
    PcmSample field_C;
    int field_h;
    int field_x;
    static int field_B;
    static IndexedSprite field_w;
    MusicPatchEnvelope field_q;
    int field_z;
    int field_E;
    int field_m;
    int field_i;
    int field_l;
    PcmSampleStream field_D;
    MusicPatch field_o;
    int field_s;
    int field_v;
    static IndexedSprite[] field_y;
    int field_r;

    public static void clearStaticReferences(byte param0) {
        field_w = null;
        field_y = null;
        field_p = null;
        if (param0 != -8) {
          field_w = (IndexedSprite) null;
        }
    }

    final static IndexedSprite loadFirstIndexedSpriteById(int param0, int param1, ResourceArchive param2, int param3) {
        RuntimeException var4 = null;
        IndexedSprite stackIn_2_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -9671) {
            stackIn_2_0 = (IndexedSprite) null;
            return stackIn_2_0;
          }
          if (DisplayMode.decodeSpriteSheetFromArchive(param3, param2, param0, (byte) -98)) {
            return DualLinkNode.buildFirstDecodedIndexedSprite(7786);
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("cc.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(')').toString());
        }
    }

    final void releaseReferences(int param0) {
        this.field_D = null;
        this.field_q = null;
        this.field_o = null;
        int var2 = 107 % ((0 - param0) / 47);
        this.field_C = null;
    }

    MusicPatchNode() {
    }

    static {
    }
}
