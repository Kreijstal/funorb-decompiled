/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SocialListEntry extends InheritableRenderProperties {
    int field_mb;
    static boolean field_nb;
    static PacketBuffer field_jb;
    String field_kb;
    static ArchiveLoadProgress field_lb;
    String field_ob;
    static QuickChatCommandType field_pb;

    final static boolean hasReadyReflectionCheck(byte param0) {
        int var2 = 0;
        ReflectionCheck var1 = null;
        RuntimeException var1_ref = null;
        int var3 = 0;
        ReflectionCheck var4 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = Bounce.field_N;
        try {
          if (param0 != 102) {
            return false;
          }
          var4 = (ReflectionCheck) (ReflectionCheckQueue.field_c.beginForward((byte) -46));
          var1 = var4;
          if (var1 == null) {
            return false;
          }
          for (var2 = 0; var2 < var1.field_j; var2++) {
            if (null != var4.field_n[var2] &&
              var4.field_n[var2].status == 0) {
              return false;
            }
            if (null != var4.field_s[var2] &&
              var4.field_s[var2].status == 0) {
              return false;
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var1_ref), "fb.K(" + param0 + ')');
        }
    }

    public static void clearSocialListSharedReferences(int param0) {
        field_jb = null;
        if (param0 != 4) {
          java.awt.Component var2 = (java.awt.Component) null;
          SocialListEntry.attachMouseListeners((java.awt.Component) null, (byte) 105);
        }
        field_pb = null;
        field_lb = null;
    }

    final static void attachMouseListeners(java.awt.Component param0, byte param1) {
        try {
          if (param1 >= -26) {
            SocialListEntry.clearSocialListSharedReferences(35);
          }
          param0.addMouseListener(EmailFormatValidator.field_o);
          param0.addMouseMotionListener(EmailFormatValidator.field_o);
          param0.addFocusListener(EmailFormatValidator.field_o);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "fb.J(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    SocialListEntry() {
        super(0L, (InheritableRenderProperties) null);
    }

    final static String formatArchiveLoadingMessage(byte param0, String param1, String param2, ResourceArchive param3, String param4) {
        RuntimeException var5 = null;
        String stackIn_5_0 = null;
        String stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 >= -7) {
            SocialListEntry.clearSocialListSharedReferences(2);
          }
          if (!param3.ensureIndexLoaded(102)) {
            stackIn_5_0 = (String) (param1);
            return stackIn_5_0;
          }
          stackIn_7_0 = param2 + " - " + param3.getGroupLoadPercentByName(param4, (byte) -100) + "%";
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("fb.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param4 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    static {
        field_nb = false;
        field_pb = new QuickChatCommandType(2, 4, 4, 0);
    }
}
