/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyAndRasterUtilities {
    static int field_c;
    static String field_a;
    static ArgbSprite field_f;
    static String field_e;
    static int[] field_g;
    static GameplayScreen field_d;
    static Sprite[] field_b;

    public static void clearStaticReferences(int param0) {
        field_g = null;
        field_f = null;
        field_a = null;
        field_b = null;
        field_e = null;
        field_d = null;
        if (param0 >= -33) {
          field_b = (Sprite[]) null;
        }
    }

    final static boolean isAccountTextValidationPending(int param0) {
        if (param0 != 132199140) {
          return true;
        }
        return !DisplayMode.field_c.isValidationComplete((byte) -105) ? true : false;
    }

    final static void compactFaceDepthBuckets(int param0) {
        int var2 = 0;
        int var1_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var4 = Vertigo2.field_L ? 1 : 0;
        try {
          var1_int = LoginDialogState.field_g[param0];
          for (var2 = 1; LoginDialogState.field_g.length > var2; var2++) {
            var3 = LoginDialogState.field_g[var2];
            ArrayBlockSupport.copyIntRange(DropTargetWidgetContainer.field_K, var2 << 4, DropTargetWidgetContainer.field_K, var1_int, var3);
            var1_int = var1_int + var3;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1), "ln.E(" + param0 + ')');
        }
    }

    final static LobbyRoom findLobbyGameById(int param0, int param1) {
        if (param0 == 0) {
          return null != LobbyConnectionState.field_b ? (LobbyRoom) (LobbyConnectionState.field_b.get(param0 + 3661, (long)param1)) : null;
        }
        LobbyAndRasterUtilities.restoreRasterState(29);
        return null != LobbyConnectionState.field_b ? (LobbyRoom) (LobbyConnectionState.field_b.get(param0 + 3661, (long)param1)) : null;
    }

    final static void restoreRasterState(int param0) {
        RasterStateSnapshot var1 = (RasterStateSnapshot) (ClientRuntimeState.field_v.removeFirst((byte) 92));
        if (param0 != -28558) {
          LobbyAndRasterUtilities.findLobbyGameById(101, 106);
          if (var1 == null) {
            throw new IllegalStateException();
          }
          SoftwareRasterizer.setRasterBuffer(var1.field_n, var1.field_r, var1.field_o);
          SoftwareRasterizer.setClip(var1.field_q, var1.field_x, var1.field_u, var1.field_v);
          var1.field_n = null;
          QuickChatMenuBuilder.field_b.addFirst(var1, false);
          return;
        }
        if (var1 == null) {
          throw new IllegalStateException();
        }
        SoftwareRasterizer.setRasterBuffer(var1.field_n, var1.field_r, var1.field_o);
        SoftwareRasterizer.setClip(var1.field_q, var1.field_x, var1.field_u, var1.field_v);
        var1.field_n = null;
        QuickChatMenuBuilder.field_b.addFirst(var1, false);
    }

    static {
        field_a = "Confirm Password: ";
        field_e = "Add <%0> to friend list";
    }
}
