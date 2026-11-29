/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameSubmissionSupport {
    static int field_b;
    static GameSessionSummary[] field_a;

    final static void flushPendingGameSubmissions(boolean param0, int param1) {
        int var3 = 0;
        PendingAchievementSubmission var4 = null;
        PendingAchievementProgressRequest var5 = null;
        IntrusiveDeque stackIn_9_0 = null;
        boolean stackIn_10_1 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = Transmogrify.field_A ? 1 : 0;
        try {
          var4 = (PendingAchievementSubmission) (FullscreenStatusDialog.field_T.beginForward((byte) -95));
          while (var4 != null) {
            LetterTile.writeAchievementSubmission(-7812, param1, var4);
            var4 = (PendingAchievementSubmission) (FullscreenStatusDialog.field_T.nextForward(true));
          }
          var5 = (PendingAchievementProgressRequest) (GzipDecompressor.field_d.beginForward((byte) -95));
          if (param0) {
            GameSubmissionSupport.clearSharedSoundArray((byte) 21);
          }
          while (var5 != null) {
            SharedTextAndAccountResults.writeAchievementProgressRequest(var5, param1, 2);
            stackIn_9_0 = GzipDecompressor.field_d;
            stackIn_10_1 = !(param0);
            var5 = (PendingAchievementProgressRequest) (((IntrusiveDeque) (Object) stackIn_9_0).nextForward(stackIn_10_1));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var2), "eg.D(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearSharedSoundArray(byte param0) {
        if (param0 <= 47) {
          byte[] var2 = (byte[]) null;
          GameSubmissionSupport.decodeCp1252Bytes(-121, (byte[]) null);
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static void initializeClientMenu(int param0) {
        IterableNodeHashTable.field_e = DialWidget.getTooltipTheme((byte) -122);
        ResourceArchive.field_f = new ModalDialogHost();
        AccountRegistrationPanel.openLoginPanelWithFlags(true, true, 170);
        if (param0 >= 54) {
          return;
        }
        GameSubmissionSupport.clearSharedSoundArray((byte) -57);
    }

    final static void updateTooltipState(String param0, byte param1) {
        int stackIn_16_0 = 0;
        RuntimeException stackIn_43_0 = null;
        StringBuilder stackIn_43_1 = null;
        String stackIn_44_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = Transmogrify.field_A ? 1 : 0;
        try {
          if (StartupMenuSupport.field_f == -1 &&
            ArchiveIndex.field_d == -1) {
            ArchiveIndex.field_d = SecondaryLinkDeque.field_a;
            StartupMenuSupport.field_f = PacketBuffer.field_j;
          }
          boolean decompiledFrameRemainder0 = true;
          ModalDialogHost.field_y = ModalDialogHost.field_y + 1;
          if (param0 != null) {
            decompiledFrameRemainder0 = !(param0.equals(SocketArchiveNetworkClient.field_v));
          } else {
            decompiledFrameRemainder0 = (SocketArchiveNetworkClient.field_v == null);
          }
          if (decompiledFrameRemainder0) {
            if (!ClientClockAndArchiveSupport.field_c) {
              if (ModalDialogHost.field_y >= SecondaryLinkDeque.field_d) {
                stackIn_16_0 = (SecondaryLinkDeque.field_d + TextLinkRenderer.field_g > ModalDialogHost.field_y) ? 1 : 0;
              } else {
                stackIn_16_0 = 0;
              }
            } else {
              stackIn_16_0 = 0;
            }
            var2_int = stackIn_16_0;
            if (param0 == null) {
              ModalDialogHost.field_y = 0;
            } else {
              if (ClientClockAndArchiveSupport.field_c) {
                ModalDialogHost.field_y = SecondaryLinkDeque.field_d;
              } else {
                if (var2_int != 0) {
                  ModalDialogHost.field_y = SecondaryLinkDeque.field_d;
                } else {
                  ModalDialogHost.field_y = 0;
                }
              }
            }
            if (param0 != null) {
              ClientClockAndArchiveSupport.field_c = false;
            } else {
              if (var2_int != 0) {
                ClientClockAndArchiveSupport.field_c = true;
              }
            }
            MouseInputHandler.field_d = StartupMenuSupport.field_f;
            DialogAndOverlayRendering.field_e = ArchiveIndex.field_d;
          }
          SocketArchiveNetworkClient.field_v = param0;
          if (param1 <= 121) {
            field_b = -62;
          }
          if (!ClientClockAndArchiveSupport.field_c &&
            ModalDialogHost.field_y < SecondaryLinkDeque.field_d &&
            IntrusiveDequeIterator.field_a) {
            DialogAndOverlayRendering.field_e = ArchiveIndex.field_d;
            MouseInputHandler.field_d = StartupMenuSupport.field_f;
            ModalDialogHost.field_y = 0;
          }
          StartupMenuSupport.field_f = -1;
          if (ClientClockAndArchiveSupport.field_c &&
            AchievementUnlockEvent.field_j == ModalDialogHost.field_y) {
            ModalDialogHost.field_y = 0;
            ClientClockAndArchiveSupport.field_c = false;
          }
          ArchiveIndex.field_d = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_43_0 = var2;
          stackIn_43_1 = new StringBuilder().append("eg.B(");
          if (param0 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(',').append(param1).append(')').toString());
        }
    }

    final static String decodeCp1252Bytes(int param0, byte[] param1) {
        RuntimeException var2 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 < 82) {
            GameSubmissionSupport.clearSharedSoundArray((byte) -117);
          }
          stackIn_3_0 = SpriteDecodeAndTextResources.decodeCp1252String(0, 15923, param1.length, param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("eg.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
    }
}
