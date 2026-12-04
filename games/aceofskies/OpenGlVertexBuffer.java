/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlVertexBuffer extends OpenGlBuffer implements HardwareVertexBuffer {
    static SimpleDisplayAndRendererFeatureState field_p;
    private byte field_o;

    public final boolean unlockVertexBuffer(byte param0) {
        if (param0 != -60) {
          return false;
        }
        return super.finishBufferWrite(this.field_a.field_Fc, (byte) -115);
    }

    public final void releaseBuffer(int param0) {
        super.releaseBuffer(param0 + 0);
        if (param0 != 4665) {
          this.unlockVertexBuffer((byte) 95);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_p = null;
        if (param0 != -33) {
          field_p = (SimpleDisplayAndRendererFeatureState) null;
        }
    }

    public final jaclib.memory.Buffer lockVertexBuffer(boolean param0, byte param1) {
        if (param1 >= -58) {
          return (jaclib.memory.Buffer) null;
        }
        return super.mapBufferForWrite(this.field_a.field_Fc, param0, -10386);
    }

    final static boolean isBasicNameCharacter(char param0, byte param1) {
        if (Character.isISOControl(param0)) {
          return false;
        }
        if (OpenGlTextureMask.isAsciiAlphaNumeric((byte) -69, param0)) {
          return true;
        }
        if (param1 <= 110) {
          return false;
        }
        if (param0 == 45) {
          return true;
        }
        if (param0 == 160) {
          return true;
        }
        if (param0 == 32) {
          return true;
        }
        if (95 != param0) {
          return false;
        }
        return true;
    }

    OpenGlVertexBuffer(HardwareOpenGlRenderer param0, boolean param1) {
        super(param0, 34962, param1);
    }

    public final boolean allocateVertexBuffer(int param0, int param1, int param2) {
        if (param1 <= -112) {
          this.field_o = (byte)param0;
          super.ensureBufferCapacity(-12880, param2);
          return true;
        }
        this.field_o = (byte) 15;
        this.field_o = (byte)param0;
        super.ensureBufferCapacity(-12880, param2);
        return true;
    }

    final int getVertexStride(byte param0) {
        if (param0 < 17) {
          this.unlockVertexBuffer((byte) -104);
          return this.field_o;
        }
        return this.field_o;
    }

    final static void initializeAccountUiResources(boolean param0, ResourceArchive param1, ResourceArchive param2, boolean param3, ResourceArchive param4) {
        try {
          ModalDialog.field_x = OpenGlRidgedNoiseVolume.createEmailAvailabilityQuery("", 66);
          ModalDialog.field_x.completeEmailAvailabilityCheck(param0, false);
          CommonUiAssetLoader.loadCommonInterfaceAssets(4, param2, param4, param1);
          SoftwareScanlineMask.initializeLoginUi(-8129);
          OpenGlEffectTextureData.field_c = DiskCacheWorker.field_h;
          FullscreenUnavailableAndAccountState.field_k = DiskCacheWorker.field_h;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "cg.R(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_p = new SimpleDisplayAndRendererFeatureState();
    }
}
