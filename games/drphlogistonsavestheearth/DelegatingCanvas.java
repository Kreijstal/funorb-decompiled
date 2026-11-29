/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class DelegatingCanvas extends java.awt.Canvas {
    static ResourceArchive field_b;
    private java.awt.Component delegateComponent;
    static RgbSprite field_c;

    final static int findMembershipButtonAtPoint(int param0, int param1, int param2) {
        if (DualLinkNode.field_r == null) {
          return -1;
        }
        if (param2 >= ProxySocketConnector.field_o &&
          param2 < ProxySocketConnector.field_o + DualLinkNode.field_r.field_y &&
          KeyboardListenerRemoval.field_c <= param0 &&
          DualLinkNode.field_r.field_w + KeyboardListenerRemoval.field_c > param0) {
          return 0;
        }
        if (param2 >= StatefulWidgetStyle.field_A &&
          param2 < StatefulWidgetStyle.field_A + DualLinkNode.field_r.field_y &&
          param0 >= AccountRegistrationPanel.field_N &&
          AccountRegistrationPanel.field_N + DualLinkNode.field_r.field_w > param0) {
          return 1;
        }
        if (param1 != -13412) {
          return 39;
        }
        return -1;
    }

    public final void paint(java.awt.Graphics param0) {
        try {
          this.delegateComponent.paint(param0);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ua.paint(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 != 50) {
          field_c = (RgbSprite) null;
          field_c = null;
          return;
        }
        field_c = null;
    }

    DelegatingCanvas(java.awt.Component param0) {
        try {
          this.delegateComponent = param0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ua.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void update(java.awt.Graphics param0) {
        try {
          this.delegateComponent.update(param0);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ua.update(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void initializeGameConnectionState(boolean param0, int param1, byte param2, int param3, int param4, PlatformTaskDispatcher param5, int param6, int param7, String param8, int param9, int param10, boolean param11, long param12, int param13) {
        try {
          RuntimeException stackIn_14_0 = null;
          StringBuilder stackIn_14_1 = null;
          String stackIn_15_2 = null;
          StringBuilder stackIn_17_1 = null;
          String stackIn_18_2 = null;
          Throwable decompiledCaughtException = null;
          int var15_int = 0;
          RuntimeException var15 = null;
          IOException var16 = null;
          try {
            LabeledWidgetContainer.field_N = new BitPacketBuffer(param7);
            WhirlpoolHasher.field_p = new BitPacketBuffer(param4);
            ValidationStatusWidget.field_W = param13;
            TextFieldValidator.field_o = param3;
            ArchiveRequest.field_v = param1;
            FullscreenNoticeType.field_c = param10;
            var15_int = 42 % ((param2 + 70) / 44);
            ModalDialog.field_N = param0;
            ViewportSizingController.field_d = param11;
            TrackedSoundEffect.field_n = param8;
            DiskCacheWorker.field_i = param12;
            MatchingFieldValidator.field_t = param9;
            DebouncedFieldValidator.field_e = param6;
            DraggableWidgetContainer.field_I = param5;
            if (null == DraggableWidgetContainer.field_I.field_m) {
              return;
            }
            try {
              TextLineMetrics.field_f = new BufferedRandomAccessFile(DraggableWidgetContainer.field_I.field_m, 64, 0);
              return;
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var16 = (IOException) (Object) decompiledCaughtException;
              throw new RuntimeException(var16.toString());
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var15 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_14_0 = var15;
            stackIn_14_1 = new StringBuilder().append("ua.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
            if (param5 == null) {
              stackIn_15_2 = "null";
            } else {
              stackIn_15_2 = "{...}";
            }
            stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param6).append(',').append(param7).append(',');
            if (param8 == null) {
              stackIn_18_2 = "null";
            } else {
              stackIn_18_2 = "{...}";
            }
            throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',').append(param12).append(',').append(param13).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
    }
}
