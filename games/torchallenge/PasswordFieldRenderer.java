/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordFieldRenderer extends TextFieldFrameRenderer {
    static QuickChatFieldType field_w;
    static boolean field_z;
    static long[] field_A;
    static String field_x;
    static int field_B;
    static BufferedCacheFile[] field_y;

    final String resolveDisplayText(UiComponent param0, int param1) {
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -6782) {
            PasswordFieldRenderer.leaveFullscreenAndRestoreCanvas((byte) -111);
          }
          stackIn_3_0 = SectorCacheStore.repeatCharacter((byte) 123, param0.field_v.length(), '*');
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("ij.Q(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    PasswordFieldRenderer(int param0) {
        this(RasterBuffer.field_g, param0);
    }

    private PasswordFieldRenderer(BitmapFont param0, int param1) {
        super(param0, param1);
    }

    final static void leaveFullscreenAndRestoreCanvas(byte param0) {
        if (AppletAndFullscreenState.field_d == null) {
          return;
        }
        BufferedCacheFile.detachCanvasInputListeners((byte) 116, AppletAndFullscreenState.field_d);
        if (param0 < -77) {
          AppletAndFullscreenState.field_d.exitFullscreen(ArchiveRequest.field_u, -69);
          AppletAndFullscreenState.field_d = null;
          if (ArchiveIndex.field_h != null) {
            ArchiveIndex.field_h.restoreWindowedSize(-1);
          }
          LabeledWidgetContainer.field_P.requestFocus();
          return;
        }
        field_w = (QuickChatFieldType) null;
        AppletAndFullscreenState.field_d.exitFullscreen(ArchiveRequest.field_u, -69);
        AppletAndFullscreenState.field_d = null;
        if (ArchiveIndex.field_h != null) {
          ArchiveIndex.field_h.restoreWindowedSize(-1);
        }
        LabeledWidgetContainer.field_P.requestFocus();
    }

    public static void clearStaticReferences(int param0) {
        if (param0 == 42) {
          field_y = null;
          field_x = null;
          field_w = null;
          field_A = null;
          return;
        }
        PasswordFieldRenderer.clearStaticReferences(50);
        field_y = null;
        field_x = null;
        field_w = null;
        field_A = null;
    }

    static {
        field_w = new QuickChatFieldType(0, 2, 2, 1);
        field_x = "Loading fonts";
        field_A = new long[32];
    }
}
