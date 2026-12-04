/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayNameAvailabilityCheck {
    static DungeonTileState[] field_g;
    private boolean field_b;
    private String field_d;
    private boolean field_h;
    static String field_e;
    static int field_f;
    static String field_c;
    static String field_a;

    final boolean isNameAvailable(byte param0) {
        if (param0 <= 36) {
          DisplayNameAvailabilityCheck.clearStaticReferences(-118);
          return this.field_b;
        }
        return this.field_b;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 == 36) {
          field_e = null;
          field_g = null;
          field_a = null;
          field_c = null;
          return;
        }
        DisplayNameAvailabilityCheck.clearStaticReferences(95);
        field_e = null;
        field_g = null;
        field_a = null;
        field_c = null;
    }

    final static void enqueueUnvisitedConnectedRoom(int param0, int param1, byte param2, int param3) {
        if (!IntegerListNode.field_o.isBitSet(param3, (byte) 99)) {
          return;
        }
        if (HighscoreLookupRequest.field_o.isBitSet(param1, (byte) 118)) {
          return;
        }
        AccountCreationResultPanel.field_Sb[param1] = param0;
        HighscoreLookupRequest.field_o.setBit(param1, -128);
        if (param2 > 65) {
          ContentTransitionDialog.field_ob.addFirst(new IntegerListNode(param1), false);
          return;
        }
        field_a = (String) null;
        ContentTransitionDialog.field_ob.addFirst(new IntegerListNode(param1), false);
    }

    final boolean hasCompleted(int param0) {
        if (param0 != 36) {
          return false;
        }
        return this.field_h;
    }

    final void finishAvailabilityCheck(boolean param0, boolean param1) {
        this.field_h = true;
        this.field_b = param0 ? true : false;
        if (param1) {
          DisplayNameAvailabilityCheck.enqueueUnvisitedConnectedRoom(118, -45, (byte) -83, -85);
        }
    }

    DisplayNameAvailabilityCheck(String param0) {
        this.field_h = false;
        this.field_b = false;
        try {
          this.field_d = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "me.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static RgbSprite createDungeonTileMask(int param0, int param1, int param2, int param3, int param4) {
        RgbSprite var6 = null;
        int var5 = !DungeonViewSettings.field_Lb ? 32 : 36;
        if (param0 == 32) {
          var6 = new RgbSprite(var5, var5);
          NormalMappedRenderTargetStack.pushColorRenderTarget(var6);
          SoftwareRasterizer.fillRectangle(param3, param2, -param3 - (param1 - var5), -param2 + (-param4 + var5), 16777215);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          return var6;
        }
        return (RgbSprite) null;
    }

    final String getCheckedName(int param0) {
        if (param0 != -2085) {
          return (String) null;
        }
        return this.field_d;
    }

    static {
        field_e = "Email: ";
        field_c = "Return to game";
        field_a = "Names can only contain letters, numbers, spaces and underscores";
    }
}
