/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseInput implements java.awt.event.MouseListener, java.awt.event.MouseMotionListener, java.awt.event.FocusListener {
    static RgbSprite field_k;
    static RgbSprite field_b;
    static RgbSprite[] field_e;
    static RgbSprite field_l;
    static int[] field_a;
    static AccountConnectionPhase field_d;
    static RgbSprite field_g;
    static String[] field_i;
    static String field_c;
    static RgbSprite field_j;
    static String field_f;
    static AccountConnectionPhase field_h;

    final static void openLoginWorkflow(int param0) {
        if (param0 != -1) {
          return;
        }
        StartupLogoAndProgressDisplay.showProgressOverlay((byte) -100);
        RadialSelectorWidget.setAccountUiAction((byte) -128, 4);
    }

    public final synchronized void mouseMoved(java.awt.event.MouseEvent param0) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != MeshFaceBucketsAndSoundEffects.field_b) {
            ArchiveSourceManager.field_o = 0;
            PowerLinkedEntitySupport.field_d = param0.getX();
            ScoreLookupAndRoutefindingState.field_b = param0.getY();
            IntHashTable.field_e = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ci.mouseMoved(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static int hashCp1252Text(int param0, CharSequence param1) {
        int var4 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var5 = 0;
        int stackIn_7_0 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = HostileSpawn.field_I ? 1 : 0;
        try {
          var2_int = param1.length();
          var3 = 0;
          for (var4 = 0; var4 < var2_int; var4++) {
            var3 = (var3 << 5) + (-var3 + MissionSelectAndCp1252Support.encodeCp1252Character(false, param1.charAt(var4)));
          }
          if (param0 >= -30) {
            MouseInput.clearMouseInputStatics(99);
          }
          stackIn_7_0 = var3;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("ci.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static RgbSprite loadNamedSprite(String param0, int param1, String param2, ResourceArchive param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        RgbSprite stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param3.getGroupIdByName((byte) -2, param0);
          var5 = -39 % ((76 - param1) / 32);
          var6 = param3.getFileIdByName(var4_int, param2, -1);
          stackIn_1_0 = MeshFaceBucketsAndSoundEffects.loadFirstRgbSprite(param3, 65, var6, var4_int);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_4_0 = var4;
          stackIn_4_1 = new StringBuilder().append("ci.F(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public final synchronized void mousePressed(java.awt.event.MouseEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (MeshFaceBucketsAndSoundEffects.field_b != null) {
            ArchiveSourceManager.field_o = 0;
            LabeledCheckboxRenderer.field_o = param0.getX();
            LockdownMissionScript.field_l = param0.getY();
            CorrectedClientClock.correctedCurrentTimeMillis((byte) 80);
            if (!javax.swing.SwingUtilities.isRightMouseButton(param0)) {
              StartupLogoAndProgressDisplay.field_d = 1;
              AccountRegistrationPanel.field_I = 1;
            } else {
              StartupLogoAndProgressDisplay.field_d = 2;
              AccountRegistrationPanel.field_I = 2;
            }
            var2_int = param0.getModifiers();
            if ((var2_int & 16) != 0) {
              GameMenuInputDispatcher.field_d = GameMenuInputDispatcher.field_d | 1;
            }
            if (0 != (var2_int & 8)) {
              GameMenuInputDispatcher.field_d = GameMenuInputDispatcher.field_d | 2;
            }
            if ((4 & var2_int) != 0) {
              GameMenuInputDispatcher.field_d = GameMenuInputDispatcher.field_d | 4;
            }
            IntHashTable.field_e = true;
          }
          if (param0.isPopupTrigger()) {
            param0.consume();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_18_0 = var2;
          stackIn_18_1 = new StringBuilder().append("ci.mousePressed(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    public final synchronized void mouseDragged(java.awt.event.MouseEvent param0) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (MeshFaceBucketsAndSoundEffects.field_b != null) {
            ArchiveSourceManager.field_o = 0;
            PowerLinkedEntitySupport.field_d = param0.getX();
            ScoreLookupAndRoutefindingState.field_b = param0.getY();
            IntHashTable.field_e = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ci.mouseDragged(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final synchronized void mouseExited(java.awt.event.MouseEvent param0) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (MeshFaceBucketsAndSoundEffects.field_b != null) {
            ArchiveSourceManager.field_o = 0;
            PowerLinkedEntitySupport.field_d = -1;
            ScoreLookupAndRoutefindingState.field_b = -1;
            IntHashTable.field_e = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ci.mouseExited(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (MeshFaceBucketsAndSoundEffects.field_b != null) {
            AccountRegistrationPanel.field_I = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ci.focusLost(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void applyPlayerPressureEffect(int param0, int param1) {
        int var2 = 0;
        if (MusicPatchPcmStream.field_l) {
          return;
        }
        if (param1 < 39) {
          return;
        }
        RasterAndMixerState.field_g = RasterAndMixerState.field_g - param0;
        if (!(MenuWidget.field_gb > 0)) {
          var2 = (int)(15.0 * Math.random());
          RasterAndMixerState.field_c.playSample(SpriteLoadingAndHighscoreSupport.field_b[1 + var2], (int)(30.0 * Math.random()) + 85, 2 * EncodedNameCredentials.field_i);
          MenuWidget.field_gb = 50 + (int)(50.0 * Math.random());
        }
        if (NanoFrameTimer.field_f < 25) {
          NanoFrameTimer.field_f = 25;
        }
    }

    public final void mouseClicked(java.awt.event.MouseEvent param0) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0.isPopupTrigger()) {
            param0.consume();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ci.mouseClicked(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final synchronized void mouseEntered(java.awt.event.MouseEvent param0) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (MeshFaceBucketsAndSoundEffects.field_b != null) {
            ArchiveSourceManager.field_o = 0;
            PowerLinkedEntitySupport.field_d = param0.getX();
            ScoreLookupAndRoutefindingState.field_b = param0.getY();
            IntHashTable.field_e = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ci.mouseEntered(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    final static void writeAchievementScoreLookup(int param0, int param1, PendingAchievementScoreLookup param2) {
        CipherPacketBuffer var5 = null;
        int var4 = 0;
        try {
          var5 = AccountRequestIdentifier.field_b;
          var5.writeCipheredByte(param1 ^ 19317, param0);
          var5.field_i = var5.field_i + 1;
          var4 = var5.field_i;
          if (param1 != 2) {
            MouseInput.clearMouseInputStatics(-16);
          }
          var5.writeByte(114, 1);
          var5.writeByte(94, param2.field_m);
          var5.writeByte(param1 ^ 96, param2.field_p);
          var5.writeInt(param2.field_i, param1 + 25249);
          var5.writeInt(param2.field_k, 25251);
          var5.writeInt(param2.field_h, 25251);
          var5.writeInt(param2.field_j, 25251);
          var5.appendCrc32(var4, -84);
          var5.patchByteLength(var5.field_i - var4, param1 - 19722);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ci.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearMouseInputStatics(int param0) {
        field_e = null;
        field_i = null;
        field_l = null;
        field_k = null;
        field_d = null;
        field_h = null;
        field_g = null;
        field_f = null;
        field_a = null;
        field_c = null;
        field_j = null;
        field_b = null;
        if (param0 >= -1) {
          MouseInput.openLoginWorkflow(-124);
        }
    }

    public final synchronized void mouseReleased(java.awt.event.MouseEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != MeshFaceBucketsAndSoundEffects.field_b) {
            ArchiveSourceManager.field_o = 0;
            AccountRegistrationPanel.field_I = 0;
            IntHashTable.field_e = true;
            var2_int = param0.getModifiers();
            if ((var2_int & 16) != 0) {
              GameMenuInputDispatcher.field_d = GameMenuInputDispatcher.field_d & -2;
            }
            if ((var2_int & 8) != 0) {
              GameMenuInputDispatcher.field_d = GameMenuInputDispatcher.field_d & -3;
            }
            if (0 != (var2_int & 4)) {
              GameMenuInputDispatcher.field_d = GameMenuInputDispatcher.field_d & -5;
            }
          }
          if (param0.isPopupTrigger()) {
            param0.consume();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("ci.mouseReleased(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    static {
        field_a = new int[]{0, 0};
        field_e = new RgbSprite[25];
        field_i = new String[]{"Explore new levels", "Continue the story", "Kill more aliens"};
        field_c = "Service unavailable";
        field_d = new AccountConnectionPhase();
        field_f = "Loading levels";
        field_h = new AccountConnectionPhase();
    }
}
