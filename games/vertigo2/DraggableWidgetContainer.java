/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class DraggableWidgetContainer extends WidgetWrapper {
    private boolean field_M;
    private boolean field_N;
    private int field_H;
    private int field_J;
    static int field_I;
    private int field_K;
    static int field_G;
    private int field_L;

    final void layoutChild(byte param0) {
        super.layoutChild((byte) 119);
        this.field_C.setBounds(false, 0, 0, this.height, this.width);
        if (param0 > 93) {
          this.field_K = this.y;
          this.field_L = this.x;
          return;
        }
    }

    final static void playIndexedGameSample(int param0, int param1, int param2, int param3) {
        ContactListInput.playSoundEffectAtRate((byte) -88, LobbyThemeAndLeaderboardSupport.field_b[param2][param3], param1);
        if (param0 != 1) {
          DraggableWidgetContainer.sendPlayerReportPacket(105, 55, -99, true, (String) null, 34L);
        }
    }

    final boolean pointerPressed(int param0, int param1, int param2, UiWidget param3, int param4, byte param5, int param6) {
        int var8_int = 0;
        RuntimeException var8 = null;
        int stackIn_8_0 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var8_int = super.pointerPressed(param0, param1, param2, param3, param4, (byte) -120, param6) ? 1 : 0;
          if (param5 > -107) {
            this.field_H = -3;
          }
          if (var8_int != 0 &&
            this.field_M) {
            return true;
          }
          if (!this.containsPointer(0, param2, param1, param0, param6)) {
            stackIn_8_0 = var8_int;
            return stackIn_8_0 != 0;
          }
          this.field_A = param4;
          if (param4 != 1) {
            return true;
          }
          ArrayWidgetContainer.field_E = this;
          this.field_J = -param2 - this.y + param6;
          this.field_H = -param1 + (param0 - this.x);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_15_0 = var8;
          stackIn_15_1 = new StringBuilder().append("qg.JA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final StringBuilder appendDebugTree(Hashtable param0, int param1, byte param2, StringBuilder param3) {
        StringBuilder discarded$64 = null;
        StringBuilder discarded$65 = null;
        RuntimeException var5 = null;
        StringBuilder stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.beginDebugTreeEntry(param3, -1, param1, param0)) {
            this.appendDebugProperties(param0, param3, true, param1);
            this.appendChildDebugTree(1000, param0, param1, param3);
            discarded$64 = param3.append(" revert=").append(this.field_N);
            if (this.field_L != 2147483647 &&
              this.field_K != 2147483647) {
              discarded$65 = param3.append(" to ").append(this.field_L).append(',').append(this.field_K);
            }
          }
          if (param2 != -79) {
            this.field_J = -46;
          }
          stackIn_8_0 = (StringBuilder) (param3);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("qg.FA(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final void updatePointer(byte param0, int param1, int param2, UiWidget param3) {
        int stackIn_12_1 = 0;
        int stackIn_15_2 = 0;
        int stackIn_19_1 = 0;
        int stackIn_22_2 = 0;
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        try {
          if (param0 <= 6) {
            return;
          }
          if ((!(this.field_C instanceof InteractiveWidget) ||
            ((InteractiveWidget) (this.field_C)).field_F) &&
            this.field_A == 1) {
            var5_int = -this.field_H + (PacketBuffer.field_n - param1);
            var6 = -this.field_J + (MenuProjectionAndPointerState.field_d - param2);
            if (var5_int != this.x ||
              var6 != this.y) {
              this.x = var5_int;
              this.y = var6;
              if (this.field_v instanceof WidgetDragListener) {
                ((WidgetDragListener) (this.field_v)).widgetDragged(-17589, param1, this, param2);
              }
            }
          } else if (this.field_N) {
            if (this.field_L != this.x) {
              var5_int = this.field_L - this.x;
              stackIn_12_1 = this.x;
              if (Math.abs(var5_int) <= 2) {
                if (0 >= var5_int) {
                  stackIn_15_2 = -1;
                } else {
                  stackIn_15_2 = 1;
                }
              } else {
                stackIn_15_2 = var5_int >> 1;
              }
              this.x = stackIn_12_1 + stackIn_15_2;
            }
            if (this.y != this.field_K) {
              var5_int = -this.y + this.field_K;
              stackIn_19_1 = this.y;
              if (Math.abs(var5_int) <= 2) {
                if (var5_int > 0) {
                  stackIn_22_2 = 1;
                } else {
                  stackIn_22_2 = -1;
                }
              } else {
                stackIn_22_2 = var5_int >> 1;
              }
              this.y = stackIn_19_1 + stackIn_22_2;
            }
          }
          super.updatePointer((byte) 64, param1, param2, param3);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_32_0 = var5;
          stackIn_32_1 = new StringBuilder().append("qg.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(')').toString());
        }
    }

    final void pointerReleased(UiWidget param0, byte param1, int param2, int param3, int param4, int param5) {
        try {
          super.pointerReleased(param0, param1, param2, param3, param4, param5);
          this.field_A = 0;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "qg.HA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final static long getElapsedConnectionMillis(boolean param0) {
        if (param0) {
          return 5L;
        }
        return SpriteArchiveAndClientClock.correctedCurrentTimeMillis(57) - LobbyAndLoginResources.field_b;
    }

    final static void sendPlayerReportPacket(int param0, int param1, int param2, boolean param3, String param4, long param5) {
        int var7_int = 0;
        try {
          LobbyRoom.field_Wb.writeCipheredByte(param0, 127);
          LobbyRoom.field_Wb.position = LobbyRoom.field_Wb.position + 1;
          var7_int = LobbyRoom.field_Wb.position;
          if (param2 != 0) {
            DraggableWidgetContainer.playIndexedGameSample(-61, -1, -60, -41);
          }
          LobbyRoom.field_Wb.writeLong((byte) -119, param5);
          LobbyRoom.field_Wb.writeString((byte) 0, param4);
          LobbyRoom.field_Wb.writeByte(param1, -75);
          LobbyRoom.field_Wb.writeByte(param3 ? 1 : 0, 112);
          LobbyRoom.field_Wb.patchByteLength((byte) -125, LobbyRoom.field_Wb.position - var7_int);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "qg.EA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ')');
        }
    }

    private DraggableWidgetContainer(int param0, int param1, int param2, int param3, WidgetListener param4, WidgetEventListener param5, UiWidget param6, boolean param7, boolean param8) {
        super(param0, param1, param2, param3, param4, param5);
        this.field_K = 2147483647;
        this.field_L = 2147483647;
        try {
          this.field_N = param7 ? true : false;
          this.field_C = param6;
          this.field_M = param8 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "qg.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ',' + param8 + ')');
        }
    }

    static {
    }
}
