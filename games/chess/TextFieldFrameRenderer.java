/*
 * Decompiled by CFR-JS 0.4.0.
 */
class TextFieldFrameRenderer extends DefaultTextWidgetRenderer {
    static int field_u;
    static int field_v;
    static String field_F;
    static int field_w;
    static boolean field_E;
    static String field_A;
    static LobbyWidget field_B;
    static RoundedTextButton field_s;
    private static int[][] field_C;
    static int[][][] field_z;
    static String field_G;
    static boolean[] field_t;
    static String field_y;
    static boolean field_x;
    private static int[][] field_D;

    public static void clearTextFieldAndHighscoreResources(boolean param0) {
        field_B = null;
        field_G = null;
        field_z = (int[][][]) null;
        field_C = (int[][]) null;
        if (!param0) {
          TextFieldFrameRenderer.readHighscoreServiceResponse((byte) 81);
        }
        field_s = null;
        field_D = (int[][]) null;
        field_F = null;
        field_t = null;
        field_y = null;
        field_A = null;
    }

    TextFieldFrameRenderer(BitmapFont param0, int param1) {
        super(param0, 4, 2, 2, 2, param1, -1, 0, 1, param0.field_C, -1, 2147483647, false);
    }

    public final void paintWidget(byte param0, int param1, int param2, boolean param3, UiWidget param4) {
        try {
          if (param0 <= 58) {
            TextFieldFrameRenderer.clearTextFieldAndHighscoreResources(false);
          }
          if (param3) {
            AwtRasterBuffer.drawBeveledBorder(param4.field_r + param2, param4.field_C, param4.field_y, (byte) 120, param4.field_u + param1);
          }
          super.paintWidget((byte) 127, param1, param2, param3, param4);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "wc.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final static void drawStartupProgressBar(java.awt.Color param0, boolean param1, String param2, int param3, boolean param4) {
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var5 = null;
        RuntimeException var5_ref = null;
        Exception var6 = null;
        int var7 = 0;
        int var8 = 0;
        java.awt.Graphics var9 = null;
        java.awt.Graphics var10 = null;
        try {
          try {
            var9 = DirectByteStorage.field_h.getGraphics();
            if (QuickChatParameterAndSpriteSupport.field_f == null) {
              QuickChatParameterAndSpriteSupport.field_f = new java.awt.Font("Helvetica", 1, 13);
            }
            if (param1) {
              var9.setColor(java.awt.Color.black);
              var9.fillRect(0, 0, DisplayMode.field_c, LogoMeshData.field_O);
            }
            if (param0 == null) {
              param0 = new java.awt.Color(140, 17, 17);
            }
            try {
              if (ClientDisplaySupport.field_a == null) {
                ClientDisplaySupport.field_a = DirectByteStorage.field_h.createImage(304, 34);
              }
              var10 = ClientDisplaySupport.field_a.getGraphics();
              var10.setColor(param0);
              if (param4) {
                return;
              }
              var10.drawRect(0, 0, 303, 33);
              var10.fillRect(2, 2, 3 * param3, 30);
              var10.setColor(java.awt.Color.black);
              var10.drawRect(1, 1, 301, 31);
              var10.fillRect(param3 * 3 + 2, 2, 300 - param3 * 3, 30);
              var10.setFont(QuickChatParameterAndSpriteSupport.field_f);
              var10.setColor(java.awt.Color.white);
              var10.drawString(param2, (304 - 6 * param2.length()) / 2, 22);
              var9.drawImage(ClientDisplaySupport.field_a, -152 + DisplayMode.field_c / 2, -18 + LogoMeshData.field_O / 2, (java.awt.image.ImageObserver) null);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var6 = (Exception) (Object) decompiledCaughtException;
              var7 = DisplayMode.field_c / 2 - 152;
              var8 = -18 + LogoMeshData.field_O / 2;
              var9.setColor(param0);
              var9.drawRect(var7, var8, 303, 33);
              var9.fillRect(var7 + 2, 2 + var8, param3 * 3, 30);
              var9.setColor(java.awt.Color.black);
              var9.drawRect(var7 + 1, var8 + 1, 301, 31);
              var9.fillRect(param3 * 3 + (var7 + 2), 2 + var8, 300 - 3 * param3, 30);
              var9.setFont(QuickChatParameterAndSpriteSupport.field_f);
              var9.setColor(java.awt.Color.white);
              var9.drawString(param2, var7 + (304 - 6 * param2.length()) / 2, var8 + 22);
            }
            if (NoticeStyleAndSpriteSupport.field_f != null) {
              var9.setFont(QuickChatParameterAndSpriteSupport.field_f);
              var9.setColor(java.awt.Color.white);
              var9.drawString(NoticeStyleAndSpriteSupport.field_f, DisplayMode.field_c / 2 - 6 * NoticeStyleAndSpriteSupport.field_f.length() / 2, -26 + LogoMeshData.field_O / 2);
            }
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var5 = (Exception) (Object) decompiledCaughtException;
            DirectByteStorage.field_h.repaint();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
          decompiledCaughtException = decompiledCaughtParameter2;
          var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_23_0 = var5_ref;
          stackIn_23_1 = new StringBuilder().append("wc.A(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    TextFieldFrameRenderer(int param0) {
        this(AccountUiAndPackedDataSupport.field_b, param0);
    }

    final static void readHighscoreServiceResponse(byte param0) {
        int var8_int = 0;
        int var19 = 0;
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int incrementValue$2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        ChessMatchStatsSubmission var4 = null;
        HighscoreQuery var4_ref = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        String[][] var8 = null;
        String[][] var9 = null;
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
        BitPacketBuffer var27 = null;
        long[][] var34 = null;
        int[][] var35 = null;
        int var25Lifetime1;
        int var25Lifetime2;
        var26 = Chess.field_G;
        try {
          boolean decompiledFrameRemainder0 = true;
          var27 = GameConnectionStage.field_h;
          var2 = var27.readUnsignedByte(param0 ^ 127);
          if (var2 == 0) {
            var3 = var27.readUnsignedShort(674914976);
            var4_ref = (HighscoreQuery) (InteractiveWidget.field_L.beginBackward(-18110));
            while (var4_ref != null) {
              if (var3 != var4_ref.field_j) {
                var4_ref = (HighscoreQuery) (InteractiveWidget.field_L.nextBackward((byte) -93));
                continue;
              }
              break;
            }
            if (var4_ref == null) {
              ImageProducerRasterBuffer.closeLobbySocket(param0 ^ -65325);
              return;
            }
            var5 = var27.readUnsignedByte(-110);
            if (var5 != 0) {
              var6 = var4_ref.field_k;
              HighscoreAndSpriteSupport.field_m[0].field_g = false;
              HighscoreAndSpriteSupport.field_m[0].field_d = LobbyWidget.field_J;
              var7 = var4_ref.field_m;
              HighscoreAndSpriteSupport.field_m[0].field_h = null;
              for (var8_int = 1; var8_int < var5; var8_int++) {
                HighscoreAndSpriteSupport.field_m[var8_int].field_d = var27.readString(0);
                HighscoreAndSpriteSupport.field_m[var8_int].field_g = false;
                if (1 != var27.readUnsignedByte(param0 - 44)) {
                  HighscoreAndSpriteSupport.field_m[var8_int].field_h = null;
                } else {
                  HighscoreAndSpriteSupport.field_m[var8_int].field_h = var27.readString(0);
                }
              }
              var8 = new String[3][var6];
              var9 = new String[3][var6];
              var34 = new long[3][var6];
              var35 = new int[3][var6 * var7];
              var12 = 0;
              var13 = 0;
              var14 = 0;
              var15 = 0;
              var16 = 0;
              var17 = 0;
              var18 = var27.readUnsignedByte(param0 ^ 89);
              if (var18 > 0) {
                for (var19 = 0; var19 < var18; var19++) {
                  var20 = var27.readUnsignedByte(-114);
                  var21 = HighscoreAndSpriteSupport.field_m[var20].field_d;
                  var22 = var27.readLong((byte) 127);
                  var24 = var27.position;
                  if (var19 < var6) {
                    var8[0][var12] = var21;
                    var9[0][var12] = HighscoreAndSpriteSupport.field_m[var20].field_h;
                    var34[0][var12] = var22;
                    var12++;
                    for (var25 = 0; var7 > var25; var25++) {
                      incrementValue$0 = var15;
                      var15++;
                      var35[0][incrementValue$0] = var27.readInt((byte) -109);
                    }
                  }
                  if (var21 != null &&
                    MusicPatchNode.matchesLocalDisplayName((byte) 13, var21)) {
                    var8[1][var13] = LobbyWidget.field_J;
                    var9[1][var13] = null;
                    var34[1][var13] = var22;
                    var27.position = var24;
                    var13++;
                    for (var25Lifetime1 = 0; var7 > var25Lifetime1; var25Lifetime1++) {
                      incrementValue$1 = var16;
                      var16++;
                      var35[1][incrementValue$1] = var27.readInt((byte) -119);
                    }
                  }
                  if (var14 < var6 &&
                    !HighscoreAndSpriteSupport.field_m[var20].field_g) {
                    HighscoreAndSpriteSupport.field_m[var20].field_g = true;
                    var8[2][var14] = var21;
                    var9[2][var14] = HighscoreAndSpriteSupport.field_m[var20].field_h;
                    var34[2][var14] = var22;
                    var27.position = var24;
                    var14++;
                    for (var25Lifetime2 = 0; var25Lifetime2 < var7; var25Lifetime2++) {
                      incrementValue$2 = var17;
                      var17++;
                      var35[2][incrementValue$2] = var27.readInt((byte) -107);
                    }
                  }
                }
              }
            }
            var4_ref.unlink(param0 ^ 2236);
          } else {
            if (var2 == 1) {
              var3 = var27.readUnsignedShort(674914976);
              var27.readLong((byte) -13);
              var4 = (ChessMatchStatsSubmission) (MultiMarkerSliderWidget.field_O.beginBackward(-18110));
              while (var4 != null) {
                if (~var3 != ~var4.field_s) {
                  var4 = (ChessMatchStatsSubmission) (MultiMarkerSliderWidget.field_O.nextBackward((byte) -102));
                  continue;
                }
                break;
              }
              if (var4 != null) {
                var4.unlink(-2193);
                decompiledFrameRemainder0 = false;
              }
              else {
                ImageProducerRasterBuffer.closeLobbySocket(65280);
                return;
              }
            }
            if (decompiledFrameRemainder0) {
              ClientErrorAndIgnoreListSupport.reportClientError((Throwable) null, (byte) -77, "HS1: " + DisplayMode.formatIncomingPacketDiagnostic((byte) -123));
              ImageProducerRasterBuffer.closeLobbySocket(param0 + 65325);
            }
          }
          if (param0 != -45) {
            field_v = -78;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1), "wc.D(" + param0 + ')');
        }
    }

    static {
        field_C = new int[][]{new int[]{2, 19, 0, 19, 1, 0, 6, 19, 4, 0, 0, 0, 27, 19, 5, 0, 3, 0, 0, 0, 7, 0, 19, 0, 19, 0, 10, 19, 13, 20, 5, 26, 8}, new int[]{19, 0, 0, 0, 19, 0, 0, 0, 0, 0, 0, 0, 19, 0, 0, 0, 0, 0, 0, 0, 0, 19, 0, 22, 19, 0, 19, 22, 22, 0, 26, 0, 0}, new int[]{19, 19, 19, 21, 0, 0, 19, 0, 21, 0, 0, 26, 0, 19, 0, 19, 0, 22, 0, 23, 19, 22, 23, 27, 26, 21, 22, 19, 26, 25, 19, 0, 20}, new int[]{20, 0, 0, 20, 21, 19, 0, 0, 0, 19, 0, 0, 0, 0, 0, 22, 19, 0, 0, 0, 0, 0, 0, 26, 0, 27, 25, 19, 20, 20, 19, 0, 21}, new int[]{0, 0, 19, 19, 20, 20, 0, 19, 23, 0, 0, 0, 0, 20, 0, 0, 0, 0, 22, 0, 0, 0, 19, 0, 21, 21, 22, 0, 21, 20, 21, 19, 19}, new int[]{19, 19, 0, 19, 20, 0, 19, 19, 23, 23, 19, 19, 19, 0, 22, 0, 19, 0, 0, 0, 19, 19, 21, 21, 0, 0, 25, 21, 24, 25, 21, 9, 19}, new int[]{20, 20, 0, 0, 0, 19, 0, 0, 0, 0, 0, 23, 23, 0, 20, 0, 0, 0, 0, 19, 0, 0, 27, 0, 0, 0, 19, 19, 0, 19, 26, 27, 21}, new int[]{0, 19, 0, 0, 0, 0, 0, 0, 19, 0, 23, 0, 20, 0, 0, 20, 0, 0, 0, 0, 0, 0, 0, 19, 19, 0, 0, 19, 20, 19, 25, 21, 26}, new int[]{19, 0, 19, 0, 19, 0, 19, 0, 0, 23, 0, 19, 0, 19, 20, 0, 0, 19, 19, 19, 0, 21, 27, 0, 19, 25, 22, 22, 27, 0, 24, 21, 0}, new int[]{20, 0, 0, 19, 19, 20, 0, 19, 0, 19, 23, 0, 20, 0, 0, 19, 0, 0, 19, 0, 0, 0, 21, 0, 0, 19, 27, 0, 24, 24, 21, 24, 21}, new int[]{22, 19, 16, 0, 20, 20, 0, 22, 0, 0, 19, 0, 19, 25, 0, 22, 27, 0, 19, 0, 23, 0, 0, 0, 0, 19, 23, 20, 0, 0, 24, 0, 26}, new int[]{0, 0, 0, 0, 0, 19, 21, 21, 0, 19, 26, 22, 0, 0, 0, 22, 0, 0, 0, 0, 0, 0, 0, 0, 22, 22, 0, 0, 19, 19, 20, 24, 25}, new int[]{19, 0, 0, 19, 0, 16, 21, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 19, 19, 19, 0, 20, 20, 24, 19, 0, 19, 19}, new int[]{20, 12, 19, 20, 0, 0, 0, 0, 21, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 22, 0, 22, 0, 27, 24, 24, 0, 24}, new int[]{20, 0, 0, 20, 19, 26, 0, 22, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 27, 22, 0, 0, 0, 19, 0, 0, 24, 24, 0}, new int[]{19, 21, 0, 23, 21, 0, 0, 18, 19, 0, 19, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 23, 0, 19, 0, 22, 0, 0, 19, 0, 0, 0, 20}, new int[]{0, 20, 0, 20, 16, 23, 0, 0, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 19, 0, 19, 16, 19, 0, 0, 20, 0, 20}, new int[]{14, 19, 22, 19, 21, 20, 20, 19, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 19, 20, 0, 20, 20, 0, 19, 10}, new int[]{20, 0, 0, 20, 0, 20, 0, 0, 0, 19, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 19, 0, 0, 0, 0, 19, 19, 19, 24, 24}, new int[]{19, 0, 22, 19, 20, 22, 19, 0, 19, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 21, 19, 0, 0, 0, 0, 19, 19, 0, 19, 0, 0}, new int[]{0, 0, 0, 22, 19, 0, 0, 19, 19, 0, 19, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 19, 0, 0, 0, 0, 0, 0, 19, 25}, new int[]{0, 0, 19, 0, 0, 22, 0, 0, 19, 20, 0, 0, 0, 0, 22, 0, 0, 0, 0, 0, 0, 21, 27, 22, 0, 0, 0, 19, 0, 19, 20, 24, 0}, new int[]{19, 9, 0, 19, 0, 19, 21, 0, 20, 0, 26, 19, 0, 22, 0, 19, 0, 0, 0, 27, 22, 0, 19, 19, 20, 0, 0, 19, 0, 0, 0, 0, 19}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 21, 19, 0, 0, 19, 0, 19, 0, 0, 19, 19, 0, 0, 0, 0, 0, 20, 0, 0, 0, 0, 0, 0, 24, 24}, new int[]{20, 0, 0, 19, 0, 21, 19, 19, 0, 0, 0, 19, 19, 20, 20, 0, 0, 0, 19, 0, 0, 19, 19, 20, 0, 19, 0, 0, 0, 20, 20, 0, 0}, new int[]{0, 0, 0, 0, 19, 0, 19, 21, 0, 0, 23, 0, 0, 0, 0, 0, 19, 19, 0, 0, 19, 0, 0, 22, 19, 0, 19, 0, 0, 19, 23, 19, 19}, new int[]{0, 17, 19, 0, 0, 0, 0, 0, 26, 19, 0, 23, 20, 19, 19, 19, 0, 0, 0, 19, 0, 0, 20, 22, 19, 0, 19, 0, 25, 0, 0, 0, 22}, new int[]{5, 19, 20, 20, 0, 19, 0, 21, 0, 19, 26, 0, 19, 0, 0, 0, 0, 0, 19, 0, 0, 20, 20, 0, 0, 0, 0, 21, 0, 0, 0, 21, 22}, new int[]{0, 0, 20, 20, 20, 0, 19, 0, 19, 20, 0, 0, 19, 0, 19, 17, 0, 0, 19, 0, 0, 0, 22, 22, 0, 0, 21, 0, 0, 19, 11, 22, 0}, new int[]{19, 22, 0, 0, 6, 0, 0, 19, 0, 20, 20, 23, 23, 0, 27, 21, 0, 20, 0, 9, 0, 19, 19, 0, 19, 21, 21, 19, 19, 21, 21, 21, 20}, new int[]{19, 0, 22, 19, 0, 21, 21, 0, 19, 19, 0, 0, 4, 20, 20, 21, 19, 0, 21, 21, 19, 0, 22, 0, 19, 0, 20, 19, 0, 19, 20, 0, 0}, new int[]{0, 20, 0, 0, 19, 21, 0, 22, 0, 22, 20, 19, 0, 0, 0, 19, 0, 0, 21, 0, 0, 0, 19, 19, 0, 19, 22, 22, 22, 20, 19, 0, 19}, new int[]{11, 19, 13, 0, 19, 22, 10, 19, 11, 19, 27, 19, 20, 0, 6, 19, 12, 21, 21, 19, 19, 0, 12, 20, 20, 26, 0, 8, 20, 0, 22, 19, 0}};
        field_y = "<%0> cannot join; the game is full.";
        field_F = "Game was finished before the first move.";
        field_A = "Cancel draw";
        field_u = -1;
        field_D = new int[][]{new int[]{1, 3, 5, 4, 1, 6, 3, 3, 2, 5, 3, 6, 1, 4, 3, 6, 1, 5, 3, 3, 1, 4, 3, 5, 2, 4, 3, 3, 1, 6, 5, 3, 2}, new int[]{4, 3, 3, 6, 5, 4, 3, 6, 4, 4, 3, 3, 5, 3, 6, 5, 3, 3, 4, 3, 6, 6, 3, 3, 4, 5, 3, 5, 3, 3, 4, 3, 3}, new int[]{4, 3, 9, 3, 6, 7, 3, 8, 3, 5, 6, 3, 4, 3, 5, 8, 3, 6, 5, 4, 6, 4, 3, 4, 3, 7, 5, 4, 3, 8, 5, 3, 7}, new int[]{5, 4, 3, 6, 4, 3, 3, 5, 3, 6, 6, 3, 4, 3, 3, 3, 5, 4, 5, 9, 6, 4, 3, 6, 3, 4, 4, 3, 5, 5, 6, 3, 3}, new int[]{2, 3, 4, 6, 5, 5, 6, 3, 6, 7, 5, 3, 8, 6, 4, 6, 3, 3, 5, 3, 4, 3, 5, 3, 4, 3, 6, 6, 3, 6, 3, 5, 1}, new int[]{5, 3, 7, 6, 3, 5, 3, 6, 3, 5, 6, 3, 10, 5, 3, 6, 4, 3, 3, 3, 5, 6, 5, 3, 4, 6, 3, 3, 6, 3, 5, 5, 3}, new int[]{6, 6, 3, 5, 5, 6, 3, 5, 3, 6, 3, 3, 5, 3, 6, 5, 4, 6, 5, 4, 3, 4, 6, 5, 6, 5, 3, 6, 4, 5, 4, 4, 6}, new int[]{4, 3, 7, 5, 6, 3, 3, 4, 3, 3, 3, 3, 5, 3, 6, 3, 3, 8, 3, 5, 3, 5, 6, 6, 3, 3, 3, 5, 5, 3, 6, 3, 6}, new int[]{1, 3, 9, 4, 5, 3, 4, 3, 3, 5, 6, 3, 4, 3, 6, 3, 12, 3, 3, 3, 6, 3, 5, 5, 3, 4, 3, 5, 4, 4, 3, 5, 2}, new int[]{4, 3, 6, 3, 4, 5, 4, 3, 6, 3, 4, 5, 3, 3, 6, 3, 3, 4, 5, 3, 3, 3, 9, 5, 5, 3, 6, 3, 4, 3, 3, 5, 3}, new int[]{3, 5, 3, 5, 3, 6, 3, 5, 3, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 6, 5, 3, 4, 6, 3, 3, 3, 5}, new int[]{6, 3, 4, 3, 4, 3, 3, 5, 6, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 5, 3, 4, 3, 3, 4, 3, 6, 4}, new int[]{2, 4, 5, 6, 3, 4, 3, 4, 4, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 3, 6, 3, 7, 5, 6, 4, 5, 2}, new int[]{3, 6, 4, 3, 3, 4, 5, 3, 3, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 6, 5, 6, 3, 4, 3, 5, 4, 6}, new int[]{3, 4, 3, 5, 3, 4, 6, 5, 4, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 6, 3, 6, 5, 3, 5, 3, 10, 3}, new int[]{6, 3, 6, 4, 3, 4, 3, 3, 5, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 3, 6, 5, 10, 5, 5, 5, 6, 3}, new int[]{2, 5, 3, 3, 4, 4, 4, 3, 4, 13, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 11, 3, 6, 3, 4, 6, 5, 3, 8, 2}, new int[]{4, 6, 3, 3, 3, 4, 3, 3, 5, 6, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 5, 3, 3, 4, 4, 3, 5, 3, 5, 3}, new int[]{6, 3, 4, 3, 6, 5, 3, 4, 5, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 8, 3, 4, 4, 3, 3, 4, 10, 4}, new int[]{3, 4, 5, 5, 3, 6, 4, 3, 6, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 3, 3, 6, 3, 5, 4, 7, 4, 5}, new int[]{1, 4, 6, 3, 3, 4, 3, 6, 3, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 5, 3, 3, 5, 3, 3, 4, 3, 2}, new int[]{3, 4, 6, 3, 5, 3, 6, 3, 5, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 5, 3, 3, 5, 3, 6, 3, 4, 4, 6}, new int[]{3, 6, 4, 3, 5, 3, 4, 5, 4, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 5, 3, 6, 3, 4, 4, 5, 3, 6}, new int[]{3, 5, 4, 3, 3, 4, 3, 3, 4, 5, 3, 4, 3, 6, 10, 3, 6, 3, 5, 3, 4, 5, 10, 3, 5, 3, 5, 5, 6, 3, 4, 6, 5}, new int[]{2, 3, 5, 3, 5, 3, 3, 4, 3, 4, 6, 3, 5, 3, 4, 3, 3, 6, 3, 3, 4, 4, 3, 3, 5, 10, 5, 6, 4, 3, 3, 4, 2}, new int[]{4, 3, 3, 4, 3, 3, 4, 4, 3, 3, 3, 4, 3, 3, 4, 4, 3, 3, 5, 4, 6, 3, 5, 3, 6, 5, 5, 3, 6, 5, 4, 3, 6}, new int[]{3, 4, 6, 5, 3, 4, 3, 5, 3, 4, 4, 3, 4, 6, 4, 3, 4, 4, 6, 4, 4, 3, 4, 3, 4, 3, 5, 3, 5, 6, 5, 3, 7}, new int[]{3, 3, 4, 3, 5, 3, 3, 6, 3, 4, 3, 3, 4, 4, 3, 6, 3, 4, 3, 3, 5, 3, 6, 3, 4, 5, 3, 3, 4, 3, 3, 5, 4}, new int[]{1, 3, 3, 5, 3, 3, 4, 3, 4, 7, 4, 3, 6, 3, 3, 4, 4, 3, 6, 7, 4, 4, 3, 6, 3, 3, 3, 5, 3, 4, 3, 5, 1}, new int[]{3, 4, 7, 5, 3, 6, 6, 6, 4, 9, 5, 3, 5, 8, 4, 6, 3, 6, 3, 6, 4, 3, 5, 6, 7, 4, 6, 4, 3, 5, 6, 6, 3}, new int[]{4, 3, 3, 5, 3, 4, 4, 3, 4, 5, 6, 6, 4, 3, 4, 3, 3, 4, 9, 4, 3, 4, 3, 3, 5, 3, 5, 3, 7, 6, 4, 3, 5}, new int[]{8, 3, 5, 6, 3, 3, 4, 5, 8, 3, 4, 6, 3, 9, 5, 6, 4, 6, 4, 6, 5, 3, 5, 3, 3, 4, 5, 6, 5, 3, 4, 3, 4}, new int[]{2, 4, 6, 3, 1, 3, 4, 3, 1, 3, 3, 5, 2, 6, 3, 3, 2, 5, 3, 6, 2, 4, 3, 4, 1, 3, 5, 3, 1, 3, 6, 5, 2}};
        field_z = new int[][][]{field_D, field_C};
        field_G = "You can spectate this game";
        field_t = new boolean[64];
    }
}
