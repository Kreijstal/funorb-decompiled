/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseRepository {
    static int[] field_e;
    private ResourceArchive field_d;
    static int field_a;
    private ResourceArchive field_b;
    private WeightedLruCache field_c;

    final QuickChatPhraseDefinition getQuickChatPhrase(int param0, int param1) {
        byte[] var4 = null;
        QuickChatPhraseDefinition var3 = (QuickChatPhraseDefinition) (this.field_c.getCachedValue(-70, (long)param0));
        if (var3 != null) {
          return var3;
        }
        if (param0 < 32768) {
          var4 = this.field_b.getFile(5, 1, param0);
        } else {
          var4 = this.field_d.getFile(5, 1, param0 & 32767);
        }
        if (param1 != -19256) {
          return (QuickChatPhraseDefinition) null;
        }
        var3 = new QuickChatPhraseDefinition();
        if (var4 != null) {
          var3.decodeQuickChatPhrase(new PacketBuffer(var4), param1 + 19255);
        }
        if (32768 <= param0) {
          var3.markLinkedQuickChatPhrasesGlobal((byte) -74);
        }
        this.field_c.putCachedValue(true, var3, (long)param0);
        return var3;
    }

    final static RememberedLoginMethod readRememberedLoginMethod(java.applet.Applet param0, int param1) {
        int var4 = 0;
        String var2 = null;
        RuntimeException var2_ref = null;
        RememberedLoginMethod[] var3 = null;
        RememberedLoginMethod var5 = null;
        int var6 = 0;
        java.applet.Applet var7 = null;
        RememberedLoginMethod stackIn_3_0 = null;
        RememberedLoginMethod stackIn_11_0 = null;
        RememberedLoginMethod stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = DungeonAssault.field_K;
        try {
          var2 = DungeonTooltip.getCookieValue("jagex-last-login-method", (byte) 121, param0);
          if (var2 == null) {
            stackIn_3_0 = StableScreenAssets.field_j;
            return stackIn_3_0;
          }
          if (param1 >= -74) {
            var7 = (java.applet.Applet) null;
            QuickChatPhraseRepository.readRememberedLoginMethod((java.applet.Applet) null, 18);
          }
          var3 = FixedPointCosineLookup.listRememberedLoginMethods((byte) 24);
          for (var4 = 0; var4 < var3.length; var4++) {
            var5 = var3[var4];
            if (var5.matchesStoredLoginMethod(var2, 20886)) {
              stackIn_11_0 = var5;
              return stackIn_11_0;
            }
          }
          stackIn_14_0 = StableScreenAssets.field_j;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_17_0 = var2_ref;
          stackIn_17_1 = new StringBuilder().append("gb.A(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        field_e = null;
        if (param0 != 32767) {
          field_a = 79;
        }
    }

    private QuickChatPhraseRepository() throws Throwable {
        throw new Error();
    }

    static {
        field_e = new int[]{10};
    }
}
