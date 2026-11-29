/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenAndPlanetResources {
    static String field_c;
    static Sprite[] field_e;
    static String[] field_b;
    static String[] field_d;
    static int field_a;

    final static void loadMembershipOfferParameters(int param0, int param1, String[] param2, boolean param3, int param4, java.applet.Applet param5) {
        int var7 = 0;
        String var6 = null;
        int var8 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6_ref = null;
        var8 = SolKnight.field_L ? 1 : 0;
        try {
          NodeHashTableIterator.field_c = param5.getParameter("overxgames");
          if (NodeHashTableIterator.field_c == null) {
            NodeHashTableIterator.field_c = "0";
          }
          AccountServiceAndBytePoolSupport.field_b = param5.getParameter("overxachievements");
          if (AccountServiceAndBytePoolSupport.field_b == null) {
            AccountServiceAndBytePoolSupport.field_b = "0";
          }
          var6 = param5.getParameter("currency");
          if (var6 == null) {
            InsetInputFieldRenderer.field_q = 2;
          } else {
            if (!DualLinkNode.isDecimalInteger(30418, (CharSequence) ((Object) var6))) {
              InsetInputFieldRenderer.field_q = 2;
            } else {
              InsetInputFieldRenderer.field_q = UsernameLoginCredentials.parseSignedDecimalInt((CharSequence) ((Object) var6), 6054);
            }
          }
          Asteroid.field_f = param1;
          OutgoingPacketAndAccountPromptState.field_a = param0;
          SocketArchiveNetworkClient.field_o = param4;
          IntrusiveNodeHashTable.field_e = new Sprite[param2.length];
          if (!param3) {
            field_d = (String[]) null;
          }
          for (var7 = 0; param2.length > var7; var7++) {
            IntrusiveNodeHashTable.field_e[var7] = new Sprite(317, 34);
          }
          QuickChatPhraseDefinition.field_s = param2;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_21_0 = var6_ref;
          stackIn_21_1 = new StringBuilder().append("ak.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 3327) {
          return;
        }
        field_c = null;
        field_d = null;
        field_e = null;
        field_b = null;
    }

    final static boolean hasActiveGameConnection(int param0) {
        if (param0 != 60) {
          java.applet.Applet var2 = (java.applet.Applet) null;
          FullscreenAndPlanetResources.loadMembershipOfferParameters(-96, -50, (String[]) null, true, -119, (java.applet.Applet) null);
          if (null == MouseWheelInput.field_d) {
            return false;
          }
          if (AccountRequestState.field_e.permitsGameConnection(80)) {
            return true;
          }
          return false;
        }
        if (null == MouseWheelInput.field_d) {
          return false;
        }
        if (AccountRequestState.field_e.permitsGameConnection(80)) {
          return true;
        }
        return false;
    }

    final static int getCommonUiLoadPercent(boolean param0) {
        if (RichTextWidget.field_R < 2) {
          return 0;
        }
        if (0 == MenuScreensAndTextLoading.field_b) {
          if (!MusicPatchPcmStream.field_o.ensureIndexLoaded((byte) -121)) {
            return 20;
          }
          if (!MusicPatchPcmStream.field_o.tryLoadGroupByName(2, "commonui")) {
            return 40;
          }
          if (!DelegatingCanvas.field_c.ensureIndexLoaded((byte) -121)) {
            return 50;
          }
          if (!DelegatingCanvas.field_c.tryLoadGroupByName(2, "commonui")) {
            return 60;
          }
          if (!AccountCreationResultPanel.field_ub.ensureIndexLoaded((byte) -121)) {
            return 70;
          }
          if (!AccountCreationResultPanel.field_ub.tryLoadAllGroups(true)) {
            return 80;
          }
        } else {
          if (null != DefaultTextWidgetRenderer.field_c) {
            if (!DefaultTextWidgetRenderer.field_c.ensureIndexLoaded((byte) -121)) {
              return 14;
            }
            if (!DefaultTextWidgetRenderer.field_c.hasGroupName(82, "")) {
              return 29;
            }
            if (!DefaultTextWidgetRenderer.field_c.tryLoadGroupByName(2, "")) {
              return 29;
            }
          }
          if (!MusicPatchPcmStream.field_o.ensureIndexLoaded((byte) -121)) {
            return 43;
          }
          if (!MusicPatchPcmStream.field_o.tryLoadGroupByName(2, "commonui")) {
            return 57;
          }
          if (!DelegatingCanvas.field_c.ensureIndexLoaded((byte) -121)) {
            return 71;
          }
          if (!DelegatingCanvas.field_c.tryLoadGroupByName(2, "commonui")) {
            return 80;
          }
          if (!AccountCreationResultPanel.field_ub.ensureIndexLoaded((byte) -121)) {
            return 82;
          }
          if (!AccountCreationResultPanel.field_ub.tryLoadAllGroups(param0)) {
            return 86;
          }
        }
        if (param0) {
          return 100;
        }
        field_a = -19;
        return 100;
    }

    static {
        field_c = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled.";
        field_d = new String[]{"Showing by rating", "Showing by win percentage"};
    }
}
