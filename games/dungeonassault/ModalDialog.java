/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ModalDialog extends DequeWidgetContainer {
    private ModalDialogHost field_R;
    static String field_L;
    static TextTemplateVariables field_K;
    boolean field_T;
    static int field_M;
    static RgbSprite field_Q;
    static LayeredWidgetTreeNode field_O;
    static byte[][] field_P;
    private int field_U;
    static boolean field_S;
    static String[] field_N;

    final void drawWidget(int param0, int param1, int param2, int param3) {
        if (this.field_U == 0) {
          return;
        }
        if (this.field_U >= 256) {
          if (param0 != 0) {
            return;
          }
          this.drawDialogBackground(param3 + this.field_v, param1 + this.field_q, false);
          super.drawWidget(param0, param1, param2 ^ 0, param3);
          return;
        }
        if (DungeonWidgetContainer.field_F == null ||
          !(this.field_x <= DungeonWidgetContainer.field_F.field_y) ||
          !(DungeonWidgetContainer.field_F.field_v >= this.field_s)) {
          DungeonWidgetContainer.field_F = new RgbSprite(this.field_x, this.field_s);
        }
        UiWidget.pushSpriteRasterTarget(DungeonWidgetContainer.field_F, (byte) -102);
        SoftwareRasterizer.clearRaster();
        this.drawDialogBackground(0, 0, false);
        super.drawWidget(param0, -param1 - this.field_q, param2, -this.field_v - param3);
        CachedArchiveSource.popRasterState(true);
        DungeonWidgetContainer.field_F.drawWithOpacity(param1 + this.field_q, param3 + this.field_v, this.field_U);
    }

    final void setCenteredSize(int param0, int param1, int param2) {
        int var4 = -125 % ((param0 - 70) / 48);
        this.setBounds(0, param2, -param1 + ArchiveRequest.field_x >> 1, -param2 + DungeonStatAllocationDialog.field_t >> 1, param1);
    }

    final static IndexedSprite[] loadIndexedSpriteFramesById(int param0, byte param1, ResourceArchive param2, int param3) {
        RuntimeException var4 = null;
        IndexedSprite[] stackIn_5_0 = null;
        IndexedSprite[] stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!MusicPatch.decodeSpriteSheetFromArchive(param2, 1, param3, param0)) {
            return null;
          }
          if (param1 == -71) {
            stackIn_7_0 = EmailLoginCredentials.buildDecodedIndexedSprites(-89);
            return stackIn_7_0;
          }
          stackIn_5_0 = (IndexedSprite[]) null;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("rf.HA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(')').toString());
        }
    }

    ModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(DungeonStatAllocationDialog.field_t - param1 >> 1, -param2 + ArchiveRequest.field_x >> 1, param1, param2, (WidgetRenderer) null);
        try {
          this.field_R = param0;
          this.field_U = 0;
          this.field_T = false;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "rf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static IndexedSprite createRightArrowCursorSprite(int param0) {
        int var2 = 0;
        int var3 = DungeonAssault.field_K;
        int var2Lifetime1;
        if (param0 != 10) {
          return (IndexedSprite) null;
        }
        IndexedSprite var4 = new IndexedSprite(14, 11, 2);
        IndexedSprite var1 = var4;
        var4.field_i[1] = 65793;
        for (var2 = 0; var2 < 6; var2++) {
          KeyboardInput.drawIndexedVerticalSpan(var2 * 2 + 1, (byte) -75, 10 - var2, var1, 5 - var2, (byte) 1);
        }
        for (var2Lifetime1 = 6; var2Lifetime1 < 11; var2Lifetime1++) {
          KeyboardInput.drawIndexedVerticalSpan(3, (byte) -78, -var2Lifetime1 + 10, var1, 4, (byte) 1);
        }
        return var1;
    }

    public static void clearStaticReferences(boolean param0) {
        field_P = (byte[][]) null;
        field_N = null;
        field_O = null;
        field_L = null;
        field_Q = null;
        field_K = null;
        if (param0) {
          field_K = (TextTemplateVariables) null;
        }
    }

    boolean advanceDialogAnimation(byte param0) {
        int var2;
        int var3;
        boolean stackIn_13_0 = false;
        var2 = this.getTargetAlpha(78);
        if (param0 != -90) {
          this.field_R = (ModalDialogHost) null;
        }
        var3 = -this.field_U + var2;
        if (var3 > 0) {
          this.field_U = this.field_U + (8 + var3 - 1) / 8;
        }
        if (var3 < 0) {
          this.field_U = this.field_U + (-15 + var3) / 16;
        }
        stackIn_13_0 = (0 == this.field_U) && (var2 == 0) && (!this.field_T);
        return stackIn_13_0;
    }

    private final int getTargetAlpha(int param0) {
        if (param0 < 61) {
          ResourceArchive var3 = (ResourceArchive) null;
          ModalDialog.loadIndexedSpriteFramesById(0, (byte) 10, (ResourceArchive) null, -24);
        }
        return this.field_T ? this.field_R.getTopOpenDialog(32) != this ? 0 : 256 : 0;
    }

    boolean snapDialogAnimation(int param0) {
        boolean stackIn_6_0 = false;
        if (param0 != 462) {
          ModalDialog.createRightArrowCursorSprite(-12);
        }
        this.field_U = this.getTargetAlpha(98);
        stackIn_6_0 = (this.field_U == 0) && (!this.field_T);
        return stackIn_6_0;
    }

    abstract void drawDialogBackground(int param0, int param1, boolean param2);

    final UiWidget getFocusedChild(int param0) {
        UiWidget var2 = super.getFocusedChild(param0 ^ 0);
        if (var2 != null) {
          return var2;
        }
        if (param0 != -20311) {
          this.advanceDialogAnimation((byte) 104);
        }
        return (UiWidget) (this);
    }

    static {
        field_L = "Waiting for fonts";
        field_M = 2;
        field_N = new String[]{"Intimidate", "The frenzied, violent babbling of the <%0> does not make it easy for your raiders to sneak around a dungeon, but any monster they do encounter will have their <%attack> reduced by fear."};
    }
}
