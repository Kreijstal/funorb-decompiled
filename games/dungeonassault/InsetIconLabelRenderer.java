/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class InsetIconLabelRenderer implements WidgetRenderer {
    static String field_a;
    static IntrusiveDeque field_j;
    private BitmapFont field_m;
    private int field_g;
    static int field_s;
    private int field_p;
    private int field_f;
    private int field_c;
    private int field_k;
    private int field_d;
    private int field_e;
    static String field_o;
    private int field_h;
    private int field_l;
    static String field_q;
    private int field_i;
    static String field_b;
    private int field_r;
    static int field_t;
    static String field_n;

    final static void markReachableDungeonRoomTypes(int param0, int param1) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = DungeonAssault.field_K;
        try {
          HighscoreLookupRequest.field_o.clearAllBits(1);
          HighscoreLookupRequest.field_o.setBit(24, -92);
          AccountCreationResultPanel.field_Sb[24] = -1;
          if (param1 != 7) {
            field_b = (String) null;
          }
          ContentTransitionDialog.field_ob.clear(-4);
          ContentTransitionDialog.field_ob.addFirst(new IntegerListNode(24), false);
          while (!ContentTransitionDialog.field_ob.isEmpty((byte) -88)) {
            var2_int = ((IntegerListNode) (ContentTransitionDialog.field_ob.removeLast((byte) -124))).field_j;
            if (DisplayNameAvailabilityCheck.field_g[var2_int].field_h.field_g == param0) {
              HighscoreLookupRequest.field_o.clearBit(var2_int, param1 + 24);
              continue;
            }
            if (var2_int % 7 > 0) {
              DisplayNameAvailabilityCheck.enqueueUnvisitedConnectedRoom(var2_int, -1 + var2_int, (byte) 69, var2_int - 1 - var2_int / 7);
            }
            if (var2_int % 7 < 6) {
              DisplayNameAvailabilityCheck.enqueueUnvisitedConnectedRoom(var2_int, var2_int + 1, (byte) 114, -(var2_int / 7) + var2_int);
            }
            if (var2_int > 6) {
              DisplayNameAvailabilityCheck.enqueueUnvisitedConnectedRoom(var2_int, -7 + var2_int, (byte) 71, var2_int - 7 + 42);
            }
            if (42 <= var2_int) {
              continue;
            }
            DisplayNameAvailabilityCheck.enqueueUnvisitedConnectedRoom(var2_int, 7 + var2_int, (byte) 115, var2_int + 42);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "oh.F(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_j = null;
        field_a = null;
        if (param0 < 0) {
          return;
        }
        field_q = null;
        field_b = null;
        field_n = null;
        field_o = null;
    }

    final static DisplayNameAvailabilityCheck createDisplayNameAvailabilityCheck(String param0, int param1) {
        RuntimeException var2 = null;
        DisplayNameAvailabilityCheck stackIn_2_0 = null;
        DisplayNameAvailabilityCheck stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == -8) {
            stackIn_4_0 = new DisplayNameAvailabilityCheck(param0);
            return stackIn_4_0;
          }
          stackIn_2_0 = (DisplayNameAvailabilityCheck) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("oh.G(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void drawHoveredTooltipOverlay(byte param0) {
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        if (null != DebouncedFieldValidator.field_e &&
          20 <= TutorialMessagePage.field_h) {
          if (DebouncedFieldValidator.field_e != ByteStorage.field_e) {
            MusicPatchEnvelope.field_f = DebouncedFieldValidator.field_e.renderTooltipSprite((byte) -114);
            if (MusicPatchEnvelope.field_f != null) {
              CachedResourceArchiveFactory.field_a = HorizontalScrollbar.createSpriteOutlineMask((byte) -112, 8, MusicPatchEnvelope.field_f);
            }
          }
          if (null != MusicPatchEnvelope.field_f) {
            var1 = MusicPatchEnvelope.field_f.field_y;
            var2 = MusicPatchEnvelope.field_f.field_v;
            var3 = RaiderSelectionWidget.field_S;
            if (var1 + var3 > 640) {
              var3 = var3 - var1;
            }
            var4 = SpriteAnimation.field_h - var2;
            if (0 > var4) {
              var4 = var4 + (30 + var2);
            }
            SoftwareRasterizer.fillRectangleAlpha(-8 + var3, -8 + var4, MusicPatchEnvelope.field_f.field_y + 16, MusicPatchEnvelope.field_f.field_v + 16, 16777215, 16);
            SoftwareRasterizer.fillRectangleAlpha(var3 - 4, -4 + var4, 8 + MusicPatchEnvelope.field_f.field_y, MusicPatchEnvelope.field_f.field_v + 8, 0, 64);
            GrowableIntArray.drawClippedDarkeningMask(var4, CachedResourceArchiveFactory.field_a, var3, (byte) 99);
            MusicPatchEnvelope.field_f.draw(var3, var4);
          }
        }
        if (param0 <= 1) {
          field_j = (IntrusiveDeque) null;
        }
    }

    public final void paintWidget(byte param0, UiWidget param1, int param2, int param3, boolean param4) {
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        CheckboxWidget var11 = null;
        try {
          if (param1 instanceof CheckboxWidget) {
            stackIn_3_0 = (UiWidget) (param1);
          } else {
            stackIn_3_0 = null;
          }
          var11 = (CheckboxWidget) (stackIn_3_0);
          if (var11 != null) {
            param4 = param4 & var11.field_B;
          }
          var7 = 5592405;
          if (param4) {
            var7 = 16777215;
          }
          SoftwareRasterizer.fillRectangle(param1.field_q + param2, param1.field_v + param3, param1.field_x, param1.field_s, this.field_g);
          if (param0 != 34) {
            InsetIconLabelRenderer.isSupportedCp1252KeyCharacter(32, '￴');
          }
          var8 = param2 + param1.field_q + this.field_d;
          var9 = param3 + (param1.field_v + this.field_h);
          SoftwareRasterizer.drawRectangleShadow(var8, var9, this.field_l, this.field_e, 5592405);
          SoftwareRasterizer.fillRectangle(var8, var9, this.field_l, this.field_e, var7);
          if (var11.field_E) {
            SoftwareRasterizer.drawLine(var8, var9, this.field_l + var8, this.field_e + var9, 1);
            SoftwareRasterizer.drawLine(var8 + this.field_l, var9, var8, var9 + this.field_e, 1);
          }
          if (null != this.field_m) {
            var10 = this.field_k + this.field_l + this.field_d;
            this.field_m.drawParagraph(param1.field_w, param1.field_q + param2 + var10, this.field_f + (param1.field_v + param3), -var10 - (this.field_k - param1.field_x), -(this.field_k << 1) + param1.field_s, this.field_p, this.field_i, this.field_c, this.field_r, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_19_0 = var6;
          stackIn_19_1 = new StringBuilder().append("oh.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static RgbSprite loadRgbSpriteByName(ResourceArchive param0, String param1, int param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        String var6 = null;
        RgbSprite stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 11091) {
            var6 = (String) null;
            InsetIconLabelRenderer.createDisplayNameAvailabilityCheck((String) null, -24);
          }
          var4_int = param0.getGroupIdByName(param1, 1000);
          var5 = param0.getFileIdByName(0, param3, var4_int);
          stackIn_3_0 = IconLabelTooltip.loadFirstOpaqueSpriteById(var5, param0, var4_int, (byte) 41);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("oh.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static boolean isSupportedCp1252KeyCharacter(int param0, char param1) {
        int var3 = 0;
        char[] var2 = null;
        int var4 = 0;
        int var5 = 0;
        char[] var6 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var5 = DungeonAssault.field_K;
        try {
          if ((param1 <= 0 ||
            param1 >= 128) &&
            (param1 < 160 ||
            255 < param1)) {
            if (0 != param1) {
              var6 = MouseInput.field_d;
              var2 = var6;
              for (var3 = 0; var3 < var6.length; var3++) {
                var4 = var6[var3];
                if (param1 == var4) {
                  return true;
                }
              }
            }
            if (param0 == -161) {
              return false;
            }
            return true;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2_ref), "oh.A(" + param0 + ',' + param1 + ')');
        }
    }

    InsetIconLabelRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        this.field_c = 1;
        this.field_r = 1;
        try {
          this.field_k = param1;
          this.field_h = param6;
          this.field_p = param3;
          this.field_g = param9;
          this.field_e = param7;
          this.field_d = param5;
          this.field_i = param4;
          this.field_f = param2;
          this.field_m = param0;
          this.field_l = param8;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "oh.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ')');
        }
    }

    static {
        field_a = "Unfortunately your configuration doesn't support fullscreen mode. You could try restarting your browser and using the signed applet.";
        field_o = "Recently raided by: ";
        field_q = "Hidden Pit";
        field_b = "Reload game";
        field_j = new IntrusiveDeque();
        field_n = "Play the game without logging in just yet";
    }
}
