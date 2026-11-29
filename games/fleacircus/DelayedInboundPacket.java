/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelayedInboundPacket extends IntrusiveNode {
    static int field_l;
    byte[] field_r;
    static RgbSprite field_i;
    static String field_m;
    long field_q;
    int field_n;
    static String field_p;
    static String field_j;
    static PcmSample field_o;
    static boolean field_k;

    final static void handleLoginFlagClearPacket(int param0) {
        DialControlPainter.field_i = false;
        if (param0 != -17288) {
          field_k = true;
          AccountRequestState.field_a.readUnsignedByte(false);
          return;
        }
        AccountRequestState.field_a.readUnsignedByte(false);
    }

    public static void clearStaticReferences(boolean param0) {
        field_p = null;
        field_m = null;
        field_i = null;
        field_o = null;
        if (param0) {
          return;
        }
        field_j = null;
    }

    DelayedInboundPacket(long param0, int param1, byte[] param2) {
        try {
          this.field_n = param1;
          this.field_r = param2;
          this.field_q = param0;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ha.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean decodeSpriteSheetFromArchive(ResourceArchive param0, int param1, int param2, int param3) {
        byte[] var4 = null;
        RuntimeException var4_ref = null;
        ResourceArchive var5 = null;
        byte[] var6 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -32180) {
            var5 = (ResourceArchive) null;
            DelayedInboundPacket.decodeSpriteSheetFromArchive((ResourceArchive) null, -106, -37, 82);
          }
          var6 = param0.getFile(param2, (byte) 120, param3);
          var4 = var6;
          if (var6 == null) {
            return false;
          }
          SpriteSheetDecoder.decodeIndexedSpriteSheet(var6, (byte) -91);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_10_0 = var4_ref;
          stackIn_10_1 = new StringBuilder().append("ha.B(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static AccountServiceResult createAccountSuggestionsResult(String[] args, int param1) {
        AccountServiceResult var2 = null;
        RuntimeException var2_ref = null;
        AccountServiceResult stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -21916) {
            DelayedInboundPacket.clearStaticReferences(false);
          }
          var2 = new AccountServiceResult(false);
          var2.suggestions = args;
          stackIn_3_0 = var2;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("ha.C(");
          if (args == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void openServerListPage(java.applet.Applet param0, int param1) {
        try {
          java.net.URL var2 = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              var2 = new java.net.URL(param0.getCodeBase(), "toserverlist.ws");
              if (param1 != 7152) {
                field_p = (String) null;
              }
              param0.getAppletContext().showDocument(MarkerSliderPainter.applySessionOverridesToUrl(param0, var2, -5441), "_top");
              return;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("ha.A(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_p = "Block: ";
        field_m = "Names cannot start or end with space or underscore";
        field_j = "Email is valid";
    }
}
