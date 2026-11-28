/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ContentTransitionPhase {
    static int field_c;
    static LeaderboardSubmission field_a;
    static String field_b;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_b = null;
        if (param0 >= -78) {
          ContentTransitionPhase.clearStaticReferences(112);
        }
    }

    final static void openAppletRelativePage(java.applet.Applet param0, int param1, String param2) {
        try {
          java.net.URL var3 = null;
          RuntimeException var3_ref = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          StringBuilder stackIn_11_1 = null;
          String stackIn_12_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var3_ref2 = null;
          try {
            try {
              var3 = new java.net.URL(param0.getCodeBase(), param2);
              var3 = AppletNavigation.rewriteAppletNavigationUrl(param0, var3, false);
              AccountNameAvailabilityValidator.openExternalUrl(true, param0, var3.toString(), true);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3_ref2 = (Exception) (Object) decompiledCaughtException;
              var3_ref2.printStackTrace();
            }
            if (param1 == 24) {
              return;
            }
            ContentTransitionPhase.clearStaticReferences(69);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var3_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var3_ref;
            stackIn_8_1 = new StringBuilder().append("qc.C(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_12_2 = "null";
            } else {
              stackIn_12_2 = "{...}";
            }
            throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void appendCachedClientSeed(int param0) {
        try {
          Exception var1 = null;
          Throwable decompiledCaughtException = null;
          if (null != DecimalInputParser.field_g) {
            try {
              DecimalInputParser.field_g.seek((byte) 57, 0L);
              DecimalInputParser.field_g.write(0, TaggedServerDataRequest.field_g.payload, 24, TaggedServerDataRequest.field_g.position);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var1 = (Exception) (Object) decompiledCaughtException;
              if (param0 == -17184) {
                TaggedServerDataRequest.field_g.position = TaggedServerDataRequest.field_g.position + 24;
                return;
              }
              field_a = (LeaderboardSubmission) null;
              TaggedServerDataRequest.field_g.position = TaggedServerDataRequest.field_g.position + 24;
              return;
            }
          }
          if (param0 != -17184) {
            field_a = (LeaderboardSubmission) null;
          }
          TaggedServerDataRequest.field_g.position = TaggedServerDataRequest.field_g.position + 24;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
    }
}
