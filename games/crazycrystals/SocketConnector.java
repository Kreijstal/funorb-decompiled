/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class SocketConnector {
    String field_c;
    int field_d;
    static RgbSprite field_b;
    static AccountRequestState field_e;
    static SpatialSoundEffect field_a;

    public static void clearSocketConnectorSharedReferences(int param0) {
        try {
          field_e = null;
          field_a = null;
          field_b = null;
          int var1_int = -108 % ((59 - param0) / 53);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "tl.D(" + param0 + ')');
        }
    }

    final static void loadLocalizedGameText(int param0, ResourceArchive param1) {
        RuntimeException stackIn_1007_0 = null;
        StringBuilder stackIn_1007_1 = null;
        String stackIn_1008_2 = null;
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
        byte[] var2Lifetime218;
        byte[] var2Lifetime219;
        byte[] var2Lifetime220;
        byte[] var2Lifetime221;
        byte[] var2Lifetime222;
        byte[] var2Lifetime223;
        byte[] var2Lifetime224;
        byte[] var2Lifetime225;
        byte[] var2Lifetime226;
        byte[] var2Lifetime227;
        byte[] var2Lifetime228;
        byte[] var2Lifetime229;
        byte[] var2Lifetime230;
        byte[] var2Lifetime231;
        byte[] var2Lifetime232;
        byte[] var2Lifetime233;
        byte[] var2Lifetime234;
        byte[] var2Lifetime235;
        byte[] var2Lifetime236;
        byte[] var2Lifetime237;
        byte[] var2Lifetime238;
        byte[] var2Lifetime239;
        byte[] var2Lifetime240;
        byte[] var2Lifetime241;
        byte[] var2Lifetime242;
        byte[] var2Lifetime243;
        byte[] var2Lifetime244;
        byte[] var2Lifetime245;
        byte[] var2Lifetime246;
        byte[] var2Lifetime247;
        byte[] var2Lifetime248;
        byte[] var2Lifetime249;
        byte[] var2Lifetime250;
        byte[] var2Lifetime251;
        byte[] var2Lifetime252;
        byte[] var2Lifetime253;
        byte[] var2Lifetime254;
        byte[] var2Lifetime255;
        byte[] var2Lifetime256;
        byte[] var2Lifetime257;
        byte[] var2Lifetime258;
        byte[] var2Lifetime259;
        byte[] var2Lifetime260;
        byte[] var2Lifetime261;
        byte[] var2Lifetime262;
        byte[] var2Lifetime263;
        byte[] var2Lifetime264;
        byte[] var2Lifetime265;
        byte[] var2Lifetime266;
        byte[] var2Lifetime267;
        byte[] var2Lifetime268;
        byte[] var2Lifetime269;
        byte[] var2Lifetime270;
        byte[] var2Lifetime271;
        byte[] var2Lifetime272;
        byte[] var2Lifetime273;
        byte[] var2Lifetime274;
        byte[] var2Lifetime275;
        byte[] var2Lifetime276;
        byte[] var2Lifetime277;
        byte[] var2Lifetime278;
        byte[] var2Lifetime279;
        byte[] var2Lifetime280;
        byte[] var2Lifetime281;
        byte[] var2Lifetime282;
        byte[] var2Lifetime283;
        byte[] var2Lifetime284;
        var3 = CrazyCrystals.field_B;
        try {
          QueuedKeyboardEvents.field_b = param1;
          var2 = LevelProgressUpdate.loadRootArchiveFile("gamename", 1);
          if (null != var2) {
            LabeledWidgetContainer.field_G = EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2);
          }
          var2Lifetime1 = LevelProgressUpdate.loadRootArchiveFile("crystalplacement", 1);
          if (var2Lifetime1 != null) {
            DelayedGamePhase.field_h = EncodedNameLoginCredentials.decodeCp1252Text((byte) -72, var2Lifetime1);
          }
          var2Lifetime2 = LevelProgressUpdate.loadRootArchiveFile("keycode_map", 1);
          if (var2Lifetime2 != null) {
            KeyboardInputHandler.field_c = var2Lifetime2[0] & 255;
          }
          var2Lifetime3 = LevelProgressUpdate.loadRootArchiveFile("keycode_p1left", 1);
          if (var2Lifetime3 != null) {
            MouseWheelInput.field_g = 255 & var2Lifetime3[0];
          }
          var2Lifetime4 = LevelProgressUpdate.loadRootArchiveFile("keycode_p1right", 1);
          if (var2Lifetime4 != null) {
            SecondaryIntrusiveHashTable.field_b = 255 & var2Lifetime4[0];
          }
          var2Lifetime5 = LevelProgressUpdate.loadRootArchiveFile("keycode_p1up", 1);
          if (null != var2Lifetime5) {
            FloorTile.field_j = 255 & var2Lifetime5[0];
          }
          var2Lifetime6 = LevelProgressUpdate.loadRootArchiveFile("keycode_p1down", 1);
          if (var2Lifetime6 != null) {
            StartupRasterAndLoginSupport.field_b = 255 & var2Lifetime6[0];
          }
          var2Lifetime7 = LevelProgressUpdate.loadRootArchiveFile("keycode_p2left", 1);
          if (null != var2Lifetime7) {
            AccountDialogActions.field_d = var2Lifetime7[0] & 255;
          }
          var2Lifetime8 = LevelProgressUpdate.loadRootArchiveFile("keycode_p2right", 1);
          if (var2Lifetime8 != null) {
            RadialSelectorWidget.field_E = 255 & var2Lifetime8[0];
          }
          var2Lifetime9 = LevelProgressUpdate.loadRootArchiveFile("keycode_p2up", 1);
          if (var2Lifetime9 != null) {
            MatchingFieldValidator.field_i = var2Lifetime9[0] & 255;
          }
          var2Lifetime10 = LevelProgressUpdate.loadRootArchiveFile("keycode_p2down", 1);
          if (null != var2Lifetime10) {
            SparkBurstTileOverlay.field_t = var2Lifetime10[0] & 255;
          }
          var2Lifetime11 = LevelProgressUpdate.loadRootArchiveFile("esc", 1);
          if (var2Lifetime11 != null) {
            SparkBurstTileOverlay.field_u = EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2Lifetime11);
          }
          var2Lifetime12 = LevelProgressUpdate.loadRootArchiveFile("enter", 1);
          if (null != var2Lifetime12) {
            BombRevealStep.field_l = EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2Lifetime12);
          }
          var2Lifetime13 = LevelProgressUpdate.loadRootArchiveFile("backspace", 1);
          if (null != var2Lifetime13) {
            BoundedRandomAccessFile.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -74, var2Lifetime13);
          }
          var2Lifetime14 = LevelProgressUpdate.loadRootArchiveFile("tilevariations", 1);
          if (var2Lifetime14 != null) {
            PlayerResultState.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -69, var2Lifetime14);
          }
          var2Lifetime15 = LevelProgressUpdate.loadRootArchiveFile("tutorial_levelnames,0", 1);
          if (var2Lifetime15 != null) {
            ServiceAcknowledgment.field_g[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -127, var2Lifetime15);
          }
          var2Lifetime16 = LevelProgressUpdate.loadRootArchiveFile("tutorial_levelnames,1", 1);
          if (null != var2Lifetime16) {
            ServiceAcknowledgment.field_g[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2Lifetime16);
          }
          var2Lifetime17 = LevelProgressUpdate.loadRootArchiveFile("tutorial_levelnames,2", 1);
          if (var2Lifetime17 != null) {
            ServiceAcknowledgment.field_g[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -94, var2Lifetime17);
          }
          var2Lifetime18 = LevelProgressUpdate.loadRootArchiveFile("tutorial_levelnames,3", 1);
          if (var2Lifetime18 != null) {
            ServiceAcknowledgment.field_g[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -123, var2Lifetime18);
          }
          var2Lifetime19 = LevelProgressUpdate.loadRootArchiveFile("tutorial_levelnames,4", 1);
          if (null != var2Lifetime19) {
            ServiceAcknowledgment.field_g[4] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -87, var2Lifetime19);
          }
          var2Lifetime20 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,0", 1);
          if (var2Lifetime20 != null) {
            MirrorTile.field_r[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -126, var2Lifetime20);
          }
          var2Lifetime21 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,1", 1);
          if (null != var2Lifetime21) {
            MirrorTile.field_r[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2Lifetime21);
          }
          var2Lifetime22 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,2", 1);
          if (null != var2Lifetime22) {
            MirrorTile.field_r[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2Lifetime22);
          }
          var2Lifetime23 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,3", 1);
          if (null != var2Lifetime23) {
            MirrorTile.field_r[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -72, var2Lifetime23);
          }
          var2Lifetime24 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,4", 1);
          if (null != var2Lifetime24) {
            MirrorTile.field_r[4] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2Lifetime24);
          }
          var2Lifetime25 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,5", 1);
          if (var2Lifetime25 != null) {
            MirrorTile.field_r[5] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2Lifetime25);
          }
          var2Lifetime26 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,6", 1);
          if (null != var2Lifetime26) {
            MirrorTile.field_r[6] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2Lifetime26);
          }
          var2Lifetime27 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,7", 1);
          if (null != var2Lifetime27) {
            MirrorTile.field_r[7] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2Lifetime27);
          }
          var2Lifetime28 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,8", 1);
          if (null != var2Lifetime28) {
            MirrorTile.field_r[8] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -117, var2Lifetime28);
          }
          var2Lifetime29 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,9", 1);
          if (var2Lifetime29 != null) {
            MirrorTile.field_r[9] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -86, var2Lifetime29);
          }
          var2Lifetime30 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,10", 1);
          if (var2Lifetime30 != null) {
            MirrorTile.field_r[10] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -117, var2Lifetime30);
          }
          var2Lifetime31 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,11", 1);
          if (null != var2Lifetime31) {
            MirrorTile.field_r[11] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -96, var2Lifetime31);
          }
          var2Lifetime32 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,12", 1);
          if (var2Lifetime32 != null) {
            MirrorTile.field_r[12] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2Lifetime32);
          }
          var2Lifetime33 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,13", 1);
          if (var2Lifetime33 != null) {
            MirrorTile.field_r[13] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2Lifetime33);
          }
          var2Lifetime34 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,14", 1);
          if (null != var2Lifetime34) {
            MirrorTile.field_r[14] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -79, var2Lifetime34);
          }
          var2Lifetime35 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,15", 1);
          if (var2Lifetime35 != null) {
            MirrorTile.field_r[15] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -67, var2Lifetime35);
          }
          var2Lifetime36 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,16", 1);
          if (var2Lifetime36 != null) {
            MirrorTile.field_r[16] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2Lifetime36);
          }
          var2Lifetime37 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,17", 1);
          if (null != var2Lifetime37) {
            MirrorTile.field_r[17] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2Lifetime37);
          }
          var2Lifetime38 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,18", 1);
          if (var2Lifetime38 != null) {
            MirrorTile.field_r[18] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -97, var2Lifetime38);
          }
          var2Lifetime39 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,19", 1);
          if (null != var2Lifetime39) {
            MirrorTile.field_r[19] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2Lifetime39);
          }
          var2Lifetime40 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,20", 1);
          if (var2Lifetime40 != null) {
            MirrorTile.field_r[20] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -118, var2Lifetime40);
          }
          var2Lifetime41 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,21", 1);
          if (null != var2Lifetime41) {
            MirrorTile.field_r[21] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -118, var2Lifetime41);
          }
          var2Lifetime42 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,22", 1);
          if (var2Lifetime42 != null) {
            MirrorTile.field_r[22] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -102, var2Lifetime42);
          }
          var2Lifetime43 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,23", 1);
          if (var2Lifetime43 != null) {
            MirrorTile.field_r[23] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2Lifetime43);
          }
          var2Lifetime44 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,24", 1);
          if (var2Lifetime44 != null) {
            MirrorTile.field_r[24] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2Lifetime44);
          }
          var2Lifetime45 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,25", 1);
          if (null != var2Lifetime45) {
            MirrorTile.field_r[25] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -64, var2Lifetime45);
          }
          var2Lifetime46 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,26", 1);
          if (var2Lifetime46 != null) {
            MirrorTile.field_r[26] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -118, var2Lifetime46);
          }
          var2Lifetime47 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,27", 1);
          if (var2Lifetime47 != null) {
            MirrorTile.field_r[27] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -118, var2Lifetime47);
          }
          var2Lifetime48 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,28", 1);
          if (var2Lifetime48 != null) {
            MirrorTile.field_r[28] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -99, var2Lifetime48);
          }
          var2Lifetime49 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,29", 1);
          if (var2Lifetime49 != null) {
            MirrorTile.field_r[29] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2Lifetime49);
          }
          var2Lifetime50 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,30", 1);
          if (var2Lifetime50 != null) {
            MirrorTile.field_r[30] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -89, var2Lifetime50);
          }
          var2Lifetime51 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,31", 1);
          if (null != var2Lifetime51) {
            MirrorTile.field_r[31] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -120, var2Lifetime51);
          }
          var2Lifetime52 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,32", 1);
          if (var2Lifetime52 != null) {
            MirrorTile.field_r[32] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -81, var2Lifetime52);
          }
          var2Lifetime53 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,33", 1);
          if (var2Lifetime53 != null) {
            MirrorTile.field_r[33] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -124, var2Lifetime53);
          }
          var2Lifetime54 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,34", 1);
          if (null != var2Lifetime54) {
            MirrorTile.field_r[34] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2Lifetime54);
          }
          var2Lifetime55 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,35", 1);
          if (var2Lifetime55 != null) {
            MirrorTile.field_r[35] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2Lifetime55);
          }
          var2Lifetime56 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,36", 1);
          if (var2Lifetime56 != null) {
            MirrorTile.field_r[36] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -84, var2Lifetime56);
          }
          var2Lifetime57 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,37", 1);
          if (var2Lifetime57 != null) {
            MirrorTile.field_r[37] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -79, var2Lifetime57);
          }
          var2Lifetime58 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,38", 1);
          if (var2Lifetime58 != null) {
            MirrorTile.field_r[38] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -87, var2Lifetime58);
          }
          var2Lifetime59 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,39", 1);
          if (null != var2Lifetime59) {
            MirrorTile.field_r[39] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2Lifetime59);
          }
          var2Lifetime60 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,40", 1);
          if (null != var2Lifetime60) {
            MirrorTile.field_r[40] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2Lifetime60);
          }
          var2Lifetime61 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,41", 1);
          if (var2Lifetime61 != null) {
            MirrorTile.field_r[41] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -107, var2Lifetime61);
          }
          var2Lifetime62 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,42", 1);
          if (var2Lifetime62 != null) {
            MirrorTile.field_r[42] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -113, var2Lifetime62);
          }
          var2Lifetime63 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,43", 1);
          if (var2Lifetime63 != null) {
            MirrorTile.field_r[43] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2Lifetime63);
          }
          var2Lifetime64 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,44", 1);
          if (null != var2Lifetime64) {
            MirrorTile.field_r[44] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2Lifetime64);
          }
          var2Lifetime65 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,45", 1);
          if (null != var2Lifetime65) {
            MirrorTile.field_r[45] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -79, var2Lifetime65);
          }
          var2Lifetime66 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,46", 1);
          if (null != var2Lifetime66) {
            MirrorTile.field_r[46] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -124, var2Lifetime66);
          }
          var2Lifetime67 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,47", 1);
          if (null != var2Lifetime67) {
            MirrorTile.field_r[47] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -104, var2Lifetime67);
          }
          var2Lifetime68 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,48", 1);
          if (null != var2Lifetime68) {
            MirrorTile.field_r[48] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2Lifetime68);
          }
          var2Lifetime69 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,49", 1);
          if (null != var2Lifetime69) {
            MirrorTile.field_r[49] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2Lifetime69);
          }
          var2Lifetime70 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,50", 1);
          if (var2Lifetime70 != null) {
            MirrorTile.field_r[50] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2Lifetime70);
          }
          var2Lifetime71 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,51", 1);
          if (var2Lifetime71 != null) {
            MirrorTile.field_r[51] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -87, var2Lifetime71);
          }
          var2Lifetime72 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,52", 1);
          if (null != var2Lifetime72) {
            MirrorTile.field_r[52] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2Lifetime72);
          }
          var2Lifetime73 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,53", 1);
          if (null != var2Lifetime73) {
            MirrorTile.field_r[53] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -81, var2Lifetime73);
          }
          var2Lifetime74 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,54", 1);
          if (null != var2Lifetime74) {
            MirrorTile.field_r[54] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -111, var2Lifetime74);
          }
          var2Lifetime75 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,55", 1);
          if (var2Lifetime75 != null) {
            MirrorTile.field_r[55] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -78, var2Lifetime75);
          }
          var2Lifetime76 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,56", 1);
          if (null != var2Lifetime76) {
            MirrorTile.field_r[56] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2Lifetime76);
          }
          var2Lifetime77 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,57", 1);
          if (var2Lifetime77 != null) {
            MirrorTile.field_r[57] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2Lifetime77);
          }
          var2Lifetime78 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,58", 1);
          if (null != var2Lifetime78) {
            MirrorTile.field_r[58] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2Lifetime78);
          }
          var2Lifetime79 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,59", 1);
          if (null != var2Lifetime79) {
            MirrorTile.field_r[59] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2Lifetime79);
          }
          var2Lifetime80 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,60", 1);
          if (var2Lifetime80 != null) {
            MirrorTile.field_r[60] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -102, var2Lifetime80);
          }
          var2Lifetime81 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,61", 1);
          if (var2Lifetime81 != null) {
            MirrorTile.field_r[61] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -69, var2Lifetime81);
          }
          var2Lifetime82 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,62", 1);
          if (null != var2Lifetime82) {
            MirrorTile.field_r[62] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -80, var2Lifetime82);
          }
          var2Lifetime83 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,63", 1);
          if (null != var2Lifetime83) {
            MirrorTile.field_r[63] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2Lifetime83);
          }
          var2Lifetime84 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,64", 1);
          if (null != var2Lifetime84) {
            MirrorTile.field_r[64] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -127, var2Lifetime84);
          }
          var2Lifetime85 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,65", 1);
          if (null != var2Lifetime85) {
            MirrorTile.field_r[65] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -84, var2Lifetime85);
          }
          var2Lifetime86 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,66", 1);
          if (null != var2Lifetime86) {
            MirrorTile.field_r[66] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2Lifetime86);
          }
          var2Lifetime87 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,67", 1);
          if (param0 < 83) {
            SocketConnector.loadLocalizedGameText(-68, (ResourceArchive) null);
          }
          if (var2Lifetime87 != null) {
            MirrorTile.field_r[67] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -114, var2Lifetime87);
          }
          var2Lifetime88 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,68", 1);
          if (null != var2Lifetime88) {
            MirrorTile.field_r[68] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2Lifetime88);
          }
          var2Lifetime89 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_levelnames,69", 1);
          if (null != var2Lifetime89) {
            MirrorTile.field_r[69] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -73, var2Lifetime89);
          }
          var2Lifetime90 = LevelProgressUpdate.loadRootArchiveFile("puzzle2p_levelnames,0", 1);
          if (var2Lifetime90 != null) {
            GameCanvas.field_e[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -124, var2Lifetime90);
          }
          var2Lifetime91 = LevelProgressUpdate.loadRootArchiveFile("puzzle2p_levelnames,1", 1);
          if (null != var2Lifetime91) {
            GameCanvas.field_e[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -79, var2Lifetime91);
          }
          var2Lifetime92 = LevelProgressUpdate.loadRootArchiveFile("puzzle2p_levelnames,2", 1);
          if (null != var2Lifetime92) {
            GameCanvas.field_e[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -121, var2Lifetime92);
          }
          var2Lifetime93 = LevelProgressUpdate.loadRootArchiveFile("puzzle2p_levelnames,3", 1);
          if (null != var2Lifetime93) {
            GameCanvas.field_e[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -86, var2Lifetime93);
          }
          var2Lifetime94 = LevelProgressUpdate.loadRootArchiveFile("puzzle2p_levelnames,4", 1);
          if (null != var2Lifetime94) {
            GameCanvas.field_e[4] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2Lifetime94);
          }
          var2Lifetime95 = LevelProgressUpdate.loadRootArchiveFile("puzzle2p_levelnames,5", 1);
          if (var2Lifetime95 != null) {
            GameCanvas.field_e[5] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2Lifetime95);
          }
          var2Lifetime96 = LevelProgressUpdate.loadRootArchiveFile("puzzle2p_levelnames,6", 1);
          if (var2Lifetime96 != null) {
            GameCanvas.field_e[6] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2Lifetime96);
          }
          var2Lifetime97 = LevelProgressUpdate.loadRootArchiveFile("puzzle2p_levelnames,7", 1);
          if (null != var2Lifetime97) {
            GameCanvas.field_e[7] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -104, var2Lifetime97);
          }
          var2Lifetime98 = LevelProgressUpdate.loadRootArchiveFile("puzzle2p_levelnames,8", 1);
          if (var2Lifetime98 != null) {
            GameCanvas.field_e[8] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2Lifetime98);
          }
          var2Lifetime99 = LevelProgressUpdate.loadRootArchiveFile("puzzle2p_levelnames,9", 1);
          if (var2Lifetime99 != null) {
            GameCanvas.field_e[9] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -64, var2Lifetime99);
          }
          var2Lifetime100 = LevelProgressUpdate.loadRootArchiveFile("puzzle2p_levelnames,10", 1);
          if (null != var2Lifetime100) {
            GameCanvas.field_e[10] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2Lifetime100);
          }
          var2Lifetime101 = LevelProgressUpdate.loadRootArchiveFile("puzzle2p_levelnames,11", 1);
          if (var2Lifetime101 != null) {
            GameCanvas.field_e[11] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2Lifetime101);
          }
          var2Lifetime102 = LevelProgressUpdate.loadRootArchiveFile("puzzle3p_levelnames,0", 1);
          if (var2Lifetime102 != null) {
            ArchiveIndex.field_c[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2Lifetime102);
          }
          var2Lifetime103 = LevelProgressUpdate.loadRootArchiveFile("puzzle3p_levelnames,1", 1);
          if (var2Lifetime103 != null) {
            ArchiveIndex.field_c[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2Lifetime103);
          }
          var2Lifetime104 = LevelProgressUpdate.loadRootArchiveFile("puzzle3p_levelnames,2", 1);
          if (null != var2Lifetime104) {
            ArchiveIndex.field_c[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -117, var2Lifetime104);
          }
          var2Lifetime105 = LevelProgressUpdate.loadRootArchiveFile("puzzle3p_levelnames,3", 1);
          if (var2Lifetime105 != null) {
            ArchiveIndex.field_c[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -94, var2Lifetime105);
          }
          var2Lifetime106 = LevelProgressUpdate.loadRootArchiveFile("puzzle3p_levelnames,4", 1);
          if (null != var2Lifetime106) {
            ArchiveIndex.field_c[4] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2Lifetime106);
          }
          var2Lifetime107 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,0", 1);
          if (null != var2Lifetime107) {
            FloatingScoreLabel.field_k[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2Lifetime107);
          }
          var2Lifetime108 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,1", 1);
          if (var2Lifetime108 != null) {
            FloatingScoreLabel.field_k[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -124, var2Lifetime108);
          }
          var2Lifetime109 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,2", 1);
          if (var2Lifetime109 != null) {
            FloatingScoreLabel.field_k[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -96, var2Lifetime109);
          }
          var2Lifetime110 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,3", 1);
          if (var2Lifetime110 != null) {
            FloatingScoreLabel.field_k[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -125, var2Lifetime110);
          }
          var2Lifetime111 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,4", 1);
          if (null != var2Lifetime111) {
            FloatingScoreLabel.field_k[4] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -110, var2Lifetime111);
          }
          var2Lifetime112 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,5", 1);
          if (var2Lifetime112 != null) {
            FloatingScoreLabel.field_k[5] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -83, var2Lifetime112);
          }
          var2Lifetime113 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,6", 1);
          if (null != var2Lifetime113) {
            FloatingScoreLabel.field_k[6] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -88, var2Lifetime113);
          }
          var2Lifetime114 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,7", 1);
          if (var2Lifetime114 != null) {
            FloatingScoreLabel.field_k[7] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -127, var2Lifetime114);
          }
          var2Lifetime115 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,8", 1);
          if (var2Lifetime115 != null) {
            FloatingScoreLabel.field_k[8] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -123, var2Lifetime115);
          }
          var2Lifetime116 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,9", 1);
          if (var2Lifetime116 != null) {
            FloatingScoreLabel.field_k[9] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -91, var2Lifetime116);
          }
          var2Lifetime117 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,10", 1);
          if (null != var2Lifetime117) {
            FloatingScoreLabel.field_k[10] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -94, var2Lifetime117);
          }
          var2Lifetime118 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,11", 1);
          if (null != var2Lifetime118) {
            FloatingScoreLabel.field_k[11] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -81, var2Lifetime118);
          }
          var2Lifetime119 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,12", 1);
          if (var2Lifetime119 != null) {
            FloatingScoreLabel.field_k[12] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -73, var2Lifetime119);
          }
          var2Lifetime120 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,13", 1);
          if (null != var2Lifetime120) {
            FloatingScoreLabel.field_k[13] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -67, var2Lifetime120);
          }
          var2Lifetime121 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,14", 1);
          if (var2Lifetime121 != null) {
            FloatingScoreLabel.field_k[14] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -117, var2Lifetime121);
          }
          var2Lifetime122 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,15", 1);
          if (null != var2Lifetime122) {
            FloatingScoreLabel.field_k[15] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -86, var2Lifetime122);
          }
          var2Lifetime123 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,16", 1);
          if (null != var2Lifetime123) {
            FloatingScoreLabel.field_k[16] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2Lifetime123);
          }
          var2Lifetime124 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,17", 1);
          if (null != var2Lifetime124) {
            FloatingScoreLabel.field_k[17] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -101, var2Lifetime124);
          }
          var2Lifetime125 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,18", 1);
          if (var2Lifetime125 != null) {
            FloatingScoreLabel.field_k[18] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2Lifetime125);
          }
          var2Lifetime126 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,19", 1);
          if (null != var2Lifetime126) {
            FloatingScoreLabel.field_k[19] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -115, var2Lifetime126);
          }
          var2Lifetime127 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,20", 1);
          if (null != var2Lifetime127) {
            FloatingScoreLabel.field_k[20] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -108, var2Lifetime127);
          }
          var2Lifetime128 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,21", 1);
          if (var2Lifetime128 != null) {
            FloatingScoreLabel.field_k[21] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -114, var2Lifetime128);
          }
          var2Lifetime129 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,22", 1);
          if (null != var2Lifetime129) {
            FloatingScoreLabel.field_k[22] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2Lifetime129);
          }
          var2Lifetime130 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,23", 1);
          if (var2Lifetime130 != null) {
            FloatingScoreLabel.field_k[23] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2Lifetime130);
          }
          var2Lifetime131 = LevelProgressUpdate.loadRootArchiveFile("arcade1p_levelnames,24", 1);
          if (var2Lifetime131 != null) {
            FloatingScoreLabel.field_k[24] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -88, var2Lifetime131);
          }
          var2Lifetime132 = LevelProgressUpdate.loadRootArchiveFile("memberslevels_cannotplayreason", 1);
          if (var2Lifetime132 != null) {
            MirrorTile.field_t = EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2Lifetime132);
          }
          var2Lifetime133 = LevelProgressUpdate.loadRootArchiveFile("unreachedlevels_cannotplayreason_shorter", 1);
          if (var2Lifetime133 != null) {
            LoginMethodToken.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2Lifetime133);
          }
          var2Lifetime134 = LevelProgressUpdate.loadRootArchiveFile("tasterlevel_suffix", 1);
          if (var2Lifetime134 != null) {
            RasterStateSnapshot.field_n = EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2Lifetime134);
          }
          var2Lifetime135 = LevelProgressUpdate.loadRootArchiveFile("tasterlevel_topmessage", 1);
          if (null != var2Lifetime135) {
            ValidationStatusWidget.field_J = EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2Lifetime135);
          }
          var2Lifetime136 = LevelProgressUpdate.loadRootArchiveFile("tasterlevel_botmessage", 1);
          if (null != var2Lifetime136) {
            Bomb.field_E = EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2Lifetime136);
          }
          var2Lifetime137 = LevelProgressUpdate.loadRootArchiveFile("loadloop_playingwizardrun", 1);
          if (var2Lifetime137 != null) {
            GuestPlayConfirmationForm.field_D = EncodedNameLoginCredentials.decodeCp1252Text((byte) -123, var2Lifetime137);
          }
          var2Lifetime138 = LevelProgressUpdate.loadRootArchiveFile("oneplayerpuzzles", 1);
          if (null != var2Lifetime138) {
            AccountFormValue.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2Lifetime138);
          }
          var2Lifetime139 = LevelProgressUpdate.loadRootArchiveFile("twoplayerpuzzles", 1);
          if (null != var2Lifetime139) {
            DebouncedFieldValidator.field_e = EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2Lifetime139);
          }
          var2Lifetime140 = LevelProgressUpdate.loadRootArchiveFile("threeplayerpuzzles", 1);
          if (null != var2Lifetime140) {
            ResultScenePhase.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2Lifetime140);
          }
          var2Lifetime141 = LevelProgressUpdate.loadRootArchiveFile("arcadelevels", 1);
          if (null != var2Lifetime141) {
            WeightedLruCache.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2Lifetime141);
          }
          var2Lifetime142 = LevelProgressUpdate.loadRootArchiveFile("puzzlehighscores", 1);
          if (null != var2Lifetime142) {
            MusicPatchEnvelope.field_h = EncodedNameLoginCredentials.decodeCp1252Text((byte) -88, var2Lifetime142);
          }
          var2Lifetime143 = LevelProgressUpdate.loadRootArchiveFile("arcadehighscores", 1);
          if (var2Lifetime143 != null) {
            PlayerTileEntity.field_G = EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2Lifetime143);
          }
          var2Lifetime144 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_subsections,0", 1);
          if (var2Lifetime144 != null) {
            CipherPacketBuffer.field_t[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -91, var2Lifetime144);
          }
          var2Lifetime145 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_subsections,1", 1);
          if (null != var2Lifetime145) {
            CipherPacketBuffer.field_t[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2Lifetime145);
          }
          var2Lifetime146 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_subsections,2", 1);
          if (var2Lifetime146 != null) {
            CipherPacketBuffer.field_t[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -123, var2Lifetime146);
          }
          var2Lifetime147 = LevelProgressUpdate.loadRootArchiveFile("puzzle1p_subsections,3", 1);
          if (null != var2Lifetime147) {
            CipherPacketBuffer.field_t[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2Lifetime147);
          }
          var2Lifetime148 = LevelProgressUpdate.loadRootArchiveFile("levelscomplete_proceeding", 1);
          if (null != var2Lifetime148) {
            PlayerTileAnimation.field_e = EncodedNameLoginCredentials.decodeCp1252Text((byte) -92, var2Lifetime148);
          }
          var2Lifetime149 = LevelProgressUpdate.loadRootArchiveFile("levelscomplete_proceeding_bonus", 1);
          if (null != var2Lifetime149) {
            CheckboxWidget.field_G = EncodedNameLoginCredentials.decodeCp1252Text((byte) -72, var2Lifetime149);
          }
          var2Lifetime150 = LevelProgressUpdate.loadRootArchiveFile("bonuslevelscomplete", 1);
          if (var2Lifetime150 != null) {
            PasswordValidator.field_n = EncodedNameLoginCredentials.decodeCp1252Text((byte) -87, var2Lifetime150);
          }
          var2Lifetime151 = LevelProgressUpdate.loadRootArchiveFile("achievementnames,0", 1);
          if (null != var2Lifetime151) {
            MouseWheelInput.field_e[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2Lifetime151);
          }
          var2Lifetime152 = LevelProgressUpdate.loadRootArchiveFile("achievementnames,1", 1);
          if (var2Lifetime152 != null) {
            MouseWheelInput.field_e[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -122, var2Lifetime152);
          }
          var2Lifetime153 = LevelProgressUpdate.loadRootArchiveFile("achievementnames,2", 1);
          if (var2Lifetime153 != null) {
            MouseWheelInput.field_e[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -89, var2Lifetime153);
          }
          var2Lifetime154 = LevelProgressUpdate.loadRootArchiveFile("achievementnames,3", 1);
          if (var2Lifetime154 != null) {
            MouseWheelInput.field_e[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -73, var2Lifetime154);
          }
          var2Lifetime155 = LevelProgressUpdate.loadRootArchiveFile("achievementnames,4", 1);
          if (var2Lifetime155 != null) {
            MouseWheelInput.field_e[4] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2Lifetime155);
          }
          var2Lifetime156 = LevelProgressUpdate.loadRootArchiveFile("achievementnames,5", 1);
          if (null != var2Lifetime156) {
            MouseWheelInput.field_e[5] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2Lifetime156);
          }
          var2Lifetime157 = LevelProgressUpdate.loadRootArchiveFile("achievementnames,6", 1);
          if (var2Lifetime157 != null) {
            MouseWheelInput.field_e[6] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -89, var2Lifetime157);
          }
          var2Lifetime158 = LevelProgressUpdate.loadRootArchiveFile("achievementnames,7", 1);
          if (var2Lifetime158 != null) {
            MouseWheelInput.field_e[7] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -124, var2Lifetime158);
          }
          var2Lifetime159 = LevelProgressUpdate.loadRootArchiveFile("achievementnames,8", 1);
          if (null != var2Lifetime159) {
            MouseWheelInput.field_e[8] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -99, var2Lifetime159);
          }
          var2Lifetime160 = LevelProgressUpdate.loadRootArchiveFile("achievementnames,9", 1);
          if (null != var2Lifetime160) {
            MouseWheelInput.field_e[9] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2Lifetime160);
          }
          var2Lifetime161 = LevelProgressUpdate.loadRootArchiveFile("achievementnames,10", 1);
          if (var2Lifetime161 != null) {
            MouseWheelInput.field_e[10] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -121, var2Lifetime161);
          }
          var2Lifetime162 = LevelProgressUpdate.loadRootArchiveFile("achievementnames,11", 1);
          if (var2Lifetime162 != null) {
            MouseWheelInput.field_e[11] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2Lifetime162);
          }
          var2Lifetime163 = LevelProgressUpdate.loadRootArchiveFile("achievementnames,12", 1);
          if (null != var2Lifetime163) {
            MouseWheelInput.field_e[12] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2Lifetime163);
          }
          var2Lifetime164 = LevelProgressUpdate.loadRootArchiveFile("achievementnames,13", 1);
          if (var2Lifetime164 != null) {
            MouseWheelInput.field_e[13] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -125, var2Lifetime164);
          }
          var2Lifetime165 = LevelProgressUpdate.loadRootArchiveFile("achievementnames,14", 1);
          if (null != var2Lifetime165) {
            MouseWheelInput.field_e[14] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2Lifetime165);
          }
          var2Lifetime166 = LevelProgressUpdate.loadRootArchiveFile("achievementnames,15", 1);
          if (null != var2Lifetime166) {
            MouseWheelInput.field_e[15] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2Lifetime166);
          }
          var2Lifetime167 = LevelProgressUpdate.loadRootArchiveFile("achievementnames,16", 1);
          if (var2Lifetime167 != null) {
            MouseWheelInput.field_e[16] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -64, var2Lifetime167);
          }
          var2Lifetime168 = LevelProgressUpdate.loadRootArchiveFile("achievementdescriptions,0", 1);
          if (null != var2Lifetime168) {
            LevelMenuRow.field_o[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -94, var2Lifetime168);
          }
          var2Lifetime169 = LevelProgressUpdate.loadRootArchiveFile("achievementdescriptions,1", 1);
          if (var2Lifetime169 != null) {
            LevelMenuRow.field_o[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -111, var2Lifetime169);
          }
          var2Lifetime170 = LevelProgressUpdate.loadRootArchiveFile("achievementdescriptions,2", 1);
          if (null != var2Lifetime170) {
            LevelMenuRow.field_o[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -96, var2Lifetime170);
          }
          var2Lifetime171 = LevelProgressUpdate.loadRootArchiveFile("achievementdescriptions,3", 1);
          if (var2Lifetime171 != null) {
            LevelMenuRow.field_o[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2Lifetime171);
          }
          var2Lifetime172 = LevelProgressUpdate.loadRootArchiveFile("achievementdescriptions,4", 1);
          if (null != var2Lifetime172) {
            LevelMenuRow.field_o[4] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -102, var2Lifetime172);
          }
          var2Lifetime173 = LevelProgressUpdate.loadRootArchiveFile("achievementdescriptions,5", 1);
          if (var2Lifetime173 != null) {
            LevelMenuRow.field_o[5] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -99, var2Lifetime173);
          }
          var2Lifetime174 = LevelProgressUpdate.loadRootArchiveFile("achievementdescriptions,6", 1);
          if (var2Lifetime174 != null) {
            LevelMenuRow.field_o[6] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -110, var2Lifetime174);
          }
          var2Lifetime175 = LevelProgressUpdate.loadRootArchiveFile("achievementdescriptions,7", 1);
          if (var2Lifetime175 != null) {
            LevelMenuRow.field_o[7] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2Lifetime175);
          }
          var2Lifetime176 = LevelProgressUpdate.loadRootArchiveFile("achievementdescriptions,8", 1);
          if (var2Lifetime176 != null) {
            LevelMenuRow.field_o[8] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -110, var2Lifetime176);
          }
          var2Lifetime177 = LevelProgressUpdate.loadRootArchiveFile("achievementdescriptions,9", 1);
          if (null != var2Lifetime177) {
            LevelMenuRow.field_o[9] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2Lifetime177);
          }
          var2Lifetime178 = LevelProgressUpdate.loadRootArchiveFile("achievementdescriptions,10", 1);
          if (null != var2Lifetime178) {
            LevelMenuRow.field_o[10] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -101, var2Lifetime178);
          }
          var2Lifetime179 = LevelProgressUpdate.loadRootArchiveFile("achievementdescriptions,11", 1);
          if (var2Lifetime179 != null) {
            LevelMenuRow.field_o[11] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2Lifetime179);
          }
          var2Lifetime180 = LevelProgressUpdate.loadRootArchiveFile("achievementdescriptions,12", 1);
          if (var2Lifetime180 != null) {
            LevelMenuRow.field_o[12] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -117, var2Lifetime180);
          }
          var2Lifetime181 = LevelProgressUpdate.loadRootArchiveFile("achievementdescriptions,13", 1);
          if (var2Lifetime181 != null) {
            LevelMenuRow.field_o[13] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2Lifetime181);
          }
          var2Lifetime182 = LevelProgressUpdate.loadRootArchiveFile("achievementdescriptions,14", 1);
          if (var2Lifetime182 != null) {
            LevelMenuRow.field_o[14] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2Lifetime182);
          }
          var2Lifetime183 = LevelProgressUpdate.loadRootArchiveFile("achievementdescriptions,15", 1);
          if (null != var2Lifetime183) {
            LevelMenuRow.field_o[15] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2Lifetime183);
          }
          var2Lifetime184 = LevelProgressUpdate.loadRootArchiveFile("achievementdescriptions,16", 1);
          if (var2Lifetime184 != null) {
            LevelMenuRow.field_o[16] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -64, var2Lifetime184);
          }
          var2Lifetime185 = LevelProgressUpdate.loadRootArchiveFile("clickonatile", 1);
          if (null != var2Lifetime185) {
            EncodedNameLoginCredentials.field_i = EncodedNameLoginCredentials.decodeCp1252Text((byte) -72, var2Lifetime185);
          }
          var2Lifetime186 = LevelProgressUpdate.loadRootArchiveFile("pressmformap", 1);
          if (var2Lifetime186 != null) {
            PuzzleTile.field_e = EncodedNameLoginCredentials.decodeCp1252Text((byte) -121, var2Lifetime186);
          }
          var2Lifetime187 = LevelProgressUpdate.loadRootArchiveFile("bomb_name", 1);
          if (null != var2Lifetime187) {
            ConfirmedEmailAvailabilityValidator.field_i = EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2Lifetime187);
          }
          var2Lifetime188 = LevelProgressUpdate.loadRootArchiveFile("bomb_information", 1);
          if (var2Lifetime188 != null) {
            SharedExplosionResources.field_l = EncodedNameLoginCredentials.decodeCp1252Text((byte) -94, var2Lifetime188);
          }
          var2Lifetime189 = LevelProgressUpdate.loadRootArchiveFile("crystal_name", 1);
          if (var2Lifetime189 != null) {
            Bomb.field_y = EncodedNameLoginCredentials.decodeCp1252Text((byte) -74, var2Lifetime189);
          }
          var2Lifetime190 = LevelProgressUpdate.loadRootArchiveFile("crystal_information", 1);
          if (var2Lifetime190 != null) {
            EncodedNameLoginCredentials.field_k = EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2Lifetime190);
          }
          var2Lifetime191 = LevelProgressUpdate.loadRootArchiveFile("earth_name", 1);
          if (null != var2Lifetime191) {
            MarkedValueWidget.field_H = EncodedNameLoginCredentials.decodeCp1252Text((byte) -91, var2Lifetime191);
          }
          var2Lifetime192 = LevelProgressUpdate.loadRootArchiveFile("earth_information", 1);
          if (null != var2Lifetime192) {
            IndexedSpriteState.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -115, var2Lifetime192);
          }
          var2Lifetime193 = LevelProgressUpdate.loadRootArchiveFile("hole_name", 1);
          if (null != var2Lifetime193) {
            LoginCredentials.field_h = EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2Lifetime193);
          }
          var2Lifetime194 = LevelProgressUpdate.loadRootArchiveFile("hole_information_unfilled", 1);
          if (null != var2Lifetime194) {
            LevelLostEntrancePhase.field_e = EncodedNameLoginCredentials.decodeCp1252Text((byte) -80, var2Lifetime194);
          }
          var2Lifetime195 = LevelProgressUpdate.loadRootArchiveFile("hole_information_filled", 1);
          if (null != var2Lifetime195) {
            GameAppletShell.field_j = EncodedNameLoginCredentials.decodeCp1252Text((byte) -97, var2Lifetime195);
          }
          var2Lifetime196 = LevelProgressUpdate.loadRootArchiveFile("key_name", 1);
          if (null != var2Lifetime196) {
            NameAvailabilityCheck.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -127, var2Lifetime196);
          }
          var2Lifetime197 = LevelProgressUpdate.loadRootArchiveFile("key_information", 1);
          if (var2Lifetime197 != null) {
            StrongCacheEntry.field_p = EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2Lifetime197);
          }
          var2Lifetime198 = LevelProgressUpdate.loadRootArchiveFile("laserhub_name", 1);
          if (var2Lifetime198 != null) {
            NetworkGameClient.field_m = EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2Lifetime198);
          }
          var2Lifetime199 = LevelProgressUpdate.loadRootArchiveFile("laserhub_information", 1);
          if (var2Lifetime199 != null) {
            ConfirmedEmailAvailabilityValidator.field_m = EncodedNameLoginCredentials.decodeCp1252Text((byte) -87, var2Lifetime199);
          }
          var2Lifetime200 = LevelProgressUpdate.loadRootArchiveFile("laserbeam_name", 1);
          if (null != var2Lifetime200) {
            WhirlpoolHasher.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -121, var2Lifetime200);
          }
          var2Lifetime201 = LevelProgressUpdate.loadRootArchiveFile("laserbeam_information", 1);
          if (null != var2Lifetime201) {
            AccountFlowAndDeathAnimationSupport.field_e = EncodedNameLoginCredentials.decodeCp1252Text((byte) -83, var2Lifetime201);
          }
          var2Lifetime202 = LevelProgressUpdate.loadRootArchiveFile("log_name", 1);
          if (null != var2Lifetime202) {
            MarkedValueWidget.field_F = EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2Lifetime202);
          }
          var2Lifetime203 = LevelProgressUpdate.loadRootArchiveFile("log_information", 1);
          if (var2Lifetime203 != null) {
            TextMenuLabel.field_m = EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2Lifetime203);
          }
          var2Lifetime204 = LevelProgressUpdate.loadRootArchiveFile("mirror_name", 1);
          if (var2Lifetime204 != null) {
            ClientTextEncoding.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -67, var2Lifetime204);
          }
          var2Lifetime205 = LevelProgressUpdate.loadRootArchiveFile("mirror_information", 1);
          if (null != var2Lifetime205) {
            DisplayNameSelectionPanel.field_z = EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2Lifetime205);
          }
          var2Lifetime206 = LevelProgressUpdate.loadRootArchiveFile("bouncyball_name", 1);
          if (var2Lifetime206 != null) {
            MembershipBenefitsMenu.field_e = EncodedNameLoginCredentials.decodeCp1252Text((byte) -127, var2Lifetime206);
          }
          var2Lifetime207 = LevelProgressUpdate.loadRootArchiveFile("bouncyball_information", 1);
          if (var2Lifetime207 != null) {
            CheckboxRenderer.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -76, var2Lifetime207);
          }
          var2Lifetime208 = LevelProgressUpdate.loadRootArchiveFile("player_name_single", 1);
          if (null != var2Lifetime208) {
            ThreadSleepSupport.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -108, var2Lifetime208);
          }
          var2Lifetime209 = LevelProgressUpdate.loadRootArchiveFile("player_name_multi,0", 1);
          if (var2Lifetime209 != null) {
            PlayerResultState.field_c[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -120, var2Lifetime209);
          }
          var2Lifetime210 = LevelProgressUpdate.loadRootArchiveFile("player_name_multi,1", 1);
          if (var2Lifetime210 != null) {
            PlayerResultState.field_c[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2Lifetime210);
          }
          var2Lifetime211 = LevelProgressUpdate.loadRootArchiveFile("player_name_multi,2", 1);
          if (null != var2Lifetime211) {
            PlayerResultState.field_c[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2Lifetime211);
          }
          var2Lifetime212 = LevelProgressUpdate.loadRootArchiveFile("player_whomessage_single", 1);
          if (var2Lifetime212 != null) {
            PauseMenu.field_h = EncodedNameLoginCredentials.decodeCp1252Text((byte) -79, var2Lifetime212);
          }
          var2Lifetime213 = LevelProgressUpdate.loadRootArchiveFile("player_whomessage_multi", 1);
          if (null != var2Lifetime213) {
            SpiderClearingBonus.field_j = EncodedNameLoginCredentials.decodeCp1252Text((byte) -79, var2Lifetime213);
          }
          var2Lifetime214 = LevelProgressUpdate.loadRootArchiveFile("player_whomessage_helper", 1);
          if (null != var2Lifetime214) {
            MusicPatchNode.field_s = EncodedNameLoginCredentials.decodeCp1252Text((byte) -91, var2Lifetime214);
          }
          var2Lifetime215 = LevelProgressUpdate.loadRootArchiveFile("player_movemessage_normal", 1);
          if (var2Lifetime215 != null) {
            BufferedRandomAccessFile.field_h = EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2Lifetime215);
          }
          var2Lifetime216 = LevelProgressUpdate.loadRootArchiveFile("player_movemessage_tutorial", 1);
          if (null != var2Lifetime216) {
            ModalDialogHost.field_E = EncodedNameLoginCredentials.decodeCp1252Text((byte) -96, var2Lifetime216);
          }
          var2Lifetime217 = LevelProgressUpdate.loadRootArchiveFile("player_movemessage_helper", 1);
          if (var2Lifetime217 != null) {
            ResizableModalDialog.field_F = EncodedNameLoginCredentials.decodeCp1252Text((byte) -84, var2Lifetime217);
          }
          var2Lifetime218 = LevelProgressUpdate.loadRootArchiveFile("rock_name", 1);
          if (null != var2Lifetime218) {
            NodeHashTableIterator.field_e = EncodedNameLoginCredentials.decodeCp1252Text((byte) -104, var2Lifetime218);
          }
          var2Lifetime219 = LevelProgressUpdate.loadRootArchiveFile("rock_information", 1);
          if (null != var2Lifetime219) {
            FirstCrystalTallyStep.field_g = EncodedNameLoginCredentials.decodeCp1252Text((byte) -120, var2Lifetime219);
          }
          var2Lifetime220 = LevelProgressUpdate.loadRootArchiveFile("safe_name", 1);
          if (null != var2Lifetime220) {
            ScoreModifierCountStep.field_g = EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2Lifetime220);
          }
          var2Lifetime221 = LevelProgressUpdate.loadRootArchiveFile("safe_information", 1);
          if (null != var2Lifetime221) {
            MembershipBenefitsMenu.field_j = EncodedNameLoginCredentials.decodeCp1252Text((byte) -107, var2Lifetime221);
          }
          var2Lifetime222 = LevelProgressUpdate.loadRootArchiveFile("spider_name", 1);
          if (null != var2Lifetime222) {
            SurvivalBonus.field_n = EncodedNameLoginCredentials.decodeCp1252Text((byte) -110, var2Lifetime222);
          }
          var2Lifetime223 = LevelProgressUpdate.loadRootArchiveFile("spider_information", 1);
          if (var2Lifetime223 != null) {
            GrowableIntArray.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -114, var2Lifetime223);
          }
          var2Lifetime224 = LevelProgressUpdate.loadRootArchiveFile("spiderweb_name", 1);
          if (null != var2Lifetime224) {
            OffsetSparkBurstOverlay.field_m = EncodedNameLoginCredentials.decodeCp1252Text((byte) -127, var2Lifetime224);
          }
          var2Lifetime225 = LevelProgressUpdate.loadRootArchiveFile("spiderweb_information", 1);
          if (null != var2Lifetime225) {
            GuestPlayConfirmationForm.field_C = EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2Lifetime225);
          }
          var2Lifetime226 = LevelProgressUpdate.loadRootArchiveFile("stickyball_name", 1);
          if (null != var2Lifetime226) {
            ScrollArrowButton.field_h = EncodedNameLoginCredentials.decodeCp1252Text((byte) -74, var2Lifetime226);
          }
          var2Lifetime227 = LevelProgressUpdate.loadRootArchiveFile("stickyball_information", 1);
          if (var2Lifetime227 != null) {
            MidiPcmStream.field_N = EncodedNameLoginCredentials.decodeCp1252Text((byte) -91, var2Lifetime227);
          }
          var2Lifetime228 = LevelProgressUpdate.loadRootArchiveFile("teleport_name", 1);
          if (var2Lifetime228 != null) {
            PuzzleTile.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2Lifetime228);
          }
          var2Lifetime229 = LevelProgressUpdate.loadRootArchiveFile("teleport_information", 1);
          if (null != var2Lifetime229) {
            MenuSelectionInput.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2Lifetime229);
          }
          var2Lifetime230 = LevelProgressUpdate.loadRootArchiveFile("gametileinfo_showall", 1);
          if (null != var2Lifetime230) {
            AlternateUsernameLoginCredentials.field_o = EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2Lifetime230);
          }
          var2Lifetime231 = LevelProgressUpdate.loadRootArchiveFile("gametileinfo_done", 1);
          if (null != var2Lifetime231) {
            TextFieldValidator.field_g = EncodedNameLoginCredentials.decodeCp1252Text((byte) -89, var2Lifetime231);
          }
          var2Lifetime232 = LevelProgressUpdate.loadRootArchiveFile("bonus_stillalive", 1);
          if (var2Lifetime232 != null) {
            PlayerTileAnimation.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -104, var2Lifetime232);
          }
          var2Lifetime233 = LevelProgressUpdate.loadRootArchiveFile("bonus_mostcrystals", 1);
          if (var2Lifetime233 != null) {
            AccountErrorAndReportState.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2Lifetime233);
          }
          var2Lifetime234 = LevelProgressUpdate.loadRootArchiveFile("bonus_lastcrystal", 1);
          if (null != var2Lifetime234) {
            MainMenu.field_p = EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2Lifetime234);
          }
          var2Lifetime235 = LevelProgressUpdate.loadRootArchiveFile("bonus_allbombs", 1);
          if (null != var2Lifetime235) {
            DequeWidgetContainer.field_y = EncodedNameLoginCredentials.decodeCp1252Text((byte) -99, var2Lifetime235);
          }
          var2Lifetime236 = LevelProgressUpdate.loadRootArchiveFile("bonus_lastbomb", 1);
          if (var2Lifetime236 != null) {
            HuffmanDecoder.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2Lifetime236);
          }
          var2Lifetime237 = LevelProgressUpdate.loadRootArchiveFile("bonus_allballs", 1);
          if (null != var2Lifetime237) {
            DequeWidgetContainer.field_u = EncodedNameLoginCredentials.decodeCp1252Text((byte) -92, var2Lifetime237);
          }
          var2Lifetime238 = LevelProgressUpdate.loadRootArchiveFile("bonus_lastball", 1);
          if (var2Lifetime238 != null) {
            SessionMenuAndScoreState.field_h = EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2Lifetime238);
          }
          var2Lifetime239 = LevelProgressUpdate.loadRootArchiveFile("bonus_allspiders", 1);
          if (var2Lifetime239 != null) {
            KeyCountStep.field_m = EncodedNameLoginCredentials.decodeCp1252Text((byte) -111, var2Lifetime239);
          }
          var2Lifetime240 = LevelProgressUpdate.loadRootArchiveFile("bonus_lastspider", 1);
          if (null != var2Lifetime240) {
            LoginPacketSupport.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -124, var2Lifetime240);
          }
          var2Lifetime241 = LevelProgressUpdate.loadRootArchiveFile("bonus_rightfirsttime", 1);
          if (null != var2Lifetime241) {
            PasswordValidator.field_l = EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2Lifetime241);
          }
          var2Lifetime242 = LevelProgressUpdate.loadRootArchiveFile("penalty_killedafriend", 1);
          if (var2Lifetime242 != null) {
            FloorTile.field_l = EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2Lifetime242);
          }
          var2Lifetime243 = LevelProgressUpdate.loadRootArchiveFile("tutorial_1_3", 1);
          if (var2Lifetime243 != null) {
            KeyboardFrameStateSupport.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -121, var2Lifetime243);
          }
          var2Lifetime244 = LevelProgressUpdate.loadRootArchiveFile("tutorial_1_6", 1);
          if (var2Lifetime244 != null) {
            HighscoreCategoryMenu.field_m = EncodedNameLoginCredentials.decodeCp1252Text((byte) -73, var2Lifetime244);
          }
          var2Lifetime245 = LevelProgressUpdate.loadRootArchiveFile("tutorial_1_9", 1);
          if (null != var2Lifetime245) {
            TextLayout.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2Lifetime245);
          }
          var2Lifetime246 = LevelProgressUpdate.loadRootArchiveFile("tutorial_1_14", 1);
          if (null != var2Lifetime246) {
            MembershipAndSessionMenuSupport.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2Lifetime246);
          }
          var2Lifetime247 = LevelProgressUpdate.loadRootArchiveFile("tutorial_2_1", 1);
          if (var2Lifetime247 != null) {
            LaserBeamTile.field_o = EncodedNameLoginCredentials.decodeCp1252Text((byte) -121, var2Lifetime247);
          }
          var2Lifetime248 = LevelProgressUpdate.loadRootArchiveFile("tutorial_2_9", 1);
          if (var2Lifetime248 != null) {
            ClientExceptionSupport.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2Lifetime248);
          }
          var2Lifetime249 = LevelProgressUpdate.loadRootArchiveFile("tutorial_2_12", 1);
          if (null != var2Lifetime249) {
            ProxySocketConnector.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2Lifetime249);
          }
          var2Lifetime250 = LevelProgressUpdate.loadRootArchiveFile("tutorial_2_14", 1);
          if (null != var2Lifetime250) {
            BallClearingBonus.field_g = EncodedNameLoginCredentials.decodeCp1252Text((byte) -108, var2Lifetime250);
          }
          var2Lifetime251 = LevelProgressUpdate.loadRootArchiveFile("tutorial_3_1", 1);
          if (null != var2Lifetime251) {
            SecondaryIntrusiveHashTable.field_g = EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2Lifetime251);
          }
          var2Lifetime252 = LevelProgressUpdate.loadRootArchiveFile("tutorial_3_5", 1);
          if (var2Lifetime252 != null) {
            MembershipBenefitsMenu.field_i = EncodedNameLoginCredentials.decodeCp1252Text((byte) -64, var2Lifetime252);
          }
          var2Lifetime253 = LevelProgressUpdate.loadRootArchiveFile("tutorial_3_12", 1);
          if (var2Lifetime253 != null) {
            FrameTimer.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2Lifetime253);
          }
          var2Lifetime254 = LevelProgressUpdate.loadRootArchiveFile("tutorial_3_19", 1);
          if (var2Lifetime254 != null) {
            SaveResultsAndMembershipSupport.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -72, var2Lifetime254);
          }
          var2Lifetime255 = LevelProgressUpdate.loadRootArchiveFile("tutorial_3_24", 1);
          if (var2Lifetime255 != null) {
            TeleportTile.field_q = EncodedNameLoginCredentials.decodeCp1252Text((byte) -104, var2Lifetime255);
          }
          var2Lifetime256 = LevelProgressUpdate.loadRootArchiveFile("tutorial_3_30", 1);
          if (null != var2Lifetime256) {
            DraggableWidgetContainer.field_C = EncodedNameLoginCredentials.decodeCp1252Text((byte) -99, var2Lifetime256);
          }
          var2Lifetime257 = LevelProgressUpdate.loadRootArchiveFile("tutorial_4_5", 1);
          if (var2Lifetime257 != null) {
            TextCountingAndTutorialAssets.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2Lifetime257);
          }
          var2Lifetime258 = LevelProgressUpdate.loadRootArchiveFile("tutorial_4_10", 1);
          if (null != var2Lifetime258) {
            ScoreModifierRevealStep.field_i = EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2Lifetime258);
          }
          var2Lifetime259 = LevelProgressUpdate.loadRootArchiveFile("tutorial_4_13", 1);
          if (var2Lifetime259 != null) {
            EmailValidationError.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2Lifetime259);
          }
          var2Lifetime260 = LevelProgressUpdate.loadRootArchiveFile("tutorial_4_19", 1);
          if (var2Lifetime260 != null) {
            MeshMaterial.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2Lifetime260);
          }
          var2Lifetime261 = LevelProgressUpdate.loadRootArchiveFile("tutorial_5_3", 1);
          if (null != var2Lifetime261) {
            ThreadSleepSupport.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -67, var2Lifetime261);
          }
          var2Lifetime262 = LevelProgressUpdate.loadRootArchiveFile("tutorial_5_6", 1);
          if (var2Lifetime262 != null) {
            LevelRestartAndClientServices.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -97, var2Lifetime262);
          }
          var2Lifetime263 = LevelProgressUpdate.loadRootArchiveFile("tutorial_5_9", 1);
          if (null != var2Lifetime263) {
            DraggableWidgetContainer.field_M = EncodedNameLoginCredentials.decodeCp1252Text((byte) -118, var2Lifetime263);
          }
          var2Lifetime264 = LevelProgressUpdate.loadRootArchiveFile("tutorial_5_13", 1);
          if (var2Lifetime264 != null) {
            SpatialSoundEffect.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -87, var2Lifetime264);
          }
          var2Lifetime265 = LevelProgressUpdate.loadRootArchiveFile("tutorial_5_25", 1);
          if (var2Lifetime265 != null) {
            OffsetSparkBurstOverlay.field_o = EncodedNameLoginCredentials.decodeCp1252Text((byte) -101, var2Lifetime265);
          }
          var2Lifetime266 = LevelProgressUpdate.loadRootArchiveFile("tutorial_5_28", 1);
          if (var2Lifetime266 != null) {
            GameAppletShell.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2Lifetime266);
          }
          var2Lifetime267 = LevelProgressUpdate.loadRootArchiveFile("developerquote", 1);
          if (null != var2Lifetime267) {
            CampaignProgressRequest.field_i = EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2Lifetime267);
          }
          var2Lifetime268 = LevelProgressUpdate.loadRootArchiveFile("mb_screenshot_captions,0", 1);
          if (var2Lifetime268 != null) {
            ValidationStatusWidget.field_I[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2Lifetime268);
          }
          var2Lifetime269 = LevelProgressUpdate.loadRootArchiveFile("mb_screenshot_captions,1", 1);
          if (null != var2Lifetime269) {
            ValidationStatusWidget.field_I[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -114, var2Lifetime269);
          }
          var2Lifetime270 = LevelProgressUpdate.loadRootArchiveFile("mb_screenshot_captions,2", 1);
          if (null != var2Lifetime270) {
            ValidationStatusWidget.field_I[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2Lifetime270);
          }
          var2Lifetime271 = LevelProgressUpdate.loadRootArchiveFile("mb_screenshot_captions,3", 1);
          if (null != var2Lifetime271) {
            ValidationStatusWidget.field_I[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2Lifetime271);
          }
          var2Lifetime272 = LevelProgressUpdate.loadRootArchiveFile("mb_screenshot_captions,4", 1);
          if (var2Lifetime272 != null) {
            ValidationStatusWidget.field_I[4] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -92, var2Lifetime272);
          }
          var2Lifetime273 = LevelProgressUpdate.loadRootArchiveFile("mb_screenshot_captions,5", 1);
          if (null != var2Lifetime273) {
            ValidationStatusWidget.field_I[5] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2Lifetime273);
          }
          var2Lifetime274 = LevelProgressUpdate.loadRootArchiveFile("mb_screenshot_captions,6", 1);
          if (null != var2Lifetime274) {
            ValidationStatusWidget.field_I[6] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -120, var2Lifetime274);
          }
          var2Lifetime275 = LevelProgressUpdate.loadRootArchiveFile("mb_screenshot_captions,7", 1);
          if (null != var2Lifetime275) {
            ValidationStatusWidget.field_I[7] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2Lifetime275);
          }
          var2Lifetime276 = LevelProgressUpdate.loadRootArchiveFile("mb_screenshot_captions,8", 1);
          if (null != var2Lifetime276) {
            ValidationStatusWidget.field_I[8] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2Lifetime276);
          }
          var2Lifetime277 = LevelProgressUpdate.loadRootArchiveFile("mb_screenshot_captions,9", 1);
          if (null != var2Lifetime277) {
            ValidationStatusWidget.field_I[9] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -122, var2Lifetime277);
          }
          var2Lifetime278 = LevelProgressUpdate.loadRootArchiveFile("mb_screenshot_captions,10", 1);
          if (null != var2Lifetime278) {
            ValidationStatusWidget.field_I[10] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2Lifetime278);
          }
          var2Lifetime279 = LevelProgressUpdate.loadRootArchiveFile("mb_screenshot_captions,11", 1);
          if (null != var2Lifetime279) {
            ValidationStatusWidget.field_I[11] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2Lifetime279);
          }
          var2Lifetime280 = LevelProgressUpdate.loadRootArchiveFile("mb_screenshot_captions,12", 1);
          if (var2Lifetime280 != null) {
            ValidationStatusWidget.field_I[12] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -69, var2Lifetime280);
          }
          var2Lifetime281 = LevelProgressUpdate.loadRootArchiveFile("mb_screenshot_captions,13", 1);
          if (null != var2Lifetime281) {
            ValidationStatusWidget.field_I[13] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2Lifetime281);
          }
          var2Lifetime282 = LevelProgressUpdate.loadRootArchiveFile("mb_screenshot_captions,14", 1);
          if (null != var2Lifetime282) {
            ValidationStatusWidget.field_I[14] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -111, var2Lifetime282);
          }
          var2Lifetime283 = LevelProgressUpdate.loadRootArchiveFile("mb_screenshot_captions,15", 1);
          if (null != var2Lifetime283) {
            ValidationStatusWidget.field_I[15] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -102, var2Lifetime283);
          }
          var2Lifetime284 = LevelProgressUpdate.loadRootArchiveFile("mb_screenshot_captions,18", 1);
          if (null != var2Lifetime284) {
            ValidationStatusWidget.field_I[18] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -108, var2Lifetime284);
          }
          QueuedKeyboardEvents.field_b = null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_1007_0 = var2_ref;
          stackIn_1007_1 = new StringBuilder().append("tl.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_1008_2 = "null";
          } else {
            stackIn_1008_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_1007_0), ((StringBuilder) (Object) stackIn_1007_1).append(stackIn_1008_2).append(')').toString());
        }
        if (GameAppletShell.field_e != 0) {
          var3++;
          CrazyCrystals.field_B = var3;
        }
    }

    abstract java.net.Socket openSocket(boolean param0) throws IOException;

    final java.net.Socket openDirectSocket(int param0) throws IOException {
        java.net.Socket stackIn_1_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        try {
          var2_int = -43 % ((param0 + 56) / 53);
          stackIn_1_0 = new java.net.Socket(this.field_c, this.field_d);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "tl.B(" + param0 + ')');
        }
    }

    static {
        field_e = new AccountRequestState();
    }
}
