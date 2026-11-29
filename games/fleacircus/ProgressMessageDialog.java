/*
 * Decompiled by CFR-JS 0.4.0.
 */
class ProgressMessageDialog extends ContentTransitionDialog implements WidgetActivationListener {
    private StripedProgressWidget field_lb;
    static int[] field_ob;
    private boolean field_mb;
    static java.awt.Image field_kb;
    private boolean field_rb;
    private boolean field_nb;
    private BitmapFont field_qb;
    private boolean field_pb;

    final void closeDialog(int param0) {
        if (!this.field_G) {
          return;
        }
        if (param0 != -22645) {
          return;
        }
        this.field_G = false;
        if (this.field_pb) {
          ReconnectDialogSupport.showReconnectLoginDialog((byte) -6);
        } else {
          if (this.field_mb) {
            LoginFormSupport.returnToLoginForm(param0 + 22645);
          }
        }
    }

    final void showResult(byte param0, int param1, String param2) {
        boolean stackIn_7_1 = false;
        DialogMessagePane stackIn_12_0 = null;
        String stackIn_13_1 = null;
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        int var5 = 0;
        String var6 = null;
        DialogMessagePane var7 = null;
        var5 = fleas.field_A ? 1 : 0;
        try {
          if (this.field_rb) {
            return;
          }
          this.field_rb = true;
          stackIn_7_1 = (param1 == 256);
          this.field_nb = stackIn_7_1;
          this.field_lb.setColours((byte) 105, 4210752, 8405024);
          var7 = new DialogMessagePane(this, this.field_qb, param2);
          if (param1 != 5) {
            if (param1 == 256) {
              var7.addListenerButton((WidgetEventListener) (this), true, RasterStateSnapshot.field_o);
            } else {
              stackIn_12_0 = var7;
              if (this.field_pb) {
                stackIn_13_1 = RasterStateSnapshot.field_o;
              } else {
                stackIn_13_1 = TextHotspotBounds.field_k;
              }
              ((DialogMessagePane) (Object) stackIn_12_0).addActionButton(stackIn_13_1, -23493, -1);
            }
          } else {
            var7.addActionButton(DelegatingCanvas.field_c, -23493, 11);
            var7.addActionButton(CheckboxWidget.field_K, -23493, 17);
          }
          if (param1 != 3) {
            if (4 == param1) {
              var7.addActionButton(LoginCredentialType.field_e, -23493, 8);
            } else {
              if (param1 == 6) {
                var7.addActionButton(WeightedCacheEntry.field_s, -23493, 9);
              } else {
                if (9 == param1) {
                  var7.addListenerButton((WidgetEventListener) (this), true, FullscreenNoticeType.field_d);
                }
              }
            }
          } else {
            var7.addActionButton(DialogMessagePane.field_N, -23493, 7);
          }
          this.replaceContent(var7, 26034);
          if (param0 > -2) {
            var6 = (String) null;
            this.showResult((byte) 83, 85, (String) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_28_0 = var4;
          stackIn_28_1 = new StringBuilder().append("bd.MB(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_ob = null;
        if (param0 != 127) {
          ProgressMessageDialog.clearDeclaredStaticReferences((byte) 53);
        }
        field_kb = null;
    }

    ProgressMessageDialog(ModalDialogHost param0, BitmapFont param1, String param2, boolean param3, boolean param4) {
        super(param0, new DialogMessagePane((ProgressMessageDialog) null, param1, param2), 77, 10, 10);
        try {
          this.field_qb = param1;
          this.field_pb = param3 ? true : false;
          this.field_mb = param4 ? true : false;
          this.field_nb = false;
          this.field_rb = false;
          this.field_lb = new StripedProgressWidget(13, 50, 274, 30, 15, 2113632, 4210752);
          this.field_lb.field_H = true;
          this.addChild((UiComponent) (this.field_lb), (byte) -97);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "bd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static void handleHighscoreResponsePacket(int param0) {
        int var8_int = 0;
        String[][] dupTemp$0 = null;
        long[][] dupTemp$1 = null;
        int[][] dupTemp$2 = null;
        int var19 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        int incrementValue$5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        HighscoreTableRequest var4 = null;
        long var4_long = 0L;
        int var5 = 0;
        int var6 = 0;
        HighscoreSubmission var6_ref_bh = null;
        int var7 = 0;
        String[][] var8 = null;
        String[][] var9 = null;
        long[][] var10 = null;
        int[][] var11 = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var20 = 0;
        String var21 = null;
        long var22 = 0L;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        BitPacketBuffer var28 = null;
        int var25Lifetime1;
        int var25Lifetime2;
        var26 = fleas.field_A ? 1 : 0;
        try {
          var28 = AccountRequestState.field_a;
          var2 = var28.readUnsignedByte(false);
          if (0 == var2) {
            var3 = var28.readUnsignedShort((byte) 108);
            var4 = (HighscoreTableRequest) (ResizableModalDialog.field_S.beginForward((byte) 47));
            while (var4 != null) {
              if (~var3 != ~var4.field_k) {
                var4 = (HighscoreTableRequest) (ResizableModalDialog.field_S.nextForward((byte) -105));
                continue;
              }
              break;
            }
            if (var4 == null) {
              BufferedRandomAccessFile.closeGameSocket(param0 ^ 13077);
              return;
            }
            var5 = var28.readUnsignedByte(false);
            if (0 != var5) {
              var6 = var4.field_q;
              MusicPatchEnvelope.field_n[0].field_b = PlayerDisplayNameState.field_e;
              MusicPatchEnvelope.field_n[0].field_e = null;
              MusicPatchEnvelope.field_n[0].field_i = false;
              var7 = var4.field_t;
              for (var8_int = 1; var8_int < var5; var8_int++) {
                MusicPatchEnvelope.field_n[var8_int].field_b = var28.readString(0);
                MusicPatchEnvelope.field_n[var8_int].field_i = false;
                if (var28.readUnsignedByte(false) == 1) {
                  MusicPatchEnvelope.field_n[var8_int].field_e = var28.readString(param0 + 24021);
                } else {
                  MusicPatchEnvelope.field_n[var8_int].field_e = null;
                }
              }
              dupTemp$0 = new String[3][var6];
              var4.field_i = dupTemp$0;
              var8 = dupTemp$0;
              var9 = new String[3][var6];
              dupTemp$1 = new long[3][var6];
              var4.field_u = dupTemp$1;
              var10 = dupTemp$1;
              dupTemp$2 = new int[3][var6 * var7];
              var4.field_p = dupTemp$2;
              var11 = dupTemp$2;
              var12 = 0;
              var13 = 0;
              var14 = 0;
              var15 = 0;
              var16 = 0;
              var17 = 0;
              var18 = var28.readUnsignedByte(false);
              if (0 < var18) {
                for (var19 = 0; var19 < var18; var19++) {
                  var20 = var28.readUnsignedByte(false);
                  var21 = MusicPatchEnvelope.field_n[var20].field_b;
                  var22 = var28.readLong(-103);
                  var24 = var28.position;
                  if (var19 < var6) {
                    var8[0][var12] = var21;
                    var9[0][var12] = MusicPatchEnvelope.field_n[var20].field_e;
                    var10[0][var12] = var22;
                    var12++;
                    for (var25 = 0; var7 > var25; var25++) {
                      incrementValue$3 = var15;
                      var15++;
                      var11[0][incrementValue$3] = var28.readInt((byte) 127);
                    }
                  }
                  if (var21 != null &&
                    SoundCache.matchesLocalDisplayName(var21, (byte) 7)) {
                    var8[1][var13] = PlayerDisplayNameState.field_e;
                    var9[1][var13] = null;
                    var10[1][var13] = var22;
                    var13++;
                    var28.position = var24;
                    for (var25Lifetime1 = 0; var25Lifetime1 < var7; var25Lifetime1++) {
                      incrementValue$4 = var16;
                      var16++;
                      var11[1][incrementValue$4] = var28.readInt((byte) -31);
                    }
                  }
                  if (var14 < var6 &&
                    !MusicPatchEnvelope.field_n[var20].field_i) {
                    MusicPatchEnvelope.field_n[var20].field_i = true;
                    var8[2][var14] = var21;
                    var9[2][var14] = MusicPatchEnvelope.field_n[var20].field_e;
                    var10[2][var14] = var22;
                    var14++;
                    var28.position = var24;
                    for (var25Lifetime2 = 0; var25Lifetime2 < var7; var25Lifetime2++) {
                      incrementValue$5 = var17;
                      var17++;
                      var11[2][incrementValue$5] = var28.readInt((byte) 123);
                    }
                  }
                }
              }
            }
            var4.field_l = true;
            var4.unlink(param0 + 24020);
          } else if (var2 == 1) {
            var3 = var28.readUnsignedShort((byte) -53);
            var4_long = var28.readLong(-102);
            var6_ref_bh = (HighscoreSubmission) (MenuControl.field_j.beginForward((byte) 47));
            while (var6_ref_bh != null) {
              if (~var3 != ~var6_ref_bh.field_s) {
                var6_ref_bh = (HighscoreSubmission) (MenuControl.field_j.nextForward((byte) -105));
                continue;
              }
              break;
            }
            if (var6_ref_bh == null) {
              BufferedRandomAccessFile.closeGameSocket(param0 ^ 13077);
              return;
            }
            var6_ref_bh.field_k = var4_long;
            var6_ref_bh.unlink(-1);
          } else {
            OutgoingPacketState.reportClientError("HS1: " + AccountCreationStage.formatPacketDiagnostic(true), (Throwable) null, 0);
            BufferedRandomAccessFile.closeGameSocket(-28354);
          }
          if (param0 != -24021) {
            ProgressMessageDialog.handleHighscoreResponsePacket(-33);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var1), "bd.KB(" + param0 + ')');
        }
    }

    final void showConnectionFailure(boolean param0) {
        if (!param0) {
          this.field_rb = false;
        }
        this.field_lb.setColours((byte) 92, 4210752, 2121792);
        DialogMessagePane var2 = new DialogMessagePane(this, this.field_qb, RecentAwardUnlock.field_m);
        var2.addActionButton(SecondaryNodeDequeIterator.field_f, -23493, 15);
        this.replaceContent(var2, 26034);
    }

    public void onWidgetActivated(int param0, int param1, int param2, int param3, InteractiveWidget param4) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          if (!this.field_nb) {
            FleaPositionState.openAppletRelativeUrl("tochangedisplayname.ws", BoundedRandomAccessFile.getApplet((byte) -72), 0);
          } else {
            CachedArchiveSource.queueAccountInterfaceAction((byte) -105, 3);
            this.closeDialog(-22645);
          }
          if (param3 != 248) {
            this.field_lb = (StripedProgressWidget) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_8_0 = var6;
          stackIn_8_1 = new StringBuilder().append("bd.JA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final boolean handleKey(int param0, int param1, UiComponent param2, char param3) {
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (13 == param1) {
            this.closeDialog(-22645);
            return true;
          }
          if (param0 != -2) {
            field_kb = (java.awt.Image) null;
          }
          stackIn_6_0 = super.handleKey(-2, param1, param2, param3);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("bd.N(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
    }
}
