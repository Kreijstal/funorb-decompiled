/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AppletNavigationSupport {
    static int field_a;

    final static void updateBrowserNavigationLinks(byte param0, java.applet.Applet param1) {
        try {
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          RuntimeException var2_ref = null;
          String var3 = null;
          BitPacketBuffer var4 = null;
          java.net.URL var5 = null;
          try {
            if (param0 != -101) {
              var4 = (BitPacketBuffer) null;
              AppletNavigationSupport.readBooleanBit((BitPacketBuffer) null, false);
            }
            try {
              var5 = param1.getCodeBase();
              var3 = CommonInterfaceResources.applyAppletContextToNavigationUrl(var5, param1, 4767999).getFile();
              JavaScriptBridge.callWithArguments(param1, -11455, new Object[]{"home", var3 + "home.ws"}, "updatelinks");
              JavaScriptBridge.callWithArguments(param1, -11455, new Object[]{"gamelist", var3 + "togamelist.ws"}, "updatelinks");
              JavaScriptBridge.callWithArguments(param1, -11455, new Object[]{"serverlist", var3 + "toserverlist.ws"}, "updatelinks");
              JavaScriptBridge.callWithArguments(param1, -11455, new Object[]{"options", var3 + "options.ws"}, "updatelinks");
              JavaScriptBridge.callWithArguments(param1, param0 ^ 11482, new Object[]{"terms", var3 + "terms.ws"}, "updatelinks");
              JavaScriptBridge.callWithArguments(param1, -11455, new Object[]{"privacy", var3 + "privacy.ws"}, "updatelinks");
              return;
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = decompiledCaughtException;
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref;
            stackIn_8_1 = new StringBuilder().append("ti.C(").append(param0).append(',');
            if (param1 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void initializeMembershipOfferSelection(boolean param0, int param1) {
        MatchingFieldValidator.field_w = 0;
        MusicPatch.field_k = param1;
        InterfaceThemeAndRosterSupport.field_b = StrongCacheEntry.field_F;
        ModalDialogHost.field_L = 0;
        ArchiveRequest.field_w = new MenuSelectionInput(2);
        ArchiveRequest.field_w.initializeSelection(-1, DelegatingCanvas.findMembershipButtonAtPoint(ClientPreferencesSupport.field_g, -13412, ParticleTrail.field_c), param0, -76);
    }

    final static boolean readBooleanBit(BitPacketBuffer param0, boolean param1) {
        RuntimeException var2 = null;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            field_a = -91;
          }
          stackIn_5_0 = (param0.readBits(1, (byte) 98) == 1);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("ti.A(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
    }
}
