/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseCache {
    private ResourceArchive field_d;
    private ResourceArchive field_e;
    static String field_b;
    private WeightedLruCache field_c;
    static DiskCacheWorker field_a;

    final static void initializeDialogHost(int param0) {
        IncomingPacketSupport.field_c = AudioService.getDefaultWidgetTheme((byte) 35);
        DialogHostState.field_a = new ModalDialogHost();
        InvertTextureOperation.openLoginFormWithOptions(true, (byte) 126, true);
        if (param0 != 1) {
          QuickChatPhraseCache.initializeDialogHost(-55);
        }
    }

    final QuickChatPhrase getPhrase(int param0, int param1) {
        byte[] var4 = null;
        QuickChatPhrase var3 = (QuickChatPhrase) (this.field_c.get(param1 - 32891, (long)param0));
        byte[] var4Lifetime1;
        if (param1 != 32767) {
          this.field_e = (ResourceArchive) null;
          if (var3 != null) {
            return var3;
          }
          if (param0 < 32768) {
            var4 = this.field_d.getFile(1, 100, param0);
          } else {
            var4 = this.field_e.getFile(1, 100, param0 & 32767);
          }
          var3 = new QuickChatPhrase();
          if (var4 == null) {
            if (32768 > param0) {
              this.field_c.put((long)param0, var3, (byte) 116);
              return var3;
            }
            var3.markResponseIdsAsGlobal((byte) -91);
            this.field_c.put((long)param0, var3, (byte) 116);
            return var3;
          }
          var3.decodePhrase(new PacketBuffer(var4), (byte) 38);
          if (32768 <= param0) {
            var3.markResponseIdsAsGlobal((byte) -91);
            this.field_c.put((long)param0, var3, (byte) 116);
            return var3;
          }
          this.field_c.put((long)param0, var3, (byte) 116);
          return var3;
        }
        if (var3 != null) {
          return var3;
        }
        if (param0 < 32768) {
          var4Lifetime1 = this.field_d.getFile(1, 100, param0);
        } else {
          var4Lifetime1 = this.field_e.getFile(1, 100, param0 & 32767);
        }
        QuickChatPhrase var7 = new QuickChatPhrase();
        if (var4Lifetime1 != null) {
          var7.decodePhrase(new PacketBuffer(var4Lifetime1), (byte) 38);
          if (32768 > param0) {
            this.field_c.put((long)param0, var7, (byte) 116);
            return var7;
          }
          var7.markResponseIdsAsGlobal((byte) -91);
          this.field_c.put((long)param0, var7, (byte) 116);
          return var7;
        }
        if (32768 > param0) {
          this.field_c.put((long)param0, var7, (byte) 116);
          return var7;
        }
        var7.markResponseIdsAsGlobal((byte) -91);
        this.field_c.put((long)param0, var7, (byte) 116);
        return var7;
    }

    private QuickChatPhraseCache() throws Throwable {
        throw new Error();
    }

    public static void clearStaticReferences(int param0) {
        if (param0 <= 104) {
          QuickChatPhraseCache.initializeDialogHost(29);
          field_b = null;
          field_a = null;
          return;
        }
        field_b = null;
        field_a = null;
    }

    static {
        field_b = "We closed the connection because the game was left unattended for 20 minutes. Please feel free to reconnect immediately if you are there.";
    }
}
