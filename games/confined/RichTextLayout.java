/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RichTextLayout extends TextLayout {
    private int field_r;
    private int field_m;
    private int field_n;
    private boolean field_q;
    private BitmapFont field_l;
    private int field_p;
    static ShipGlowRenderSupport field_s;
    static int field_t;
    static int field_k;
    private String field_u;
    private int field_o;

    final void layoutSingleLineCentered(int param0, int param1, int param2, String param3, BitmapFont param4) {
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        TextLineMetrics var6 = null;
        RuntimeException var6_ref = null;
        int var7 = 0;
        int var8 = 0;
        try {
          if (param3 == null) {
            this.field_c = null;
            return;
          }
          if (this.field_l == param4 &&
            this.field_q &&
            this.field_n == 1 &&
            this.field_u != null &&
            this.field_u.equals(param3)) {
            return;
          }
          this.field_l = param4;
          this.field_n = 1;
          this.field_q = true;
          var6 = this.initializeSingleLineMetrics(param2, (byte) -123, param4, param3);
          var7 = param4.stringWidth(param3);
          var6.field_e[0] = param0 - (var7 >> 1);
          var6.field_e[param3.length()] = (var7 >> 1) + param0;
          var8 = -98 % ((param1 - 34) / 43);
          BytePayloadReadRequest.computeJustifiedCaretPositions(param4, var6, param3, 0, 3694);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_26_0 = var6_ref;
          stackIn_26_1 = new StringBuilder().append("c.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',');
          if (param4 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(')').toString());
        }
    }

    final void layoutSingleLineLeftAligned(int param0, int param1, byte param2, BitmapFont param3, String param4) {
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        TextLineMetrics var6 = null;
        RuntimeException var6_ref = null;
        try {
          if (null == param4) {
            this.field_c = null;
            return;
          }
          if (this.field_l == param3 &&
            this.field_q &&
            0 == this.field_n &&
            null != this.field_u &&
            this.field_u.equals(param4)) {
            return;
          }
          this.field_n = 0;
          this.field_l = param3;
          this.field_q = true;
          this.field_u = param4;
          var6 = this.initializeSingleLineMetrics(param0, (byte) -107, param3, param4);
          if (param2 != -24) {
            this.field_o = -118;
          }
          var6.field_e[0] = param1;
          var6.field_e[param4.length()] = param1 + param3.stringWidth(param4);
          BytePayloadReadRequest.computeJustifiedCaretPositions(param3, var6, param4, 0, 3694);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_29_0 = var6_ref;
          stackIn_29_1 = new StringBuilder().append("c.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',');
          if (param4 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(')').toString());
        }
    }

    public static void clearAppletStyleReference(byte param0) {
        try {
          field_s = null;
          int var1_int = -18 / ((param0 - 5) / 58);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "c.B(" + param0 + ')');
        }
    }

    private final TextLineMetrics initializeSingleLineMetrics(int param0, byte param1, BitmapFont param2, String param3) {
        TextLineMetrics var5 = null;
        RuntimeException var5_ref = null;
        TextLineMetrics stackIn_4_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 >= -79) {
            RichTextLayout.loadLocalizedGameText(true, (ResourceArchive) null);
          }
          var5 = new TextLineMetrics(-param2.field_C + param0, param2.field_D + param0, param3.length());
          this.field_c = new TextLineMetrics[]{var5};
          stackIn_4_0 = var5;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_8_0 = var5_ref;
          stackIn_8_1 = new StringBuilder().append("c.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final void layoutWrappedText(String param0, int param1, int param2, int param3, int param4, int param5, int param6, BitmapFont param7) {
        TextLineMetrics discarded$0 = null;
        TextLineMetrics stackIn_66_0;
        TextLineMetrics stackIn_66_1;
        int stackIn_66_2;
        int stackIn_66_3;
        TextLineMetrics stackIn_67_0 = null;
        TextLineMetrics stackIn_67_1 = null;
        int stackIn_67_4 = 0;
        BitmapFont stackIn_73_0 = null;
        TextLineMetrics stackIn_73_1 = null;
        String stackIn_73_2 = null;
        int stackIn_74_3;
        RuntimeException stackIn_80_0 = null;
        StringBuilder stackIn_80_1 = null;
        String stackIn_81_2 = null;
        StringBuilder stackIn_84_1 = null;
        String stackIn_85_2 = null;
        RuntimeException decompiledCaughtException = null;
        String[] var9 = null;
        RuntimeException var9_ref = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        String var13 = null;
        TextLineMetrics var14 = null;
        int var15 = 0;
        int var12Lifetime1;
        var15 = Confined.field_J ? 1 : 0;
        try {
          if (param5 == 0) {
            param5 = param7.field_v;
          }
          if (param3 != 3) {
            discarded$0 = this.initializeSingleLineMetrics(114, (byte) 78, (BitmapFont) null, (String) null);
          }
          if (param0 == null) {
            this.field_c = null;
            return;
          }
          if (param7 == this.field_l &&
            !this.field_q &&
            ~param2 == ~this.field_n &&
            ~this.field_p == ~param4 &&
            this.field_r == param5 &&
            ~param6 == ~this.field_m &&
            param1 == this.field_o &&
            null != this.field_u &&
            this.field_u.equals(param0)) {
            return;
          }
          this.field_n = param2;
          this.field_p = param4;
          this.field_r = param5;
          this.field_m = param6;
          this.field_l = param7;
          this.field_q = false;
          this.field_u = param0;
          this.field_o = param1;
          var9 = new String[param7.lineCount(param0, param1) + 1];
          var10 = Math.max(1, param7.wrapText(param0, new int[]{param1}, var9));
          if (this.field_p == 3 &&
            var10 == 1) {
            this.field_p = 1;
          }
          boolean decompiledFrameRemainder0 = true;
          if (this.field_p == 0) {
            var11 = param7.field_C;
            decompiledFrameRemainder0 = (var15 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (this.field_p != 1) {
              if (this.field_p != 2) {
                var12 = (-(this.field_r * var10) + this.field_m) / (var10 + 1);
                if (var12 < 0) {
                  var12 = 0;
                }
                var11 = var12 + param7.field_C;
                this.field_r = this.field_r + var12;
                if (var15 != 0) {
                  var11 = -param7.field_D + this.field_m - this.field_r * var10;
                  var11 = (this.field_m - var10 * this.field_r >> 1) + param7.field_C;
                }
              } else {
                var11 = -param7.field_D + this.field_m - this.field_r * var10;
                if (var15 != 0) {
                  var11 = (this.field_m - var10 * this.field_r >> 1) + param7.field_C;
                }
              }
            } else {
              var11 = (this.field_m - var10 * this.field_r >> 1) + param7.field_C;
            }
          }
          this.field_c = new TextLineMetrics[var10];
          var12Lifetime1 = 0;
          while (var12Lifetime1 < var10) {
            var13 = var9[var12Lifetime1];
            if (var15 != 0) {
              return;
            }
            stackIn_66_0 = null;
            stackIn_66_1 = null;
            stackIn_66_2 = var11 - param7.field_C;
            stackIn_66_3 = param7.field_D + var11;
            if (null != var13) {
              stackIn_67_0 = null;
              stackIn_67_1 = null;
              stackIn_67_4 = var13.length();
            } else {
              stackIn_67_0 = null;
              stackIn_67_1 = null;
              stackIn_67_4 = 0;
            }
            var14 = new TextLineMetrics(stackIn_66_2, stackIn_66_3, stackIn_67_4);
            var14.field_e[0] = 0;
            if (var13 != null) {
              var14.field_e[var13.length()] = param7.stringWidth(var13);
              stackIn_73_0 = (BitmapFont) (param7);
              stackIn_73_1 = var14;
              stackIn_73_2 = var13;
              if (3 == param2) {
                stackIn_74_3 = this.computeJustificationStep(param7.stringWidth(var13), param1, param3 ^ 28437, var13);
              } else {
                stackIn_74_3 = 0;
              }
              BytePayloadReadRequest.computeJustifiedCaretPositions(stackIn_73_0, stackIn_73_1, stackIn_73_2, stackIn_74_3, 3694);
            }
            var11 = var11 + param5;
            this.field_c[var12Lifetime1] = var14;
            var12Lifetime1++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9_ref = decompiledCaughtException;
          stackIn_80_0 = var9_ref;
          stackIn_80_1 = new StringBuilder().append("c.H(");
          if (param0 == null) {
            stackIn_81_2 = "null";
          } else {
            stackIn_81_2 = "{...}";
          }
          stackIn_84_1 = ((StringBuilder) (Object) stackIn_80_1).append(stackIn_81_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_85_2 = "null";
          } else {
            stackIn_85_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_80_0), ((StringBuilder) (Object) stackIn_84_1).append(stackIn_85_2).append(')').toString());
        }
    }

    final static AccountServiceResult pollAccountNameCheck(String param0, int param1) {
        RuntimeException var2 = null;
        Object stackIn_7_0 = null;
        AccountServiceResult stackIn_13_0 = null;
        Object stackIn_15_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 <= 71) {
            RichTextLayout.pollAccountNameCheck((String) null, 38);
          }
          if (RichTextWidget.field_S == ValidatedTextField.field_fb) {
            stackIn_7_0 = null;
            return (AccountServiceResult) (stackIn_7_0);
          }
          if (RichTextWidget.field_S == CheckboxRenderer.field_a &&
            param0.equals(MovingTunnelEntity.field_F)) {
            RichTextWidget.field_S = PendingAccountFormState.field_a;
            stackIn_13_0 = IntrusiveDeque.field_e;
            return stackIn_13_0;
          }
          IntrusiveDeque.field_e = null;
          MovingTunnelEntity.field_F = param0;
          RichTextWidget.field_S = ValidatedTextField.field_fb;
          stackIn_15_0 = null;
          return (AccountServiceResult) (stackIn_15_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_19_0 = var2;
          stackIn_19_1 = new StringBuilder().append("c.F(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(')').toString());
        }
    }

    final void layoutSingleLineRightAligned(BitmapFont param0, String param1, int param2, int param3, int param4) {
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        TextLineMetrics var6 = null;
        RuntimeException var6_ref = null;
        try {
          if (null == param1) {
            this.field_c = null;
            return;
          }
          if (this.field_l == param0 &&
            this.field_q &&
            this.field_n == 2 &&
            null != this.field_u &&
            this.field_u.equals(param1)) {
            return;
          }
          this.field_u = param1;
          this.field_n = 2;
          this.field_q = true;
          this.field_l = param0;
          var6 = this.initializeSingleLineMetrics(param2, (byte) -93, param0, param1);
          var6.field_e[0] = -param0.stringWidth(param1) + param3;
          if (param4 > -85) {
            this.field_q = true;
          }
          var6.field_e[param1.length()] = param3;
          BytePayloadReadRequest.computeJustifiedCaretPositions(param0, var6, param1, 0, 3694);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_27_0 = var6_ref;
          stackIn_27_1 = new StringBuilder().append("c.G(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_31_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void loadLocalizedGameText(boolean param0, ResourceArchive param1) {
        RuntimeException stackIn_698_0 = null;
        StringBuilder stackIn_698_1 = null;
        String stackIn_699_2 = null;
        RuntimeException decompiledCaughtException = null;
        byte[] var2 = null;
        RuntimeException var2_ref = null;
        byte[] var2Lifetime1;
        byte[] var2Lifetime2;
        byte[] var2Lifetime3;
        byte[] var2Lifetime4;
        byte[] var2Lifetime5;
        byte[] var2Lifetime6;
        byte[] var2Lifetime7;
        byte[] var2Lifetime8;
        byte[] var2Lifetime9;
        byte[] var2Lifetime10;
        byte[] var2Lifetime11;
        byte[] var2Lifetime12;
        byte[] var2Lifetime13;
        byte[] var2Lifetime14;
        byte[] var2Lifetime15;
        byte[] var2Lifetime16;
        byte[] var2Lifetime17;
        byte[] var2Lifetime18;
        byte[] var2Lifetime19;
        byte[] var2Lifetime20;
        byte[] var2Lifetime21;
        byte[] var2Lifetime22;
        byte[] var2Lifetime23;
        byte[] var2Lifetime24;
        byte[] var2Lifetime25;
        byte[] var2Lifetime26;
        byte[] var2Lifetime27;
        byte[] var2Lifetime28;
        byte[] var2Lifetime29;
        byte[] var2Lifetime30;
        byte[] var2Lifetime31;
        byte[] var2Lifetime32;
        byte[] var2Lifetime33;
        byte[] var2Lifetime34;
        byte[] var2Lifetime35;
        byte[] var2Lifetime36;
        byte[] var2Lifetime37;
        byte[] var2Lifetime38;
        byte[] var2Lifetime39;
        byte[] var2Lifetime40;
        byte[] var2Lifetime41;
        byte[] var2Lifetime42;
        byte[] var2Lifetime43;
        byte[] var2Lifetime44;
        byte[] var2Lifetime45;
        byte[] var2Lifetime46;
        byte[] var2Lifetime47;
        byte[] var2Lifetime48;
        byte[] var2Lifetime49;
        byte[] var2Lifetime50;
        byte[] var2Lifetime51;
        byte[] var2Lifetime52;
        byte[] var2Lifetime53;
        byte[] var2Lifetime54;
        byte[] var2Lifetime55;
        byte[] var2Lifetime56;
        byte[] var2Lifetime57;
        byte[] var2Lifetime58;
        byte[] var2Lifetime59;
        byte[] var2Lifetime60;
        byte[] var2Lifetime61;
        byte[] var2Lifetime62;
        byte[] var2Lifetime63;
        byte[] var2Lifetime64;
        byte[] var2Lifetime65;
        byte[] var2Lifetime66;
        byte[] var2Lifetime67;
        byte[] var2Lifetime68;
        byte[] var2Lifetime69;
        byte[] var2Lifetime70;
        byte[] var2Lifetime71;
        byte[] var2Lifetime72;
        byte[] var2Lifetime73;
        byte[] var2Lifetime74;
        byte[] var2Lifetime75;
        byte[] var2Lifetime76;
        byte[] var2Lifetime77;
        byte[] var2Lifetime78;
        byte[] var2Lifetime79;
        byte[] var2Lifetime80;
        byte[] var2Lifetime81;
        byte[] var2Lifetime82;
        byte[] var2Lifetime83;
        byte[] var2Lifetime84;
        byte[] var2Lifetime85;
        byte[] var2Lifetime86;
        byte[] var2Lifetime87;
        byte[] var2Lifetime88;
        byte[] var2Lifetime89;
        byte[] var2Lifetime90;
        byte[] var2Lifetime91;
        byte[] var2Lifetime92;
        byte[] var2Lifetime93;
        byte[] var2Lifetime94;
        byte[] var2Lifetime95;
        byte[] var2Lifetime96;
        byte[] var2Lifetime97;
        byte[] var2Lifetime98;
        byte[] var2Lifetime99;
        byte[] var2Lifetime100;
        byte[] var2Lifetime101;
        byte[] var2Lifetime102;
        byte[] var2Lifetime103;
        byte[] var2Lifetime104;
        byte[] var2Lifetime105;
        byte[] var2Lifetime106;
        byte[] var2Lifetime107;
        byte[] var2Lifetime108;
        byte[] var2Lifetime109;
        byte[] var2Lifetime110;
        byte[] var2Lifetime111;
        byte[] var2Lifetime112;
        byte[] var2Lifetime113;
        byte[] var2Lifetime114;
        byte[] var2Lifetime115;
        byte[] var2Lifetime116;
        byte[] var2Lifetime117;
        byte[] var2Lifetime118;
        byte[] var2Lifetime119;
        byte[] var2Lifetime120;
        byte[] var2Lifetime121;
        byte[] var2Lifetime122;
        byte[] var2Lifetime123;
        byte[] var2Lifetime124;
        byte[] var2Lifetime125;
        byte[] var2Lifetime126;
        byte[] var2Lifetime127;
        byte[] var2Lifetime128;
        byte[] var2Lifetime129;
        byte[] var2Lifetime130;
        byte[] var2Lifetime131;
        byte[] var2Lifetime132;
        byte[] var2Lifetime133;
        byte[] var2Lifetime134;
        byte[] var2Lifetime135;
        byte[] var2Lifetime136;
        byte[] var2Lifetime137;
        byte[] var2Lifetime138;
        byte[] var2Lifetime139;
        byte[] var2Lifetime140;
        byte[] var2Lifetime141;
        byte[] var2Lifetime142;
        byte[] var2Lifetime143;
        byte[] var2Lifetime144;
        byte[] var2Lifetime145;
        byte[] var2Lifetime146;
        byte[] var2Lifetime147;
        byte[] var2Lifetime148;
        byte[] var2Lifetime149;
        byte[] var2Lifetime150;
        byte[] var2Lifetime151;
        byte[] var2Lifetime152;
        byte[] var2Lifetime153;
        byte[] var2Lifetime154;
        byte[] var2Lifetime155;
        byte[] var2Lifetime156;
        byte[] var2Lifetime157;
        byte[] var2Lifetime158;
        byte[] var2Lifetime159;
        byte[] var2Lifetime160;
        byte[] var2Lifetime161;
        byte[] var2Lifetime162;
        byte[] var2Lifetime163;
        byte[] var2Lifetime164;
        byte[] var2Lifetime165;
        byte[] var2Lifetime166;
        byte[] var2Lifetime167;
        byte[] var2Lifetime168;
        byte[] var2Lifetime169;
        byte[] var2Lifetime170;
        byte[] var2Lifetime171;
        byte[] var2Lifetime172;
        byte[] var2Lifetime173;
        byte[] var2Lifetime174;
        byte[] var2Lifetime175;
        byte[] var2Lifetime176;
        byte[] var2Lifetime177;
        byte[] var2Lifetime178;
        byte[] var2Lifetime179;
        byte[] var2Lifetime180;
        byte[] var2Lifetime181;
        byte[] var2Lifetime182;
        byte[] var2Lifetime183;
        byte[] var2Lifetime184;
        byte[] var2Lifetime185;
        byte[] var2Lifetime186;
        byte[] var2Lifetime187;
        byte[] var2Lifetime188;
        byte[] var2Lifetime189;
        byte[] var2Lifetime190;
        byte[] var2Lifetime191;
        byte[] var2Lifetime192;
        byte[] var2Lifetime193;
        byte[] var2Lifetime194;
        byte[] var2Lifetime195;
        byte[] var2Lifetime196;
        byte[] var2Lifetime197;
        try {
          PrimaryNodeDeque.field_e = param1;
          var2 = ChargeCannonProjectile.readLocalizedGameTextBytes("keycode_energyweapon1", (byte) 101);
          if (null != var2) {
            StageDirector.field_u = 255 & var2[0];
          }
          var2Lifetime1 = ChargeCannonProjectile.readLocalizedGameTextBytes("keycode_energyweapon2", (byte) 87);
          if (var2Lifetime1 != null) {
            DialogFrameAndTextSupport.field_b = var2Lifetime1[0] & 255;
          }
          var2Lifetime2 = ChargeCannonProjectile.readLocalizedGameTextBytes("keycode_energyweapon3", (byte) 85);
          if (var2Lifetime2 != null) {
            GzipDecompressor.field_b = var2Lifetime2[0] & 255;
          }
          var2Lifetime3 = ChargeCannonProjectile.readLocalizedGameTextBytes("keycode_energyweapon4", (byte) 84);
          if (null != var2Lifetime3) {
            IncomingChatMessage.field_e = 255 & var2Lifetime3[0];
          }
          var2Lifetime4 = ChargeCannonProjectile.readLocalizedGameTextBytes("keycode_missile1", (byte) 123);
          if (null != var2Lifetime4) {
            ArchiveSourceManager.field_d = var2Lifetime4[0] & 255;
          }
          var2Lifetime5 = ChargeCannonProjectile.readLocalizedGameTextBytes("keycode_missile2", (byte) 55);
          if (null != var2Lifetime5) {
            StripedProgressWidget.field_W = 255 & var2Lifetime5[0];
          }
          var2Lifetime6 = ChargeCannonProjectile.readLocalizedGameTextBytes("keycode_missile3", (byte) 62);
          if (null != var2Lifetime6) {
            DefaultTextWidgetRenderer.field_l = 255 & var2Lifetime6[0];
          }
          var2Lifetime7 = ChargeCannonProjectile.readLocalizedGameTextBytes("keycode_missile4", (byte) 103);
          if (null != var2Lifetime7) {
            PcmOutputWorker.field_f = var2Lifetime7[0] & 255;
          }
          var2Lifetime8 = ChargeCannonProjectile.readLocalizedGameTextBytes("keyname_energyweapon1", (byte) 52);
          if (var2Lifetime8 != null) {
            EntityShieldEffects.field_k = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime8);
          }
          var2Lifetime9 = ChargeCannonProjectile.readLocalizedGameTextBytes("keyname_energyweapon2", (byte) 38);
          if (var2Lifetime9 != null) {
            UiTheme.field_r = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime9);
          }
          var2Lifetime10 = ChargeCannonProjectile.readLocalizedGameTextBytes("keyname_energyweapon3", (byte) 101);
          if (null != var2Lifetime10) {
            AccountAndHighscoreSubmission.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime10);
          }
          var2Lifetime11 = ChargeCannonProjectile.readLocalizedGameTextBytes("keyname_energyweapon4", (byte) 55);
          if (var2Lifetime11 != null) {
            AwtRasterBuffer.field_g = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime11);
          }
          var2Lifetime12 = ChargeCannonProjectile.readLocalizedGameTextBytes("keyname_missile1", (byte) 62);
          if (var2Lifetime12 != null) {
            BitLengthAndHudAssets.field_d = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime12);
          }
          var2Lifetime13 = ChargeCannonProjectile.readLocalizedGameTextBytes("keyname_missile2", (byte) 35);
          if (null != var2Lifetime13) {
            DropTargetWidgetContainer.field_L = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime13);
          }
          var2Lifetime14 = ChargeCannonProjectile.readLocalizedGameTextBytes("keyname_missile3", (byte) 50);
          if (null != var2Lifetime14) {
            HighscoresRequest.field_x = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime14);
          }
          var2Lifetime15 = ChargeCannonProjectile.readLocalizedGameTextBytes("keyname_missile4", (byte) 72);
          if (var2Lifetime15 != null) {
            PlayerEnergyBolt.field_db = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime15);
          }
          var2Lifetime16 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,0", (byte) 127);
          if (var2Lifetime16 != null) {
            MeshMaterial.field_b[0] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime16);
          }
          var2Lifetime17 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,1", (byte) 62);
          if (null != var2Lifetime17) {
            MeshMaterial.field_b[1] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime17);
          }
          var2Lifetime18 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,2", (byte) 106);
          if (var2Lifetime18 != null) {
            MeshMaterial.field_b[2] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime18);
          }
          var2Lifetime19 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,3", (byte) 64);
          if (null != var2Lifetime19) {
            MeshMaterial.field_b[3] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime19);
          }
          var2Lifetime20 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,4", (byte) 30);
          if (null != var2Lifetime20) {
            MeshMaterial.field_b[4] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime20);
          }
          var2Lifetime21 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,5", (byte) 120);
          if (null != var2Lifetime21) {
            MeshMaterial.field_b[5] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime21);
          }
          var2Lifetime22 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,6", (byte) 94);
          if (var2Lifetime22 != null) {
            MeshMaterial.field_b[6] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime22);
          }
          var2Lifetime23 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,7", (byte) 87);
          if (null != var2Lifetime23) {
            MeshMaterial.field_b[7] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime23);
          }
          var2Lifetime24 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,8", (byte) 110);
          if (null != var2Lifetime24) {
            MeshMaterial.field_b[8] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime24);
          }
          var2Lifetime25 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,9", (byte) 28);
          if (null != var2Lifetime25) {
            MeshMaterial.field_b[9] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime25);
          }
          var2Lifetime26 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,10", (byte) 93);
          if (var2Lifetime26 != null) {
            MeshMaterial.field_b[10] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime26);
          }
          var2Lifetime27 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,11", (byte) 65);
          if (null != var2Lifetime27) {
            MeshMaterial.field_b[11] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime27);
          }
          var2Lifetime28 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,12", (byte) 61);
          if (var2Lifetime28 != null) {
            MeshMaterial.field_b[12] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime28);
          }
          var2Lifetime29 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,13", (byte) 84);
          if (var2Lifetime29 != null) {
            MeshMaterial.field_b[13] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime29);
          }
          if (!param0) {
            return;
          }
          var2Lifetime30 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,14", (byte) 122);
          if (null != var2Lifetime30) {
            MeshMaterial.field_b[14] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime30);
          }
          var2Lifetime31 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,15", (byte) 52);
          if (null != var2Lifetime31) {
            MeshMaterial.field_b[15] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime31);
          }
          var2Lifetime32 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,16", (byte) 94);
          if (var2Lifetime32 != null) {
            MeshMaterial.field_b[16] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime32);
          }
          var2Lifetime33 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,17", (byte) 91);
          if (null != var2Lifetime33) {
            MeshMaterial.field_b[17] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime33);
          }
          var2Lifetime34 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,18", (byte) 44);
          if (null != var2Lifetime34) {
            MeshMaterial.field_b[18] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime34);
          }
          var2Lifetime35 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_names,19", (byte) 47);
          if (var2Lifetime35 != null) {
            MeshMaterial.field_b[19] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime35);
          }
          var2Lifetime36 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,0", (byte) 70);
          if (var2Lifetime36 != null) {
            ArchiveNetworkClient.field_c[0] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime36);
          }
          var2Lifetime37 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,1", (byte) 85);
          if (var2Lifetime37 != null) {
            ArchiveNetworkClient.field_c[1] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime37);
          }
          var2Lifetime38 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,2", (byte) 110);
          if (null != var2Lifetime38) {
            ArchiveNetworkClient.field_c[2] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime38);
          }
          var2Lifetime39 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,3", (byte) 34);
          if (var2Lifetime39 != null) {
            ArchiveNetworkClient.field_c[3] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime39);
          }
          var2Lifetime40 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,4", (byte) 72);
          if (null != var2Lifetime40) {
            ArchiveNetworkClient.field_c[4] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime40);
          }
          var2Lifetime41 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,5", (byte) 77);
          if (null != var2Lifetime41) {
            ArchiveNetworkClient.field_c[5] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime41);
          }
          var2Lifetime42 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,6", (byte) 42);
          if (var2Lifetime42 != null) {
            ArchiveNetworkClient.field_c[6] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime42);
          }
          var2Lifetime43 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,7", (byte) 36);
          if (var2Lifetime43 != null) {
            ArchiveNetworkClient.field_c[7] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime43);
          }
          var2Lifetime44 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,8", (byte) 76);
          if (null != var2Lifetime44) {
            ArchiveNetworkClient.field_c[8] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime44);
          }
          var2Lifetime45 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,9", (byte) 108);
          if (null != var2Lifetime45) {
            ArchiveNetworkClient.field_c[9] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime45);
          }
          var2Lifetime46 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,10", (byte) 106);
          if (var2Lifetime46 != null) {
            ArchiveNetworkClient.field_c[10] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime46);
          }
          var2Lifetime47 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,11", (byte) 114);
          if (null != var2Lifetime47) {
            ArchiveNetworkClient.field_c[11] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime47);
          }
          var2Lifetime48 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,12", (byte) 62);
          if (null != var2Lifetime48) {
            ArchiveNetworkClient.field_c[12] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime48);
          }
          var2Lifetime49 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,13", (byte) 59);
          if (null != var2Lifetime49) {
            ArchiveNetworkClient.field_c[13] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime49);
          }
          var2Lifetime50 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,14", (byte) 53);
          if (var2Lifetime50 != null) {
            ArchiveNetworkClient.field_c[14] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime50);
          }
          var2Lifetime51 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,15", (byte) 33);
          if (null != var2Lifetime51) {
            ArchiveNetworkClient.field_c[15] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime51);
          }
          var2Lifetime52 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,16", (byte) 123);
          if (var2Lifetime52 != null) {
            ArchiveNetworkClient.field_c[16] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime52);
          }
          var2Lifetime53 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,17", (byte) 57);
          if (null != var2Lifetime53) {
            ArchiveNetworkClient.field_c[17] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime53);
          }
          var2Lifetime54 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,18", (byte) 111);
          if (null != var2Lifetime54) {
            ArchiveNetworkClient.field_c[18] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime54);
          }
          var2Lifetime55 = ChargeCannonProjectile.readLocalizedGameTextBytes("achievement_criteria,19", (byte) 47);
          if (var2Lifetime55 != null) {
            ArchiveNetworkClient.field_c[19] = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime55);
          }
          var2Lifetime56 = ChargeCannonProjectile.readLocalizedGameTextBytes("clickToSkip", (byte) 83);
          if (var2Lifetime56 != null) {
            PrimaryNodeDeque.field_c = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime56);
          }
          var2Lifetime57 = ChargeCannonProjectile.readLocalizedGameTextBytes("oneMetreToLevelN", (byte) 88);
          if (var2Lifetime57 != null) {
            MovingTunnelEntity.field_P = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime57);
          }
          var2Lifetime58 = ChargeCannonProjectile.readLocalizedGameTextBytes("nMetresToLevelN", (byte) 39);
          if (null != var2Lifetime58) {
            AccountRequestState.field_d = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime58);
          }
          var2Lifetime59 = ChargeCannonProjectile.readLocalizedGameTextBytes("homingAlienShots", (byte) 101);
          if (null != var2Lifetime59) {
            ArchiveStartupSupport.field_a = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime59);
          }
          var2Lifetime60 = ChargeCannonProjectile.readLocalizedGameTextBytes("gameOver", (byte) 100);
          if (null != var2Lifetime60) {
            MouseIdleAndGameOverState.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime60);
          }
          var2Lifetime61 = ChargeCannonProjectile.readLocalizedGameTextBytes("shieldLost", (byte) 97);
          if (null != var2Lifetime61) {
            ContactEntry.field_nb = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime61);
          }
          var2Lifetime62 = ChargeCannonProjectile.readLocalizedGameTextBytes("confined", (byte) 83);
          if (var2Lifetime62 != null) {
            IntArrayReadRequest.field_q = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime62);
          }
          var2Lifetime63 = ChargeCannonProjectile.readLocalizedGameTextBytes("level", (byte) 120);
          if (var2Lifetime63 != null) {
            CanvasAndOverlaySupport.field_c = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime63);
          }
          var2Lifetime64 = ChargeCannonProjectile.readLocalizedGameTextBytes("distance", (byte) 51);
          if (var2Lifetime64 != null) {
            DialogMessagePane.field_O = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime64);
          }
          var2Lifetime65 = ChargeCannonProjectile.readLocalizedGameTextBytes("score", (byte) 74);
          if (var2Lifetime65 != null) {
            CipherPacketBuffer.field_s = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime65);
          }
          var2Lifetime66 = ChargeCannonProjectile.readLocalizedGameTextBytes("pressEscForOptions", (byte) 82);
          if (null != var2Lifetime66) {
            UnderlinedLinkRenderer.field_f = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime66);
          }
          var2Lifetime67 = ChargeCannonProjectile.readLocalizedGameTextBytes("devQuoteIanT", (byte) 53);
          if (null != var2Lifetime67) {
            AccountRequestState.field_e = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime67);
          }
          var2Lifetime68 = ChargeCannonProjectile.readLocalizedGameTextBytes("collisionCourse", (byte) 74);
          if (null != var2Lifetime68) {
            NineSliceAndAchievementSupport.field_f = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime68);
          }
          var2Lifetime69 = ChargeCannonProjectile.readLocalizedGameTextBytes("intro1_GoodMorning", (byte) 52);
          if (null != var2Lifetime69) {
            PcmOutputWorker.field_e = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime69);
          }
          var2Lifetime70 = ChargeCannonProjectile.readLocalizedGameTextBytes("intro2_TheJourneyWentSmoothly", (byte) 114);
          if (null != var2Lifetime70) {
            ImageProducerRasterBuffer.field_k = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime70);
          }
          var2Lifetime71 = ChargeCannonProjectile.readLocalizedGameTextBytes("intro3_TheAliensHaveAdvancedTechnology", (byte) 109);
          if (var2Lifetime71 != null) {
            Bzip2State.field_j = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime71);
          }
          var2Lifetime72 = ChargeCannonProjectile.readLocalizedGameTextBytes("intro4_IfWeCouldGetWeCouldBecome", (byte) 121);
          if (var2Lifetime72 != null) {
            SoundCache.field_h = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime72);
          }
          var2Lifetime73 = ChargeCannonProjectile.readLocalizedGameTextBytes("intro5_OthersHaveTriedAndFailed", (byte) 69);
          if (null != var2Lifetime73) {
            DampedProjectile.field_W = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime73);
          }
          var2Lifetime74 = ChargeCannonProjectile.readLocalizedGameTextBytes("intro6_FlyYourShipInConfined", (byte) 32);
          if (var2Lifetime74 != null) {
            AccountRegistrationPanel.field_L = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime74);
          }
          var2Lifetime75 = ChargeCannonProjectile.readLocalizedGameTextBytes("intro7_ShieldDescription1", (byte) 66);
          if (null != var2Lifetime75) {
            DefaultTextWidgetRenderer.field_t = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime75);
          }
          var2Lifetime76 = ChargeCannonProjectile.readLocalizedGameTextBytes("intro7_ShieldDescription2", (byte) 108);
          if (null != var2Lifetime76) {
            HudAndOverlayLayoutResources.field_a = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime76);
          }
          var2Lifetime77 = ChargeCannonProjectile.readLocalizedGameTextBytes("intro8_ShieldMeters", (byte) 51);
          if (var2Lifetime77 != null) {
            StartupAndHudText.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime77);
          }
          var2Lifetime78 = ChargeCannonProjectile.readLocalizedGameTextBytes("intro9_RapidFireDescription", (byte) 40);
          if (var2Lifetime78 != null) {
            VertexNormalAccumulator.field_e = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime78);
          }
          var2Lifetime79 = ChargeCannonProjectile.readLocalizedGameTextBytes("intro10_SpreadFireDescription", (byte) 127);
          if (null != var2Lifetime79) {
            ArchiveNameHashAndStartupState.field_h = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime79);
          }
          var2Lifetime80 = ChargeCannonProjectile.readLocalizedGameTextBytes("intro11_ReadyEnergyMeter", (byte) 104);
          if (var2Lifetime80 != null) {
            DialWidgetRenderer.field_e = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime80);
          }
          var2Lifetime81 = ChargeCannonProjectile.readLocalizedGameTextBytes("intro12_MissileDescription", (byte) 97);
          if (var2Lifetime81 != null) {
            RememberedLoginMethod.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime81);
          }
          var2Lifetime82 = ChargeCannonProjectile.readLocalizedGameTextBytes("missile", (byte) 39);
          if (null != var2Lifetime82) {
            BrowserRedirectPacketReader.field_a = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime82);
          }
          var2Lifetime83 = ChargeCannonProjectile.readLocalizedGameTextBytes("intro13_ChargeCannon1", (byte) 78);
          if (var2Lifetime83 != null) {
            TextLayout.field_e = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime83);
          }
          var2Lifetime84 = ChargeCannonProjectile.readLocalizedGameTextBytes("intro13_ChargeCannon2", (byte) 88);
          if (null != var2Lifetime84) {
            CachedArchiveSource.field_E = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime84);
          }
          var2Lifetime85 = ChargeCannonProjectile.readLocalizedGameTextBytes("intro14_ThisIsTheExtentOfOurKnowledge", (byte) 127);
          if (var2Lifetime85 != null) {
            KeyboardIdleAndMenuResources.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime85);
          }
          var2Lifetime86 = ChargeCannonProjectile.readLocalizedGameTextBytes("intro15_GoodLuck", (byte) 87);
          if (null != var2Lifetime86) {
            AwtRasterBuffer.field_i = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime86);
          }
          var2Lifetime87 = ChargeCannonProjectile.readLocalizedGameTextBytes("ending1_SettingCourseForEarth", (byte) 51);
          if (var2Lifetime87 != null) {
            IntrusiveNode.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime87);
          }
          var2Lifetime88 = ChargeCannonProjectile.readLocalizedGameTextBytes("ending2_Congratulations", (byte) 39);
          if (var2Lifetime88 != null) {
            StatefulWidgetStyle.field_z = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime88);
          }
          var2Lifetime89 = ChargeCannonProjectile.readLocalizedGameTextBytes("ending3_OwingToYourHeroism", (byte) 93);
          if (null != var2Lifetime89) {
            ModalDialog.field_S = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime89);
          }
          var2Lifetime90 = ChargeCannonProjectile.readLocalizedGameTextBytes("ending4_ThankYouForPlaying", (byte) 54);
          if (var2Lifetime90 != null) {
            DialWidgetRenderer.field_f = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime90);
          }
          var2Lifetime91 = ChargeCannonProjectile.readLocalizedGameTextBytes("tryTheArrowKeys", (byte) 107);
          if (var2Lifetime91 != null) {
            BufferedSocket.field_l = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime91);
          }
          var2Lifetime92 = ChargeCannonProjectile.readLocalizedGameTextBytes("ctrl", (byte) 63);
          if (var2Lifetime92 != null) {
            LoginPacketMethod.field_a = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime92);
          }
          var2Lifetime93 = ChargeCannonProjectile.readLocalizedGameTextBytes("startingControls", (byte) 119);
          if (null != var2Lifetime93) {
            HuffmanDecoder.field_e = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime93);
          }
          var2Lifetime94 = ChargeCannonProjectile.readLocalizedGameTextBytes("upgradeControls", (byte) 43);
          if (null != var2Lifetime94) {
            Quaternion.field_a = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime94);
          }
          var2Lifetime95 = ChargeCannonProjectile.readLocalizedGameTextBytes("missiles", (byte) 83);
          if (var2Lifetime95 != null) {
            FullscreenNoticeType.field_d = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime95);
          }
          var2Lifetime96 = ChargeCannonProjectile.readLocalizedGameTextBytes("specialEnergyWeapons", (byte) 33);
          if (null != var2Lifetime96) {
            MatchingFieldValidator.field_h = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime96);
          }
          var2Lifetime97 = ChargeCannonProjectile.readLocalizedGameTextBytes("basicEnergyWeapon", (byte) 71);
          if (null != var2Lifetime97) {
            WidgetAppearance.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime97);
          }
          var2Lifetime98 = ChargeCannonProjectile.readLocalizedGameTextBytes("holdCtrlToFire", (byte) 82);
          if (null != var2Lifetime98) {
            BufferedRandomAccessFile.field_i = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime98);
          }
          var2Lifetime99 = ChargeCannonProjectile.readLocalizedGameTextBytes("arrowKeys1", (byte) 86);
          if (var2Lifetime99 != null) {
            ValidationStatusIcon.field_T = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime99);
          }
          var2Lifetime100 = ChargeCannonProjectile.readLocalizedGameTextBytes("arrowKeys2", (byte) 127);
          if (var2Lifetime100 != null) {
            WidgetStyleNode.field_s = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime100);
          }
          var2Lifetime101 = ChargeCannonProjectile.readLocalizedGameTextBytes("arrowKeys3", (byte) 63);
          if (null != var2Lifetime101) {
            NanoFrameTimer.field_k = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime101);
          }
          var2Lifetime102 = ChargeCannonProjectile.readLocalizedGameTextBytes("useKeyboardForUpgrades", (byte) 113);
          if (null != var2Lifetime102) {
            ClientHudAndSessionSupport.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime102);
          }
          var2Lifetime103 = ChargeCannonProjectile.readLocalizedGameTextBytes("mouseSteering", (byte) 45);
          if (var2Lifetime103 != null) {
            AnimatedStoryPanel.field_m = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime103);
          }
          var2Lifetime104 = ChargeCannonProjectile.readLocalizedGameTextBytes("clickAndHoldToFire", (byte) 97);
          if (var2Lifetime104 != null) {
            AccountNameAndFrameSupport.field_a = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime104);
          }
          var2Lifetime105 = ChargeCannonProjectile.readLocalizedGameTextBytes("ctrlAlsoStillWorks", (byte) 41);
          if (null != var2Lifetime105) {
            RockObstacle.field_U = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime105);
          }
          var2Lifetime106 = ChargeCannonProjectile.readLocalizedGameTextBytes("pressArrowsToReturnToKeyboardControl", (byte) 66);
          if (null != var2Lifetime106) {
            SkeletalAnimationFrameSet.field_u = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime106);
          }
          var2Lifetime107 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_ShieldMeter", (byte) 45);
          if (var2Lifetime107 != null) {
            LightningArc.field_ib = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime107);
          }
          var2Lifetime108 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_BossMeter", (byte) 28);
          if (var2Lifetime108 != null) {
            StrongCacheEntry.field_z = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime108);
          }
          var2Lifetime109 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_ReadyEnergyMeter", (byte) 88);
          if (var2Lifetime109 != null) {
            AccountReconnectAndClientResources.field_d = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime109);
          }
          var2Lifetime110 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_LivesIndicator", (byte) 31);
          if (var2Lifetime110 != null) {
            ResizableModalDialog.field_Z = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime110);
          }
          var2Lifetime111 = ChargeCannonProjectile.readLocalizedGameTextBytes("lookOutForExtraLives", (byte) 73);
          if (var2Lifetime111 != null) {
            CheckboxRenderer.field_j = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime111);
          }
          var2Lifetime112 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_RapidFire", (byte) 43);
          if (var2Lifetime112 != null) {
            ChargeCannonProjectile.field_fb = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime112);
          }
          var2Lifetime113 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_SpreadFire", (byte) 35);
          if (null != var2Lifetime113) {
            StartupAssetAndAccountSupport.field_a = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime113);
          }
          var2Lifetime114 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_ShieldPowerUp", (byte) 116);
          if (var2Lifetime114 != null) {
            ShockwaveBlast.field_H = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime114);
          }
          var2Lifetime115 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_ConcussionMissiles", (byte) 66);
          if (var2Lifetime115 != null) {
            HudAndOverlayLayoutResources.field_d = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime115);
          }
          var2Lifetime116 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_ChargeCannon", (byte) 123);
          if (var2Lifetime116 != null) {
            ShipGlowRenderSupport.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime116);
          }
          var2Lifetime117 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_HomingMissiles", (byte) 76);
          if (var2Lifetime117 != null) {
            MovingTunnelEntity.field_J = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime117);
          }
          var2Lifetime118 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_WingPods", (byte) 123);
          if (var2Lifetime118 != null) {
            WeightedCacheEntry.field_u = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime118);
          }
          var2Lifetime119 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_NuclearMissiles", (byte) 60);
          if (null != var2Lifetime119) {
            TunnelStarfield.field_a = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime119);
          }
          var2Lifetime120 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_ClusterMissiles", (byte) 69);
          if (var2Lifetime120 != null) {
            ClusterMissileShell.field_fb = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime120);
          }
          var2Lifetime121 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_DisruptionCannon", (byte) 98);
          if (var2Lifetime121 != null) {
            AsyncUrlDownload.field_f = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime121);
          }
          var2Lifetime122 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_ExtraLife", (byte) 85);
          if (var2Lifetime122 != null) {
            EnemyFighter.field_Ib = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime122);
          }
          var2Lifetime123 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_Mine", (byte) 118);
          if (var2Lifetime123 != null) {
            NineSliceAndAchievementSupport.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime123);
          }
          var2Lifetime124 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_Lasers", (byte) 65);
          if (var2Lifetime124 != null) {
            PasswordFieldRenderer.field_A = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime124);
          }
          var2Lifetime125 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_PowerShots", (byte) 40);
          if (var2Lifetime125 != null) {
            SocketArchiveNetworkClient.field_q = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime125);
          }
          var2Lifetime126 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_Cloak", (byte) 104);
          if (var2Lifetime126 != null) {
            DisplayNameSelectionPanel.field_S = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime126);
          }
          var2Lifetime127 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_ClusterMine", (byte) 124);
          if (var2Lifetime127 != null) {
            GameAppletShell.field_g = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime127);
          }
          var2Lifetime128 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_LightningCannon", (byte) 94);
          if (var2Lifetime128 != null) {
            CanvasRasterBufferFactory.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime128);
          }
          var2Lifetime129 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_PowerUpAttractor", (byte) 115);
          if (var2Lifetime129 != null) {
            NineSliceAndAchievementSupport.field_e = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime129);
          }
          var2Lifetime130 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_Invincibility", (byte) 45);
          if (null != var2Lifetime130) {
            UiWidget.field_D = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime130);
          }
          var2Lifetime131 = ChargeCannonProjectile.readLocalizedGameTextBytes("instructions_HomingEnergyWeapons", (byte) 51);
          if (var2Lifetime131 != null) {
            EmailAvailabilityQuery.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime131);
          }
          var2Lifetime132 = ChargeCannonProjectile.readLocalizedGameTextBytes("powerUpsAwardedForScore", (byte) 105);
          if (null != var2Lifetime132) {
            AccountRequestState.field_c = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime132);
          }
          var2Lifetime133 = ChargeCannonProjectile.readLocalizedGameTextBytes("extraLives", (byte) 81);
          if (null != var2Lifetime133) {
            CachedArchiveSource.field_F = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime133);
          }
          var2Lifetime134 = ChargeCannonProjectile.readLocalizedGameTextBytes("dataSheet_PowerUpAttractor", (byte) 75);
          if (null != var2Lifetime134) {
            ShieldSirenAndHelpText.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime134);
          }
          var2Lifetime135 = ChargeCannonProjectile.readLocalizedGameTextBytes("dataSheet_NuclearMissiles", (byte) 77);
          if (null != var2Lifetime135) {
            BasicMine.field_bb = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime135);
          }
          var2Lifetime136 = ChargeCannonProjectile.readLocalizedGameTextBytes("dataSheet_OtherMissiles", (byte) 71);
          if (null != var2Lifetime136) {
            EmailFormatValidator.field_i = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime136);
          }
          var2Lifetime137 = ChargeCannonProjectile.readLocalizedGameTextBytes("dataSheet_Shield", (byte) 94);
          if (null != var2Lifetime137) {
            SectorCacheStore.field_c = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime137);
          }
          var2Lifetime138 = ChargeCannonProjectile.readLocalizedGameTextBytes("dataSheet_EnergyWeapons", (byte) 112);
          if (var2Lifetime138 != null) {
            MenuSelectionInput.field_d = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime138);
          }
          var2Lifetime139 = ChargeCannonProjectile.readLocalizedGameTextBytes("dataSheet_WingPods", (byte) 82);
          if (null != var2Lifetime139) {
            LightningArc.field_rb = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime139);
          }
          var2Lifetime140 = ChargeCannonProjectile.readLocalizedGameTextBytes("youDropPowerUpsIfYouDie", (byte) 118);
          if (var2Lifetime140 != null) {
            AccountConnectionState.field_c = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime140);
          }
          var2Lifetime141 = ChargeCannonProjectile.readLocalizedGameTextBytes("thisPageWillBeUnlockedOnAchievement", (byte) 82);
          if (null != var2Lifetime141) {
            CachedTextureProvider.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime141);
          }
          var2Lifetime142 = ChargeCannonProjectile.readLocalizedGameTextBytes("difficultyNormal", (byte) 56);
          if (var2Lifetime142 != null) {
            ClusterMine.field_Z = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime142);
          }
          var2Lifetime143 = ChargeCannonProjectile.readLocalizedGameTextBytes("difficultyHard", (byte) 107);
          if (var2Lifetime143 != null) {
            ContentTransitionDialog.field_pb = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime143);
          }
          var2Lifetime144 = ChargeCannonProjectile.readLocalizedGameTextBytes("viewInternal", (byte) 105);
          if (null != var2Lifetime144) {
            DiskCacheWorker.field_k = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime144);
          }
          var2Lifetime145 = ChargeCannonProjectile.readLocalizedGameTextBytes("viewExternal", (byte) 92);
          if (null != var2Lifetime145) {
            DelegatingCanvas.field_c = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime145);
          }
          var2Lifetime146 = ChargeCannonProjectile.readLocalizedGameTextBytes("brightnessColon", (byte) 115);
          if (null != var2Lifetime146) {
            TunnelEntity.field_u = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime146);
          }
          var2Lifetime147 = ChargeCannonProjectile.readLocalizedGameTextBytes("difficultyColon", (byte) 65);
          if (null != var2Lifetime147) {
            StandardContentDialog.field_ub = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime147);
          }
          var2Lifetime148 = ChargeCannonProjectile.readLocalizedGameTextBytes("viewModeColon", (byte) 70);
          if (null != var2Lifetime148) {
            StartupAndHudText.field_e = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime148);
          }
          var2Lifetime149 = ChargeCannonProjectile.readLocalizedGameTextBytes("swapUpDownColon", (byte) 94);
          if (null != var2Lifetime149) {
            MatchStatisticsRequest.field_p = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime149);
          }
          var2Lifetime150 = ChargeCannonProjectile.readLocalizedGameTextBytes("devQuoteMiniboss", (byte) 119);
          if (var2Lifetime150 != null) {
            AccountConnectionState.field_a = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime150);
          }
          var2Lifetime151 = ChargeCannonProjectile.readLocalizedGameTextBytes("normalDifficulty", (byte) 113);
          if (null != var2Lifetime151) {
            IntArrayReadRequest.field_s = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime151);
          }
          var2Lifetime152 = ChargeCannonProjectile.readLocalizedGameTextBytes("hardDifficulty", (byte) 124);
          if (var2Lifetime152 != null) {
            ProxyAuthenticationRequiredException.field_a = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime152);
          }
          var2Lifetime153 = ChargeCannonProjectile.readLocalizedGameTextBytes("rapidFire", (byte) 29);
          if (null != var2Lifetime153) {
            SocketArchiveNetworkClient.field_s = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime153);
          }
          var2Lifetime154 = ChargeCannonProjectile.readLocalizedGameTextBytes("youAlreadyHaveRapidFire", (byte) 93);
          if (null != var2Lifetime154) {
            AgeValidator.field_i = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime154);
          }
          var2Lifetime155 = ChargeCannonProjectile.readLocalizedGameTextBytes("spreadFire", (byte) 58);
          if (null != var2Lifetime155) {
            EmailLoginCredentials.field_i = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime155);
          }
          var2Lifetime156 = ChargeCannonProjectile.readLocalizedGameTextBytes("youAlreadyHaveSpreadFire", (byte) 31);
          if (null != var2Lifetime156) {
            SectorCacheStore.field_e = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime156);
          }
          var2Lifetime157 = ChargeCannonProjectile.readLocalizedGameTextBytes("lasers", (byte) 95);
          if (null != var2Lifetime157) {
            ArchiveNameHashAndStartupState.field_c = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime157);
          }
          var2Lifetime158 = ChargeCannonProjectile.readLocalizedGameTextBytes("howToFireLasers", (byte) 66);
          if (null != var2Lifetime158) {
            NetworkArchiveRequest.field_D = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime158);
          }
          var2Lifetime159 = ChargeCannonProjectile.readLocalizedGameTextBytes("youAlreadyHaveLasers", (byte) 75);
          if (null != var2Lifetime159) {
            ValidationStatusWidget.field_db = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime159);
          }
          var2Lifetime160 = ChargeCannonProjectile.readLocalizedGameTextBytes("chargeCannon", (byte) 104);
          if (var2Lifetime160 != null) {
            AcceleratingProjectile.field_Z = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime160);
          }
          var2Lifetime161 = ChargeCannonProjectile.readLocalizedGameTextBytes("howToFireChargeCannon", (byte) 30);
          if (var2Lifetime161 != null) {
            MouseWheelInput.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime161);
          }
          var2Lifetime162 = ChargeCannonProjectile.readLocalizedGameTextBytes("youAlreadyHaveChargeCannon", (byte) 50);
          if (null != var2Lifetime162) {
            ByteStorage.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime162);
          }
          var2Lifetime163 = ChargeCannonProjectile.readLocalizedGameTextBytes("disruptionCannon", (byte) 86);
          if (var2Lifetime163 != null) {
            CheckboxWidget.field_T = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime163);
          }
          var2Lifetime164 = ChargeCannonProjectile.readLocalizedGameTextBytes("howToFireDisruptionCannon", (byte) 48);
          if (var2Lifetime164 != null) {
            IndexedSpriteState.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime164);
          }
          var2Lifetime165 = ChargeCannonProjectile.readLocalizedGameTextBytes("youAlreadyHaveDisruptionCannon", (byte) 99);
          if (var2Lifetime165 != null) {
            TunnelCamera.field_Q = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime165);
          }
          var2Lifetime166 = ChargeCannonProjectile.readLocalizedGameTextBytes("lightningCannon", (byte) 126);
          if (var2Lifetime166 != null) {
            ViewportSizingController.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime166);
          }
          var2Lifetime167 = ChargeCannonProjectile.readLocalizedGameTextBytes("howToFireLightningCannon", (byte) 49);
          if (null != var2Lifetime167) {
            TunnelCamera.field_K = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime167);
          }
          var2Lifetime168 = ChargeCannonProjectile.readLocalizedGameTextBytes("youAlreadyHaveLightningCannon", (byte) 103);
          if (null != var2Lifetime168) {
            ScaledSpriteFrameFactory.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime168);
          }
          var2Lifetime169 = ChargeCannonProjectile.readLocalizedGameTextBytes("wingPod", (byte) 124);
          if (null != var2Lifetime169) {
            CollisionAndPreferenceSupport.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime169);
          }
          var2Lifetime170 = ChargeCannonProjectile.readLocalizedGameTextBytes("youAlreadyHaveFiveWingPods", (byte) 36);
          if (var2Lifetime170 != null) {
            DialogFrameAndHudResources.field_a = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime170);
          }
          var2Lifetime171 = ChargeCannonProjectile.readLocalizedGameTextBytes("powerShots", (byte) 76);
          if (var2Lifetime171 != null) {
            SecondaryNodeDeque.field_e = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime171);
          }
          var2Lifetime172 = ChargeCannonProjectile.readLocalizedGameTextBytes("homingEnergyWeapons", (byte) 92);
          if (var2Lifetime172 != null) {
            CombatAndConnectionResources.field_a = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime172);
          }
          var2Lifetime173 = ChargeCannonProjectile.readLocalizedGameTextBytes("nConcussionMissiles", (byte) 102);
          if (null != var2Lifetime173) {
            AcceleratingProjectile.field_R = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime173);
          }
          var2Lifetime174 = ChargeCannonProjectile.readLocalizedGameTextBytes("howToFireConcussionMissiles", (byte) 114);
          if (null != var2Lifetime174) {
            ProjectedBeam.field_M = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime174);
          }
          var2Lifetime175 = ChargeCannonProjectile.readLocalizedGameTextBytes("oneConcussionMissile", (byte) 126);
          if (var2Lifetime175 != null) {
            EntityShieldEffects.field_e = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime175);
          }
          var2Lifetime176 = ChargeCannonProjectile.readLocalizedGameTextBytes("youAlreadyHave20ConcussionMissiles", (byte) 40);
          if (null != var2Lifetime176) {
            AnimationArchiveAndDialogResources.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime176);
          }
          var2Lifetime177 = ChargeCannonProjectile.readLocalizedGameTextBytes("nHomingMissiles", (byte) 39);
          if (null != var2Lifetime177) {
            HomingProjectile.field_X = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime177);
          }
          var2Lifetime178 = ChargeCannonProjectile.readLocalizedGameTextBytes("howToFireHomingMissiles", (byte) 28);
          if (var2Lifetime178 != null) {
            SecondaryNodeDequeIterator.field_e = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime178);
          }
          var2Lifetime179 = ChargeCannonProjectile.readLocalizedGameTextBytes("oneHomingMissile", (byte) 52);
          if (null != var2Lifetime179) {
            ServerResponseHandlers.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime179);
          }
          var2Lifetime180 = ChargeCannonProjectile.readLocalizedGameTextBytes("youAlreadyHave20HomingMissiles", (byte) 55);
          if (var2Lifetime180 != null) {
            TextLayout.field_j = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime180);
          }
          var2Lifetime181 = ChargeCannonProjectile.readLocalizedGameTextBytes("nClusterMissiles", (byte) 127);
          if (var2Lifetime181 != null) {
            TunnelStarfield.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime181);
          }
          var2Lifetime182 = ChargeCannonProjectile.readLocalizedGameTextBytes("howToFireClusterMissiles", (byte) 61);
          if (null != var2Lifetime182) {
            RadialSelectorWidget.field_U = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime182);
          }
          var2Lifetime183 = ChargeCannonProjectile.readLocalizedGameTextBytes("oneClusterMissile", (byte) 62);
          if (var2Lifetime183 != null) {
            ValidatedTextField.field_ab = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime183);
          }
          var2Lifetime184 = ChargeCannonProjectile.readLocalizedGameTextBytes("youAlreadyHave10ClusterMissiles", (byte) 126);
          if (var2Lifetime184 != null) {
            AccountRegistrationPanel.field_ab = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime184);
          }
          var2Lifetime185 = ChargeCannonProjectile.readLocalizedGameTextBytes("oneNuclearMissile", (byte) 76);
          if (null != var2Lifetime185) {
            AcceleratingProjectile.field_W = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime185);
          }
          var2Lifetime186 = ChargeCannonProjectile.readLocalizedGameTextBytes("howToFireNuclearMissiles", (byte) 37);
          if (null != var2Lifetime186) {
            SectorCacheStore.field_b = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime186);
          }
          var2Lifetime187 = ChargeCannonProjectile.readLocalizedGameTextBytes("youAlreadyHave4NuclearMissiles", (byte) 56);
          if (null != var2Lifetime187) {
            NuclearMissile.field_hb = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime187);
          }
          var2Lifetime188 = ChargeCannonProjectile.readLocalizedGameTextBytes("shield", (byte) 115);
          if (null != var2Lifetime188) {
            PlayerShip.field_Ib = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime188);
          }
          var2Lifetime189 = ChargeCannonProjectile.readLocalizedGameTextBytes("shieldUpgrade", (byte) 103);
          if (var2Lifetime189 != null) {
            EnemyEnergyBolt.field_ab = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime189);
          }
          var2Lifetime190 = ChargeCannonProjectile.readLocalizedGameTextBytes("shieldRestored", (byte) 79);
          if (null != var2Lifetime190) {
            RegistrationAgreementPane.field_P = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime190);
          }
          var2Lifetime191 = ChargeCannonProjectile.readLocalizedGameTextBytes("invincibility", (byte) 53);
          if (null != var2Lifetime191) {
            BitMathAndGameText.field_a = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime191);
          }
          var2Lifetime192 = ChargeCannonProjectile.readLocalizedGameTextBytes("cloak", (byte) 102);
          if (null != var2Lifetime192) {
            RichTextWidget.field_Q = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime192);
          }
          var2Lifetime193 = ChargeCannonProjectile.readLocalizedGameTextBytes("powerUpAttractor", (byte) 104);
          if (null != var2Lifetime193) {
            PlayerShip.field_W = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime193);
          }
          var2Lifetime194 = ChargeCannonProjectile.readLocalizedGameTextBytes("nextPowerUpAttractor_LevelN", (byte) 98);
          if (null != var2Lifetime194) {
            ModalDialog.field_X = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime194);
          }
          var2Lifetime195 = ChargeCannonProjectile.readLocalizedGameTextBytes("extraLife", (byte) 98);
          if (null != var2Lifetime195) {
            NanoFrameTimer.field_n = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime195);
          }
          var2Lifetime196 = ChargeCannonProjectile.readLocalizedGameTextBytes("wingPodLost", (byte) 84);
          if (null != var2Lifetime196) {
            AccountTextFieldRenderer.field_u = EmailValidationError.decodeCp1252Bytes(0, var2Lifetime196);
          }
          var2Lifetime197 = ChargeCannonProjectile.readLocalizedGameTextBytes("logInAsMemberToPlay", (byte) 125);
          if (null != var2Lifetime197) {
            EmailValidationError.decodeCp1252Bytes(0, var2Lifetime197);
          }
          PrimaryNodeDeque.field_e = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_698_0 = var2_ref;
          stackIn_698_1 = new StringBuilder().append("c.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_699_2 = "null";
          } else {
            stackIn_699_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_698_0), ((StringBuilder) (Object) stackIn_698_1).append(stackIn_699_2).append(')').toString());
        }
    }

    public RichTextLayout() {
    }

    static {
        field_s = new ShipGlowRenderSupport();
        field_t = -1;
    }
}
