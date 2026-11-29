/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class AwtRasterBuffer {
    int[] field_g;
    java.awt.Image field_b;
    int field_f;
    static StringBuilder field_a;
    int field_h;
    static RgbSprite field_d;
    static AccountNameCheck field_c;
    static DisplayNameSelectionPanel field_e;

    final void setAsRasterTarget(byte param0) {
        SoftwareRasterizer.setRasterBuffer(this.field_g, this.field_h, this.field_f);
        if (param0 <= 56) {
          this.setAsRasterTarget((byte) -122);
        }
    }

    abstract void initialize(java.awt.Component param0, int param1, int param2, int param3);

    final static void playTrackAtFullVolume(byte param0, boolean param1, MusicTrack param2) {
        try {
          TextHotspotBounds.changeMusicTrack((byte) 12, 256, param1, param2);
          if (param0 != 5) {
            AwtRasterBuffer.clearStaticReferences((byte) 91);
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "uc.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void loadCurrentLevelBoard(byte param0) {
        int var1_int = 0;
        int var2 = 0;
        int var3 = fleas.field_A ? 1 : 0;
        try {
          LabeledWidgetContainer.field_O = AwardListRequest.field_m[fleas.field_E][CurrentLevelState.field_a].field_f;
          if (param0 != 84) {
            field_d = (RgbSprite) null;
          }
          for (var1_int = 0; var1_int < 40; var1_int++) {
            for (var2 = 0; var2 < 21; var2++) {
              IntHashTable.field_c[var1_int][var2] = AwardListRequest.field_m[fleas.field_E][CurrentLevelState.field_a].field_c[var1_int][var2];
            }
          }
          ReflectionCheckRequest.initializeLevelSimulation((byte) 13);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "uc.F(" + param0 + ')');
        }
    }

    abstract void drawImage(java.awt.Graphics param0, int param1, int param2, byte param3);

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        if (param0 >= -69) {
          return;
        }
        field_a = null;
        field_d = null;
        field_c = null;
    }

    static {
        field_a = new StringBuilder(12);
        field_d = new RgbSprite(270, 70);
    }
}
