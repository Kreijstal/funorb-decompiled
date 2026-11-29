/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseLoader {
    static String field_g;
    static boolean field_c;
    static ResourceArchive field_a;
    private ResourceArchive field_d;
    static ProjectileAndImpactEffect[] field_b;
    private ResourceArchive field_f;
    private WeightedObjectCache field_e;

    final static boolean checkGameReconnectWindow(int param0) {
        if (param0 < 74) {
          field_a = (ResourceArchive) null;
        }
        return DefaultTextWidgetRenderer.startReconnectWindow(-4);
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != 31) {
          return;
        }
        field_a = null;
        field_g = null;
        field_b = null;
    }

    final static boolean isFirstReflectionCheckReady(int param0) {
        int var2 = 0;
        PendingReflectionCheck var1 = null;
        RuntimeException var1_ref = null;
        int var3 = 0;
        PendingReflectionCheck var4 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = stellarshard.field_B;
        try {
          var4 = (PendingReflectionCheck) (ReflectionCheckQueue.field_c.beginForward(-124));
          var1 = var4;
          if (var1 == null) {
            return false;
          }
          if (param0 != 1816) {
            return false;
          }
          for (var2 = 0; var2 < var1.field_s; var2++) {
            if (null != var4.field_r[var2] &&
              0 == var4.field_r[var2].status) {
              return false;
            }
            if (null != var4.field_q[var2] &&
              var4.field_q[var2].status == 0) {
              return false;
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var1_ref), "wk.D(" + param0 + ')');
        }
    }

    final QuickChatPhrase getQuickChatPhrase(int param0, int param1) {
        byte[] var4 = null;
        QuickChatPhrase var3 = (QuickChatPhrase) (this.field_e.get((long)param1, (byte) 58));
        if (var3 != null) {
          return var3;
        }
        if (param1 < 32768) {
          var4 = this.field_f.getFile(param1, 16, 1);
        } else {
          var4 = this.field_d.getFile(32767 & param1, 16, 1);
        }
        var3 = new QuickChatPhrase();
        if (var4 != null) {
          var3.decodeQuickChatPhrase(new PacketBuffer(var4), 745);
        }
        if (param1 >= 32768) {
          var3.markResponsesAsGlobal(20865);
        }
        this.field_e.put(var3, (long)param1, -22424);
        if (param0 != 32767) {
          field_a = (ResourceArchive) null;
        }
        return var3;
    }

    private QuickChatPhraseLoader() throws Throwable {
        throw new Error();
    }

    static {
        field_c = false;
        field_b = new ProjectileAndImpactEffect[3000];
        field_g = "Please wait for high scores";
    }
}
