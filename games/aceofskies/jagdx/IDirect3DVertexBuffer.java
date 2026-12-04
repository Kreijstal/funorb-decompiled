/*
 * Decompiled by CFR-JS 0.4.0.
 */
package jagdx;

public class IDirect3DVertexBuffer extends jaclib.peer.IUnknown {
    private final native boolean _Update(long param0, int param1, int param2, int param3);

    public final native int Lock(int param0, int param1, int param2, jagdx.GeometryBuffer param3);

    public final native int Unlock();

    protected final long getPeerAddress() {
        return super.getPeerAddress();
    }

    IDirect3DVertexBuffer(jaclib.peer.PeerReferenceTracker param0) {
        super(param0);
    }
}
