/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelegatingCanvas extends java.awt.Canvas {
    private java.awt.Component delegateComponent;
    static int field_b;
    static IntrusiveDeque field_f;
    static String field_e;
    static int[] field_d;
    static String field_a;

    DelegatingCanvas(java.awt.Component param0) {
        try {
          this.delegateComponent = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "hi.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void decodeIndexedSpriteSheet(byte[] param0, int param1) {
        byte dupTemp$1 = 0;
        byte dupTemp$0 = 0;
        int stackIn_30_0 = 0;
        int stackIn_31_1 = 0;
        int stackIn_46_0 = 0;
        int stackIn_47_1 = 0;
        RuntimeException stackIn_53_0 = null;
        StringBuilder stackIn_53_1 = null;
        String stackIn_54_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        byte[] var8 = null;
        byte[] var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        PacketBuffer var16 = null;
        PacketBuffer var17 = null;
        byte[] var18 = null;
        byte[] var19 = null;
        byte[] var20 = null;
        byte[] var21 = null;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var4Lifetime5;
        var15 = StarCannon.field_A;
        try {
          var16 = new PacketBuffer(param0);
          var17 = var16;
          var17.position = -2 + param0.length;
          AccountTextComparisonAndLayout.field_b = var17.readUnsignedShort(-1174051992);
          ClientErrorReportingAndSignupText.field_a = new boolean[AccountTextComparisonAndLayout.field_b];
          CheckBoxWidget.field_C = new int[AccountTextComparisonAndLayout.field_b];
          AsyncUrlDownload.field_d = new int[AccountTextComparisonAndLayout.field_b];
          PowerOrbAndMembershipResources.field_d = new byte[AccountTextComparisonAndLayout.field_b][];
          FullscreenAndMenuSpriteState.field_c = new byte[AccountTextComparisonAndLayout.field_b][];
          ModalDialog.field_H = new int[AccountTextComparisonAndLayout.field_b];
          DialogFrameAndLogoTiming.field_d = new int[AccountTextComparisonAndLayout.field_b];
          var17.position = -(AccountTextComparisonAndLayout.field_b * 8) + (-7 + param0.length);
          BufferedRandomAccessFile.field_m = var17.readUnsignedShort(-1174051992);
          SpriteButtonRenderer.field_w = var17.readUnsignedShort(-1174051992);
          var3 = 1 + (255 & var17.readUnsignedByte(7909));
          for (var4 = 0; AccountTextComparisonAndLayout.field_b > var4; var4++) {
            DialogFrameAndLogoTiming.field_d[var4] = var16.readUnsignedShort(param1 - 1174051992);
          }
          for (var4Lifetime1 = 0; AccountTextComparisonAndLayout.field_b > var4Lifetime1; var4Lifetime1++) {
            ModalDialog.field_H[var4Lifetime1] = var17.readUnsignedShort(-1174051992);
          }
          for (var4Lifetime2 = 0; AccountTextComparisonAndLayout.field_b > var4Lifetime2; var4Lifetime2++) {
            AsyncUrlDownload.field_d[var4Lifetime2] = var17.readUnsignedShort(-1174051992);
          }
          for (var4Lifetime3 = 0; AccountTextComparisonAndLayout.field_b > var4Lifetime3; var4Lifetime3++) {
            CheckBoxWidget.field_C[var4Lifetime3] = var17.readUnsignedShort(-1174051992);
          }
          var17.position = -((-1 + var3) * 3) + (-7 + param0.length) - 8 * AccountTextComparisonAndLayout.field_b;
          ArchiveDataAndUnreadMessageState.field_g = new int[var3];
          for (var4Lifetime4 = 1; var3 > var4Lifetime4; var4Lifetime4++) {
            ArchiveDataAndUnreadMessageState.field_g[var4Lifetime4] = var17.readUnsignedMedium(-115);
            if (ArchiveDataAndUnreadMessageState.field_g[var4Lifetime4] == 0) {
              ArchiveDataAndUnreadMessageState.field_g[var4Lifetime4] = 1;
            }
          }
          var17.position = 0;
          for (var4Lifetime5 = param1; var4Lifetime5 < AccountTextComparisonAndLayout.field_b; var4Lifetime5++) {
            var5 = AsyncUrlDownload.field_d[var4Lifetime5];
            var6 = CheckBoxWidget.field_C[var4Lifetime5];
            var7 = var5 * var6;
            var20 = new byte[var7];
            var18 = var20;
            var8 = var18;
            FullscreenAndMenuSpriteState.field_c[var4Lifetime5] = var20;
            var21 = new byte[var7];
            var19 = var21;
            var9 = var19;
            PowerOrbAndMembershipResources.field_d[var4Lifetime5] = var21;
            var10 = 0;
            var11 = var17.readUnsignedByte(7909);
            if ((1 & var11) == 0) {
              for (var12 = 0; var12 < var7; var12++) {
                var8[var12] = var17.readByte(false);
              }
              if ((2 & var11) != 0) {
                for (var12 = 0; var12 < var7; var12++) {
                  dupTemp$1 = var17.readByte(false);
                  var9[var12] = dupTemp$1;
                  var13 = dupTemp$1;
                  stackIn_30_0 = var10;
                  if (var13 == -1) {
                    stackIn_31_1 = 0;
                  } else {
                    stackIn_31_1 = 1;
                  }
                  var10 = stackIn_30_0 | stackIn_31_1;
                }
              }
            } else {
              for (var12 = 0; var5 > var12; var12++) {
                for (var13 = 0; var6 > var13; var13++) {
                  var8[var13 * var5 + var12] = var17.readByte(false);
                }
              }
              if ((2 & var11) != 0) {
                for (var12 = 0; var12 < var5; var12++) {
                  for (var13 = 0; var6 > var13; var13++) {
                    dupTemp$0 = var17.readByte(false);
                    var9[var5 * var13 + var12] = dupTemp$0;
                    var14 = dupTemp$0;
                    stackIn_46_0 = var10;
                    if (var14 == -1) {
                      stackIn_47_1 = 0;
                    } else {
                      stackIn_47_1 = 1;
                    }
                    var10 = stackIn_46_0 | stackIn_47_1;
                  }
                }
              }
            }
            ClientErrorReportingAndSignupText.field_a[var4Lifetime5] = var10 != 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_53_0 = var2;
          stackIn_53_1 = new StringBuilder().append("hi.C(");
          if (param0 == null) {
            stackIn_54_2 = "null";
          } else {
            stackIn_54_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_53_0), ((StringBuilder) (Object) stackIn_53_1).append(stackIn_54_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_f = null;
        field_a = null;
        if (param0 != 56) {
          return;
        }
        field_e = null;
        field_d = null;
    }

    public final void paint(java.awt.Graphics param0) {
        try {
          this.delegateComponent.paint(param0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "hi.paint(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void update(java.awt.Graphics param0) {
        try {
          this.delegateComponent.update(param0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "hi.update(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void writeAppletSessionCookie(int param0, String param1, java.applet.Applet param2) {
        try {
          String var3 = null;
          String var4 = null;
          String var5 = null;
          try {
            DequeWidgetContainer.field_v = param1;
            try {
              var3 = param2.getParameter("cookieprefix");
              var4 = param2.getParameter("cookiehost");
              var5 = var3 + "session=" + param1 + "; version=1; path=/; domain=" + var4;
              if (param0 == param1.length()) {
                var5 = var5 + "; Expires=Thu, 01-Jan-1970 00:00:00 GMT; Max-Age=0";
              }
              JavaScriptBridge.evaluate("document.cookie=\"" + var5 + "\"", param2, 790);
            } catch (Throwable throwable) {
            }
            RegistrationAndArchiveErrorText.updateBrowserNavigationLinks(816415832, param2);
          } catch (RuntimeException runtimeException) {
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "hi.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_f = new IntrusiveDeque();
        field_e = "Email address is unavailable";
        field_d = new int[8192];
        field_a = null;
    }
}
