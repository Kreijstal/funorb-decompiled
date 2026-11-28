/*
 * Decompiled by CFR-JS 0.4.0.
 */
public abstract class AppletShell extends java.applet.Applet implements Runnable, java.awt.event.FocusListener, java.awt.event.WindowListener {
    static String field_k;
    static String field_d;
    boolean field_e;
    static String field_g;
    static int field_b;
    public static int field_j;
    public static boolean field_h;
    public static int field_c;
    public static int field_l;
    public static boolean field_i;
    public static boolean field_a;
    public static int field_f;

    final static void writeConnectionHandshake(int param0, int param1, int param2, PacketBuffer param3, int param4) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (param1 != 6) {
            field_b = -112;
          }
          param3.writeByte(12, (byte) 103);
          param3.writeShort(param1 ^ -750655090, 17);
          param3.writeShort(param1 ^ -750655090, param2);
          param3.writeShort(-750655096, param0);
          param3.writeByte(param4, (byte) 78);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("fj.T(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param4).append(')').toString());
        }
    }

    private final void processClientTick(int param0) {
        RuntimeException runtimeException = null;
        long var2_long = 0L;
        long var4 = 0L;
        Throwable decompiledCaughtException = null;
        Object var6 = null;
        try {
          var2_long = ClientClock.correctedCurrentTimeMillis(87);
          var4 = GzipDecompressor.field_a[ProgressMessageDialog.field_hb];
          GzipDecompressor.field_a[ProgressMessageDialog.field_hb] = var2_long;
          if (0L != var4 &&
            var2_long <= var4) {
          }
          ProgressMessageDialog.field_hb = 31 & ProgressMessageDialog.field_hb + 1;
          if (param0 >= -33) {
            this.disposeClient((byte) 102);
          }
          var6 = this;
          synchronized (var6) {
            ResourceArchive.field_f = GuestPlayConfirmationForm.field_H;
          }
          this.updateClient((byte) 37);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "fj.DA(" + param0 + ')');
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
          stackIn_5_1 = new StringBuilder().append("fj.windowClosing(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final java.net.URL getCodeBase() {
        RuntimeException var1;
        if (SoundCache.field_h != null) {
          return null;
        }
        if (null != MeshMaterial.field_c &&
          MeshMaterial.field_c != this) {
          return MeshMaterial.field_c.getCodeBase();
        }
        return super.getCodeBase();
    }

    final void showErrorPage(byte param0, String param1) {
        try {
          RuntimeException stackIn_14_0 = null;
          StringBuilder stackIn_14_1 = null;
          String stackIn_15_2 = null;
          Throwable decompiledCaughtException = null;
          int var3_int = 0;
          RuntimeException var3 = null;
          Throwable var4 = null;
          Exception var4_ref = null;
          try {
            if (this.field_e) {
              return;
            }
            this.field_e = true;
            var3_int = 37 / ((29 - param0) / 57);
            System.out.println("error_game_" + param1);
            try {
              JavaScriptBridge.callWithoutArguments(DiskCacheWorker.getActiveApplet(0), "loggedout", -31185);
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4 = decompiledCaughtException;
            }
            try {
              this.getAppletContext().showDocument(new java.net.URL(this.getCodeBase(), "error_game_" + param1 + ".ws"), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var4_ref = (Exception) (Object) decompiledCaughtException;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var3 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_14_0 = var3;
            stackIn_14_1 = new StringBuilder().append("fj.LA(").append(param0).append(',');
            if (param1 == null) {
              stackIn_15_2 = "null";
            } else {
              stackIn_15_2 = "{...}";
            }
            throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void windowClosed(java.awt.event.WindowEvent param0) {
    }

    abstract void clearClientResources(byte param0);

    public final void start() {
        if (this != AppletClientReference.field_c ||
          FullscreenFocusCanvas.field_d) {
          return;
        }
        try {
          PlayfieldPlatforms.field_d = 0L;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "fj.start()");
        }
    }

    public final synchronized void paint(java.awt.Graphics param0) {
        java.awt.Rectangle var2 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        try {
          if (AppletClientReference.field_c == this &&
            !FullscreenFocusCanvas.field_d) {
            HuffmanDecoder.field_b = true;
            if (ReflectionCheck.field_k &&
              -TaggedServerDataRequest.field_k + ClientClock.correctedCurrentTimeMillis(125) > 1000L) {
              var2 = param0.getClipBounds();
              if (null != var2) {
                if (var2.width < ImageProducerRasterBuffer.field_k) {
                  return;
                }
                if (var2.height < AccountServiceResponseHandler.field_d) {
                  return;
                }
              }
              AwtRasterBuffer.field_f = true;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_24_0 = var2_ref;
          stackIn_24_1 = new StringBuilder().append("fj.paint(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    public static void clearAppletShellReferences(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (param0 < 115) {
            field_g = (String) null;
          }
          field_g = null;
          field_k = null;
          field_d = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var1), "fj.W(" + param0 + ')');
        }
    }

    abstract void initializeClient(byte param0);

    public abstract void init();

    final synchronized void recreateAppletCanvas(int param0) {
        Object var2 = null;
        java.awt.Insets var3 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = Bounce.field_N;
        try {
          if (null != MusicPatchEnvelope.field_h) {
            MusicPatchEnvelope.field_h.removeFocusListener((java.awt.event.FocusListener) (this));
            MusicPatchEnvelope.field_h.getParent().setBackground(java.awt.Color.black);
            MusicPatchEnvelope.field_h.getParent().remove((java.awt.Component) ((Object) MusicPatchEnvelope.field_h));
          }
          boolean decompiledFrameRemainder0 = true;
          if (IntrusiveNode.field_b != null) {
            var2 = IntrusiveNode.field_b;
            decompiledFrameRemainder0 = (var4 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (SoundCache.field_h != null) {
              var2 = SoundCache.field_h;
              if (var4 != 0) {
                if (MeshMaterial.field_c == null) {
                  var2 = AppletClientReference.field_c;
                  var2 = MeshMaterial.field_c;
                } else {
                  var2 = MeshMaterial.field_c;
                }
              }
            } else {
              if (MeshMaterial.field_c == null) {
                var2 = AppletClientReference.field_c;
                if (var4 != 0) {
                  var2 = MeshMaterial.field_c;
                }
              } else {
                var2 = MeshMaterial.field_c;
              }
            }
          }
          ((java.awt.Container) (var2)).setLayout((java.awt.LayoutManager) null);
          if (param0 != 12955) {
            this.focusGained((java.awt.event.FocusEvent) null);
          }
          MusicPatchEnvelope.field_h = (java.awt.Canvas) ((Object) new DelegatingCanvas((java.awt.Component) (this)));
          ((java.awt.Container) (var2)).add((java.awt.Component) ((Object) MusicPatchEnvelope.field_h));
          MusicPatchEnvelope.field_h.setSize(MidiNoteMask.field_i, TaggedServerDataRequest.field_i);
          MusicPatchEnvelope.field_h.setVisible(true);
          boolean decompiledSharedTail0 = (var2 == SoundCache.field_h);
          if (!decompiledSharedTail0) {
            MusicPatchEnvelope.field_h.setLocation(NanoFrameTimer.field_e, ReflectionCheckQueue.field_d);
            decompiledSharedTail0 = (var4 != 0);
          }
          if (decompiledSharedTail0) {
            var3 = SoundCache.field_h.getInsets();
            MusicPatchEnvelope.field_h.setLocation(var3.left + NanoFrameTimer.field_e, ReflectionCheckQueue.field_d + var3.top);
          }
          MusicPatchEnvelope.field_h.addFocusListener((java.awt.event.FocusListener) (this));
          MusicPatchEnvelope.field_h.requestFocus();
          ResourceArchive.field_f = true;
          GuestPlayConfirmationForm.field_H = true;
          HuffmanDecoder.field_b = true;
          AwtRasterBuffer.field_f = false;
          TaggedServerDataRequest.field_k = ClientClock.correctedCurrentTimeMillis(-73);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) (var2), "fj.KA(" + param0 + ')');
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
          stackIn_5_1 = new StringBuilder().append("fj.update(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final static void provideLoaderApplet(java.applet.Applet param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          MeshMaterial.field_c = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("fj.provideLoaderApplet(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void windowActivated(java.awt.event.WindowEvent param0) {
    }

    public final java.net.URL getDocumentBase() {
        RuntimeException var1 = null;
        Object stackIn_4_0 = null;
        java.net.URL stackIn_12_0 = null;
        java.net.URL stackIn_14_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != SoundCache.field_h) {
            stackIn_4_0 = null;
            return (java.net.URL) (stackIn_4_0);
          }
          if (MeshMaterial.field_c != null &&
            MeshMaterial.field_c != this) {
            stackIn_12_0 = MeshMaterial.field_c.getDocumentBase();
            return stackIn_12_0;
          }
          stackIn_14_0 = super.getDocumentBase();
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var1), "fj.getDocumentBase()");
        }
    }

    public final java.applet.AppletContext getAppletContext() {
        RuntimeException var1 = null;
        Object stackIn_2_0 = null;
        java.applet.AppletContext stackIn_8_0 = null;
        java.applet.AppletContext stackIn_10_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (SoundCache.field_h != null) {
            stackIn_2_0 = null;
            return (java.applet.AppletContext) (stackIn_2_0);
          }
          if (MeshMaterial.field_c != null &&
            this != MeshMaterial.field_c) {
            stackIn_8_0 = MeshMaterial.field_c.getAppletContext();
            return stackIn_8_0;
          }
          stackIn_10_0 = super.getAppletContext();
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var1), "fj.getAppletContext()");
        }
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          GuestPlayConfirmationForm.field_H = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("fj.focusLost(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void windowOpened(java.awt.event.WindowEvent param0) {
    }

    public final void windowDeiconified(java.awt.event.WindowEvent param0) {
    }

    abstract void updateClient(byte param0);

    public final void windowIconified(java.awt.event.WindowEvent param0) {
    }

    final static MusicPatch loadMusicPatch(ResourceArchive param0, int param1, int param2) {
        byte[] var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_7_0 = null;
        MusicPatch stackIn_9_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 0) {
            field_b = 10;
          }
          var3 = param0.getFlatFile(param1 ^ 121, param2);
          if (var3 == null) {
            stackIn_7_0 = null;
            return (MusicPatch) (stackIn_7_0);
          }
          stackIn_9_0 = new MusicPatch(var3);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("fj.IA(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    abstract void renderClientFrame(int param0);

    final static void showLoginProgressDialog(boolean param0, String param1, int param2) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          LobbyReconnectController.field_f = param0;
          LoginCredentials.field_b = true;
          BouncedownMenuEntry.field_a = new ProgressMessageDialog(DisplayNameSelectionPanel.field_N, QuickChatPhraseDefinition.field_v, param1, WidgetTheme.field_g, LobbyReconnectController.field_f);
          if (param2 != -1) {
            return;
          }
          DisplayNameSelectionPanel.field_N.showDialog(BouncedownMenuEntry.field_a, false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_7_0 = runtimeException;
          stackIn_7_1 = new StringBuilder().append("fj.FA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(')').toString());
        }
    }

    final boolean allowAppletStartup(int param0) {
        return true;
    }

    final void startApplet(int param0, String param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          PlatformTaskDispatcher dupTemp$0 = null;
          RuntimeException stackIn_26_0 = null;
          StringBuilder stackIn_26_1 = null;
          String stackIn_27_2 = null;
          Throwable decompiledCaughtException = null;
          PlatformTask var8 = null;
          Throwable var8_ref = null;
          RuntimeException var8_ref2 = null;
          int var9 = 0;
          var9 = Bounce.field_N;
          try {
            try {
              if (AppletClientReference.field_c != null) {
                MusicPatchNode.field_g = MusicPatchNode.field_g + 1;
                if (MusicPatchNode.field_g >= 3) {
                  this.showErrorPage((byte) 110, "alreadyloaded");
                  return;
                }
                this.getAppletContext().showDocument(this.getDocumentBase(), "_self");
                return;
              }
              NanoFrameTimer.field_e = 0;
              if (param3 < 2) {
                this.initializeClient((byte) -74);
              }
              TaggedServerDataRequest.field_i = param5;
              AccountServiceResponseHandler.field_d = param5;
              MidiNoteMask.field_i = param6;
              ImageProducerRasterBuffer.field_k = param6;
              ReflectionCheckQueue.field_d = 0;
              NameSuggestionsPanel.field_E = param4;
              AppletClientReference.field_c = this;
              ResourceArchive.field_j = DiskCacheWorker.getActiveApplet(0);
              dupTemp$0 = new PlatformTaskDispatcher(param0, param1, param2, true);
              DebouncedFieldValidator.field_e = dupTemp$0;
              ByteArrayPoolSupport.field_a = dupTemp$0;
              var8 = DebouncedFieldValidator.field_e.requestThreadStart(1, (byte) -102, (Runnable) (this));
              while (true) {
                if (0 == var8.status) {
                  SecondaryNodeDeque.sleepMillis(10L, 19406);
                  if (var9 == 0) {
                    continue;
                  }
                }
                break;
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var8_ref = decompiledCaughtException;
              ValidatedTextField.reportClientError(var8_ref, (byte) 100, (String) null);
              this.showErrorPage((byte) -124, "crash");
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var8_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_26_0 = var8_ref2;
            stackIn_26_1 = new StringBuilder().append("fj.AA(").append(param0).append(',');
            if (param1 == null) {
              stackIn_27_2 = "null";
            } else {
              stackIn_27_2 = "{...}";
            }
            throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void run() {
        try {
          boolean stackIn_66_0 = false;
          int stackIn_82_0 = 0;
          int stackIn_82_1 = 0;
          int stackIn_103_0 = 0;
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
          var5 = Bounce.field_N;
          try {
            try {
              boolean decompiledFrameRemainder3 = true;
              boolean decompiledFrameRemainder2 = true;
              boolean decompiledFrameCompleted0 = true;
              if (null != PlatformTaskDispatcher.field_r) {
                var1 = PlatformTaskDispatcher.field_r.toLowerCase();
                if (((String) (var1)).indexOf("sun") != -1 ||
                  ((String) (var1)).indexOf("apple") != -1) {
                  var2 = PlatformTaskDispatcher.field_d;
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
                    this.showErrorPage((byte) -84, "wrongjava");
                    decompiledFrameRemainder3 = (var5 != 0);
                  }
                  if ((decompiledFrameRemainder3) &&
                    (var2.startsWith("1.6.0_"))) {
                    var3 = 6;
                    while (var2.length() > var3) {
                      stackIn_66_0 = MouseWheelInput.isAsciiDigit(-49, var2.charAt(var3));
                      if (var5 != 0) {
                        decompiledFrameCompleted0 = false;
                        break;
                      }
                      if (stackIn_66_0) {
                        var3++;
                        continue;
                      }
                      break;
                    }
                    if (decompiledFrameCompleted0) {
                      var4 = var2.substring(6, var3);
                      if (LayeredButtonRenderer.isDecimalInteger((CharSequence) ((Object) var4), 10) &&
                        !(DecimalInputParser.parseDecimalInteger(10, (CharSequence) ((Object) var4)) >= 10)) {
                        this.showErrorPage((byte) 96, "wrongjava");
                        decompiledFrameRemainder3 = (var5 != 0);
                      }
                    }
                  }
                }
              }
              if (((decompiledFrameRemainder3) && (decompiledFrameCompleted0)) &&
                (decompiledFrameRemainder2 = (PlatformTaskDispatcher.field_d != null))) {
                stackIn_66_0 = PlatformTaskDispatcher.field_d.startsWith("1.");
              }
              if ((decompiledFrameRemainder3) &&
                (decompiledFrameRemainder2) &&
                (stackIn_66_0)) {
                var1_int = 2;
                var2_int = 0;
                while (true) {
                  boolean decompiledFrameRemainder1 = true;
                  if (PlatformTaskDispatcher.field_d.length() > var1_int) {
                    var3 = PlatformTaskDispatcher.field_d.charAt(var1_int);
                    stackIn_82_0 = -49;
                    stackIn_82_1 = ~var3;
                    decompiledFrameRemainder1 = (var5 == 0);
                    if ((decompiledFrameRemainder1) && (stackIn_82_0 >= stackIn_82_1 && (var3 <= 57 ||
                      var5 != 0))) {
                      var2_int = var2_int * 10 + var3 - 48;
                      var1_int++;
                      continue;
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    stackIn_82_0 = -6;
                    stackIn_82_1 = ~var2_int;
                  }
                  if (stackIn_82_0 < stackIn_82_1) {
                    break;
                  }
                  ReflectionCheck.field_k = true;
                  break;
                }
              }
              if (decompiledFrameRemainder3) {
                var1 = AppletClientReference.field_c;
                if (MeshMaterial.field_c != null) {
                  var1 = MeshMaterial.field_c;
                }
                var2_ref = PlatformTaskDispatcher.field_w;
                if (null != var2_ref) {
                  try {
                    var2_ref.invoke(var1, new Object[]{Boolean.TRUE});
                  } catch (java.lang.Throwable decompiledCaughtParameter0) {
                    decompiledCaughtException = decompiledCaughtParameter0;
                    var3_ref_Throwable = decompiledCaughtException;
                  }
                }
                NineSliceSprite.detectMaxHeapMegabytes(-117);
                this.recreateAppletCanvas(12955);
                SlimeCollisionSupport.field_d = LeaderboardPlayerRecord.createAwtRasterBuffer(MidiNoteMask.field_i, (java.awt.Component) ((Object) MusicPatchEnvelope.field_h), TaggedServerDataRequest.field_i, (byte) 41);
                this.initializeClient((byte) -6);
                ToggleButton.field_D = ByteArrayPoolSupport.createFrameTimer(10000);
                do {
                  boolean decompiledFrameRemainder0 = true;
                  if (PlayfieldPlatforms.field_d != 0L) {
                    stackIn_103_0 = compareLongs(PlayfieldPlatforms.field_d, ClientClock.correctedCurrentTimeMillis(-42));
                    decompiledFrameRemainder0 = (var5 == 0);
                    if ((decompiledFrameRemainder0) &&
                      (stackIn_103_0 <= 0)) {
                      break;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    LoadingTextLabels.field_c = ToggleButton.field_D.waitAndCountTicks(0, LabeledWidgetContainer.field_H);
                    stackIn_103_0 = 0;
                  }
                  var3 = stackIn_103_0;
                  do {
                    if (!(var3 < LoadingTextLabels.field_c)) {
                      this.renderAppletFrame(1);
                      AccountCreationController.pumpAwtEventQueue((byte) -109, MusicPatchEnvelope.field_h, DebouncedFieldValidator.field_e);
                      break;
                    }
                    this.processClientTick(-111);
                    var3++;
                  } while (var5 == 0);
                } while (var5 == 0);
              }
            } catch (java.lang.Throwable decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var1 = decompiledCaughtException;
              ValidatedTextField.reportClientError((Throwable) (var1), (byte) 100, (String) null);
              this.showErrorPage((byte) -85, "crash");
            }
            this.shutdownApplet(true, (byte) -83);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw CipherPacketBuffer.wrapClientException((Throwable) (var1), "fj.run()");
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void shutdownApplet(boolean param0, byte param1) {
        RuntimeException runtimeException = null;
        Object var3 = null;
        Throwable decompiledCaughtException = null;
        Exception var3_ref = null;
        Throwable var3_ref2 = null;
        try {
          var3 = this;
          synchronized (var3) {
            if (FullscreenFocusCanvas.field_d) {
              return;
            }
            FullscreenFocusCanvas.field_d = true;
          }
          if (MeshMaterial.field_c != null) {
            MeshMaterial.field_c.destroy();
          }
          try {
            if (param1 >= -10) {
              this.recreateAppletCanvas(40);
            }
            this.disposeClient((byte) -111);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3_ref = (Exception) (Object) decompiledCaughtException;
          }
          if (MusicPatchEnvelope.field_h != null) {
            try {
              MusicPatchEnvelope.field_h.removeFocusListener((java.awt.event.FocusListener) (this));
              MusicPatchEnvelope.field_h.getParent().remove((java.awt.Component) ((Object) MusicPatchEnvelope.field_h));
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var3_ref = (Exception) (Object) decompiledCaughtException;
            }
          }
          if (DebouncedFieldValidator.field_e != null) {
            try {
              DebouncedFieldValidator.field_e.shutdown((byte) 94);
            } catch (java.lang.Exception decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              var3_ref = (Exception) (Object) decompiledCaughtException;
            }
          }
          this.clearClientResources((byte) -124);
          if (SoundCache.field_h != null) {
            try {
              System.exit(0);
            } catch (java.lang.Throwable decompiledCaughtParameter3) {
              decompiledCaughtException = decompiledCaughtParameter3;
              var3_ref2 = decompiledCaughtException;
            }
          }
          System.out.println("Shutdown complete - clean:" + param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter4) {
          decompiledCaughtException = decompiledCaughtParameter4;
          runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "fj.BA(" + param0 + ',' + param1 + ')');
        }
    }

    public final void stop() {
        if (AppletClientReference.field_c != this ||
          FullscreenFocusCanvas.field_d) {
          return;
        }
        try {
          PlayfieldPlatforms.field_d = 4000L + ClientClock.correctedCurrentTimeMillis(-81);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "fj.stop()");
        }
    }

    private final void renderAppletFrame(int param0) {
        int fieldTemp$1 = 0;
        RuntimeException runtimeException = null;
        long var2_long = 0L;
        long var4 = 0L;
        java.awt.Insets var6 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_long = ClientClock.correctedCurrentTimeMillis(param0 + 102);
          var4 = ClientMenuSupport.field_d[ConfirmedEmailAvailabilityValidator.field_q];
          ClientMenuSupport.field_d[ConfirmedEmailAvailabilityValidator.field_q] = var2_long;
          ConfirmedEmailAvailabilityValidator.field_q = param0 + ConfirmedEmailAvailabilityValidator.field_q & 31;
          if (var4 != 0L &&
            var2_long > var4) {
          }
          fieldTemp$1 = SocialListLookup.field_a;
          SocialListLookup.field_a = SocialListLookup.field_a + 1;
          if (fieldTemp$1 > 50) {
            HuffmanDecoder.field_b = true;
            SocialListLookup.field_a = SocialListLookup.field_a - 50;
            MusicPatchEnvelope.field_h.setSize(MidiNoteMask.field_i, TaggedServerDataRequest.field_i);
            MusicPatchEnvelope.field_h.setVisible(true);
            boolean decompiledSharedTail0 = (null != SoundCache.field_h &&
              null == IntrusiveNode.field_b);
            if (!decompiledSharedTail0) {
              MusicPatchEnvelope.field_h.setLocation(NanoFrameTimer.field_e, ReflectionCheckQueue.field_d);
              decompiledSharedTail0 = (Bounce.field_N != 0);
            }
            if (decompiledSharedTail0) {
              var6 = SoundCache.field_h.getInsets();
              MusicPatchEnvelope.field_h.setLocation(var6.left + NanoFrameTimer.field_e, ReflectionCheckQueue.field_d + var6.top);
            }
          }
          this.renderClientFrame(4);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "fj.GA(" + param0 + ')');
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          GuestPlayConfirmationForm.field_H = true;
          HuffmanDecoder.field_b = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("fj.focusGained(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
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
          if (null != SoundCache.field_h) {
            stackIn_4_0 = null;
            return (String) (stackIn_4_0);
          }
          if (null != MeshMaterial.field_c &&
            this != MeshMaterial.field_c) {
            stackIn_12_0 = MeshMaterial.field_c.getParameter(param0);
            return stackIn_12_0;
          }
          stackIn_14_0 = super.getParameter(param0);
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_18_0 = var2;
          stackIn_18_1 = new StringBuilder().append("fj.getParameter(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    public final void windowDeactivated(java.awt.event.WindowEvent param0) {
    }

    protected AppletShell() {
        this.field_e = false;
    }

    abstract void disposeClient(byte param0);

    public final void destroy() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this == AppletClientReference.field_c &&
            !FullscreenFocusCanvas.field_d) {
            PlayfieldPlatforms.field_d = ClientClock.correctedCurrentTimeMillis(112);
            SecondaryNodeDeque.sleepMillis(5000L, 19406);
            ByteArrayPoolSupport.field_a = null;
            this.shutdownApplet(false, (byte) -57);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "fj.destroy()");
        }
    }

    static {
        field_k = "Loading sound effects";
        field_d = "Change display name";
        field_g = "Fullscreen";
        field_b = 0;
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
