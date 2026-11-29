/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterStateSnapshot extends IntrusiveNode {
    int field_q;
    int field_u;
    int field_p;
    static RgbSprite[] field_m;
    int field_j;
    int field_l;
    static PcmSample field_s;
    static String field_o;
    static RgbSprite field_k;
    int field_i;
    static String field_t;
    static int[] field_n;
    int[] field_r;

    final static ResourceArchive openConfiguredResourceArchive(int param0, int param1, boolean param2, boolean param3, int param4) {
        RuntimeException var5 = null;
        ResourceArchive stackIn_2_0 = null;
        ResourceArchive stackIn_4_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == 26) {
            stackIn_4_0 = WeightedLruCache.openCachedResourceArchive(param2, param4, false, param0, param3, 1);
            return stackIn_4_0;
          }
          stackIn_2_0 = (ResourceArchive) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var5), "uh.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void captureRasterState(int param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var9 = null;
        try {
          this.field_u = param5;
          this.field_r = param1;
          if (param0 != 3) {
            this.field_p = 120;
          }
          this.field_l = param6;
          this.field_i = param7;
          this.field_p = param3;
          this.field_q = param4;
          this.field_j = param2;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_8_0 = var9;
          stackIn_8_1 = new StringBuilder().append("uh.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    public static void clearRasterAndTextReferences(int param0) {
        try {
          field_t = null;
          field_o = null;
          field_n = null;
          field_m = null;
          field_k = null;
          field_s = null;
          if (param0 != 8) {
            field_n = (int[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "uh.C(" + param0 + ')');
        }
    }

    final static void loadLocalizedGameText(byte param0, ResourceArchive param1) {
        RuntimeException stackIn_777_0 = null;
        StringBuilder stackIn_777_1 = null;
        String stackIn_778_2 = null;
        RuntimeException decompiledCaughtException = null;
        byte[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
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
        byte[] var2Lifetime198;
        byte[] var2Lifetime199;
        byte[] var2Lifetime200;
        byte[] var2Lifetime201;
        byte[] var2Lifetime202;
        byte[] var2Lifetime203;
        byte[] var2Lifetime204;
        byte[] var2Lifetime205;
        byte[] var2Lifetime206;
        byte[] var2Lifetime207;
        byte[] var2Lifetime208;
        byte[] var2Lifetime209;
        byte[] var2Lifetime210;
        byte[] var2Lifetime211;
        byte[] var2Lifetime212;
        byte[] var2Lifetime213;
        byte[] var2Lifetime214;
        byte[] var2Lifetime215;
        byte[] var2Lifetime216;
        byte[] var2Lifetime217;
        var4 = fleas.field_A ? 1 : 0;
        try {
          ProxyAuthenticationRequiredException.field_c = param1;
          var2 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "waitingfor_patches");
          if (var2 != null) {
            GameLoginRequestState.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
          }
          var2Lifetime1 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "loading_patches");
          if (null != var2Lifetime1) {
            RankingRatioNumeratorColumn.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime1);
          }
          var2Lifetime2 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,0");
          if (null != var2Lifetime2) {
            FrameTimer.field_c[0][0] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime2);
          }
          var2Lifetime3 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,1");
          if (null != var2Lifetime3) {
            FrameTimer.field_c[0][1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime3);
          }
          var2Lifetime4 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,2");
          if (var2Lifetime4 != null) {
            FrameTimer.field_c[0][2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime4);
          }
          var2Lifetime5 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,3");
          if (var2Lifetime5 != null) {
            FrameTimer.field_c[0][3] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime5);
          }
          var2Lifetime6 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,4");
          if (null != var2Lifetime6) {
            FrameTimer.field_c[0][4] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime6);
          }
          var2Lifetime7 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,5");
          if (var2Lifetime7 != null) {
            FrameTimer.field_c[0][5] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime7);
          }
          var2Lifetime8 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,6");
          if (var2Lifetime8 != null) {
            FrameTimer.field_c[0][6] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime8);
          }
          var2Lifetime9 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,7");
          if (null != var2Lifetime9) {
            FrameTimer.field_c[0][7] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime9);
          }
          var2Lifetime10 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,8");
          if (var2Lifetime10 != null) {
            FrameTimer.field_c[0][8] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime10);
          }
          var2Lifetime11 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,9");
          if (var2Lifetime11 != null) {
            FrameTimer.field_c[0][9] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime11);
          }
          var2Lifetime12 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,10");
          if (null != var2Lifetime12) {
            FrameTimer.field_c[0][10] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime12);
          }
          var2Lifetime13 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,11");
          if (var2Lifetime13 != null) {
            FrameTimer.field_c[0][11] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime13);
          }
          var2Lifetime14 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,12");
          if (var2Lifetime14 != null) {
            FrameTimer.field_c[0][12] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime14);
          }
          var2Lifetime15 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,13");
          if (var2Lifetime15 != null) {
            FrameTimer.field_c[0][13] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime15);
          }
          var2Lifetime16 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,14");
          if (var2Lifetime16 != null) {
            FrameTimer.field_c[0][14] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime16);
          }
          var2Lifetime17 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,15");
          if (null != var2Lifetime17) {
            FrameTimer.field_c[0][15] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime17);
          }
          var2Lifetime18 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,16");
          if (null != var2Lifetime18) {
            FrameTimer.field_c[0][16] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime18);
          }
          var2Lifetime19 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,17");
          if (var2Lifetime19 != null) {
            FrameTimer.field_c[0][17] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime19);
          }
          var2Lifetime20 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,18");
          if (var2Lifetime20 != null) {
            FrameTimer.field_c[0][18] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime20);
          }
          var2Lifetime21 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,19");
          if (var2Lifetime21 != null) {
            FrameTimer.field_c[0][19] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime21);
          }
          var2Lifetime22 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,20");
          if (var2Lifetime22 != null) {
            FrameTimer.field_c[0][20] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime22);
          }
          var2Lifetime23 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,21");
          if (var2Lifetime23 != null) {
            FrameTimer.field_c[0][21] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime23);
          }
          var2Lifetime24 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,22");
          if (null != var2Lifetime24) {
            FrameTimer.field_c[0][22] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime24);
          }
          var2Lifetime25 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,23");
          if (null != var2Lifetime25) {
            FrameTimer.field_c[0][23] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime25);
          }
          var2Lifetime26 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,24");
          if (var2Lifetime26 != null) {
            FrameTimer.field_c[0][24] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime26);
          }
          var2Lifetime27 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,25");
          if (null != var2Lifetime27) {
            FrameTimer.field_c[0][25] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime27);
          }
          var2Lifetime28 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,26");
          if (var2Lifetime28 != null) {
            FrameTimer.field_c[0][26] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime28);
          }
          var2Lifetime29 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,27");
          if (var2Lifetime29 != null) {
            FrameTimer.field_c[0][27] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime29);
          }
          var2Lifetime30 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,28");
          if (var2Lifetime30 != null) {
            FrameTimer.field_c[0][28] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime30);
          }
          var2Lifetime31 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,29");
          if (var2Lifetime31 != null) {
            FrameTimer.field_c[0][29] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime31);
          }
          var2Lifetime32 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,30");
          if (null != var2Lifetime32) {
            FrameTimer.field_c[0][30] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime32);
          }
          var2Lifetime33 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,31");
          if (var2Lifetime33 != null) {
            FrameTimer.field_c[0][31] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime33);
          }
          var2Lifetime34 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,32");
          if (null != var2Lifetime34) {
            FrameTimer.field_c[0][32] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime34);
          }
          var2Lifetime35 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,33");
          if (null != var2Lifetime35) {
            FrameTimer.field_c[0][33] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime35);
          }
          var2Lifetime36 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,34");
          if (var2Lifetime36 != null) {
            FrameTimer.field_c[0][34] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime36);
          }
          var2Lifetime37 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,35");
          if (null != var2Lifetime37) {
            FrameTimer.field_c[0][35] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime37);
          }
          var2Lifetime38 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,36");
          if (null != var2Lifetime38) {
            FrameTimer.field_c[0][36] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime38);
          }
          var2Lifetime39 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,37");
          if (null != var2Lifetime39) {
            FrameTimer.field_c[0][37] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime39);
          }
          var2Lifetime40 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,38");
          if (null != var2Lifetime40) {
            FrameTimer.field_c[0][38] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime40);
          }
          var2Lifetime41 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,39");
          if (null != var2Lifetime41) {
            FrameTimer.field_c[0][39] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime41);
          }
          var2Lifetime42 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,0,40");
          if (null != var2Lifetime42) {
            FrameTimer.field_c[0][40] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime42);
          }
          var2Lifetime43 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,0");
          if (null != var2Lifetime43) {
            FrameTimer.field_c[1][0] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime43);
          }
          var2Lifetime44 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,1");
          if (var2Lifetime44 != null) {
            FrameTimer.field_c[1][1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime44);
          }
          var2Lifetime45 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,2");
          if (var2Lifetime45 != null) {
            FrameTimer.field_c[1][2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime45);
          }
          var2Lifetime46 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,3");
          if (var2Lifetime46 != null) {
            FrameTimer.field_c[1][3] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime46);
          }
          var2Lifetime47 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,4");
          if (var2Lifetime47 != null) {
            FrameTimer.field_c[1][4] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime47);
          }
          var2Lifetime48 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,5");
          if (var2Lifetime48 != null) {
            FrameTimer.field_c[1][5] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime48);
          }
          var2Lifetime49 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,6");
          if (null != var2Lifetime49) {
            FrameTimer.field_c[1][6] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime49);
          }
          var2Lifetime50 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,7");
          if (null != var2Lifetime50) {
            FrameTimer.field_c[1][7] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime50);
          }
          var2Lifetime51 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,8");
          if (null != var2Lifetime51) {
            FrameTimer.field_c[1][8] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime51);
          }
          var2Lifetime52 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,9");
          if (var2Lifetime52 != null) {
            FrameTimer.field_c[1][9] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime52);
          }
          var2Lifetime53 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,10");
          if (null != var2Lifetime53) {
            FrameTimer.field_c[1][10] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime53);
          }
          var2Lifetime54 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,11");
          if (null != var2Lifetime54) {
            FrameTimer.field_c[1][11] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime54);
          }
          var2Lifetime55 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,12");
          if (null != var2Lifetime55) {
            FrameTimer.field_c[1][12] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime55);
          }
          var2Lifetime56 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,13");
          if (null != var2Lifetime56) {
            FrameTimer.field_c[1][13] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime56);
          }
          var2Lifetime57 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,14");
          if (null != var2Lifetime57) {
            FrameTimer.field_c[1][14] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime57);
          }
          var2Lifetime58 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,15");
          if (var2Lifetime58 != null) {
            FrameTimer.field_c[1][15] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime58);
          }
          var2Lifetime59 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,16");
          if (null != var2Lifetime59) {
            FrameTimer.field_c[1][16] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime59);
          }
          var2Lifetime60 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,17");
          if (var2Lifetime60 != null) {
            FrameTimer.field_c[1][17] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime60);
          }
          var2Lifetime61 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,18");
          if (null != var2Lifetime61) {
            FrameTimer.field_c[1][18] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime61);
          }
          var2Lifetime62 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,19");
          if (var2Lifetime62 != null) {
            FrameTimer.field_c[1][19] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime62);
          }
          var2Lifetime63 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,20");
          if (var2Lifetime63 != null) {
            FrameTimer.field_c[1][20] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime63);
          }
          var2Lifetime64 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,21");
          if (var2Lifetime64 != null) {
            FrameTimer.field_c[1][21] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime64);
          }
          var2Lifetime65 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,22");
          if (var2Lifetime65 != null) {
            FrameTimer.field_c[1][22] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime65);
          }
          var2Lifetime66 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,23");
          if (null != var2Lifetime66) {
            FrameTimer.field_c[1][23] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime66);
          }
          var2Lifetime67 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,24");
          if (null != var2Lifetime67) {
            FrameTimer.field_c[1][24] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime67);
          }
          var2Lifetime68 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,25");
          if (null != var2Lifetime68) {
            FrameTimer.field_c[1][25] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime68);
          }
          var2Lifetime69 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,26");
          if (null != var2Lifetime69) {
            FrameTimer.field_c[1][26] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime69);
          }
          var2Lifetime70 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,27");
          if (null != var2Lifetime70) {
            FrameTimer.field_c[1][27] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime70);
          }
          var2Lifetime71 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,28");
          if (var2Lifetime71 != null) {
            FrameTimer.field_c[1][28] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime71);
          }
          var2Lifetime72 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "level_names,1,29");
          if (var2Lifetime72 != null) {
            FrameTimer.field_c[1][29] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime72);
          }
          var2Lifetime73 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "END_OF_FREE_GAME");
          if (null != var2Lifetime73) {
            TypeDescriptorResolver.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime73);
          }
          var2Lifetime74 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_names,0");
          if (var2Lifetime74 != null) {
            WhirlpoolHasher.field_f[0] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime74);
          }
          var2Lifetime75 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_names,1");
          if (null != var2Lifetime75) {
            WhirlpoolHasher.field_f[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime75);
          }
          var2Lifetime76 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_names,2");
          if (var2Lifetime76 != null) {
            WhirlpoolHasher.field_f[2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime76);
          }
          var2Lifetime77 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_names,3");
          if (null != var2Lifetime77) {
            WhirlpoolHasher.field_f[3] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime77);
          }
          var2Lifetime78 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_names,4");
          if (null != var2Lifetime78) {
            WhirlpoolHasher.field_f[4] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime78);
          }
          var2Lifetime79 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_names,5");
          if (null != var2Lifetime79) {
            WhirlpoolHasher.field_f[5] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime79);
          }
          var2Lifetime80 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_names,6");
          if (var2Lifetime80 != null) {
            WhirlpoolHasher.field_f[6] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime80);
          }
          var2Lifetime81 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_names,7");
          if (null != var2Lifetime81) {
            WhirlpoolHasher.field_f[7] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime81);
          }
          var2Lifetime82 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_names,8");
          if (null != var2Lifetime82) {
            WhirlpoolHasher.field_f[8] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime82);
          }
          var2Lifetime83 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_names,9");
          if (null != var2Lifetime83) {
            WhirlpoolHasher.field_f[9] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime83);
          }
          var2Lifetime84 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_names,10");
          if (null != var2Lifetime84) {
            WhirlpoolHasher.field_f[10] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime84);
          }
          var2Lifetime85 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_names,11");
          if (null != var2Lifetime85) {
            WhirlpoolHasher.field_f[11] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime85);
          }
          var2Lifetime86 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_names,12");
          if (var2Lifetime86 != null) {
            WhirlpoolHasher.field_f[12] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime86);
          }
          var2Lifetime87 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_names,13");
          if (var2Lifetime87 != null) {
            WhirlpoolHasher.field_f[13] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime87);
          }
          var2Lifetime88 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_names,14");
          if (null != var2Lifetime88) {
            WhirlpoolHasher.field_f[14] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime88);
          }
          var2Lifetime89 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_names,15");
          if (null != var2Lifetime89) {
            WhirlpoolHasher.field_f[15] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime89);
          }
          var2Lifetime90 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_criteria,0");
          if (var2Lifetime90 != null) {
            NameSuggestionsPanel.field_J[0] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime90);
          }
          var2Lifetime91 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_criteria,1");
          if (null != var2Lifetime91) {
            NameSuggestionsPanel.field_J[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime91);
          }
          var2Lifetime92 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_criteria,2");
          if (var2Lifetime92 != null) {
            NameSuggestionsPanel.field_J[2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime92);
          }
          var2Lifetime93 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_criteria,3");
          if (var2Lifetime93 != null) {
            NameSuggestionsPanel.field_J[3] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime93);
          }
          var2Lifetime94 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_criteria,4");
          if (var2Lifetime94 != null) {
            NameSuggestionsPanel.field_J[4] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime94);
          }
          var2Lifetime95 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_criteria,5");
          if (null != var2Lifetime95) {
            NameSuggestionsPanel.field_J[5] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime95);
          }
          var2Lifetime96 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_criteria,6");
          if (var2Lifetime96 != null) {
            NameSuggestionsPanel.field_J[6] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime96);
          }
          var2Lifetime97 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_criteria,7");
          if (null != var2Lifetime97) {
            NameSuggestionsPanel.field_J[7] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime97);
          }
          var2Lifetime98 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_criteria,8");
          if (var2Lifetime98 != null) {
            NameSuggestionsPanel.field_J[8] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime98);
          }
          var2Lifetime99 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_criteria,9");
          if (var2Lifetime99 != null) {
            NameSuggestionsPanel.field_J[9] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime99);
          }
          var2Lifetime100 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_criteria,10");
          if (null != var2Lifetime100) {
            NameSuggestionsPanel.field_J[10] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime100);
          }
          var2Lifetime101 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_criteria,11");
          if (null != var2Lifetime101) {
            NameSuggestionsPanel.field_J[11] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime101);
          }
          var2Lifetime102 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_criteria,12");
          if (var2Lifetime102 != null) {
            NameSuggestionsPanel.field_J[12] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime102);
          }
          var2Lifetime103 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_criteria,13");
          if (null != var2Lifetime103) {
            NameSuggestionsPanel.field_J[13] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime103);
          }
          var2Lifetime104 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_criteria,14");
          if (null != var2Lifetime104) {
            NameSuggestionsPanel.field_J[14] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime104);
          }
          var2Lifetime105 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "achievement_criteria,15");
          if (null != var2Lifetime105) {
            NameSuggestionsPanel.field_J[15] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime105);
          }
          var2Lifetime106 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "BLOCKS_IN_THE_LEVEL_INTRO");
          if (null != var2Lifetime106) {
            DequeWidgetContainer.field_D = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime106);
          }
          var2Lifetime107 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "SHADOW_OPEN");
          if (var2Lifetime107 != null) {
            RetainedLoginText.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime107);
          }
          var2Lifetime108 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "SHADOW_CLOSE");
          if (null != var2Lifetime108) {
            AccountCreationResultPanel.field_xb = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime108);
          }
          var2Lifetime109 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "START_LEVEL_BUTTON_CAPTION");
          if (null != var2Lifetime109) {
            RankingRequest.field_o = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime109);
          }
          var2Lifetime110 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "START_LEVEL_BUTTON_CAPTION_EXT");
          if (null != var2Lifetime110) {
            Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime110);
          }
          var2Lifetime111 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "GOTO_NEXT_LEVEL_BUTTON_CAPTION");
          if (null != var2Lifetime111) {
            FireworkBurst.field_d = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime111);
          }
          var2Lifetime112 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "ENTRANCE_TIP");
          if (null != var2Lifetime112) {
            ProxySocketConnector.field_o = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime112);
          }
          var2Lifetime113 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "WALL_TIP");
          if (null != var2Lifetime113) {
            AccountCreationStage.field_g = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime113);
          }
          var2Lifetime114 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "RAMP_TIP");
          if (var2Lifetime114 != null) {
            UiComponent.field_o = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime114);
          }
          var2Lifetime115 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "BALLOON_TIP");
          if (null != var2Lifetime115) {
            SpriteGeometry.field_s = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime115);
          }
          var2Lifetime116 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "TRAPDOOR_TIP");
          if (null != var2Lifetime116) {
            LoginMethodCookie.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime116);
          }
          var2Lifetime117 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "WATER_TIP");
          if (var2Lifetime117 != null) {
            ProxySocketConnector.field_q = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime117);
          }
          var2Lifetime118 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "FAN_TIP");
          if (var2Lifetime118 != null) {
            AgeValidator.field_r = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime118);
          }
          var2Lifetime119 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "SPIDER_TIP");
          if (var2Lifetime119 != null) {
            FrameTimer.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime119);
          }
          var2Lifetime120 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "TRANSPORTER_TIP");
          if (null != var2Lifetime120) {
            ArchiveLoadProgress.field_g = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime120);
          }
          var2Lifetime121 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "BOMB_TIP");
          if (null != var2Lifetime121) {
            AccountRegistrationPanel.field_O = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime121);
          }
          var2Lifetime122 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "EXIT_TIP");
          if (var2Lifetime122 != null) {
            QuickChatParameterType.field_f = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime122);
          }
          var2Lifetime123 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "RECESSED_WALL_TIP");
          if (var2Lifetime123 != null) {
            ByteStorage.field_d = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime123);
          }
          var2Lifetime124 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "ANTI_GRAVITY_TIP");
          if (null != var2Lifetime124) {
            DropTargetWidgetContainer.field_F = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime124);
          }
          var2Lifetime125 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "BARRIER_TIP");
          if (null != var2Lifetime125) {
            RetainedLoginText.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime125);
          }
          var2Lifetime126 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "ONE_TOUCH_WALL_TIP");
          if (var2Lifetime126 != null) {
            WhirlpoolHasher.field_p = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime126);
          }
          var2Lifetime127 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "WEAK_PLATFORM_TIP");
          if (null != var2Lifetime127) {
            ByteArrayPoolSupport.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime127);
          }
          var2Lifetime128 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "BLUE_SWITCH_TIP");
          if (var2Lifetime128 != null) {
            DebouncedFieldValidator.field_d = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime128);
          }
          var2Lifetime129 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "GREEN_SWITCH_TIP");
          if (var2Lifetime129 != null) {
            LevelProgressRequest.field_k = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime129);
          }
          var2Lifetime130 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "SPIKES_TIP");
          if (var2Lifetime130 != null) {
            DelegatingCanvas.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime130);
          }
          var2Lifetime131 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "SPRING_TIP");
          if (var2Lifetime131 != null) {
            TriangleMesh.field_H = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime131);
          }
          var2Lifetime132 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "TUTORIAL_TEXT,0");
          if (var2Lifetime132 != null) {
            TutorialHintText.field_a[0] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime132);
          }
          var2Lifetime133 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "TUTORIAL_TEXT,1");
          if (var2Lifetime133 != null) {
            TutorialHintText.field_a[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime133);
          }
          var2Lifetime134 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "TUTORIAL_TEXT,2");
          if (var2Lifetime134 != null) {
            TutorialHintText.field_a[2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime134);
          }
          var2Lifetime135 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "TUTORIAL_TEXT,3");
          if (null != var2Lifetime135) {
            TutorialHintText.field_a[3] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime135);
          }
          var2Lifetime136 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "TUTORIAL_TEXT,4");
          if (var2Lifetime136 != null) {
            TutorialHintText.field_a[4] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime136);
          }
          var2Lifetime137 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "TUTORIAL_TEXT,5");
          if (var2Lifetime137 != null) {
            TutorialHintText.field_a[5] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime137);
          }
          var2Lifetime138 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "TUTORIAL_TEXT,6");
          if (var2Lifetime138 != null) {
            TutorialHintText.field_a[6] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime138);
          }
          var2Lifetime139 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "TUTORIAL_TEXT,7");
          if (null != var2Lifetime139) {
            TutorialHintText.field_a[7] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime139);
          }
          var2Lifetime140 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "TUTORIAL_TEXT,8");
          if (var2Lifetime140 != null) {
            TutorialHintText.field_a[8] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime140);
          }
          var2Lifetime141 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "TUTORIAL_TEXT,9");
          if (null != var2Lifetime141) {
            TutorialHintText.field_a[9] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime141);
          }
          var2Lifetime142 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "TUTORIAL_TEXT,10");
          if (var2Lifetime142 != null) {
            TutorialHintText.field_a[10] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime142);
          }
          var2Lifetime143 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "TUTORIAL_TEXT,11");
          if (var2Lifetime143 != null) {
            TutorialHintText.field_a[11] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime143);
          }
          var2Lifetime144 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "TUTORIAL_TEXT,12");
          if (var2Lifetime144 != null) {
            TutorialHintText.field_a[12] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime144);
          }
          var2Lifetime145 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "TUTORIAL_TEXT,13");
          if (null != var2Lifetime145) {
            TutorialHintText.field_a[13] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime145);
          }
          var2Lifetime146 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "TUTORIAL_TEXT,14");
          if (var2Lifetime146 != null) {
            TutorialHintText.field_a[14] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime146);
          }
          var2Lifetime147 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "NEW_GAME");
          if (null != var2Lifetime147) {
            PcmOutputWorker.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime147);
          }
          var2Lifetime148 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "CLASSIC_GAME");
          if (null != var2Lifetime148) {
            MarkerSliderPainter.field_e = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime148);
          }
          var2Lifetime149 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "CONTINUE");
          if (null != var2Lifetime149) {
            TextFieldValidator.field_k = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime149);
          }
          var2Lifetime150 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "SHOW_TIPS");
          if (var2Lifetime150 != null) {
            InteractiveWidget.field_H = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime150);
          }
          var2Lifetime151 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_TITLES_1");
          if (null != var2Lifetime151) {
            LoginRsaModulus.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime151);
          }
          var2Lifetime152 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_TITLES_2");
          if (null != var2Lifetime152) {
            GameAudioResources.field_h = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime152);
          }
          var2Lifetime153 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_TITLES_3");
          if (var2Lifetime153 != null) {
            IncomingPacketSupport.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime153);
          }
          var2Lifetime154 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_TITLES_4");
          if (var2Lifetime154 != null) {
            PasswordTextPainter.field_v = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime154);
          }
          var2Lifetime155 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_TITLES_5");
          if (var2Lifetime155 != null) {
            NodeHashTableIterator.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime155);
          }
          var2Lifetime156 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_TITLES_6");
          if (null != var2Lifetime156) {
            PcmOutputWorker.field_d = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime156);
          }
          var2Lifetime157 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_TITLES_7");
          if (var2Lifetime157 != null) {
            GameScoreTracker.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime157);
          }
          var2Lifetime158 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_1_1");
          if (null != var2Lifetime158) {
            ProxyAuthenticationRequiredException.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime158);
          }
          var2Lifetime159 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_1_2");
          if (null != var2Lifetime159) {
            DisplayMode.field_f = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime159);
          }
          var2Lifetime160 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_1_3");
          if (null != var2Lifetime160) {
            MidiNoteMask.field_j = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime160);
          }
          var2Lifetime161 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_2_1");
          if (var2Lifetime161 != null) {
            IntrusiveNodeHashTable.field_f = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime161);
          }
          var2Lifetime162 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_2_2");
          if (null != var2Lifetime162) {
            TriangleMesh.field_o = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime162);
          }
          var2Lifetime163 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_2_3");
          if (null != var2Lifetime163) {
            AwardListRequest.field_o = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime163);
          }
          var2Lifetime164 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_2_4");
          if (var2Lifetime164 != null) {
            BeveledMenuButton.field_v = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime164);
          }
          var2Lifetime165 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_2_5");
          if (null != var2Lifetime165) {
            UiComponent.field_q = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime165);
          }
          var2Lifetime166 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_2_6");
          if (null != var2Lifetime166) {
            AppletSettingsSupport.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime166);
          }
          var2Lifetime167 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_2_7");
          if (var2Lifetime167 != null) {
            AwardServiceSupport.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime167);
          }
          var2Lifetime168 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_2_8");
          if (var2Lifetime168 != null) {
            WhirlpoolHasher.field_d = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime168);
          }
          var2Lifetime169 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_3_1");
          if (null != var2Lifetime169) {
            IntHashTable.field_d = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime169);
          }
          var2Lifetime170 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_3_2");
          if (null != var2Lifetime170) {
            HuffmanDecoder.field_d = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime170);
          }
          var2Lifetime171 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_3_3");
          if (null != var2Lifetime171) {
            DiskCacheWorker.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime171);
          }
          var2Lifetime172 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_3_4");
          if (var2Lifetime172 != null) {
            ArchiveRequest.field_u = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime172);
          }
          var2Lifetime173 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_3_5");
          if (var2Lifetime173 != null) {
            TutorialHintText.field_d = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime173);
          }
          var2Lifetime174 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_3_6");
          if (null != var2Lifetime174) {
            ArchiveNetworkClient.field_i = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime174);
          }
          var2Lifetime175 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_4_1");
          if (null != var2Lifetime175) {
            IntrusiveNodeHashTable.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime175);
          }
          var2Lifetime176 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_4_2");
          if (var2Lifetime176 != null) {
            MenuSelectionInput.field_i = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime176);
          }
          var2Lifetime177 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_4_3");
          if (var2Lifetime177 != null) {
            LevelPreviewSupport.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime177);
          }
          var2Lifetime178 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_4_4");
          if (null != var2Lifetime178) {
            ProxyAuthenticationRequiredException.field_h = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime178);
          }
          var2Lifetime179 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_4_5");
          if (null != var2Lifetime179) {
            MeshMaterial.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime179);
          }
          var2Lifetime180 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_4_6");
          if (var2Lifetime180 != null) {
            PendingGameDataQuery.field_j = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime180);
          }
          var2Lifetime181 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_4_7");
          if (null != var2Lifetime181) {
            ClientMusicAndChatSupport.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime181);
          }
          var2Lifetime182 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_5_1");
          if (var2Lifetime182 != null) {
            MouseWheelInput.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime182);
          }
          var2Lifetime183 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_5_2");
          if (null != var2Lifetime183) {
            SocketConnector.field_f = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime183);
          }
          var2Lifetime184 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_5_3");
          if (var2Lifetime184 != null) {
            StandardContentDialog.field_lb = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime184);
          }
          var2Lifetime185 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_5_4");
          if (null != var2Lifetime185) {
            ContactEntry.field_ib = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime185);
          }
          var2Lifetime186 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_5_5");
          if (var2Lifetime186 != null) {
            RichTextLayout.field_l = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime186);
          }
          var2Lifetime187 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_5_6");
          if (null != var2Lifetime187) {
            LoginFormSupport.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime187);
          }
          var2Lifetime188 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_6_1");
          if (null != var2Lifetime188) {
            ResizableModalDialog.field_V = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime188);
          }
          var2Lifetime189 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_6_2");
          if (null != var2Lifetime189) {
            SocketArchiveNetworkClient.field_t = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime189);
          }
          var2Lifetime190 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_6_3");
          if (null != var2Lifetime190) {
            DropTargetWidgetContainer.field_E = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime190);
          }
          var2Lifetime191 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_7_1");
          if (null != var2Lifetime191) {
            AgeValidator.field_q = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime191);
          }
          var2Lifetime192 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_7_2");
          if (var2Lifetime192 != null) {
            RecentAwardUnlock.field_n = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime192);
          }
          var2Lifetime193 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_7_3");
          if (var2Lifetime193 != null) {
            IntrusiveDeque.field_g = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime193);
          }
          var2Lifetime194 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "INSTRUCTIONS_BODIES_7_4");
          if (null != var2Lifetime194) {
            EmailFormatValidator.field_o = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime194);
          }
          var2Lifetime195 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "GAME_NAME_JSTRING");
          if (null != var2Lifetime195) {
            BitPacketBuffer.field_m = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime195);
          }
          var2Lifetime196 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "GAME_COMPLETE,0");
          if (var2Lifetime196 != null) {
            HighscoreSubmission.field_u[0] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime196);
          }
          var2Lifetime197 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "GAME_COMPLETE,1");
          if (var2Lifetime197 != null) {
            HighscoreSubmission.field_u[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime197);
          }
          var2Lifetime198 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "GAME_COMPLETE,2");
          if (var2Lifetime198 != null) {
            HighscoreSubmission.field_u[2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime198);
          }
          var2Lifetime199 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "LEVEL_NOT_YET_REACHED_MESSAGE");
          if (var2Lifetime199 != null) {
            LevelSelectionList.field_C = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime199);
          }
          var2Lifetime200 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "LABEL_BUTTON_BLOCK");
          if (null != var2Lifetime200) {
            DelayedInboundPacket.field_p = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime200);
          }
          var2Lifetime201 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "LABEL_BUTTON_LEFTSLOPE");
          if (var2Lifetime201 != null) {
            RichTextLayout.field_h = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime201);
          }
          var2Lifetime202 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "LABEL_BUTTON_RIGHTSLOPE");
          if (null != var2Lifetime202) {
            IncomingPacketSupport.field_e = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime202);
          }
          var2Lifetime203 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "LABEL_LEVELNAME");
          if (null != var2Lifetime203) {
            DraggableWidgetContainer.field_G = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime203);
          }
          var2Lifetime204 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "LABEL_FLEAINFO");
          var3 = -26 / ((-20 - param0) / 37);
          if (var2Lifetime204 != null) {
            ClientNoticeContent.field_f = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime204);
          }
          var2Lifetime205 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "LABEL_FLEAINFO_LEVELSELECT");
          if (var2Lifetime205 != null) {
            TutorialHintText.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime205);
          }
          var2Lifetime206 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "LABEL_MUSTSAVE");
          if (var2Lifetime206 != null) {
            fleas.field_H = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime206);
          }
          var2Lifetime207 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "LABEL_FLEASRESCUED");
          if (var2Lifetime207 != null) {
            ViewportSizingController.field_s = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime207);
          }
          var2Lifetime208 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "LABEL_SCORE");
          if (null != var2Lifetime208) {
            SocketConnector.field_h = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime208);
          }
          var2Lifetime209 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "LABEL_SCORE_THIS_LEVEL");
          if (null != var2Lifetime209) {
            SoundEffectPlayback.field_i = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime209);
          }
          var2Lifetime210 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "BONUS");
          if (null != var2Lifetime210) {
            fleas.field_I = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime210);
          }
          var2Lifetime211 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "LABEL_BONUS_TIME");
          if (var2Lifetime211 != null) {
            NoticeFrameSetup.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime211);
          }
          var2Lifetime212 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "LABEL_LEVELCOMPLETE");
          if (null != var2Lifetime212) {
            LevelProgressRequest.field_l = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime212);
          }
          var2Lifetime213 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "LEVEL_FAIL_MESSAGE");
          if (var2Lifetime213 != null) {
            LoginCredentialType.field_d = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime213);
          }
          var2Lifetime214 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "members_benefits_captions,0");
          if (null != var2Lifetime214) {
            WidgetTheme.field_g[0] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime214);
          }
          var2Lifetime215 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "members_benefits_captions,1");
          if (null != var2Lifetime215) {
            WidgetTheme.field_g[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime215);
          }
          var2Lifetime216 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "members_benefits_captions,2");
          if (null != var2Lifetime216) {
            WidgetTheme.field_g[2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime216);
          }
          var2Lifetime217 = AlphaWidgetContainer.readLocalizedGameTextResource(0, "members_benefits_captions,3");
          if (var2Lifetime217 != null) {
            WidgetTheme.field_g[3] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2Lifetime217);
          }
          ProxyAuthenticationRequiredException.field_c = null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_777_0 = var2_ref;
          stackIn_777_1 = new StringBuilder().append("uh.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_778_2 = "null";
          } else {
            stackIn_778_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_777_0), ((StringBuilder) (Object) stackIn_777_1).append(stackIn_778_2).append(')').toString());
        }
        if (GameAppletShell.field_e) {
          fleas.field_A = (var4 == 0);
        }
    }

    RasterStateSnapshot() {
    }

    static {
        field_o = "Retry";
        field_n = new int[5];
        field_t = "Highscores";
    }
}
