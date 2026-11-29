/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountLoginSupport {
    static IndexedSprite[] field_c;
    static String[] field_d;
    static int[] field_b;
    static IndexedSprite[] field_a;
    static byte[][] field_f;
    static RgbSprite[] field_e;
    static RgbSprite field_g;

    public static void clearStaticReferences(int param0) {
        field_f = (byte[][]) null;
        field_a = null;
        field_c = null;
        if (param0 != 5) {
          String var2 = (String) null;
          AccountLoginSupport.showAccountLoginDialog((String) null, false, true, -94);
        }
        field_d = null;
        field_b = null;
        field_g = null;
        field_e = null;
    }

    final static void showAccountLoginDialog(String param0, boolean param1, boolean param2, int param3) {
        SoundCache.resetAccountDialogState((byte) -107);
        PcmResampler.field_c.closeAllDialogs(300);
        DraggableWidgetContainer.field_O = new LoginPanel(IntHashTable.field_c, (String) null, AppletSessionSupport.field_a, param1, param2);
        PcmOutputWorker.field_e = new StandardContentDialog(PcmResampler.field_c, DraggableWidgetContainer.field_O);
        if (param3 != 10) {
          return;
        }
        try {
          PcmResampler.field_c.showDialog((byte) -125, (UiWidget) (PcmOutputWorker.field_e));
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "eb.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void sendDeferredProgressAndQueueLoad(byte param0) {
        GameProgressUpdate var3 = null;
        int var2 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 != 20) {
          return;
        }
        try {
          var3 = (GameProgressUpdate) (AlphaWidgetContainer.field_M.beginForward(param0 ^ -11163));
          while (var3 != null) {
            RankingAndProgressState.queueAndSendProgressUpdate(5, var3, -11659);
            var3 = (GameProgressUpdate) (AlphaWidgetContainer.field_M.nextForward(0));
          }
          EmailValidationError.field_c = ParticleTrail.queueProgressLoadRequest(0, 5, 1, true);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "eb.B(" + param0 + ')');
        }
    }

    final static boolean readBooleanByte(PacketBuffer param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int stackIn_6_0 = 0;
        int stackIn_7_0 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = param0.readUnsignedByte(31760);
          if (param1 < 6) {
            return true;
          }
          stackIn_6_0 = (var2_int != 1) ? 0 : 1;
          var3 = stackIn_6_0;
          stackIn_7_0 = var3;
          return stackIn_7_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("eb.C(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final static DisplayMode[] enumerateDisplayModes(PlatformTaskDispatcher param0, boolean param1) {
        int var5 = 0;
        DisplayMode[] stackIn_3_0 = null;
        DisplayMode[] stackIn_7_0 = null;
        DisplayMode[] stackIn_14_0 = null;
        DisplayMode[] stackIn_19_0 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int[] var3 = null;
        DisplayMode[] var4 = null;
        DisplayMode var6 = null;
        int var7 = 0;
        PlatformTask var8 = null;
        int[] var9 = null;
        int[] var10 = null;
        var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (!param1) {
            stackIn_3_0 = (DisplayMode[]) null;
            return stackIn_3_0;
          }
          if (!param0.isFullscreenAvailable(-20)) {
            stackIn_7_0 = new DisplayMode[]{};
            return stackIn_7_0;
          }
          var8 = param0.requestDisplayModes((byte) -107);
          while (var8.status == 0) {
            CommonInterfaceResources.sleepMillis(10L, true);
          }
          if (var8.status == 2) {
            stackIn_14_0 = new DisplayMode[]{};
            return stackIn_14_0;
          }
          var10 = (int[]) (var8.result);
          var9 = var10;
          var3 = var9;
          var4 = new DisplayMode[var10.length >> 2];
          for (var5 = 0; var5 < var4.length; var5++) {
            var6 = new DisplayMode();
            var4[var5] = var6;
            var6.field_g = var3[var5 << 2];
            var6.field_h = var3[(var5 << 2) + 1];
            var6.field_b = var3[2 + (var5 << 2)];
            var6.field_c = var3[(var5 << 2) + 3];
          }
          stackIn_19_0 = var4;
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_22_0 = var2;
          stackIn_22_1 = new StringBuilder().append("eb.A(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_d = new String[]{"Connecting to update server", "Verbinde mit Aktualisierungsserver", "Connexion au serveur de mise à jour", "Conectando ao servidor de atualização", "Met updateserver verbinden", "Connecting to update server (untranslated)"};
        field_f = new byte[250][];
        field_e = new RgbSprite[9];
    }
}
