/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ResourceLoadingProgress {
    private int field_f;
    private int field_b;
    private ResourceLoadingStep[] field_j;
    static PlatformTaskDispatcher field_d;
    static ResourceArchive field_g;
    float field_a;
    static ResourceArchive field_i;
    private int field_e;
    String field_h;
    private static long[] field_c;

    final static boolean canAttemptAutomaticReconnect(int param0) {
        if (param0 != -11) {
          return false;
        }
        if (ClientDisplaySupport.field_b < 10) {
          return false;
        }
        if (!LevelProjectile.field_G) {
          return !DiskCacheWorker.isGameSocketConnected(param0 + 75) ? true : false;
        }
        return false;
    }

    final boolean pollResourceLoading(int param0) {
        ResourceLoadingStep var2;
        int var3;
        ResourceLoadingStep var4;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 != -11255) {
          return true;
        }
        while (this.field_e < this.field_f) {
          var4 = this.field_j[this.field_e];
          var2 = var4;
          if (!var4.field_b.ensureIndexLoaded(0)) {
            this.updateDisplayedLoadProgress(var4, 0, (byte) 52);
            return false;
          }
          if (var4.field_l >= 0 &&
            !var4.field_b.tryLoadGroup(var4.field_l, 29691)) {
            this.updateDisplayedLoadProgress(var2, var4.field_b.getGroupLoadPercent(24, var4.field_l), (byte) 52);
            return false;
          }
          if (var4.field_h != null &&
            !var4.field_b.tryLoadGroupByName(255, var4.field_h)) {
            this.updateDisplayedLoadProgress(var2, var4.field_b.getGroupLoadPercentByName(10461, var4.field_h), (byte) 52);
            return false;
          }
          if (0 > var4.field_l &&
            var4.field_h == null &&
            null != var4.field_g &&
            !var4.field_b.tryLoadAllGroups((byte) 66)) {
            this.updateDisplayedLoadProgress(var2, var4.field_b.getArchiveLoadPercent((byte) 95), (byte) 52);
            return false;
          }
          this.field_e = this.field_e + 1;
        }
        return true;
    }

    private final void updateDisplayedLoadProgress(ResourceLoadingStep param0, int param1, byte param2) {
        float var4_float = 0.0f;
        RuntimeException var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_float = (float)(1 + this.field_e) + (float)param1 / 100.0f;
          if (0 == param1) {
            this.field_h = param0.field_e;
          } else {
            this.field_h = param0.field_g + " - " + param1 + "%";
          }
          this.field_a = var4_float * (float)this.field_b / (float)(1 + this.field_f);
          if (param2 == 52) {
            return;
          }
          field_i = (ResourceArchive) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("sb.C(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        if (param0 == 33) {
          field_g = null;
          field_i = null;
          field_c = null;
          return;
        }
        ResourceLoadingProgress.canAttemptAutomaticReconnect(-116);
        field_g = null;
        field_i = null;
        field_c = null;
    }

    private ResourceLoadingProgress() throws Throwable {
        throw new Error();
    }

    final static void shutDownDisplayAndSession(byte param0) {
        ClientDisplaySupport.exitFullscreen(6);
        if (DiskCacheWorker.field_g != null) {
          CheckboxPainter.detachCanvasInputListeners(param0 ^ -72, DiskCacheWorker.field_g);
          ClientInterfaceState.clearSharedKeyboardHandler(-19495);
          CachedArchiveSource.clearMouseInputHandler(-86);
          MouseWheelInput.closeArchiveAndCacheServices((byte) -120);
          if (param0 != 67) {
            field_d = (PlatformTaskDispatcher) null;
            if (DrPhlogistonSavesTheEarth.canUseAdaptiveCanvasResize(18137)) {
              WhirlpoolHasher.field_p.writeCipheredByte(1, param0 - 18459);
              OutgoingClientTraffic.flushOutgoingClientPackets(0, param0 + 14589);
            }
            ClientSocketSupport.closeClientSocket((byte) 126);
            return;
          }
          if (DrPhlogistonSavesTheEarth.canUseAdaptiveCanvasResize(18137)) {
            WhirlpoolHasher.field_p.writeCipheredByte(1, param0 - 18459);
            OutgoingClientTraffic.flushOutgoingClientPackets(0, param0 + 14589);
          }
          ClientSocketSupport.closeClientSocket((byte) 126);
          return;
        }
        ClientInterfaceState.clearSharedKeyboardHandler(-19495);
        CachedArchiveSource.clearMouseInputHandler(-86);
        MouseWheelInput.closeArchiveAndCacheServices((byte) -120);
        if (param0 == 67) {
          if (DrPhlogistonSavesTheEarth.canUseAdaptiveCanvasResize(18137)) {
            WhirlpoolHasher.field_p.writeCipheredByte(1, param0 - 18459);
            OutgoingClientTraffic.flushOutgoingClientPackets(0, param0 + 14589);
          }
          ClientSocketSupport.closeClientSocket((byte) 126);
          return;
        }
        field_d = (PlatformTaskDispatcher) null;
        if (DrPhlogistonSavesTheEarth.canUseAdaptiveCanvasResize(18137)) {
          WhirlpoolHasher.field_p.writeCipheredByte(1, param0 - 18459);
          OutgoingClientTraffic.flushOutgoingClientPackets(0, param0 + 14589);
        }
        ClientSocketSupport.closeClientSocket((byte) 126);
    }

    static {
        int var2 = 0;
        int var3 = 0;
        long var0;
        field_c = new long[256];
        for (var2 = 0; var2 < 256; var2++) {
          var0 = (long)var2;
          for (var3 = 0; var3 < 8; var3++) {
            if (1L == (1L & var0)) {
              var0 = var0 >>> 1 ^ -3932672073523589310L;
            } else {
              var0 = var0 >>> 1;
            }
          }
          field_c[var2] = var0;
        }
    }
}
