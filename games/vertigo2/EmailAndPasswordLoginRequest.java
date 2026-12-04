/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailAndPasswordLoginRequest extends LoginCredentialRequest {
    private String field_e;
    static SoftwareModelMesh[][] field_j;
    static int field_f;
    static UiPanel field_g;
    static CharacterAnimationSequence[] field_d;
    private String field_i;
    static boolean[] field_h;

    public static void clearDeclaredStaticReferences(int param0) {
        field_d = null;
        int var1 = 81 / ((param0 + 3) / 49);
        field_j = (SoftwareModelMesh[][]) null;
        field_g = null;
        field_h = null;
    }

    final LoginMethodPreference getLoginRequestType(byte param0) {
        if (param0 != -83) {
          return (LoginMethodPreference) null;
        }
        return LobbyTabLayout.field_e;
    }

    final void writeCredentials(PacketBuffer param0, int param1) {
        try {
          if (param1 != 47) {
            this.getLoginRequestType((byte) -76);
          }
          param0.writeCircumfixedString(684868900, this.field_e);
          param0.writeBase38Name(0, this.field_i);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "wi.H(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    EmailAndPasswordLoginRequest(String param0, String param1) {
        try {
          this.field_i = param1;
          this.field_e = param0;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "wi.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = new CharacterAnimationSequence[6];
        field_f = -1;
        field_j = new SoftwareModelMesh[31][2];
        field_h = new boolean[64];
    }
}
