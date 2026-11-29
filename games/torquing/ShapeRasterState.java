/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ShapeRasterState {
    static int field_g;
    static int field_d;
    static QuickChatParameterKind field_f;
    static IndexedSprite[] field_c;
    static double[] field_h;
    static int[][] field_a;
    static long field_e;
    static String field_i;
    static AudioOutput field_b;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_h = null;
        field_a = (int[][]) null;
        field_i = null;
        if (param0 != 15) {
          return;
        }
        field_b = null;
        field_f = null;
    }

    final static void clearPointerHandlerReference(int param0) {
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        if (Cp1252ExtensionTable.field_b != null) {
          var1 = Cp1252ExtensionTable.field_b;
          synchronized (var1) {
            Cp1252ExtensionTable.field_b = null;
          }
        }
        if (param0 != 1) {
          ShapeRasterState.clearPointerHandlerReference(60);
        }
    }

    final static int findOverlayOptionAt(int param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_9_0 = 0;
        int stackIn_13_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var8 = Torquing.field_u;
        try {
          var3_int = 0;
          var4 = ClippedEllipseRasterizer.field_d;
          if (param0 != 16452) {
            field_g = 47;
          }
          while (var3_int < NormalMapTextureOperation.field_z.length) {
            var5 = ProgressMessageDialog.field_Z[var3_int];
            if (var5 >= 0) {
              var6 = MenuScreen.measureMenuText(true, -90, NormalMapTextureOperation.field_z[var3_int]);
              var4 = var4 + WidgetContainer.field_z;
              var7 = -(var6 >> 1) + CrossedWaveMaskTextureOperation.field_A;
              if (ArchiveContainerSupport.containsPointInRectangle((ModalDialogHost.field_D << 1) + TextLineMetrics.field_d, param2, param0 + 6821, param1, (AccountFlowState.field_b << 1) + var6, var7 - AccountFlowState.field_b, var4)) {
                stackIn_9_0 = var5;
                return stackIn_9_0;
              }
              var4 = var4 + (TextLineMetrics.field_d + (ModalDialogHost.field_D << 1) + WidgetContainer.field_z);
            } else {
              var4 = var4 + EmailValidationError.field_e;
            }
            var3_int++;
          }
          stackIn_13_0 = -1;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var3), "qd.D(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static Boolean takeAccountResponseFlag(int param0) {
        Boolean var1 = FootballSkinMesh.field_T;
        FootballSkinMesh.field_T = null;
        if (param0 >= -12) {
          field_g = 126;
        }
        return var1;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_h = new double[3];
        field_i = "Close";
        field_f = new QuickChatParameterKind(15, 0, 1, 0);
    }
}
