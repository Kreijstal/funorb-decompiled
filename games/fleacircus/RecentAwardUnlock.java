/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RecentAwardUnlock extends IntrusiveNode {
    static int field_i;
    int field_q;
    static QuickChatParameterType field_l;
    static String[][] field_k;
    static int[] field_o;
    static String field_j;
    static int field_r;
    static String field_n;
    static String field_m;
    static int field_p;

    final static void initializeStartupLogoAssets(int param0, PcmStreamMixer param1, ResourceArchive param2, int param3) {
        SecondaryNodeDeque.field_c = DialogMessagePane.getTargetFrameRate((byte) 73) * param3 / 1000;
        IntHashTable.preloadStartupLogoAudio((byte) 101, param2);
        if (param0 != -1) {
          return;
        }
        try {
          IntrusiveDeque.loadStartupLogoMeshesAndMaterials((byte) 125, param2);
          LoginProtocolState.loadStartupFinalFrameSlices(param2, (byte) -111);
          TutorialHintText.initializeLogoShadingTable(param0 ^ -31208);
          OutlinedTextPainter.renderStartupLogoGlow((byte) -65);
          BeveledMenuButton.field_z = -SecondaryNodeDeque.field_c + 0;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "kb.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static byte[] whirlpoolDigest(byte[] param0, int param1, byte param2, int param3) {
        int var5_int = 0;
        byte[] var4 = null;
        int var7 = 0;
        java.awt.Component var8 = null;
        byte[] var9 = null;
        byte[] stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4_ref = null;
        WhirlpoolHasher var5 = null;
        byte[] var6 = null;
        byte[] var10 = null;
        byte[] var11 = null;
        var7 = fleas.field_A ? 1 : 0;
        try {
          if (param2 <= 84) {
            var8 = (java.awt.Component) null;
            RecentAwardUnlock.createComponentRasterBuffer((java.awt.Component) null, -7, -95, 67);
          }
          if (param3 > 0) {
            var9 = new byte[param1];
            var4 = var9;
            for (var5_int = 0; param1 > var5_int; var5_int++) {
              var9[var5_int] = param0[param3 + var5_int];
            }
          } else {
            var4 = param0;
          }
          var5 = new WhirlpoolHasher();
          var5.reset(-124);
          var5.updateBits((byte) -127, (long)(param1 * 8), var4);
          var11 = new byte[64];
          var10 = var11;
          var6 = var10;
          var5.finishDigest(var11, 0, (byte) -85);
          stackIn_9_0 = var6;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_12_0 = var4_ref;
          stackIn_12_1 = new StringBuilder().append("kb.B(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    RecentAwardUnlock(int param0) {
        this.field_q = param0;
    }

    public static void clearStaticReferences(boolean param0) {
        field_j = null;
        if (!param0) {
          field_o = null;
          field_m = null;
          field_l = null;
          field_n = null;
          field_k = (String[][]) null;
          return;
        }
        RecentAwardUnlock.clearStaticReferences(true);
        field_o = null;
        field_m = null;
        field_l = null;
        field_n = null;
        field_k = (String[][]) null;
    }

    final static void drawDialogLayers(int param0, boolean param1) {
        AccountDialogState.field_a.drawAllLayers(param0 ^ 0, param0, 0);
    }

    final static AwtRasterBuffer createComponentRasterBuffer(java.awt.Component param0, int param1, int param2, int param3) {
        try {
          Class var4 = null;
          Throwable var4_ref = null;
          RuntimeException var4_ref2 = null;
          AwtRasterBuffer var5 = null;
          ImageProducerRasterBuffer var5_ref = null;
          java.awt.Component var6 = null;
          AwtRasterBuffer stackIn_3_0 = null;
          ImageProducerRasterBuffer stackIn_5_0 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              if (param3 != 1024) {
                var6 = (java.awt.Component) null;
                RecentAwardUnlock.createComponentRasterBuffer((java.awt.Component) null, 73, 77, -125);
              }
              var4 = Class.forName("BufferedImageRasterBuffer");
              var5 = (AwtRasterBuffer) (var4.newInstance());
              var5.initialize(param0, param1, param2, -100);
              stackIn_3_0 = var5;
              return stackIn_3_0;
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4_ref = decompiledCaughtException;
              var5_ref = new ImageProducerRasterBuffer();
              ((AwtRasterBuffer) ((Object) var5_ref)).initialize(param0, param1, param2, -104);
              stackIn_5_0 = var5_ref;
              return (AwtRasterBuffer) ((Object) stackIn_5_0);
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var4_ref2;
            stackIn_8_1 = new StringBuilder().append("kb.D(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_i = 0;
        field_l = new QuickChatParameterType(12, 0, 1, 0);
        field_r = -1;
        field_m = "Connection restored.";
        field_n = "If you get stuck and can't solve a puzzle, don't give up. Every level IS possible! Often a seemingly pointless tile will help you win if you think what it might be there for. Some levels can be beaten in several different ways. Sometimes an approach will almost but not quite work, and a fresh approach might be the best way to proceed!";
        field_o = new int[8192];
        field_p = 20;
        field_j = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    }
}
