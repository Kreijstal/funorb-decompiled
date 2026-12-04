/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscorePlayerNameRecord {
    String field_d;
    String field_a;
    static int field_g;
    static String field_f;
    boolean field_e;
    static String field_b;
    static String field_c;

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_c = null;
        if (param0 <= 44) {
          return;
        }
        field_b = null;
    }

    final static void drawDialogBackdropAndLayers(boolean param0, boolean param1, boolean param2) {
        if (!param2) {
          SoftwareRasterizer.clearRaster();
          ByteStorage.drawAccountOverlayWidgets(param2, (byte) -106);
          if (param0) {
            field_b = (String) null;
            return;
          }
          return;
        }
        SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_i, SoftwareRasterizer.field_c, 0, 192);
        ByteStorage.drawAccountOverlayWidgets(param2, (byte) -106);
        if (param0) {
          field_b = (String) null;
          return;
        }
    }

    final static boolean isFriendByName(String param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = 78 % ((param1 - 20) / 32);
          stackIn_3_0 = (null != DualLinkNode.findFriendByName(param0, (byte) -47));
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("mj.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_b = "Click";
        field_c = "Legend says that those who hear the screams of the banshee are marked for death.<br><br>If this monster detects a raider, its wail will alert monsters in adjacent rooms, increasing their <%detect> by 2.<br><br>Defeated raiders permanently lose 1 <%attack>.";
    }
}
