/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChessBoardAndScoreSupport {
    static LogoMaterialRecord[] field_e;
    static int field_d;
    static MeshData field_a;
    static int field_b;
    static String field_c;

    final static boolean isLobbyConnectionReady(int param0) {
        java.applet.Applet var2;
        boolean stackIn_6_0 = false;
        if (param0 > -40) {
          var2 = (java.applet.Applet) null;
          ChessBoardAndScoreSupport.readSavedAppletSettings((java.applet.Applet) null, (byte) 61);
        }
        stackIn_6_0 = (null != ArchiveIndex.field_a) && (ConnectionStageAndAccountUiSupport.field_f.canCommunicate((byte) -121));
        return stackIn_6_0;
    }

    final static String readSavedAppletSettings(java.applet.Applet param0, byte param1) {
        try {
          int var6 = 0;
          String var3 = null;
          String var4 = null;
          String[] var5 = null;
          int var7 = 0;
          int var8 = 0;
          String var9 = null;
          String stackIn_3_0 = null;
          String stackIn_10_0 = null;
          String stackIn_17_0 = null;
          RuntimeException stackIn_20_0 = null;
          StringBuilder stackIn_20_1 = null;
          String stackIn_21_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          RuntimeException var2_ref = null;
          var8 = Chess.field_G;
          try {
            try {
              var9 = param0.getParameter("cookieprefix");
              var3 = var9 + "settings";
              var4 = (String) (JavaScriptBridge.callWithoutArguments(true, "getcookies", param0));
              if (param1 != 87) {
                stackIn_3_0 = (String) null;
                return stackIn_3_0;
              }
              var5 = PasswordValidationSupport.splitOnCharacter((byte) -118, ';', var4);
              for (var6 = 0; var6 < var5.length; var6++) {
                var7 = var5[var6].indexOf('=');
                if (var7 >= 0 &&
                  var5[var6].substring(0, var7).trim().equals(var3)) {
                  stackIn_10_0 = var5[var6].substring(1 + var7).trim();
                  return stackIn_10_0;
                }
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = decompiledCaughtException;
            }
            if (HorizontalSpriteSlider.field_p == null) {
              return param0.getParameter("settings");
            }
            stackIn_17_0 = HorizontalSpriteSlider.field_p;
            return stackIn_17_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_20_0 = var2_ref;
            stackIn_20_1 = new StringBuilder().append("m.C(");
            if (param0 == null) {
              stackIn_21_2 = "null";
            } else {
              stackIn_21_2 = "{...}";
            }
            throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        if (param0) {
          field_a = (MeshData) null;
        }
        field_c = null;
        field_e = null;
    }

    final static void resendPendingProgressRequests(int param0, int param1) {
        int var3 = 0;
        PendingProgressSubmission var4 = null;
        PendingProgressQuery var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = Chess.field_G;
        try {
          if (param1 != 0) {
            field_a = (MeshData) null;
          }
          var4 = (PendingProgressSubmission) (GameAppletShell.field_j.beginBackward(param1 - 18110));
          while (var4 != null) {
            ArrayWidgetContainer.writeProgressSubmissionPacket(var4, (byte) 46, param0);
            var4 = (PendingProgressSubmission) (GameAppletShell.field_j.nextBackward((byte) -92));
          }
          var5 = (PendingProgressQuery) (ContactListRow.field_Nb.beginBackward(param1 ^ -18110));
          while (var5 != null) {
            BirthDateValidator.writeProgressQueryPacket(param1 - 1281, var5, param0);
            var5 = (PendingProgressQuery) (ContactListRow.field_Nb.nextBackward((byte) -111));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var2), "m.B(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_c = "Please wait...";
    }
}
