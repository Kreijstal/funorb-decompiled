/*
 * Decompiled by CFR-JS 0.4.0.
 */
public abstract class GameApplet extends java.applet.Applet implements Runnable, java.awt.event.FocusListener, java.awt.event.WindowListener {
    boolean field_l;
    static QuickChatParameterType field_j;
    static String field_m;
    static QuickChatParameterType field_g;
    static AudioOutput field_k;
    static String field_b;
    public static boolean field_c;
    public static int field_e;
    public static boolean field_f;
    public static int field_i;
    public static int field_h;
    public static int field_a;
    public static int field_d;

    final boolean allowAppletStartup(byte param0) {
        return true;
    }

    public final void windowOpened(java.awt.event.WindowEvent param0) {
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          AccountNameAvailabilityValidator.field_o = true;
          VineDistanceConstraint.field_j = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("fc.focusGained(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          AccountNameAvailabilityValidator.field_o = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("fc.focusLost(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void windowClosing(java.awt.event.WindowEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.destroy();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("fc.windowClosing(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void windowActivated(java.awt.event.WindowEvent param0) {
    }

    abstract void disposeClient(boolean param0);

    public final java.applet.AppletContext getAppletContext() {
        RuntimeException var1 = null;
        Object stackIn_2_0 = null;
        java.applet.AppletContext stackIn_10_0 = null;
        java.applet.AppletContext stackIn_12_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (ActiveSoundEffect.field_e != null) {
            stackIn_2_0 = null;
            return (java.applet.AppletContext) (stackIn_2_0);
          }
          if (AppletAndLocalizedTextSupport.field_b != null &&
            this != AppletAndLocalizedTextSupport.field_b) {
            stackIn_10_0 = AppletAndLocalizedTextSupport.field_b.getAppletContext();
            return stackIn_10_0;
          }
          stackIn_12_0 = super.getAppletContext();
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "fc.getAppletContext()");
        }
    }

    public final void windowDeactivated(java.awt.event.WindowEvent param0) {
    }

    public final void destroy() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (PlayerStatsRequest.field_f == this &&
            !DualLinkNodeDeque.field_b) {
            MonkeyPuzzleGame.field_db = ClientClockAndRandomSupport.correctedCurrentTimeMillis(0);
            CheckboxWidget.sleepMillis(5000L, false);
            LoginCredentialKind.field_c = null;
            this.shutdownApplet(false, false);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "fc.destroy()");
        }
    }

    public final void run() {
        try {
          boolean stackIn_68_0 = false;
          int stackIn_83_0 = 0;
          int stackIn_83_1 = 0;
          int stackIn_102_0 = 0;
          Throwable decompiledCaughtException = null;
          Object var1 = null;
          int var1_int = 0;
          String var2 = null;
          int var2_int = 0;
          java.lang.reflect.Method var2_ref = null;
          int var3 = 0;
          Throwable var3_ref_Throwable = null;
          String var4 = null;
          int var5 = 0;
          var5 = MonkeyPuzzle2.field_F ? 1 : 0;
          try {
            try {
              boolean decompiledFrameRemainder3 = true;
              boolean decompiledFrameRemainder2 = true;
              boolean decompiledFrameCompleted0 = true;
              if (null != PlatformTaskDispatcher.field_l) {
                var1 = PlatformTaskDispatcher.field_l.toLowerCase();
                if (((String) (var1)).indexOf("sun") != -1 ||
                  ((String) (var1)).indexOf("apple") != -1) {
                  var2 = PlatformTaskDispatcher.field_m;
                  if (var2.equals("1.1") ||
                    var2.startsWith("1.1.") ||
                    var2.equals("1.2") ||
                    var2.startsWith("1.2.") ||
                    var2.equals("1.3") ||
                    var2.startsWith("1.3.") ||
                    var2.equals("1.4") ||
                    var2.startsWith("1.4.") ||
                    var2.equals("1.5") ||
                    var2.startsWith("1.5.") ||
                    var2.equals("1.6.0")) {
                    this.showErrorPage((byte) 75, "wrongjava");
                    decompiledFrameRemainder3 = (var5 != 0);
                  }
                  if ((decompiledFrameRemainder3) &&
                    (var2.startsWith("1.6.0_"))) {
                    var3 = 6;
                    while (var3 < var2.length()) {
                      stackIn_68_0 = DistortionFalloffTables.isAsciiDigit(-49, var2.charAt(var3));
                      if (var5 != 0) {
                        decompiledFrameCompleted0 = false;
                        break;
                      }
                      if (stackIn_68_0) {
                        var3++;
                        continue;
                      }
                      break;
                    }
                    if (decompiledFrameCompleted0) {
                      var4 = var2.substring(6, var3);
                      if (StandardContentDialog.isDecimalInteger((CharSequence) ((Object) var4), (byte) -116) &&
                        !(AccountDialogAndFishSupport.parseDecimalInt(63, (CharSequence) ((Object) var4)) >= 10)) {
                        this.showErrorPage((byte) 123, "wrongjava");
                        decompiledFrameRemainder3 = (var5 != 0);
                      }
                    }
                  }
                }
              }
              if (((decompiledFrameRemainder3) && (decompiledFrameCompleted0)) &&
                (decompiledFrameRemainder2 = (null != PlatformTaskDispatcher.field_m))) {
                stackIn_68_0 = PlatformTaskDispatcher.field_m.startsWith("1.");
              }
              if ((decompiledFrameRemainder3) &&
                (decompiledFrameRemainder2) &&
                (stackIn_68_0)) {
                var1_int = 2;
                var2_int = 0;
                while (true) {
                  boolean decompiledFrameRemainder1 = true;
                  if (var1_int < PlatformTaskDispatcher.field_m.length()) {
                    var3 = PlatformTaskDispatcher.field_m.charAt(var1_int);
                    stackIn_83_0 = var3;
                    stackIn_83_1 = 48;
                    decompiledFrameRemainder1 = (var5 == 0);
                    if ((decompiledFrameRemainder1) && (stackIn_83_0 >= stackIn_83_1 && (var3 <= 57 ||
                      var5 != 0))) {
                      var1_int++;
                      var2_int = var2_int * 10 + (var3 - 48);
                      continue;
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    stackIn_83_0 = 5;
                    stackIn_83_1 = var2_int;
                  }
                  if (stackIn_83_0 > stackIn_83_1) {
                    break;
                  }
                  AccountNameEncodingAndStartupState.field_c = true;
                  break;
                }
              }
              if (decompiledFrameRemainder3) {
                var1 = PlayerStatsRequest.field_f;
                if (AppletAndLocalizedTextSupport.field_b != null) {
                  var1 = AppletAndLocalizedTextSupport.field_b;
                }
                var2_ref = PlatformTaskDispatcher.field_h;
                if (var2_ref != null) {
                  try {
                    var2_ref.invoke(var1, new Object[]{Boolean.TRUE});
                  } catch (java.lang.Throwable decompiledCaughtParameter0) {
                    decompiledCaughtException = decompiledCaughtParameter0;
                    var3_ref_Throwable = decompiledCaughtException;
                  }
                }
                ClientClockAndRandomSupport.recordMaximumHeapMegabytes(true);
                this.recreateGameCanvas(false);
                ClientRasterAndVectorSupport.field_a = RasterBufferAndIntroSupport.createComponentRasterBuffer((byte) -85, RasterBufferAndIntroSupport.field_b, (java.awt.Component) ((Object) IntHashTable.field_e), GuestPlayConfirmationForm.field_z);
                this.initializeClient(-17);
                DomainValidationAndNoticeSupport.field_c = PuzzlePieceConnection.createGameFrameClock(-20601);
                do {
                  boolean decompiledFrameRemainder0 = true;
                  if (MonkeyPuzzleGame.field_db != 0L) {
                    stackIn_102_0 = compareLongs(~ClientClockAndRandomSupport.correctedCurrentTimeMillis(0), ~MonkeyPuzzleGame.field_db);
                    decompiledFrameRemainder0 = (var5 == 0);
                    if ((decompiledFrameRemainder0) &&
                      (stackIn_102_0 <= 0)) {
                      break;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    AccountRegistrationPanel.field_E = DomainValidationAndNoticeSupport.field_c.waitAndCountTicks(LogoMeshMaterial.field_d, -128);
                    stackIn_102_0 = 0;
                  }
                  var3 = stackIn_102_0;
                  do {
                    if (!(var3 < AccountRegistrationPanel.field_E)) {
                      this.renderAppletFrame(57);
                      CheckboxWidget.postAwtWakeupEvent(IntHashTable.field_e, (byte) -101, TextAccountCredentials.field_k);
                      break;
                    }
                    this.processClientTick((byte) -85);
                    var3++;
                  } while (var5 == 0);
                } while (var5 == 0);
              }
            } catch (java.lang.Throwable decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var1 = decompiledCaughtException;
              GameMenuPage.reportClientError((String) null, (byte) 124, (Throwable) (var1));
              this.showErrorPage((byte) 98, "crash");
            }
            this.shutdownApplet(false, true);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw StrongCacheValueEntry.wrapClientException((Throwable) (var1), "fc.run()");
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final synchronized void paint(java.awt.Graphics param0) {
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        java.awt.Rectangle var2 = null;
        RuntimeException var2_ref = null;
        try {
          if (this == PlayerStatsRequest.field_f &&
            !DualLinkNodeDeque.field_b) {
            VineDistanceConstraint.field_j = true;
            if (AccountNameEncodingAndStartupState.field_c &&
              ClientClockAndRandomSupport.correctedCurrentTimeMillis(0) - HighscoreAndArchiveState.field_e > 1000L) {
              var2 = param0.getClipBounds();
              if (var2 != null) {
                if (var2.width < GameMenuPage.field_b) {
                  return;
                }
                if (var2.height < HighscoreGroup.field_b) {
                  return;
                }
              }
              AccountFormTextValue.field_c = true;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_23_0 = var2_ref;
          stackIn_23_1 = new StringBuilder().append("fc.paint(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    public static void clearAppletStaticReferences(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_j = null;
          if (param0) {
            field_g = (QuickChatParameterType) null;
          }
          field_k = null;
          field_g = null;
          field_b = null;
          field_m = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "fc.EA(" + param0 + ')');
        }
    }

    public final String getParameter(String param0) {
        RuntimeException var2 = null;
        Object stackIn_4_0 = null;
        String stackIn_12_0 = null;
        String stackIn_14_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (ActiveSoundEffect.field_e != null) {
            stackIn_4_0 = null;
            return (String) (stackIn_4_0);
          }
          if (null != AppletAndLocalizedTextSupport.field_b &&
            this != AppletAndLocalizedTextSupport.field_b) {
            stackIn_12_0 = AppletAndLocalizedTextSupport.field_b.getParameter(param0);
            return stackIn_12_0;
          }
          stackIn_14_0 = super.getParameter(param0);
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_18_0 = var2;
          stackIn_18_1 = new StringBuilder().append("fc.getParameter(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    abstract void updateClient(int param0);

    private final void shutdownApplet(boolean param0, boolean param1) {
        Exception exception = null;
        Throwable throwable = null;
        RuntimeException runtimeException = null;
        Object var3 = null;
        Throwable decompiledCaughtException = null;
        Object var3_ref = null;
        try {
          var3_ref = this;
          synchronized (var3_ref) {
            if (DualLinkNodeDeque.field_b) {
              return;
            }
            DualLinkNodeDeque.field_b = true;
          }
          if (AppletAndLocalizedTextSupport.field_b != null) {
            AppletAndLocalizedTextSupport.field_b.destroy();
          }
          try {
            this.disposeClient(param0);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            exception = (Exception) (Object) decompiledCaughtException;
          }
          if (IntHashTable.field_e != null) {
            try {
              IntHashTable.field_e.removeFocusListener((java.awt.event.FocusListener) (this));
              IntHashTable.field_e.getParent().remove((java.awt.Component) ((Object) IntHashTable.field_e));
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          if (null != TextAccountCredentials.field_k) {
            try {
              TextAccountCredentials.field_k.shutdown((byte) -84);
            } catch (java.lang.Exception decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          this.clearClientResources((byte) 26);
          if (null != ActiveSoundEffect.field_e) {
            try {
              System.exit(0);
            } catch (java.lang.Throwable decompiledCaughtParameter3) {
              decompiledCaughtException = decompiledCaughtParameter3;
              throwable = decompiledCaughtException;
            }
          }
          System.out.println("Shutdown complete - clean:" + param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter4) {
          decompiledCaughtException = decompiledCaughtParameter4;
          runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "fc.DA(" + param0 + ',' + param1 + ')');
        }
    }

    public final java.net.URL getCodeBase() {
        RuntimeException var1;
        if (ActiveSoundEffect.field_e != null) {
          return null;
        }
        if (null != AppletAndLocalizedTextSupport.field_b &&
          this != AppletAndLocalizedTextSupport.field_b) {
          return AppletAndLocalizedTextSupport.field_b.getCodeBase();
        }
        return super.getCodeBase();
    }

    public final java.net.URL getDocumentBase() {
        RuntimeException var1 = null;
        Object stackIn_2_0 = null;
        java.net.URL stackIn_10_0 = null;
        java.net.URL stackIn_12_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (ActiveSoundEffect.field_e != null) {
            stackIn_2_0 = null;
            return (java.net.URL) (stackIn_2_0);
          }
          if (null != AppletAndLocalizedTextSupport.field_b &&
            AppletAndLocalizedTextSupport.field_b != this) {
            stackIn_10_0 = AppletAndLocalizedTextSupport.field_b.getDocumentBase();
            return stackIn_10_0;
          }
          stackIn_12_0 = super.getDocumentBase();
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "fc.getDocumentBase()");
        }
    }

    final static java.net.URL rewriteAppletUrlContext(String param0, java.net.URL param1, String param2, int param3, int param4) {
        try {
          StringBuilder discarded$0 = null;
          StringBuilder discarded$1 = null;
          StringBuilder discarded$2 = null;
          StringBuilder discarded$3 = null;
          StringBuilder discarded$4 = null;
          StringBuilder discarded$5 = null;
          StringBuilder discarded$6 = null;
          StringBuilder discarded$7 = null;
          StringBuilder discarded$8 = null;
          java.net.URL stackIn_60_0 = null;
          java.net.URL stackIn_62_0 = null;
          RuntimeException stackIn_66_0 = null;
          StringBuilder stackIn_66_1 = null;
          String stackIn_67_2 = null;
          StringBuilder stackIn_70_1 = null;
          String stackIn_71_2 = null;
          StringBuilder stackIn_74_1 = null;
          String stackIn_75_2 = null;
          Throwable decompiledCaughtException = null;
          int var5_int = 0;
          RuntimeException var5 = null;
          String var6 = null;
          int var7 = 0;
          int var8_int = 0;
          StringBuilder var8 = null;
          Exception var9 = null;
          int var10 = 0;
          int var8_intLifetime1;
          int var8_intLifetime2;
          int var8_intLifetime3;
          var10 = MonkeyPuzzle2.field_F ? 1 : 0;
          try {
            var5_int = -123 / ((-26 - param4) / 60);
            var6 = param1.getFile();
            var7 = 0;
            while (true) {
              if (var6.regionMatches(var7, "/l=", 0, 3)) {
                var8_int = var6.indexOf('/', var7 + 1);
                if (var8_int >= 0) {
                  if (0 > param3) {
                    var7 = var8_int;
                    if (var10 == 0) {
                      continue;
                    }
                  }
                  var6 = var6.substring(0, var7) + var6.substring(var8_int);
                  if (var10 == 0) {
                    continue;
                  }
                }
              }
              if (var6.regionMatches(var7, "/a=", 0, 3)) {
                var8_intLifetime1 = var6.indexOf('/', var7 + 1);
                if (var8_intLifetime1 >= 0) {
                  var7 = var8_intLifetime1;
                  if (var10 == 0) {
                    continue;
                  }
                }
              }
              if (var6.regionMatches(var7, "/p=", 0, 3)) {
                var8_intLifetime2 = var6.indexOf('/', var7 + 1);
                if (var8_intLifetime2 >= 0) {
                  if (null != param0) {
                    var6 = var6.substring(0, var7) + var6.substring(var8_intLifetime2);
                    if (var10 == 0) {
                      continue;
                    }
                  }
                  var7 = var8_intLifetime2;
                  if (var10 == 0) {
                    continue;
                  }
                }
              }
              if (var6.regionMatches(var7, "/s=", 0, 3) ||
                var6.regionMatches(var7, "/c=", 0, 3)) {
                var8_intLifetime3 = var6.indexOf('/', var7 + 1);
                if (var8_intLifetime3 >= 0) {
                  if (null != param2) {
                    var6 = var6.substring(0, var7) + var6.substring(var8_intLifetime3);
                    if (var10 == 0) {
                      continue;
                    }
                  }
                  var7 = var8_intLifetime3;
                  if (var10 == 0) {
                    continue;
                  }
                }
              }
              break;
            }
            var8 = new StringBuilder(var7);
            discarded$0 = var8.append(var6.substring(0, var7));
            if (param3 > 0) {
              discarded$1 = var8.append("/l=");
              discarded$2 = var8.append(Integer.toString(param3));
            }
            if (param0 != null &&
              param0.length() > 0) {
              discarded$3 = var8.append("/p=");
              discarded$4 = var8.append(param0);
            }
            if (null != param2 &&
              param2.length() > 0) {
              discarded$5 = var8.append("/s=");
              discarded$6 = var8.append(param2);
            }
            if (var7 >= var6.length()) {
              discarded$7 = var8.append('/');
              if (var10 != 0) {
                discarded$8 = var8.append(var6.substring(var7, var6.length()));
              }
            } else {
              discarded$8 = var8.append(var6.substring(var7, var6.length()));
            }
            try {
              stackIn_60_0 = new java.net.URL(param1, var8.toString());
              return stackIn_60_0;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var9 = (Exception) (Object) decompiledCaughtException;
              var9.printStackTrace();
              stackIn_62_0 = (java.net.URL) (param1);
              return stackIn_62_0;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var5 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_66_0 = var5;
            stackIn_66_1 = new StringBuilder().append("fc.LA(");
            if (param0 == null) {
              stackIn_67_2 = "null";
            } else {
              stackIn_67_2 = "{...}";
            }
            stackIn_70_1 = ((StringBuilder) (Object) stackIn_66_1).append(stackIn_67_2).append(',');
            if (param1 == null) {
              stackIn_71_2 = "null";
            } else {
              stackIn_71_2 = "{...}";
            }
            stackIn_74_1 = ((StringBuilder) (Object) stackIn_70_1).append(stackIn_71_2).append(',');
            if (param2 == null) {
              stackIn_75_2 = "null";
            } else {
              stackIn_75_2 = "{...}";
            }
            throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_66_0), ((StringBuilder) (Object) stackIn_74_1).append(stackIn_75_2).append(',').append(param3).append(',').append(param4).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    abstract void renderClientFrame(int param0);

    private final void renderAppletFrame(int param0) {
        int fieldTemp$1 = 0;
        RuntimeException runtimeException = null;
        long var2_long = 0L;
        long var4 = 0L;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        java.awt.Insets var6 = null;
        try {
          var2_long = ClientClockAndRandomSupport.correctedCurrentTimeMillis(0);
          var4 = DualLinkNodeDeque.field_a[IndexedSpriteState.field_f];
          DualLinkNodeDeque.field_a[IndexedSpriteState.field_f] = var2_long;
          if (var4 != 0L &&
            var2_long > var4) {
            var6_int = (int)(var2_long - var4);
            FullscreenStatusDialog.field_T = (32000 + (var6_int >> 1)) / var6_int;
          }
          IndexedSpriteState.field_f = IndexedSpriteState.field_f + 1 & 31;
          if (param0 != 57) {
            this.run();
          }
          fieldTemp$1 = SoundCache.field_d;
          SoundCache.field_d = SoundCache.field_d + 1;
          if (fieldTemp$1 > 50) {
            VineDistanceConstraint.field_j = true;
            SoundCache.field_d = SoundCache.field_d - 50;
            IntHashTable.field_e.setSize(RasterBufferAndIntroSupport.field_b, GuestPlayConfirmationForm.field_z);
            IntHashTable.field_e.setVisible(true);
            if (ActiveSoundEffect.field_e != null &&
              CacheValueEntry.field_i == null) {
              var6 = ActiveSoundEffect.field_e.getInsets();
              IntHashTable.field_e.setLocation(var6.left + AlphaWidgetContainer.field_D, var6.top + CheckboxPainter.field_c);
              if (MonkeyPuzzle2.field_F) {
                IntHashTable.field_e.setLocation(AlphaWidgetContainer.field_D, CheckboxPainter.field_c);
              }
            } else {
              IntHashTable.field_e.setLocation(AlphaWidgetContainer.field_D, CheckboxPainter.field_c);
            }
          }
          this.renderClientFrame(-25976);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "fc.MA(" + param0 + ')');
        }
    }

    final static void writeBytePayloadRequest(BytePayloadRequest param0, byte param1, int param2) {
        RuntimeException runtimeException = null;
        GamePacketBuffer var3 = null;
        int var4 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = SectorCacheStore.field_c;
          var3.writeCipheredByte(true, param2);
          var3.position = var3.position + 1;
          var4 = var3.position;
          var3.writeByte(1, -49152);
          if (param1 <= 106) {
            field_j = (QuickChatParameterType) null;
          }
          if (null != param0.field_g) {
            var3.writeByte(param0.field_g.length, -49152);
            var3.writeBytes(param0.field_g, param0.field_g.length, -2, 0);
            if (MonkeyPuzzle2.field_F) {
              var3.writeByte(0, -49152);
            }
          } else {
            var3.writeByte(0, -49152);
          }
          var3.appendCrc32((byte) -76, var4);
          var3.position = var3.position - 4;
          param0.field_e = var3.readInt(126);
          var3.backpatchByteLength(-var4 + var3.position, (byte) 29);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_14_0 = runtimeException;
          stackIn_14_1 = new StringBuilder().append("fc.KA(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void loadStartupLogoResources(PcmStreamMixer param0, byte param1, ResourceArchive param2, int param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          CompressedChatTextSupport.field_b = NineSliceFrame.getClientTickRate(param1 - 111) * param3 / 1000;
          if (param1 != 111) {
            field_b = (String) null;
          }
          LogoMeshMaterial.loadStartupLogoSound(param2, param1 ^ 31);
          StartupLogoAndLoginSupport.loadStartupLogoMeshesAndMaterials(param2, 2);
          DualLinkNodeDeque.loadStartupFinalFrameSlices(param1 ^ 11490, param2);
          MouseWheelInput.initializeLogoRasterization(true);
          NameSuggestionsPanel.buildStartupLogoGlow(15);
          DiskCacheWorker.field_i = -CompressedChatTextSupport.field_b + 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("fc.IA(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    public final void start() {
        if (this != PlayerStatsRequest.field_f ||
          DualLinkNodeDeque.field_b) {
          return;
        }
        try {
          MonkeyPuzzleGame.field_db = 0L;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "fc.start()");
        }
    }

    public final void windowIconified(java.awt.event.WindowEvent param0) {
    }

    private final void processClientTick(byte param0) {
        RuntimeException runtimeException = null;
        long var2_long = 0L;
        long var4 = 0L;
        int var6_int = 0;
        Throwable decompiledCaughtException = null;
        Object var6 = null;
        try {
          var2_long = ClientClockAndRandomSupport.correctedCurrentTimeMillis(0);
          var4 = PasswordFieldPainter.field_w[ClientNoticeTextResources.field_d];
          PasswordFieldPainter.field_w[ClientNoticeTextResources.field_d] = var2_long;
          if (var4 != 0L &&
            var2_long > var4) {
            var6_int = (int)(-var4 + var2_long);
            RasterStateSnapshot.field_g = (32000 + (var6_int >> 1)) / var6_int;
          }
          ClientNoticeTextResources.field_d = 1 + ClientNoticeTextResources.field_d & 31;
          var6 = this;
          synchronized (var6) {
            AchievementNoticeAndErrorSupport.field_a = AccountNameAvailabilityValidator.field_o;
          }
          if (param0 >= -52) {
            this.recreateGameCanvas(false);
          }
          this.updateClient(15245);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "fc.GA(" + param0 + ')');
        }
    }

    public final void update(java.awt.Graphics param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.paint(param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("fc.update(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final void startApplet(int param0, int param1, int param2, int param3, int param4, String param5, byte param6) {
        try {
          PlatformTaskDispatcher dupTemp$0 = null;
          RuntimeException stackIn_24_0 = null;
          StringBuilder stackIn_24_1 = null;
          String stackIn_25_2 = null;
          Throwable decompiledCaughtException = null;
          PlatformTask var8 = null;
          Throwable var8_ref = null;
          RuntimeException var8_ref2 = null;
          int var9 = 0;
          var9 = MonkeyPuzzle2.field_F ? 1 : 0;
          try {
            try {
              if (param6 != -48) {
                field_g = (QuickChatParameterType) null;
              }
              if (null != PlayerStatsRequest.field_f) {
                ResizableModalDialog.field_N = ResizableModalDialog.field_N + 1;
                if (ResizableModalDialog.field_N < 3) {
                  this.getAppletContext().showDocument(this.getDocumentBase(), "_self");
                  return;
                }
                this.showErrorPage((byte) 75, "alreadyloaded");
                return;
              }
              GuestPlayConfirmationForm.field_z = param3;
              HighscoreGroup.field_b = param3;
              RasterBufferAndIntroSupport.field_b = param1;
              GameMenuPage.field_b = param1;
              CheckboxPainter.field_c = 0;
              AlphaWidgetContainer.field_D = 0;
              ArchiveSocketRequestState.field_c = param2;
              PlayerStatsRequest.field_f = this;
              SecondaryNodeDeque.field_e = WidgetStyleProperties.getActiveApplet(false);
              dupTemp$0 = new PlatformTaskDispatcher(param4, param5, param0, true);
              TextAccountCredentials.field_k = dupTemp$0;
              LoginCredentialKind.field_c = dupTemp$0;
              var8 = TextAccountCredentials.field_k.requestThreadStart((Runnable) (this), 1, 0);
              while (true) {
                if (var8.status == 0) {
                  CheckboxWidget.sleepMillis(10L, false);
                  if (var9 == 0) {
                    continue;
                  }
                }
                break;
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var8_ref = decompiledCaughtException;
              GameMenuPage.reportClientError((String) null, (byte) 78, var8_ref);
              this.showErrorPage((byte) 79, "crash");
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var8_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_24_0 = var8_ref2;
            stackIn_24_1 = new StringBuilder().append("fc.CA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
            if (param5 == null) {
              stackIn_25_2 = "null";
            } else {
              stackIn_25_2 = "{...}";
            }
            throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param6).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void stop() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this == PlayerStatsRequest.field_f &&
            !DualLinkNodeDeque.field_b) {
            MonkeyPuzzleGame.field_db = 4000L + ClientClockAndRandomSupport.correctedCurrentTimeMillis(0);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "fc.stop()");
        }
    }

    public final static void provideLoaderApplet(java.applet.Applet param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          AppletAndLocalizedTextSupport.field_b = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("fc.provideLoaderApplet(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    abstract void initializeClient(int param0);

    public final void windowClosed(java.awt.event.WindowEvent param0) {
    }

    abstract void clearClientResources(byte param0);

    public final void windowDeiconified(java.awt.event.WindowEvent param0) {
    }

    public abstract void init();

    final synchronized void recreateGameCanvas(boolean param0) {
        Object var2 = null;
        java.awt.Insets var3 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (null != IntHashTable.field_e) {
            IntHashTable.field_e.removeFocusListener((java.awt.event.FocusListener) (this));
            IntHashTable.field_e.getParent().setBackground(java.awt.Color.black);
            IntHashTable.field_e.getParent().remove((java.awt.Component) ((Object) IntHashTable.field_e));
          }
          if (CacheValueEntry.field_i == null) {
            if (ActiveSoundEffect.field_e == null) {
              if (AppletAndLocalizedTextSupport.field_b == null) {
                var2 = PlayerStatsRequest.field_f;
                if (var4 != 0) {
                  var2 = AppletAndLocalizedTextSupport.field_b;
                  var2 = ActiveSoundEffect.field_e;
                  var2 = CacheValueEntry.field_i;
                }
              } else {
                var2 = AppletAndLocalizedTextSupport.field_b;
                if (var4 != 0) {
                  var2 = ActiveSoundEffect.field_e;
                  var2 = CacheValueEntry.field_i;
                }
              }
            } else {
              var2 = ActiveSoundEffect.field_e;
              if (var4 != 0) {
                var2 = CacheValueEntry.field_i;
              }
            }
          } else {
            var2 = CacheValueEntry.field_i;
          }
          ((java.awt.Container) (var2)).setLayout((java.awt.LayoutManager) null);
          IntHashTable.field_e = (java.awt.Canvas) ((Object) new DelegatingCanvas((java.awt.Component) (this)));
          ((java.awt.Container) (var2)).add((java.awt.Component) ((Object) IntHashTable.field_e));
          IntHashTable.field_e.setSize(RasterBufferAndIntroSupport.field_b, GuestPlayConfirmationForm.field_z);
          IntHashTable.field_e.setVisible(true);
          if (var2 == ActiveSoundEffect.field_e) {
            var3 = ActiveSoundEffect.field_e.getInsets();
            IntHashTable.field_e.setLocation(AlphaWidgetContainer.field_D + var3.left, CheckboxPainter.field_c + var3.top);
            if (var4 != 0) {
              IntHashTable.field_e.setLocation(AlphaWidgetContainer.field_D, CheckboxPainter.field_c);
            }
          } else {
            IntHashTable.field_e.setLocation(AlphaWidgetContainer.field_D, CheckboxPainter.field_c);
          }
          IntHashTable.field_e.addFocusListener((java.awt.event.FocusListener) (this));
          IntHashTable.field_e.requestFocus();
          AchievementNoticeAndErrorSupport.field_a = true;
          AccountNameAvailabilityValidator.field_o = true;
          VineDistanceConstraint.field_j = true;
          AccountFormTextValue.field_c = param0;
          HighscoreAndArchiveState.field_e = ClientClockAndRandomSupport.correctedCurrentTimeMillis(0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) (var2), "fc.PA(" + param0 + ')');
        }
    }

    final void showErrorPage(byte param0, String param1) {
        try {
          RuntimeException stackIn_16_0 = null;
          StringBuilder stackIn_16_1 = null;
          String stackIn_17_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var3 = null;
          Exception var3_ref = null;
          RuntimeException var3_ref2 = null;
          try {
            if (this.field_l) {
              return;
            }
            if (param0 < 41) {
              field_k = (AudioOutput) null;
            }
            this.field_l = true;
            System.out.println("error_game_" + param1);
            try {
              JavaScriptBridge.callWithoutArguments(-26159, "loggedout", WidgetStyleProperties.getActiveApplet(false));
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3 = decompiledCaughtException;
            }
            try {
              this.getAppletContext().showDocument(new java.net.URL(this.getCodeBase(), "error_game_" + param1 + ".ws"), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var3_ref = (Exception) (Object) decompiledCaughtException;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var3_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_16_0 = var3_ref2;
            stackIn_16_1 = new StringBuilder().append("fc.OA(").append(param0).append(',');
            if (param1 == null) {
              stackIn_17_2 = "null";
            } else {
              stackIn_17_2 = "{...}";
            }
            throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    protected GameApplet() {
        this.field_l = false;
    }

    static {
        field_j = new QuickChatParameterType(8, 0, 4, 1);
        field_m = "To server list";
        field_g = new QuickChatParameterType(1, 2, 2, 0);
        field_b = "This password contains your Player Name, and would be easy to guess";
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
