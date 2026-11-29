/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientClockAndArchiveSupport {
    static int[] field_d;
    static boolean field_c;
    static PlatformTaskDispatcher field_b;
    static int[] field_e;
    static String field_a;

    final synchronized static long correctedCurrentTimeMillis(int param0) {
        if (param0 != 0) {
          field_b = (PlatformTaskDispatcher) null;
        }
        long var1 = System.currentTimeMillis();
        if (var1 < DiskArchiveRequest.field_y) {
          DraggableWidgetContainer.field_B = DraggableWidgetContainer.field_B + (DiskArchiveRequest.field_y - var1);
        }
        DiskArchiveRequest.field_y = var1;
        return var1 + DraggableWidgetContainer.field_B;
    }

    public static void resetStaticState(byte param0) {
        field_b = null;
        field_a = null;
        field_d = null;
        field_e = null;
        if (param0 >= -15) {
          field_c = false;
        }
    }

    final static void releaseMouseHandler(boolean param0) {
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        if (null != ClientConnectionState.field_e) {
          var1 = ClientConnectionState.field_e;
          synchronized (var1) {
            ClientConnectionState.field_e = null;
          }
        }
        if (param0) {
          field_d = (int[]) null;
        }
    }

    final static byte[] decompressArchiveContainer(int param0, byte[] param1) {
        byte[] stackIn_7_0 = null;
        byte[] stackIn_21_0 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        Throwable decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        byte[] var6_ref_byte__ = null;
        byte[] var7 = null;
        Object var8 = null;
        PacketBuffer var10 = null;
        byte[] var11 = null;
        byte[] var12 = null;
        byte[] var13 = null;
        byte[] var14 = null;
        try {
          var3 = -27 % ((param0 - 13) / 43);
          var10 = new PacketBuffer(param1);
          var4 = var10.readUnsignedByte((byte) 57);
          var5 = var10.readInt((byte) -126);
          if (var5 >= 0 && (FullscreenStatusDialog.field_R == 0 ||
            !(FullscreenStatusDialog.field_R < var5))) {
            if (var4 == 0) {
              var13 = new byte[var5];
              var11 = var13;
              var6_ref_byte__ = var11;
              var10.readBytes(var5, 2, var13, 0);
              stackIn_7_0 = var6_ref_byte__;
              return stackIn_7_0;
            }
            var6 = var10.readInt((byte) -116);
            if (var6 >= 0 && (FullscreenStatusDialog.field_R == 0 ||
              !(FullscreenStatusDialog.field_R < var6))) {
              var14 = new byte[var6];
              var12 = var14;
              var7 = var12;
              if (var4 == 1) {
                Bzip2Decompressor.decompress(var14, var6, param1, var5, 9);
              } else {
                var8 = AccountAndLoadingPrompts.field_d;
                synchronized (var8) {
                  AccountAndLoadingPrompts.field_d.decompress(var10, -115, var14);
                }
              }
              stackIn_21_0 = var7;
              return stackIn_21_0;
            }
            throw new RuntimeException();
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("lk.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    final static Sprite buildFirstDecodedBitmapSprite(boolean param0) {
        int var4_int = 0;
        int var5 = Transmogrify.field_A ? 1 : 0;
        int var1 = DialogTransitionState.field_b[0] * FullscreenAndSoundFactories.field_b[0];
        byte[] var2 = Bzip2State.field_K[0];
        int[] var3 = new int[var1];
        if (!param0) {
          return (Sprite) null;
        }
        for (var4_int = 0; var4_int < var1; var4_int++) {
          var3[var4_int] = EditableTextField.field_D[GameMenuScreen.bitwiseAnd(255, (int) var2[var4_int])];
        }
        Sprite var4 = new Sprite(NetworkArchiveRequest.field_y, FullscreenStatusDialog.field_U, BufferedSocket.field_j[0], Bzip2State.field_a[0], FullscreenAndSoundFactories.field_b[0], DialogTransitionState.field_b[0], var3);
        MidiNoteMask.clearSpriteDecodeBuffers(126);
        return var4;
    }

    static {
        field_c = false;
        field_e = new int[]{396, 396, 396, 396, 336, 336, 396};
        field_a = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled, or try a different resolution.";
    }
}
