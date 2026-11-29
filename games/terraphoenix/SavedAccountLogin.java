/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SavedAccountLogin {
    static java.awt.Image field_a;
    static String field_b;

    public static void clearStaticReferences(byte param0) {
        if (param0 < 10) {
          return;
        }
        field_a = null;
        field_b = null;
    }

    final static void openSavedAccountLogin(int param0) {
        if (param0 == 8468) {
          PacketBuffer.resetAccountWorkflow((byte) -124);
          ArchiveSourceManager.field_b = true;
          MeshMaterial.field_d = true;
          AlphaWidgetContainer.field_I.closeAllDialogs(false);
          AccountLoginDialogSupport.showAccountLoginDialog(CampaignDataRequest.field_o, false, 10);
          return;
        }
        SavedAccountLogin.clearStaticReferences((byte) -118);
        PacketBuffer.resetAccountWorkflow((byte) -124);
        ArchiveSourceManager.field_b = true;
        MeshMaterial.field_d = true;
        AlphaWidgetContainer.field_I.closeAllDialogs(false);
        AccountLoginDialogSupport.showAccountLoginDialog(CampaignDataRequest.field_o, false, 10);
    }

    final static void drawHalfBlendedTriangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var9 = Terraphoenix.field_V;
        if (param4 == 29842) {
          if (param1 > param3) {
            if (param1 < param6) {
              PasswordValidator.rasterizeHalfBlendedTriangle(param3, param1, param2, (byte) -123, param5, param6, SoftwareRasterizer.field_i, param0, param7);
              return;
            }
            if (param3 >= param6) {
              PasswordValidator.rasterizeHalfBlendedTriangle(param6, param3, param7, (byte) -124, param5, param1, SoftwareRasterizer.field_i, param2, param0);
              return;
            }
            PasswordValidator.rasterizeHalfBlendedTriangle(param3, param6, param2, (byte) -111, param5, param1, SoftwareRasterizer.field_i, param7, param0);
            return;
          }
          if (param6 > param3) {
            PasswordValidator.rasterizeHalfBlendedTriangle(param1, param3, param0, (byte) -121, param5, param6, SoftwareRasterizer.field_i, param2, param7);
            return;
          }
          if (param6 > param1) {
            PasswordValidator.rasterizeHalfBlendedTriangle(param1, param6, param0, (byte) -123, param5, param3, SoftwareRasterizer.field_i, param7, param2);
            return;
          }
          PasswordValidator.rasterizeHalfBlendedTriangle(param6, param1, param7, (byte) -113, param5, param3, SoftwareRasterizer.field_i, param0, param2);
          return;
        }
        SavedAccountLogin.clearStaticReferences((byte) -90);
        if (param1 > param3) {
          if (param1 < param6) {
            PasswordValidator.rasterizeHalfBlendedTriangle(param3, param1, param2, (byte) -123, param5, param6, SoftwareRasterizer.field_i, param0, param7);
            return;
          }
          if (param3 >= param6) {
            PasswordValidator.rasterizeHalfBlendedTriangle(param6, param3, param7, (byte) -124, param5, param1, SoftwareRasterizer.field_i, param2, param0);
            return;
          }
          PasswordValidator.rasterizeHalfBlendedTriangle(param3, param6, param2, (byte) -111, param5, param1, SoftwareRasterizer.field_i, param7, param0);
          return;
        }
        if (param6 > param3) {
          PasswordValidator.rasterizeHalfBlendedTriangle(param1, param3, param0, (byte) -121, param5, param6, SoftwareRasterizer.field_i, param2, param7);
          return;
        }
        if (param6 > param1) {
          PasswordValidator.rasterizeHalfBlendedTriangle(param1, param6, param0, (byte) -123, param5, param3, SoftwareRasterizer.field_i, param7, param2);
          return;
        }
        PasswordValidator.rasterizeHalfBlendedTriangle(param6, param1, param7, (byte) -113, param5, param3, SoftwareRasterizer.field_i, param0, param2);
    }

    static {
        field_b = "Player Name: ";
    }
}
