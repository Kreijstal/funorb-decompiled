/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ArchiveConnectionHandshake {
    static String field_a;
    static boolean field_b;
    static String field_c;

    final static SocialListEntry findSocialListEntry(String param0, boolean param1) {
        String var2 = null;
        SocialListEntry var3 = null;
        String var4 = null;
        int var5 = 0;
        CharSequence var6 = null;
        CharSequence var7 = null;
        Object stackIn_10_0 = null;
        SocialListEntry stackIn_18_0 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var5 = Bounce.field_N;
        try {
          if (NetworkArchiveRequest.field_q == null) {
            return null;
          }
          if (param0 == null) {
            return null;
          }
          if (param0.length() == 0) {
            return null;
          }
          var6 = (CharSequence) ((Object) param0);
          var2 = CachedArchiveSource.normalizeDisplayName(var6, 0);
          if (var2 == null) {
            stackIn_10_0 = null;
            return (SocialListEntry) (stackIn_10_0);
          }
          var3 = (SocialListEntry) (NetworkArchiveRequest.field_q.get((long)var2.hashCode(), 0));
          if (!param1) {
            field_b = false;
          }
          while (var3 != null) {
            var7 = (CharSequence) ((Object) var3.field_ob);
            var4 = CachedArchiveSource.normalizeDisplayName(var7, 0);
            if (var4.equals(var2)) {
              stackIn_18_0 = var3;
              return stackIn_18_0;
            }
            var3 = (SocialListEntry) (NetworkArchiveRequest.field_q.getNextWithSameKey(0));
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_23_0 = var2_ref;
          stackIn_23_1 = new StringBuilder().append("hf.D(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(')').toString());
        }
    }

    final static int pollArchiveNetworkConnection(boolean param0) {
        try {
          int stackIn_14_0 = 0;
          int stackIn_27_0 = 0;
          int stackIn_31_0 = 0;
          int stackIn_34_0 = 0;
          int stackIn_36_0 = 0;
          Throwable decompiledCaughtException = null;
          int var1_int = 0;
          IOException var1 = null;
          PacketBuffer var2 = null;
          if (4 <= SocketArchiveNetworkClient.field_p.field_l) {
            if (-1 == SocketArchiveNetworkClient.field_p.field_d) {
              return 3;
            }
            if (SocketArchiveNetworkClient.field_p.field_d != -2) {
              return 1;
            }
            return 4;
          }
          try {
            if (InheritableRenderProperties.field_X == 0) {
              DiskArchiveRequest.field_q = RichTextWidget.field_G.requestDirectSocket(MatchingFieldValidator.field_l, MeshMaterial.field_a, 0);
              InheritableRenderProperties.field_X = InheritableRenderProperties.field_X + 1;
            }
            if (InheritableRenderProperties.field_X == 1) {
              if (DiskArchiveRequest.field_q.status == 2) {
                stackIn_14_0 = MultiplayerLeaderboardRequest.handleArchiveConnectionFailure(-23888, -1);
                return stackIn_14_0;
              }
              if (DiskArchiveRequest.field_q.status == 1) {
                InheritableRenderProperties.field_X = InheritableRenderProperties.field_X + 1;
              }
            }
            if (!param0) {
              ArchiveConnectionHandshake.pollAccountInterfaceAction(true);
            }
            if (InheritableRenderProperties.field_X == 2) {
              AccountRequestState.field_a = new BufferedSocket((java.net.Socket) (DiskArchiveRequest.field_q.result), RichTextWidget.field_G);
              var2 = new PacketBuffer(13);
              AppletShell.writeConnectionHandshake(LeaderboardQueries.field_c, 6, AccountRequestState.field_e, var2, GraphicsLoadingStatus.field_c);
              var2.writeByte(15, (byte) 98);
              var2.writeInt(Bzip2State.field_s, (byte) 40);
              AccountRequestState.field_a.queueWrite(13, var2.payload, 0, 0);
              InheritableRenderProperties.field_X = InheritableRenderProperties.field_X + 1;
              GameClient.field_B = 30000L + ClientClock.correctedCurrentTimeMillis(76);
            }
            if (InheritableRenderProperties.field_X == 3) {
              if (AccountRequestState.field_a.availableBytes(0) <= 0) {
                if (GameClient.field_B < ClientClock.correctedCurrentTimeMillis(125)) {
                  stackIn_31_0 = MultiplayerLeaderboardRequest.handleArchiveConnectionFailure(-23888, -2);
                  return stackIn_31_0;
                }
              } else {
                var1_int = AccountRequestState.field_a.readSingleByte(0);
                if (var1_int != 0) {
                  stackIn_27_0 = MultiplayerLeaderboardRequest.handleArchiveConnectionFailure(-23888, var1_int);
                  return stackIn_27_0;
                }
                InheritableRenderProperties.field_X = InheritableRenderProperties.field_X + 1;
              }
            }
            if (InheritableRenderProperties.field_X != 4) {
              stackIn_36_0 = -1;
              return stackIn_36_0;
            }
            SocketArchiveNetworkClient.field_p.attachSocket((byte) -114, AccountRequestState.field_a, AchievementSubmission.field_p);
            InheritableRenderProperties.field_X = 0;
            DiskArchiveRequest.field_q = null;
            AccountRequestState.field_a = null;
            stackIn_34_0 = 0;
            return stackIn_34_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (IOException) (Object) decompiledCaughtException;
            return MultiplayerLeaderboardRequest.handleArchiveConnectionFailure(-23888, -3);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static int pollAccountInterfaceAction(boolean param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        ModalDialogHost stackIn_3_0 = null;
        int stackIn_3_1 = 0;
        boolean stackIn_4_2 = false;
        int stackIn_9_0 = 0;
        int stackIn_12_0 = 0;
        int stackIn_15_0 = 0;
        int stackIn_18_0 = 0;
        int stackIn_21_0 = 0;
        int stackIn_25_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var2 = Bounce.field_N;
        try {
          stackIn_3_0 = DisplayNameSelectionPanel.field_N;
          stackIn_3_1 = CredentialPacketEncoder.field_c;
          stackIn_4_2 = !(param0);
          ((ModalDialogHost) (Object) stackIn_3_0).processPointerInput(stackIn_3_1, stackIn_4_2, true, ClientReadinessChecks.field_b);
          DisplayNameSelectionPanel.field_N.advanceDialogs((byte) 111);
          while (DisplayNameSelectionPanel.pollKeyEvent((byte) -15)) {
            DisplayNameSelectionPanel.field_N.processKeyInput((byte) -109, ArchiveLoadStep.field_f, ResourceArchive.field_d);
          }
          if (IterableNodeHashTable.field_g != -1) {
            var1_int = IterableNodeHashTable.field_g;
            NineSliceSprite.setPendingClientAction(-101, -1);
            stackIn_9_0 = var1_int;
            return stackIn_9_0;
          }
          if (param0) {
            stackIn_12_0 = 81;
            return stackIn_12_0;
          }
          if (LoginCredentials.field_b) {
            stackIn_15_0 = 3;
            return stackIn_15_0;
          }
          if (MultiplayerLeaderboardRequest.field_g == RichTextWidget.field_F) {
            stackIn_18_0 = 1;
            return stackIn_18_0;
          }
          if (!ViewportSizingController.field_k.isComplete(1000)) {
            stackIn_21_0 = 1;
            return stackIn_21_0;
          }
          if (MultiplayerLeaderboardRequest.field_g != DialWidget.field_B) {
            return -1;
          }
          stackIn_25_0 = 2;
          return stackIn_25_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var1), "hf.A(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_c = null;
        int var1 = 111 % ((17 - param0) / 40);
    }

    static long bitwiseXor(long param0, long param1) {
        return param0 ^ param1;
    }

    static {
        field_b = true;
        field_a = "The account name you use to access RuneScape and other Jagex.com games";
        field_c = "Press ESCAPE to quit";
    }
}
