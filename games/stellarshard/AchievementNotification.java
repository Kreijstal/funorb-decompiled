/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementNotification extends IntrusiveNode {
    static int[] field_k;
    static String field_l;
    static ResourceArchive field_m;
    int field_o;
    static Sprite[] field_n;

    final static void handleProgressResponsePacket(int param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int[] var3 = null;
        int[] var4 = null;
        CipheredBitPacketBuffer var5 = null;
        int var6 = 0;
        int var8 = 0;
        int[] var10 = null;
        int[] var11 = null;
        PendingProgressSubmission var12 = null;
        PendingProgressReply var13 = null;
        CipheredBitPacketBuffer var14 = null;
        PendingProgressReply var15 = null;
        var8 = stellarshard.field_B;
        try {
          if (param0 <= 79) {
            return;
          }
          var14 = EditableTextField.field_N;
          var2 = var14.readUnsignedByte(4);
          if (var2 == 0) {
            var11 = GameApplet.newProgressReplyValues((byte) 127);
            var3 = var11;
            var10 = var11;
            var4 = var10;
            var5 = var14;
            var6 = ((PacketBuffer) ((Object) var5)).readUnsignedByte(4);
            for (var7 = 0; var7 < var6; var7++) {
              var10[var7] = ((PacketBuffer) ((Object) var5)).readInt(false);
            }
            var13 = (PendingProgressReply) (ValidatedTextField.field_W.beginForward(-78));
            if (var13 == null) {
              IntrusiveDeque.closeGameSocket(-2290);
              return;
            }
            var13.field_m = var3;
            var13.field_n = true;
            var13.unlink(20);
            return;
          }
          if (var2 != 1) {
            if (var2 != 2) {
              GameEntity.reportClientError(115, "A1: " + LoginMethodPreference.formatInboundPacketDebug((byte) -121), (Throwable) null);
              IntrusiveDeque.closeGameSocket(-2290);
            } else {
              var15 = (PendingProgressReply) (ValidatedTextField.field_W.beginForward(-98));
              if (var15 == null) {
                IntrusiveDeque.closeGameSocket(-2290);
                return;
              }
              var15.field_m = GameApplet.newProgressReplyValues((byte) 126);
              var15.field_n = true;
              var15.unlink(20);
            }
          } else {
            var12 = (PendingProgressSubmission) (SocketConnector.field_e.beginForward(-97));
            if (var12 == null) {
              IntrusiveDeque.closeGameSocket(-2290);
              return;
            }
            var12.unlink(20);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var1), "jf.D(" + param0 + ')');
        }
    }

    public static void clearAchievementSupportReferences(int param0) {
        field_m = null;
        if (param0 != -15917) {
          AchievementNotification.handleProgressResponsePacket(-107);
        }
        field_n = null;
        field_k = null;
        field_l = null;
    }

    final static void resetAccountFlowState(int param0) {
        ProgressMessageDialog.field_db = false;
        SoundCache.field_a = false;
        MeshDepthBuckets.setPendingAccountDialogAction(param0, (byte) -72);
        DiskArchiveRequest.field_E = AccountFlowDefaults.field_a;
        IndexedSpriteState.field_l = AccountFlowDefaults.field_a;
    }

    final static String formatBase37DisplayName(CharSequence param0, boolean param1) {
        String var2 = null;
        RuntimeException var2_ref = null;
        String stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1) {
            AchievementNotification.clearAchievementSupportReferences(-95);
          }
          var2 = Base37DisplayNameDecoder.decodeBase37DisplayName(CheckboxWidget.encodeBase37AccountName(param0, (byte) -35), (byte) -112);
          if (var2 == null) {
            var2 = "";
          }
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("jf.A(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    AchievementNotification(int param0) {
        this.field_o = param0;
    }

    static {
        field_k = new int[8192];
        field_l = "Gravity Well";
    }
}
