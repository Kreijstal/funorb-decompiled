/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConfirmedEmailAvailabilityValidator extends TextFieldValidator {
    static int[] field_s;
    static int field_n;
    private boolean field_o;
    static int[][] field_w;
    static int field_v;
    static int field_u;
    private MatchingFieldValidator field_r;
    static int[] field_m;
    static String field_t;
    static int[] field_p;
    private String field_q;

    final static boolean excludesTextAndItsReverse(String param0, byte param1, String param2) {
        String var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        boolean stackIn_21_0 = false;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = WeightedLruCache.reverseString(param0, 0);
          if (-1 == param2.indexOf(param0) &&
            param2.indexOf(var3) == -1) {
            var4 = 28 % ((param1 + 1) / 49);
            stackIn_21_0 = (param2.startsWith(param0)) || (param2.startsWith(var3)) || (param2.endsWith(param0)) || (param2.endsWith(var3));
            return stackIn_21_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_25_0 = var3_ref;
          stackIn_25_1 = new StringBuilder().append("kc.B(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(')').toString());
        }
    }

    final static void loadLocalizedGameText(ResourceArchive param0, int param1) {
        RuntimeException stackIn_648_0 = null;
        StringBuilder stackIn_648_1 = null;
        String stackIn_649_2 = null;
        RuntimeException decompiledCaughtException = null;
        byte[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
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
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          EditableTextField.field_cb = param0;
          var2 = MouseInputHandler.readLocalizedTextResource(95, "gamename");
          if (null != var2) {
            MusicPatchNode.field_E = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
          }
          var2Lifetime1 = MouseInputHandler.readLocalizedTextResource(95, "achievement_names,0");
          if (null != var2Lifetime1) {
            BufferedSocket.field_n[0] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime1);
          }
          var2Lifetime2 = MouseInputHandler.readLocalizedTextResource(95, "achievement_names,1");
          if (null != var2Lifetime2) {
            BufferedSocket.field_n[1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime2);
          }
          var2Lifetime3 = MouseInputHandler.readLocalizedTextResource(95, "achievement_names,2");
          if (null != var2Lifetime3) {
            BufferedSocket.field_n[2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime3);
          }
          var2Lifetime4 = MouseInputHandler.readLocalizedTextResource(95, "achievement_names,3");
          if (var2Lifetime4 != null) {
            BufferedSocket.field_n[3] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime4);
          }
          var2Lifetime5 = MouseInputHandler.readLocalizedTextResource(95, "achievement_names,4");
          if (var2Lifetime5 != null) {
            BufferedSocket.field_n[4] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime5);
          }
          var2Lifetime6 = MouseInputHandler.readLocalizedTextResource(95, "achievement_names,5");
          if (null != var2Lifetime6) {
            BufferedSocket.field_n[5] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime6);
          }
          var2Lifetime7 = MouseInputHandler.readLocalizedTextResource(95, "achievement_names,6");
          if (var2Lifetime7 != null) {
            BufferedSocket.field_n[6] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime7);
          }
          var2Lifetime8 = MouseInputHandler.readLocalizedTextResource(95, "achievement_names,7");
          if (var2Lifetime8 != null) {
            BufferedSocket.field_n[7] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime8);
          }
          var2Lifetime9 = MouseInputHandler.readLocalizedTextResource(95, "achievement_names,8");
          if (var2Lifetime9 != null) {
            BufferedSocket.field_n[8] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime9);
          }
          var2Lifetime10 = MouseInputHandler.readLocalizedTextResource(95, "achievement_names,9");
          if (null != var2Lifetime10) {
            BufferedSocket.field_n[9] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime10);
          }
          var2Lifetime11 = MouseInputHandler.readLocalizedTextResource(95, "achievement_names,10");
          if (var2Lifetime11 != null) {
            BufferedSocket.field_n[10] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime11);
          }
          var2Lifetime12 = MouseInputHandler.readLocalizedTextResource(95, "achievement_names,11");
          if (var2Lifetime12 != null) {
            BufferedSocket.field_n[11] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime12);
          }
          var2Lifetime13 = MouseInputHandler.readLocalizedTextResource(95, "achievement_names,12");
          if (null != var2Lifetime13) {
            BufferedSocket.field_n[12] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime13);
          }
          var2Lifetime14 = MouseInputHandler.readLocalizedTextResource(95, "achievement_names,13");
          if (var2Lifetime14 != null) {
            BufferedSocket.field_n[13] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime14);
          }
          var2Lifetime15 = MouseInputHandler.readLocalizedTextResource(95, "achievement_names,14");
          if (var2Lifetime15 != null) {
            BufferedSocket.field_n[14] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime15);
          }
          var2Lifetime16 = MouseInputHandler.readLocalizedTextResource(95, "achievement_names,15");
          if (null != var2Lifetime16) {
            BufferedSocket.field_n[15] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime16);
          }
          var2Lifetime17 = MouseInputHandler.readLocalizedTextResource(95, "achievement_names,16");
          if (null != var2Lifetime17) {
            BufferedSocket.field_n[16] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime17);
          }
          var2Lifetime18 = MouseInputHandler.readLocalizedTextResource(95, "achievement_criteria,0");
          if (var2Lifetime18 != null) {
            IndexedSpriteState.field_j[0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime18);
          }
          var2Lifetime19 = MouseInputHandler.readLocalizedTextResource(95, "achievement_criteria,1");
          if (null != var2Lifetime19) {
            IndexedSpriteState.field_j[1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime19);
          }
          var2Lifetime20 = MouseInputHandler.readLocalizedTextResource(95, "achievement_criteria,2");
          if (null != var2Lifetime20) {
            IndexedSpriteState.field_j[2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime20);
          }
          var2Lifetime21 = MouseInputHandler.readLocalizedTextResource(95, "achievement_criteria,3");
          if (null != var2Lifetime21) {
            IndexedSpriteState.field_j[3] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime21);
          }
          var2Lifetime22 = MouseInputHandler.readLocalizedTextResource(95, "achievement_criteria,4");
          if (var2Lifetime22 != null) {
            IndexedSpriteState.field_j[4] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime22);
          }
          var2Lifetime23 = MouseInputHandler.readLocalizedTextResource(95, "achievement_criteria,5");
          if (var2Lifetime23 != null) {
            IndexedSpriteState.field_j[5] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime23);
          }
          var2Lifetime24 = MouseInputHandler.readLocalizedTextResource(95, "achievement_criteria,6");
          if (var2Lifetime24 != null) {
            IndexedSpriteState.field_j[6] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime24);
          }
          var2Lifetime25 = MouseInputHandler.readLocalizedTextResource(95, "achievement_criteria,7");
          if (null != var2Lifetime25) {
            IndexedSpriteState.field_j[7] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime25);
          }
          var2Lifetime26 = MouseInputHandler.readLocalizedTextResource(95, "achievement_criteria,8");
          if (null != var2Lifetime26) {
            IndexedSpriteState.field_j[8] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime26);
          }
          var2Lifetime27 = MouseInputHandler.readLocalizedTextResource(95, "achievement_criteria,9");
          if (null != var2Lifetime27) {
            IndexedSpriteState.field_j[9] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime27);
          }
          var2Lifetime28 = MouseInputHandler.readLocalizedTextResource(95, "achievement_criteria,10");
          if (null != var2Lifetime28) {
            IndexedSpriteState.field_j[10] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime28);
          }
          var2Lifetime29 = MouseInputHandler.readLocalizedTextResource(95, "achievement_criteria,11");
          if (var2Lifetime29 != null) {
            IndexedSpriteState.field_j[11] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime29);
          }
          var2Lifetime30 = MouseInputHandler.readLocalizedTextResource(95, "achievement_criteria,12");
          if (var2Lifetime30 != null) {
            IndexedSpriteState.field_j[12] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime30);
          }
          var2Lifetime31 = MouseInputHandler.readLocalizedTextResource(95, "achievement_criteria,13");
          if (var2Lifetime31 != null) {
            IndexedSpriteState.field_j[13] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime31);
          }
          var2Lifetime32 = MouseInputHandler.readLocalizedTextResource(95, "achievement_criteria,14");
          if (var2Lifetime32 != null) {
            IndexedSpriteState.field_j[14] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime32);
          }
          var2Lifetime33 = MouseInputHandler.readLocalizedTextResource(95, "achievement_criteria,15");
          if (null != var2Lifetime33) {
            IndexedSpriteState.field_j[15] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime33);
          }
          var2Lifetime34 = MouseInputHandler.readLocalizedTextResource(95, "achievement_criteria,16");
          if (var2Lifetime34 != null) {
            IndexedSpriteState.field_j[16] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime34);
          }
          var2Lifetime35 = MouseInputHandler.readLocalizedTextResource(95, "score_colon_space");
          if (var2Lifetime35 != null) {
            DirectByteStorage.field_h = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime35);
          }
          var2Lifetime36 = MouseInputHandler.readLocalizedTextResource(95, "time_colon_space");
          if (var2Lifetime36 != null) {
            DualLinkNode.field_j = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime36);
          }
          var2Lifetime37 = MouseInputHandler.readLocalizedTextResource(95, "cross");
          if (null != var2Lifetime37) {
            CommonInterfaceAssets.field_b = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime37);
          }
          var2Lifetime38 = MouseInputHandler.readLocalizedTextResource(95, "instructions_pages,0");
          if (var2Lifetime38 != null) {
            ClientTimingAndPlayback.field_b[0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime38);
          }
          var2Lifetime39 = MouseInputHandler.readLocalizedTextResource(95, "instructions_pages,1");
          if (var2Lifetime39 != null) {
            ClientTimingAndPlayback.field_b[1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime39);
          }
          var2Lifetime40 = MouseInputHandler.readLocalizedTextResource(95, "instructions_pages,4");
          if (var2Lifetime40 != null) {
            ClientTimingAndPlayback.field_b[4] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime40);
          }
          var2Lifetime41 = MouseInputHandler.readLocalizedTextResource(95, "instructions_pages,6");
          if (var2Lifetime41 != null) {
            ClientTimingAndPlayback.field_b[6] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime41);
          }
          var2Lifetime42 = MouseInputHandler.readLocalizedTextResource(95, "instructions_pages,7");
          if (null != var2Lifetime42) {
            ClientTimingAndPlayback.field_b[7] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime42);
          }
          var2Lifetime43 = MouseInputHandler.readLocalizedTextResource(95, "instructions_pages,8");
          if (null != var2Lifetime43) {
            ClientTimingAndPlayback.field_b[8] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime43);
          }
          var2Lifetime44 = MouseInputHandler.readLocalizedTextResource(95, "instructions_pages,9");
          if (null != var2Lifetime44) {
            ClientTimingAndPlayback.field_b[9] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime44);
          }
          var2Lifetime45 = MouseInputHandler.readLocalizedTextResource(95, "instructions_titles,0");
          if (var2Lifetime45 != null) {
            RasterBuffer.helpTopicTitles[0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime45);
          }
          var2Lifetime46 = MouseInputHandler.readLocalizedTextResource(95, "instructions_titles,1");
          if (var2Lifetime46 != null) {
            RasterBuffer.helpTopicTitles[1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime46);
          }
          var2Lifetime47 = MouseInputHandler.readLocalizedTextResource(95, "instructions_titles,2");
          if (null != var2Lifetime47) {
            RasterBuffer.helpTopicTitles[2] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime47);
          }
          var2Lifetime48 = MouseInputHandler.readLocalizedTextResource(95, "instructions_titles,3");
          if (var2Lifetime48 != null) {
            RasterBuffer.helpTopicTitles[3] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime48);
          }
          var2Lifetime49 = MouseInputHandler.readLocalizedTextResource(95, "instructions_titles,4");
          if (var2Lifetime49 != null) {
            RasterBuffer.helpTopicTitles[4] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime49);
          }
          var2Lifetime50 = MouseInputHandler.readLocalizedTextResource(95, "instructions_titles,5");
          if (null != var2Lifetime50) {
            RasterBuffer.helpTopicTitles[5] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime50);
          }
          var2Lifetime51 = MouseInputHandler.readLocalizedTextResource(95, "instructions_titles,6");
          if (var2Lifetime51 != null) {
            RasterBuffer.helpTopicTitles[6] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime51);
          }
          var2Lifetime52 = MouseInputHandler.readLocalizedTextResource(95, "instructions_titles,7");
          if (var2Lifetime52 != null) {
            RasterBuffer.helpTopicTitles[7] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime52);
          }
          var2Lifetime53 = MouseInputHandler.readLocalizedTextResource(95, "instructions_titles,8");
          if (null != var2Lifetime53) {
            RasterBuffer.helpTopicTitles[8] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime53);
          }
          var2Lifetime54 = MouseInputHandler.readLocalizedTextResource(95, "instructions_titles,9");
          if (var2Lifetime54 != null) {
            RasterBuffer.helpTopicTitles[9] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime54);
          }
          var2Lifetime55 = MouseInputHandler.readLocalizedTextResource(95, "example_help_text");
          if (null != var2Lifetime55) {
            ArchiveProvider.field_f = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime55);
          }
          var2Lifetime56 = MouseInputHandler.readLocalizedTextResource(95, "seal");
          if (null != var2Lifetime56) {
            ReflectionCheckRequest.field_y = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime56);
          }
          var2Lifetime57 = MouseInputHandler.readLocalizedTextResource(95, "basic_controls,0,0");
          if (var2Lifetime57 != null) {
            StandardContentDialog.field_ob[0][0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime57);
          }
          var2Lifetime58 = MouseInputHandler.readLocalizedTextResource(95, "basic_controls,1,0");
          if (null != var2Lifetime58) {
            StandardContentDialog.field_ob[1][0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime58);
          }
          var2Lifetime59 = MouseInputHandler.readLocalizedTextResource(95, "basic_controls,2,0");
          if (null != var2Lifetime59) {
            StandardContentDialog.field_ob[2][0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime59);
          }
          var2Lifetime60 = MouseInputHandler.readLocalizedTextResource(95, "basic_controls,3,0");
          if (var2Lifetime60 != null) {
            StandardContentDialog.field_ob[3][0] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime60);
          }
          var2Lifetime61 = MouseInputHandler.readLocalizedTextResource(95, "basic_controls,3,1");
          if (var2Lifetime61 != null) {
            StandardContentDialog.field_ob[3][1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime61);
          }
          var2Lifetime62 = MouseInputHandler.readLocalizedTextResource(95, "BACK");
          if (null != var2Lifetime62) {
            ContactAndAchievementSupport.field_q = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime62);
          }
          var2Lifetime63 = MouseInputHandler.readLocalizedTextResource(95, "HELP_POSTS_ON");
          if (null != var2Lifetime63) {
            ReflectionCheckRequest.field_i = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime63);
          }
          var2Lifetime64 = MouseInputHandler.readLocalizedTextResource(95, "HELP_POSTS_OFF");
          if (var2Lifetime64 != null) {
            ShortValueRequest.field_n = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime64);
          }
          var2Lifetime65 = MouseInputHandler.readLocalizedTextResource(95, "benefits,0");
          if (var2Lifetime65 != null) {
            EmailFormatValidator.field_p[0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime65);
          }
          var2Lifetime66 = MouseInputHandler.readLocalizedTextResource(95, "benefits,1");
          if (var2Lifetime66 != null) {
            EmailFormatValidator.field_p[1] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime66);
          }
          var2Lifetime67 = MouseInputHandler.readLocalizedTextResource(95, "benefits,2");
          if (null != var2Lifetime67) {
            EmailFormatValidator.field_p[2] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime67);
          }
          var2Lifetime68 = MouseInputHandler.readLocalizedTextResource(95, "MONK_NAMES,0");
          if (null != var2Lifetime68) {
            LinkTextRenderer.field_a[0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime68);
          }
          var2Lifetime69 = MouseInputHandler.readLocalizedTextResource(95, "MONK_NAMES,1");
          if (null != var2Lifetime69) {
            LinkTextRenderer.field_a[1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime69);
          }
          var2Lifetime70 = MouseInputHandler.readLocalizedTextResource(95, "MONK_NAMES,2");
          if (null != var2Lifetime70) {
            LinkTextRenderer.field_a[2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime70);
          }
          var2Lifetime71 = MouseInputHandler.readLocalizedTextResource(95, "MASTER_MONK_NAMES,0");
          if (var2Lifetime71 != null) {
            NameSuggestionsPanel.field_J[0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime71);
          }
          var2Lifetime72 = MouseInputHandler.readLocalizedTextResource(95, "MASTER_MONK_NAMES,1");
          if (null != var2Lifetime72) {
            NameSuggestionsPanel.field_J[1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime72);
          }
          var2Lifetime73 = MouseInputHandler.readLocalizedTextResource(95, "MASTER_MONK_NAMES,2");
          if (null != var2Lifetime73) {
            NameSuggestionsPanel.field_J[2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime73);
          }
          var2Lifetime74 = MouseInputHandler.readLocalizedTextResource(95, "UNIT_NAMES,0");
          if (var2Lifetime74 != null) {
            AccountNameAvailabilityValidator.field_p[0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime74);
          }
          var2Lifetime75 = MouseInputHandler.readLocalizedTextResource(95, "UNIT_NAMES,1");
          if (var2Lifetime75 != null) {
            AccountNameAvailabilityValidator.field_p[1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime75);
          }
          var2Lifetime76 = MouseInputHandler.readLocalizedTextResource(95, "UNIT_NAMES,2");
          if (null != var2Lifetime76) {
            AccountNameAvailabilityValidator.field_p[2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime76);
          }
          var2Lifetime77 = MouseInputHandler.readLocalizedTextResource(95, "UNIT_NAMES,3");
          if (null != var2Lifetime77) {
            AccountNameAvailabilityValidator.field_p[3] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime77);
          }
          var2Lifetime78 = MouseInputHandler.readLocalizedTextResource(95, "UNIT_NAMES,4");
          if (null != var2Lifetime78) {
            AccountNameAvailabilityValidator.field_p[4] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime78);
          }
          var2Lifetime79 = MouseInputHandler.readLocalizedTextResource(95, "UNIT_NAMES,5");
          if (var2Lifetime79 != null) {
            AccountNameAvailabilityValidator.field_p[5] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime79);
          }
          var2Lifetime80 = MouseInputHandler.readLocalizedTextResource(95, "COIN_NAMES,0");
          if (var2Lifetime80 != null) {
            QuickChatFieldType.field_a[0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime80);
          }
          var2Lifetime81 = MouseInputHandler.readLocalizedTextResource(95, "COIN_NAMES,1");
          if (var2Lifetime81 != null) {
            QuickChatFieldType.field_a[1] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime81);
          }
          var2Lifetime82 = MouseInputHandler.readLocalizedTextResource(95, "COIN_NAMES,2");
          if (null != var2Lifetime82) {
            QuickChatFieldType.field_a[2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime82);
          }
          var2Lifetime83 = MouseInputHandler.readLocalizedTextResource(95, "COIN_NAMES,3");
          if (var2Lifetime83 != null) {
            QuickChatFieldType.field_a[3] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime83);
          }
          var2Lifetime84 = MouseInputHandler.readLocalizedTextResource(95, "POWER_UP_NAMES,0");
          if (null != var2Lifetime84) {
            WeightedCacheEntry.field_u[0] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime84);
          }
          var2Lifetime85 = MouseInputHandler.readLocalizedTextResource(95, "POWER_UP_NAMES,1");
          if (null != var2Lifetime85) {
            WeightedCacheEntry.field_u[1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime85);
          }
          var2Lifetime86 = MouseInputHandler.readLocalizedTextResource(95, "POWER_UP_NAMES,2");
          if (var2Lifetime86 != null) {
            WeightedCacheEntry.field_u[2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime86);
          }
          var2Lifetime87 = MouseInputHandler.readLocalizedTextResource(95, "POWER_UP_NAMES,3");
          if (var2Lifetime87 != null) {
            WeightedCacheEntry.field_u[3] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime87);
          }
          var2Lifetime88 = MouseInputHandler.readLocalizedTextResource(95, "ITEM_NAMES,0");
          if (null != var2Lifetime88) {
            ArchiveProvider.field_d[0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime88);
          }
          var2Lifetime89 = MouseInputHandler.readLocalizedTextResource(95, "ITEM_NAMES,1");
          if (null != var2Lifetime89) {
            ArchiveProvider.field_d[1] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime89);
          }
          var2Lifetime90 = MouseInputHandler.readLocalizedTextResource(95, "ITEM_NAMES,2");
          if (var2Lifetime90 != null) {
            ArchiveProvider.field_d[2] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime90);
          }
          var2Lifetime91 = MouseInputHandler.readLocalizedTextResource(95, "ITEM_NAMES,3");
          if (var2Lifetime91 != null) {
            ArchiveProvider.field_d[3] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime91);
          }
          var2Lifetime92 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,0");
          if (null != var2Lifetime92) {
            DualLinkNodeHashTable.field_h[0][0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime92);
          }
          var2Lifetime93 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,1");
          if (var2Lifetime93 != null) {
            DualLinkNodeHashTable.field_h[0][1] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime93);
          }
          var2Lifetime94 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,2");
          if (var2Lifetime94 != null) {
            DualLinkNodeHashTable.field_h[0][2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime94);
          }
          if (param1 != 0) {
            field_m = (int[]) null;
          }
          var2Lifetime95 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,3");
          if (var2Lifetime95 != null) {
            DualLinkNodeHashTable.field_h[0][3] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime95);
          }
          var2Lifetime96 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,4");
          if (var2Lifetime96 != null) {
            DualLinkNodeHashTable.field_h[0][4] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime96);
          }
          var2Lifetime97 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,5");
          if (null != var2Lifetime97) {
            DualLinkNodeHashTable.field_h[0][5] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime97);
          }
          var2Lifetime98 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,6");
          if (var2Lifetime98 != null) {
            DualLinkNodeHashTable.field_h[0][6] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime98);
          }
          var2Lifetime99 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,7");
          if (null != var2Lifetime99) {
            DualLinkNodeHashTable.field_h[0][7] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime99);
          }
          var2Lifetime100 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,8");
          if (var2Lifetime100 != null) {
            DualLinkNodeHashTable.field_h[0][8] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime100);
          }
          var2Lifetime101 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,9");
          if (var2Lifetime101 != null) {
            DualLinkNodeHashTable.field_h[0][9] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime101);
          }
          var2Lifetime102 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,10");
          if (null != var2Lifetime102) {
            DualLinkNodeHashTable.field_h[0][10] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime102);
          }
          var2Lifetime103 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,11");
          if (var2Lifetime103 != null) {
            DualLinkNodeHashTable.field_h[0][11] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime103);
          }
          var2Lifetime104 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,12");
          if (null != var2Lifetime104) {
            DualLinkNodeHashTable.field_h[0][12] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime104);
          }
          var2Lifetime105 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,13");
          if (null != var2Lifetime105) {
            DualLinkNodeHashTable.field_h[0][13] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime105);
          }
          var2Lifetime106 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,14");
          if (var2Lifetime106 != null) {
            DualLinkNodeHashTable.field_h[0][14] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime106);
          }
          var2Lifetime107 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,15");
          if (var2Lifetime107 != null) {
            DualLinkNodeHashTable.field_h[0][15] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime107);
          }
          var2Lifetime108 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,16");
          if (null != var2Lifetime108) {
            DualLinkNodeHashTable.field_h[0][16] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime108);
          }
          var2Lifetime109 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,0,17");
          if (var2Lifetime109 != null) {
            DualLinkNodeHashTable.field_h[0][17] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime109);
          }
          var2Lifetime110 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,1,0");
          if (null != var2Lifetime110) {
            DualLinkNodeHashTable.field_h[1][0] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime110);
          }
          var2Lifetime111 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,1,1");
          if (null != var2Lifetime111) {
            DualLinkNodeHashTable.field_h[1][1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime111);
          }
          var2Lifetime112 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,1,2");
          if (var2Lifetime112 != null) {
            DualLinkNodeHashTable.field_h[1][2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime112);
          }
          var2Lifetime113 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,1,3");
          if (null != var2Lifetime113) {
            DualLinkNodeHashTable.field_h[1][3] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime113);
          }
          var2Lifetime114 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,1,4");
          if (var2Lifetime114 != null) {
            DualLinkNodeHashTable.field_h[1][4] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime114);
          }
          var2Lifetime115 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,1,5");
          if (var2Lifetime115 != null) {
            DualLinkNodeHashTable.field_h[1][5] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime115);
          }
          var2Lifetime116 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,1,6");
          if (null != var2Lifetime116) {
            DualLinkNodeHashTable.field_h[1][6] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime116);
          }
          var2Lifetime117 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,1,7");
          if (null != var2Lifetime117) {
            DualLinkNodeHashTable.field_h[1][7] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime117);
          }
          var2Lifetime118 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,1,8");
          if (var2Lifetime118 != null) {
            DualLinkNodeHashTable.field_h[1][8] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime118);
          }
          var2Lifetime119 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,1,9");
          if (null != var2Lifetime119) {
            DualLinkNodeHashTable.field_h[1][9] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime119);
          }
          var2Lifetime120 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,1,10");
          if (var2Lifetime120 != null) {
            DualLinkNodeHashTable.field_h[1][10] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime120);
          }
          var2Lifetime121 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,1,11");
          if (var2Lifetime121 != null) {
            DualLinkNodeHashTable.field_h[1][11] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime121);
          }
          var2Lifetime122 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,2,0");
          if (var2Lifetime122 != null) {
            DualLinkNodeHashTable.field_h[2][0] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime122);
          }
          var2Lifetime123 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,2,1");
          if (null != var2Lifetime123) {
            DualLinkNodeHashTable.field_h[2][1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime123);
          }
          var2Lifetime124 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,2,2");
          if (var2Lifetime124 != null) {
            DualLinkNodeHashTable.field_h[2][2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime124);
          }
          var2Lifetime125 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,2,3");
          if (var2Lifetime125 != null) {
            DualLinkNodeHashTable.field_h[2][3] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime125);
          }
          var2Lifetime126 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,2,4");
          if (null != var2Lifetime126) {
            DualLinkNodeHashTable.field_h[2][4] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime126);
          }
          var2Lifetime127 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,2,5");
          if (null != var2Lifetime127) {
            DualLinkNodeHashTable.field_h[2][5] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime127);
          }
          var2Lifetime128 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,2,6");
          if (var2Lifetime128 != null) {
            DualLinkNodeHashTable.field_h[2][6] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime128);
          }
          var2Lifetime129 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,3,0");
          if (null != var2Lifetime129) {
            DualLinkNodeHashTable.field_h[3][0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime129);
          }
          var2Lifetime130 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,3,1");
          if (null != var2Lifetime130) {
            DualLinkNodeHashTable.field_h[3][1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime130);
          }
          var2Lifetime131 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,3,2");
          if (var2Lifetime131 != null) {
            DualLinkNodeHashTable.field_h[3][2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime131);
          }
          var2Lifetime132 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,3,3");
          if (var2Lifetime132 != null) {
            DualLinkNodeHashTable.field_h[3][3] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime132);
          }
          var2Lifetime133 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,3,4");
          if (var2Lifetime133 != null) {
            DualLinkNodeHashTable.field_h[3][4] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime133);
          }
          var2Lifetime134 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,3,5");
          if (null != var2Lifetime134) {
            DualLinkNodeHashTable.field_h[3][5] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime134);
          }
          var2Lifetime135 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,3,6");
          if (null != var2Lifetime135) {
            DualLinkNodeHashTable.field_h[3][6] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime135);
          }
          var2Lifetime136 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,3,7");
          if (var2Lifetime136 != null) {
            DualLinkNodeHashTable.field_h[3][7] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime136);
          }
          var2Lifetime137 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,3,8");
          if (var2Lifetime137 != null) {
            DualLinkNodeHashTable.field_h[3][8] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime137);
          }
          var2Lifetime138 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,3,9");
          if (null != var2Lifetime138) {
            DualLinkNodeHashTable.field_h[3][9] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime138);
          }
          var2Lifetime139 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,3,10");
          if (null != var2Lifetime139) {
            DualLinkNodeHashTable.field_h[3][10] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime139);
          }
          var2Lifetime140 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,3,11");
          if (var2Lifetime140 != null) {
            DualLinkNodeHashTable.field_h[3][11] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime140);
          }
          var2Lifetime141 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,3,12");
          if (null != var2Lifetime141) {
            DualLinkNodeHashTable.field_h[3][12] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime141);
          }
          var2Lifetime142 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,3,13");
          if (var2Lifetime142 != null) {
            DualLinkNodeHashTable.field_h[3][13] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime142);
          }
          var2Lifetime143 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,4,0");
          if (var2Lifetime143 != null) {
            DualLinkNodeHashTable.field_h[4][0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime143);
          }
          var2Lifetime144 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,4,1");
          if (null != var2Lifetime144) {
            DualLinkNodeHashTable.field_h[4][1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime144);
          }
          var2Lifetime145 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,4,2");
          if (null != var2Lifetime145) {
            DualLinkNodeHashTable.field_h[4][2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime145);
          }
          var2Lifetime146 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,4,3");
          if (null != var2Lifetime146) {
            DualLinkNodeHashTable.field_h[4][3] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime146);
          }
          var2Lifetime147 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,4,4");
          if (var2Lifetime147 != null) {
            DualLinkNodeHashTable.field_h[4][4] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime147);
          }
          var2Lifetime148 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,4,5");
          if (null != var2Lifetime148) {
            DualLinkNodeHashTable.field_h[4][5] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime148);
          }
          var2Lifetime149 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,4,6");
          if (var2Lifetime149 != null) {
            DualLinkNodeHashTable.field_h[4][6] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime149);
          }
          var2Lifetime150 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,4,7");
          if (null != var2Lifetime150) {
            DualLinkNodeHashTable.field_h[4][7] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime150);
          }
          var2Lifetime151 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,4,8");
          if (null != var2Lifetime151) {
            DualLinkNodeHashTable.field_h[4][8] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime151);
          }
          var2Lifetime152 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT,5,0");
          if (null != var2Lifetime152) {
            DualLinkNodeHashTable.field_h[5][0] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime152);
          }
          var2Lifetime153 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT_MISSING");
          if (null != var2Lifetime153) {
            LevelProgressAndHelpState.field_d = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime153);
          }
          var2Lifetime154 = MouseInputHandler.readLocalizedTextResource(95, "LEVEL_EXIT_UNLOCKED");
          if (var2Lifetime154 != null) {
            ResourceArchive.field_k = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime154);
          }
          var2Lifetime155 = MouseInputHandler.readLocalizedTextResource(95, "COLLECT_MORE_SEALS");
          if (null != var2Lifetime155) {
            PacketBuffer.field_p = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime155);
          }
          var2Lifetime156 = MouseInputHandler.readLocalizedTextResource(95, "INTRO_TEXT,0,0");
          if (var2Lifetime156 != null) {
            AccountRegistrationPanel.field_bb[0][0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime156);
          }
          var2Lifetime157 = MouseInputHandler.readLocalizedTextResource(95, "INTRO_TEXT,1,0");
          if (var2Lifetime157 != null) {
            AccountRegistrationPanel.field_bb[1][0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime157);
          }
          var2Lifetime158 = MouseInputHandler.readLocalizedTextResource(95, "INTRO_TEXT,1,1");
          if (var2Lifetime158 != null) {
            AccountRegistrationPanel.field_bb[1][1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime158);
          }
          var2Lifetime159 = MouseInputHandler.readLocalizedTextResource(95, "INTRO_TEXT,2,0");
          if (var2Lifetime159 != null) {
            AccountRegistrationPanel.field_bb[2][0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime159);
          }
          var2Lifetime160 = MouseInputHandler.readLocalizedTextResource(95, "INTRO_TEXT,2,1");
          if (null != var2Lifetime160) {
            AccountRegistrationPanel.field_bb[2][1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime160);
          }
          var2Lifetime161 = MouseInputHandler.readLocalizedTextResource(95, "INTRO_TEXT,3,0");
          if (var2Lifetime161 != null) {
            AccountRegistrationPanel.field_bb[3][0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime161);
          }
          var2Lifetime162 = MouseInputHandler.readLocalizedTextResource(95, "INTRO_TEXT,3,1");
          if (null != var2Lifetime162) {
            AccountRegistrationPanel.field_bb[3][1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime162);
          }
          var2Lifetime163 = MouseInputHandler.readLocalizedTextResource(95, "INTRO_TEXT,3,2");
          if (var2Lifetime163 != null) {
            AccountRegistrationPanel.field_bb[3][2] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime163);
          }
          var2Lifetime164 = MouseInputHandler.readLocalizedTextResource(95, "INTRO_TEXT,4,0");
          if (var2Lifetime164 != null) {
            AccountRegistrationPanel.field_bb[4][0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime164);
          }
          var2Lifetime165 = MouseInputHandler.readLocalizedTextResource(95, "GAME_COMPLETE_TEXT,0,0");
          if (var2Lifetime165 != null) {
            TriangleMesh.field_b[0][0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime165);
          }
          var2Lifetime166 = MouseInputHandler.readLocalizedTextResource(95, "GAME_COMPLETE_TEXT,0,1");
          if (null != var2Lifetime166) {
            TriangleMesh.field_b[0][1] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime166);
          }
          var2Lifetime167 = MouseInputHandler.readLocalizedTextResource(95, "GAME_COMPLETE_TEXT,1,0");
          if (null != var2Lifetime167) {
            TriangleMesh.field_b[1][0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime167);
          }
          var2Lifetime168 = MouseInputHandler.readLocalizedTextResource(95, "GAME_COMPLETE_TEXT,1,1");
          if (var2Lifetime168 != null) {
            TriangleMesh.field_b[1][1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime168);
          }
          var2Lifetime169 = MouseInputHandler.readLocalizedTextResource(95, "HELP_TEXT_ENTER_DOOR");
          if (var2Lifetime169 != null) {
            QuickChatFieldType.field_h = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime169);
          }
          var2Lifetime170 = MouseInputHandler.readLocalizedTextResource(95, "OPTION_TEXT_MISSING_ERROR");
          if (null != var2Lifetime170) {
            WhirlpoolAndBrowserSupport.field_a = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime170);
          }
          var2Lifetime171 = MouseInputHandler.readLocalizedTextResource(95, "PLAYER_CONTROL_INSTRUCTIONS,0,0");
          if (null != var2Lifetime171) {
            TowerProjectionAndSpriteState.field_c[0][0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime171);
          }
          var2Lifetime172 = MouseInputHandler.readLocalizedTextResource(95, "PLAYER_CONTROL_INSTRUCTIONS,0,1");
          if (null != var2Lifetime172) {
            TowerProjectionAndSpriteState.field_c[0][1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime172);
          }
          var2Lifetime173 = MouseInputHandler.readLocalizedTextResource(95, "PLAYER_CONTROL_INSTRUCTIONS,1,0");
          if (var2Lifetime173 != null) {
            TowerProjectionAndSpriteState.field_c[1][0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime173);
          }
          var2Lifetime174 = MouseInputHandler.readLocalizedTextResource(95, "PLAYER_CONTROL_INSTRUCTIONS,1,1");
          if (var2Lifetime174 != null) {
            TowerProjectionAndSpriteState.field_c[1][1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime174);
          }
          var2Lifetime175 = MouseInputHandler.readLocalizedTextResource(95, "PLAYER_CONTROL_INSTRUCTIONS,2,0");
          if (null != var2Lifetime175) {
            TowerProjectionAndSpriteState.field_c[2][0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime175);
          }
          var2Lifetime176 = MouseInputHandler.readLocalizedTextResource(95, "PLAYER_CONTROL_INSTRUCTIONS,2,1");
          if (var2Lifetime176 != null) {
            TowerProjectionAndSpriteState.field_c[2][1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime176);
          }
          var2Lifetime177 = MouseInputHandler.readLocalizedTextResource(95, "PLAYER_CONTROL_INSTRUCTIONS,3,0");
          if (var2Lifetime177 != null) {
            TowerProjectionAndSpriteState.field_c[3][0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime177);
          }
          var2Lifetime178 = MouseInputHandler.readLocalizedTextResource(95, "PLAYER_CONTROL_INSTRUCTIONS,3,1");
          if (null != var2Lifetime178) {
            TowerProjectionAndSpriteState.field_c[3][1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime178);
          }
          var2Lifetime179 = MouseInputHandler.readLocalizedTextResource(95, "NOT_AVAILABLE");
          if (var2Lifetime179 != null) {
            CachedArchiveSource.field_B = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime179);
          }
          var2Lifetime180 = MouseInputHandler.readLocalizedTextResource(95, "INTERFACE_INSTRUCTIONS,0");
          if (var2Lifetime180 != null) {
            IntrusiveDeque.field_d[0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime180);
          }
          var2Lifetime181 = MouseInputHandler.readLocalizedTextResource(95, "INTERFACE_INSTRUCTIONS,1");
          if (null != var2Lifetime181) {
            IntrusiveDeque.field_d[1] = StrongCacheEntry.decodeCp1252Bytes(param1 + 18990, var2Lifetime181);
          }
          var2Lifetime182 = MouseInputHandler.readLocalizedTextResource(95, "INTERFACE_INSTRUCTIONS,2");
          if (null != var2Lifetime182) {
            IntrusiveDeque.field_d[2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime182);
          }
          var2Lifetime183 = MouseInputHandler.readLocalizedTextResource(95, "INTERFACE_INSTRUCTIONS,3");
          if (var2Lifetime183 != null) {
            IntrusiveDeque.field_d[3] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param1, 18990), var2Lifetime183);
          }
          var2Lifetime184 = MouseInputHandler.readLocalizedTextResource(95, "HEALTH_POTION_MESSAGE");
          if (var2Lifetime184 != null) {
            RichTextWidget.field_P = StrongCacheEntry.decodeCp1252Bytes(18990, var2Lifetime184);
          }
          var2Lifetime185 = MouseInputHandler.readLocalizedTextResource(95, "keycode_attack");
          if (null != var2Lifetime185) {
            ByteStorage.field_d = 255 & var2Lifetime185[0];
          }
          var2Lifetime186 = MouseInputHandler.readLocalizedTextResource(95, "keycode_jump");
          EditableTextField.field_cb = null;
          if (null != var2Lifetime186) {
            FullscreenNoticeType.field_a = 255 & var2Lifetime186[0];
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_648_0 = var2_ref;
          stackIn_648_1 = new StringBuilder().append("kc.F(");
          if (param0 == null) {
            stackIn_649_2 = "null";
          } else {
            stackIn_649_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_648_0), ((StringBuilder) (Object) stackIn_648_1).append(stackIn_649_2).append(',').append(param1).append(')').toString());
        }
        if (GameApplet.field_k != 0) {
          TorChallenge.field_F = (var3 == 0);
        }
    }

    public static void clearClientResourceReferences(byte param0) {
        field_p = null;
        field_m = null;
        if (param0 != 102) {
          return;
        }
        try {
          field_s = null;
          field_t = null;
          field_w = (int[][]) null;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "kc.E(" + param0 + ')');
        }
    }

    final String getValidationMessage(String param0, byte param1) {
        RuntimeException var3 = null;
        String stackIn_2_0 = null;
        String stackIn_10_0 = null;
        String stackIn_12_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_r.getValidationStatus((byte) 24, param0) == SpriteLoader.field_c) {
            stackIn_2_0 = this.field_r.getValidationMessage(param0, (byte) -24);
            return stackIn_2_0;
          }
          if (param1 != -24) {
            ConfirmedEmailAvailabilityValidator.excludesTextAndItsReverse((String) null, (byte) -57, (String) null);
          }
          if (this.getValidationStatus((byte) 24, param0) == SpriteLoader.field_c) {
            stackIn_10_0 = WidgetStyleProperties.field_cb;
            return stackIn_10_0;
          }
          stackIn_12_0 = BufferedCacheFile.field_c;
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_16_0 = var3;
          stackIn_16_1 = new StringBuilder().append("kc.C(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void enterReconnectState(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (WidgetStyleLayer.field_c == param0 ||
            !LevelDecoder.isLoginReadinessCheckSatisfied((byte) 91)) {
            OfflineSessionAndSaveSupport.beginReconnectLogin((byte) 91);
            WidgetStyleLayer.field_c = 11;
          }
          AmbientSoundController.field_d = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "kc.L(" + param0 + ')');
        }
    }

    ConfirmedEmailAvailabilityValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        this.field_o = false;
        this.field_q = "";
        try {
          this.field_r = new MatchingFieldValidator(param0, param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("kc.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void blendHalfFlatScanline(int param0, int[] param1, byte param2, int param3, int param4) {
        RuntimeException runtimeException = null;
        int[] var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = TorChallenge.field_F ? 1 : 0;
        try {
          while (true) {
            param4--;
            if (param4 >= 0) {
              var5 = param1;
              var6 = param3;
              var7 = param0;
              var5[var6] = var7 + (SavedProgressAndConnectionStatus.bitwiseAnd(16711422, var5[var6]) >> 1);
              param3++;
              if (var8 != 0) {
                return;
              }
              continue;
            }
            break;
          }
          if (param2 != -39) {
            field_p = (int[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_13_0 = runtimeException;
          stackIn_13_1 = new StringBuilder().append("kc.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static AccountInputValue getAccountEmailState(int param0) {
        RuntimeException var1 = null;
        AccountInputValue stackIn_2_0 = null;
        AccountInputValue stackIn_4_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 2) {
            stackIn_4_0 = new AccountInputValue(EmailFormatValidator.getAccountEmailInput(param0 ^ -24042), TowerProjectionSetup.isEmailAvailabilityPending((byte) -63));
            return stackIn_4_0;
          }
          stackIn_2_0 = (AccountInputValue) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "kc.A(" + param0 + ')');
        }
    }

    final FieldValidationStatus getValidationStatus(byte param0, String param1) {
        EmailAvailabilityResult var3 = null;
        RuntimeException var3_ref = null;
        FieldValidationStatus stackIn_2_0 = null;
        FieldValidationStatus stackIn_6_0 = null;
        FieldValidationStatus stackIn_12_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_r.getValidationStatus(param0, param1) == SpriteLoader.field_c) {
            stackIn_2_0 = SpriteLoader.field_c;
            return stackIn_2_0;
          }
          if (!param1.equals(this.field_q)) {
            var3 = ModalDialogHost.getEmailAvailabilityResult(param1, param0 + 89);
            if (!var3.hasAvailabilityReply(0)) {
              stackIn_6_0 = SavedProgressAndConnectionStatus.field_c;
              return stackIn_6_0;
            }
            this.field_q = param1;
            this.field_o = var3.isEmailAvailable(false);
          }
          if (!this.field_o) {
            stackIn_12_0 = SpriteLoader.field_c;
          } else {
            stackIn_12_0 = ArchiveIndex.field_w;
          }
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_16_0 = var3_ref;
          stackIn_16_1 = new StringBuilder().append("kc.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    static {
        field_n = 0;
        field_u = 0;
        field_w = (int[][]) null;
        field_v = 0;
        field_m = new int[8192];
        field_t = "OVER <%0>";
        field_p = new int[]{20, 20, 20, 30, 20, 30};
    }
}
