/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StrongCacheEntry extends WeightedCacheEntry {
    static String field_H;
    static byte[] field_G;
    private Object field_J;
    static PcmStreamMixer field_E;
    static int[] field_F;
    static String field_D;
    static int field_I;

    StrongCacheEntry(Object param0, int param1) {
        super(param1);
        try {
          this.field_J = param0;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "oq.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void showConnectingAccountAction(boolean param0) {
        DialogMessagePane.setPendingAccountAction(-14, 4);
        if (!param0) {
          CharSequence[] var2 = (CharSequence[]) null;
          StrongCacheEntry.concatenateTextSegments((CharSequence[]) null, 95);
        }
    }

    final static void openClientContextMenu(ScrollableWidgetPane param0, int param1, int param2, int param3, String param4, int[] param5, UiPanel param6, long param7, String param8) {
        try {
          if (param2 != 4462) {
            StrongCacheEntry.fillRasterRow(-92, 42, (byte) 11, 8, -120);
          }
          AlphaWidgetContainer.field_M = param0;
          ContactNamePrompt.field_Lb = new PlayerContextMenu(param6, param7, param8, param4, param3, param1, param5);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "oq.K(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ',' + (param8 != null ? "{...}" : "null") + ')');
        }
    }

    final static AccountServiceResult createAccountSuggestionsResult(int param0, String[] param1) {
        AccountServiceResult var2 = null;
        RuntimeException var2_ref = null;
        AccountServiceResult stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = new AccountServiceResult(false);
          if (param0 != -11) {
            field_H = (String) null;
          }
          var2.suggestions = param1;
          stackIn_3_0 = var2;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("oq.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void fillRasterRow(int param0, int param1, byte param2, int param3, int param4) {
        if (param0 >= param1) {
          RasterSpanAndClientResources.fillRasterSpan(-82, param1, HighscoreSummaryRow.field_e[param3], param0, param4);
          if (param2 >= -40) {
            field_H = (String) null;
            return;
          }
          return;
        }
        RasterSpanAndClientResources.fillRasterSpan(-110, param0, HighscoreSummaryRow.field_e[param3], param1, param4);
        if (param2 >= -40) {
          field_H = (String) null;
          return;
        }
    }

    final static String concatenateTextSegments(CharSequence[] param0, int param1) {
        RuntimeException var2 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 <= 23) {
            field_E = (PcmStreamMixer) null;
          }
          stackIn_3_0 = ValidationStatusIcon.joinTextRange(param0.length, 0, param0, 1039685793);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("oq.I(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final Object getCachedValue(byte param0) {
        if (param0 != 121) {
          field_D = (String) null;
          return this.field_J;
        }
        return this.field_J;
    }

    final static void showLoginResponseNotice(byte param0, String param1, int param2) {
        int var3_int = 0;
        try {
          if (param0 != 102) {
            field_H = (String) null;
          }
          ContactNamePrompt.field_Ib = false;
          PacketBuffer.field_t = false;
          if (null != BirthDateValidator.field_l) {
            if (!BirthDateValidator.field_l.field_I) {
              return;
            }
            if (param2 != 8) {
            } else {
              param2 = 2;
              if (!ArchiveNetworkClient.field_e) {
                param1 = KaleidoscopeTextureFilter.field_y;
              } else {
                param1 = ValidationStatusIcon.field_M;
              }
              LoginDialogState.field_d.setAccountAndClearPassword((byte) -79, ArchiveIndex.field_u);
            }
            var3_int = 1;
            if (param2 == 10) {
              SpriteOffsetsAndLobbyNotice.showAccountNameDialog((byte) 83);
              var3_int = 0;
            }
            if (var3_int != 0) {
              if (ContactNamePrompt.field_Ib) {
                param1 = Vertigo2.substituteIndexedPlaceholders(new String[]{param1}, MatchResultsRequest.field_o, -128);
              }
              if (LoginFlowResources.field_a) {
                param1 = LevelRenderer.field_m;
              }
              BirthDateValidator.field_l.showResult(param2, true, param1);
            }
            if (param2 != 256 &&
              param2 != 10 &&
              !ArchiveNetworkClient.field_e) {
              LoginDialogState.field_d.clearCredentials(15);
              return;
            }
          }
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "oq.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final boolean isSoftReference(int param0) {
        if (param0 != 0) {
          return false;
        }
        return false;
    }

    public static void resetStaticState(boolean param0) {
        field_H = null;
        field_G = null;
        field_D = null;
        field_F = null;
        field_E = null;
        if (param0) {
          field_I = 116;
        }
    }

    static {
        field_D = "Won";
        field_H = "Offer unrated rematch";
        field_F = new int[128];
    }
}
