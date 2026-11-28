/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SocialListLookup {
    static int[] field_b;
    static int field_a;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != 8192) {
          field_b = (int[]) null;
        }
    }

    final static void clearAppletSession(int param0, java.applet.Applet param1) {
        try {
          if (param0 != 8192) {
            field_b = (int[]) null;
          }
          LoginMethodPreference.updateSessionCookie("", param1, (byte) 43);
          FullscreenNoticeType.reloadAppletPage(0, param1);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "fl.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static SocialListEntry findSocialListEntryByDisplayName(byte param0, String param1) {
        String var2 = null;
        SocialListEntry var3 = null;
        String var4 = null;
        int var5 = 0;
        CharSequence var6 = null;
        CharSequence var7 = null;
        Object stackIn_3_0 = null;
        SocialListEntry stackIn_16_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var5 = Bounce.field_N;
        try {
          if (ProxyAuthenticationRequiredException.field_b == null) {
            stackIn_3_0 = null;
            return (SocialListEntry) (stackIn_3_0);
          }
          if (param0 > -124) {
            field_b = (int[]) null;
          }
          var6 = (CharSequence) ((Object) param1);
          var2 = CachedArchiveSource.normalizeDisplayName(var6, 0);
          if (var2 == null) {
            var2 = param1;
          }
          var3 = (SocialListEntry) (ProxyAuthenticationRequiredException.field_b.get((long)var2.hashCode(), 0));
          while (var3 != null) {
            var7 = (CharSequence) ((Object) var3.field_ob);
            var4 = CachedArchiveSource.normalizeDisplayName(var7, 0);
            if (var4 == null) {
              var4 = var3.field_ob;
            }
            if (var4.equals(var2)) {
              stackIn_16_0 = var3;
              return stackIn_16_0;
            }
            var3 = (SocialListEntry) (ProxyAuthenticationRequiredException.field_b.getNextWithSameKey(0));
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_21_0 = var2_ref;
          stackIn_21_1 = new StringBuilder().append("fl.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final static RgbSprite[] loadRgbSprites(int param0, int param1, ResourceArchive param2, int param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = 19 / ((65 - param0) / 57);
          if (ClientResourceDecoders.loadIndexedSpriteSheet(param2, false, param1, param3)) {
            return ClientConnectionSupport.createRgbSpritesFromDecodedSheet(true);
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("fl.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_b = new int[8192];
        field_a = 500;
    }
}
