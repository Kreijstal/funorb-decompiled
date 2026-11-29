/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientResourceSupport {
    static WidgetTooltipState field_h;
    static RgbSprite[] field_d;
    static int field_e;
    static String field_g;
    static String field_c;
    static ResourceArchive field_b;
    static long field_a;
    static String field_f;

    public static void clearClientResourceReferences(byte param0) {
        field_g = null;
        field_b = null;
        field_h = null;
        if (param0 == 29) {
          field_f = null;
          field_c = null;
          field_d = null;
          return;
        }
        ClientResourceSupport.getAccountServiceIdentifier(-56);
        field_f = null;
        field_c = null;
        field_d = null;
    }

    final static void disposeAudioOutputs(int param0) {
        if (param0 != -4062) {
          ClientResourceSupport.disposeAudioOutputs(-120);
          if (null == NetworkArchiveRequest.field_w) {
            if (null == ActiveDefenceRunState.field_b) {
              return;
            }
            ActiveDefenceRunState.field_b.dispose();
            return;
          }
          NetworkArchiveRequest.field_w.dispose();
          if (null != ActiveDefenceRunState.field_b) {
            ActiveDefenceRunState.field_b.dispose();
            return;
          }
          return;
        }
        if (null != NetworkArchiveRequest.field_w) {
          NetworkArchiveRequest.field_w.dispose();
          if (null == ActiveDefenceRunState.field_b) {
            return;
          }
          ActiveDefenceRunState.field_b.dispose();
          return;
        }
        if (null == ActiveDefenceRunState.field_b) {
          return;
        }
        ActiveDefenceRunState.field_b.dispose();
    }

    final static String getAccountServiceIdentifier(int param0) {
        if (ParagraphTextPainter.field_g == PacketBuffer.field_m) {
          return ClientNetworkPump.field_e;
        }
        if (FriendLookupAndAwardSupport.field_c == PacketBuffer.field_m) {
          return CredentialPacketBuffer.field_a;
        }
        if (RichTextLayout.field_u.hasValidationResponse(false)) {
          int var1 = 8 % ((55 - param0) / 40);
          return RasterStateSnapshot.field_k;
        }
        return CredentialPacketBuffer.field_a;
    }

    final static void resendPendingAchievementRequests(int param0, int param1) {
        int var2_int = 0;
        IntrusiveNode var2 = null;
        AchievementSubmission var3 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var4 = OrbDefence.field_D ? 1 : 0;
        try {
          var2_int = 6 % ((param1 - 15) / 33);
          var3 = (AchievementSubmission) (PcmOutputWorker.field_d.beginForward((byte) -111));
          while (var3 != null) {
            GameConnectionPhase.writeAchievementSubmission(-128, var3, param0);
            var3 = (AchievementSubmission) (PcmOutputWorker.field_d.nextForward(853));
          }
          var2 = PendingValueRequest.field_m.beginForward((byte) -123);
          while (var2 != null) {
            FriendLookupAndAwardSupport.writeAwardListRequest(-126, param0);
            var2 = PendingValueRequest.field_m.nextForward(853);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var2_ref), "am.C(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_g = "CHAIN SHOT";
        field_c = "Unfortunately your configuration doesn't support fullscreen mode.";
        field_f = "This password is part of your Player Name, and would be easy to guess";
    }
}
