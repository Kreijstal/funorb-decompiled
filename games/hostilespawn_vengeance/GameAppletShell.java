/*
 * Decompiled by CFR-JS 0.4.0.
 */
public abstract class GameAppletShell extends java.applet.Applet implements Runnable, java.awt.event.FocusListener, java.awt.event.WindowListener {
    static String field_g;
    static java.awt.Canvas field_h;
    static String field_c;
    static int[] field_d;
    boolean field_i;
    public static boolean field_f;
    public static int field_a;
    public static int field_b;
    public static boolean field_e;
    public static int field_l;
    public static int field_k;
    public static int field_j;

    public final void destroy() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this == RegistrationAgreementPane.field_E &&
            !SecondaryNodeDequeIterator.field_c) {
            MusicPatch.field_n = CorrectedClientClock.correctedCurrentTimeMillis((byte) 80);
            InvasionMissionScript.sleepMillis(5000L, (byte) -49);
            WeightedCacheEntry.field_t = null;
            this.shutdownApplet(0, false);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "se.destroy()");
        }
    }

    final synchronized void recreateGameCanvas(int param0) {
        Object var2 = null;
        java.awt.Insets var3 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (field_h != null) {
            field_h.removeFocusListener((java.awt.event.FocusListener) (this));
            field_h.getParent().setBackground(java.awt.Color.black);
            field_h.getParent().remove((java.awt.Component) ((Object) field_h));
          }
          boolean decompiledFrameRemainder0 = true;
          if (null == PasswordValidator.field_r) {
            if (DirectByteStorage.field_n != null) {
              var2 = DirectByteStorage.field_n;
              decompiledFrameRemainder0 = (var4 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (WorldObject.field_a == null) {
                var2 = RegistrationAgreementPane.field_E;
                if (var4 != 0) {
                  var2 = WorldObject.field_a;
                  var2 = PasswordValidator.field_r;
                }
              } else {
                var2 = WorldObject.field_a;
                if (var4 != 0) {
                  var2 = PasswordValidator.field_r;
                }
              }
            }
          } else {
            var2 = PasswordValidator.field_r;
          }
          ((java.awt.Container) (var2)).setLayout((java.awt.LayoutManager) null);
          field_h = (java.awt.Canvas) ((Object) new GameCanvas((java.awt.Component) (this)));
          ((java.awt.Container) (var2)).add((java.awt.Component) ((Object) field_h));
          field_h.setSize(ByteArrayPoolSupport.field_h, SpriteGeometry.field_s);
          field_h.setVisible(true);
          boolean decompiledSharedTail0 = (DirectByteStorage.field_n == var2);
          if (!decompiledSharedTail0) {
            field_h.setLocation(ArchiveSourceManager.field_a, MissionMusicAndPacketState.field_d);
            decompiledSharedTail0 = (var4 != 0);
          }
          if (decompiledSharedTail0) {
            var3 = DirectByteStorage.field_n.getInsets();
            field_h.setLocation(var3.left + ArchiveSourceManager.field_a, MissionMusicAndPacketState.field_d + var3.top);
          }
          field_h.addFocusListener((java.awt.event.FocusListener) (this));
          field_h.requestFocus();
          PcmResampler.field_a = true;
          ReflectionCheckPacketReader.field_i = true;
          RoutefindingAndMeshBuckets.field_a = true;
          SocketArchiveNetworkClient.field_s = false;
          StartupLogoMeshRenderer.field_c = CorrectedClientClock.correctedCurrentTimeMillis((byte) 80);
          if (param0 >= -35) {
            field_h = (java.awt.Canvas) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) (var2), "se.HB(" + param0 + ')');
        }
    }

    public final void windowIconified(java.awt.event.WindowEvent param0) {
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          ReflectionCheckPacketReader.field_i = true;
          RoutefindingAndMeshBuckets.field_a = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("se.focusGained(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public abstract void init();

    public final void stop() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this == RegistrationAgreementPane.field_E &&
            !SecondaryNodeDequeIterator.field_c) {
            MusicPatch.field_n = CorrectedClientClock.correctedCurrentTimeMillis((byte) 80) + 4000L;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "se.stop()");
        }
    }

    private final void renderAppletFrame(int param0) {
        int fieldTemp$1 = 0;
        long var2_long = 0L;
        long var4 = 0L;
        java.awt.Insets var6 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var6_int = 0;
        try {
          if (param0 > -8) {
            field_c = (String) null;
          }
          var2_long = CorrectedClientClock.correctedCurrentTimeMillis((byte) 80);
          var4 = FieldValidationStatus.field_d[VerticalScrollbar.field_Lb];
          FieldValidationStatus.field_d[VerticalScrollbar.field_Lb] = var2_long;
          VerticalScrollbar.field_Lb = 1 + VerticalScrollbar.field_Lb & 31;
          if (var4 != 0L &&
            var4 < var2_long) {
            var6_int = (int)(var2_long - var4);
            GrowableIntArray.field_c = (32000 + (var6_int >> 1)) / var6_int;
          }
          fieldTemp$1 = AudioPresetFader.field_e;
          AudioPresetFader.field_e = AudioPresetFader.field_e + 1;
          if (fieldTemp$1 > 50) {
            AudioPresetFader.field_e = AudioPresetFader.field_e - 50;
            RoutefindingAndMeshBuckets.field_a = true;
            field_h.setSize(ByteArrayPoolSupport.field_h, SpriteGeometry.field_s);
            field_h.setVisible(true);
            boolean decompiledSharedTail0 = (DirectByteStorage.field_n != null &&
              PasswordValidator.field_r == null);
            if (!decompiledSharedTail0) {
              field_h.setLocation(ArchiveSourceManager.field_a, MissionMusicAndPacketState.field_d);
              decompiledSharedTail0 = (HostileSpawn.field_I);
            }
            if (decompiledSharedTail0) {
              var6 = DirectByteStorage.field_n.getInsets();
              field_h.setLocation(ArchiveSourceManager.field_a + var6.left, MissionMusicAndPacketState.field_d + var6.top);
            }
          }
          this.renderFrame((byte) -48);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2), "se.GB(" + param0 + ')');
        }
    }

    final static void snapshotMouseInput(boolean param0) {
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        RuntimeException var1_ref = null;
        try {
          var1 = MeshFaceBucketsAndSoundEffects.field_b;
          synchronized (var1) {
            ArchiveSourceManager.field_o = ArchiveSourceManager.field_o + 1;
            EditableTextField.field_L = AccountRegistrationPanel.field_I;
            MousePositionAndCp1252Input.field_c = PowerLinkedEntitySupport.field_d;
            CachedArchiveSource.field_m = ScoreLookupAndRoutefindingState.field_b;
            SectorCacheStore.field_d = IntHashTable.field_e;
            IntHashTable.field_e = param0;
            LogoMesh.field_o = StartupLogoAndProgressDisplay.field_d;
            HudTextAndScoreLookupSupport.field_a = LabeledCheckboxRenderer.field_o;
            HuffmanDecoder.field_b = LockdownMissionScript.field_l;
            StartupLogoAndProgressDisplay.field_d = 0;
            ProxySocketFactory.field_m = GameMenuInputDispatcher.field_d;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = (RuntimeException) (Object) decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1_ref), "se.FB(" + param0 + ')');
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
          stackIn_5_1 = new StringBuilder().append("se.update(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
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
          if (null != DirectByteStorage.field_n) {
            stackIn_4_0 = null;
            return (String) (stackIn_4_0);
          }
          if (WorldObject.field_a != null &&
            this != WorldObject.field_a) {
            stackIn_12_0 = WorldObject.field_a.getParameter(param0);
            return stackIn_12_0;
          }
          stackIn_14_0 = super.getParameter(param0);
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_18_0 = var2;
          stackIn_18_1 = new StringBuilder().append("se.getParameter(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final void startApplet(int param0, int param1, int param2, byte param3, int param4, String param5, int param6) {
        try {
          PlatformTaskDispatcher dupTemp$0 = null;
          RuntimeException stackIn_23_0 = null;
          StringBuilder stackIn_23_1 = null;
          String stackIn_24_2 = null;
          Throwable decompiledCaughtException = null;
          PlatformTask var8 = null;
          Throwable var8_ref = null;
          RuntimeException var8_ref2 = null;
          int var9 = 0;
          var9 = HostileSpawn.field_I ? 1 : 0;
          try {
            try {
              if (RegistrationAgreementPane.field_E != null) {
                AxisScrollbar.field_Hb = AxisScrollbar.field_Hb + 1;
                if (AxisScrollbar.field_Hb < 3) {
                  this.getAppletContext().showDocument(this.getDocumentBase(), "_self");
                  return;
                }
                this.showErrorPage(3904, "alreadyloaded");
                return;
              }
              SpriteGeometry.field_s = param0;
              MissionMusicFader.field_x = param0;
              MissionScript.field_a = param6;
              ArchiveSourceManager.field_a = 0;
              RegistrationAgreementPane.field_E = this;
              ByteArrayPoolSupport.field_h = param1;
              WidgetStyleLayer.field_m = param1;
              MissionMusicAndPacketState.field_d = 0;
              HostileSpawn.field_B = BufferedRandomAccessFile.getActiveApplet(-1);
              dupTemp$0 = new PlatformTaskDispatcher(param2, param5, param4, true);
              GamePacketDiagnostics.field_b = dupTemp$0;
              WeightedCacheEntry.field_t = dupTemp$0;
              var8 = GamePacketDiagnostics.field_b.requestThreadStart(1, (Runnable) (this), -99);
              if (param3 <= 119) {
                field_d = (int[]) null;
              }
              while (true) {
                if (var8.status == 0) {
                  InvasionMissionScript.sleepMillis(10L, (byte) -49);
                  if (var9 == 0) {
                    continue;
                  }
                }
                break;
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var8_ref = decompiledCaughtException;
              PendingHighscoreLookup.reportClientError((byte) -118, (String) null, var8_ref);
              this.showErrorPage(3904, "crash");
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var8_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_23_0 = var8_ref2;
            stackIn_23_1 = new StringBuilder().append("se.IB(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
            if (param5 == null) {
              stackIn_24_2 = "null";
            } else {
              stackIn_24_2 = "{...}";
            }
            throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param6).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void windowDeactivated(java.awt.event.WindowEvent param0) {
    }

    public final void windowActivated(java.awt.event.WindowEvent param0) {
    }

    public final void windowDeiconified(java.awt.event.WindowEvent param0) {
    }

    abstract void renderFrame(byte param0);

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
          stackIn_5_1 = new StringBuilder().append("se.windowClosing(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    private final void shutdownApplet(int param0, boolean param1) {
        Exception exception = null;
        RuntimeException runtimeException = null;
        Object var3 = null;
        Throwable decompiledCaughtException = null;
        Object var3_ref = null;
        Throwable var3_ref2 = null;
        try {
          var3_ref = this;
          synchronized (var3_ref) {
            if (SecondaryNodeDequeIterator.field_c) {
              return;
            }
            SecondaryNodeDequeIterator.field_c = true;
          }
          if (WorldObject.field_a != null) {
            WorldObject.field_a.destroy();
          }
          try {
            this.prepareGameShutdown(21085);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            exception = (Exception) (Object) decompiledCaughtException;
          }
          if (param0 != 0) {
            this.windowClosed((java.awt.event.WindowEvent) null);
          }
          if (null != field_h) {
            try {
              field_h.removeFocusListener((java.awt.event.FocusListener) (this));
              field_h.getParent().remove((java.awt.Component) ((Object) field_h));
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          if (GamePacketDiagnostics.field_b != null) {
            try {
              GamePacketDiagnostics.field_b.shutdown((byte) 114);
            } catch (java.lang.Exception decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          this.releaseGameResources(28);
          if (DirectByteStorage.field_n != null) {
            try {
              System.exit(0);
            } catch (java.lang.Throwable decompiledCaughtParameter3) {
              decompiledCaughtException = decompiledCaughtParameter3;
              var3_ref2 = decompiledCaughtException;
            }
          }
          System.out.println("Shutdown complete - clean:" + param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter4) {
          decompiledCaughtException = decompiledCaughtParameter4;
          runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "se.EB(" + param0 + ',' + param1 + ')');
        }
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          ReflectionCheckPacketReader.field_i = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("se.focusLost(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void windowOpened(java.awt.event.WindowEvent param0) {
    }

    public final static void provideLoaderApplet(java.applet.Applet param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          WorldObject.field_a = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("se.provideLoaderApplet(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    abstract void prepareGameShutdown(int param0);

    public final void start() {
        if (this != RegistrationAgreementPane.field_E ||
          SecondaryNodeDequeIterator.field_c) {
          return;
        }
        try {
          MusicPatch.field_n = 0L;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "se.start()");
        }
    }

    final static void configureSessionSelectionUi(BitmapFont param0, int param1, BitmapFont param2, NineSliceFrame param3, int param4, int param5, NineSliceFrame param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13, int param14, int param15, NineSliceFrame param16, int param17, int param18, int param19, int param20) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var21 = null;
        try {
          DefaultTextWidgetRenderer.configureOverlayFontsAndLayout(126, param0, param12, param2);
          AccountConnectionPhase.setOverlayRowGeometry(param9, param17, param10, param13, (byte) -127);
          ArchiveIndex.setOverlayAnchor(param14, param19, -1);
          GameMenuController.configureSessionOptionFrames(param15 - 3996, param6, param7, param1, param11, param3);
          MouseWheelInput.configureFullscreenDialogFrame(param20, 126, param5, param16);
          MusicPatchNode.setFullscreenMenuTextColors(param8, param18, param4, true);
          if (param15 != 4000) {
            field_c = (String) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var21 = decompiledCaughtException;
          stackIn_6_0 = var21;
          stackIn_6_1 = new StringBuilder().append("se.AB(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',').append(param12).append(',').append(param13).append(',').append(param14).append(',').append(param15).append(',');
          if (param16 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param17).append(',').append(param18).append(',').append(param19).append(',').append(param20).append(')').toString());
        }
    }

    abstract void releaseGameResources(int param0);

    public final java.net.URL getDocumentBase() {
        RuntimeException var1 = null;
        Object stackIn_2_0 = null;
        java.net.URL stackIn_8_0 = null;
        java.net.URL stackIn_10_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != DirectByteStorage.field_n) {
            stackIn_2_0 = null;
            return (java.net.URL) (stackIn_2_0);
          }
          if (WorldObject.field_a != null &&
            this != WorldObject.field_a) {
            stackIn_8_0 = WorldObject.field_a.getDocumentBase();
            return stackIn_8_0;
          }
          stackIn_10_0 = super.getDocumentBase();
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "se.getDocumentBase()");
        }
    }

    private final void processClientTick(boolean param0) {
        RuntimeException runtimeException = null;
        long var2_long = 0L;
        long var4 = 0L;
        Throwable decompiledCaughtException = null;
        Object var6 = null;
        try {
          var2_long = CorrectedClientClock.correctedCurrentTimeMillis((byte) 80);
          var4 = ProxySocketFactory.field_e[HighscoreSubmissionAndContactSupport.field_f];
          ProxySocketFactory.field_e[HighscoreSubmissionAndContactSupport.field_f] = var2_long;
          if (0L != var4 &&
            var4 >= var2_long) {
          }
          HighscoreSubmissionAndContactSupport.field_f = 31 & 1 + HighscoreSubmissionAndContactSupport.field_f;
          var6 = this;
          synchronized (var6) {
            PcmResampler.field_a = ReflectionCheckPacketReader.field_i;
          }
          if (!param0) {
            field_c = (String) null;
          }
          this.updateGameTick((byte) -35);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "se.BB(" + param0 + ')');
        }
    }

    abstract void initializeGame(int param0);

    abstract void updateGameTick(byte param0);

    public final java.applet.AppletContext getAppletContext() {
        RuntimeException var1 = null;
        Object stackIn_4_0 = null;
        java.applet.AppletContext stackIn_12_0 = null;
        java.applet.AppletContext stackIn_14_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (DirectByteStorage.field_n != null) {
            stackIn_4_0 = null;
            return (java.applet.AppletContext) (stackIn_4_0);
          }
          if (WorldObject.field_a != null &&
            this != WorldObject.field_a) {
            stackIn_12_0 = WorldObject.field_a.getAppletContext();
            return stackIn_12_0;
          }
          stackIn_14_0 = super.getAppletContext();
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "se.getAppletContext()");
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
          var5 = HostileSpawn.field_I ? 1 : 0;
          try {
            try {
              boolean decompiledFrameRemainder3 = true;
              boolean decompiledFrameRemainder2 = true;
              boolean decompiledFrameCompleted0 = true;
              if (PlatformTaskDispatcher.field_u != null) {
                var1 = PlatformTaskDispatcher.field_u.toLowerCase();
                if (-1 != ((String) (var1)).indexOf("sun") ||
                  ((String) (var1)).indexOf("apple") != -1) {
                  var2 = PlatformTaskDispatcher.field_h;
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
                    this.showErrorPage(3904, "wrongjava");
                    decompiledFrameRemainder3 = (var5 != 0);
                  }
                  if ((decompiledFrameRemainder3) &&
                    (var2.startsWith("1.6.0_"))) {
                    var3 = 6;
                    while (var2.length() > var3) {
                      stackIn_68_0 = MissionMapEditor.isAsciiDigit(var2.charAt(var3), -49);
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
                      if (TextInputField.isDecimalInteger((byte) 126, (CharSequence) ((Object) var4)) &&
                        !(TextFieldValidator.parseDecimalInteger(109, (CharSequence) ((Object) var4)) >= 10)) {
                        this.showErrorPage(3904, "wrongjava");
                        decompiledFrameRemainder3 = (var5 != 0);
                      }
                    }
                  }
                }
              }
              if (((decompiledFrameRemainder3) && (decompiledFrameCompleted0)) &&
                (decompiledFrameRemainder2 = (PlatformTaskDispatcher.field_h != null))) {
                stackIn_68_0 = PlatformTaskDispatcher.field_h.startsWith("1.");
              }
              if ((decompiledFrameRemainder3) &&
                (decompiledFrameRemainder2) &&
                (stackIn_68_0)) {
                var1_int = 2;
                var2_int = 0;
                while (true) {
                  boolean decompiledFrameRemainder1 = true;
                  if (PlatformTaskDispatcher.field_h.length() > var1_int) {
                    var3 = PlatformTaskDispatcher.field_h.charAt(var1_int);
                    stackIn_83_0 = ~var3;
                    stackIn_83_1 = -49;
                    decompiledFrameRemainder1 = (var5 == 0);
                    if ((decompiledFrameRemainder1) && (stackIn_83_0 <= stackIn_83_1 && (57 >= var3 ||
                      var5 != 0))) {
                      var1_int++;
                      var2_int = 10 * var2_int - (48 - var3);
                      continue;
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    stackIn_83_0 = -6;
                    stackIn_83_1 = ~var2_int;
                  }
                  if (stackIn_83_0 < stackIn_83_1) {
                    break;
                  }
                  DelayedPacket.field_i = true;
                  break;
                }
              }
              if (decompiledFrameRemainder3) {
                var1 = RegistrationAgreementPane.field_E;
                if (WorldObject.field_a != null) {
                  var1 = WorldObject.field_a;
                }
                var2_ref = PlatformTaskDispatcher.field_i;
                if (null != var2_ref) {
                  try {
                    var2_ref.invoke(var1, new Object[]{Boolean.TRUE});
                  } catch (java.lang.Throwable decompiledCaughtParameter0) {
                    decompiledCaughtException = decompiledCaughtParameter0;
                    var3_ref_Throwable = decompiledCaughtException;
                  }
                }
                InteractiveWidget.recordMaximumHeapMegabytes(1048576);
                this.recreateGameCanvas(-54);
                TormentMissionScript.field_n = LabeledCheckboxRenderer.createAwtRasterBuffer(ByteArrayPoolSupport.field_h, (java.awt.Component) ((Object) field_h), SpriteGeometry.field_s, false);
                this.initializeGame(-4323);
                InvasionMissionScript.field_v = BridgeMissionScript.createNanoFrameTimer(false);
                do {
                  boolean decompiledFrameRemainder0 = true;
                  if (MusicPatch.field_n != 0L) {
                    stackIn_102_0 = compareLongs(CorrectedClientClock.correctedCurrentTimeMillis((byte) 80), MusicPatch.field_n);
                    decompiledFrameRemainder0 = (var5 == 0);
                    if ((decompiledFrameRemainder0) &&
                      (stackIn_102_0 >= 0)) {
                      break;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    LeaderboardRankingState.field_a = InvasionMissionScript.field_v.waitAndCountTicks(AudioPresetFader.field_a, 107);
                    stackIn_102_0 = 0;
                  }
                  var3 = stackIn_102_0;
                  do {
                    if (!(var3 < LeaderboardRankingState.field_a)) {
                      this.renderAppletFrame(-114);
                      ClientAwtAndPacketSupport.postAwtWakeupEvent(GamePacketDiagnostics.field_b, 1001, field_h);
                      break;
                    }
                    this.processClientTick(true);
                    var3++;
                  } while (var5 == 0);
                } while (var5 == 0);
              }
            } catch (java.lang.Throwable decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var1 = decompiledCaughtException;
              PendingHighscoreLookup.reportClientError((byte) -125, (String) null, (Throwable) (var1));
              this.showErrorPage(3904, "crash");
            }
            this.shutdownApplet(0, true);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw AccountCreationResultPanel.wrapClientException((Throwable) (var1), "se.run()");
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final java.net.URL getCodeBase() {
        RuntimeException var1;
        if (null != DirectByteStorage.field_n) {
          return null;
        }
        if (WorldObject.field_a != null &&
          this != WorldObject.field_a) {
          return WorldObject.field_a.getCodeBase();
        }
        return super.getCodeBase();
    }

    public final void windowClosed(java.awt.event.WindowEvent param0) {
    }

    protected GameAppletShell() {
        this.field_i = false;
    }

    public static void clearAppletStatics(byte param0) {
        try {
          field_c = null;
          field_g = null;
          int var1_int = -114 % ((-33 - param0) / 61);
          field_h = null;
          field_d = null;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "se.JB(" + param0 + ')');
        }
    }

    final void showErrorPage(int param0, String param1) {
        try {
          RuntimeException stackIn_16_0 = null;
          StringBuilder stackIn_16_1 = null;
          String stackIn_17_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var3 = null;
          Exception var3_ref = null;
          RuntimeException var3_ref2 = null;
          try {
            if (this.field_i) {
              return;
            }
            this.field_i = true;
            System.out.println("error_game_" + param1);
            try {
              if (param0 != 3904) {
                this.init();
              }
              JavaScriptBridge.callWithoutArguments("loggedout", BufferedRandomAccessFile.getActiveApplet(param0 ^ -3905), -126);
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
            stackIn_16_1 = new StringBuilder().append("se.DB(").append(param0).append(',');
            if (param1 == null) {
              stackIn_17_2 = "null";
            } else {
              stackIn_17_2 = "{...}";
            }
            throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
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
          if (RegistrationAgreementPane.field_E == this &&
            !SecondaryNodeDequeIterator.field_c) {
            RoutefindingAndMeshBuckets.field_a = true;
            if (DelayedPacket.field_i &&
              CorrectedClientClock.correctedCurrentTimeMillis((byte) 80) - StartupLogoMeshRenderer.field_c > 1000L) {
              var2 = param0.getClipBounds();
              if (null != var2) {
                if (var2.width < WidgetStyleLayer.field_m) {
                  return;
                }
                if (var2.height < MissionMusicFader.field_x) {
                  return;
                }
              }
              SocketArchiveNetworkClient.field_s = true;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_23_0 = var2_ref;
          stackIn_23_1 = new StringBuilder().append("se.paint(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    final boolean allowAppletStartup(int param0) {
        return true;
    }

    static {
        field_g = null;
        field_d = new int[8192];
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
