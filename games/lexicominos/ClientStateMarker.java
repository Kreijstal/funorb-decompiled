/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ClientStateMarker {
    final static String getCurrentAccountIdentifier(boolean param0) {
        if (param0) {
          ClientStateMarker.getCurrentAccountIdentifier(false);
        }
        if (AccountCreationState.field_c == DualLinkNode.field_i) {
          return LocalizedGameTextLoader.field_d;
        }
        if (MouseWheelInput.field_c == DualLinkNode.field_i) {
          return LoginCredentialsFactory.field_b;
        }
        if (!HuffmanCodec.field_c.hasValidationResult(12)) {
          return LoginCredentialsFactory.field_b;
        }
        return AwtRasterBuffer.field_d;
    }

    static int bitwiseXor(int param0, int param1) {
        return param0 ^ param1;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static boolean pollDirectSocketRequest(boolean param0, boolean param1) {
        long dupTemp$2 = 0L;
        if (!param1) {
          return true;
        }
        if (null == ModalDialog.field_H) {
          ModalDialog.field_H = ClientSocketTiming.field_a.requestDirectSocket(LogoMaterial.field_a, (byte) -58, AccountNameAvailabilityValidator.field_n);
        }
        if (0 == ModalDialog.field_H.status) {
          return false;
        }
        dupTemp$2 = ClientTimingSupport.correctedCurrentTimeMillis(0);
        PayloadRequestWriter.field_c = dupTemp$2;
        IntrusiveDequeCursor.field_e = dupTemp$2;
        if (ModalDialog.field_H.status != 1) {
        }
        AgeValidator.field_m = WeightedCacheEntry.field_r;
        ModalDialog.field_H = null;
        return true;
    }

    final static void prepareStartupLogoGlow(int param0) {
        int var3 = 0;
        int var4 = Lexicominos.field_L ? 1 : 0;
        RgbSprite var1 = new RgbSprite(540, 140);
        ClientRuntimeException.pushSpriteRasterTarget(var1, 6);
        MeshRasterState.syncViewportToRasterClip();
        SoftwareRasterizer.clearRaster();
        PendingIntArrayQuery.field_k = 0;
        StartupLogoRenderer.drawStartupLogoMeshes(0);
        RgbSprite var2 = var1.copy();
        for (var3 = 0; var3 < 15; var3++) {
          var2.drawSilhouette(-2, -2, 16777215);
          SoftwareRasterizer.blurRectangle(4, 4, 0, 0, 540, 140);
        }
        StartupLogoSprite.field_a.bindAsRenderTarget();
        var1.drawHalfSize(0, 0);
        if (param0 != 19681) {
          return;
        }
        try {
          ReflectionCheckRequest.popRasterState(-22949);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "dg.C(" + param0 + ')');
        }
    }

    final boolean isLiveConnectionPhase(int param0) {
        boolean stackIn_8_0 = false;
        if (param0 != -2) {
          return false;
        }
        stackIn_8_0 = (DualLinkHashTable.field_h == this) || (this == CachedArchiveSource.field_q) || (ConnectedGameState.field_b == this);
        return stackIn_8_0;
    }

    static {
    }
}
