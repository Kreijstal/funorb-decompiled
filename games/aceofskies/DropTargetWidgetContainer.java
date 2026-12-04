/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DropTargetWidgetContainer extends SingleChildWidgetContainer {
    static String[] field_v;
    static int field_u;

    public static void clearStaticReferences(byte param0) {
        int var1 = 81 / ((19 - param0) / 47);
        field_v = null;
    }

    private DropTargetWidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4, WidgetEventListener param5, UiWidget param6) {
        super(param0, param1, param2, param3, param4, param5);
        try {
          this.field_s = param6;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "sh.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    final void pointerReleased(int param0, int param1, int param2, int param3, UiWidget param4, byte param5) {
        String stackIn_11_2 = null;
        try {
          super.pointerReleased(param0, param1, param2, param3, param4, param5);
          DraggableWidgetContainer var8 = ActiveWidgetDragState.field_a;
          DraggableWidgetContainer var7 = var8;
          if (var8 != null) {
            if (!this.containsPointer(param2, param1, param5 ^ -122, param0, param3)) {
              return;
            }
            if (this.field_o instanceof WidgetDropListener) {
              ((WidgetDropListener) (this.field_o)).widgetDropped(var8, -16073, this);
              ActiveWidgetDragState.field_a = null;
              return;
            }
            if (var8.field_o instanceof WidgetDropListener) {
              ((WidgetDropListener) (var8.field_o)).widgetDropped(var8, -16073, this);
              ActiveWidgetDragState.field_a = null;
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var7_ref = decompiledCaughtException;
          RuntimeException stackIn_10_0 = var7_ref;
          StringBuilder stackIn_10_1 = new StringBuilder().append("sh.F(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param5).append(')').toString());
        }
    }

    final static ModelMeshGeometry decodePackedModelGeometry(CipherPacketBuffer param0, byte param1) {
        String stackIn_29_2 = null;
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var2_int = param0.readBits((byte) 81, 8);
          if (var2_int > 0) {
            throw new IllegalStateException("" + var2_int);
          }
          if (param1 != -14) {
            ModelMeshGeometry stackIn_5_0 = (ModelMeshGeometry) null;
            return stackIn_5_0;
          }
          boolean var3 = (GuestPlayConfirmationForm.readBitFlag(83, param0));
          boolean var4 = (GuestPlayConfirmationForm.readBitFlag(-64, param0));
          ModelMeshGeometry var5 = new ModelMeshGeometry();
          var5.field_r = (short)param0.readBits((byte) 87, 16);
          var5.field_z = OpenGlBuffer.readPackedShortArray(param0, var5.field_z, 0, 16);
          var5.field_P = OpenGlBuffer.readPackedShortArray(param0, var5.field_P, param1 + 14, 16);
          var5.field_F = OpenGlBuffer.readPackedShortArray(param0, var5.field_F, 0, 16);
          var5.field_K = (short)param0.readBits((byte) 119, 16);
          var5.field_I = OpenGlBuffer.readPackedShortArray(param0, var5.field_I, param1 + 14, 16);
          var5.field_t = OpenGlBuffer.readPackedShortArray(param0, var5.field_t, 0, 16);
          var5.field_m = OpenGlBuffer.readPackedShortArray(param0, var5.field_m, 0, 16);
          if (var3) {
            var5.field_q = (short)param0.readBits((byte) 83, 16);
            var5.field_H = OpenGlBuffer.readPackedShortArray(param0, var5.field_H, 0, 16);
            var5.field_L = OpenGlBuffer.readPackedShortArray(param0, var5.field_L, 0, 16);
            var5.field_n = OpenGlBuffer.readPackedShortArray(param0, var5.field_n, param1 ^ -14, 16);
            var5.field_B = OpenGlBuffer.readPackedShortArray(param0, var5.field_B, 0, 16);
            var5.field_g = OpenGlBuffer.readPackedShortArray(param0, var5.field_g, param1 + 14, 16);
            var5.field_D = OpenGlBuffer.readPackedShortArray(param0, var5.field_D, 0, 16);
          }
          if (var4) {
            param0.readBits((byte) 84, 16);
            var5.field_G = OpenGlBuffer.readPackedShortArray(param0, var5.field_G, param1 ^ -14, 16);
            var5.field_d = OpenGlBuffer.readPackedShortArray(param0, var5.field_d, 0, 16);
            var5.field_y = OpenGlBuffer.readPackedShortArray(param0, var5.field_y, 0, 16);
            var5.field_C = OpenGlBuffer.readPackedShortArray(param0, var5.field_C, param1 + 14, 16);
            var5.field_v = OpenGlBuffer.readPackedShortArray(param0, var5.field_v, 0, 16);
          }
          if (GuestPlayConfirmationForm.readBitFlag(122, param0)) {
            var5.field_u = OpenGlBuffer.readPackedShortArray(param0, var5.field_u, param1 + 14, 16);
          }
          if (GuestPlayConfirmationForm.readBitFlag(83, param0)) {
            var5.field_x = RendererTransform.readPackedByteArray(param0, var5.field_x, true, 16);
            int var6 = 0;
            for (int var7 = 0; var7 < var5.field_x.length; var7++) {
              if (var6 < (var5.field_x[var7] & 255)) {
                var6 = 255 & var5.field_x[var7];
              }
            }
            if (0 == var6) {
              var5.field_x = null;
            } else {
              var5.field_f = (byte)(var6 + 1);
            }
          }
          ModelMeshGeometry stackIn_25_0 = var5;
          return stackIn_25_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_28_0 = var2;
          StringBuilder stackIn_28_1 = new StringBuilder().append("sh.W(");
          if (param0 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_v = new String[]{null, "To store your progress, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and score, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue."};
        field_u = 640;
    }
}
