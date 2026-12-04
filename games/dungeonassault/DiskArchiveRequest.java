/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DiskArchiveRequest extends ArchiveRequest {
    byte[] field_D;
    SectorCacheStore field_K;
    static IntrusiveDeque field_I;
    int field_L;
    static int field_H;
    static ScreenWipeTransition field_G;
    static String field_E;
    static String field_C;
    static RgbSprite field_F;
    static String[] field_J;

    final static String getAccountEmailInput(byte param0) {
        if (param0 <= 13) {
          return (String) null;
        }
        if (WhirlpoolHasher.field_i == DelegatingCanvas.field_f) {
          return AgeValidator.field_m;
        }
        if (!LinearSliderRenderer.field_b.hasCompleted(36)) {
          return LinearSliderRenderer.field_b.getCheckedName(-2085);
        }
        if (SpriteAnimationPlayer.field_d != DelegatingCanvas.field_f) {
          return field_C;
        }
        return LinearSliderRenderer.field_b.getCheckedName(-2085);
    }

    final byte[] getData(boolean param0) {
        if (!param0) {
          field_E = (String) null;
          if (!this.field_v) {
            return this.field_D;
          }
          throw new RuntimeException();
        }
        if (!this.field_v) {
          return this.field_D;
        }
        throw new RuntimeException();
    }

    public static void clearDeclaredStaticReferences(int param0) {
        int var1 = 99 / ((param0 - 6) / 54);
        field_I = null;
        field_J = null;
        field_G = null;
        field_C = null;
        field_F = null;
        field_E = null;
    }

    final int getProgressPercent(byte param0) {
        if (param0 <= 98) {
          return -12;
        }
        if (this.field_v) {
          return 0;
        }
        return 100;
    }

    DiskArchiveRequest() {
    }

    static {
        field_I = new IntrusiveDeque();
        field_E = "Use postcombat abilities.";
        field_G = null;
        field_J = new String[]{"Raiders", "You control a party of between one and four <%raiders>, displayed at the bottom-left of the screen.<br><br><%command>Select one of these raiders now.</col>"};
    }
}
