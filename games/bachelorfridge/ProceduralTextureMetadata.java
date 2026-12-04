/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProceduralTextureMetadata {
    int field_b;
    short field_g;
    boolean field_f;
    boolean field_d;
    static RatedGameAndNextLabels[] field_e;
    boolean field_a;
    static int[][] field_c;

    public static void releaseStatics(int param0) {
        if (param0 != -5377) {
          ProceduralTextureMetadata.storeLoginRandomData(117);
          field_e = null;
          field_c = (int[][]) null;
          return;
        }
        field_e = null;
        field_c = (int[][]) null;
    }

    final static void openAccountLoginDialog(boolean param0) {
        InsanoSauceSpecial.resetLobbyChatFilters(false);
        ImageProducerRasterBuffer.field_j = param0 ? true : false;
        CreaturePartTransform.field_i = true;
        DirectionalCreatureSpriteReveal.field_m.closeAllDialogs((byte) -66);
        HorizontalGradientOperator.showAccountPrompt(false, RaiseEvent.field_r, false);
    }

    final static void storeLoginRandomData(int param0) {
        try {
          Exception var1 = null;
          Throwable decompiledCaughtException = null;
          if (null != MatchResultBattleUpdate.field_n) {
            try {
              MatchResultBattleUpdate.field_n.seek(0L, (byte) -108);
              MatchResultBattleUpdate.field_n.write(-96, BrickPatternOperator.field_m.position, BrickPatternOperator.field_m.payload, 24);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var1 = (Exception) (Object) decompiledCaughtException;
              if (param0 <= 44) {
                return;
              }
              BrickPatternOperator.field_m.position = BrickPatternOperator.field_m.position + 24;
              return;
            }
          }
          if (param0 <= 44) {
            return;
          }
          BrickPatternOperator.field_m.position = BrickPatternOperator.field_m.position + 24;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void openServerListPage(java.applet.Applet param0, boolean param1) {
        try {
          java.net.URL var2 = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (param1) {
              field_c = (int[][]) null;
            }
            try {
              var2 = new java.net.URL(param0.getCodeBase(), "toserverlist.ws");
              param0.getAppletContext().showDocument(SetBoardTileTimers.applyAppletSessionOverrides(var2, (byte) -125, param0), "_top");
              return;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("gma.A(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_e = new RatedGameAndNextLabels[8];
    }
}
