/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenFocusCanvas extends java.awt.Canvas implements java.awt.event.FocusListener {
    static RgbSprite field_a;
    volatile boolean focusLost;
    java.awt.Frame fullscreenFrame;

    public final void paint(java.awt.Graphics param0) {
    }

    final void exitFullscreen(PlatformTaskDispatcher param0, int param1) {
        try {
          if (param1 != 20401) {
            field_a = (RgbSprite) null;
          }
          AchievementUnlockRequest.exitFullscreenFrame(param0, this.fullscreenFrame, (byte) 52);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "vb.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final void update(java.awt.Graphics param0) {
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    final static ContactEntry findIgnoredContactByName(String param0, byte param1) {
        String var2 = null;
        int var3 = 0;
        ContactEntry var4 = null;
        String var5 = null;
        int var6 = 0;
        CharSequence var7 = null;
        CharSequence var8 = null;
        ContactEntry stackIn_14_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var6 = fleas.field_A ? 1 : 0;
        try {
          if (null == LoginCredentials.field_c) {
            return null;
          }
          var3 = -16 % ((param1 - 18) / 62);
          var7 = (CharSequence) ((Object) param0);
          var2 = AppletCookieSupport.normalizeAccountName(0, var7);
          if (var2 == null) {
            var2 = param0;
          }
          var4 = (ContactEntry) (LoginCredentials.field_c.findFirstByKey((long)var2.hashCode(), 16571));
          while (true) {
            if (var4 == null) {
              return null;
            }
            var8 = (CharSequence) ((Object) var4.field_jb);
            var5 = AppletCookieSupport.normalizeAccountName(102, var8);
            if (var5 == null) {
              var5 = var4.field_jb;
            }
            if (!var5.equals(var2)) {
              var4 = (ContactEntry) (LoginCredentials.field_c.findNextByKey(-113));
              continue;
            }
            break;
          }
          stackIn_14_0 = var4;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_19_0 = var2_ref;
          stackIn_19_1 = new StringBuilder().append("vb.B(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        try {
          this.focusLost = true;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "vb.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearSpriteLoaderReference(int param0) {
        field_a = null;
        if (param0 != -29039) {
          ResourceArchive var2 = (ResourceArchive) null;
          FullscreenFocusCanvas.loadFirstBitmapSpriteById(92, (ResourceArchive) null, -70, -1);
        }
    }

    final static RgbSprite loadFirstBitmapSpriteById(int param0, ResourceArchive param1, int param2, int param3) {
        RuntimeException var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > -21) {
            field_a = (RgbSprite) null;
          }
          if (DelayedInboundPacket.decodeSpriteSheetFromArchive(param1, -32180, param2, param3)) {
            return UiComponent.takeFirstDecodedRgbSprite(114);
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("vb.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    FullscreenFocusCanvas() {
    }

    static {
    }
}
