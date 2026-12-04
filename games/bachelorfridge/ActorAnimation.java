/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ActorAnimation extends AnimationNode {
    static AntialiasedBitmapFont field_u;
    private int field_v;
    private BattleScreen field_n;
    boolean field_p;
    int field_k;
    private int field_t;
    private int field_o;
    static Sprite[] field_m;
    static int field_l;
    private int field_r;
    private int field_s;
    private CubicBezierCurve field_q;
    int field_j;

    final static void layoutQuickChatOverlay(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        QuickChatMenuRoot.field_a.setBounds(param3, 31407, param6, param0, param5);
        if (param2 < 87) {
          field_m = (Sprite[]) null;
          if (null != UpdateConnectionMessages.field_d) {
            UpdateConnectionMessages.field_d.layoutQuickChatMenu((byte) -120, param3, param3, param1 - FullHealAnimation.field_x, param1, param4);
            return;
          }
          return;
        }
        if (null == UpdateConnectionMessages.field_d) {
          return;
        }
        UpdateConnectionMessages.field_d.layoutQuickChatMenu((byte) -120, param3, param3, param1 - FullHealAnimation.field_x, param1, param4);
    }

    private final void configureActorAnimationState(int param0, byte param1, int param2, BattleScreen param3) {
        try {
          this.field_k = param0;
          this.field_n = param3;
          this.field_j = param2;
          if (param1 > -82) {
            this.field_k = 48;
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "taa.F(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    ActorAnimation(BattleScreen param0, CreatureActor param1) {
        this(param0, param1.field_s.tileX, param1.field_s.tileY);
    }

    private final void initializeActorMotionPath(boolean param0) {
        CurvePoint var12 = null;
        CurvePoint var13 = null;
        CurvePoint var14 = null;
        CurvePoint var15 = null;
        int var2 = 0;
        int var2Lifetime1;
        this.field_o = this.field_n.field_s.field_B;
        this.field_t = this.field_n.field_s.field_b;
        this.field_v = this.field_j - this.field_o;
        this.field_r = this.field_k - this.field_t;
        if (param0) {
          var2 = DiveBomberAnimation.nextIntBelowBound(2, this.field_n.field_h.field_w, -2147483648) == 1 ? -1 : 1;
          var12 = new CurvePoint(this.field_t, this.field_o);
          var13 = new CurvePoint((int)((double)var2 * ((double)this.field_v * 0.2) + (double)this.field_t), (int)((double)this.field_o - (double)var2 * (0.2 * (double)this.field_r)));
          var14 = new CurvePoint((int)((double)this.field_k + (double)var2 * ((double)this.field_v * 0.2)), (int)((double)this.field_j - (double)this.field_r * 0.2 * (double)var2));
          var15 = new CurvePoint(this.field_k, this.field_j);
          this.field_q = new CubicBezierCurve(var12, var13, var14, var15, 0);
          return;
        }
        BattleScreen var7 = (BattleScreen) null;
        this.configureActorAnimationState(34, (byte) 123, -56, (BattleScreen) null);
        var2Lifetime1 = DiveBomberAnimation.nextIntBelowBound(2, this.field_n.field_h.field_w, -2147483648) == 1 ? -1 : 1;
        CurvePoint var8 = new CurvePoint(this.field_t, this.field_o);
        CurvePoint var9 = new CurvePoint((int)((double)var2Lifetime1 * ((double)this.field_v * 0.2) + (double)this.field_t), (int)((double)this.field_o - (double)var2Lifetime1 * (0.2 * (double)this.field_r)));
        CurvePoint var10 = new CurvePoint((int)((double)this.field_k + (double)var2Lifetime1 * ((double)this.field_v * 0.2)), (int)((double)this.field_j - (double)this.field_r * 0.2 * (double)var2Lifetime1));
        CurvePoint var11 = new CurvePoint(this.field_k, this.field_j);
        this.field_q = new CubicBezierCurve(var8, var9, var10, var11, 0);
    }

    private final void checkActorAnimationGuard(int param0) {
        if (param0 != 1998707041) {
          ActorAnimation.clearStaticReferences((byte) -37);
        }
    }

    final boolean isFinished(byte param0) {
        if (null == this.field_q) {
          this.initializeActorMotionPath(true);
        }
        CurvePoint var2 = this.field_q.sampleCurvePoint((double)this.field_s / 50.0, 91);
        int var3 = var2.field_c;
        int var4 = var2.field_a;
        int var5 = 20 % ((71 - param0) / 47);
        this.field_n.field_s.setBoardOrigin(var3, var4, this.field_p, (byte) -71);
        int fieldTemp$0 = this.field_s + 1;
        this.field_s = this.field_s + 1;
        if (!((double)fieldTemp$0 > 50.0)) {
          return false;
        }
        this.checkActorAnimationGuard(1998707041);
        return true;
    }

    public static void clearStaticReferences(byte param0) {
        field_m = null;
        field_u = null;
        if (param0 != -41) {
          ActorAnimation.clearStaticReferences((byte) -11);
        }
    }

    ActorAnimation(BattleScreen param0, int param1, int param2) {
        int var4_int = 0;
        int var5 = 0;
        this.field_p = true;
        try {
          var4_int = -(128 * (param1 - param2) >> 1) + 256;
          var5 = -(64 * (param2 + param1) >> 1) + 208;
          this.configureActorAnimationState(var4_int, (byte) -107, var5, param0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "taa.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
    }
}
