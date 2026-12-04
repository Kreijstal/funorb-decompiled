/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LaserTraceCursor {
    static String field_d;
    private int field_e;
    static RgbSprite[] field_f;
    int field_c;
    private int field_g;
    LaserBeamTile field_a;
    int field_b;

    public static void clearLaserCursorGlobals(byte param0) {
        field_d = null;
        field_f = null;
        if (param0 != -64) {
          LaserTraceCursor.publishAccountValidationResult((byte) -53, false);
        }
    }

    final static void publishAccountValidationResult(byte param0, boolean param1) {
        RadialSelectorRenderer.field_e.completeNameAvailabilityCheck(-33, param1);
        if (param0 != -34) {
          LaserTraceCursor.clearLaserCursorGlobals((byte) -72);
        }
    }

    final RgbSprite getStraightBeamSprite(byte param0) {
        if (param0 != 84) {
          field_f = (RgbSprite[]) null;
          if (this.field_e != 0) {
            return Bzip2State.field_e;
          }
          return BallRevealStep.field_j;
        }
        if (this.field_e != 0) {
          return Bzip2State.field_e;
        }
        return BallRevealStep.field_j;
    }

    final void advanceOneTile(int param0) {
        this.field_b = this.field_b + this.field_g;
        int var2 = 60 % ((param0 - 46) / 46);
        this.field_c = this.field_c + this.field_e;
    }

    final RgbSprite turnAndGetCornerSprite(int param0, int param1) {
        int var4 = 0;
        int var3 = 0;
        RgbSprite var5 = null;
        int var6 = CrazyCrystals.field_B;
        RgbSprite var5Lifetime1;
        RgbSprite var5Lifetime2;
        RgbSprite var5Lifetime3;
        RgbSprite var5Lifetime4;
        RgbSprite var5Lifetime5;
        RgbSprite var5Lifetime1Lifetime1;
        if (1 == param1) {
          var4 = this.field_g;
          var3 = this.field_e;
        } else {
          var4 = -this.field_g;
          var3 = -this.field_e;
        }
        if (param0 != 13214) {
          field_f = (RgbSprite[]) null;
          if ((var4 | -this.field_e) < 0) {
            if ((-this.field_g | var3) >= 0) {
              var5 = ClientSessionPacketSupport.field_b;
              this.field_g = var3;
              this.field_e = var4;
              return var5;
            }
            var5 = ResizableModalDialog.field_M;
            this.field_g = var3;
            this.field_e = var4;
            return var5;
          }
          if ((var3 | -this.field_g) < 0) {
            var5Lifetime4 = ContactListEntry.field_eb;
            this.field_g = var3;
            this.field_e = var4;
            return var5Lifetime4;
          }
          var5Lifetime5 = AsyncUrlDownload.field_b;
          this.field_g = var3;
          this.field_e = var4;
          return var5Lifetime5;
        }
        if ((var4 | -this.field_e) < 0) {
          if ((-this.field_g | var3) >= 0) {
            var5Lifetime1 = ClientSessionPacketSupport.field_b;
            this.field_g = var3;
            this.field_e = var4;
            return var5Lifetime1;
          }
          var5Lifetime1Lifetime1 = ResizableModalDialog.field_M;
          this.field_g = var3;
          this.field_e = var4;
          return var5Lifetime1Lifetime1;
        }
        if ((var3 | -this.field_g) < 0) {
          var5Lifetime2 = ContactListEntry.field_eb;
          this.field_g = var3;
          this.field_e = var4;
          return var5Lifetime2;
        }
        var5Lifetime3 = AsyncUrlDownload.field_b;
        this.field_g = var3;
        this.field_e = var4;
        return var5Lifetime3;
    }

    LaserTraceCursor(int param0, int param1, int param2, int param3) {
        this.field_a = null;
        this.field_e = param3;
        this.field_g = param2;
        this.field_b = param0;
        this.field_c = param1;
    }

    static {
        field_d = "Create a free Account";
    }
}
