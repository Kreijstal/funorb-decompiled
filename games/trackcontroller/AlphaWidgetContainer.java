/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlphaWidgetContainer extends SingleChildWidgetContainer {
    static int field_I;
    int field_H;
    static ModalDialogHost field_E;

    public static void clearStaticReferences(int param0) {
        if (param0 != -101) {
          return;
        }
        field_E = null;
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        if (param0 != 0) {
          return;
        }
        if (null == this.field_B) {
          return;
        }
        if (this.field_H == 0) {
          return;
        }
        if (this.field_H == 256) {
          this.field_B.drawWidget(param0, param1 + this.field_p, this.field_m + param2, param3 + 0);
          return;
        }
        Sprite var6 = new Sprite(this.field_B.field_x, this.field_B.field_u);
        if (param3 == 29221) {
          SecondaryNodeQueueWithCursor.pushSpriteRasterTarget((byte) -12, var6);
          this.field_B.drawWidget(param0, 0, 0, param3 + 0);
          GameShell.restoreRasterState(param3 - 29294);
          var6.drawTransparentWithOpacity(this.field_p + param1, this.field_m + param2, this.field_H);
          return;
        }
    }

    public AlphaWidgetContainer() {
        super(0, 0, 0, 0, (WidgetRenderer) null, (WidgetEventListener) null);
        this.field_H = 256;
    }

    final static void handleAccountCreationResponse(String param0, String[] param1, int param2, byte param3) {
        int var5 = 0;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var5 = TrackController.field_F ? 1 : 0;
        try {
          IndexedSpriteState.field_h = RichTextLayout.field_e;
          if (param2 != 255) {
            if (param2 < 100) {
              MouseWheelInput.field_c = ArchiveSourceManager.createAccountErrorResult((byte) 54, param2, param0);
            } else {
              if (param2 > 105) {
                MouseWheelInput.field_c = ArchiveSourceManager.createAccountErrorResult((byte) 54, param2, param0);
              } else {
                MouseWheelInput.field_c = ChatHistoryUpdates.createAccountSuggestionsResult(param1, 91);
              }
            }
          } else {
            stackIn_5_0 = !(SocketArchiveRequestConnection.field_o >= 13);
            MouseWheelInput.field_c = PackedTrackCellDirection.createAccountSuccessResult(stackIn_5_0, -21017);
          }
          if (param3 >= 93) {
            return;
          }
          field_I = -52;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_16_0 = var4;
          stackIn_16_1 = new StringBuilder().append("gl.A(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static Sprite[] buildSolidColorNineSliceSprites(int param0, int param1, int param2, int param3, int param4) {
        Sprite[] var7 = new Sprite[9];
        Sprite[] var5 = var7;
        Sprite dupTemp$0 = NodeHashTableIterator.createSolidSquareSprite(param0, param1, (byte) 104);
        var7[6] = dupTemp$0;
        var5[3] = dupTemp$0;
        var5[2] = dupTemp$0;
        var5[1] = dupTemp$0;
        var5[0] = dupTemp$0;
        Sprite dupTemp$1 = NodeHashTableIterator.createSolidSquareSprite(param2, param1, (byte) -74);
        var7[8] = dupTemp$1;
        var5[7] = dupTemp$1;
        var5[5] = dupTemp$1;
        int var6 = 87 % ((-23 - param3) / 37);
        if (param4 != 0) {
          var7[4] = NodeHashTableIterator.createSolidSquareSprite(param4, 64, (byte) 104);
        }
        return var5;
    }

    AlphaWidgetContainer(UiWidget param0) {
        super(param0.field_p, param0.field_m, param0.field_x, param0.field_u, (WidgetRenderer) null, (WidgetEventListener) null);
        try {
          param0.setBounds(this.field_u, -3050, 0, this.field_x, 0);
          this.field_H = 256;
          this.field_B = param0;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "gl.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
