/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HardwareReflectionCubeMapEffect extends RenderEffect {
    static boolean field_h;
    private boolean field_g;
    static String field_f;

    final void bindEffectTexture(int param0, int param1, HardwareTexture param2) {
        this.field_b.setActiveTextureBinding(param2, -9135);
        if (param1 < 66) {
          return;
        }
        try {
          this.field_b.setTextureCombineMode(param0, false);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ta.I(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    HardwareReflectionCubeMapEffect(HardwareRenderer param0) {
        super(param0);
        this.field_g = false;
    }

    final void enableEffect(boolean param0, byte param1) {
        if (param1 <= 2) {
          return;
        }
        HardwareCubeTexture var3 = this.field_b.getEnvironmentCubeTexture(29190);
        if (var3 == null) {
          this.field_b.setTextureAlphaSource(SoftwareDepthBuffer.field_b, 0, 0);
          return;
        }
        if (!param0) {
          this.field_b.setTextureAlphaSource(SoftwareDepthBuffer.field_b, 0, 0);
          return;
        }
        this.field_b.setActiveTextureStage(1, (byte) 47);
        this.field_b.setActiveTextureBinding(var3, -9135);
        this.field_b.setTextureCoordinateGeneration(ResourceArchive.field_g, false);
        this.field_b.setActiveTextureStage(1, (byte) 120);
        this.field_b.setActiveTextureCombineOperations(VertexDataBuffer.field_l, true, Bzip2State.field_C);
        this.field_b.setTextureColorArgument(true, 2, true, ArchiveNetworkClient.field_i, false);
        this.field_b.setTextureAlphaSource(SoftwareDepthBuffer.field_b, 0, 0);
        AffineTransform3D var4 = this.field_b.getTextureTransformForActiveStage(12343);
        var4.copyLinearComponents(this.field_b.getHardwareTextureTransform(false), (byte) -121);
        this.field_b.setActiveTextureTransformMode(GameAudioAndLoadingImageState.field_a, (byte) 117);
        this.field_b.setActiveTextureStage(0, (byte) 64);
        this.field_g = true;
    }

    final static boolean hasMaterialFlag2048(int param0, int param1, byte param2) {
        if (param2 >= 21) {
          return (2048 & param0) != 0 ? true : false;
        }
        HardwareReflectionCubeMapEffect.hasMaterialFlag2048(88, -119, (byte) -114);
        return (2048 & param0) != 0 ? true : false;
    }

    final boolean isEffectSupported(int param0) {
        if (param0 != 3) {
          field_h = true;
          return true;
        }
        return true;
    }

    final void updateEffectParameters(int param0, int param1, int param2) {
        if (param0 != 1786747298) {
          this.enableEffect(true, (byte) -20);
        }
    }

    final void refreshEffectState(boolean param0, boolean param1) {
        this.field_b.setActiveTextureCombineOperations(ModulateTextureOperationState.field_a, !param0 ? true : false, Bzip2State.field_C);
        if (!param0) {
          return;
        }
        HardwareTexture var4 = (HardwareTexture) null;
        this.bindEffectTexture(-60, 36, (HardwareTexture) null);
    }

    final void disableEffect(boolean param0) {
        if (!this.field_g) {
          this.field_b.setTextureAlphaSource(CipherPacketBuffer.field_p, 0, 0);
        } else {
          this.field_b.setActiveTextureStage(1, (byte) 78);
          this.field_b.setTextureCoordinateGeneration(AccountDialogInputState.field_b, false);
          this.field_b.setActiveTextureCombineOperations(ModulateTextureOperationState.field_a, true, ModulateTextureOperationState.field_a);
          this.field_b.setTextureColorSource((byte) 124, 2, GameKeyHandler.field_a);
          this.field_b.setTextureAlphaSource(CipherPacketBuffer.field_p, 0, 0);
          this.field_b.resetActiveTextureTransform(-21041);
          this.field_b.setActiveTextureBinding((HardwareTexture) null, -9135);
          this.field_b.setActiveTextureStage(0, (byte) 83);
          this.field_g = false;
        }
        this.field_b.setActiveTextureCombineOperations(ModulateTextureOperationState.field_a, param0, ModulateTextureOperationState.field_a);
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          HardwareReflectionCubeMapEffect.clearStaticReferences(false);
          field_f = null;
          return;
        }
        field_f = null;
    }

    static {
        field_h = true;
        field_f = "You need to choose a name before you can log in. This is the name that will be displayed to other players.";
    }
}
