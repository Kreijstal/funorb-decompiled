/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TooltipStateSupport {
    static int field_b;
    static String field_a;

    final static void updateTooltipState(int param0, String param1) {
        int stackIn_17_0 = 0;
        RuntimeException stackIn_44_0 = null;
        StringBuilder stackIn_44_1 = null;
        String stackIn_45_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (PacketBuffer.field_e == -1 &&
            GrowableIntArray.field_f == -1) {
            PacketBuffer.field_e = PointerAndAppletSupport.field_a;
            GrowableIntArray.field_f = HighscoreAndAccountResponseSupport.field_a;
          }
          boolean decompiledFrameRemainder0 = true;
          ByteStorage.field_a = ByteStorage.field_a + 1;
          if (param1 != null) {
            decompiledFrameRemainder0 = !(param1.equals(ClientClockAndRandomSupport.field_b));
          } else {
            decompiledFrameRemainder0 = (null == ClientClockAndRandomSupport.field_b);
          }
          if (decompiledFrameRemainder0) {
            if (!ClientRasterAndVectorSupport.field_b) {
              if (AccountServiceResult.field_e <= ByteStorage.field_a) {
                stackIn_17_0 = (ByteStorage.field_a < AccountServiceResult.field_e + BufferedSocket.field_a) ? 1 : 0;
              } else {
                stackIn_17_0 = 0;
              }
            } else {
              stackIn_17_0 = 0;
            }
            var2_int = stackIn_17_0;
            if (param1 == null) {
              ByteStorage.field_a = 0;
            } else {
              if (ClientRasterAndVectorSupport.field_b) {
                ByteStorage.field_a = AccountServiceResult.field_e;
              } else {
                if (var2_int == 0) {
                  ByteStorage.field_a = 0;
                } else {
                  ByteStorage.field_a = AccountServiceResult.field_e;
                }
              }
            }
            if (param1 != null) {
              ClientRasterAndVectorSupport.field_b = false;
            } else {
              if (var2_int != 0) {
                ClientRasterAndVectorSupport.field_b = true;
              }
            }
            DropTargetWidgetContainer.field_G = PacketBuffer.field_e;
            ByteArrayPoolSupport.field_a = GrowableIntArray.field_f;
          }
          if (!ClientRasterAndVectorSupport.field_b &&
            AccountServiceResult.field_e > ByteStorage.field_a &&
            ViewportSizingController.field_d) {
            ByteStorage.field_a = 0;
            ByteArrayPoolSupport.field_a = GrowableIntArray.field_f;
            DropTargetWidgetContainer.field_G = PacketBuffer.field_e;
          }
          ClientClockAndRandomSupport.field_b = param1;
          if (param0 <= 8) {
            TooltipStateSupport.resetStaticState(false);
          }
          PacketBuffer.field_e = -1;
          if (ClientRasterAndVectorSupport.field_b &&
            SpriteState.field_l == ByteStorage.field_a) {
            ByteStorage.field_a = 0;
            ClientRasterAndVectorSupport.field_b = false;
          }
          GrowableIntArray.field_f = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_44_0 = var2;
          stackIn_44_1 = new StringBuilder().append("ef.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_45_2 = "null";
          } else {
            stackIn_45_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_44_0), ((StringBuilder) (Object) stackIn_44_1).append(stackIn_45_2).append(')').toString());
        }
    }

    public static void resetStaticState(boolean param0) {
        field_a = null;
        if (!param0) {
          field_b = -19;
        }
    }

    static {
        field_a = "Confirm Email:";
    }
}
