/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class DualLinkDeque implements Iterable {
    DualLinkNode field_b;
    static LoginHandshakeStage field_c;
    static AccountValidationStatus field_a;

    private DualLinkDeque() throws Throwable {
        throw new Error();
    }

    final DualLinkNode removeFirst(byte param0) {
        DualLinkNode var2 = this.field_b.field_m;
        if (this.field_b != var2) {
          int var3 = 65 / ((0 - param0) / 47);
          var2.unlinkSecondary((byte) 36);
          return var2;
        }
        return null;
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 > -74) {
          field_c = (LoginHandshakeStage) null;
          field_c = null;
          return;
        }
        field_c = null;
    }

    final static void appendRankingWorkspaceRow(byte param0, int param1, int param2, int param3, int param4, int param5) {
        int stackIn_8_0 = 0;
        int stackIn_24_0 = 0;
        int stackIn_41_0 = 0;
        int stackIn_57_0 = 0;
        int var6;
        int var7;
        String var8;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7Lifetime1;
        int var7Lifetime2;
        String var8Lifetime1;
        AccountNameAvailabilityValidator.field_n[BufferedSocket.field_b] = param5;
        ArchiveLoadingProgress.field_b[BufferedSocket.field_b] = BufferedSocket.field_b;
        GuestPlayConfirmationForm.field_B[BufferedSocket.field_b] = param1;
        if (param1 < PendingRankingListRequest.field_q) {
          PendingProgressQuery.field_k = param1;
          if (param0 >= 73) {
            if (param1 > FullscreenFrameFactory.field_c) {
              FrameTimingHistory.field_b = param1;
            }
            PcmOutputWorker.field_g[BufferedSocket.field_b] = param4;
            AccountValidationStatus.field_e[BufferedSocket.field_b] = param3;
            ArchiveLoadStep.field_f[BufferedSocket.field_b] = param2;
            var6 = param4 - (-param3 - param2);
            if (var6 != 0) {
              stackIn_8_0 = 1000 * param4 / var6;
            } else {
              stackIn_8_0 = 0;
            }
            var7 = stackIn_8_0;
          } else {
            var8 = (String) null;
            DualLinkDeque.initializeArchiveServices(-95, -87, 106, 102, (PlatformTaskDispatcher) null, 54, (String) null, 31, -43);
            if (param1 > FullscreenFrameFactory.field_c) {
              FrameTimingHistory.field_b = param1;
            }
            PcmOutputWorker.field_g[BufferedSocket.field_b] = param4;
            AccountValidationStatus.field_e[BufferedSocket.field_b] = param3;
            ArchiveLoadStep.field_f[BufferedSocket.field_b] = param2;
            var6 = param4 - (-param3 - param2);
            if (var6 != 0) {
              stackIn_24_0 = 1000 * param4 / var6;
            } else {
              stackIn_24_0 = 0;
            }
            var7 = stackIn_24_0;
          }
          ArchiveSourceManager.field_h[BufferedSocket.field_b] = var7;
          if (FrameTimingHistory.field_b < var7) {
            FrameTimingHistory.field_b = var7;
          }
          BufferedSocket.field_b = BufferedSocket.field_b + 1;
          if (PendingProgressQuery.field_k > var7) {
            PendingProgressQuery.field_k = var7;
          }
          return;
        }
        if (param0 >= 73) {
          if (param1 > FullscreenFrameFactory.field_c) {
            FrameTimingHistory.field_b = param1;
          }
          PcmOutputWorker.field_g[BufferedSocket.field_b] = param4;
          AccountValidationStatus.field_e[BufferedSocket.field_b] = param3;
          ArchiveLoadStep.field_f[BufferedSocket.field_b] = param2;
          var6Lifetime1 = param4 - (-param3 - param2);
          if (var6Lifetime1 != 0) {
            stackIn_57_0 = 1000 * param4 / var6Lifetime1;
          } else {
            stackIn_57_0 = 0;
          }
          var7Lifetime1 = stackIn_57_0;
          ArchiveSourceManager.field_h[BufferedSocket.field_b] = var7Lifetime1;
          if (FrameTimingHistory.field_b < var7Lifetime1) {
            FrameTimingHistory.field_b = var7Lifetime1;
          }
          BufferedSocket.field_b = BufferedSocket.field_b + 1;
          if (PendingProgressQuery.field_k > var7Lifetime1) {
            PendingProgressQuery.field_k = var7Lifetime1;
          }
          return;
        }
        var8Lifetime1 = (String) null;
        DualLinkDeque.initializeArchiveServices(-95, -87, 106, 102, (PlatformTaskDispatcher) null, 54, (String) null, 31, -43);
        if (param1 > FullscreenFrameFactory.field_c) {
          FrameTimingHistory.field_b = param1;
        }
        PcmOutputWorker.field_g[BufferedSocket.field_b] = param4;
        AccountValidationStatus.field_e[BufferedSocket.field_b] = param3;
        ArchiveLoadStep.field_f[BufferedSocket.field_b] = param2;
        var6Lifetime2 = param4 - (-param3 - param2);
        if (var6Lifetime2 != 0) {
          stackIn_41_0 = 1000 * param4 / var6Lifetime2;
        } else {
          stackIn_41_0 = 0;
        }
        var7Lifetime2 = stackIn_41_0;
        ArchiveSourceManager.field_h[BufferedSocket.field_b] = var7Lifetime2;
        if (FrameTimingHistory.field_b < var7Lifetime2) {
          FrameTimingHistory.field_b = var7Lifetime2;
        }
        BufferedSocket.field_b = BufferedSocket.field_b + 1;
        if (PendingProgressQuery.field_k > var7Lifetime2) {
          PendingProgressQuery.field_k = var7Lifetime2;
        }
        return;
    }

    final static void initializeArchiveServices(int param0, int param1, int param2, int param3, PlatformTaskDispatcher param4, int param5, String param6, int param7, int param8) {
        try {
          StartupLogoMesh.field_d = param1;
          StrongObjectCacheEntry.field_C = param2;
          TextLinkRenderer.field_b = param3;
          PrimaryContactEntry.field_nb = param5;
          LoginCredentials.field_b = param7;
          FaceNormal.field_b = param8;
          ArchiveLoadStep.field_g = param6;
          DelayedInboundPacket.field_p = param4;
          if (param0 < 39) {
            byte[] var10 = (byte[]) null;
            DualLinkDeque.computeCrc32Prefix(7, (byte[]) null, -15);
          }
          QuickChatPhrase.field_v = (ArchiveNetworkClient) ((Object) new SocketArchiveNetworkClient());
          MenuRowController.field_k = new DiskCacheWorker(param4);
          RadixParsingSupport.field_c = new ArchiveSourceManager(QuickChatPhrase.field_v, MenuRowController.field_k);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "bg.E(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ',' + param8 + ')');
        }
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new DualLinkDequeIterator(this));
    }

    final static int computeCrc32Prefix(int param0, byte[] param1, int param2) {
        RuntimeException var3 = null;
        byte[] var4 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 0) {
            var4 = (byte[]) null;
            DualLinkDeque.computeCrc32Prefix(-89, (byte[]) null, 45);
          }
          stackIn_3_0 = MusicTrackDefinition.computeCrc32(0, param1, param0, -64);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("bg.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    final void addLast(boolean param0, DualLinkNode param1) {
        try {
          if (param1.field_l != null) {
            param1.unlinkSecondary((byte) 36);
          }
          if (!param0) {
            DualLinkNode var4 = (DualLinkNode) null;
            this.addLast(false, (DualLinkNode) null);
          }
          param1.field_m = this.field_b;
          param1.field_l = this.field_b.field_l;
          param1.field_l.field_m = param1;
          param1.field_m.field_l = param1;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "bg.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_c = new LoginHandshakeStage();
        field_a = new AccountValidationStatus();
    }
}
