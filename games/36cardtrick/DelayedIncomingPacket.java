/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class DelayedIncomingPacket extends IntrusiveNode {
    long field_g;
    int field_h;
    byte[] field_i;
    static String field_j;

    final static int pollArchiveConnectionHandshake(int param0) {
        try {
          int stackIn_14_0 = 0;
          int stackIn_24_0 = 0;
          int stackIn_29_0 = 0;
          int stackIn_33_0 = 0;
          Throwable decompiledCaughtException = null;
          int var1_int = 0;
          IOException var1 = null;
          PacketBuffer var2 = null;
          if (RichTextWidget.field_H.field_b >= 4) {
            if (RichTextWidget.field_H.field_l == -1) {
              return 3;
            }
            if (-2 == RichTextWidget.field_H.field_l) {
              return 4;
            }
            return 1;
          }
          try {
            if (IterableNodeHashTable.field_c == 0) {
              ArchiveIndex.field_a = AppletSettings.field_b.requestDirectSocket(IncomingPacketState.field_c, (byte) -122, LoginPanel.field_O);
              IterableNodeHashTable.field_c = IterableNodeHashTable.field_c + 1;
            }
            if (param0 <= 58) {
              DelayedIncomingPacket.clearStaticReferences((byte) 115);
            }
            if (IterableNodeHashTable.field_c == 1) {
              if (ArchiveIndex.field_a.status == 2) {
                stackIn_14_0 = ClientExceptionFactory.recordArchiveConnectionFailure(2, -1);
                return stackIn_14_0;
              }
              if (1 == ArchiveIndex.field_a.status) {
                IterableNodeHashTable.field_c = IterableNodeHashTable.field_c + 1;
              }
            }
            if (2 == IterableNodeHashTable.field_c) {
              StrongCacheEntry.field_r = new BufferedSocket((java.net.Socket) (ArchiveIndex.field_a.result), AppletSettings.field_b);
              var2 = new PacketBuffer(13);
              AccountScreenAndDateResources.writeClientHandshakePreamble(var2, false, ClientProtocolPhase.field_c, RasterStateSnapshot.field_l, PendingAchievementDataRequest.field_h);
              var2.writeByte(-9469, 15);
              var2.writeInt(-246, UsernameLoginAndArchiveState.field_d);
              StrongCacheEntry.field_r.queueWrite(0, (byte) -89, 13, var2.payload);
              IterableNodeHashTable.field_c = IterableNodeHashTable.field_c + 1;
              StartupMusicState.field_b = ClientClockAndStartupResources.correctedCurrentTimeMillis(70) + 30000L;
            }
            if (IterableNodeHashTable.field_c == 3) {
              if (StrongCacheEntry.field_r.availableBytes(-108) <= 0) {
                if (ClientClockAndStartupResources.correctedCurrentTimeMillis(120) > StartupMusicState.field_b) {
                  stackIn_29_0 = ClientExceptionFactory.recordArchiveConnectionFailure(2, -2);
                  return stackIn_29_0;
                }
              } else {
                var1_int = StrongCacheEntry.field_r.readSingleByte(0);
                if (var1_int != 0) {
                  stackIn_24_0 = ClientExceptionFactory.recordArchiveConnectionFailure(2, var1_int);
                  return stackIn_24_0;
                }
                IterableNodeHashTable.field_c = IterableNodeHashTable.field_c + 1;
              }
            }
            if (4 != IterableNodeHashTable.field_c) {
              return -1;
            }
            RichTextWidget.field_H.attachSocket(StrongCacheEntry.field_r, ClientFocusAndValidationState.field_d, false);
            ArchiveIndex.field_a = null;
            StrongCacheEntry.field_r = null;
            IterableNodeHashTable.field_c = 0;
            stackIn_33_0 = 0;
            return stackIn_33_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (IOException) (Object) decompiledCaughtException;
            return ClientExceptionFactory.recordArchiveConnectionFailure(2, -3);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void clearGlobalMouseInputHandler(int param0) {
        Object var1 = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (null != DropTargetWidgetContainer.field_B) {
          var1 = DropTargetWidgetContainer.field_B;
          synchronized (var1) {
            DropTargetWidgetContainer.field_B = null;
          }
        }
        if (param0 != 0) {
          field_j = (String) null;
        }
    }

    final static CoverageBitmapFont loadFontWithSpriteData(ResourceArchive param0, int param1, int param2, int param3, ResourceArchive param4) {
        RuntimeException var5 = null;
        CoverageBitmapFont stackIn_2_0 = null;
        Object stackIn_5_0 = null;
        CoverageBitmapFont stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 0) {
            stackIn_2_0 = (CoverageBitmapFont) null;
            return stackIn_2_0;
          }
          if (OverlayFrameResources.decodeSpriteSheetFromArchive(param2, param3, 25479, param0)) {
            stackIn_7_0 = ValidationStatusWidget.createBitmapFontFromDecodedGlyphs(param4.getFile(param2, (byte) -115, param3), -1);
            return stackIn_7_0;
          }
          stackIn_5_0 = null;
          return (CoverageBitmapFont) (stackIn_5_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("kf.D(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_j = null;
        if (param0 <= 104) {
          field_j = (String) null;
        }
    }

    DelayedIncomingPacket(long param0, int param1, byte[] param2) {
        try {
          this.field_h = param1;
          this.field_i = param2;
          this.field_g = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "kf.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_j = "Waiting for graphics";
    }
}
