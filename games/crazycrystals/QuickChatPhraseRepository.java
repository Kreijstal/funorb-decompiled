/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseRepository {
    private ResourceArchive field_a;
    private ResourceArchive field_c;
    static String field_e;
    private WeightedLruCache field_d;
    static int field_b;

    final static void popRasterState(int param0) {
        RasterStateSnapshot var1 = (RasterStateSnapshot) (TextLinkRenderer.field_a.removeLast(-125));
        if (var1 == null) {
          throw new IllegalStateException();
        }
        SoftwareRasterizer.setRasterBuffer(var1.field_k, var1.field_g, var1.field_m);
        SoftwareRasterizer.setClip(var1.field_f, var1.field_l, var1.field_o, var1.field_j);
        var1.field_k = null;
        if (param0 == 1) {
          IntrusiveDeque.field_e.addLast(0, var1);
          return;
        }
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        if (param0 != 31039) {
          field_e = (String) null;
        }
    }

    private QuickChatPhraseRepository() throws Throwable {
        throw new Error();
    }

    final QuickChatPhrase getQuickChatPhraseDefinition(int param0, int param1) {
        byte[] var4 = null;
        QuickChatPhrase var3 = (QuickChatPhrase) (this.field_d.getAndRefreshRecency(101, (long)param1));
        if (var3 != null) {
          return var3;
        }
        if (param1 < 32768) {
          var4 = this.field_c.getFile(param1, 0, 1);
        } else {
          var4 = this.field_a.getFile(32767 & param1, 0, 1);
        }
        QuickChatPhrase var5 = new QuickChatPhrase();
        if (var4 != null) {
          var5.decodePhrase(new PacketBuffer(var4), (byte) 48);
          if (param0 > 21) {
            if (param1 < 32768) {
              this.field_d.putWeighted(var5, 1, (long)param1);
              return var5;
            }
            var5.markResponseIdsAsGlobal((byte) -90);
            this.field_d.putWeighted(var5, 1, (long)param1);
            return var5;
          }
          this.field_d = (WeightedLruCache) null;
          if (param1 >= 32768) {
            var5.markResponseIdsAsGlobal((byte) -90);
            this.field_d.putWeighted(var5, 1, (long)param1);
            return var5;
          }
          this.field_d.putWeighted(var5, 1, (long)param1);
          return var5;
        }
        if (param0 <= 21) {
          this.field_d = (WeightedLruCache) null;
          if (param1 < 32768) {
            this.field_d.putWeighted(var5, 1, (long)param1);
            return var5;
          }
          var5.markResponseIdsAsGlobal((byte) -90);
          this.field_d.putWeighted(var5, 1, (long)param1);
          return var5;
        }
        if (param1 < 32768) {
          this.field_d.putWeighted(var5, 1, (long)param1);
          return var5;
        }
        var5.markResponseIdsAsGlobal((byte) -90);
        this.field_d.putWeighted(var5, 1, (long)param1);
        return var5;
    }

    static {
        field_e = "Level <%0> of <%1>";
    }
}
