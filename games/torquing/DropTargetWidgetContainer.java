/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class DropTargetWidgetContainer extends SingleChildWidgetContainer {
    static Sprite field_D;
    static BufferedRandomAccessFile field_F;
    static boolean field_E;

    final static void flushOutgoingClientPackets(byte param0, int param1) {
        try {
          IOException iOException = null;
          Throwable decompiledCaughtException = null;
          if (null != CrossedWaveMaskTextureOperation.field_E && (param1 < 0 ||
            InheritedWidgetStyle.field_cb == Cp1252ExtensionTable.field_a)) {
            if (OutgoingPacketState.field_d.position == 0 &&
              ClientClock.correctedCurrentTimeMillis(-1) > 10000L + ScaledLine.field_k) {
              OutgoingPacketState.field_d.writeCipheredOpcode(-44, param1);
            }
            if (param0 > -48) {
              field_D = (Sprite) null;
            }
            if (OutgoingPacketState.field_d.position > 0) {
              try {
                CrossedWaveMaskTextureOperation.field_E.enqueueWrite(0, OutgoingPacketState.field_d.payload, (byte) 47, OutgoingPacketState.field_d.position);
                ScaledLine.field_k = ClientClock.correctedCurrentTimeMillis(-1);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
                TrackerModuleArchiveAccess.closeAccountSocket(true);
              }
              OutgoingPacketState.field_d.position = 0;
            }
            return;
          }
          OutgoingPacketState.field_d.position = 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static boolean isReflectionCheckReady(byte param0) {
        ReflectionCheckRequest var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        ReflectionCheckRequest var5 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Torquing.field_u;
        try {
          var5 = (ReflectionCheckRequest) (MouseInputHandler.field_e.beginBackward(0));
          var1 = var5;
          if (var1 == null) {
            return false;
          }
          var2 = 0;
          var3 = 60 / ((param0 + 84) / 40);
          while (var1.field_l > var2) {
            if (null != var5.field_u[var2] &&
              var5.field_u[var2].status == 0) {
              return false;
            }
            if (null != var5.field_n[var2] &&
              0 == var5.field_n[var2].status) {
              return false;
            }
            var2++;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var1_ref), "jd.M(" + param0 + ')');
        }
    }

    final static int getVisibleLevelHoverIndex(int param0) {
        if (param0 != 0) {
          return -110;
        }
        if (OutgoingPacketState.field_f) {
          return -1;
        }
        if (TranslucentSpriteLayer.field_h > IntrusiveNode.field_d) {
          return -1;
        }
        if (IntrusiveNode.field_d >= TranslucentSpriteLayer.field_h + LruNodeCache.field_e) {
          return -1;
        }
        return AccountNameAvailabilityValidator.field_l;
    }

    public static void resetStaticState(int param0) {
        field_D = null;
        if (param0 > -26) {
          field_E = false;
          field_F = null;
          return;
        }
        field_F = null;
    }

    private DropTargetWidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4, WidgetEventListener param5, UiWidget param6) {
        super(param0, param1, param2, param3, param4, param5);
        try {
          this.field_C = param6;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "jd.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    final static void resendPendingGameServiceRequests(boolean param0, int param1) {
        IntrusiveNode var2 = null;
        int var3 = 0;
        ChecksummedPayloadRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = Torquing.field_u;
        try {
          var4 = (ChecksummedPayloadRequest) (IntHashTable.field_f.beginBackward(0));
          if (!param0) {
            DropTargetWidgetContainer.isReflectionCheckReady((byte) -33);
          }
          while (var4 != null) {
            ArchiveContainerSupport.sendChecksummedPayload(var4, param1, 1);
            var4 = (ChecksummedPayloadRequest) (IntHashTable.field_f.nextBackward(-24059));
          }
          var2 = GameServiceRequestQueue.field_a.beginBackward(0);
          while (var2 != null) {
            TiledSpriteTextureOperation.writeEmptyGameServiceRequest(0, param1);
            var2 = GameServiceRequestQueue.field_a.nextBackward(-24059);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var2_ref), "jd.L(" + param0 + ',' + param1 + ')');
        }
    }

    final void pointerReleased(int param0, int param1, int param2, byte param3, UiWidget param4, int param5) {
        RuntimeException var7 = null;
        DraggableWidgetContainer var8 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          super.pointerReleased(param0, param1, param2, (byte) 124, param4, param5);
          var8 = AppletHostSupport.field_d;
          if (var8 != null &&
            this.containsPointer(param5, param2, param1, param0, 121)) {
            if (!(this.listener instanceof WidgetDropListener)) {
              if (var8.listener instanceof WidgetDropListener) {
                ((WidgetDropListener) (var8.listener)).widgetDropped(3139, var8, this);
                AppletHostSupport.field_d = null;
              }
            } else {
              ((WidgetDropListener) (this.listener)).widgetDropped(3139, var8, this);
              AppletHostSupport.field_d = null;
            }
          }
          if (param3 > 109) {
            return;
          }
          field_F = (BufferedRandomAccessFile) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_13_0 = var7;
          stackIn_13_1 = new StringBuilder().append("jd.N(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param5).append(')').toString());
        }
    }

    static {
        field_E = false;
    }
}
