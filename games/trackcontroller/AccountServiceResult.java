/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountServiceResult {
    static String field_d;
    String message;
    boolean success;
    boolean field_f;
    String[] suggestions;
    int statusCode;

    final static void restartLoginForRegistration(int param0) {
        PendingBytePairRequest.resetAccountLoginState(640);
        SavedRasterState.field_o = true;
        TrackAnimationParticle.field_i = true;
        AlphaWidgetContainer.field_E.closeAllDialogs(24910);
        MidiPlayer.showAccountLoginDialog(FullscreenAndProjectionSupport.field_c, false, -16257);
        if (param0 != -27958) {
          AccountServiceResult.clearLoadingBarResources((byte) -82);
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 <= 6) {
          AccountServiceResult.clearMeshFaceBucketCounts((byte) -57);
        }
        field_d = null;
    }

    final static void clearLoadingBarResources(byte param0) {
        int var1 = 82 % ((param0 - 2) / 59);
        WeightedObjectCache.field_i = null;
        SpriteBackedButtonRenderer.field_s = null;
    }

    final static SocialContactEntry findIgnoredPlayerByName(byte param0, String param1) {
        String var2 = null;
        SocialContactEntry var3 = null;
        String var4 = null;
        int var5 = 0;
        CharSequence var6 = null;
        CharSequence var7 = null;
        SocialContactEntry stackIn_17_0 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var5 = TrackController.field_F ? 1 : 0;
        try {
          if (InheritableWidgetStyle.field_cb == null) {
            return null;
          }
          var6 = (CharSequence) ((Object) param1);
          var2 = CanvasInputAndProgressSupport.normalizeAccountName(var6, -11133);
          if (param0 < 122) {
            field_d = (String) null;
          }
          if (var2 == null) {
            var2 = param1;
          }
          var3 = (SocialContactEntry) (InheritableWidgetStyle.field_cb.getFirstNodeWithMatchingKey(-1, (long)var2.hashCode()));
          while (true) {
            if (var3 == null) {
              return null;
            }
            var7 = (CharSequence) ((Object) var3.field_jb);
            var4 = CanvasInputAndProgressSupport.normalizeAccountName(var7, -11133);
            if (var4 == null) {
              var4 = var3.field_jb;
            }
            if (!var4.equals(var2)) {
              var3 = (SocialContactEntry) (InheritableWidgetStyle.field_cb.nextNodeWithMatchingKey(-1));
              continue;
            }
            break;
          }
          stackIn_17_0 = var3;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_22_0 = var2_ref;
          stackIn_22_1 = new StringBuilder().append("nj.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final static void clearMeshFaceBucketCounts(byte param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = TrackController.field_F ? 1 : 0;
        try {
          var5 = SingleChildWidgetContainer.field_F;
          var1 = var5;
          var2 = 0;
          var3 = var5.length;
          while (var3 > var2) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
          }
          if (param0 != 125) {
            field_d = (String) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1_ref), "nj.C(" + param0 + ')');
        }
    }

    final static void appendBoundedChatHistory(ChatMessageRecord param0, byte param1) {
        int dupTemp$3 = 0;
        int dupTemp$0 = 0;
        int var3 = 0;
        int incrementValue$2 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var5 = TrackController.field_F ? 1 : 0;
        try {
          for (var2_int = 0; var2_int < 3; var2_int++) {
            ProgressDialog.field_T[var2_int] = 0;
          }
          for (var2_intLifetime1 = 0; var2_intLifetime1 < ProgressDialog.field_ab; var2_intLifetime1++) {
            if (~LoginPanel.field_C[var2_intLifetime1].field_e == ~param0.field_e) {
              dupTemp$3 = LoginPanel.field_C[var2_intLifetime1].getChatHistoryCategory((byte) -111);
              ProgressDialog.field_T[dupTemp$3] = ProgressDialog.field_T[dupTemp$3] + 1;
            }
          }
          if (param1 < 16) {
            field_d = (String) null;
          }
          dupTemp$0 = param0.getChatHistoryCategory((byte) -94);
          ProgressDialog.field_T[dupTemp$0] = ProgressDialog.field_T[dupTemp$0] + 1;
          var2_intLifetime2 = 0;
          for (var3 = 0; var3 < ProgressDialog.field_ab; var3++) {
            boolean decompiledFrameRemainder0 = true;
            if (param0.field_e == LoginPanel.field_C[var3].field_e) {
              var4 = LoginPanel.field_C[var3].getChatHistoryCategory((byte) -123);
              if (NetworkArchiveRequest.field_y < ProgressDialog.field_T[var4]) {
                ProgressDialog.field_T[var4] = ProgressDialog.field_T[var4] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              incrementValue$2 = var2_intLifetime2;
              var2_intLifetime2++;
              LoginPanel.field_C[incrementValue$2] = LoginPanel.field_C[var3];
            }
          }
          ProgressDialog.field_ab = var2_intLifetime2;
          fieldTemp$1 = ProgressDialog.field_ab;
          ProgressDialog.field_ab = ProgressDialog.field_ab + 1;
          LoginPanel.field_C[fieldTemp$1] = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_25_0 = var2;
          stackIn_25_1 = new StringBuilder().append("nj.E(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(')').toString());
        }
    }

    AccountServiceResult(boolean param0) {
        this.success = param0 ? true : false;
    }

    static {
        field_d = "Score: ";
    }
}
