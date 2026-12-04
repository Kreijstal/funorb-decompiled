/*
 * Decompiled by CFR-JS 0.4.0.
 */
package jaclib.peer;

public class IUnknown extends jaclib.peer.Peer {
    protected IUnknown(jaclib.peer.PeerReferenceTracker param0) {
        this.reference = (jaclib.peer.PeerReference) ((Object) new jaclib.peer.IUnknownReference(this, param0));
    }

    public final long getComObjectAddress(int param0) {
        RuntimeException var2;
        if (param0 != 1618) {
          this.getComObjectAddress(-78);
        }
        return super.getPeerAddress();
    }

    public final native long AddRef();
}
