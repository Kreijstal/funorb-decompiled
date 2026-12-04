/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class FrameTimer {
    static int field_b;
    static long field_a;
    static java.awt.Image field_c;

    abstract void resetTiming(int param0);

    abstract long getDelayMillis(int param0);

    final static void setClientNoticeRowColors(byte param0, int param1, int param2, int param3) {
        if (param0 < -46) {
          CanvasInputAndViewportState.field_b = param2;
          DiskCacheWorker.field_c = param1;
          BitmapFontAndDateSupport.field_d = param3;
          return;
        }
        field_c = (java.awt.Image) null;
        CanvasInputAndViewportState.field_b = param2;
        DiskCacheWorker.field_c = param1;
        BitmapFontAndDateSupport.field_d = param3;
    }

    abstract int advanceTicks(boolean param0, long param1);

    final static void recordPendingQuickChatSelection(int param0, int param1, int param2, long param3, String param4) {
        ModalDialog.field_E = param0;
        FullscreenFocusCanvas.field_b = param4;
        if (param1 != -3) {
          return;
        }
        try {
          ArchiveIndex.field_m = true;
          CanvasInputAndMusicPatchSupport.field_c = param2;
          BirthDateValidationStatus.field_a = param3;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ug.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final static DomainValidationStatus validateEmailDomain(String param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String[] var3 = null;
        String[] var4 = null;
        int var5 = 0;
        String var6 = null;
        DomainValidationStatus var7 = null;
        int var8 = 0;
        DomainValidationStatus stackIn_4_0 = null;
        DomainValidationStatus stackIn_7_0 = null;
        DomainValidationStatus stackIn_10_0 = null;
        DomainValidationStatus stackIn_17_0 = null;
        DomainValidationStatus stackIn_20_0 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = Vertigo2.field_L ? 1 : 0;
        try {
          var2_int = param0.length();
          if (var2_int == 0) {
            stackIn_4_0 = ArchiveProvider.field_a;
            return stackIn_4_0;
          }
          if (var2_int > 255) {
            stackIn_7_0 = GameKeyHandler.field_a;
            return stackIn_7_0;
          }
          var3 = PcmOutputWorker.splitStringOnCharacter((byte) -9, '.', param0);
          if (var3.length < 2) {
            stackIn_10_0 = ArchiveProvider.field_a;
            return stackIn_10_0;
          }
          var4 = var3;
          if (param1 >= -45) {
            field_a = 17L;
          }
          var5 = 0;
          while (true) {
            if (var4.length <= var5) {
              stackIn_20_0 = UiPanel.rejectNumericEmailDomainSuffix(var3[var3.length - 1], 0);
              return stackIn_20_0;
            }
            var6 = var4[var5];
            var7 = MusicPatchNode.validateDomainLabel(var6, true);
            if (var7 == null) {
              var5++;
              continue;
            }
            break;
          }
          stackIn_17_0 = var7;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_23_0 = var2;
          stackIn_23_1 = new StringBuilder().append("ug.B(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(')').toString());
        }
    }

    final static Archive openClientResourceArchive(int param0, boolean param1, boolean param2, boolean param3, int param4) {
        if (!param3) {
          return ThreeSliceButtonStyle.createCachedResourceArchive(false, 124, param4, param0, param1, param2);
        }
        String var6 = (String) null;
        FrameTimer.recordPendingQuickChatSelection(66, -15, -123, 95L, (String) null);
        return ThreeSliceButtonStyle.createCachedResourceArchive(false, 124, param4, param0, param1, param2);
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 != 0) {
          FrameTimer.clearStaticReferences(-10);
        }
    }

    final static BezierTexturePrimitive decodeBezierTexturePrimitive(PacketBuffer param0, int param1) {
        RuntimeException var2 = null;
        String var3 = null;
        BezierTexturePrimitive stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 46) {
            var3 = (String) null;
            FrameTimer.validateEmailDomain((String) null, (byte) -93);
          }
          stackIn_3_0 = new BezierTexturePrimitive(param0.readSignedShort(2), param0.readSignedShort(2), param0.readSignedShort(param1 - 44), param0.readSignedShort(2), param0.readSignedShort(2), param0.readSignedShort(2), param0.readSignedShort(2), param0.readSignedShort(param1 ^ 44), param0.readUnsignedMedium(0), param0.readUnsignedByte(param1 - 57));
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ug.D(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final int waitAndCountTicks(long param0, boolean param1) {
        long var4 = this.getDelayMillis(104);
        if (!param1) {
          this.resetTiming(-10);
          if (0L < var4) {
            ArrayWidgetContainer.sleepMillis(param1, var4);
            return this.advanceTicks(true, param0);
          }
          return this.advanceTicks(true, param0);
        }
        if (0L >= var4) {
          return this.advanceTicks(true, param0);
        }
        ArrayWidgetContainer.sleepMillis(param1, var4);
        return this.advanceTicks(true, param0);
    }

    static {
    }
}
