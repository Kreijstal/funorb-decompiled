/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ToggleCheckboxWidget extends InteractiveWidget {
    static String field_O;
    static AsyncUrlDownload field_M;
    static LobbyWidget field_P;
    static String field_N;
    static String field_Q;

    private ToggleCheckboxWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        try {
          this.field_n = FullscreenFocusCanvas.field_a.field_k;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ki.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void drawActiveChessMatch(int param0, boolean param1) {
        int stackIn_10_0 = 0;
        boolean stackIn_11_1 = false;
        int stackIn_19_0 = 0;
        boolean stackIn_20_1 = false;
        int stackIn_29_0 = 0;
        boolean stackIn_30_1 = false;
        int stackIn_37_0 = 0;
        boolean stackIn_38_1 = false;
        if (MatchingFieldValidator.field_p != null) {
          MatchingFieldValidator.field_p.drawChessMatchFrame(param0 ^ 16777215, param1);
        }
        if (LobbyScrollbar.field_Lb == null) {
          if (param0 == 0) {
            if (SocketConnector.field_e &&
              DequeWidgetContainer.field_D) {
              stackIn_29_0 = -7093;
              stackIn_30_1 = (param1) && (ChessMatchStatsSubmission.shouldDrawClientFrame(true));
              DebouncedFieldValidator.drawLobbyLayers(stackIn_29_0, stackIn_30_1);
            }
            return;
          }
          ToggleCheckboxWidget.clearCheckboxAndClientReferences(false);
          if (SocketConnector.field_e &&
            DequeWidgetContainer.field_D) {
            stackIn_37_0 = -7093;
            stackIn_38_1 = (param1) && (ChessMatchStatsSubmission.shouldDrawClientFrame(true));
            DebouncedFieldValidator.drawLobbyLayers(stackIn_37_0, stackIn_38_1);
          }
          return;
        }
        LobbyScrollbar.field_Lb.drawChessMatchFrame(16777215, param1);
        if (param0 == 0) {
          if (SocketConnector.field_e &&
            DequeWidgetContainer.field_D) {
            stackIn_10_0 = -7093;
            stackIn_11_1 = (param1) && (ChessMatchStatsSubmission.shouldDrawClientFrame(true));
            DebouncedFieldValidator.drawLobbyLayers(stackIn_10_0, stackIn_11_1);
          }
          return;
        }
        ToggleCheckboxWidget.clearCheckboxAndClientReferences(false);
        if (!SocketConnector.field_e) {
          return;
        }
        if (!DequeWidgetContainer.field_D) {
          return;
        }
        stackIn_19_0 = -7093;
        stackIn_20_1 = (param1) && (ChessMatchStatsSubmission.shouldDrawClientFrame(true));
        DebouncedFieldValidator.drawLobbyLayers(stackIn_19_0, stackIn_20_1);
    }

    final void activateFromInput(int param0, boolean param1, int param2, int param3) {
        this.field_I = !this.field_I ? true : false;
        super.activateFromInput(param0, param1, param2, param3);
    }

    public static void clearCheckboxAndClientReferences(boolean param0) {
        field_N = null;
        field_Q = null;
        if (param0) {
          field_O = null;
          field_P = null;
          field_M = null;
          return;
        }
        ToggleCheckboxWidget.drawActiveChessMatch(-59, true);
        field_O = null;
        field_P = null;
        field_M = null;
    }

    ToggleCheckboxWidget(String param0, WidgetEventListener param1, boolean param2) {
        this(param0, param1);
        try {
          this.field_I = param2 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ki.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void clearMeshFaceBucketCounts(int param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = Chess.field_G;
        try {
          var5 = FullscreenStatusDialog.field_eb;
          var1 = var5;
          var2 = param0;
          var3 = var5.length;
          while (var2 < var3) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1_ref), "ki.CA(" + param0 + ')');
        }
    }

    private ToggleCheckboxWidget(String param0, WidgetEventListener param1) {
        this(param0, FullscreenFocusCanvas.field_a.field_a, param1);
        try {
          this.field_n = FullscreenFocusCanvas.field_a.field_k;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ki.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_O = "Ask to join <%0>'s game";
        field_Q = "To server list";
        field_N = "Enter name of player to add to list";
    }
}
