/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyTableRow extends LobbyWidget {
    LobbyWidget field_gc;
    long field_Fb;
    LobbyWidget field_Ib;
    int field_Mb;
    LobbyWidget field_fc;
    LobbyWidget field_Nb;
    int field_ic;
    int field_Xb;
    boolean field_dc;
    byte[] field_sc;
    boolean field_Vb;
    long field_Jb;
    boolean field_Yb;
    LobbyWidget field_Qb;
    LobbyWidget field_uc;
    LobbyWidget field_Lb;
    int field_Hb;
    LobbyWidget field_nc;
    int field_jc;
    LobbyWidget field_Sb;
    int field_hc;
    static int field_rc;
    boolean field_Tb;
    LobbyWidget field_tc;
    static LobbyWidget field_cc;
    LobbyWidget[] field_Ob;
    boolean field_lc;
    static LobbyWidget field_vc;
    LobbyWidget field_Rb;
    static String field_bc;
    static String[][] field_qc;
    LobbyWidget field_mc;
    String field_Gb;
    int field_Ub;
    static int field_oc;
    boolean field_Pb;
    LobbyWidget field_Zb;
    String[] field_ec;
    boolean field_ac;
    LobbyWidget field_Wb;
    LobbyWidget field_kc;
    int field_pc;
    static boolean field_Kb;
    LobbyWidget field_Eb;

    final static QuickChatParameterType[] listQuickChatParameterTypes(int param0) {
        if (param0 == 2) {
          return new QuickChatParameterType[]{LobbyNoticeAndLoadingText.field_c, ChessPieceAndFontSupport.field_d, RichTextLayout.field_g, FramedTextWidgetRenderer.field_j, MusicVolumeAndChatState.field_b, ByteArrayPoolSupport.field_g, HorizontalSpriteSlider.field_r, ContactRosterAndTextSupport.field_b, SocketArchiveNetworkClient.field_v, UiWidget.field_m, StartupProgressSupport.field_g, StatefulWidgetRenderer.field_v, ArchiveProvider.field_a, LoginCredentials.field_c};
        }
        return (QuickChatParameterType[]) null;
    }

    final int getLobbyTableId(byte param0) {
        if (param0 >= -74) {
          return 25;
        }
        return (int)this.getSecondaryKey(0);
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_cc = null;
        field_vc = null;
        if (param0 == 0) {
          field_qc = (String[][]) null;
          field_bc = null;
          return;
        }
        field_cc = (LobbyWidget) null;
        field_qc = (String[][]) null;
        field_bc = null;
    }

    LobbyTableRow(int param0) {
        super(0L, (LobbyWidget) null);
        this.field_sc = new byte[param0];
    }

    final boolean sortsBeforeLobbyTable(int param0, LobbyTableRow param1) {
        int stackIn_9_0 = 0;
        int stackIn_15_0 = 0;
        int stackIn_18_0 = 0;
        int stackIn_21_0 = 0;
        int stackIn_26_0 = 0;
        boolean stackIn_29_0 = false;
        boolean stackIn_36_0 = false;
        boolean stackIn_39_0 = false;
        int stackIn_40_1 = 0;
        boolean stackIn_44_0 = false;
        boolean stackIn_49_0 = false;
        int stackIn_56_0 = 0;
        int stackIn_62_0 = 0;
        int stackIn_64_0 = 0;
        boolean stackIn_68_0 = false;
        RuntimeException stackIn_71_0 = null;
        StringBuilder stackIn_71_1 = null;
        String stackIn_72_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        try {
          if (param0 != -7) {
            return true;
          }
          if (!this.field_dc) {
            stackIn_9_0 = (6 == this.field_jc) ? 1 : 0;
          } else {
            stackIn_9_0 = 1;
          }
          var3_int = stackIn_9_0;
          if (!param1.field_dc) {
            stackIn_15_0 = (param1.field_jc == 6) ? 1 : 0;
          } else {
            stackIn_15_0 = 1;
          }
          var4 = stackIn_15_0;
          stackIn_18_0 = (var4 != 0) ? 0 : 1;
          if (stackIn_18_0 == var3_int) {
            stackIn_21_0 = var3_int;
            return stackIn_21_0 != 0;
          }
          if (var3_int == 0) {
            stackIn_26_0 = (param1.field_Pb) ? 0 : 1;
            if (stackIn_26_0 == (this.field_Pb ? 1 : 0)) {
              stackIn_29_0 = this.field_Pb;
              return stackIn_29_0;
            }
            if (this.field_Pb &&
              param1.field_ic != this.field_ic) {
              stackIn_36_0 = !(param1.field_ic <= this.field_ic);
              return stackIn_36_0;
            }
          }
          stackIn_39_0 = this.field_Vb;
          if (param1.field_Vb) {
            stackIn_40_1 = 0;
          } else {
            stackIn_40_1 = 1;
          }
          if ((stackIn_39_0 ? 1 : 0) == stackIn_40_1) {
            stackIn_44_0 = !(this.field_Vb);
            return stackIn_44_0;
          }
          if (!this.field_Vb) {
            stackIn_49_0 = !(this.field_Jb >= param1.field_Jb);
            return stackIn_49_0;
          }
          if (this.field_ac) {
            stackIn_56_0 = 1;
          } else {
            stackIn_56_0 = (2 == this.field_Mb) ? 1 : 0;
          }
          var5 = stackIn_56_0;
          if (!param1.field_ac) {
            stackIn_62_0 = (param1.field_Mb == 2) ? 1 : 0;
          } else {
            stackIn_62_0 = 1;
          }
          var6 = stackIn_62_0;
          if (var6 == var5) {
            stackIn_68_0 = !(this.field_Jb <= param1.field_Jb);
            return stackIn_68_0;
          }
          stackIn_64_0 = var5;
          return stackIn_64_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_71_0 = var3;
          stackIn_71_1 = new StringBuilder().append("ln.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_72_2 = "null";
          } else {
            stackIn_72_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_71_0), ((StringBuilder) (Object) stackIn_71_1).append(stackIn_72_2).append(')').toString());
        }
    }

    final static void markAppletStartupComplete(byte param0) {
        if (param0 != -74) {
          LobbyTableRow.clearDeclaredStaticReferences(-24);
          AccountSessionState.setAppletStartupMarker(ArrayWidgetContainer.getActiveApplet(81), (byte) -12);
          return;
        }
        AccountSessionState.setAppletStartupMarker(ArrayWidgetContainer.getActiveApplet(81), (byte) -12);
    }

    final boolean isTableOutsideSecondaryList(int param0) {
        if (param0 == -23901) {
          return !this.isSecondaryLinked(-4) ? true : false;
        }
        this.field_gc = (LobbyWidget) null;
        return !this.isSecondaryLinked(-4) ? true : false;
    }

    static {
        field_rc = 0;
        field_bc = "<%0> must play 1 more rated game before playing with the current options.";
    }
}
