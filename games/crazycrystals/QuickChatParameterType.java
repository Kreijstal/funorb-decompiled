/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class QuickChatParameterType {
    static int field_c;
    static PcmSample field_d;
    int field_e;
    int field_a;
    static java.util.zip.CRC32 field_b;
    static int field_f;

    final static SocketConnector createProxySocketConnector(int param0, String param1, byte param2) {
        ProxySocketConnector var3 = null;
        RuntimeException var3_ref = null;
        ResourceArchive var4 = null;
        ProxySocketConnector stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 <= 101) {
            var4 = (ResourceArchive) null;
            QuickChatParameterType.loadFirstRgbSpriteById(42, -122, (ResourceArchive) null, 40);
          }
          var3 = new ProxySocketConnector();
          ((SocketConnector) ((Object) var3)).field_d = param0;
          ((SocketConnector) ((Object) var3)).field_c = param1;
          stackIn_3_0 = var3;
          return (SocketConnector) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("sj.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void configureMembershipPreviewLayout(RgbSprite param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, byte param8) {
        try {
          CheckboxIconRenderer.field_c = param4;
          MouseInputHandler.field_c = param0;
          if (param8 < 108) {
            QuickChatParameterType.clearSharedSoundAndChecksumReferences(5);
          }
          DelayedGamePhase.field_f = param7;
          field_f = param3;
          ProgressDialog.field_U = param1;
          CampaignKeyRequest.field_h = param5;
          StyledWidgetRenderer.field_u = param6;
          SecondaryIntrusiveDeque.field_e = param2;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "sj.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    final static RgbSprite loadFirstRgbSpriteById(int param0, int param1, ResourceArchive param2, int param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        Object stackIn_2_0 = null;
        RgbSprite stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = 13 % ((-38 - param3) / 55);
          if (ArchivedSpriteDecoder.decodeArchivedSpriteSheet(param2, param0, true, param1)) {
            stackIn_4_0 = OffsetSparkBurstOverlay.createFirstRgbSprite(true);
            return stackIn_4_0;
          }
          stackIn_2_0 = null;
          return (RgbSprite) (stackIn_2_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("sj.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param3).append(')').toString());
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    QuickChatParameterType(int param0, int param1, int param2, int param3) {
        this.field_a = param3;
        this.field_e = param0;
    }

    public static void clearSharedSoundAndChecksumReferences(int param0) {
        field_d = null;
        field_b = null;
        if (param0 != 21732) {
          ResourceArchive var2 = (ResourceArchive) null;
          QuickChatParameterType.loadFirstRgbSpriteById(-71, -36, (ResourceArchive) null, -87);
        }
    }

    static {
        field_b = new java.util.zip.CRC32();
    }
}
