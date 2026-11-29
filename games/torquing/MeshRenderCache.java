/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshRenderCache extends DualLinkNode {
    int field_r;
    int[] field_v;
    int[][] field_s;
    byte[] field_u;
    int[] field_t;
    short[] field_q;

    MeshRenderCache(int param0) {
        this.field_u = new byte[param0];
        this.field_q = new short[param0];
    }

    MeshRenderCache() {
    }
}
