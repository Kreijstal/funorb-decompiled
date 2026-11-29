/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveStartupSupport {
    static String field_a;

    final static void initializeArchiveServices(int param0, int param1, int param2, int param3, int param4, int param5, PlatformTaskDispatcher param6, String param7, int param8) {
        try {
          AgeValidator.field_k = param1;
          ViewportSizingController.field_c = param4;
          EntityShieldEffects.field_p = param6;
          Bzip2State.field_n = param7;
          DisplayMode.field_f = param3;
          CheckboxWidget.field_P = param0;
          DelayedServerPacket.field_n = param8;
          RegistrationAgreementPane.field_L = param5;
          if (param2 != 24774) {
            ResourceArchive var10 = (ResourceArchive) null;
            ArchiveStartupSupport.setAnimationResourceArchives((ResourceArchive) null, 105, (ResourceArchive) null);
          }
          IntRecordWriteRequest.field_s = (ArchiveNetworkClient) ((Object) new SocketArchiveNetworkClient());
          IncomingChatMessage.field_l = new DiskCacheWorker(param6);
          ProgressMessageDialog.field_vb = new ArchiveSourceManager(IntRecordWriteRequest.field_s, IncomingChatMessage.field_l);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ng.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + (param7 != null ? "{...}" : "null") + ',' + param8 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 113 / ((18 - param0) / 58);
        field_a = null;
    }

    final static void setAnimationResourceArchives(ResourceArchive param0, int param1, ResourceArchive param2) {
        try {
          AnimationArchiveAndDialogResources.field_f = param2;
          EndgameTunnelEffect.field_a = param0;
          if (param1 != -15518) {
            field_a = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ng.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = "HOMING ALIEN SHOTS";
    }
}
