/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EventQueueAndGameDataSupport {
    static char[] field_c;
    static Sprite[] field_b;
    static MenuSelectionInput field_a;
    static AudioOutput field_d;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_c = null;
        field_b = null;
        if (param0 != 48) {
          return;
        }
        field_d = null;
    }

    final static void handleSavedDataResponse(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        ArchiveDataAndUnreadMessageState var4_ref_of = null;
        Object var5 = null;
        int var6 = 0;
        ScoreMilestoneState var8 = null;
        BitPacketBuffer var9 = null;
        byte[] var13 = null;
        var6 = StarCannon.field_A;
        try {
          if (param0 != -107) {
            return;
          }
          var9 = RichTextLayout.field_p;
          var2 = var9.readUnsignedByte(7909);
          if (var2 == 0) {
            var8 = (ScoreMilestoneState) (RichTextWidget.field_H.beginForward(-3905));
            if (var8 == null) {
              SignupAndLowGraphicsResources.closeGameSocket((byte) 27);
              return;
            }
            var4 = var9.readUnsignedByte(7909);
            if (var4 == 0) {
              var5 = null;
            } else {
              var13 = new byte[var4];
              var9.readBytes(var4, (byte) 88, var13, 0);
            }
            var9.position = var9.position + 4;
            if (!var9.verifyCrc32(0)) {
              SignupAndLowGraphicsResources.closeGameSocket((byte) 27);
              return;
            }
            var8.unlink(4);
          } else {
            if (1 == var2) {
              var3 = var9.readInt((byte) -91);
              var4_ref_of = (ArchiveDataAndUnreadMessageState) (FrameTimer.field_c.beginForward(-3905));
              while (var4_ref_of != null) {
                if (var4_ref_of.field_h != var3) {
                  var4_ref_of = (ArchiveDataAndUnreadMessageState) (FrameTimer.field_c.nextForward(-16913));
                  continue;
                }
                break;
              }
              if (var4_ref_of != null) {
                var4_ref_of.unlink(4);
                return;
              }
              SignupAndLowGraphicsResources.closeGameSocket((byte) 27);
              return;
            }
            ClientErrorReportingAndSignupText.reportClientError((Throwable) null, "A1: " + SocketConnector.formatIncomingPacketDiagnostic(-121), (byte) 74);
            SignupAndLowGraphicsResources.closeGameSocket((byte) 27);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "ea.B(" + param0 + ')');
        }
    }

    final static void showConnectionProgressDialog(int param0) {
        ArchiveProvider.field_b.closeAllDialogs(26756);
        if (null == GrowableIntArray.field_f) {
          GrowableIntArray.field_f = new ProgressDialog(ArchiveProvider.field_b, WidgetThemeAndAccountAlphabet.field_n);
        }
        ArchiveProvider.field_b.showDialog((byte) 81, (UiWidget) (GrowableIntArray.field_f));
        if (param0 > -19) {
          EventQueueAndGameDataSupport.clearStaticReferences((byte) -78);
        }
    }

    final static void writeRankingTableRequest(byte param0, PendingRankingTableRequest param1, int param2) {
        BitPacketBuffer var3 = null;
        try {
          if (param0 < 39) {
            field_b = (Sprite[]) null;
          }
          var3 = PlayfieldEffect.field_b;
          var3.writeCipheredByte((byte) 74, param2);
          var3.writeByte(5, -70);
          var3.writeByte(0, -120);
          var3.writeShort(param1.field_i, -306);
          var3.writeByte(param1.field_h, -50);
          var3.writeByte(param1.field_l, -80);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ea.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void postAwtWakeupEvent(Object param0, int param1, PlatformTaskDispatcher param2) {
        int var3_int = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        int var5 = 0;
        var5 = StarCannon.field_A;
        try {
          if (null == param2.field_w) {
            return;
          }
          var4 = -109 % ((param1 - 3) / 59);
          for (var3_int = 0; var3_int < 50; var3_int++) {
            if (param2.field_w.peekEvent() != null) {
              DebouncedFieldValidator.sleepMillis(-117, 1L);
              continue;
            }
            break;
          }
          try {
            if (param0 != null) {
              param2.field_w.postEvent((java.awt.AWTEvent) ((Object) new java.awt.event.ActionEvent(param0, 1001, "dummy")));
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_14_0 = var3_ref;
          stackIn_14_1 = new StringBuilder().append("ea.C(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    static {
        field_c = new char[]{(char)91, (char)93, (char)35};
        field_b = new Sprite[9];
    }
}
