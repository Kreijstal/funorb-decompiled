/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuTheme {
    WidgetRenderer field_d;
    private int field_k;
    WidgetRenderer field_q;
    int field_c;
    int field_l;
    int field_e;
    int field_g;
    WidgetRenderer field_o;
    WidgetRenderer field_f;
    BitmapFont field_m;
    WidgetRenderer field_b;
    static volatile int field_a;
    int field_i;
    int field_j;
    int field_n;
    private boolean field_p;
    static BitmapFont field_h;

    final static void shadeMeshFacesAndRasterize(int param0, int param1, int param2, int param3, int param4, int param5, SoftwareMesh param6, int param7) {
        int stackIn_16_0 = 0;
        int[] stackIn_18_0 = null;
        int stackIn_19_1 = 0;
        int stackIn_25_0 = 0;
        int stackIn_28_0 = 0;
        int stackIn_31_0 = 0;
        MeshMaterial stackIn_39_0 = null;
        int stackIn_44_0 = 0;
        int stackIn_48_0 = 0;
        RuntimeException stackIn_53_0 = null;
        StringBuilder stackIn_53_1 = null;
        String stackIn_54_2 = null;
        RuntimeException decompiledCaughtException = null;
        int[] var8 = null;
        RuntimeException var8_ref = null;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        MeshMaterial var21 = null;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        int var30 = 0;
        int var31 = 0;
        int var32 = 0;
        int var33 = 0;
        int var34 = 0;
        int var35 = 0;
        int var36 = 0;
        int var37 = 0;
        int var38 = 0;
        int var39 = 0;
        int var40 = 0;
        int[] var41 = null;
        SoftwareMesh var44 = null;
        int[] var49 = null;
        int[] var54 = null;
        byte[] var60 = null;
        int[] var61 = null;
        int[] var62 = null;
        int[] var63 = null;
        int[] var64 = null;
        int var13Lifetime1;
        int var14Lifetime1;
        int var15Lifetime1;
        int var14Lifetime2;
        int var15Lifetime2;
        var40 = Transmogrify.field_A ? 1 : 0;
        try {
          if (param4 > -58) {
            field_a = 15;
          }
          var44 = param6;
          if (var44.field_y != null &&
            var44.field_w > 1) {
            var60 = var44.field_y;
            PasswordLengthAndByteBuckets.reorderIndexesByByteBucket(DebouncedFieldValidator.field_c, var60, (byte) -69, 0, 0);
          } else {
            ActionButtonRenderer.packFaceBuckets(1702);
          }
          var54 = new int[param6.field_l];
          var49 = var54;
          var41 = var49;
          var8 = var41;
          var64 = new int[param6.field_l];
          var62 = ModalDialog.field_w;
          var63 = MusicPatchEnvelope.field_j;
          var61 = ClientErrorReporter.field_b;
          for (var13 = 0; var13 < param6.field_l; var13++) {
            var14 = var61[var13] * param7 + (param2 * var62[var13] + param3 * var63[var13]) >> 8;
            if (var14 < 0) {
              var14 = -var14;
            }
            if (0 <= var14) {
              if (var14 < 128) {
                stackIn_16_0 = 128 + var14;
              } else {
                stackIn_16_0 = 256;
              }
            } else {
              stackIn_16_0 = 128;
            }
            var14Lifetime2 = stackIn_16_0;
            var15 = param1 * var61[var13] + (var63[var13] * param5 + var62[var13] * param0) >> 8;
            stackIn_18_0 = IsaacRandom.field_c;
            if (var15 < 0) {
              stackIn_19_1 = -var15;
            } else {
              stackIn_19_1 = var15;
            }
            var15Lifetime2 = stackIn_18_0[stackIn_19_1];
            var14Lifetime2 = var14Lifetime2 * (-var15Lifetime2 + 256) >>> 8;
            var54[var13] = var14Lifetime2;
            var64[var13] = var15Lifetime2;
          }
          for (var13Lifetime1 = 0; var13Lifetime1 < IsaacRandom.field_h; var13Lifetime1++) {
            var14Lifetime1 = ClientAppletAndStartupResources.field_b[var13Lifetime1];
            var15Lifetime1 = param6.field_o[var14Lifetime1];
            var16 = param6.field_s[var14Lifetime1];
            var17 = param6.field_G[var14Lifetime1];
            if (ModalDialog.field_w.length <= param6.field_b[var14Lifetime1]) {
              stackIn_25_0 = -1;
            } else {
              stackIn_25_0 = param6.field_b[var14Lifetime1];
            }
            var18 = stackIn_25_0;
            if (ModalDialog.field_w.length > param6.field_n[var14Lifetime1]) {
              stackIn_28_0 = param6.field_n[var14Lifetime1];
            } else {
              stackIn_28_0 = -1;
            }
            var19 = stackIn_28_0;
            if (param6.field_J[var14Lifetime1] < ModalDialog.field_w.length) {
              stackIn_31_0 = param6.field_J[var14Lifetime1];
            } else {
              stackIn_31_0 = -1;
            }
            var20 = stackIn_31_0;
            if (EditableTextField.field_L != null &&
              param6.field_f != null &&
              var14Lifetime1 < param6.field_f.length &&
              -1 != param6.field_f[var14Lifetime1] &&
              EditableTextField.field_L.length > param6.field_f[var14Lifetime1]) {
              stackIn_39_0 = EditableTextField.field_L[param6.field_f[var14Lifetime1]];
            } else {
              stackIn_39_0 = null;
            }
            var21 = stackIn_39_0;
            var22 = GameSessionSummary.field_a[var15Lifetime1];
            var23 = ClientErrorReporter.field_a[var15Lifetime1];
            var24 = GameSessionSummary.field_a[var16];
            var25 = ClientErrorReporter.field_a[var16];
            var26 = GameSessionSummary.field_a[var17];
            var27 = ClientErrorReporter.field_a[var17];
            if (var18 == var19 &&
              var20 == var19) {
              var28 = var54[var18];
              var29 = var64[var18];
              if (var21 == null) {
                stackIn_44_0 = 8355711;
              } else {
                stackIn_44_0 = var21.field_b;
              }
              var30 = stackIn_44_0;
              var31 = 16711935 & var30;
              var32 = var30 & 65280;
              var33 = (16711908 & var32 * var28) >>> 8 | (-16711885 & var28 * var31) >>> 8;
              var33 = var33 + var29 * 65793;
              DualLinkNode.drawFlatTriangleHalfOpacity(var22, (var33 & 16711422) >> 1, var26, var27, (byte) -127, var23, var25, var24);
            } else {
              var28 = var54[var18];
              var29 = var54[var19];
              var30 = var54[var20];
              var31 = var64[var18];
              var32 = var64[var19];
              var33 = var64[var20];
              if (var21 != null) {
                stackIn_48_0 = var21.field_b;
              } else {
                stackIn_48_0 = 8355711;
              }
              var34 = stackIn_48_0;
              var35 = 16711935 & var34;
              var36 = 65280 & var34;
              var37 = (var35 * var28 & -16711934) >>> 8 | (16711865 & var36 * var28) >>> 8;
              var38 = (var29 * var36 & 16711799) >>> 8 | (var29 * var35 & -16711820) >>> 8;
              var38 = var38 + var32 * 65793;
              var39 = (16711897 & var30 * var36) >>> 8 | (-16711842 & var30 * var35) >>> 8;
              var37 = var37 + 65793 * var31;
              var39 = var39 + var33 * 65793;
              ContextualRuntimeException.drawShadedTriangle(var38 >> 16, var23, (var39 & 65521) >> 8, var27, var24, var25, var39 & 255, var37 >> 16, (65468 & var37) >> 8, (byte) 44, var26, var38 & 255, 255 & var38 >> 8, var22, var39 >> 16, 255 & var37);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_53_0 = var8_ref;
          stackIn_53_1 = new StringBuilder().append("vd.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_54_2 = "null";
          } else {
            stackIn_54_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_53_0), ((StringBuilder) (Object) stackIn_53_1).append(stackIn_54_2).append(',').append(param7).append(')').toString());
        }
    }

    final static int wrapTextToWidth(String[] args, int param1, String param2, BitmapFont param3, byte param4) {
        int var10 = 0;
        int incrementValue$1 = 0;
        int incrementValue$2 = 0;
        int incrementValue$0 = 0;
        int stackIn_5_0 = 0;
        int stackIn_25_0 = 0;
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        String var12 = null;
        int var13 = 0;
        int var14 = 0;
        int var6Lifetime1;
        var14 = Transmogrify.field_A ? 1 : 0;
        try {
          var5_int = param3.stringWidth(param2);
          if (param1 >= var5_int &&
            -1 == param2.indexOf("<br>")) {
            args[0] = param2;
            stackIn_5_0 = 1;
            return stackIn_5_0;
          }
          var6 = (-1 + (var5_int + param1)) / param1;
          param1 = var5_int / var6;
          var6Lifetime1 = 0;
          var8 = 22 % ((5 - param4) / 58);
          var7 = 0;
          var9 = param2.length();
          for (var10 = 0; var10 < var9; var10++) {
            var11 = param2.charAt(var10);
            if (var11 == 32 ||
              var11 == 45) {
              var12 = param2.substring(var7, 1 + var10).trim();
              var13 = param3.stringWidth(var12);
              if (param1 <= var13) {
                incrementValue$1 = var6Lifetime1;
                var6Lifetime1++;
                args[incrementValue$1] = var12;
                var7 = var10 + 1;
              }
            }
            if (62 == var11 &&
              param2.regionMatches(-3 + var10, "<br>", 0, 4)) {
              incrementValue$2 = var6Lifetime1;
              var6Lifetime1++;
              args[incrementValue$2] = param2.substring(var7, -3 + var10).trim();
              var7 = 1 + var10;
            }
          }
          if (var7 < var9) {
            incrementValue$0 = var6Lifetime1;
            var6Lifetime1++;
            args[incrementValue$0] = param2.substring(var7, var9).trim();
          }
          stackIn_25_0 = var6Lifetime1;
          return stackIn_25_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_28_0 = var5;
          stackIn_28_1 = new StringBuilder().append("vd.D(");
          if (args == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          stackIn_31_1 = ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          stackIn_34_1 = ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',');
          if (param3 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(',').append(param4).append(')').toString());
        }
    }

    final static void handleLeaderboardResponsePacket(int param0) {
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
        LeaderboardRequest var4 = null;
        long var4_long = 0L;
        int var5 = 0;
        int var6 = 0;
        PendingScoreSubmission var6_ref_am = null;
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
        BitmapFont var27 = null;
        BitPacketBuffer var28 = null;
        int var25Lifetime1;
        int var25Lifetime2;
        var26 = Transmogrify.field_A ? 1 : 0;
        try {
          var28 = WordLanguage.field_l;
          var2 = var28.readUnsignedByte((byte) 114);
          if (var2 == 0) {
            var3 = var28.readUnsignedShort((byte) -97);
            var4 = (LeaderboardRequest) (ArchiveAndClientRequestSupport.field_a.beginForward((byte) -95));
            while (var4 != null) {
              if (~var3 != ~var4.field_j) {
                var4 = (LeaderboardRequest) (ArchiveAndClientRequestSupport.field_a.nextForward(true));
                continue;
              }
              break;
            }
            if (var4 == null) {
              NamedSpriteLoader.closeGameConnection(param0 ^ 17);
              return;
            }
            var5 = var28.readUnsignedByte((byte) 53);
            if (0 != var5) {
              var6 = var4.field_h;
              SoundPlaybackNode.field_l[0].field_a = null;
              SoundPlaybackNode.field_l[0].field_e = NodeHashTableIterator.field_a;
              SoundPlaybackNode.field_l[0].field_c = false;
              var7 = var4.field_n;
              for (var8_int = 1; var5 > var8_int; var8_int++) {
                SoundPlaybackNode.field_l[var8_int].field_e = var28.readString(12248);
                SoundPlaybackNode.field_l[var8_int].field_c = false;
                if (var28.readUnsignedByte((byte) 72) == 1) {
                  SoundPlaybackNode.field_l[var8_int].field_a = var28.readString(12248);
                } else {
                  SoundPlaybackNode.field_l[var8_int].field_a = null;
                }
              }
              dupTemp$0 = new String[3][var6];
              var4.field_m = dupTemp$0;
              var8 = dupTemp$0;
              var9 = new String[3][var6];
              dupTemp$1 = new long[3][var6];
              var4.field_g = dupTemp$1;
              var10 = dupTemp$1;
              dupTemp$2 = new int[3][var6 * var7];
              var4.field_l = dupTemp$2;
              var11 = dupTemp$2;
              var12 = 0;
              var13 = 0;
              var14 = 0;
              var15 = 0;
              var16 = 0;
              var17 = 0;
              var18 = var28.readUnsignedByte((byte) 41);
              if (var18 > 0) {
                for (var19 = 0; var19 < var18; var19++) {
                  var20 = var28.readUnsignedByte((byte) 102);
                  var21 = SoundPlaybackNode.field_l[var20].field_e;
                  var22 = var28.readLong((byte) 115);
                  var24 = var28.position;
                  if (var6 > var19) {
                    var8[0][var12] = var21;
                    var9[0][var12] = SoundPlaybackNode.field_l[var20].field_a;
                    var10[0][var12] = var22;
                    var12++;
                    for (var25 = 0; var7 > var25; var25++) {
                      incrementValue$3 = var15;
                      var15++;
                      var11[0][incrementValue$3] = var28.readInt((byte) -126);
                    }
                  }
                  if (var21 != null &&
                    UiWidget.isLocalPlayerName(var21, (byte) 78)) {
                    var8[1][var13] = NodeHashTableIterator.field_a;
                    var9[1][var13] = null;
                    var10[1][var13] = var22;
                    var13++;
                    var28.position = var24;
                    for (var25Lifetime1 = 0; var25Lifetime1 < var7; var25Lifetime1++) {
                      incrementValue$4 = var16;
                      var16++;
                      var11[1][incrementValue$4] = var28.readInt((byte) -115);
                    }
                  }
                  if (var6 > var14 &&
                    !SoundPlaybackNode.field_l[var20].field_c) {
                    SoundPlaybackNode.field_l[var20].field_c = true;
                    var8[2][var14] = var21;
                    var9[2][var14] = SoundPlaybackNode.field_l[var20].field_a;
                    var10[2][var14] = var22;
                    var14++;
                    var28.position = var24;
                    for (var25Lifetime2 = 0; var25Lifetime2 < var7; var25Lifetime2++) {
                      incrementValue$5 = var17;
                      var17++;
                      var11[2][incrementValue$5] = var28.readInt((byte) -110);
                    }
                  }
                }
              }
            }
            var4.field_k = true;
            var4.unlink(5);
          } else if (var2 == 1) {
            var3 = var28.readUnsignedShort((byte) -96);
            var4_long = var28.readLong((byte) 110);
            var6_ref_am = (PendingScoreSubmission) (SocketConnector.field_b.beginForward((byte) -95));
            while (var6_ref_am != null) {
              if (~var3 != ~var6_ref_am.field_p) {
                var6_ref_am = (PendingScoreSubmission) (SocketConnector.field_b.nextForward(true));
                continue;
              }
              break;
            }
            if (var6_ref_am == null) {
              NamedSpriteLoader.closeGameConnection(1);
              return;
            }
            var6_ref_am.field_o = var4_long;
            var6_ref_am.unlink(param0 - 11);
          } else {
            ClientErrorReporter.reportClientError((Throwable) null, 94, "HS1: " + ProgressMessageDialog.formatGamePacketDiagnostics(48));
            NamedSpriteLoader.closeGameConnection(1);
          }
          if (param0 != 16) {
            var27 = (BitmapFont) null;
            MenuTheme.wrapTextToWidth((String[]) null, 74, (String) null, (BitmapFont) null, (byte) 117);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1), "vd.J(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -111) {
          field_h = (BitmapFont) null;
        }
        field_h = null;
    }

    final void initializeMenuTheme(int param0, BitmapFont param1) {
        ArgbSprite var16 = null;
        ArgbSprite var18 = null;
        int var7_int = 0;
        StatefulWidgetStyle var6 = null;
        StatefulWidgetStyle var7 = null;
        DialRenderer discarded$0 = null;
        SliderRenderer discarded$1 = null;
        StatefulWidgetStyle var8 = null;
        Sprite[] var9 = null;
        Sprite[] var10 = null;
        Sprite dupTemp$2 = null;
        StatefulWidgetStyle var11 = null;
        StatefulWidgetStyle var12 = null;
        Sprite var13 = null;
        StatefulWidgetStyle var14 = null;
        StatefulWidgetStyle var19 = null;
        int var15 = Transmogrify.field_A ? 1 : 0;
        DefaultTextWidgetRenderer var17 = new DefaultTextWidgetRenderer(param1, 2, 2, 2236962, 1, 1, 1, 2 + (param1.field_t + param1.field_y));
        StatefulWidgetStyle var14Lifetime1;
        StatefulWidgetStyle var14Lifetime2;
        this.field_q = (WidgetRenderer) ((Object) var17);
        var17.field_f = 16777215;
        StatefulWidgetStyle var4 = new StatefulWidgetStyle();
        var17.copyStyleTo((byte) -106, var4);
        this.field_g = 15658734;
        var4.field_n = 15658734;
        this.field_l = 3;
        this.field_j = -1;
        this.field_c = 3;
        this.field_e = 3;
        this.field_n = 5592405;
        this.field_k = 15658734;
        var4.field_g = 11711154;
        this.field_m = param1;
        this.field_i = 3;
        var4.createStateStyle((byte) -21, 0).setTextColor(-108, 15658734).setBackgroundSprites(BufferedRandomAccessFile.createSolidNineSliceSprites(8947848, 124, 7829367, 10066329), (byte) 32);
        var4.createStateStyle((byte) -21, 1).setBackgroundSprites(BufferedRandomAccessFile.createSolidNineSliceSprites(11184810, 117, 13421772, 10066329), (byte) 32);
        var4.createStateStyle((byte) -21, 3).setBackgroundSprites(BufferedRandomAccessFile.createSolidNineSliceSprites(8947848, 112, 10066329, 7829367), (byte) 32).setHorizontalContentOffset(1, (byte) 112).setVerticalContentOffset(1, false);
        Sprite[] var5 = new Sprite[9];
        if (param0 >= -12) {
          return;
        }
        try {
          var16 = new ArgbSprite(32, 32);
          var18 = var16;
          for (var7_int = 0; var18.field_w.length > var7_int; var7_int++) {
            var16.field_w[var7_int] = 1077952576;
          }
          var5[4] = (Sprite) ((Object) var18);
          var4.createStateStyle((byte) -21, 4).setDrawBaseBeforeOverrides(true, 256).setBackgroundSprites(var5, (byte) 32);
          var4.createStateStyle((byte) -21, 5).setBackgroundSprites(WeekdayNamesAndMenuAssets.createNineSliceBorderSprites(65793, -118, 0, 0, 0), (byte) 32).setDrawBaseBeforeOverrides(true, 256).setTextColor(-116, -1);
          this.field_d = (WidgetRenderer) ((Object) var4);
          var6 = new StatefulWidgetStyle(var4, true);
          var6.field_b = 0;
          var7 = new StatefulWidgetStyle(var4, true);
          var7.field_b = 0;
          var7.setAllStateBackgrounds(ActionButtonRenderer.createCenterFillSpriteSet(68, 8947848), -114);
          var7.createStateStyle((byte) -21, 1).setBackgroundSprites(ActionButtonRenderer.createCenterFillSpriteSet(64, 11184810), (byte) 32).setTextColor(-81, 2236962);
          this.field_b = (WidgetRenderer) ((Object) new CheckboxRenderer(param1, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          discarded$0 = new DialRenderer(param1, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          discarded$1 = new SliderRenderer(param1, 16777215, -1, 125269879, 4473924, 3, 268435455);
          var8 = new StatefulWidgetStyle();
          var17.copyStyleTo((byte) -106, var8);
          var8.createStateStyle((byte) -21, 0).setBackgroundSprites(BufferedRandomAccessFile.createSolidNineSliceSprites(15658734, 116, 10066329, 7829367), (byte) 32).setTextColor(-62, 1118481).setTextShadowColor(-1, (byte) -102);
          var8.createStateStyle((byte) -21, 4).setDrawBaseBeforeOverrides(true, 256).setBackgroundSprites(var5, (byte) 32);
          this.field_f = (WidgetRenderer) ((Object) var8);
          var9 = new Sprite[9];
          var10 = new Sprite[9];
          var9[4] = new Sprite(2, 1);
          var10[4] = new Sprite(1, 2);
          dupTemp$2 = var9[4];
          dupTemp$2.field_w = new int[]{6710886, 7829367};
          var10[4].field_w = new int[]{6710886, 7829367};
          var11 = new StatefulWidgetStyle();
          var12 = new StatefulWidgetStyle();
          var11.setStateBackground(0, -19106, var9);
          var12.setStateBackground(0, -19106, var10);
          var13 = new Sprite(7, 4);
          var13.field_w = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          var14 = new StatefulWidgetStyle(var4, true);
          var14.setAllStateIcons(var13.copy(), 1);
          var13.rotateClockwise();
          var14Lifetime1 = new StatefulWidgetStyle(var4, true);
          var14Lifetime1.setAllStateIcons(var13.copy(), 1);
          var13.rotateClockwise();
          var14Lifetime2 = new StatefulWidgetStyle(var4, true);
          var14Lifetime2.setAllStateIcons(var13.copy(), 1);
          var13.rotateClockwise();
          var19 = new StatefulWidgetStyle(var4, true);
          var19.setAllStateIcons(var13, 1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "vd.I(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawTooltip(int param0, int param1, String param2, int param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (!this.field_p) {
            this.drawSingleLineTooltip((byte) 89, param3, param2, param0);
          } else {
            this.drawWrappedTooltip(param0, (byte) 125, param3, param2);
          }
          if (param1 < 6) {
            this.field_f = (WidgetRenderer) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("vd.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    private final void drawWrappedTooltip(int param0, byte param1, int param2, String param3) {
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var11Lifetime1;
        int var13Lifetime1;
        int var13Lifetime2;
        var15 = Transmogrify.field_A ? 1 : 0;
        try {
          var5_int = this.field_c + this.field_i;
          var6 = this.field_e + this.field_l;
          var7 = this.field_j;
          if (var7 == -1) {
            var7 = this.field_m.field_t + this.field_m.field_y;
          }
          if (param1 <= 119) {
            MenuTheme.handleLeaderboardResponsePacket(-109);
          }
          var8 = SoftwareRasterizer.field_c >> 2;
          var9 = this.field_m.stringWidth(param3);
          var10 = this.field_m.field_t + this.field_m.field_y;
          var11 = 1;
          if (var9 > var8 ||
            param3.indexOf("<br>") != -1) {
            if (PendingAchievementProgressRequest.field_l == null) {
              PendingAchievementProgressRequest.field_l = new String[16];
            }
            if (var8 >= var9) {
              var12 = var8;
            } else {
              var13 = var9 / var8;
              var12 = 2 * ((var9 % var8 + var13 - 1) / var13) + var8;
            }
            var11Lifetime1 = this.field_m.wrapText(param3, new int[]{var12}, PendingAchievementProgressRequest.field_l);
            var10 = var10 + (-1 + var11Lifetime1) * var7;
            var9 = 0;
            for (var13Lifetime2 = 0; var11Lifetime1 > var13Lifetime2; var13Lifetime2++) {
              var14 = this.field_m.stringWidth(PendingAchievementProgressRequest.field_l[var13Lifetime2]);
              if (var9 < var14) {
                var9 = var14;
              }
            }
          }
          var12 = param2;
          if (var5_int + var12 + var9 > SoftwareRasterizer.field_c) {
            var12 = SoftwareRasterizer.field_c - var9 - var5_int;
          }
          var13Lifetime1 = 32 + (-this.field_m.field_D + param0);
          if (var13Lifetime1 + var10 + var6 > SoftwareRasterizer.field_g) {
            var13Lifetime1 = param0 - var10 - var6;
          }
          SoftwareRasterizer.drawRectangleOutline(var12, var13Lifetime1, var9 + var5_int, var6 + var10, this.field_g);
          SoftwareRasterizer.fillRectangle(1 + var12, var13Lifetime1 + 1, var9 - (-var5_int + 2), var10 + var6 - 2, this.field_n);
          this.field_m.drawParagraph(param3, var12 + this.field_c, this.field_l + var13Lifetime1, var9, var10, this.field_k, -1, 0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_31_0 = var5;
          stackIn_31_1 = new StringBuilder().append("vd.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(')').toString());
        }
    }

    private final void drawSingleLineTooltip(byte param0, int param1, String param2, int param3) {
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        try {
          var5_int = this.field_m.stringWidth(param2);
          var6 = this.field_m.field_D + this.field_m.field_t;
          var7 = param1;
          if (var5_int + (var7 + 6) > SoftwareRasterizer.field_c) {
            var7 = SoftwareRasterizer.field_c - var5_int - 6;
          }
          var8 = 32 - this.field_m.field_D + param3;
          if (var8 - (-var6 - 6) > SoftwareRasterizer.field_g) {
            var8 = -6 - var6 + SoftwareRasterizer.field_g;
          }
          SoftwareRasterizer.drawRectangleOutline(var7, var8, var5_int + 6, var6 + 6, this.field_k);
          SoftwareRasterizer.fillRectangle(1 + var7, var8 + 1, 4 + var5_int, 4 + var6, this.field_n);
          if (param0 != 89) {
            MenuTheme.clearStaticReferences((byte) -12);
          }
          this.field_m.drawString(param2, var7 + 3, this.field_m.field_D + 3 + var8, this.field_k, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("vd.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawThemeLine(int param0, int param1, int param2, int param3, int param4, byte param5) {
        if (param5 != 119) {
          this.field_l = -85;
        }
        SoftwareRasterizer.drawLine(param0, param3, param4, param2, param1);
    }

    public MenuTheme() {
        this.field_p = true;
    }

    final void fillThemeRectangleAlpha(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        if (param6 != 4) {
          this.field_g = 23;
        }
        SoftwareRasterizer.fillRectangleAlpha(param3, param1, param2, param5, param4, param0);
    }

    static {
        field_a = 0;
    }
}
