/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDequeIterator implements Iterator {
    static IntrusiveDeque field_f;
    private DualLinkNode field_a;
    static ProgressMessageDialog field_d;
    private SecondaryNodeDeque field_c;
    static String field_e;
    private DualLinkNode field_b;

    final static void handleQueuedServiceAcknowledgement(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        PendingServiceAcknowledgement var3_ref_he = null;
        QueuedPayloadRequest var4 = null;
        int var4_int = 0;
        Object var5 = null;
        int var6 = 0;
        BitPacketBuffer var8 = null;
        byte[] var12 = null;
        var6 = Transmogrify.field_A ? 1 : 0;
        try {
          var8 = WordLanguage.field_l;
          var2 = var8.readUnsignedByte((byte) 59);
          if (var2 != 0) {
            if (1 == var2) {
              var3 = var8.readInt((byte) -122);
              var4 = (QueuedPayloadRequest) (DisplayNameAndSessionState.field_b.beginForward((byte) -95));
              while (var4 != null) {
                if (var4.field_j != var3) {
                  var4 = (QueuedPayloadRequest) (DisplayNameAndSessionState.field_b.nextForward(true));
                  continue;
                }
                break;
              }
              if (var4 == null) {
                NamedSpriteLoader.closeGameConnection(param0 - 3);
                return;
              }
              var4.unlink(5);
            } else {
              ClientErrorReporter.reportClientError((Throwable) null, 13, "A1: " + ProgressMessageDialog.formatGamePacketDiagnostics(48));
              NamedSpriteLoader.closeGameConnection(1);
            }
          } else {
            var3_ref_he = (PendingServiceAcknowledgement) (NetworkArchiveRequest.field_A.beginForward((byte) -95));
            if (var3_ref_he == null) {
              NamedSpriteLoader.closeGameConnection(param0 ^ 5);
              return;
            }
            var4_int = var8.readUnsignedByte((byte) 85);
            if (0 != var4_int) {
              var12 = new byte[var4_int];
              var8.readBytes(var4_int, 2, var12, 0);
            } else {
              var5 = null;
            }
            var8.position = var8.position + 4;
            if (!var8.verifyCrc32(5432)) {
              NamedSpriteLoader.closeGameConnection(param0 - 3);
              return;
            }
            var3_ref_he.unlink(param0 ^ 1);
          }
          if (param0 == 4) {
            return;
          }
          field_e = (String) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1), "wg.B(" + param0 + ')');
        }
    }

    public final void remove() {
        if (this.field_a == null) {
          throw new IllegalStateException();
        }
        this.field_a.unlinkSecondary((byte) -81);
        this.field_a = null;
    }

    public final Object next() {
        Object var1 = this.field_b;
        if (var1 != this.field_c.sentinel) {
          this.field_b = ((DualLinkNode) (var1)).field_h;
        } else {
          this.field_b = null;
          var1 = null;
        }
        this.field_a = (DualLinkNode) (var1);
        return var1;
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_e = null;
        field_f = null;
        if (param0 != 20738) {
          field_d = (ProgressMessageDialog) null;
        }
    }

    SecondaryNodeDequeIterator(SecondaryNodeDeque param0) {
        this.field_a = null;
        try {
          this.field_c = param0;
          this.field_a = null;
          this.field_b = this.field_c.sentinel.field_h;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "wg.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final boolean hasNext() {
        return this.field_c.sentinel != this.field_b;
    }

    static {
        field_e = "Service unavailable";
        field_f = new IntrusiveDeque();
    }
}
