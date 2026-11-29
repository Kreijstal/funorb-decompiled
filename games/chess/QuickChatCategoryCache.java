/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatCategoryCache {
    private ResourceArchive field_e;
    private WeightedLruCache field_d;
    private ResourceArchive field_b;
    static int field_c;
    static BufferedRandomAccessFile field_a;
    static int field_h;
    static String field_f;
    static LobbyCheckbox field_g;

    final static void processReportPlayerPanel(boolean param0, int param1, int param2) {
        int var3 = 0;
        int var4 = 0;
        int var3Lifetime1;
        int var4Lifetime1;
        if (param2 != 4239) {
          QuickChatCategoryCache.clearStaticReferences((byte) -55);
          if (GzipInflater.field_h != null) {
            var3 = GzipInflater.field_h.pollReportReasonSelection(param0, (byte) -95);
            if (var3 == -2) {
              return;
            }
            if (var3 != -1) {
              var4 = GzipInflater.field_h.isReportMuteSelected(false) ? 1 : 0;
              PlayerReportPacketSupport.writePlayerReportPacket(param1, var4 != 0, GzipInflater.field_h.field_Lb, var3, GzipInflater.field_h.getReportComment(true), 79);
            }
            GzipInflater.field_h = null;
            ContextMenuOverlayState.closeLobbyContextMenu(-393711775);
          }
          return;
        }
        if (GzipInflater.field_h == null) {
          return;
        }
        var3Lifetime1 = GzipInflater.field_h.pollReportReasonSelection(param0, (byte) -95);
        if (var3Lifetime1 != -2) {
          if (var3Lifetime1 != -1) {
            var4Lifetime1 = GzipInflater.field_h.isReportMuteSelected(false) ? 1 : 0;
            PlayerReportPacketSupport.writePlayerReportPacket(param1, var4Lifetime1 != 0, GzipInflater.field_h.field_Lb, var3Lifetime1, GzipInflater.field_h.getReportComment(true), 79);
          }
          GzipInflater.field_h = null;
          ContextMenuOverlayState.closeLobbyContextMenu(-393711775);
        }
    }

    final QuickChatCategoryDefinition getQuickChatCategoryDefinition(int param0, int param1) {
        byte[] var4 = null;
        QuickChatCategoryDefinition var3 = (QuickChatCategoryDefinition) (this.field_d.get((byte) -77, (long)param0));
        if (param1 != 0) {
          return (QuickChatCategoryDefinition) null;
        }
        if (var3 != null) {
          return var3;
        }
        if (param0 >= 32768) {
          var4 = this.field_b.getFile(0, param0 & 32767, 5847);
        } else {
          var4 = this.field_e.getFile(0, param0, 5847);
        }
        QuickChatCategoryDefinition var5 = new QuickChatCategoryDefinition();
        if (var4 != null) {
          var5.decodeQuickChatCategory(new PacketBuffer(var4), param1 ^ 0);
          if (param0 >= 32768) {
            var5.markCategoryLinksGlobal(0);
            this.field_d.put((long)param0, 1, var5);
            return var5;
          }
          this.field_d.put((long)param0, 1, var5);
          return var5;
        }
        if (param0 < 32768) {
          this.field_d.put((long)param0, 1, var5);
          return var5;
        }
        var5.markCategoryLinksGlobal(0);
        this.field_d.put((long)param0, 1, var5);
        return var5;
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = -16 % ((param0 + 18) / 61);
        field_f = null;
        field_g = null;
        field_a = null;
    }

    QuickChatCategoryCache(int param0, ResourceArchive param1, ResourceArchive param2) {
        RuntimeException var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        this.field_d = new WeightedLruCache(64);
        try {
          this.field_e = param1;
          this.field_b = param2;
          if (this.field_e != null) {
            this.field_e.getFileCapacity((byte) -67, 0);
          }
          if (this.field_b == null) {
            return;
          }
          this.field_b.getFileCapacity((byte) -106, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("kj.<init>(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    static {
        field_c = -1;
        field_f = "<%0> is not on your friend list.";
    }
}
