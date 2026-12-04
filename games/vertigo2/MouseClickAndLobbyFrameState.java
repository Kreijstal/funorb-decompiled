/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseClickAndLobbyFrameState {
    static int field_c;
    static boolean[] field_d;
    static int field_b;
    static String field_a;

    final static void drawLobbyFrameAndPanels(int param0, boolean param1) {
        UiPanel stackIn_6_0 = null;
        boolean stackIn_7_1 = false;
        UiPanel stackIn_10_0 = null;
        boolean stackIn_11_1 = false;
        UiPanel stackIn_19_0 = null;
        boolean stackIn_20_1 = false;
        UiPanel stackIn_23_0 = null;
        boolean stackIn_24_1 = false;
        UiPanel stackIn_29_0 = null;
        boolean stackIn_30_1 = false;
        UiPanel stackIn_33_0 = null;
        boolean stackIn_34_1 = false;
        UiPanel stackIn_40_0 = null;
        boolean stackIn_41_1 = false;
        UiPanel stackIn_44_0 = null;
        boolean stackIn_45_1 = false;
        UiPanel stackIn_49_0 = null;
        boolean stackIn_50_1 = false;
        UiPanel stackIn_53_0 = null;
        boolean stackIn_54_1 = false;
        UiPanel stackIn_62_0 = null;
        boolean stackIn_63_1 = false;
        UiPanel stackIn_66_0 = null;
        boolean stackIn_67_1 = false;
        UiPanel stackIn_71_0 = null;
        boolean stackIn_72_1 = false;
        UiPanel stackIn_75_0 = null;
        boolean stackIn_76_1 = false;
        UiPanel stackIn_85_0 = null;
        boolean stackIn_86_1 = false;
        UiPanel stackIn_89_0 = null;
        boolean stackIn_90_1 = false;
        UiPanel stackIn_97_0 = null;
        boolean stackIn_98_1 = false;
        UiPanel stackIn_101_0 = null;
        boolean stackIn_102_1 = false;
        UiPanel stackIn_106_0 = null;
        boolean stackIn_107_1 = false;
        UiPanel stackIn_110_0 = null;
        boolean stackIn_111_1 = false;
        UiPanel stackIn_122_0 = null;
        boolean stackIn_123_1 = false;
        UiPanel stackIn_126_0 = null;
        boolean stackIn_127_1 = false;
        UiPanel stackIn_131_0 = null;
        boolean stackIn_132_1 = false;
        UiPanel stackIn_135_0 = null;
        boolean stackIn_136_1 = false;
        java.applet.Applet var3;
        HslAdjustmentTextureFilter.setClientRasterClip(0, SoftwareRasterizer.field_e + 640 >> 1, -640 + SoftwareRasterizer.field_e >> 1, -30486, SoftwareRasterizer.field_j);
        if (param0 == -7393) {
          if (ArchiveRequest.field_y <= 0) {
            if (!(0 >= NumericDateInputWidget.field_P) ||
              !(0 >= NineSliceFrame.field_b)) {
              if (null == IntrusiveNodeHashTable.field_g) {
                stackIn_122_0 = AccountNameAvailabilityValidator.field_o;
                stackIn_123_1 = (param1) && (!BufferedRandomAccessFile.field_g);
                ((UiPanel) (Object) stackIn_122_0).drawWidgetAtYOffset(stackIn_123_1, 0);
                stackIn_126_0 = LobbyTabLayout.field_c;
                stackIn_127_1 = (param1) && (!BufferedRandomAccessFile.field_g);
                ((UiPanel) (Object) stackIn_126_0).drawWidgetAtYOffset(stackIn_127_1, 0);
              } else {
                IntrusiveNodeHashTable.field_g.drawOpaque(AccountNameAvailabilityValidator.field_o.field_wb, 0);
                stackIn_131_0 = AccountNameAvailabilityValidator.field_o;
                stackIn_132_1 = (param1) && (!BufferedRandomAccessFile.field_g);
                ((UiPanel) (Object) stackIn_131_0).drawWidgetAtYOffset(stackIn_132_1, 0);
                stackIn_135_0 = LobbyTabLayout.field_c;
                stackIn_136_1 = (param1) && (!BufferedRandomAccessFile.field_g);
                ((UiPanel) (Object) stackIn_135_0).drawWidgetAtYOffset(stackIn_136_1, 0);
              }
            }
          } else {
            if (IntrusiveNodeHashTable.field_g != null) {
              IntrusiveNodeHashTable.field_g.drawOpaque(LobbyLayoutAndPacketState.field_h.field_wb, 0);
            }
            stackIn_85_0 = LobbyLayoutAndPacketState.field_h;
            stackIn_86_1 = (param1) && (!DisplayNameAndLobbySupport.field_c);
            ((UiPanel) (Object) stackIn_85_0).drawWidgetAtYOffset(stackIn_86_1, 0);
            stackIn_89_0 = QuickChatCategoryDefinition.field_A;
            stackIn_90_1 = (param1) && (!DisplayNameAndLobbySupport.field_c);
            ((UiPanel) (Object) stackIn_89_0).drawWidgetAtYOffset(stackIn_90_1, 0);
            if (0 >= NumericDateInputWidget.field_P &&
              0 >= NineSliceFrame.field_b) {
              LobbyAndRasterUtilities.restoreRasterState(-28558);
              return;
            }
            if (null == IntrusiveNodeHashTable.field_g) {
              stackIn_97_0 = AccountNameAvailabilityValidator.field_o;
              stackIn_98_1 = (param1) && (!BufferedRandomAccessFile.field_g);
              ((UiPanel) (Object) stackIn_97_0).drawWidgetAtYOffset(stackIn_98_1, 0);
              stackIn_101_0 = LobbyTabLayout.field_c;
              stackIn_102_1 = (param1) && (!BufferedRandomAccessFile.field_g);
              ((UiPanel) (Object) stackIn_101_0).drawWidgetAtYOffset(stackIn_102_1, 0);
            } else {
              IntrusiveNodeHashTable.field_g.drawOpaque(AccountNameAvailabilityValidator.field_o.field_wb, 0);
              stackIn_106_0 = AccountNameAvailabilityValidator.field_o;
              stackIn_107_1 = (param1) && (!BufferedRandomAccessFile.field_g);
              ((UiPanel) (Object) stackIn_106_0).drawWidgetAtYOffset(stackIn_107_1, 0);
              stackIn_110_0 = LobbyTabLayout.field_c;
              stackIn_111_1 = (param1) && (!BufferedRandomAccessFile.field_g);
              ((UiPanel) (Object) stackIn_110_0).drawWidgetAtYOffset(stackIn_111_1, 0);
            }
          }
          LobbyAndRasterUtilities.restoreRasterState(-28558);
          return;
        }
        var3 = (java.applet.Applet) null;
        MouseClickAndLobbyFrameState.readRememberedLoginMethod((byte) -91, (java.applet.Applet) null);
        if (ArchiveRequest.field_y > 0) {
          if (IntrusiveNodeHashTable.field_g == null) {
            stackIn_6_0 = LobbyLayoutAndPacketState.field_h;
            stackIn_7_1 = (param1) && (!DisplayNameAndLobbySupport.field_c);
            ((UiPanel) (Object) stackIn_6_0).drawWidgetAtYOffset(stackIn_7_1, 0);
            stackIn_10_0 = QuickChatCategoryDefinition.field_A;
            stackIn_11_1 = (param1) && (!DisplayNameAndLobbySupport.field_c);
            ((UiPanel) (Object) stackIn_10_0).drawWidgetAtYOffset(stackIn_11_1, 0);
            if (!(0 >= NumericDateInputWidget.field_P) ||
              !(0 >= NineSliceFrame.field_b)) {
              if (null != IntrusiveNodeHashTable.field_g) {
                IntrusiveNodeHashTable.field_g.drawOpaque(AccountNameAvailabilityValidator.field_o.field_wb, 0);
              }
              stackIn_19_0 = AccountNameAvailabilityValidator.field_o;
              stackIn_20_1 = (param1) && (!BufferedRandomAccessFile.field_g);
              ((UiPanel) (Object) stackIn_19_0).drawWidgetAtYOffset(stackIn_20_1, 0);
              stackIn_23_0 = LobbyTabLayout.field_c;
              stackIn_24_1 = (param1) && (!BufferedRandomAccessFile.field_g);
              ((UiPanel) (Object) stackIn_23_0).drawWidgetAtYOffset(stackIn_24_1, 0);
            }
            LobbyAndRasterUtilities.restoreRasterState(-28558);
            return;
          }
          IntrusiveNodeHashTable.field_g.drawOpaque(LobbyLayoutAndPacketState.field_h.field_wb, 0);
          stackIn_29_0 = LobbyLayoutAndPacketState.field_h;
          stackIn_30_1 = (param1) && (!DisplayNameAndLobbySupport.field_c);
          ((UiPanel) (Object) stackIn_29_0).drawWidgetAtYOffset(stackIn_30_1, 0);
          stackIn_33_0 = QuickChatCategoryDefinition.field_A;
          stackIn_34_1 = (param1) && (!DisplayNameAndLobbySupport.field_c);
          ((UiPanel) (Object) stackIn_33_0).drawWidgetAtYOffset(stackIn_34_1, 0);
        }
        if (0 < NumericDateInputWidget.field_P) {
          if (null == IntrusiveNodeHashTable.field_g) {
            stackIn_40_0 = AccountNameAvailabilityValidator.field_o;
            stackIn_41_1 = (param1) && (!BufferedRandomAccessFile.field_g);
            ((UiPanel) (Object) stackIn_40_0).drawWidgetAtYOffset(stackIn_41_1, 0);
            stackIn_44_0 = LobbyTabLayout.field_c;
            stackIn_45_1 = (param1) && (!BufferedRandomAccessFile.field_g);
            ((UiPanel) (Object) stackIn_44_0).drawWidgetAtYOffset(stackIn_45_1, 0);
          } else {
            IntrusiveNodeHashTable.field_g.drawOpaque(AccountNameAvailabilityValidator.field_o.field_wb, 0);
            stackIn_49_0 = AccountNameAvailabilityValidator.field_o;
            stackIn_50_1 = (param1) && (!BufferedRandomAccessFile.field_g);
            ((UiPanel) (Object) stackIn_49_0).drawWidgetAtYOffset(stackIn_50_1, 0);
            stackIn_53_0 = LobbyTabLayout.field_c;
            stackIn_54_1 = (param1) && (!BufferedRandomAccessFile.field_g);
            ((UiPanel) (Object) stackIn_53_0).drawWidgetAtYOffset(stackIn_54_1, 0);
          }
        } else {
          if (0 < NineSliceFrame.field_b) {
            if (null == IntrusiveNodeHashTable.field_g) {
              stackIn_62_0 = AccountNameAvailabilityValidator.field_o;
              stackIn_63_1 = (param1) && (!BufferedRandomAccessFile.field_g);
              ((UiPanel) (Object) stackIn_62_0).drawWidgetAtYOffset(stackIn_63_1, 0);
              stackIn_66_0 = LobbyTabLayout.field_c;
              stackIn_67_1 = (param1) && (!BufferedRandomAccessFile.field_g);
              ((UiPanel) (Object) stackIn_66_0).drawWidgetAtYOffset(stackIn_67_1, 0);
            } else {
              IntrusiveNodeHashTable.field_g.drawOpaque(AccountNameAvailabilityValidator.field_o.field_wb, 0);
              stackIn_71_0 = AccountNameAvailabilityValidator.field_o;
              stackIn_72_1 = (param1) && (!BufferedRandomAccessFile.field_g);
              ((UiPanel) (Object) stackIn_71_0).drawWidgetAtYOffset(stackIn_72_1, 0);
              stackIn_75_0 = LobbyTabLayout.field_c;
              stackIn_76_1 = (param1) && (!BufferedRandomAccessFile.field_g);
              ((UiPanel) (Object) stackIn_75_0).drawWidgetAtYOffset(stackIn_76_1, 0);
            }
          }
        }
        LobbyAndRasterUtilities.restoreRasterState(-28558);
        return;
    }

    final static SavedLoginMethod readRememberedLoginMethod(byte param0, java.applet.Applet param1) {
        int var4 = 0;
        String var2 = null;
        RuntimeException var2_ref = null;
        SavedLoginMethod[] var3 = null;
        SavedLoginMethod var5 = null;
        int var6 = 0;
        SavedLoginMethod stackIn_4_0 = null;
        SavedLoginMethod stackIn_12_0 = null;
        SavedLoginMethod stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = Vertigo2.field_L ? 1 : 0;
        try {
          var2 = TabbedWidgetPane.getCookieValue((byte) 70, "jagex-last-login-method", param1);
          if (var2 == null) {
            stackIn_4_0 = DisplayNameSelectionPanel.field_N;
            return stackIn_4_0;
          }
          var3 = AccountNameAndModeSupport.getSupportedLoginMethods(7554);
          if (param0 > -44) {
            MouseClickAndLobbyFrameState.clearStaticReferences(-115);
          }
          for (var4 = 0; var3.length > var4; var4++) {
            var5 = var3[var4];
            if (var5.matchesLoginMethod(31588, var2)) {
              stackIn_12_0 = var5;
              return stackIn_12_0;
            }
          }
          stackIn_15_0 = DisplayNameSelectionPanel.field_N;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_18_0 = var2_ref;
          stackIn_18_1 = new StringBuilder().append("kf.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 < 7) {
          return;
        }
        field_a = null;
        field_d = null;
    }

    static {
        field_c = 0;
        field_a = "There's a bomb block on this level. Standing on a bomb will destroy it and the eight blocks around it. (Don't worry, it doesn't hurt you.) Those pyramid-shaped blocks are barriers, which you cannot walk on or through. Rotate the camera - by pressing <img=14> and <img=15> (or <img=16> and <img=17>) - so you can see the bomb.";
    }
}
