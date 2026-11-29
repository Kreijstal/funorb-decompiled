/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyCheckbox extends LobbyWidget {
    static LobbyWidget field_Hb;
    static String field_Jb;
    private LobbyWidget field_Ib;
    static String field_Eb;
    static int[] field_Gb;
    static String field_Lb;
    static int[] field_Fb;
    private LobbyWidget field_Kb;

    final static void insertNodeBefore(IntrusiveNode param0, IntrusiveNode param1, boolean param2) {
        try {
          if (null != param0.next) {
            param0.unlink(-2193);
          }
          param0.previous = param1;
          if (!param2) {
            field_Gb = (int[]) null;
          }
          param0.next = param1.next;
          param0.next.previous = param0;
          param0.previous.next = param0;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "he.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final void setCheckboxBounds(int param0, int param1, byte param2, int param3, int param4, int param5) {
        this.setWidgetBounds(param1, param4, -2147483648, param0, param5);
        int var7 = 7 / ((param2 - 94) / 32);
        this.layoutCheckboxIndicatorAndLabel(param3, (byte) -3);
    }

    private final void layoutCheckboxIndicatorAndLabel(int param0, byte param1) {
        int var3 = 0;
        int var3Lifetime1;
        this.field_Ib.setWidgetBounds(0, this.field_Ib.measureUnconstrainedWidth((byte) -101), -2147483648, this.field_pb, 0);
        if (param1 == -3) {
          var3 = this.field_Ib.field_M + param0;
          this.field_Kb.setWidgetBounds(var3, -var3 + this.field_M, param1 - 2147483645, this.field_pb, 0);
          return;
        }
        this.measureCheckboxWidth((byte) 94, -58);
        var3Lifetime1 = this.field_Ib.field_M + param0;
        this.field_Kb.setWidgetBounds(var3Lifetime1, -var3Lifetime1 + this.field_M, param1 - 2147483645, this.field_pb, 0);
    }

    final static void attachMouseListeners(int param0, java.awt.Component param1) {
        try {
          param1.addMouseListener(ContentTransitionDialog.field_cb);
          param1.addMouseMotionListener(ContentTransitionDialog.field_cb);
          int var2_int = 101 / ((-38 - param0) / 46);
          param1.addFocusListener(ContentTransitionDialog.field_cb);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "he.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_Jb = null;
        field_Hb = null;
        field_Fb = null;
        field_Lb = null;
        field_Eb = null;
        if (param0) {
          return;
        }
        field_Gb = null;
    }

    LobbyCheckbox(long param0, LobbyCheckbox param1, String param2) {
        this(param0, param1.field_Ib, param1.field_Kb, param2);
    }

    final int measureCheckboxWidth(byte param0, int param1) {
        if (param0 >= 101) {
          return param1 + (this.field_Ib.measureUnconstrainedWidth((byte) 118) + this.field_Kb.measureUnconstrainedWidth((byte) 76));
        }
        java.awt.Component var4 = (java.awt.Component) null;
        LobbyCheckbox.attachMouseListeners(-34, (java.awt.Component) null);
        return param1 + (this.field_Ib.measureUnconstrainedWidth((byte) 118) + this.field_Kb.measureUnconstrainedWidth((byte) 76));
    }

    LobbyCheckbox(long param0, RgbSprite param1, RgbSprite param2, int param3, LobbyWidget param4, String param5) {
        this(param0, (LobbyWidget) null, param4, param5);
        try {
          this.field_Ib.field_sb = param1;
          this.field_Ib.field_cb = param3;
          this.field_Ib.field_jb = param2;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "he.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    private LobbyCheckbox(long param0, LobbyWidget param1, LobbyWidget param2, String param3) {
        super(param0, (LobbyWidget) null);
        try {
          this.field_Ib = new LobbyWidget(0L, param1);
          this.field_Kb = new LobbyWidget(0L, param2);
          this.field_Kb.field_db = param3;
          this.addChildWidget((byte) 123, this.field_Ib);
          this.addChildWidget((byte) 124, this.field_Kb);
          this.hideDescendantAppearances(0);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "he.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_Gb = new int[8192];
        field_Eb = "Black wins!";
        field_Jb = "Here you can set up a rated game. If you win, your rating will go up. If<nbsp>you lose, it will go down!<br><br>Please specify your preferences and click '<%0>'. Our system will then attempt to find a suitable opponent in under a minute, depending on how busy the lobby<nbsp>is.<br><br>This is an excellent way to get to know new people!";
        field_Lb = "<%0> has been removed.";
    }
}
