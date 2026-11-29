/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextHotspotBounds extends IntrusiveNode {
    int field_i;
    int field_j;
    int field_l;
    static IntrusiveDeque field_r;
    static String field_p;
    TextHotspotBounds field_q;
    int field_m;
    int field_n;
    static String field_k;
    static RgbSprite field_o;

    final static void saveRasterStateAndIntersectClip(byte param0, int param1, int param2, int param3, int param4) {
        IntrusiveDequeCursor.saveCurrentRasterState(param0 - 7);
        SoftwareRasterizer.intersectClip(param2, param4, param1, param3);
        if (param0 != -52) {
          TextHotspotBounds.clearRasterSupportReferences((byte) -106);
        }
    }

    public static void clearRasterSupportReferences(byte param0) {
        field_p = null;
        field_o = null;
        field_k = null;
        if (param0 == 27) {
          field_r = null;
          return;
        }
        TextHotspotBounds.saveRasterStateAndIntersectClip((byte) -97, -115, -108, -36, -108);
        field_r = null;
    }

    TextHotspotBounds(int param0, int param1, int param2, int param3, int param4) {
        this.field_j = param2;
        this.field_l = param4;
        this.field_i = param1;
        this.field_m = param0;
        this.field_n = param3;
    }

    final static WidgetTheme getDefaultWidgetTheme(byte param0) {
        if (null == HighscoreTableRequest.field_n) {
          HighscoreTableRequest.field_n = new WidgetTheme();
          HighscoreTableRequest.field_n.initializeWidgetStyles(LoginTimingState.field_e, true);
          HighscoreTableRequest.field_n.field_a = AccountDialogState.field_c;
          HighscoreTableRequest.field_n.field_b = 7697781;
          HighscoreTableRequest.field_n.field_k = 14;
          HighscoreTableRequest.field_n.field_e = 0;
          HighscoreTableRequest.field_n.field_j = 4;
          HighscoreTableRequest.field_n.field_f = 2763306;
          HighscoreTableRequest.field_n.field_r = 5;
          HighscoreTableRequest.field_n.field_c = 6;
        }
        if (param0 == 105) {
          return HighscoreTableRequest.field_n;
        }
        TextHotspotBounds.saveRasterStateAndIntersectClip((byte) 126, -126, -98, 103, -72);
        return HighscoreTableRequest.field_n;
    }

    final static void changeMusicTrack(byte param0, int param1, boolean param2, MusicTrack param3) {
        Object var4 = null;
        RuntimeException var4_ref = null;
        Throwable var5 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          if (param0 != 12) {
            TextHotspotBounds.saveRasterStateAndIntersectClip((byte) 55, -95, -74, 14, 24);
          }
          if (null != ClientShutdownSupport.field_b) {
            WidgetTheme.switchMusicTrack(param2, 1048576, (byte) 102, param3, param1);
          }
          if (DebouncedFieldValidator.field_h == null) {
            return;
          }
          var4 = ModalDialog.field_J;
          synchronized (var4) {
            DebouncedFieldValidator.field_h.setChannelGain(param1, true, -1);
            if (param3 == AccountRequestState.field_b) {
              return;
            }
            DebouncedFieldValidator.field_h.stopPlayback(-398);
            ModalDialog.field_J.flushAndMarkDrainCheck();
            AccountRequestState.field_b = param3;
            if (AccountRequestState.field_b != null) {
              DebouncedFieldValidator.field_h.playTrack(param2, 68, AccountRequestState.field_b);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_20_0 = var4_ref;
          stackIn_20_1 = new StringBuilder().append("mi.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    static {
        field_p = "Loading music";
        field_k = "Back";
        field_r = new IntrusiveDeque();
    }
}
