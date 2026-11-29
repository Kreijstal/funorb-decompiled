/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MarkerSliderRenderer implements WidgetRenderer {
    static String[] chessFileLabels;
    static String field_a;
    static int field_n;
    static String field_f;
    static String field_t;
    static LobbyWidget field_k;
    static String field_c;
    private BitmapFont field_l;
    static String[] field_e;
    static String field_m;
    private int field_o;
    static String field_p;
    private int field_s;
    private int field_r;
    private int field_g;
    static long field_h;
    private int field_b;
    static long field_i;
    static BitmapFont field_d;
    private int field_q;

    final static boolean isAcceptedTextInputCharacter(byte param0, char param1) {
        if (param1 >= 32 &&
          126 >= param1) {
          return true;
        }
        if (160 <= param1 &&
          param1 <= 255) {
          return true;
        }
        if (param1 != 8364 &&
          param1 != 338 &&
          param1 != 8212 &&
          param1 != 339 &&
          param1 != 376) {
          if (param0 <= -95) {
            return false;
          }
          field_p = (String) null;
          return false;
        }
        return true;
    }

    final static void writeHighscoreSubmissionPacket(int param0, int param1, ChessMatchStatsSubmission param2) {
        BitPacketBuffer var7 = null;
        BitPacketBuffer var8 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = Chess.field_G;
        try {
          var7 = EditableTextField.field_U;
          var8 = var7;
          var8.writeCipheredByte(param1, -117);
          var8.position = var8.position + 1;
          var4 = var8.position;
          var8.writeByte(1, (byte) 62);
          var8.writeShort(param2.field_s, param0 + 102);
          var8.writeShort(param2.field_t, 114);
          var8.writeShort(param2.field_w, 93);
          var8.writeInt(param2.field_v, (byte) -81);
          var8.writeInt(param2.field_n, (byte) -81);
          var8.writeInt(param2.field_p, (byte) -81);
          var8.writeInt(param2.field_l, (byte) -81);
          var8.writeByte(param2.field_o.length, (byte) 72);
          for (var5 = param0; var5 < param2.field_o.length; var5++) {
            var7.writeInt(param2.field_o[var5], (byte) -81);
          }
          var8.appendCrc32(var4, (byte) -124);
          var8.backpatchByteLength(-var4 + var8.position, -1);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "sj.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static LobbyWidget getIgnoreRosterContent(byte param0) {
        if (param0 != -57) {
          ChessMatchStatsSubmission var2 = (ChessMatchStatsSubmission) null;
          MarkerSliderRenderer.writeHighscoreSubmissionPacket(50, 74, (ChessMatchStatsSubmission) null);
        }
        return ReflectionCheckRequest.getLobbyIgnoreListContent((byte) 70);
    }

    public static void clearStaticReferences(boolean param0) {
        field_e = null;
        field_c = null;
        field_k = null;
        field_p = null;
        field_a = null;
        chessFileLabels = null;
        field_d = null;
        if (!param0) {
          return;
        }
        field_f = null;
        field_m = null;
        field_t = null;
    }

    public final void paintWidget(byte param0, int param1, int param2, boolean param3, UiWidget param4) {
        int var10 = 0;
        UiWidget stackIn_4_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        MultiMarkerSliderWidget var12 = null;
        var11 = Chess.field_G;
        try {
          if (!(param4 instanceof MultiMarkerSliderWidget)) {
            stackIn_4_0 = null;
          } else {
            stackIn_4_0 = (UiWidget) (param4);
          }
          var12 = (MultiMarkerSliderWidget) (stackIn_4_0);
          if (var12 == null) {
          }
          SoftwareRasterizer.fillRectangle(param1 + param4.field_u, param4.field_r + param2, param4.field_y, param4.field_C, this.field_o);
          var7 = param4.field_y - 2 * var12.field_U;
          var8 = param4.field_u + param1 + var12.field_U;
          var9 = var12.field_M + (param4.field_r + param2);
          SoftwareRasterizer.drawLine(var8, var9, var7 + var8, var9, this.field_r);
          for (var10 = -1 + var12.getMarkerCount(-1); var10 >= 0; var10--) {
            SoftwareRasterizer.fillCircle(var8 + var12.getMarkerPosition(var10, (byte) 86) * var7 / var12.getSliderRange((byte) 118), var9, this.field_q, this.field_b);
          }
          if (param0 < 58) {
            MarkerSliderRenderer.getIgnoreRosterContent((byte) 20);
          }
          if (this.field_l != null) {
            this.field_l.drawCentred(var12.field_v, var8 + var7 / 2, this.field_l.field_q + (var9 + var12.field_M), this.field_s, this.field_g);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_15_0 = var6;
          stackIn_15_1 = new StringBuilder().append("sj.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static void drawLobbyTooltip(String param0, byte param1) {
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        try {
          var2_int = BufferedSocket.field_k;
          var3 = ClientAudioAndRenderSupport.field_b;
          var4 = EditableTextField.field_P.field_xb.lineCount(param0, 500);
          var5 = EditableTextField.field_P.field_xb.maxLineWidth(param0, 500) + 6;
          var6 = var4 * SoundCache.field_g + 2;
          var7 = HighscorePlayerEntry.fitPopupWidth(var5, true, var2_int, 12);
          var8 = ChatTextAndNavigationSupport.fitPopupVerticalPosition(var3, var6, 20, 0);
          int var9 = -59 / ((param1 + 64) / 37);
          SoftwareRasterizer.drawRectangleOutline(var7, var8, var5, var6, 0);
          SoftwareRasterizer.fillRectangle(1 + var7, var8 + 1, -2 + var5, -2 + var6, 16777088);
          EditableTextField.field_P.field_xb.drawParagraph(param0, 3 + var7, -EditableTextField.field_P.field_xb.field_C + BirthDateChatEnableForm.field_I + (var8 + 1), 500, 1000, 0, -1, 0, 0, SoundCache.field_g);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "sj.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    MarkerSliderRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          this.field_l = param0;
          this.field_g = param2;
          this.field_o = param4;
          this.field_q = param5;
          this.field_r = param3;
          this.field_s = param1;
          this.field_b = param6;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "sj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    static {
        field_n = 250;
        field_t = "Medium";
        field_c = "Black in check";
        chessFileLabels = new String[]{"a", "b", "c", "d", "e", "f", "g", "h"};
        field_f = "Encouraging rule breaking";
        field_m = "Close";
        field_a = "Click";
        field_p = "Accept invitation to <%0>'s game";
    }
}
