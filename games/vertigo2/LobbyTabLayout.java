/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyTabLayout {
    static String field_f;
    static String field_a;
    static LoginMethodPreference field_e;
    TabbedWidgetPane field_b;
    static UiPanel field_c;
    static double field_g;
    static LevelSimulation field_d;

    final static LineTexturePrimitive decodeLinePrimitive(PacketBuffer param0, byte param1) {
        RuntimeException var2 = null;
        LineTexturePrimitive stackIn_2_0 = null;
        LineTexturePrimitive stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == 92) {
            stackIn_4_0 = new LineTexturePrimitive(param0.readSignedShort(2), param0.readSignedShort(2), param0.readSignedShort(2), param0.readSignedShort(2), param0.readUnsignedMedium(0), param0.readUnsignedByte(-11));
            return stackIn_4_0;
          }
          stackIn_2_0 = (LineTexturePrimitive) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("lb.A(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void dismissGameNoticeOverlay(int param0) {
        MandelbrotTextureFilter.field_z = false;
        if (param0 != 11141) {
          field_g = -0.2747850976542781;
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_f = null;
        field_d = null;
        field_c = null;
        field_a = null;
        if (param0 < -47) {
          field_e = null;
          return;
        }
        field_f = (String) null;
        field_e = null;
    }

    final void layoutLobbyTabsAndLists(int param0, int param1, int param2, int param3, int param4) {
        int var6 = 0;
        int var7 = 0;
        if (param1 == 14017) {
          var6 = 24;
          var7 = 5;
          this.field_b.setTabbedPaneBounds(var7, 12318, param3, param2, var6, param4, param0);
          IterableNodeHashTable.field_a.setBoundsAndResetScroll(94, EmailAndPasswordLoginRequest.field_g.field_Fb, Archive.field_f, 0, 0);
          LevelTile.field_q.setBoundsAndResetScroll(114, -4 + (-GrowableIntArray.field_k + EmailAndPasswordLoginRequest.field_g.field_Fb - 80), 18, Archive.field_f + 2, 0);
          DefaultTextWidgetRenderer.field_f.setBoundsAndResetScroll(param1 ^ 14013, 82 + GrowableIntArray.field_k, 18, 2 + Archive.field_f, -82 + (EmailAndPasswordLoginRequest.field_g.field_Fb - GrowableIntArray.field_k));
          ExternalTextureFilter.field_D.setSocialListBounds(-Archive.field_f + (EmailAndPasswordLoginRequest.field_g.field_db - 2 - 20), 20, EmailAndPasswordLoginRequest.field_g.field_Fb, 2, 1, 0, GrowableIntArray.field_k, 2 + Archive.field_f + 20);
          RadialSelectorWidget.field_O.layoutSocialListControls(GrowableIntArray.field_k, true, 2, 20);
          return;
        }
    }

    final static void clearSessionCookieAndReload(java.applet.Applet param0, byte param1) {
        if (param1 != 80) {
          return;
        }
        try {
          SpriteTextureMeshRenderer.writeAppletSessionCookie(param0, param1 ^ -2160, "");
          MusicTransitionSupport.reloadAppletPage(param0, param1 + 999920);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "lb.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    LobbyTabLayout(String param0, UiPanel param1) {
        String[] var3 = null;
        UiPanel[] var4 = null;
        try {
          var3 = new String[]{param0, QuickChatCategoryArchive.field_j, SocialListPane.field_Ib};
          var4 = new UiPanel[]{param1, EmailAndPasswordLoginRequest.field_g, (UiPanel) ((Object) RadialSelectorWidget.field_O)};
          this.field_b = new TabbedWidgetPane(0L, RectangleTexturePrimitive.field_m, var3, ArchiveProvider.field_d, var4, 0);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "lb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = "Invalid date";
        field_f = "Try changing the following settings:  ";
        field_e = new LoginMethodPreference(3);
        field_g = Math.atan2(1.0, 0.0);
        field_d = null;
    }
}
