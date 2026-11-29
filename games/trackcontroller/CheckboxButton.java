/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxButton extends ButtonWidget {
    static Archive field_I;

    private CheckboxButton(String param0, WidgetEventListener param1) {
        this(param0, EditableTextField.field_O.field_h, param1);
        try {
          this.field_y = EditableTextField.field_O.field_j;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ed.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private CheckboxButton(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        try {
          this.field_y = EditableTextField.field_O.field_j;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ed.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void handleAccountValidationResult(String[] args, int param1, String param2, byte param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        String[] var5 = null;
        int var6 = 0;
        String[] var7 = null;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = TrackController.field_F ? 1 : 0;
        try {
          var4_int = 67 / ((param3 + 20) / 57);
          ProgressDialog.field_X = RichTextLayout.field_e;
          if (param1 == 255) {
            stackIn_5_0 = !(SocketArchiveRequestConnection.field_o >= 13);
            ByteStorage.field_c = PackedTrackCellDirection.createAccountSuccessResult(stackIn_5_0, -21017);
            var7 = (String[]) null;
            RankingResponseHandler.publishAccountNameSuggestions((String[]) null, (byte) -93);
            return;
          }
          if (100 > param1) {
            ByteStorage.field_c = ArchiveSourceManager.createAccountErrorResult((byte) -118, param1, param2);
            return;
          }
          if (param1 > 105) {
            ByteStorage.field_c = ArchiveSourceManager.createAccountErrorResult((byte) -118, param1, param2);
            return;
          }
          var5 = args;
          RankingResponseHandler.publishAccountNameSuggestions(var5, (byte) -98);
          ByteStorage.field_c = ChatHistoryUpdates.createAccountSuggestionsResult(args, 74);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_14_0 = var4;
          stackIn_14_1 = new StringBuilder().append("ed.HA(");
          if (args == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void refreshSessionMenu(byte param0) {
        if (!LeaderboardPlayerName.isSessionMenuActive(15)) {
          return;
        }
        CrossMarkCheckboxRenderer.showSessionMenu((byte) 111, 4, false);
        if (param0 > -91) {
          field_I = (Archive) null;
        }
    }

    public static void clearGameStringArchiveReference(int param0) {
        field_I = null;
        if (param0 != -3621) {
          String var2 = (String) null;
          CheckboxButton.handleAccountValidationResult((String[]) null, 26, (String) null, (byte) 99);
        }
    }

    final void activate(int param0, int param1, int param2, int param3) {
        this.field_G = !this.field_G ? true : false;
        super.activate(param0, param1, param2, param3);
    }

    CheckboxButton(String param0, WidgetEventListener param1, boolean param2) {
        this(param0, param1);
        try {
          this.field_G = param2 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ed.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
    }
}
