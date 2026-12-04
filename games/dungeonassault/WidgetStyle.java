/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetStyle {
    private boolean field_a;
    static String field_g;
    static String field_i;
    private int field_h;
    RgbSprite field_d;
    private int field_k;
    static RgbSprite field_b;
    private int field_c;
    private int field_j;
    RgbSprite[] field_e;
    private int field_f;

    final void drawWidgetAppearance(int param0, UiWidget param1, int param2, int param3, StateStyledWidget param4) {
        BitmapFont stackIn_18_0;
        String stackIn_18_1;
        int stackIn_18_2;
        int stackIn_18_3;
        int stackIn_19_4 = 0;
        int stackIn_21_2 = 0;
        int stackIn_22_3 = 0;
        int stackIn_24_3;
        int stackIn_24_4;
        int stackIn_24_5;
        int stackIn_24_6;
        int stackIn_24_7;
        int stackIn_25_8;
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        String var6 = null;
        RuntimeException var6_ref = null;
        int var7 = 0;
        WidgetStyle var8 = null;
        try {
          DungeonFrameDrawing.drawNineSliceFrame(param0 ^ 116, param1.field_s, this.field_e, param1.field_q + param3, param1.field_v + param2, param1.field_x);
          if (this.field_d != null) {
            var6_int = param3 + (param1.field_q + this.field_j);
            var7 = this.field_k + (param2 + param1.field_v);
            if (1 == param4.field_f) {
              var6_int = var6_int + (param1.field_x - this.field_d.field_E) / 2;
            }
            if (param4.field_f == 2) {
              var6_int = var6_int + (param1.field_x - this.field_d.field_E);
            }
            if (1 == param4.field_d) {
              var7 = var7 + (-this.field_d.field_G + param1.field_s) / 2;
            }
            if (param4.field_d == 2) {
              var7 = var7 + (param1.field_s - this.field_d.field_G);
            }
            this.field_d.draw(var6_int, var7);
          }
          var6 = param4.resolveDisplayText(param1, -444136767);
          if (var6 != null &&
            null != param4.field_u &&
            this.field_f >= 0) {
            stackIn_18_0 = param4.field_u;
            stackIn_18_1 = var6;
            stackIn_18_2 = param4.field_l + param1.field_q;
            stackIn_18_3 = param3;
            if (-2147483648 != this.field_j) {
              stackIn_19_4 = this.field_j;
            } else {
              stackIn_19_4 = 0;
            }
            stackIn_21_2 = stackIn_18_2 + (stackIn_18_3 + stackIn_19_4);
            if (this.field_k != -2147483648) {
              stackIn_22_3 = this.field_k;
            } else {
              stackIn_22_3 = 0;
            }
            stackIn_24_3 = stackIn_22_3 + (param4.field_e + (param1.field_v + param2));
            stackIn_24_4 = param1.field_x + (-param4.field_l - param4.field_v);
            stackIn_24_5 = -param4.field_i + param1.field_s - param4.field_e;
            stackIn_24_6 = this.field_f;
            stackIn_24_7 = this.field_h;
            if (-2147483648 == this.field_c) {
              stackIn_25_8 = 256;
            } else {
              stackIn_25_8 = this.field_c;
            }
            ((BitmapFont) (Object) stackIn_18_0).drawParagraphAlpha(stackIn_18_1, stackIn_21_2, stackIn_24_3, stackIn_24_4, stackIn_24_5, stackIn_24_6, stackIn_24_7, stackIn_25_8, param4.field_f, param4.field_d, param4.field_a);
          }
          if (param0 != 0) {
            var8 = (WidgetStyle) null;
            this.copyStyleTo(false, (WidgetStyle) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_31_0 = var6_ref;
          stackIn_31_1 = new StringBuilder().append("pi.O(").append(param0).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          stackIn_34_1 = ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(')').toString());
        }
    }

    final static boolean isAccountNameValidationPending(int param0) {
        if (param0 != -555) {
          WidgetStyle.clearStaticReferences(49);
        }
        return DelegatingCanvas.field_f == SpriteAnimationPlayer.field_d ? true : false;
    }

    final WidgetStyle setTextColor(int param0, int param1) {
        if (param0 != -7695) {
          StateStyledWidget var4 = (StateStyledWidget) null;
          this.applyStyleOverrides((UiWidget) null, (byte) 80, (WidgetStyle) null, -58, (StateStyledWidget) null, -78);
        }
        this.field_f = param1;
        return this;
    }

    final WidgetStyle setTextShadowColor(int param0, int param1) {
        this.field_h = param0;
        if (param1 != 216) {
          WidgetStyle var4 = (WidgetStyle) null;
          this.copyStyleTo(true, (WidgetStyle) null);
        }
        return this;
    }

    final static void defineMenuPageLayout(int[] param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          TextLineMetrics.field_f[param2] = param0;
          TextLineMetrics.field_b[param2] = param1;
          TextLineMetrics.field_j[param2] = param4;
          TextLineMetrics.field_h[param2] = param5;
          TextLineMetrics.field_d[param2] = param3;
          if (param6 != 0) {
            WidgetStyle.clearStaticReferences(-9);
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "pi.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    final WidgetStyle setFrameSprites(RgbSprite[] param0, boolean param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1) {
            WidgetStyle.pollAccountCreationResult((byte) 123);
          }
          this.field_e = param0;
          return this;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("pi.L(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static AccountServiceResult pollAccountCreationResult(byte param0) {
        if (GameSocketState.field_e == WhirlpoolHasher.field_i) {
          throw new IllegalStateException();
        }
        if (param0 != 80) {
          field_g = (String) null;
        }
        if (WhirlpoolHasher.field_i != SecondaryNodeDeque.field_b) {
          return null;
        }
        WhirlpoolHasher.field_i = GameSocketState.field_e;
        return MouseInput.field_b;
    }

    final void copyStyleTo(boolean param0, WidgetStyle param1) {
        param1.field_e = this.field_e;
        param1.field_d = this.field_d;
        if (!param0) {
          return;
        }
        try {
          param1.field_a = this.field_a;
          param1.field_k = this.field_k;
          param1.field_f = this.field_f;
          param1.field_h = this.field_h;
          param1.field_c = this.field_c;
          param1.field_j = this.field_j;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "pi.Q(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void drawStyledHeading(int param0, String param1, int[] param2, int param3, BitmapFont param4, int param5) {
        TexturedTitleSprite var6 = new TexturedTitleSprite(param4, param1, param2);
        if (param0 != 0) {
          return;
        }
        try {
          var6.drawAt(-param4.field_H + param5, param0 + 32, param3);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "pi.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ')');
        }
    }

    final WidgetStyle setVerticalContentOffset(int param0, int param1) {
        this.field_k = param0;
        if (param1 != -33) {
          WidgetStyle var4 = (WidgetStyle) null;
          this.copyStyleTo(true, (WidgetStyle) null);
        }
        return this;
    }

    final static IndexedSprite copyIndexedSpriteWithPalette(int param0, IndexedSprite param1, int[] param2) {
        IndexedSprite var3 = null;
        RuntimeException var3_ref = null;
        IndexedSprite stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 1) {
            WidgetStyle.clearStaticReferences(-117);
          }
          var3 = new IndexedSprite(0, 0, 0);
          var3.field_d = param1.field_d;
          var3.field_e = param1.field_e;
          var3.field_i = param2;
          var3.field_a = param1.field_a;
          var3.field_g = param1.field_g;
          var3.field_h = param1.field_h;
          var3.field_j = param1.field_j;
          var3.field_b = param1.field_b;
          stackIn_3_0 = var3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("pi.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void resetAppearance(int param0) {
        this.field_d = null;
        this.field_k = param0;
        this.field_e = null;
        this.field_f = 0;
        this.field_h = -1;
        this.field_j = 0;
        this.field_c = 256;
    }

    final WidgetStyle setHorizontalContentOffset(int param0, int param1) {
        this.field_j = param0;
        int var3 = 107 % ((param1 + 77) / 34);
        return this;
    }

    final static byte[] assembleArchivedJpeg(String param0, int param1, String param2, String param3, int param4, int param5, ResourceArchive param6) {
        Object stackIn_3_0 = null;
        byte[] stackIn_40_0 = null;
        RuntimeException stackIn_43_0 = null;
        StringBuilder stackIn_43_1 = null;
        String stackIn_44_2 = null;
        StringBuilder stackIn_46_1 = null;
        String stackIn_47_2 = null;
        StringBuilder stackIn_49_1 = null;
        String stackIn_50_2 = null;
        StringBuilder stackIn_52_1 = null;
        String stackIn_53_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        int[] var8 = null;
        byte[][] var8_array = null;
        int var9 = 0;
        int var10_int = 0;
        byte[][] var10 = null;
        int var11_int = 0;
        byte[] var11 = null;
        int var12 = 0;
        String var12_ref_String = null;
        int var13 = 0;
        int[] var14 = null;
        byte[] var15 = null;
        int[] var16 = null;
        String var17 = null;
        byte[][] var18 = null;
        byte[][] var19 = null;
        byte[] var21 = null;
        int[] var22 = null;
        byte[][] var23 = null;
        byte[][] var24 = null;
        byte[] var26 = null;
        byte[] var28 = null;
        int var9Lifetime1;
        int var9Lifetime2;
        int var10_intLifetime1;
        int var10_intLifetime2;
        int var11_intLifetime1;
        int var11_intLifetime2;
        var13 = DungeonAssault.field_K;
        try {
          if (!param6.tryLoadGroupByName(false, param3)) {
            stackIn_3_0 = null;
            return (byte[]) (stackIn_3_0);
          }
          var15 = param6.getFileByName(param3 + "/" + param0, param2, (byte) -115);
          var28 = var15;
          if (var15 == null) {
            return null;
          }
          DraggableWidgetContainer.field_J.position = 0;
          DraggableWidgetContainer.field_J.writeByte(6, 255);
          DraggableWidgetContainer.field_J.writeByte(param1 ^ 6, 216);
          DraggableWidgetContainer.field_J.writeByte(6, 255);
          DraggableWidgetContainer.field_J.writeByte(6, 224);
          DraggableWidgetContainer.field_J.writeShort(16, -121);
          var22 = AgeValidator.field_o;
          var16 = var22;
          var14 = var16;
          var8 = var14;
          for (var9 = 0; var9 < var22.length; var9++) {
            var10_int = var22[var9];
            DraggableWidgetContainer.field_J.writeByte(6, var10_int);
          }
          DraggableWidgetContainer.field_J.writeShort(258, param1 ^ -91);
          DraggableWidgetContainer.field_J.writeByte(6, 0);
          DraggableWidgetContainer.field_J.writeShort(1, -110);
          DraggableWidgetContainer.field_J.writeShort(1, -109);
          DraggableWidgetContainer.field_J.writeByte(6, 0);
          DraggableWidgetContainer.field_J.writeByte(6, 0);
          DraggableWidgetContainer.field_J.writeByte(6, 255);
          DraggableWidgetContainer.field_J.writeByte(6, 219);
          var23 = new byte[4][];
          var18 = var23;
          var8_array = var18;
          var9Lifetime1 = 2;
          for (var10_intLifetime1 = 0; 4 > var10_intLifetime1; var10_intLifetime1++) {
            var17 = "qt" + var10_intLifetime1;
            if (param6.hasFileName(var17, param3, (byte) -82)) {
              var8_array[var10_intLifetime1] = param6.getFileByName(param3, var17, (byte) -107);
              var9Lifetime1 = var9Lifetime1 + var23[var10_intLifetime1].length;
            }
          }
          DraggableWidgetContainer.field_J.writeShort(var9Lifetime1, param1 - 108);
          for (var10_intLifetime2 = 0; var10_intLifetime2 < 4; var10_intLifetime2++) {
            if (var23[var10_intLifetime2] != null) {
              DraggableWidgetContainer.field_J.writeBytes(var23[var10_intLifetime2], 1, var23[var10_intLifetime2].length, 0);
            }
          }
          DraggableWidgetContainer.field_J.writeByte(6, 255);
          DraggableWidgetContainer.field_J.writeByte(6, 192);
          DraggableWidgetContainer.field_J.writeShort(17, -88);
          DraggableWidgetContainer.field_J.writeByte(6, 8);
          DraggableWidgetContainer.field_J.writeShort(param4, param1 ^ -113);
          DraggableWidgetContainer.field_J.writeShort(param5, -99);
          DraggableWidgetContainer.field_J.writeByte(6, 3);
          DraggableWidgetContainer.field_J.writeByte(6, 1);
          DraggableWidgetContainer.field_J.writeByte(6, 34);
          DraggableWidgetContainer.field_J.writeByte(param1 ^ 6, 0);
          DraggableWidgetContainer.field_J.writeByte(6, 2);
          DraggableWidgetContainer.field_J.writeByte(6, 17);
          DraggableWidgetContainer.field_J.writeByte(6, 1);
          DraggableWidgetContainer.field_J.writeByte(param1 ^ 6, 3);
          DraggableWidgetContainer.field_J.writeByte(6, 17);
          DraggableWidgetContainer.field_J.writeByte(6, 1);
          DraggableWidgetContainer.field_J.writeByte(param1 + 6, 255);
          DraggableWidgetContainer.field_J.writeByte(6, 196);
          var24 = new byte[32][];
          var19 = var24;
          var10 = var19;
          var9Lifetime2 = 2;
          for (var11_int = 0; var11_int < 32; var11_int++) {
            var12_ref_String = "ht" + var11_int;
            if (param6.hasFileName(var12_ref_String, param3, (byte) -82)) {
              var10[var11_int] = param6.getFileByName(param3, var12_ref_String, (byte) -125);
              var9Lifetime2 = var9Lifetime2 + var24[var11_int].length;
            }
          }
          DraggableWidgetContainer.field_J.writeShort(var9Lifetime2, -100);
          for (var11_intLifetime1 = 0; var11_intLifetime1 < 32; var11_intLifetime1++) {
            if (var24[var11_intLifetime1] != null) {
              DraggableWidgetContainer.field_J.writeBytes(var24[var11_intLifetime1], param1 ^ 1, var24[var11_intLifetime1].length, 0);
            }
          }
          DraggableWidgetContainer.field_J.writeByte(6, 255);
          DraggableWidgetContainer.field_J.writeByte(6, 218);
          DraggableWidgetContainer.field_J.writeShort(12, -128);
          DraggableWidgetContainer.field_J.writeByte(6, 3);
          DraggableWidgetContainer.field_J.writeByte(6, 1);
          DraggableWidgetContainer.field_J.writeByte(6, 0);
          DraggableWidgetContainer.field_J.writeByte(6, 2);
          DraggableWidgetContainer.field_J.writeByte(6, 17);
          DraggableWidgetContainer.field_J.writeByte(6, 3);
          DraggableWidgetContainer.field_J.writeByte(6, 17);
          DraggableWidgetContainer.field_J.writeByte(6, 0);
          DraggableWidgetContainer.field_J.writeByte(param1 ^ 6, 63);
          DraggableWidgetContainer.field_J.writeByte(param1 + 6, 0);
          for (var11_intLifetime2 = param1; var11_intLifetime2 < var28.length; var11_intLifetime2++) {
            var12 = var28[var11_intLifetime2];
            DraggableWidgetContainer.field_J.writeByte(6, var12);
            if (255 == (255 & var12)) {
              DraggableWidgetContainer.field_J.writeByte(6, 0);
            }
          }
          DraggableWidgetContainer.field_J.writeByte(6, 255);
          DraggableWidgetContainer.field_J.writeByte(6, 217);
          var26 = new byte[DraggableWidgetContainer.field_J.position];
          var21 = var26;
          var11 = var21;
          ArrayBlockSupport.copyByteRange(DraggableWidgetContainer.field_J.payload, 0, var26, 0, DraggableWidgetContainer.field_J.position);
          stackIn_40_0 = var11;
          return stackIn_40_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_43_0 = var7;
          stackIn_43_1 = new StringBuilder().append("pi.F(");
          if (param0 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          stackIn_46_1 = ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_47_2 = "null";
          } else {
            stackIn_47_2 = "{...}";
          }
          stackIn_49_1 = ((StringBuilder) (Object) stackIn_46_1).append(stackIn_47_2).append(',');
          if (param3 == null) {
            stackIn_50_2 = "null";
          } else {
            stackIn_50_2 = "{...}";
          }
          stackIn_52_1 = ((StringBuilder) (Object) stackIn_49_1).append(stackIn_50_2).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_53_2 = "null";
          } else {
            stackIn_53_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_52_1).append(stackIn_53_2).append(')').toString());
        }
    }

    final void applyStyleOverrides(UiWidget param0, byte param1, WidgetStyle param2, int param3, StateStyledWidget param4, int param5) {
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        int[] var8 = null;
        try {
          if (this.field_a) {
            param2.drawWidgetAppearance(0, param0, param3, param5, param4);
            param2.resetAppearance(0);
          }
          if (this.field_e != null) {
            param2.field_e = this.field_e;
          }
          if (this.field_c != -2147483648) {
            param2.field_c = this.field_c;
          }
          if (this.field_j != -2147483648) {
            param2.field_j = this.field_j;
          }
          if (this.field_h >= -1) {
            param2.field_h = this.field_h;
          }
          if (param1 != 100) {
            var8 = (int[]) null;
            WidgetStyle.copyIndexedSpriteWithPalette(-106, (IndexedSprite) null, (int[]) null);
          }
          if (this.field_k != -2147483648) {
            param2.field_k = this.field_k;
          }
          if (this.field_f >= -1) {
            param2.field_f = this.field_f;
          }
          if (null != this.field_d) {
            param2.field_d = this.field_d;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_25_0 = var7;
          stackIn_25_1 = new StringBuilder().append("pi.J(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          stackIn_28_1 = ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          stackIn_31_1 = ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param5).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_g = null;
        field_b = null;
        field_i = null;
        if (param0 != 11877) {
          field_i = (String) null;
        }
    }

    final WidgetStyle setDrawBaseBeforeOverrides(byte param0, boolean param1) {
        this.field_a = param1 ? true : false;
        if (param0 >= -34) {
          this.setTextColor(10, 73);
        }
        return this;
    }

    WidgetStyle() {
        this.field_a = false;
        this.field_h = -2;
        this.field_d = null;
        this.field_j = -2147483648;
        this.field_c = -2147483648;
        this.field_k = -2147483648;
        this.field_e = null;
        this.field_f = -2;
    }

    static {
        field_g = "Pick an adjacent room, or select another party leader.";
        field_i = "SELECT RAIDERS";
    }
}
