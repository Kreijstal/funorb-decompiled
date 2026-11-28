/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class tb {
    static int field_a;
    static BitmapFont field_c;
    static Sprite field_e;
    static int[] field_d;
    static Sprite[] field_b;

    final static void a(LoginCredentials param0, int param1, boolean param2, boolean param3, int param4) {
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        String var7 = null;
        LoginCredentials var8 = null;
        try {
          mf.field_c[0] = d.field_c.nextInt();
          mf.field_c[1] = d.field_c.nextInt();
          mf.field_c[3] = (int)MenuPageLayouts.field_g;
          mf.field_c[2] = (int)(MenuPageLayouts.field_g >> 32);
          d.field_d.position = 0;
          d.field_d.writeInt(-96, mf.field_c[0]);
          d.field_d.writeInt(-124, mf.field_c[1]);
          d.field_d.writeInt(-105, mf.field_c[2]);
          d.field_d.writeInt(-103, mf.field_c[3]);
          AppletSessionCookieWriter.appendCachedClientSeed(d.field_d, true);
          d.field_d.writeShort(param1, -159688920);
          param0.writeCredentials((byte) -115, d.field_d);
          LoginPanel.field_D.position = 0;
          if (param3) {
            LoginPanel.field_D.writeByte(6389, 18);
          } else {
            LoginPanel.field_D.writeByte(6389, 16);
          }
          LoginPanel.field_D.position = LoginPanel.field_D.position + 2;
          var5_int = LoginPanel.field_D.position;
          LoginPanel.field_D.writeInt(-102, DiskArchiveRequest.field_w);
          LoginPanel.field_D.writeLong(1908720528, AsyncUrlDownload.field_k);
          var6 = 0;
          if (MidiNoteMask.field_g) {
            var6 = var6 | 1;
          }
          if (MusicPatchNode.field_D) {
            var6 = var6 | 4;
          }
          if (param2) {
            var6 = var6 | 8;
          }
          if (null != SoftwareMesh.field_I) {
            var6 = var6 | 16;
          }
          if (param4 < 25) {
            var8 = (LoginCredentials) null;
            tb.a((LoginCredentials) null, -124, true, true, 31);
          }
          LoginPanel.field_D.writeByte(6389, var6);
          var7 = wk.readSavedAppletSettings(AppletHostLookup.getActiveApplet(99), (byte) -45);
          if (var7 == null) {
            var7 = "";
          }
          LoginPanel.field_D.writeString(-116, var7);
          if (SoftwareMesh.field_I != null) {
            LoginPanel.field_D.writePrefixedString(SoftwareMesh.field_I, 127);
          }
          WidgetStyleDefinition.writeEncryptedLoginPayload(kb.field_p, EmailValidationError.field_f, LoginPanel.field_D, (byte) -116, d.field_d);
          LoginPanel.field_D.backpatchShortLength(-120, LoginPanel.field_D.position - var5_int);
          rb.flushGamePacketBuffer(-1, -377);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_25_0 = var5;
          stackIn_25_1 = new StringBuilder().append("tb.A(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_e = null;
        field_d = null;
        field_c = null;
        if (!param0) {
          return;
        }
        field_b = null;
    }

    final static void setAppletStartupMarker(java.applet.Applet param0, boolean param1) {
        String var2 = null;
        String var3 = null;
        long var4 = 0L;
        try {
          IntrusiveNodeHashTable.field_c = param1;
          var2 = "tuhstatbut";
          var3 = "rvnadlm";
          var4 = -1L;
          ClientConnectionState.writeBrowserCookie(0, var4, var2, var3, param0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "tb.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
    }
}
