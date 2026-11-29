/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReflectionCheckRequest extends IntrusiveNode {
    PlatformTask[] field_u;
    static int field_n;
    static String field_k;
    int field_t;
    int[] field_v;
    PlatformTask[] field_w;
    static boolean field_j;
    static int field_p;
    int[] field_o;
    int[] field_q;
    byte[][][] field_r;
    int field_l;
    static int field_x;
    static String field_s;
    static ResourceArchive field_m;

    final static LobbyWidget getLobbyIgnoreListContent(byte param0) {
        if (param0 != 70) {
          return (LobbyWidget) null;
        }
        return ClientErrorAndIgnoreListSupport.field_d.field_Fb;
    }

    final static void snapshotPointerInput(boolean param0) {
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        var1 = ContentTransitionDialog.field_cb;
        synchronized (var1) {
          ChatColorAndFrameSupport.field_f = CheckboxWidgetRenderer.field_l;
          LobbyChatMenuState.field_a = LobbyChatMenuState.field_a + 1;
          BufferedSocket.field_k = IntrusiveNode.field_b;
          if (!param0) {
            ReflectionCheckRequest.clearStaticReferences(true);
          }
          ClientAudioAndRenderSupport.field_b = VertexNormalAccumulator.field_b;
          AlphaWidgetContainer.field_O = ChatAndFontSupport.field_d;
          ChatAndFontSupport.field_d = false;
          QuickChatCacheSupport.field_d = IterableNodeHashTable.field_g;
          TextHotspotBounds.field_m = TextLayout.field_b;
          StartupProgressSupport.field_f = LobbyScrollbar.field_Eb;
          IterableNodeHashTable.field_g = 0;
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_s = null;
        field_m = null;
        field_k = null;
        if (!param0) {
          field_s = (String) null;
        }
    }

    final static boolean openQuickChatPhraseMenu(int[] param0, long param1, int param2, String param3, byte param4) {
        QuickChatMenu var6 = null;
        RuntimeException var6_ref = null;
        String var7 = null;
        CharSequence var8 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!EncodedNameLoginCredentials.canOpenQuickChatOptions(param2, (byte) -43, param3, param1, param0)) {
            return false;
          }
          if (1 == param2) {
            param2 = 0;
          }
          if (param4 <= 99) {
            var7 = (String) null;
            ReflectionCheckRequest.openQuickChatPhraseMenu((int[]) null, -126L, 111, (String) null, (byte) 60);
          }
          ChatAndSpriteState.field_g = param2;
          FullscreenNoticeType.field_c = param3;
          var8 = (CharSequence) ((Object) param3);
          PasswordLoginCredentials.field_f = DualLinkDeque.normalizeDisplayName(var8, -2);
          TextHotspotBounds.field_p = param1;
          var6 = QuickChatMenuSupport.buildQuickChatPhraseMenu(AccountAndContactSupport.field_d, param0, AwtRasterBuffer.field_g, NamedSpriteAndAccountUiSupport.field_c, 13911);
          LeaderboardQuery.showQuickChatMenu((byte) -18, var6);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_12_0 = var6_ref;
          stackIn_12_1 = new StringBuilder().append("fl.D(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param4).append(')').toString());
        }
    }

    ReflectionCheckRequest() {
    }

    static {
        field_k = "Start Game";
        field_j = true;
        field_x = 0;
        field_s = "Solicitation";
    }
}
