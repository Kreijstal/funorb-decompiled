/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyTextIconWidget extends LobbyWidget {
    static QuickChatMenu field_Fb;
    static PlatformTask field_Gb;
    private LobbyWidget field_Jb;
    static String field_Eb;
    static String field_Ib;
    LobbyWidget field_Hb;

    private final void layoutIconAndText(int param0, int param1, int param2) {
        int var4;
        int var5;
        int var6;
        var4 = -param1;
        var5 = -param1;
        if (null != this.field_Jb) {
          var4 = this.field_Jb.measureUnconstrainedWidth((byte) -57);
        }
        if (null != this.field_Hb) {
          var5 = this.field_Hb.measureContentWidth(-param2 - var4 + (this.field_M - param2) - param1, -84);
        }
        var6 = param2 + (var5 + param2 + var4) + param1;
        if (var6 > this.field_M) {
          var5 = var5 + (this.field_M - var6);
          var6 = this.field_M;
        }
        if (param0 >= -122) {
          LobbyTextIconWidget.handleActiveLobbyInput(-96, 21, -127, -74);
        }
        if (this.field_fb == 1) {
          param2 = param2 + (this.field_M - var6) / 2;
        }
        if (this.field_fb == 2) {
          param2 = param2 + (-var6 + this.field_M);
        }
        if (this.field_Jb != null) {
          this.field_Jb.setWidgetBounds(param2, var4, -2147483648, this.field_pb, 0);
          this.field_Jb.field_cb = this.field_cb;
        }
        if (null != this.field_Hb) {
          this.field_Hb.setWidgetBounds(param2 - (-var4 - param1), var5, -2147483648, this.field_pb, 0);
          if (this.field_Jb != null) {
            this.field_Hb.field_fb = 0;
          } else {
            this.field_Hb.field_fb = this.field_fb;
          }
          this.field_Hb.field_cb = this.field_cb;
        }
    }

    final static void pushSpriteRasterTarget(byte param0, RgbSprite param1) {
        try {
          LobbyPlayerRow.pushRasterTarget(param0 ^ -2968);
          if (param0 != -67) {
            ChessAchievementSubmission var3 = (ChessAchievementSubmission) null;
            LobbyTextIconWidget.queueChessAchievementSubmission((ChessAchievementSubmission) null, -55, (byte) 64);
          }
          SoftwareRasterizer.setRasterBuffer(param1.field_x, param1.field_v, param1.field_u);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "tl.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void setBoundsAndLayoutContents(int param0, int param1, int param2, int param3, int param4, byte param5, int param6) {
        this.setWidgetBounds(param3, param0, param5 ^ 2147483626, param2, param4);
        this.layoutIconAndText(param5 ^ 107, param1, param6);
        if (param5 != -22) {
          LobbyTextIconWidget.handleActiveLobbyInput(-18, 42, 89, 18);
        }
    }

    final static void initializeLogoShadingTable(boolean param0) {
        int var1_int = 0;
        double var2 = 0.0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var1_intLifetime1;
        var4 = Chess.field_G;
        try {
          TriangleRasterizer.useRasterClip();
          LobbyScrollbar.field_Tb = 11;
          ModelResourceBase.field_b = new int[260];
          for (var1_int = 0; var1_int < 256; var1_int++) {
            var2 = 15.0;
            ModelResourceBase.field_b[var1_int] = (int)(255.0 * Math.pow((double)((float)var1_int / 256.0f), var2));
          }
          var5 = 256;
          var1_intLifetime1 = var5;
          while (var5 < ModelResourceBase.field_b.length) {
            ModelResourceBase.field_b[var5] = 255;
            var5++;
          }
          if (param0) {
            field_Fb = (QuickChatMenu) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1), "tl.H(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_Ib = null;
        field_Gb = null;
        field_Fb = null;
        field_Eb = null;
        if (param0 > -101) {
          field_Gb = (PlatformTask) null;
        }
    }

    final static void queueChessAchievementSubmission(ChessAchievementSubmission param0, int param1, byte param2) {
        try {
          ProgressMessageDialog.field_vb.addFirst((IntrusiveNode) (param0), (byte) 119);
          GameAppletShell.writeChessAchievementSubmission(param0, param2 ^ 14994, param1);
          if (param2 != 117) {
            field_Gb = (PlatformTask) null;
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "tl.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static boolean handleActiveLobbyInput(int param0, int param1, int param2, int param3) {
        if (LobbyMenuAndLeaderboardState.field_d != null &&
          LobbyMenuAndLeaderboardState.field_d.shouldDismissContextMenu(4)) {
          ContextMenuOverlayState.closeLobbyContextMenu(-393711775);
          return true;
        }
        if (GzipInflater.field_h != null &&
          GzipInflater.field_h.checkReportPanelDismissal((byte) 95)) {
          GzipInflater.field_h = null;
          ContextMenuOverlayState.closeLobbyContextMenu(-393711775);
          return true;
        }
        if (ChessMatchState.handleActiveTextPromptKey((byte) 125)) {
          return true;
        }
        if (LogoMaterialRecord.routeLobbyKeyboardInput(param0, 23012, param1, param3)) {
          return true;
        }
        if (param2 <= 74) {
          field_Ib = (String) null;
          return false;
        }
        return false;
    }

    final int measureCombinedContentWidth(int param0, int param1, boolean param2) {
        int var4 = -param0;
        if (this.field_Jb != null) {
          var4 = this.field_Jb.measureUnconstrainedWidth((byte) 120);
        }
        int var5 = -param0;
        if (!param2) {
          field_Ib = (String) null;
        }
        if (null != this.field_Hb) {
          var5 = this.field_Hb.measureUnconstrainedWidth((byte) 73);
        }
        return param1 + (var4 - (-param0 - (var5 + param1)));
    }

    final static void expireQueuedAchievementNotice(int param0) {
        int fieldTemp$0 = 0;
        if (param0 != 31553) {
          LobbyTextIconWidget.handleActiveLobbyInput(-57, -23, 14, -33);
        }
        if (IndexedSpriteState.field_l.beginBackward(-18110) != null) {
          fieldTemp$0 = InteractiveWidget.field_K + 1;
          InteractiveWidget.field_K = InteractiveWidget.field_K + 1;
          if (fieldTemp$0 == 335) {
            InteractiveWidget.field_K = 0;
            IndexedSpriteState.field_l.removeLast(1184188328);
          }
        }
    }

    LobbyTextIconWidget(long param0, LobbyWidget param1, LobbyWidget param2, LobbyWidget param3, RgbSprite param4, String param5) {
        super(param0, param1);
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var8 = null;
        try {
          if (param4 != null) {
            this.field_Jb = new LobbyWidget(0L, param2);
            this.field_Jb.field_jb = param4;
            this.addChildWidget((byte) 125, this.field_Jb);
          }
          if (param5 != null) {
            this.field_Hb = new LobbyWidget(0L, param3, param5);
            this.addChildWidget((byte) 123, this.field_Hb);
            this.hideDescendantAppearances(0);
          } else {
            this.hideDescendantAppearances(0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_9_0 = var8;
          stackIn_9_1 = new StringBuilder().append("tl.<init>(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param4 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',');
          if (param5 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    static {
        field_Ib = "<%0> is not on your ignore list.";
        field_Eb = "<%0> must play <%1> more rated games before playing with the current options.";
    }
}
