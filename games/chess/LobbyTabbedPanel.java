/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyTabbedPanel extends LobbyWidget {
    static String field_Lb;
    private LobbyWidget[] field_Kb;
    static boolean field_Gb;
    static char field_Ib;
    int field_Hb;
    static byte[] field_Jb;
    private LobbyWidget field_Fb;
    private LobbyWidget[] field_Eb;
    static SecondaryNodeHashTable field_Mb;

    final static boolean resetLoginRetryDeadline(boolean param0) {
        TypeZeroEncodedNameCredentials.field_p = param0 ? true : false;
        DequeWidgetContainer.field_E = ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2) + 15000L;
        return StripedProgressWidget.field_Q == 11 ? true : false;
    }

    final static void initializeClientAudioOutputs(MidiPcmStream param0, int param1, MidiPcmStream param2, PlatformTaskDispatcher param3, java.awt.Component param4, boolean param5, byte param6) {
        try {
          AudioOutput.configureAudio(param1, param5, 10);
          AccountNameCheck.field_d = AudioOutput.createOutput(param3, param4, 0, 22050);
          SingleChildWidgetContainer.field_F = AudioOutput.createOutput(param3, param4, 1, 2048);
          SavedRasterState.field_s = new PcmStreamMixer();
          SingleChildWidgetContainer.field_F.setRootStream(SavedRasterState.field_s);
          SpriteGeometry.field_q = param2;
          SpriteGeometry.field_q.setMasterVolume(64 * AudioVolumeAndLobbyText.field_b / 80, (byte) -100);
          AccountNameCheck.field_d.setRootStream(SpriteGeometry.field_q);
          if (param6 > -21) {
            field_Mb = (SecondaryNodeHashTable) null;
          }
          FramedTextWidgetRenderer.field_a = param0;
          FramedTextWidgetRenderer.field_a.setMasterVolume(AlphaWidgetContainer.field_S * 64 / 80, (byte) -100);
          SavedRasterState.field_s.addChildStream(FramedTextWidgetRenderer.field_a);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "d.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ',' + param6 + ')');
        }
    }

    private final void layoutTabsAndContent(int param0, int param1, int param2) {
        LobbyWidget dupTemp$0 = null;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var4Lifetime1;
        var7 = Chess.field_G;
        for (var4 = param0; this.field_Eb.length > var4; var4++) {
          var5 = this.field_M * var4 / this.field_Eb.length;
          var6 = (1 + var4) * this.field_M / this.field_Eb.length;
          this.field_Eb[var4].field_mb = var5;
          this.field_Eb[var4].field_V = 0;
          this.field_Eb[var4].field_M = -var5 + var6;
          this.field_Eb[var4].field_pb = param2;
        }
        this.field_Fb.setWidgetBounds(0, this.field_M, param0 ^ -2147483648, this.field_pb - param2, param2);
        var8 = 0;
        var4Lifetime1 = var8;
        while (var8 < this.field_Kb.length) {
          this.field_Kb[var8].setWidgetBounds(param1, -(2 * param1) + this.field_Fb.field_M, -2147483648, -(param1 * 2) + this.field_Fb.field_pb, param1);
          if (var8 != this.field_Hb) {
            dupTemp$0 = this.field_Kb[var8];
            dupTemp$0.field_mb = dupTemp$0.field_mb + 10000;
          }
          var8++;
        }
    }

    LobbyTabbedPanel(long param0, LobbyWidget param1, String[] param2, LobbyWidget param3, LobbyWidget[] param4, int param5) {
        super(param0, (LobbyWidget) null);
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        LobbyWidget var9 = null;
        int var11 = 0;
        int var8_intLifetime1;
        try {
          this.field_Eb = new LobbyWidget[param2.length];
          this.field_Fb = new LobbyWidget(0L, param3);
          this.field_Kb = param4;
          for (var8_int = 0; var8_int < param2.length; var8_int++) {
            var9 = new LobbyWidget(0L, param1);
            var9.field_db = param2[var8_int];
            this.field_Eb[var8_int] = var9;
            this.addChildWidget((byte) 124, var9);
          }
          this.addChildWidget((byte) 127, this.field_Fb);
          var11 = 0;
          var8_intLifetime1 = var11;
          while (param4.length > var11) {
            this.field_Fb.addChildWidget((byte) 126, param4[var11]);
            var11++;
          }
          this.field_Hb = param5;
          this.field_Eb[param5].field_gb = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_11_0 = var8;
          stackIn_11_1 = new StringBuilder().append("d.<init>(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param3 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',');
          if (param4 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param5).append(')').toString());
        }
    }

    final void processTabSelection(byte param0) {
        int var2 = 0;
        LobbyWidget dupTemp$0 = null;
        LobbyWidget dupTemp$1 = null;
        int var3;
        java.awt.Component var4;
        var3 = Chess.field_G;
        for (var2 = 0; this.field_Eb.length > var2; var2++) {
          if (~this.field_Hb != ~var2 &&
            this.field_Eb[var2].field_L != 0) {
            this.field_Eb[this.field_Hb].field_gb = false;
            dupTemp$0 = this.field_Kb[this.field_Hb];
            dupTemp$0.field_mb = dupTemp$0.field_mb + 10000;
            this.field_Hb = var2;
            this.field_Eb[var2].field_gb = true;
            dupTemp$1 = this.field_Kb[var2];
            dupTemp$1.field_mb = dupTemp$1.field_mb - 10000;
          }
        }
        if (param0 != 109) {
          var4 = (java.awt.Component) null;
          LobbyTabbedPanel.initializeClientAudioOutputs((MidiPcmStream) null, -126, (MidiPcmStream) null, (PlatformTaskDispatcher) null, (java.awt.Component) null, false, (byte) 69);
        }
    }

    final static void compactMeshFaceDepthBuckets(int param0) {
        int var2 = 0;
        int var1_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var4 = Chess.field_G;
        try {
          if (param0 != 465918340) {
            field_Ib = '\001';
          }
          var1_int = FullscreenStatusDialog.field_eb[0];
          for (var2 = 1; var2 < FullscreenStatusDialog.field_eb.length; var2++) {
            var3 = FullscreenStatusDialog.field_eb[var2];
            ArrayBlockSupport.copyIntRange(ContactListRow.field_Hb, var2 << 4, ContactListRow.field_Hb, var1_int, var3);
            var1_int = var1_int + var3;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1), "d.B(" + param0 + ')');
        }
    }

    final static void appendUniqueChatMessage(byte param0, LobbyChatMessage param1) {
        int var2_int = 0;
        LobbyChatMessage var3 = null;
        int var4 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var2_intLifetime1;
        var4 = Chess.field_G;
        try {
          if (param1.field_n == null) {
            return;
          }
          if (0 != param1.field_e ||
            param1.field_q != 0) {
            for (var2_int = 0; var2_int < LobbyChatMenuState.field_c; var2_int++) {
              var3 = NodeHashTableIterator.field_i[var2_int];
              if (var3.field_k == 2 &&
                param1.field_e == var3.field_e &&
                var3.field_q == param1.field_q) {
                return;
              }
            }
          }
          if (param1.field_l != null) {
            LobbyRosterAndInterfaceSupport.field_i = param1.field_l;
            FullscreenFocusCanvas.field_f = param1.field_m;
            WeightedLruCache.field_b = param1.field_i;
            BufferedSocket.field_s = param1.field_k;
          }
          var2_intLifetime1 = 79 / ((92 - param0) / 33);
          GrowableIntArray.appendBoundedChatHistory((byte) 90, param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_21_0 = var2;
          stackIn_21_1 = new StringBuilder().append("d.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        int var1 = -83 % ((-59 - param0) / 40);
        field_Jb = null;
        field_Lb = null;
        field_Mb = null;
    }

    final void setTabbedPanelBounds(byte param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        int var8 = -14 / ((param0 + 10) / 47);
        this.field_V = param1;
        this.field_M = param2;
        this.field_pb = param6;
        this.field_mb = param3;
        this.layoutTabsAndContent(0, param4, param5);
    }

    static {
        field_Lb = "Add name";
    }
}
