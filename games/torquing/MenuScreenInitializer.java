/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuScreenInitializer {
    final static void initializeMenuScreens(Torquing param0, int param1) {
        if (param1 != 9072) {
          return;
        }
        try {
          ThemedButtonRenderer.field_q[6] = new int[]{1};
          CheckboxWidget.field_C[6] = 404;
          MenuScreenState.field_f[6] = new MenuScreen(param0, 6);
          ThemedButtonRenderer.field_q[9] = new int[]{18, 19, 17, 12};
          IntroAndMenuResources.field_c[9] = 40;
          ArchiveClientState.field_a[9][0] = (MenuLayer) ((Object) new FramedPanelLayer(27, 52, 574, 402));
          MenuScreenState.field_f[9] = new MenuScreen(param0, 9);
          ThemedButtonRenderer.field_q[3] = new int[]{8, 9, 20};
          MenuScreenState.field_f[3] = new MenuScreen(param0, 3);
          ThemedButtonRenderer.field_q[2] = new int[]{20, 12};
          MenuScreenState.field_f[2] = new MenuScreen(param0, 2);
          if (StripePatternTextureOperation.field_w > 0) {
            ThemedButtonRenderer.field_q[1] = new int[]{4, 2, 13, 10, 6, 11, 5};
            MenuScreenState.field_f[1] = new MenuScreen(param0, 1);
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "c.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static String formatArchiveGroupLoadingProgress(int param0, String param1, String param2, String param3, ResourceArchive param4) {
        RuntimeException var5 = null;
        String stackIn_2_0 = null;
        String stackIn_6_0 = null;
        String stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 17) {
            stackIn_2_0 = (String) null;
            return stackIn_2_0;
          }
          if (!param4.ensureIndexLoaded(-12749)) {
            stackIn_6_0 = (String) (param1);
            return stackIn_6_0;
          }
          stackIn_8_0 = param3 + " - " + param4.getGroupLoadPercentByName((byte) 71, param2) + "%";
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("c.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param3 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',');
          if (param4 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final static int getStartupLogoDelayMillis(int param0) {
        if (param0 != 24852) {
          Torquing var2 = (Torquing) null;
          MenuScreenInitializer.initializeMenuScreens((Torquing) null, -37);
          return MeshDataBase.field_b;
        }
        return MeshDataBase.field_b;
    }

    final static ScaledRectangle readScaledRectangle(int param0, PacketBuffer param1) {
        RuntimeException var2 = null;
        ResourceArchive var3 = null;
        ScaledRectangle stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 11) {
            var3 = (ResourceArchive) null;
            MenuScreenInitializer.formatArchiveGroupLoadingProgress(18, (String) null, (String) null, (String) null, (ResourceArchive) null);
          }
          stackIn_3_0 = new ScaledRectangle(param1.readShort(65536), param1.readShort(65536), param1.readShort(param0 ^ 65547), param1.readShort(65536), param1.readUnsignedMedium((byte) 62), param1.readUnsignedMedium((byte) 62), param1.readUnsignedByte((byte) -101));
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("c.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
    }
}
