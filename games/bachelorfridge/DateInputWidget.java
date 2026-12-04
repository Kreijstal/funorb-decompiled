/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class DateInputWidget extends WidgetContainer implements FieldValidatorProvider {
    private BirthDateValidator field_F;
    static String field_D;
    static String[] field_E;
    static String field_H;
    static boolean field_I;
    static IntPoint[] field_C;
    static IndexedSprite[] field_G;

    abstract int getDay(byte param0);

    void setDateValidator(BirthDateValidator param0, byte param1) {
        if (param1 <= 111) {
          return;
        }
        try {
          this.field_F = param0;
          this.field_F.field_e = this;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "sh.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void handleAchievementResponsePacket(int param0) {
        int var8 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        BitPacketBuffer var2 = null;
        int var3 = 0;
        int[] var4 = null;
        int[] var5 = null;
        BitPacketBuffer var6 = null;
        int var7 = 0;
        int var9 = 0;
        int[] var11 = null;
        int[] var12 = null;
        CircleSectorRasterizer var13 = null;
        ClientSurfaceAndLobbyLabels var14 = null;
        ClientSurfaceAndLobbyLabels var15 = null;
        var9 = BachelorFridge.field_y;
        try {
          var1_int = -96 / ((19 - param0) / 53);
          var2 = BrickPatternOperator.field_m;
          var3 = var2.readUnsignedByte(16711935);
          if (var3 == 0) {
            var12 = TextLayout.createEightWordStateArray((byte) 123);
            var4 = var12;
            var11 = var12;
            var5 = var11;
            var6 = var2;
            var7 = ((PacketBuffer) ((Object) var6)).readUnsignedByte(16711935);
            for (var8 = 0; var7 > var8; var8++) {
              var11[var8] = ((PacketBuffer) ((Object) var6)).readInt(-61);
            }
            var14 = (ClientSurfaceAndLobbyLabels) (LobbyChatEntry.field_l.beginForward((byte) 90));
            if (var14 == null) {
              GameStartedAndIgnoreListState.closeAccountTransport((byte) -70);
              return;
            }
            var14.field_m = var4;
            var14.field_j = true;
            var14.unlink(false);
            return;
          }
          if (var3 == 1) {
            var13 = (CircleSectorRasterizer) (IntrusiveDeque.field_d.beginForward((byte) 90));
            if (var13 != null) {
              var13.unlink(false);
              return;
            }
            GameStartedAndIgnoreListState.closeAccountTransport((byte) -99);
            return;
          }
          if (var3 != 2) {
            SpiltMilkEvent.reportClientError(1, "A1: " + CreatureFeedingTutorialLesson.formatIncomingPacketDiagnostics((byte) -108), (Throwable) null);
            GameStartedAndIgnoreListState.closeAccountTransport((byte) -115);
            return;
          }
          var15 = (ClientSurfaceAndLobbyLabels) (LobbyChatEntry.field_l.beginForward((byte) 90));
          if (var15 == null) {
            GameStartedAndIgnoreListState.closeAccountTransport((byte) -100);
            return;
          }
          var15.field_m = TextLayout.createEightWordStateArray((byte) 113);
          var15.field_j = true;
          var15.unlink(false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "sh.T(" + param0 + ')');
        }
    }

    abstract boolean isDateEmpty(int param0);

    DateInputWidget(int param0, int param1, int param2, int param3, WidgetRenderer param4) {
        super(param0, param1, param2, param3, param4);
    }

    abstract int getMonthIndex(byte param0);

    public final FieldValidator getFieldValidator(int param0) {
        if (param0 != 16728128) {
          return (FieldValidator) null;
        }
        return (FieldValidator) ((Object) this.field_F);
    }

    public static void releaseStatics(byte param0) {
        field_G = null;
        field_E = null;
        field_H = null;
        field_C = null;
        if (param0 != -92) {
          return;
        }
        field_D = null;
    }

    abstract int getYear(int param0);

    static {
        field_E = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        field_H = "Show all private chat";
        field_I = true;
        field_D = "Passwords can only contain letters and numbers";
    }
}
