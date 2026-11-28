/*
 * Decompiled by CFR-JS 0.4.0.
 */
class StartupAndLoginResources extends DualLinkNode {
    static RgbSprite field_m;
    static RgbSprite[] field_n;
    static String field_o;

    public static void clearAudioAndLoginSharedReferences(boolean param0) {
        field_o = null;
        field_n = null;
        field_m = null;
        if (param0) {
          StartupAndLoginResources.getPrefilledLoginName((byte) 32);
        }
    }

    final static void preloadLogoAudio(ResourceArchive param0, int param1) {
        VorbisSample var2 = null;
        try {
          if (param1 != -1) {
            ResourceArchive var3 = (ResourceArchive) null;
            StartupAndLoginResources.preloadLogoAudio((ResourceArchive) null, 94);
          }
          VorbisSample.decodeSetup(param0.getFileByName("headers.packvorbis", "", param1 - 72));
          var2 = VorbisSample.loadByName(param0, "jagex logo2.packvorbis", "");
          var2.decodeAllToPcm();
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "fd.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    StartupAndLoginResources() {
    }

    final static String getPrefilledLoginName(byte param0) {
        String var1 = "";
        if (param0 == 61) {
          if (null != LoginFormResources.field_c) {
            var1 = LoginFormResources.field_c.getAccountIdentifier(0);
          }
          if (var1.length() == 0) {
            var1 = DraggableWidgetContainer.getCachedAccountName(44);
          }
          if (var1.length() == 0) {
            var1 = ResizableModalDialog.field_H;
          }
          return var1;
        }
        field_o = (String) null;
        if (null != LoginFormResources.field_c) {
          var1 = LoginFormResources.field_c.getAccountIdentifier(0);
        }
        if (var1.length() == 0) {
          var1 = DraggableWidgetContainer.getCachedAccountName(44);
        }
        if (var1.length() == 0) {
          var1 = ResizableModalDialog.field_H;
        }
        return var1;
    }

    static {
        field_o = "Type your password again to make sure it's correct";
    }
}
