/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseDefinition extends DualLinkNode {
    static String field_v;
    static String field_o;
    static BufferedSocket field_u;
    int[] field_r;
    static char[] field_q;
    private int[][] field_t;
    private String[] field_s;
    static String field_w;
    static String field_x;
    private int[] field_p;

    private final void decodePhraseField(PacketBuffer param0, int param1, boolean param2) {
        int[] array$0 = null;
        int var8 = 0;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        QuickChatParameterType var7 = null;
        int var9 = 0;
        var9 = TrackController.field_F ? 1 : 0;
        try {
          if (param1 == 1) {
            this.field_s = DelegatingCanvas.splitStringOnCharacter(param0.readString(0), '<', (byte) -94);
          } else {
            if (2 == param1) {
              var4_int = param0.readUnsignedByte(16383);
              this.field_r = new int[var4_int];
              for (var5 = 0; var5 < var4_int; var5++) {
                this.field_r[var5] = param0.readUnsignedShort((byte) -66);
              }
            } else {
              if (param1 == 3) {
                var4_int = param0.readUnsignedByte(16383);
                this.field_p = new int[var4_int];
                this.field_t = new int[var4_int][];
                for (var5 = 0; var4_int > var5; var5++) {
                  var6 = param0.readUnsignedShort((byte) -79);
                  var7 = QuickChatParameterLookup.findQuickChatParameterType(var6, (byte) 25);
                  if (var7 != null) {
                    this.field_p[var5] = var6;
                    array$0 = new int[var7.field_b];
                    this.field_t[var5] = array$0;
                    for (var8 = 0; var7.field_b > var8; var8++) {
                      this.field_t[var5][var8] = param0.readUnsignedShort((byte) -78);
                    }
                  }
                }
              } else {
                if (param1 != 4) {
                }
              }
            }
          }
          if (param2) {
            QuickChatPhraseDefinition.publishKeyState(-53);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_22_0 = var4;
          stackIn_22_1 = new StringBuilder().append("ob.H(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_x = null;
        field_w = null;
        field_u = null;
        field_o = null;
        if (param0 != -68) {
          field_q = (char[]) null;
        }
        field_q = null;
        field_v = null;
    }

    final static void setAppletStartupMarker(int param0, java.applet.Applet param1) {
        String var2 = null;
        String var3 = null;
        long var4 = 0L;
        try {
          ResizableModalDialog.field_R = true;
          var2 = "tuhstatbut";
          var3 = "rvnadlm";
          var4 = -1L;
          if (param0 != 209) {
            field_w = (String) null;
          }
          PendingProgressSubmission.writeBrowserCookie(var3, var4, param1, var2, 1000);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ob.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final String formatPhrasePreview(byte param0) {
        int var3 = 0;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        int var4 = TrackController.field_F ? 1 : 0;
        if (param0 != 2) {
          this.formatPhrasePreview((byte) 10);
        }
        StringBuilder var5 = new StringBuilder(80);
        StringBuilder var2 = var5;
        if (this.field_s == null) {
          return "";
        }
        StringBuilder discarded$0 = var5.append(this.field_s[0]);
        for (var3 = 1; var3 < this.field_s.length; var3++) {
          discarded$1 = var2.append("...");
          discarded$2 = var5.append(this.field_s[var3]);
        }
        return var2.toString();
    }

    final void decode(boolean param0, PacketBuffer param1) {
        int var3_int = 0;
        int var4 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = TrackController.field_F ? 1 : 0;
        try {
          if (param0) {
            field_x = (String) null;
          }
          while (true) {
            var3_int = param1.readUnsignedByte(16383);
            if (var3_int == 0) {
              return;
            }
            this.decodePhraseField(param1, var3_int, false);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("ob.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static void showLoadingProgressDialog(boolean param0, int param1, float param2, String param3) {
        if (param1 != 209) {
          return;
        }
        try {
          if (null == GameScreenState.field_e) {
            GameScreenState.field_e = new ProgressDialog(AlphaWidgetContainer.field_E, AsyncRequest.field_r);
            AlphaWidgetContainer.field_E.showDialog((byte) -97, GameScreenState.field_e);
          }
          GameScreenState.field_e.setProgress(param3, (byte) 88, param0, param2);
          SoftwareRasterizer.clearRaster();
          DiskArchiveRequest.drawAllDialogLayers(true, 66);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ob.K(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final void markLinkedPhrasesAsExtended(int param0) {
        int var2 = 0;
        int var3 = TrackController.field_F ? 1 : 0;
        if (param0 != 32768) {
          field_u = (BufferedSocket) null;
        }
        if (null != this.field_r) {
          for (var2 = 0; var2 < this.field_r.length; var2++) {
            this.field_r[var2] = SingleChildWidgetContainer.bitwiseOr(this.field_r[var2], 32768);
          }
        }
    }

    final static SocialContactEntry findPrimaryContactByName(int param0, String param1) {
        int var2_int = 0;
        String var3 = null;
        SocialContactEntry var4 = null;
        String var5 = null;
        int var6 = 0;
        CharSequence var7 = null;
        CharSequence var8 = null;
        Object stackIn_7_0 = null;
        Object stackIn_10_0 = null;
        SocialContactEntry stackIn_16_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var6 = TrackController.field_F ? 1 : 0;
        try {
          if (null == LeaderboardPlayerName.field_d) {
            return null;
          }
          if (param1 == null) {
            return null;
          }
          if (param1.length() == 0) {
            stackIn_7_0 = null;
            return (SocialContactEntry) (stackIn_7_0);
          }
          var2_int = -100 % ((-10 - param0) / 50);
          var7 = (CharSequence) ((Object) param1);
          var3 = CanvasInputAndProgressSupport.normalizeAccountName(var7, -11133);
          if (var3 == null) {
            stackIn_10_0 = null;
            return (SocialContactEntry) (stackIn_10_0);
          }
          var4 = (SocialContactEntry) (LeaderboardPlayerName.field_d.getFirstNodeWithMatchingKey(-1, (long)var3.hashCode()));
          while (true) {
            if (var4 == null) {
              return null;
            }
            var8 = (CharSequence) ((Object) var4.field_jb);
            var5 = CanvasInputAndProgressSupport.normalizeAccountName(var8, -11133);
            if (!var5.equals(var3)) {
              var4 = (SocialContactEntry) (LeaderboardPlayerName.field_d.nextNodeWithMatchingKey(-1));
              continue;
            }
            break;
          }
          stackIn_16_0 = var4;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_21_0 = var2;
          stackIn_21_1 = new StringBuilder().append("ob.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final static boolean beginSessionRetryAndCheckStageEleven(int param0) {
        if (param0 != -26998) {
          return false;
        }
        PlayerNameAndScoreState.field_a = true;
        ProgressDialog.field_eb = ChatHistoryUpdates.correctedCurrentTimeMillis(false) + 15000L;
        return LoginPanel.field_N == 11 ? true : false;
    }

    final static void publishKeyState(int param0) {
        Object var1 = null;
        int var2 = 0;
        int var4 = 0;
        Throwable decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = TrackController.field_F ? 1 : 0;
        try {
          if (param0 != 16473) {
            QuickChatPhraseDefinition.beginSessionRetryAndCheckStageEleven(-53);
          }
          var1 = RichTextLayout.field_o;
          synchronized (var1) {
            SecondaryNodeQueueWithCursor.field_f = SecondaryNodeQueueWithCursor.field_f + 1;
            GameKeyHandler.field_d = IntrusiveNode.field_d;
            if (GameScreen.keyQueueWrite < 0) {
              for (var2 = 0; var2 < 112; var2++) {
                MatchingFieldValidator.keyDown[var2] = false;
              }
              GameScreen.keyQueueWrite = WeightedObjectCache.keyQueueRead;
            } else {
              while (WeightedObjectCache.keyQueueRead != GameScreen.keyQueueWrite) {
                var2 = LoginAndAchievementPackets.keyQueue[WeightedObjectCache.keyQueueRead];
                WeightedObjectCache.keyQueueRead = WeightedObjectCache.keyQueueRead + 1 & 127;
                if (var2 < 0) {
                  MatchingFieldValidator.keyDown[~var2] = false;
                  continue;
                }
                MatchingFieldValidator.keyDown[var2] = true;
              }
            }
            IntrusiveNode.field_d = ActiveLevel.field_V;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = (RuntimeException) (Object) decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1_ref), "ob.F(" + param0 + ')');
        }
    }

    final static String formatCanonicalDisplayName(byte param0, CharSequence param1) {
        String var2 = null;
        RuntimeException var2_ref = null;
        String stackIn_2_0 = null;
        String stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 100) {
            stackIn_2_0 = (String) null;
            return stackIn_2_0;
          }
          var2 = IntrusiveDequeCursor.decodeBase37DisplayName(WeightedObjectCacheEntry.encodeBase37AccountName((byte) -127, param1), (byte) 76);
          if (var2 == null) {
            var2 = "";
          }
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("ob.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    QuickChatPhraseDefinition() {
    }

    static {
        field_v = "Please check if address is correct";
        field_o = "Level value <%0> + Time bonus <%1> = <%2>";
        field_x = "You have 1 unread message!";
        field_q = new char[]{(char)32, (char)160, (char)95, (char)45, (char)224, (char)225, (char)226, (char)228, (char)227, (char)192, (char)193, (char)194, (char)196, (char)195, (char)232, (char)233, (char)234, (char)235, (char)200, (char)201, (char)202, (char)203, (char)237, (char)238, (char)239, (char)205, (char)206, (char)207, (char)242, (char)243, (char)244, (char)246, (char)245, (char)210, (char)211, (char)212, (char)214, (char)213, (char)249, (char)250, (char)251, (char)252, (char)217, (char)218, (char)219, (char)220, (char)231, (char)199, (char)255, (char)376, (char)241, (char)209, (char)223};
        field_w = "Waiting for music";
    }
}
