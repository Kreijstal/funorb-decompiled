/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AccountRequestState {
    static int field_c;
    static String field_a;
    static int field_d;
    static String[] field_b;

    final static RgbSprite loadFirstBitmapSpriteById(int param0, int param1, ResourceArchive param2, byte param3) {
        RuntimeException var4 = null;
        RgbSprite stackIn_2_0 = null;
        Object stackIn_5_0 = null;
        RgbSprite stackIn_7_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != -127) {
            stackIn_2_0 = (RgbSprite) null;
            return stackIn_2_0;
          }
          if (LoginPanel.decodeSpriteSheetFromArchive(-117, param0, param2, param1)) {
            stackIn_7_0 = GrowableIntArray.buildFirstDecodedRgbSprite(117);
            return stackIn_7_0;
          }
          stackIn_5_0 = null;
          return (RgbSprite) (stackIn_5_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_11_0 = var4;
          stackIn_11_1 = new StringBuilder().append("va.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param3).append(')').toString());
        }
    }

    public final String toString() {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          throw new IllegalStateException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1), "va.toString()");
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 != 8) {
          return;
        }
        try {
          field_a = null;
          field_b = null;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "va.C(" + param0 + ')');
        }
    }

    final static boolean tryReadIncomingBytes(boolean param0, int param1) {
        try {
          int var2_int = 0;
          RuntimeException var2 = null;
          Throwable decompiledCaughtException = null;
          IOException var2_ref = null;
          try {
            if (NetworkArchiveRequest.field_t.position >= param1) {
              return true;
            }
            if (null == GameSocketState.field_d) {
              return false;
            }
            try {
              if (!param0) {
                field_a = (String) null;
              }
              var2_int = GameSocketState.field_d.availableBytes((byte) 101);
              if (0 < var2_int) {
                if (var2_int > -NetworkArchiveRequest.field_t.position + param1) {
                  var2_int = param1 - NetworkArchiveRequest.field_t.position;
                }
                GameSocketState.field_d.readFully(NetworkArchiveRequest.field_t.position, var2_int, -24, NetworkArchiveRequest.field_t.payload);
                CheckboxWidget.field_L = ClientClockAndIntroState.correctedCurrentTimeMillis(-19);
                NetworkArchiveRequest.field_t.position = NetworkArchiveRequest.field_t.position + var2_int;
                if (NetworkArchiveRequest.field_t.position < param1) {
                  return false;
                }
                NetworkArchiveRequest.field_t.position = 0;
                return true;
              }
              if (var2_int < 0 ||
                !(TextLineMetrics.getGameConnectionElapsedMillis(-1) <= 30000L)) {
                GameSocketAndNoticeTextSupport.closeGameSocket(102);
              }
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (IOException) (Object) decompiledCaughtException;
              GameSocketAndNoticeTextSupport.closeGameSocket(110);
            }
            return false;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2 = (RuntimeException) (Object) decompiledCaughtException;
            throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var2), "va.D(" + param0 + ',' + param1 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void loadLocalizedGameText(ResourceArchive param0, byte param1) {
        RuntimeException stackIn_664_0 = null;
        StringBuilder stackIn_664_1 = null;
        String stackIn_665_2 = null;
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
        var3 = OrbDefence.field_D ? 1 : 0;
        try {
          ProxySocketConnector.field_d = param0;
          var2 = ViewportSizingController.loadGameTextBytes(1, "orbisdeaded");
          if (null != var2) {
            ClientInputAndNoticeResources.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
          }
          var2Lifetime1 = ViewportSizingController.loadGameTextBytes(1, "toocostly");
          if (var2Lifetime1 != null) {
            LoadingDialogSupport.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime1, -12465);
          }
          var2Lifetime2 = ViewportSizingController.loadGameTextBytes(1, "cannotdoithere");
          if (null != var2Lifetime2) {
            FrameTimer.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime2, -12465);
          }
          var2Lifetime3 = ViewportSizingController.loadGameTextBytes(1, "barrierneedsedge");
          if (null != var2Lifetime3) {
            TickSliderWidget.field_J = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime3, -12465);
          }
          var2Lifetime4 = ViewportSizingController.loadGameTextBytes(1, "gamename");
          if (param1 < 23) {
            AccountRequestState.tryReadIncomingBytes(false, -87);
          }
          if (null != var2Lifetime4) {
            ContextualClientException.field_e = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime4, -12465);
          }
          var2Lifetime5 = ViewportSizingController.loadGameTextBytes(1, "dosomethingtoquit");
          if (var2Lifetime5 != null) {
            SavedAchievementState.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime5, -12465);
          }
          var2Lifetime6 = ViewportSizingController.loadGameTextBytes(1, "wonthegame");
          if (var2Lifetime6 != null) {
            WidgetTooltipState.field_Z = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime6, -12465);
          }
          var2Lifetime7 = ViewportSizingController.loadGameTextBytes(1, "spacenextwave");
          if (var2Lifetime7 != null) {
            GameSocketState.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime7, -12465);
          }
          var2Lifetime8 = ViewportSizingController.loadGameTextBytes(1, "costtext");
          if (null != var2Lifetime8) {
            MenuPageTransitionSupport.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime8, -12465);
          }
          var2Lifetime9 = ViewportSizingController.loadGameTextBytes(1, "frztext");
          if (var2Lifetime9 != null) {
            CrossfadingMidiPcmStream.field_k = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime9, -12465);
          }
          var2Lifetime10 = ViewportSizingController.loadGameTextBytes(1, "aoetext");
          if (var2Lifetime10 != null) {
            MembershipScreenshotPreview.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime10, -12465);
          }
          var2Lifetime11 = ViewportSizingController.loadGameTextBytes(1, "damtxt");
          if (null != var2Lifetime11) {
            AccountInterfaceSupport.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime11, -12465);
          }
          var2Lifetime12 = ViewportSizingController.loadGameTextBytes(1, "rangetxt");
          if (var2Lifetime12 != null) {
            TextLineMetrics.field_e = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime12, -12465);
          }
          var2Lifetime13 = ViewportSizingController.loadGameTextBytes(1, "boltstxt");
          if (var2Lifetime13 != null) {
            IntrusiveNode.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime13, -12465);
          }
          var2Lifetime14 = ViewportSizingController.loadGameTextBytes(1, "barriertxt1");
          if (var2Lifetime14 != null) {
            EmailFormatValidator.field_n = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime14, -12465);
          }
          var2Lifetime15 = ViewportSizingController.loadGameTextBytes(1, "barriertxt2");
          if (var2Lifetime15 != null) {
            TextLineMetrics.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime15, -12465);
          }
          var2Lifetime16 = ViewportSizingController.loadGameTextBytes(1, "tutorial_basic,0");
          if (null != var2Lifetime16) {
            GuestLoginAndTutorialState.field_a[0] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime16, -12465);
          }
          var2Lifetime17 = ViewportSizingController.loadGameTextBytes(1, "tutorial_basic,1");
          if (null != var2Lifetime17) {
            GuestLoginAndTutorialState.field_a[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime17, -12465);
          }
          var2Lifetime18 = ViewportSizingController.loadGameTextBytes(1, "tutorial_basic,2");
          if (var2Lifetime18 != null) {
            GuestLoginAndTutorialState.field_a[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime18, -12465);
          }
          var2Lifetime19 = ViewportSizingController.loadGameTextBytes(1, "tutorial_basic,3");
          if (null != var2Lifetime19) {
            GuestLoginAndTutorialState.field_a[3] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime19, -12465);
          }
          var2Lifetime20 = ViewportSizingController.loadGameTextBytes(1, "tutorial_basic,7");
          if (null != var2Lifetime20) {
            GuestLoginAndTutorialState.field_a[7] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime20, -12465);
          }
          var2Lifetime21 = ViewportSizingController.loadGameTextBytes(1, "tutorial_basic,8");
          if (var2Lifetime21 != null) {
            GuestLoginAndTutorialState.field_a[8] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime21, -12465);
          }
          var2Lifetime22 = ViewportSizingController.loadGameTextBytes(1, "tutorial_basic,9");
          if (var2Lifetime22 != null) {
            GuestLoginAndTutorialState.field_a[9] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime22, -12465);
          }
          var2Lifetime23 = ViewportSizingController.loadGameTextBytes(1, "tutorial_basic,10");
          if (var2Lifetime23 != null) {
            GuestLoginAndTutorialState.field_a[10] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime23, -12465);
          }
          var2Lifetime24 = ViewportSizingController.loadGameTextBytes(1, "tutorial_basic,11");
          if (var2Lifetime24 != null) {
            GuestLoginAndTutorialState.field_a[11] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime24, -12465);
          }
          var2Lifetime25 = ViewportSizingController.loadGameTextBytes(1, "tutorial_basic,12");
          if (null != var2Lifetime25) {
            GuestLoginAndTutorialState.field_a[12] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime25, -12465);
          }
          var2Lifetime26 = ViewportSizingController.loadGameTextBytes(1, "tutorial_basic,13");
          if (var2Lifetime26 != null) {
            GuestLoginAndTutorialState.field_a[13] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime26, -12465);
          }
          var2Lifetime27 = ViewportSizingController.loadGameTextBytes(1, "tutorial_basic,14");
          if (var2Lifetime27 != null) {
            GuestLoginAndTutorialState.field_a[14] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime27, -12465);
          }
          var2Lifetime28 = ViewportSizingController.loadGameTextBytes(1, "tutorial_basic,15");
          if (null != var2Lifetime28) {
            GuestLoginAndTutorialState.field_a[15] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime28, -12465);
          }
          var2Lifetime29 = ViewportSizingController.loadGameTextBytes(1, "tutorial_basic,16");
          if (null != var2Lifetime29) {
            GuestLoginAndTutorialState.field_a[16] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime29, -12465);
          }
          var2Lifetime30 = ViewportSizingController.loadGameTextBytes(1, "tutorial_basic,17");
          if (var2Lifetime30 != null) {
            GuestLoginAndTutorialState.field_a[17] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime30, -12465);
          }
          var2Lifetime31 = ViewportSizingController.loadGameTextBytes(1, "tutorial_basic,18");
          if (var2Lifetime31 != null) {
            GuestLoginAndTutorialState.field_a[18] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime31, -12465);
          }
          var2Lifetime32 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,0");
          if (var2Lifetime32 != null) {
            WidgetStyleLayer.field_d[0] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime32, -12465);
          }
          var2Lifetime33 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,1");
          if (var2Lifetime33 != null) {
            WidgetStyleLayer.field_d[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime33, -12465);
          }
          var2Lifetime34 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,2");
          if (null != var2Lifetime34) {
            WidgetStyleLayer.field_d[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime34, -12465);
          }
          var2Lifetime35 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,3");
          if (var2Lifetime35 != null) {
            WidgetStyleLayer.field_d[3] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime35, -12465);
          }
          var2Lifetime36 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,4");
          if (var2Lifetime36 != null) {
            WidgetStyleLayer.field_d[4] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime36, -12465);
          }
          var2Lifetime37 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,5");
          if (var2Lifetime37 != null) {
            WidgetStyleLayer.field_d[5] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime37, -12465);
          }
          var2Lifetime38 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,6");
          if (null != var2Lifetime38) {
            WidgetStyleLayer.field_d[6] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime38, -12465);
          }
          var2Lifetime39 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,7");
          if (var2Lifetime39 != null) {
            WidgetStyleLayer.field_d[7] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime39, -12465);
          }
          var2Lifetime40 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,8");
          if (null != var2Lifetime40) {
            WidgetStyleLayer.field_d[8] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime40, -12465);
          }
          var2Lifetime41 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,9");
          if (null != var2Lifetime41) {
            WidgetStyleLayer.field_d[9] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime41, -12465);
          }
          var2Lifetime42 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,10");
          if (var2Lifetime42 != null) {
            WidgetStyleLayer.field_d[10] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime42, -12465);
          }
          var2Lifetime43 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,11");
          if (null != var2Lifetime43) {
            WidgetStyleLayer.field_d[11] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime43, -12465);
          }
          var2Lifetime44 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,12");
          if (var2Lifetime44 != null) {
            WidgetStyleLayer.field_d[12] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime44, -12465);
          }
          var2Lifetime45 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,13");
          if (var2Lifetime45 != null) {
            WidgetStyleLayer.field_d[13] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime45, -12465);
          }
          var2Lifetime46 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,14");
          if (null != var2Lifetime46) {
            WidgetStyleLayer.field_d[14] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime46, -12465);
          }
          var2Lifetime47 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,15");
          if (null != var2Lifetime47) {
            WidgetStyleLayer.field_d[15] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime47, -12465);
          }
          var2Lifetime48 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,16");
          if (var2Lifetime48 != null) {
            WidgetStyleLayer.field_d[16] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime48, -12465);
          }
          var2Lifetime49 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,17");
          if (null != var2Lifetime49) {
            WidgetStyleLayer.field_d[17] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime49, -12465);
          }
          var2Lifetime50 = ViewportSizingController.loadGameTextBytes(1, "tutorial_advanced,18");
          if (var2Lifetime50 != null) {
            WidgetStyleLayer.field_d[18] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime50, -12465);
          }
          var2Lifetime51 = ViewportSizingController.loadGameTextBytes(1, "overtenthousand");
          if (var2Lifetime51 != null) {
            CrossCheckboxPainter.field_m = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime51, -12465);
          }
          var2Lifetime52 = ViewportSizingController.loadGameTextBytes(1, "thousand");
          if (var2Lifetime52 != null) {
            AccountRegistrationPanel.field_H = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime52, -12465);
          }
          var2Lifetime53 = ViewportSizingController.loadGameTextBytes(1, "energyname");
          if (null != var2Lifetime53) {
            QuickChatPhraseLoader.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime53, -12465);
          }
          var2Lifetime54 = ViewportSizingController.loadGameTextBytes(1, "prepyourdef");
          if (var2Lifetime54 != null) {
            ClientNoticeArtwork.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime54, -12465);
          }
          var2Lifetime55 = ViewportSizingController.loadGameTextBytes(1, "nextwavein");
          if (var2Lifetime55 != null) {
            AgeValidator.field_p = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime55, -12465);
          }
          var2Lifetime56 = ViewportSizingController.loadGameTextBytes(1, "wavecomp");
          if (null != var2Lifetime56) {
            HandshakeAndMouseInputState.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime56, -12465);
          }
          var2Lifetime57 = ViewportSizingController.loadGameTextBytes(1, "norbstr");
          if (null != var2Lifetime57) {
            PendingRankingRequest.field_h = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime57, -12465);
          }
          var2Lifetime58 = ViewportSizingController.loadGameTextBytes(1, "beamblastname");
          if (null != var2Lifetime58) {
            ByteArrayPoolSupport.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime58, -12465);
          }
          var2Lifetime59 = ViewportSizingController.loadGameTextBytes(1, "iceshotname");
          if (var2Lifetime59 != null) {
            ClientInputAndNoticeResources.field_g = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime59, -12465);
          }
          var2Lifetime60 = ViewportSizingController.loadGameTextBytes(1, "bigshotname");
          if (var2Lifetime60 != null) {
            ResourceOrb.field_o = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime60, -12465);
          }
          var2Lifetime61 = ViewportSizingController.loadGameTextBytes(1, "chainshotname");
          if (var2Lifetime61 != null) {
            ClientResourceSupport.field_g = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime61, -12465);
          }
          var2Lifetime62 = ViewportSizingController.loadGameTextBytes(1, "fastblastname");
          if (var2Lifetime62 != null) {
            MusicPatchPcmStream.field_l = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime62, -12465);
          }
          var2Lifetime63 = ViewportSizingController.loadGameTextBytes(1, "electroshockername");
          if (var2Lifetime63 != null) {
            AchievementNotification.field_l = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime63, -12465);
          }
          var2Lifetime64 = ViewportSizingController.loadGameTextBytes(1, "barriername");
          if (null != var2Lifetime64) {
            BoundedRandomAccessFile.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime64, -12465);
          }
          var2Lifetime65 = ViewportSizingController.loadGameTextBytes(1, "bonusscore");
          if (var2Lifetime65 != null) {
            MembershipArtworkSupport.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime65, -12465);
          }
          var2Lifetime66 = ViewportSizingController.loadGameTextBytes(1, "scoreis");
          if (var2Lifetime66 != null) {
            AppletBrowserSupport.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime66, -12465);
          }
          var2Lifetime67 = ViewportSizingController.loadGameTextBytes(1, "timenom");
          if (var2Lifetime67 != null) {
            HuffmanDecoder.field_g = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime67, -12465);
          }
          var2Lifetime68 = ViewportSizingController.loadGameTextBytes(1, "wave");
          if (null != var2Lifetime68) {
            WeightedLruCache.field_e = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime68, -12465);
          }
          var2Lifetime69 = ViewportSizingController.loadGameTextBytes(1, "thingboss");
          if (null != var2Lifetime69) {
            IndexedSpriteState.field_e = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime69, -12465);
          }
          var2Lifetime70 = ViewportSizingController.loadGameTextBytes(1, "sneakoname");
          if (var2Lifetime70 != null) {
            SecondaryNodeHashTable.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime70, -12465);
          }
          var2Lifetime71 = ViewportSizingController.loadGameTextBytes(1, "paniconame");
          if (var2Lifetime71 != null) {
            MenuOrbAnimation.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime71, -12465);
          }
          var2Lifetime72 = ViewportSizingController.loadGameTextBytes(1, "splittoname");
          if (null != var2Lifetime72) {
            SpritePaletteDecodeState.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime72, -12465);
          }
          var2Lifetime73 = ViewportSizingController.loadGameTextBytes(1, "awesomeoname");
          if (null != var2Lifetime73) {
            ProxyAuthenticationRequiredException.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime73, -12465);
          }
          var2Lifetime74 = ViewportSizingController.loadGameTextBytes(1, "irononame");
          if (var2Lifetime74 != null) {
            LoginPasswordSupport.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime74, -12465);
          }
          var2Lifetime75 = ViewportSizingController.loadGameTextBytes(1, "ghostoname");
          if (var2Lifetime75 != null) {
            ArchiveProvider.field_f = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime75, -12465);
          }
          var2Lifetime76 = ViewportSizingController.loadGameTextBytes(1, "blamboname");
          if (null != var2Lifetime76) {
            DefaultWidgetThemeSupport.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime76, -12465);
          }
          var2Lifetime77 = ViewportSizingController.loadGameTextBytes(1, "bomboname");
          if (null != var2Lifetime77) {
            ClientFontResources.field_f = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime77, -12465);
          }
          var2Lifetime78 = ViewportSizingController.loadGameTextBytes(1, "flyboname");
          if (var2Lifetime78 != null) {
            IsaacRandom.field_g = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime78, -12465);
          }
          var2Lifetime79 = ViewportSizingController.loadGameTextBytes(1, "toughoname");
          if (var2Lifetime79 != null) {
            NameSuggestionsPanel.field_A = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime79, -12465);
          }
          var2Lifetime80 = ViewportSizingController.loadGameTextBytes(1, "speedoname");
          if (null != var2Lifetime80) {
            IsaacRandom.field_f = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime80, -12465);
          }
          var2Lifetime81 = ViewportSizingController.loadGameTextBytes(1, "swarmoname");
          if (var2Lifetime81 != null) {
            GameSocketAndNoticeTextSupport.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime81, -12465);
          }
          var2Lifetime82 = ViewportSizingController.loadGameTextBytes(1, "normoname");
          if (null != var2Lifetime82) {
            AccountCreationResultPanel.field_gb = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime82, -12465);
          }
          var2Lifetime83 = ViewportSizingController.loadGameTextBytes(1, "awesomewin");
          if (var2Lifetime83 != null) {
            PacketBuffer.field_h = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime83, -12465);
          }
          var2Lifetime84 = ViewportSizingController.loadGameTextBytes(1, "blambolicouswin");
          if (null != var2Lifetime84) {
            AgeValidator.field_o = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime84, -12465);
          }
          var2Lifetime85 = ViewportSizingController.loadGameTextBytes(1, "norbsomewin");
          if (null != var2Lifetime85) {
            TextHotspotBounds.field_r = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime85, -12465);
          }
          var2Lifetime86 = ViewportSizingController.loadGameTextBytes(1, "orbsomewin");
          if (null != var2Lifetime86) {
            QuickChatPhrase.field_q = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime86, -12465);
          }
          var2Lifetime87 = ViewportSizingController.loadGameTextBytes(1, "youwon");
          if (null != var2Lifetime87) {
            SpritePaletteDecodeState.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime87, -12465);
          }
          var2Lifetime88 = ViewportSizingController.loadGameTextBytes(1, "institle");
          if (var2Lifetime88 != null) {
            TextFieldValidator.field_l = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime88, -12465);
          }
          var2Lifetime89 = ViewportSizingController.loadGameTextBytes(1, "scoretitle");
          if (var2Lifetime89 != null) {
            NameSuggestionsPanel.field_F = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime89, -12465);
          }
          var2Lifetime90 = ViewportSizingController.loadGameTextBytes(1, "wavetitle");
          if (null != var2Lifetime90) {
            QuickChatPhraseLoader.field_e = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime90, -12465);
          }
          var2Lifetime91 = ViewportSizingController.loadGameTextBytes(1, "nametitle");
          if (null != var2Lifetime91) {
            MeshProjectionSupport.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime91, -12465);
          }
          var2Lifetime92 = ViewportSizingController.loadGameTextBytes(1, "bsths");
          if (null != var2Lifetime92) {
            ProxyAuthenticationRequiredException.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime92, -12465);
          }
          var2Lifetime93 = ViewportSizingController.loadGameTextBytes(1, "myhs");
          if (var2Lifetime93 != null) {
            EmailLoginCredentials.field_e = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime93, -12465);
          }
          var2Lifetime94 = ViewportSizingController.loadGameTextBytes(1, "allhs");
          if (var2Lifetime94 != null) {
            RememberedLoginMethod.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime94, -12465);
          }
          var2Lifetime95 = ViewportSizingController.loadGameTextBytes(1, "thisishidden");
          if (var2Lifetime95 != null) {
            MenuOrbAnimation.field_h = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime95, -12465);
          }
          var2Lifetime96 = ViewportSizingController.loadGameTextBytes(1, "orbcoin");
          if (var2Lifetime96 != null) {
            WeightedCacheEntry.field_n = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime96, -12465);
          }
          var2Lifetime97 = ViewportSizingController.loadGameTextBytes(1, "unknownstuff");
          if (null != var2Lifetime97) {
            OrbDefence.field_E = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime97, -12465);
          }
          var2Lifetime98 = ViewportSizingController.loadGameTextBytes(1, "orbpoints");
          if (null != var2Lifetime98) {
            BufferedRandomAccessFile.field_e = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime98, -12465);
          }
          var2Lifetime99 = ViewportSizingController.loadGameTextBytes(1, "achievethisgame");
          if (var2Lifetime99 != null) {
            GameMenuPage.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime99, -12465);
          }
          var2Lifetime100 = ViewportSizingController.loadGameTextBytes(1, "achieve");
          if (var2Lifetime100 != null) {
            SpriteDecodeOffsetsAndPlatformState.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime100, -12465);
          }
          var2Lifetime101 = ViewportSizingController.loadGameTextBytes(1, "thousandseperator");
          if (var2Lifetime101 != null) {
            TickSliderPainter.field_k = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime101, -12465);
          }
          var2Lifetime102 = ViewportSizingController.loadGameTextBytes(1, "cs5");
          if (var2Lifetime102 != null) {
            DefenceTileMap.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime102, -12465);
          }
          var2Lifetime103 = ViewportSizingController.loadGameTextBytes(1, "cs4");
          if (var2Lifetime103 != null) {
            GameSocketState.field_e = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime103, -12465);
          }
          var2Lifetime104 = ViewportSizingController.loadGameTextBytes(1, "bs5");
          if (var2Lifetime104 != null) {
            NetworkArchiveRequest.field_r = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime104, -12465);
          }
          var2Lifetime105 = ViewportSizingController.loadGameTextBytes(1, "bs4");
          if (null != var2Lifetime105) {
            MatchingFieldValidator.field_o = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime105, -12465);
          }
          var2Lifetime106 = ViewportSizingController.loadGameTextBytes(1, "ic5");
          if (var2Lifetime106 != null) {
            AccountNameAndSpriteSupport.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime106, -12465);
          }
          var2Lifetime107 = ViewportSizingController.loadGameTextBytes(1, "ic4");
          if (var2Lifetime107 != null) {
            ConfirmedEmailAvailabilityValidator.field_q = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime107, -12465);
          }
          var2Lifetime108 = ViewportSizingController.loadGameTextBytes(1, "bb5");
          if (null != var2Lifetime108) {
            RegistrationAgreementPane.field_E = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime108, -12465);
          }
          var2Lifetime109 = ViewportSizingController.loadGameTextBytes(1, "bb4");
          if (null != var2Lifetime109) {
            MidiPcmStream.field_B = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime109, -12465);
          }
          var2Lifetime110 = ViewportSizingController.loadGameTextBytes(1, "es5");
          if (null != var2Lifetime110) {
            AccountNameAndSpriteSupport.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime110, -12465);
          }
          var2Lifetime111 = ViewportSizingController.loadGameTextBytes(1, "es4");
          if (var2Lifetime111 != null) {
            CanvasRenderingSupport.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime111, -12465);
          }
          var2Lifetime112 = ViewportSizingController.loadGameTextBytes(1, "fb5");
          if (null != var2Lifetime112) {
            RegistrationAgreementPane.field_L = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime112, -12465);
          }
          var2Lifetime113 = ViewportSizingController.loadGameTextBytes(1, "fb4");
          if (null != var2Lifetime113) {
            WhirlpoolLookupTables.field_f = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime113, -12465);
          }
          var2Lifetime114 = ViewportSizingController.loadGameTextBytes(1, "levellocked");
          if (var2Lifetime114 != null) {
            LockedLevelAndStartupSupport.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime114, -12465);
          }
          var2Lifetime115 = ViewportSizingController.loadGameTextBytes(1, "memberonlylevel");
          if (null != var2Lifetime115) {
            CheckboxWidget.field_I = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime115, -12465);
          }
          var2Lifetime116 = ViewportSizingController.loadGameTextBytes(1, "levelselect");
          if (null != var2Lifetime116) {
            StrongCacheEntry.field_u = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime116, -12465);
          }
          var2Lifetime117 = ViewportSizingController.loadGameTextBytes(1, "startfreegame");
          if (var2Lifetime117 != null) {
            SpriteFrameWidths.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime117, -12465);
          }
          var2Lifetime118 = ViewportSizingController.loadGameTextBytes(1, "startmembersgame");
          if (null != var2Lifetime118) {
            SecondaryNodeHashTable.field_e = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime118, -12465);
          }
          var2Lifetime119 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,0");
          if (null != var2Lifetime119) {
            HighscoreTable.field_j[0] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime119, -12465);
          }
          var2Lifetime120 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,1");
          if (var2Lifetime120 != null) {
            HighscoreTable.field_j[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime120, -12465);
          }
          var2Lifetime121 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,2");
          if (var2Lifetime121 != null) {
            HighscoreTable.field_j[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime121, -12465);
          }
          var2Lifetime122 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,3");
          if (var2Lifetime122 != null) {
            HighscoreTable.field_j[3] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime122, -12465);
          }
          var2Lifetime123 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,4");
          if (null != var2Lifetime123) {
            HighscoreTable.field_j[4] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime123, -12465);
          }
          var2Lifetime124 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,5");
          if (var2Lifetime124 != null) {
            HighscoreTable.field_j[5] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime124, -12465);
          }
          var2Lifetime125 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,6");
          if (null != var2Lifetime125) {
            HighscoreTable.field_j[6] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime125, -12465);
          }
          var2Lifetime126 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,7");
          if (var2Lifetime126 != null) {
            HighscoreTable.field_j[7] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime126, -12465);
          }
          var2Lifetime127 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,8");
          if (var2Lifetime127 != null) {
            HighscoreTable.field_j[8] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime127, -12465);
          }
          var2Lifetime128 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,9");
          if (var2Lifetime128 != null) {
            HighscoreTable.field_j[9] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime128, -12465);
          }
          var2Lifetime129 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,10");
          if (var2Lifetime129 != null) {
            HighscoreTable.field_j[10] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime129, -12465);
          }
          var2Lifetime130 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,11");
          if (var2Lifetime130 != null) {
            HighscoreTable.field_j[11] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime130, -12465);
          }
          var2Lifetime131 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,12");
          if (null != var2Lifetime131) {
            HighscoreTable.field_j[12] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime131, -12465);
          }
          var2Lifetime132 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,13");
          if (null != var2Lifetime132) {
            HighscoreTable.field_j[13] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime132, -12465);
          }
          var2Lifetime133 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,14");
          if (null != var2Lifetime133) {
            HighscoreTable.field_j[14] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime133, -12465);
          }
          var2Lifetime134 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,15");
          if (null != var2Lifetime134) {
            HighscoreTable.field_j[15] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime134, -12465);
          }
          var2Lifetime135 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,16");
          if (var2Lifetime135 != null) {
            HighscoreTable.field_j[16] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime135, -12465);
          }
          var2Lifetime136 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,17");
          if (null != var2Lifetime136) {
            HighscoreTable.field_j[17] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime136, -12465);
          }
          var2Lifetime137 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,18");
          if (var2Lifetime137 != null) {
            HighscoreTable.field_j[18] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime137, -12465);
          }
          var2Lifetime138 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,19");
          if (null != var2Lifetime138) {
            HighscoreTable.field_j[19] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime138, -12465);
          }
          var2Lifetime139 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,20");
          if (var2Lifetime139 != null) {
            HighscoreTable.field_j[20] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime139, -12465);
          }
          var2Lifetime140 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,21");
          if (var2Lifetime140 != null) {
            HighscoreTable.field_j[21] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime140, -12465);
          }
          var2Lifetime141 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,22");
          if (var2Lifetime141 != null) {
            HighscoreTable.field_j[22] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime141, -12465);
          }
          var2Lifetime142 = ViewportSizingController.loadGameTextBytes(1, "achievement_names,23");
          if (null != var2Lifetime142) {
            HighscoreTable.field_j[23] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime142, -12465);
          }
          var2Lifetime143 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,0");
          if (var2Lifetime143 != null) {
            field_b[0] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime143, -12465);
          }
          var2Lifetime144 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,1");
          if (var2Lifetime144 != null) {
            field_b[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime144, -12465);
          }
          var2Lifetime145 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,2");
          if (var2Lifetime145 != null) {
            field_b[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime145, -12465);
          }
          var2Lifetime146 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,3");
          if (null != var2Lifetime146) {
            field_b[3] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime146, -12465);
          }
          var2Lifetime147 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,4");
          if (null != var2Lifetime147) {
            field_b[4] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime147, -12465);
          }
          var2Lifetime148 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,5");
          if (var2Lifetime148 != null) {
            field_b[5] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime148, -12465);
          }
          var2Lifetime149 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,6");
          if (null != var2Lifetime149) {
            field_b[6] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime149, -12465);
          }
          var2Lifetime150 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,7");
          if (null != var2Lifetime150) {
            field_b[7] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime150, -12465);
          }
          var2Lifetime151 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,8");
          if (var2Lifetime151 != null) {
            field_b[8] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime151, -12465);
          }
          var2Lifetime152 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,9");
          if (var2Lifetime152 != null) {
            field_b[9] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime152, -12465);
          }
          var2Lifetime153 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,10");
          if (var2Lifetime153 != null) {
            field_b[10] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime153, -12465);
          }
          var2Lifetime154 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,11");
          if (var2Lifetime154 != null) {
            field_b[11] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime154, -12465);
          }
          var2Lifetime155 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,12");
          if (null != var2Lifetime155) {
            field_b[12] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime155, -12465);
          }
          var2Lifetime156 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,13");
          if (var2Lifetime156 != null) {
            field_b[13] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime156, -12465);
          }
          var2Lifetime157 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,14");
          if (var2Lifetime157 != null) {
            field_b[14] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime157, -12465);
          }
          var2Lifetime158 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,15");
          if (var2Lifetime158 != null) {
            field_b[15] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime158, -12465);
          }
          var2Lifetime159 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,16");
          if (var2Lifetime159 != null) {
            field_b[16] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime159, -12465);
          }
          var2Lifetime160 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,17");
          if (null != var2Lifetime160) {
            field_b[17] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime160, -12465);
          }
          var2Lifetime161 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,18");
          if (var2Lifetime161 != null) {
            field_b[18] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime161, -12465);
          }
          var2Lifetime162 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,19");
          if (null != var2Lifetime162) {
            field_b[19] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime162, -12465);
          }
          var2Lifetime163 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,20");
          if (null != var2Lifetime163) {
            field_b[20] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime163, -12465);
          }
          var2Lifetime164 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,21");
          if (var2Lifetime164 != null) {
            field_b[21] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime164, -12465);
          }
          var2Lifetime165 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,22");
          if (null != var2Lifetime165) {
            field_b[22] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime165, -12465);
          }
          var2Lifetime166 = ViewportSizingController.loadGameTextBytes(1, "achievement_criteria,23");
          if (var2Lifetime166 != null) {
            field_b[23] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime166, -12465);
          }
          var2Lifetime167 = ViewportSizingController.loadGameTextBytes(1, "score_colon_space");
          if (var2Lifetime167 != null) {
            ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime167, -12465);
          }
          var2Lifetime168 = ViewportSizingController.loadGameTextBytes(1, "instructions_pages,0");
          if (null != var2Lifetime168) {
            PcmOutputWorker.field_i[0] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime168, -12465);
          }
          var2Lifetime169 = ViewportSizingController.loadGameTextBytes(1, "instructions_pages,1");
          if (null != var2Lifetime169) {
            PcmOutputWorker.field_i[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime169, -12465);
          }
          var2Lifetime170 = ViewportSizingController.loadGameTextBytes(1, "instructions_pages,2");
          if (null != var2Lifetime170) {
            PcmOutputWorker.field_i[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime170, -12465);
          }
          var2Lifetime171 = ViewportSizingController.loadGameTextBytes(1, "instructions_pages,3");
          if (var2Lifetime171 != null) {
            PcmOutputWorker.field_i[3] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime171, -12465);
          }
          var2Lifetime172 = ViewportSizingController.loadGameTextBytes(1, "instructions_pages,4");
          if (null != var2Lifetime172) {
            PcmOutputWorker.field_i[4] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime172, -12465);
          }
          var2Lifetime173 = ViewportSizingController.loadGameTextBytes(1, "instructions_pages,5");
          if (null != var2Lifetime173) {
            PcmOutputWorker.field_i[5] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime173, -12465);
          }
          var2Lifetime174 = ViewportSizingController.loadGameTextBytes(1, "instructions_pages,6");
          if (null != var2Lifetime174) {
            PcmOutputWorker.field_i[6] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime174, -12465);
          }
          var2Lifetime175 = ViewportSizingController.loadGameTextBytes(1, "tutorialon");
          if (var2Lifetime175 != null) {
            TextHotspotBounds.field_m = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime175, -12465);
          }
          var2Lifetime176 = ViewportSizingController.loadGameTextBytes(1, "tutorialoff");
          if (var2Lifetime176 != null) {
            DisplayMode.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime176, -12465);
          }
          var2Lifetime177 = ViewportSizingController.loadGameTextBytes(1, "levelnames,0");
          if (var2Lifetime177 != null) {
            WeightedLruCache.field_g[0] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime177, -12465);
          }
          var2Lifetime178 = ViewportSizingController.loadGameTextBytes(1, "levelnames,1");
          if (null != var2Lifetime178) {
            WeightedLruCache.field_g[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime178, -12465);
          }
          var2Lifetime179 = ViewportSizingController.loadGameTextBytes(1, "levelnames,2");
          if (var2Lifetime179 != null) {
            WeightedLruCache.field_g[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime179, -12465);
          }
          var2Lifetime180 = ViewportSizingController.loadGameTextBytes(1, "levelnames,3");
          if (var2Lifetime180 != null) {
            WeightedLruCache.field_g[3] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime180, -12465);
          }
          var2Lifetime181 = ViewportSizingController.loadGameTextBytes(1, "levelnames,4");
          if (null != var2Lifetime181) {
            WeightedLruCache.field_g[4] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime181, -12465);
          }
          var2Lifetime182 = ViewportSizingController.loadGameTextBytes(1, "levelnames,5");
          if (null != var2Lifetime182) {
            WeightedLruCache.field_g[5] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime182, -12465);
          }
          var2Lifetime183 = ViewportSizingController.loadGameTextBytes(1, "benefits,0");
          if (null != var2Lifetime183) {
            SpriteGeometry.field_r[0] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime183, -12465);
          }
          var2Lifetime184 = ViewportSizingController.loadGameTextBytes(1, "benefits,1");
          if (var2Lifetime184 != null) {
            SpriteGeometry.field_r[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime184, -12465);
          }
          var2Lifetime185 = ViewportSizingController.loadGameTextBytes(1, "benefits,2");
          if (var2Lifetime185 != null) {
            SpriteGeometry.field_r[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2Lifetime185, -12465);
          }
          ProxySocketConnector.field_d = null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_664_0 = var2_ref;
          stackIn_664_1 = new StringBuilder().append("va.B(");
          if (param0 == null) {
            stackIn_665_2 = "null";
          } else {
            stackIn_665_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_664_0), ((StringBuilder) (Object) stackIn_664_1).append(stackIn_665_2).append(',').append(param1).append(')').toString());
        }
        if (GameAppletShell.field_e) {
          OrbDefence.field_D = (var3 == 0);
        }
    }

    static {
        field_a = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled, or try a different resolution.";
        field_b = new String[]{"Pass wave 66, with only a single orb after wave 33", "Pass wave 33 in First Fight", "Pass wave 66 in First Fight", "Unlock the Dominion level, by achieving a score of one million points in either Pincer or Breakout.", "Pass wave 66 in First Fight with three orbs intact", "Pass wave 66 in First Fight with all orbs intact", "Pass wave 99 in First Fight", "Pass wave 99 in First Fight with all orbs intact", "Pass wave 99 in Dominion", "Kill 99 enemies with level 5 fast blasts", "Kill 99 enemies with level 5 chain shots", "Kill 99 enemies with level 5 big shots", "Kill 99 enemies with level 5 beam blasts", "Defeat a boss wave in First Fight", "Defeat three boss waves in First Fight", "Defeat all the boss waves in First Fight", "Pass wave 99 in First Fight without building any ice turrets", "Lose all but the front orb after wave 33, in First Fight", "Use electroshock turrets to stun 250 Norbs at once", "Use barriers to stop 30 Norbs simultaneously", "Let a Norb live for 4 minutes, without losing an orb", "Achieve a score of one million points in either Gridlock or Orb central", "Unlock the Gridlock and Orb Central levels by passing wave 66 in Pincer or Breakout", "Kill the Ghosto boss during Hallowe'en"};
        field_c = 4;
    }
}
