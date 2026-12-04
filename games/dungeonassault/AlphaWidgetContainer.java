/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlphaWidgetContainer extends SingleChildWidgetContainer {
    int field_H;
    static ConnectionStage field_G;
    static String field_I;
    static int field_J;
    static int[] field_F;

    AlphaWidgetContainer(UiWidget param0) {
        super(param0.field_q, param0.field_v, param0.field_x, param0.field_s, (WidgetRenderer) null, (WidgetEventListener) null);
        try {
          param0.setBounds(0, this.field_x, 0, 0, this.field_s);
          this.field_H = 256;
          this.field_D = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "sd.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void drawStatIconAndValue(int param0, RgbSprite param1, int param2, int param3, int param4, int param5) {
        try {
          int var6_int = -14 / ((param2 + 15) / 36);
          param1.draw(param0, param5);
          DungeonOverviewScreen.field_v.drawString(Integer.toString(param4), 20 + param0, param5 + (ChatMessage.field_b.field_H + param1.field_v >> 1), param3, -1);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "sd.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_F = null;
        field_G = null;
        if (param0) {
          AlphaWidgetContainer.clearStaticReferences(true);
          field_I = null;
          return;
        }
        field_I = null;
    }

    public AlphaWidgetContainer() {
        super(0, 0, 0, 0, (WidgetRenderer) null, (WidgetEventListener) null);
        this.field_H = 256;
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        if (0 != param0) {
          return;
        }
        if (null == this.field_D) {
          return;
        }
        if (this.field_H == 0) {
          return;
        }
        if (this.field_H == 256) {
          this.field_D.drawWidget(param0, this.field_q + param1, 0, this.field_v + param3);
          return;
        }
        RgbSprite var6 = new RgbSprite(this.field_D.field_x, this.field_D.field_s);
        UiWidget.pushSpriteRasterTarget(var6, (byte) -79);
        this.field_D.drawWidget(param0, 0, param2 ^ 0, param2);
        CachedArchiveSource.popRasterState(true);
        var6.drawWithOpacity(param1 + this.field_q, this.field_v + param3, this.field_H);
    }

    static {
        field_G = new ConnectionStage();
        field_I = "Saurus Warrior";
        field_F = new int[12];
    }
}
