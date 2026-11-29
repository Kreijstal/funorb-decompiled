/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialogMessagePane extends WidgetContainer implements WidgetActivationListener {
    static Sprite field_J;
    private InteractiveWidget[] field_K;
    private int[] field_L;
    private BitmapFont field_I;
    static java.awt.Color field_H;
    private int field_F;
    private String field_N;
    static String[] field_M;
    private ProgressMessageDialog field_G;

    final void drawWidget(int param0, int param1, int param2, int param3) {
        super.drawWidget(param0, -126, param2, param3);
        if (param1 < -106) {
          this.field_I.drawParagraph(this.field_N, param0 - (-this.x - 14), 10 + (param3 + this.y), -28 + this.width, this.height, 16777215, -1, 0, 0, this.field_I.field_s);
          return;
        }
        String var6 = (String) null;
        this.addListenerButton((byte) 29, (WidgetEventListener) null, (String) null);
        this.field_I.drawParagraph(this.field_N, param0 - (-this.x - 14), 10 + (param3 + this.y), -28 + this.width, this.height, 16777215, -1, 0, 0, this.field_I.field_s);
    }

    private final void growActions(int param0, int param1) {
        int var5 = 0;
        int var6 = Terraphoenix.field_V;
        if (param0 <= this.field_F) {
          return;
        }
        InteractiveWidget[] var7 = new InteractiveWidget[param0];
        InteractiveWidget[] var3 = var7;
        int[] var4 = new int[param0];
        for (var5 = 0; this.field_F > var5; var5++) {
          var7[var5] = this.field_K[var5];
          var4[var5] = this.field_L[var5];
        }
        this.field_K = var3;
        this.field_L = var4;
        if (param1 == 20682) {
          this.field_F = param0;
          return;
        }
    }

    DialogMessagePane(ProgressMessageDialog param0, BitmapFont param1, String param2) {
        super(0, 0, 288, 0, (WidgetActionListener) null);
        int var4_int = 0;
        this.field_F = 0;
        try {
          this.field_N = param2;
          this.field_G = param0;
          this.field_I = param1;
          var4_int = null == this.field_N ? 0 : this.field_I.textHeight(this.field_N, 260, this.field_I.field_s);
          this.setBounds(0, (byte) 126, 288, 0, var4_int + 22);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "oi.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_H = null;
        int var1 = 38 / ((84 - param0) / 35);
        field_J = null;
        field_M = null;
    }

    public final void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, int param4) {
        int var7 = 0;
        int var6_int = 0;
        int var8 = Terraphoenix.field_V;
        int var6_intLifetime1;
        try {
          for (var6_int = 0; this.field_F > var6_int; var6_int++) {
            if (param0 == this.field_K[var6_int]) {
              var7 = this.field_L[var6_int];
              if (var7 == -1) {
                this.field_G.closeDialog((byte) -126);
                break;
              }
              NineSliceFrame.setAccountWorkflowState(this.field_L[var6_int], (byte) 1);
              break;
            }
          }
          var6_intLifetime1 = -43 / ((param4 + 5) / 57);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "oi.I(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void addActionButton(int param0, String param1, byte param2) {
        int var4_int = 0;
        try {
          int var5 = 53 / ((param2 - 0) / 41);
          var4_int = this.field_F;
          this.growActions(1 + var4_int, 20682);
          this.field_K[var4_int] = this.addListenerButton((byte) 23, (WidgetEventListener) (this), param1);
          this.field_L[var4_int] = param0;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "oi.G(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final InteractiveWidget addListenerButton(byte param0, WidgetEventListener param1, String param2) {
        InteractiveWidget var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        String var6 = null;
        InteractiveWidget stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 23) {
            var6 = (String) null;
            this.addActionButton(-103, (String) null, (byte) -64);
          }
          var4 = new InteractiveWidget(param2, param1);
          var4.listener = (WidgetActionListener) ((Object) new ActionButtonStyle());
          var5 = -2 + this.height;
          this.setBounds(0, (byte) 107, this.width, 0, 34 + this.height);
          var4.setBounds(var5, (byte) 85, this.width - 14, 7, 30);
          this.addChild((byte) 95, var4);
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("oi.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static void drawClientDialogLayers(int param0, boolean param1) {
        if (param0 != -22417) {
          DialogMessagePane.clearStaticReferences((byte) 108);
          AlphaWidgetContainer.field_I.drawAllLayers((byte) -43, 0, 0);
          return;
        }
        AlphaWidgetContainer.field_I.drawAllLayers((byte) -43, 0, 0);
    }

    static {
        field_J = new Sprite(128, 160);
        field_H = new java.awt.Color(10040319);
        field_M = new String[]{"Capture objective", "The alien with this icon is holding the data you need. Kill it at all costs.", "Once dead, the alien will drop the equipment on the floor. Send a soldier to pick it up by clicking on it's square.", "After the equipment is in your possession, get your whole remaining squad to the flashing areas of the map to complete your objective."};
    }
}
