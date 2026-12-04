/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ql extends ta {
    final int c(int param0) {
        if (param0 != -1) {
          this.b(true);
          return 0;
        }
        return 0;
    }

    final static IndexedSprite d(int param0) {
        IndexedSprite var1 = null;
        if (param0 <= -33) {
          var1 = new IndexedSprite(SecondaryIntrusiveDeque.field_c, bo.field_o, uo.field_k[0], MouseWheelInput.field_a[0], uo.field_l[0], je.field_c[0], ui.field_c[0], BouncyBall.field_z);
          ok.a(2188450);
          return var1;
        }
        return (IndexedSprite) null;
    }

    final ResultScenePhase b(boolean param0) {
        if (!param0) {
          return (ResultScenePhase) ((Object) new o(60, new il()));
        }
        this.b(true);
        return (ResultScenePhase) ((Object) new o(60, new il()));
    }

    ql() {
        super(new ad());
    }

    static {
    }
}
