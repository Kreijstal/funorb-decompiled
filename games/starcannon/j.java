/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class j {
    static LoginCredentialType field_d;
    static int[] field_b;
    static Sprite[] field_c;
    static vc field_a;
    static int field_e;

    public static void a(int param0) {
        field_b = null;
        field_a = null;
        field_c = null;
        field_d = null;
        if (param0 != -3) {
          j.b(-90);
        }
    }

    final static String b(int param0) {
        if (IntrusiveDeque.field_d < 2) {
          return AccountRequestState.field_c;
        }
        if (null != kl.field_b) {
          if (!kl.field_b.ensureIndexLoaded((byte) 125)) {
            return lb.field_L;
          }
          return b.field_e;
        }
        if (!bf.field_y.ensureIndexLoaded((byte) 110)) {
          return MenuSelectionInput.field_f;
        }
        if (!bf.field_y.tryLoadGroupByName("commonui", -9883)) {
          return FullscreenNoticeType.field_a + " - " + bf.field_y.getGroupLoadPercentByName("commonui", (byte) 98) + "%";
        }
        if (!Bzip2State.field_k.ensureIndexLoaded((byte) 106)) {
          return LoginCredentialType.field_g;
        }
        if (!Bzip2State.field_k.tryLoadGroupByName("commonui", -9883)) {
          return CollisionAndStartupResources.field_D + " - " + Bzip2State.field_k.getGroupLoadPercentByName("commonui", (byte) 116) + "%";
        }
        if (!li.field_b.ensureIndexLoaded((byte) 105)) {
          return q.field_i;
        }
        if (param0 > -125) {
          j.b(69);
        }
        if (!li.field_b.tryLoadAllGroups(29741)) {
          return MouseWheelSource.field_b + " - " + li.field_b.getArchiveLoadPercent((byte) 116) + "%";
        }
        return ba.field_a;
    }

    static {
        field_d = new LoginCredentialType(3);
        field_b = new int[4];
    }
}
