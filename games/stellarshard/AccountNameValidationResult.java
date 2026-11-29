/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameValidationResult {
    private boolean field_d;
    private String field_a;
    static String field_e;
    static Sprite field_b;
    private boolean field_c;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        int var1 = 126 / ((-80 - param0) / 46);
        field_e = null;
    }

    final static void showLoginDialogWithCredentials(int param0, String param1, boolean param2, String param3) {
        try {
          FullscreenFocusCanvas.field_a = param3;
          AccountValidationStatus.field_c = param1;
          WhirlpoolHasher.showLoginProgressDialog(param2, 12757, NameSuggestionsPanel.field_H);
          if (param0 != 12) {
            String var5 = (String) null;
            AccountNameValidationResult.showLoginDialogWithCredentials(20, (String) null, true, (String) null);
          }
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "bk.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static void writeUpdateServerHandshake(int param0, boolean param1, int param2, PacketBuffer param3, int param4) {
        try {
          param3.writeByte(param1, 12);
          param3.writeShort(17, -117);
          param3.writeShort(param0, -123);
          param3.writeShort(param2, -117);
          param3.writeByte(false, param4);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "bk.F(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    final void setValidationResponse(boolean param0, boolean param1) {
        this.field_d = param0 ? true : false;
        this.field_c = param1 ? true : false;
    }

    final boolean isNameAvailable(int param0) {
        if (param0 != 17) {
          this.field_c = true;
          return this.field_d;
        }
        return this.field_d;
    }

    final String getRequestedName(int param0) {
        if (param0 >= -106) {
          return (String) null;
        }
        return this.field_a;
    }

    final static PendingRankingTableRequest getOrRequestRankingTable(int param0, int param1, int param2, int param3, int param4) {
        int var6 = stellarshard.field_B;
        PendingRankingTableRequest var5 = (PendingRankingTableRequest) (DefaultTextWidgetRenderer.field_g.beginForward(param3 - 133));
        while (var5 != null) {
          if (~var5.field_t == ~param4) {
            return var5;
          }
          var5 = (PendingRankingTableRequest) (DefaultTextWidgetRenderer.field_g.nextForward((byte) 102));
        }
        if (param3 == 17) {
          var5 = new PendingRankingTableRequest();
          var5.field_r = param2;
          var5.field_q = param1;
          var5.field_t = param4;
          DefaultTextWidgetRenderer.field_g.addLast(param3 ^ -69, var5);
          RichTextLayout.writeRankingTableRequestPacket(param0, var5, 31);
          return var5;
        }
        return (PendingRankingTableRequest) null;
    }

    final boolean hasValidationResponse(boolean param0) {
        if (!param0) {
          return false;
        }
        return this.field_c;
    }

    AccountNameValidationResult(String param0) {
        this.field_d = false;
        this.field_c = false;
        try {
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "bk.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = "Back";
    }
}
