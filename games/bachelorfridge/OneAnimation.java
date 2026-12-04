/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OneAnimation extends EventAnimation {
    private boolean field_v;
    private ActorAnimation field_A;
    static int field_z;
    static String field_G;
    static boolean field_x;
    private int field_C;
    static Sprite field_E;
    private OneEvent field_D;
    private int field_y;
    private int field_B;
    private int field_H;
    private int field_w;
    private CreatureActor field_F;

    public static void releaseStatics(boolean param0) {
        field_G = null;
        field_E = null;
        if (param0) {
          OneAnimation.showLoginDialog(false, -86);
        }
    }

    final static void showLoginDialog(boolean param0, int param1) {
        if (param1 != 19626) {
          return;
        }
        FlySpecial.showLoginDialogWithOptions(false, param0, (byte) 85);
    }

    OneAnimation(BattleScreen param0, OneEvent param1) {
        super(param0, param1);
        MoveCreatureEffect var4 = null;
        this.field_v = false;
        try {
          this.field_D = param1;
          var4 = (MoveCreatureEffect) (this.field_D.effects.beginForward((byte) 90));
          this.field_F = var4.target.resolveCreatureView(-27449, this.screen);
          this.field_y = -this.field_F.field_s.tileX + var4.field_i;
          this.field_w = var4.field_l - this.field_F.field_s.tileY;
          this.field_H = (int)Math.sqrt((double)((this.field_w * this.field_w + this.field_y * this.field_y) * 100));
          this.field_C = (int)Math.sqrt((double)(256 * (this.field_y * this.field_y + this.field_w * this.field_w)));
          this.field_A = new ActorAnimation(this.screen, this.field_F);
          this.addChild(27799, this.field_A);
          this.field_B = 25 + this.field_H;
          this.field_F.field_o = 0;
          this.field_F.field_r = 0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gq.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void resetOneAnimationPose(byte param0) {
        if (param0 == 49) {
          this.applyOneMovementEvents(6);
          this.applyOneBattleEvents((byte) 107);
          this.field_F.field_o = 0;
          this.field_F.field_k = 0;
          this.field_F.field_r = 0;
          return;
        }
    }

    final boolean isFinished(byte param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var2Lifetime1;
        int var2Lifetime2;
        int var3Lifetime1;
        int var3Lifetime2;
        if (this.field_A.isLinked((byte) -106)) {
          return false;
        }
        if (this.field_H + 12 <= this.field_B) {
          fieldTemp$0 = this.field_B - 1;
          this.field_B = this.field_B - 1;
          if (fieldTemp$0 > 0) {
            if (this.field_B < this.field_H) {
              var2 = this.field_H >> 1;
              this.field_F.field_r = (-this.field_B + this.field_H) * (this.field_w << 16) / this.field_H;
              this.field_F.field_k = this.field_C * (4 * (this.field_B * (this.field_H - this.field_B))) / (this.field_H * this.field_H);
              if (var2 < -10 + this.field_H) {
                var2 = this.field_H - 10;
              }
              this.field_F.field_o = (this.field_y << 16) * (-this.field_B + this.field_H) / this.field_H;
              this.screen.field_s.centerBoardOnCreature(this.field_F, 106);
              var3 = 85 % ((71 - param0) / 47);
              return false;
            }
            return false;
          }
          if (-25 > this.field_B) {
            return true;
          }
          if (this.field_B == 0) {
            this.resetOneAnimationPose((byte) 49);
            return false;
          }
          return false;
        }
        if (this.field_v) {
          fieldTemp$1 = this.field_B - 1;
          this.field_B = this.field_B - 1;
          if (fieldTemp$1 > 0) {
            if (this.field_B < this.field_H) {
              var2Lifetime1 = this.field_H >> 1;
              this.field_F.field_r = (-this.field_B + this.field_H) * (this.field_w << 16) / this.field_H;
              this.field_F.field_k = this.field_C * (4 * (this.field_B * (this.field_H - this.field_B))) / (this.field_H * this.field_H);
              if (var2Lifetime1 < -10 + this.field_H) {
                var2Lifetime1 = this.field_H - 10;
              }
              this.field_F.field_o = (this.field_y << 16) * (-this.field_B + this.field_H) / this.field_H;
              this.screen.field_s.centerBoardOnCreature(this.field_F, 106);
              var3Lifetime1 = 85 % ((71 - param0) / 47);
              return false;
            }
            return false;
          }
          if (-25 <= this.field_B) {
            if (this.field_B == 0) {
              this.resetOneAnimationPose((byte) 49);
            }
            return false;
          }
          return true;
        }
        this.field_v = true;
        TextFieldValidator.playCreatureSound((byte) 89, 34);
        int fieldTemp$2 = this.field_B - 1;
        this.field_B = this.field_B - 1;
        if (fieldTemp$2 > 0) {
          if (this.field_B < this.field_H) {
            var2Lifetime2 = this.field_H >> 1;
            this.field_F.field_r = (-this.field_B + this.field_H) * (this.field_w << 16) / this.field_H;
            this.field_F.field_k = this.field_C * (4 * (this.field_B * (this.field_H - this.field_B))) / (this.field_H * this.field_H);
            if (var2Lifetime2 < -10 + this.field_H) {
              var2Lifetime2 = this.field_H - 10;
            }
            this.field_F.field_o = (this.field_y << 16) * (-this.field_B + this.field_H) / this.field_H;
            this.screen.field_s.centerBoardOnCreature(this.field_F, 106);
            var3Lifetime2 = 85 % ((71 - param0) / 47);
            return false;
          }
          return false;
        }
        if (-25 <= this.field_B) {
          if (this.field_B == 0) {
            this.resetOneAnimationPose((byte) 49);
          }
          return false;
        }
        return true;
    }

    private final void applyOneMovementEvents(int param0) {
        EventEffect var3;
        CreatureActor var4;
        MoveCreatureEffect var5;
        CreatureActor var6;
        int var7;
        BattleCreature var8;
        var7 = BachelorFridge.field_y;
        var8 = this.field_D.creature.resolveCreature(36, this.screen.field_h);
        if (var8.isDown(-114)) {
          return;
        }
        if (param0 != 6) {
          return;
        }
        var3 = (EventEffect) (this.field_D.effects.beginForward((byte) 90));
        while (var3 != null) {
          var4 = var3.target.resolveCreatureView(param0 ^ -27455, this.screen);
          var4.playAnimation(-1, 6);
          if (var3 instanceof MoveCreatureEffect) {
            var5 = (MoveCreatureEffect) (var3);
            var6 = var5.target.resolveCreatureView(-27449, this.screen);
            this.screen.moveCreatureToTile(var5.field_i, var6, (byte) 48, var5.field_l);
          } else {
            if (!(var3 instanceof DamageEffect)) {
              var3.apply(var8, this.screen.field_h, param0 ^ 10);
            }
          }
          var3 = (EventEffect) (this.field_D.effects.nextForward(0));
        }
    }

    private final void applyOneBattleEvents(byte param0) {
        EventEffect var3 = null;
        CreatureActor var4 = null;
        int var5 = BachelorFridge.field_y;
        BattleCreature var2 = this.field_D.creature.resolveCreature(70, this.screen.field_h);
        if (var2.isDown(-112)) {
          return;
        }
        if (param0 >= 37) {
          var3 = (EventEffect) (this.field_D.effects.beginForward((byte) 90));
          while (var3 != null) {
            var4 = var3.target.resolveCreatureView(-27449, this.screen);
            var4.playAnimation(-1, 6);
            if (var3 instanceof DamageEffect) {
              var3.apply(var2, this.screen.field_h, 12);
              this.addChild(27799, new DamagePopupAnimation(this.screen, var4, var3.field_f));
            }
            var3 = (EventEffect) (this.field_D.effects.nextForward(0));
          }
          return;
        }
    }

    static {
    }
}
