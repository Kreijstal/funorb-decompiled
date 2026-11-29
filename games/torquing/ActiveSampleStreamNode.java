/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ActiveSampleStreamNode extends IntrusiveNode {
    static int field_l;
    static QuickChatParameterKind field_k;
    PcmSampleStream field_j;
    static double field_m;

    final static void compactMeshFaceBuckets(int param0) {
        int var1_int = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var4 = Torquing.field_u;
        try {
          var1_int = ConstantMonochromeTextureOperation.field_v[0];
          var2 = 1;
          if (param0 != 1559487076) {
            field_l = -52;
          }
          while (var2 < ConstantMonochromeTextureOperation.field_v.length) {
            var3 = ConstantMonochromeTextureOperation.field_v[var2];
            ArrayBlockSupport.copyIntRange(ProgressMessageDialog.field_bb, var2 << 4, ProgressMessageDialog.field_bb, var1_int, var3);
            var1_int = var1_int + var3;
            var2++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var1), "mc.B(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_k = null;
        if (param0 == 5) {
          return;
        }
        ActiveSampleStreamNode.clearStaticReferences(-58);
    }

    final static void sendHighscoreTableRequest(byte param0, int param1, HighscoreTableRequest param2) {
        IsaacPacketBuffer var3 = null;
        try {
          if (param0 != 85) {
            ActiveSampleStreamNode.clearStaticReferences(95);
          }
          var3 = OutgoingPacketState.field_d;
          var3.writeCipheredOpcode(-71, param1);
          var3.writeByte(90, 5);
          var3.writeByte(90, 0);
          var3.writeShort(param2.field_s, 93);
          var3.writeByte(90, param2.field_q);
          var3.writeByte(90, param2.field_o);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "mc.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean hasAppletStartupMarker(int param0) {
        if (param0 <= 115) {
          field_k = (QuickChatParameterKind) null;
          return ActiveSampleStreamNode.isAppletStartupMarkerSet(2126, AppletContextSupport.getCurrentApplet(9));
        }
        return ActiveSampleStreamNode.isAppletStartupMarkerSet(2126, AppletContextSupport.getCurrentApplet(9));
    }

    private final static boolean isAppletStartupMarkerSet(int param0, java.applet.Applet param1) {
        try {
          int var5 = 0;
          String var2 = null;
          String var3 = null;
          String[] var4 = null;
          int var6 = 0;
          int var7 = 0;
          boolean stackIn_20_0 = false;
          RuntimeException stackIn_23_0 = null;
          StringBuilder stackIn_23_1 = null;
          String stackIn_24_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2_ref = null;
          RuntimeException var2_ref2 = null;
          var7 = Torquing.field_u;
          try {
            if (FloatingLevelText.field_p) {
              return true;
            }
            try {
              var2 = "tuhstatbut";
              if (param0 != 2126) {
                return false;
              }
              var3 = (String) (JavaScriptBridge.callWithoutArguments(param1, (byte) -85, "getcookies"));
              var4 = ToneCurveTextureOperation.splitStringOnCharacter(';', var3, 0);
              for (var5 = 0; var4.length > var5; var5++) {
                var6 = var4[var5].indexOf('=');
                if (var6 >= 0 &&
                  var4[var5].substring(0, var6).trim().equals(var2)) {
                  return true;
                }
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = decompiledCaughtException;
            }
            stackIn_20_0 = (null != param1.getParameter("tuhstatbut"));
            return stackIn_20_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_23_0 = var2_ref2;
            stackIn_23_1 = new StringBuilder().append("mc.C(").append(param0).append(',');
            if (param1 == null) {
              stackIn_24_2 = "null";
            } else {
              stackIn_24_2 = "{...}";
            }
            throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    ActiveSampleStreamNode(PcmSampleStream param0) {
        try {
          this.field_j = param0;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "mc.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_k = new QuickChatParameterKind(7, 0, 1, 1);
    }
}
