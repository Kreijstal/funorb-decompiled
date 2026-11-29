/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ArchiveLoadStep {
    static int[] field_b;
    String field_j;
    static long field_a;
    String field_c;
    static stellarshard field_h;
    static String field_g;
    String field_d;
    int field_i;
    static int[] field_f;
    ResourceArchive field_e;

    public static void clearStaticReferences(int param0) {
        if (param0 != -1) {
          return;
        }
        field_h = null;
        field_b = null;
        field_g = null;
        field_f = null;
    }

    final static Sprite loadFirstRgbSpriteById(ResourceArchive param0, int param1, int param2, int param3) {
        RuntimeException var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != -2) {
            field_a = 32L;
          }
          if (ProxyAuthenticationRequiredException.decodeArchivedSpriteSheet(param0, (byte) -5, param2, param1)) {
            return TextFieldRenderer.buildFirstDecodedRgbSprite((byte) -118);
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("vc.A(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void drawDialogBackdropAndLayers(byte param0, boolean param1, boolean param2) {
        if (param0 >= -61) {
          ArchiveLoadStep.pollArchiveConnectionHandshake((byte) 54);
          if (!param2) {
            SoftwareRasterizer.clearRaster();
            PendingProgressQuery.drawDialogLayers(param2, (byte) -98);
            return;
          }
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_i, SoftwareRasterizer.field_b, 0, 192);
          PendingProgressQuery.drawDialogLayers(param2, (byte) -98);
          return;
        }
        if (!param2) {
          SoftwareRasterizer.clearRaster();
          PendingProgressQuery.drawDialogLayers(param2, (byte) -98);
          return;
        }
        SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_i, SoftwareRasterizer.field_b, 0, 192);
        PendingProgressQuery.drawDialogLayers(param2, (byte) -98);
    }

    final static int pollArchiveConnectionHandshake(byte param0) {
        try {
          int stackIn_15_0 = 0;
          int stackIn_25_0 = 0;
          int stackIn_28_0 = 0;
          int stackIn_32_0 = 0;
          int stackIn_34_0 = 0;
          Throwable decompiledCaughtException = null;
          int var1_int = 0;
          IOException var1 = null;
          int var2 = 0;
          PacketBuffer var3 = null;
          if (4 <= QuickChatPhrase.field_v.field_i) {
            if (QuickChatPhrase.field_v.field_g == -1) {
              return 3;
            }
            if (-2 == QuickChatPhrase.field_v.field_g) {
              return 4;
            }
            return 1;
          }
          try {
            if (MembershipScreenshotPreview.field_b == 0) {
              DraggableWidgetContainer.field_A = DelayedInboundPacket.field_p.requestDirectSocket(field_g, (byte) 34, TextLinkRenderer.field_b);
              MembershipScreenshotPreview.field_b = MembershipScreenshotPreview.field_b + 1;
            }
            if (MembershipScreenshotPreview.field_b == 1) {
              if (DraggableWidgetContainer.field_A.status == 2) {
                stackIn_15_0 = StatefulSpriteWidgetRenderer.recordArchiveConnectionFailure(-1, (byte) 127);
                return stackIn_15_0;
              }
              if (1 == DraggableWidgetContainer.field_A.status) {
                MembershipScreenshotPreview.field_b = MembershipScreenshotPreview.field_b + 1;
              }
            }
            if (MembershipScreenshotPreview.field_b == 2) {
              StartupFrameResources.field_b = new BufferedSocket((java.net.Socket) (DraggableWidgetContainer.field_A.result), DelayedInboundPacket.field_p);
              var3 = new PacketBuffer(13);
              AccountNameValidationResult.writeUpdateServerHandshake(PrimaryContactEntry.field_nb, false, LoginCredentials.field_b, var3, StrongObjectCacheEntry.field_C);
              var3.writeByte(false, 15);
              var3.writeInt(0, StartupLogoMesh.field_d);
              StartupFrameResources.field_b.enqueueWrite(var3.payload, 0, 120, 13);
              MembershipScreenshotPreview.field_b = MembershipScreenshotPreview.field_b + 1;
              ArchiveLoadingProgress.field_j = ClientClock.correctedCurrentTimeMillis((byte) -98) + 30000L;
            }
            var1_int = 23 / ((param0 + 55) / 60);
            if (MembershipScreenshotPreview.field_b == 3) {
              if (StartupFrameResources.field_b.availableBytes(-95) > 0) {
                var2 = StartupFrameResources.field_b.readByteOrEof(0);
                if (var2 != 0) {
                  stackIn_28_0 = StatefulSpriteWidgetRenderer.recordArchiveConnectionFailure(var2, (byte) 125);
                  return stackIn_28_0;
                }
                MembershipScreenshotPreview.field_b = MembershipScreenshotPreview.field_b + 1;
              } else {
                if (ArchiveLoadingProgress.field_j < ClientClock.correctedCurrentTimeMillis((byte) -98)) {
                  stackIn_25_0 = StatefulSpriteWidgetRenderer.recordArchiveConnectionFailure(-2, (byte) 126);
                  return stackIn_25_0;
                }
              }
            }
            if (4 != MembershipScreenshotPreview.field_b) {
              stackIn_34_0 = -1;
              return stackIn_34_0;
            }
            QuickChatPhrase.field_v.attachSocket(ScorePopup.field_i, StartupFrameResources.field_b, 70);
            DraggableWidgetContainer.field_A = null;
            StartupFrameResources.field_b = null;
            MembershipScreenshotPreview.field_b = 0;
            stackIn_32_0 = 0;
            return stackIn_32_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (IOException) (Object) decompiledCaughtException;
            return StatefulSpriteWidgetRenderer.recordArchiveConnectionFailure(-3, (byte) 125);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private ArchiveLoadStep() throws Throwable {
        throw new Error();
    }

    static {
    }
}
