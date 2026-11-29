/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClearRockEditorTool implements MineEditorAction {
    static String field_b;
    static String field_c;
    static String field_a;

    public static void clearSharedTileTextAndArtwork(int param0) {
        field_c = null;
        if (param0 != -9392) {
          ClearRockEditorTool.notifyBrowserResizeState((byte) -55, 29);
          field_a = null;
          field_b = null;
          return;
        }
        field_a = null;
        field_b = null;
    }

    final static void notifyBrowserResizeState(byte param0, int param1) {
        try {
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          if (param0 >= -95) {
            ClearRockEditorTool.notifyBrowserResizeState((byte) 52, -104);
          }
          try {
            JavaScriptBridge.callWithArguments("resizing", RichTextLayout.getActiveApplet(-117), 16715, new Object[]{new Integer(param1)});
          } catch (java.lang.Throwable decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void writeConnectionPreamble(int param0, PacketBuffer param1, int param2, int param3, int param4) {
        param1.writeByte(12, 25564);
        param1.writeShort((byte) 121, 17);
        param1.writeShort((byte) 122, param0);
        param1.writeShort((byte) 121, param3);
        if (param4 >= -34) {
          return;
        }
        try {
          param1.writeByte(param2, 25564);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "le.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    public final void activateEditorAction(boolean param0) {
        SecondaryNodeDequeIterator.field_a = 0;
        PlaceGoldOreEditorTool.field_a = 2;
        if (param0) {
          field_b = (String) null;
        }
    }

    final static SavedDataWriteRequest queueSavedDataWrite(int param0, byte[] param1, int param2) {
        SavedDataWriteRequest var3 = null;
        RuntimeException var3_ref = null;
        SavedDataWriteRequest stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new SavedDataWriteRequest(param1);
          DecodedSpriteFrames.field_a.addLast((byte) -92, var3);
          if (param0 != 0) {
            field_a = (String) null;
          }
          MineHintAndSpriteState.writeSavedDataPacket(var3, param2, param0 ^ -123);
          stackIn_3_0 = var3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("le.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void clearStaticReferences(int param0) {
        if (param0 != 8952) {
          field_b = (String) null;
        }
    }

    public final String getEditorActionLabel(byte param0) {
        int var2 = 100 / ((param0 + 33) / 62);
        return "Make Rock Empty";
    }

    static {
        field_c = "Ranking: Iceman";
        field_b = "Unpacking sound effects";
        field_a = "We closed the connection because the game was left unattended for 20 minutes. Please feel free to reconnect immediately if you are there.";
    }
}
