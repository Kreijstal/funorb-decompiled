/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FixedCapacityNodeCache {
    private DualLinkNode field_b;
    static int[] field_d;
    static SavedLoginMethod field_i;
    static UiPanel field_f;
    static BitmapFont field_a;
    static Archive field_e;
    static String field_c;
    private DualLinkNodeDeque field_h;
    private IntrusiveNodeHashTable field_g;
    private int field_j;

    final DualLinkNode findAndTouchNode(long param0, boolean param1) {
        DualLinkNode var4 = (DualLinkNode) (this.field_g.findByKey(param0, (byte) 64));
        if (param1) {
          field_i = (SavedLoginMethod) null;
          if (var4 != null) {
            this.field_h.addLast(false, var4);
            return var4;
          }
          return var4;
        }
        if (var4 == null) {
          return var4;
        }
        this.field_h.addLast(false, var4);
        return var4;
    }

    final static void configureLoginEndpointFromText(String param0, String param1, int param2) {
        try {
          CachedNoisePermutation.configureLoginEndpoint(param1, false, true, param0);
          if (param2 != 26806) {
            FixedCapacityNodeCache.clearStaticReferences(true);
          }
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "la.E(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void updateInGameChatComposer(int param0, boolean param1, byte param2, int param3) {
        ViewportAndTextDrawing.updatePrivateChatPanel(param0, param3, param2 ^ -10, param1);
        if (param2 != -120) {
          FixedCapacityNodeCache.updateInGameChatComposer(-64, false, (byte) -93, -119);
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_e = null;
        field_d = null;
        if (!param0) {
          field_i = null;
          field_c = null;
          field_f = null;
          field_a = null;
          return;
        }
        field_a = (BitmapFont) null;
        field_i = null;
        field_c = null;
        field_f = null;
        field_a = null;
    }

    final void cacheNode(int param0, DualLinkNode param1, long param2) {
        RuntimeException runtimeException = null;
        DualLinkNode var5 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (~this.field_j != param0) {
            this.field_j = this.field_j - 1;
          } else {
            var5 = this.field_h.removeLast(-124);
            var5.unlink(param0 ^ -3);
            var5.unlinkSecondary(-99);
            if (var5 == this.field_b) {
              var5 = this.field_h.removeLast(-98);
              var5.unlink(param0 + 3);
              var5.unlinkSecondary(-109);
            }
          }
          this.field_g.put(param1, param2, false);
          this.field_h.addLast(false, param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_8_0 = runtimeException;
          stackIn_8_1 = new StringBuilder().append("la.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void clearDecodedSpriteScratch(byte param0) {
        ChatHistoryAndClientUi.field_c = null;
        if (param0 > 14) {
          CampaignScoreSubmission.field_w = null;
          SlopeMagnitudeTextureFilter.field_y = (byte[][]) null;
          SpriteOffsetsAndLobbyNotice.field_a = null;
          LobbyLayoutAndPacketState.field_a = null;
          SpriteWidthsAndLobbySetup.field_c = null;
          return;
        }
        FixedCapacityNodeCache.clearDecodedSpriteScratch((byte) 27);
        CampaignScoreSubmission.field_w = null;
        SlopeMagnitudeTextureFilter.field_y = (byte[][]) null;
        SpriteOffsetsAndLobbyNotice.field_a = null;
        LobbyLayoutAndPacketState.field_a = null;
        SpriteWidthsAndLobbySetup.field_c = null;
    }

    FixedCapacityNodeCache(int param0) {
        int var2 = 0;
        this.field_b = new DualLinkNode();
        this.field_h = new DualLinkNodeDeque();
        this.field_j = param0;
        for (var2 = 1; var2 + var2 < param0; var2 = var2 + var2) {
        }
        this.field_g = new IntrusiveNodeHashTable(var2);
    }

    static {
        field_i = new SavedLoginMethod("usename");
        field_c = "Email: ";
    }
}
