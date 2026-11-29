/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class SecondaryNodeQueueWithCursor {
    static boolean field_d;
    static String field_f;
    static LoginCredentials field_h;
    static Sprite field_a;
    static int[][] field_c;
    private DualLinkNode field_i;
    static ArchiveNetworkClient field_b;
    private DualLinkNode field_g;
    static String field_e;

    public static void clearLoginAndLeaderboardReferences(int param0) {
        field_e = null;
        field_b = null;
        field_f = null;
        if (param0 >= 9) {
          field_a = null;
          field_c = (int[][]) null;
          field_h = null;
          return;
        }
        SecondaryNodeQueueWithCursor.selectLocalizedLoadingMessages(107, false);
        field_a = null;
        field_c = (int[][]) null;
        field_h = null;
    }

    final static void selectLocalizedLoadingMessages(int param0, boolean param1) {
        AccountRequestState.field_c = ProxyAuthenticationRequiredException.field_b[param0];
        MeshVertexData.field_L = StripedProgressWidget.field_A[param0];
        if (!param1) {
          return;
        }
        HuffmanDecoder.field_e = LoadingTextAndDialogState.field_d[param0];
    }

    final void addLast(int param0, DualLinkNode param1) {
        try {
          if (param0 != 22197) {
            this.size((byte) 89);
          }
          if (null != param1.secondaryPrevious) {
            param1.unlinkSecondary(-6242);
          }
          param1.secondaryNext = this.field_i;
          param1.secondaryPrevious = this.field_i.secondaryPrevious;
          param1.secondaryPrevious.secondaryNext = param1;
          param1.secondaryNext.secondaryPrevious = param1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "jh.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean pollAccountSocketConnection(byte param0, boolean param1) {
        try {
          long dupTemp$1 = 0L;
          IOException var2 = null;
          BitPacketBuffer var4 = null;
          BitPacketBuffer var5 = null;
          int stackIn_11_0 = 0;
          Throwable decompiledCaughtException = null;
          if (null == QuickChatHelpAndProjection.field_e) {
            QuickChatHelpAndProjection.field_e = FullscreenAndMenuSpriteState.field_a.requestDirectSocket(SliderWidget.field_I, -115, LastLoginAndArchiveState.field_a);
          }
          if (0 == QuickChatHelpAndProjection.field_e.status) {
            return false;
          }
          if (param0 != -68) {
            field_e = (String) null;
          }
          dupTemp$1 = ClientClockAndFramePresentation.correctedCurrentTimeMillis(71);
          InheritableWidgetStyle.field_Y = dupTemp$1;
          ArchiveRequest.field_p = dupTemp$1;
          if (QuickChatHelpAndProjection.field_e.status != 1) {
            BossMusicAndConnectionState.field_c = PacketBuffer.field_h;
          } else {
            try {
              StartupAndTriangleRenderingSupport.field_b = new BufferedSocket((java.net.Socket) (QuickChatHelpAndProjection.field_e.result), FullscreenAndMenuSpriteState.field_a);
              PlayfieldEffect.field_b.position = 0;
              var4 = RichTextLayout.field_p;
              var5 = var4;
              stackIn_11_0 = (!param1) ? -1 : -2;
              GameTitleAndFullscreenText.field_i = stackIn_11_0;
              LoginCredentials.field_a = stackIn_11_0;
              SecondaryNodeDeque.field_d = stackIn_11_0;
              var5.position = 0;
              BossMusicAndConnectionState.field_c = Windows1252AndPowerupState.field_b;
              SocketConnector.writeClientVersionHeader(BossMusicAndConnectionState.field_d, 32, PlayfieldEffect.field_b, PlayfieldEntity.field_s, ValidationStatusIcon.field_A);
              WhirlpoolHasher.flushPendingGamePackets(-1, (byte) 95);
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = (IOException) (Object) decompiledCaughtException;
              BossMusicAndConnectionState.field_c = PacketBuffer.field_h;
              QuickChatHelpAndProjection.field_e = null;
              return true;
            }
          }
          QuickChatHelpAndProjection.field_e = null;
          return true;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final int size(byte param0) {
        int var2 = 0;
        DualLinkNode var3 = this.field_i.secondaryNext;
        while (this.field_i != var3) {
          var3 = var3.secondaryNext;
          var2++;
        }
        if (param0 >= 109) {
          return var2;
        }
        return -57;
    }

    final DualLinkNode beginForward(byte param0) {
        DualLinkNode var2 = null;
        DualLinkNode var2Lifetime1;
        if (param0 < 119) {
          field_c = (int[][]) null;
          var2 = this.field_i.secondaryNext;
          if (this.field_i != var2) {
            this.field_g = var2.secondaryNext;
            return var2;
          }
          this.field_g = null;
          return null;
        }
        var2Lifetime1 = this.field_i.secondaryNext;
        if (this.field_i != var2Lifetime1) {
          this.field_g = var2Lifetime1.secondaryNext;
          return var2Lifetime1;
        }
        this.field_g = null;
        return null;
    }

    final DualLinkNode nextForward(int param0) {
        DualLinkNode var2 = null;
        DualLinkNode var2Lifetime1;
        if (param0 >= -10) {
          this.size((byte) -41);
          var2 = this.field_g;
          if (this.field_i != var2) {
            this.field_g = var2.secondaryNext;
            return var2;
          }
          this.field_g = null;
          return null;
        }
        var2Lifetime1 = this.field_g;
        if (this.field_i != var2Lifetime1) {
          this.field_g = var2Lifetime1.secondaryNext;
          return var2Lifetime1;
        }
        this.field_g = null;
        return null;
    }

    final DualLinkNode removeFirst(int param0) {
        DualLinkNode var2 = this.field_i.secondaryNext;
        if (param0 != 8) {
          this.removeFirst(-118);
          if (var2 != this.field_i) {
            var2.unlinkSecondary(-6242);
            return var2;
          }
          return null;
        }
        if (var2 != this.field_i) {
          var2.unlinkSecondary(-6242);
          return var2;
        }
        return null;
    }

    public SecondaryNodeQueueWithCursor() {
        this.field_i = new DualLinkNode();
        this.field_i.secondaryPrevious = this.field_i;
        this.field_i.secondaryNext = this.field_i;
    }

    static {
        field_f = "(Including <%0>)";
        field_c = new int[8][];
        field_h = null;
        field_e = "You are not currently logged in to the<nbsp>game.";
    }
}
