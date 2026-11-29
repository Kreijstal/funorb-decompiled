/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameMenuOption {
    static int field_h;
    int field_b;
    static String field_c;
    int field_f;
    static int[] field_g;
    int field_d;
    int field_j;
    static int[] field_e;
    int field_i;
    String field_a;

    final static void continueAsGuest(int param0) {
        AccountTextValue.showProgressNotice(0);
        DefaultTextWidgetRenderer.setPendingAccountAction((byte) -117, 4);
        if (param0 != 1849965346) {
          GameMenuOption.releaseLoadingBarResources(51);
        }
    }

    final static void decodePackedMatchStatistics(PacketBuffer param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_intLifetime1;
        int var2_intLifetime2;
        try {
          AccountNameAvailabilityValidator.field_h = param0.readUnsignedShort((byte) 25) << 5;
          var2_int = param0.readUnsignedByte(32);
          WidgetStyleProperties.field_R = (7 & var2_int) << 18;
          AccountNameAvailabilityValidator.field_h = AccountNameAvailabilityValidator.field_h + (var2_int >> 3);
          WidgetStyleProperties.field_R = WidgetStyleProperties.field_R + (param0.readUnsignedShort((byte) 25) << 2);
          var2_intLifetime1 = param0.readUnsignedByte(32);
          WidgetStyleProperties.field_R = WidgetStyleProperties.field_R + (var2_intLifetime1 >> 6);
          CanvasAndOverlaySupport.field_d = var2_intLifetime1 << 15 & 2064384;
          CanvasAndOverlaySupport.field_d = CanvasAndOverlaySupport.field_d + (param0.readUnsignedByte(32) << 7);
          var2_intLifetime2 = param0.readUnsignedByte(32);
          CanvasAndOverlaySupport.field_d = CanvasAndOverlaySupport.field_d + (var2_intLifetime2 >> 1);
          PlayerShip.field_gb = var2_intLifetime2 << 16 & 65536;
          PlayerShip.field_gb = PlayerShip.field_gb + param0.readUnsignedShort((byte) 25);
          if (param1 == -45) {
            return;
          }
          GameMenuOption.releaseLoadingBarResources(112);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_5_0 = var2;
          stackIn_5_1 = new StringBuilder().append("bd.D(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_g = null;
        field_e = null;
        field_c = null;
        if (!param0) {
          field_c = (String) null;
        }
    }

    GameMenuOption(int param0, String param1, BitmapFont param2) {
        try {
          this.field_d = param0;
          this.field_a = param1;
          this.field_f = 100 + param2.stringWidth(this.field_a);
          this.field_i = 30;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "bd.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void releaseLoadingBarResources(int param0) {
        PasswordFieldRenderer.field_z = null;
        if (param0 != -4487) {
          return;
        }
        IntrusiveNodeHashTable.field_f = null;
    }

    static {
        field_c = "Loading extra data";
        field_g = new int[128];
    }
}
