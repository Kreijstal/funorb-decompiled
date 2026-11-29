/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MarkerSliderPainter implements ComponentLayout {
    static String field_e;
    private int field_j;
    private int field_b;
    private int field_h;
    static ResourceArchive field_f;
    static int field_g;
    private int field_l;
    static String field_d;
    private int field_i;
    private int field_m;
    static int field_k;
    private BitmapFont field_c;
    static int[][] field_a;

    public final void paintWidget(int param0, int param1, boolean param2, UiComponent param3, int param4) {
        UiComponent stackIn_5_0 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        MarkerSlider var6 = null;
        RuntimeException var6_ref = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = fleas.field_A ? 1 : 0;
        try {
          if (param3 instanceof MarkerSlider) {
            stackIn_5_0 = (UiComponent) (param3);
          } else {
            stackIn_5_0 = null;
          }
          var6 = (MarkerSlider) (stackIn_5_0);
          if (var6 == null) {
          }
          if (param0 > -36) {
            this.field_l = -111;
          }
          SoftwareRasterizer.fillRectangle(param3.field_y + param1, param3.field_z + param4, param3.field_u, param3.field_j, this.field_h);
          var7 = param3.field_u - var6.field_M * 2;
          var8 = param1 + (param3.field_y + var6.field_M);
          var9 = var6.field_P + param4 + param3.field_z;
          SoftwareRasterizer.drawLine(var8, var9, var8 + var7, var9, this.field_l);
          var10 = -1 + var6.getMarkerCount(119);
          while (var10 >= 0) {
            SoftwareRasterizer.fillCircle(var7 * var6.getMarkerValue(var10, 100) / var6.getScaleMaximum((byte) 9) + var8, var9, this.field_b, this.field_j);
            var10--;
            if (var11 != 0) {
              return;
            }
          }
          if (null != this.field_c) {
            this.field_c.drawCentred(var6.field_i, var8 + var7 / 2, var6.field_P + (this.field_c.field_N + var9), this.field_i, this.field_m);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_22_0 = var6_ref;
          stackIn_22_1 = new StringBuilder().append("ib.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param4).append(')').toString());
        }
    }

    final static void applyNoticeThemeAndEnterFullscreen(int param0, int param1, BitmapFont param2, RgbSprite[] param3, RgbSprite[] param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12, boolean param13, BitmapFont param14) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          TintedButtonPainter.configureNoticeThemeFromSprites(param3, param12, param14, param8, param6, true, param7, param5, param2, param0, param10, AlternateUsernameLoginCredentials.field_n, ClientNoticeContent.field_c, 0, param9, 480, (RgbSprite[]) null, param4, param11, param1, IndexedSpriteState.field_j);
          IterableNodeHashTable.enterFullscreenMode(param13, (byte) -74);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("ib.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param4 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',').append(param12).append(',').append(param13).append(',');
          if (param14 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    final static void handleContactListUpdate(int param0) {
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        int stackIn_11_0 = 0;
        boolean stackIn_46_0 = false;
        int stackIn_56_0 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_45_0;
        BitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        Object var3 = null;
        int var3_int = 0;
        String var4_ref_String = null;
        int var4 = 0;
        String var5 = null;
        ContactEntry var5_ref = null;
        ContactEntry var6 = null;
        String var6_ref = null;
        ContactEntry var7 = null;
        String var7_ref = null;
        int var8 = 0;
        Object var3Lifetime1;
        String var4_ref_StringLifetime1;
        var8 = fleas.field_A ? 1 : 0;
        try {
          var1 = AccountRequestState.field_a;
          var2 = var1.readUnsignedByte(false);
          if (var2 == 0) {
            if (null == LoginCredentials.field_c) {
              LoginCredentials.field_c = new SecondaryNodeHashTable(128);
              NameSuggestionsPanel.field_I = 0;
            }
            stackIn_11_0 = (var1.readUnsignedByte(false) != 1) ? 0 : 1;
            var3_int = stackIn_11_0;
            var4_ref_String = var1.readString(0);
            if (var3_int != 0) {
              var1.readString(0);
            }
            var5_ref = FullscreenFocusCanvas.findIgnoredContactByName(var4_ref_String, (byte) -47);
            var6_ref = var1.readString(0);
            var7_ref = AppletCookieSupport.normalizeAccountName(-109, (CharSequence) ((Object) var4_ref_String));
            if (null == var7_ref) {
              var7_ref = var4_ref_String;
            }
            if (null == var5_ref) {
              var5_ref = FullscreenFocusCanvas.findIgnoredContactByName(var6_ref, (byte) 93);
              if (var5_ref != null) {
                LoginCredentials.field_c.put(var5_ref, -1, (long)var7_ref.hashCode());
              }
            }
            if (var5_ref == null) {
              var5_ref = new ContactEntry();
              LoginCredentials.field_c.put(var5_ref, -1, (long)var7_ref.hashCode());
              fieldTemp$1 = NameSuggestionsPanel.field_I;
              NameSuggestionsPanel.field_I = NameSuggestionsPanel.field_I + 1;
              var5_ref.field_mb = fieldTemp$1;
              AwardServiceSupport.field_e.addLast(false, var5_ref);
            }
            var5_ref.field_jb = var4_ref_String;
            return;
          }
          if (var2 != 1) {
            if (var2 == 2) {
              if (AccountDialogState.field_i == 1) {
                AccountDialogState.field_i = 2;
              }
              return;
            }
            if (var2 == 3) {
              if (AccountDialogState.field_i == 2) {
                AccountDialogState.field_i = 1;
              }
              return;
            }
            if (4 != var2) {
              if (param0 > -94) {
                field_f = (ResourceArchive) null;
              }
              OutgoingPacketState.reportClientError("F1: " + AccountCreationStage.formatPacketDiagnostic(true), (Throwable) null, 0);
              BufferedRandomAccessFile.closeGameSocket(-28354);
              return;
            }
            AccountDialogState.field_i = 1;
            var3 = var1.readString(0);
            LoginPanel.field_F = ((String) (var3)).intern();
            var4 = var1.readUnsignedByte(false);
            LoginPanel.applyPackedChatModeSettings(18398, var4);
            return;
          }
          if (null == FriendNameIndex.field_b) {
            FriendNameIndex.field_b = new SecondaryNodeHashTable(128);
            Bzip2State.field_A = 0;
          }
          var3Lifetime1 = var1.readString(0);
          if (((String) (var3Lifetime1)).equals("")) {
            var3Lifetime1 = null;
          }
          var4_ref_StringLifetime1 = var1.readString(0);
          var5 = var1.readString(0);
          var6 = AlternateUsernameLoginCredentials.findFriendByName((byte) -59, var4_ref_StringLifetime1);
          if (var6 == null) {
            var6 = AlternateUsernameLoginCredentials.findFriendByName((byte) -126, var5);
            if (null != var6) {
              FriendNameIndex.field_b.put(var6, -1, (long)AppletCookieSupport.normalizeAccountName(-127, (CharSequence) ((Object) var4_ref_StringLifetime1)).hashCode());
            }
          }
          if (null == var6) {
            var6 = new ContactEntry();
            FriendNameIndex.field_b.put(var6, -1, (long)AppletCookieSupport.normalizeAccountName(41, (CharSequence) ((Object) var4_ref_StringLifetime1)).hashCode());
            fieldTemp$0 = Bzip2State.field_A;
            Bzip2State.field_A = Bzip2State.field_A + 1;
            var6.field_mb = fieldTemp$0;
            AlphaWidgetContainer.field_E.addLast(false, var6);
          }
          if (null != var3Lifetime1) {
            var3Lifetime1 = ((String) (var3Lifetime1)).intern();
          }
          var6.field_lb = (String) (var3Lifetime1);
          var6.field_jb = var4_ref_StringLifetime1;
          var6.unlink(-1);
          var7 = (ContactEntry) (AlphaWidgetContainer.field_E.beginForward((byte) 47));
          scanLoop1: while (true) {
            if (var7 != null) {
              stackOut_45_0 = SocketConnector.sortsAfterContact(var7, var6, true);
              stackIn_56_0 = stackOut_45_0 ? 1 : 0;
              stackIn_46_0 = stackOut_45_0;
              if (var8 != 0) {
                break scanLoop1;
              }
              if (stackIn_46_0) {
                var7 = (ContactEntry) (AlphaWidgetContainer.field_E.nextForward((byte) -105));
                continue;
              }
            }
            if (var7 == null) {
              AlphaWidgetContainer.field_E.addLast(false, var6);
              if (var8 == 0) {
                return;
              }
            }
            stackIn_56_0 = 123;
            break;
          }
          LevelBackgroundSprites.insertNodeBefore(stackIn_56_0, var7, var6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var1_ref), "ib.E(" + param0 + ')');
        }
    }

    final static java.net.URL applySessionOverridesToUrl(java.applet.Applet param0, java.net.URL param1, int param2) {
        Object var3 = null;
        Object var4 = null;
        java.net.URL stackIn_16_0 = null;
        Object stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = null;
          if (param2 != -5441) {
            MarkerSliderPainter.applySessionOverridesToUrl((java.applet.Applet) null, (java.net.URL) null, -68);
          }
          var4 = null;
          if (null != CorrectedClock.field_g &&
            !CorrectedClock.field_g.equals(param0.getParameter("settings"))) {
            var3 = CorrectedClock.field_g;
          }
          if (null != LinkTextPainter.field_b &&
            !LinkTextPainter.field_b.equals(param0.getParameter("session"))) {
            var4 = LinkTextPainter.field_b;
          }
          stackIn_16_0 = FireworkBurst.rewriteAppletUrlContext((byte) 53, -1, (String) (var3), param1, (String) (var4));
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_20_0 = var3;
          stackIn_20_1 = new StringBuilder().append("ib.D(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) (stackIn_20_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearMarkerSliderPainterStaticReferences(int param0) {
        field_e = null;
        field_d = null;
        field_f = null;
        if (param0 >= -1) {
          return;
        }
        try {
          field_a = (int[][]) null;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ib.A(" + param0 + ')');
        }
    }

    MarkerSliderPainter(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_c = param0;
          this.field_b = param5;
          this.field_h = param4;
          this.field_j = param6;
          this.field_i = param1;
          this.field_l = param3;
          this.field_m = param2;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("ib.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    static {
        field_e = "Start classic levels";
        field_g = 0;
        field_d = "to return to the normal view.";
        field_a = new int[][]{new int[]{0, 0, 0}, new int[]{0, 42, 42, 0, 16, 16, 16, 0}, new int[]{0, 32, 32, 32, 32, 32, 32}, new int[]{0, 32, 32, 32, 32, 32, 32, 32}, new int[]{0, 32, 40, 32, 32, 32, 32}, new int[]{16, 16, 16}, new int[]{16, 16, 16, 16}};
    }
}
