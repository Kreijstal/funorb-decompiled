/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class PcmOutputWorker implements Runnable {
    volatile AudioOutput[] field_g;
    static BufferedRandomAccessFile field_b;
    static String[] field_f;
    static String field_c;
    static NormalMappedSprite field_e;
    PlatformTaskDispatcher field_h;
    volatile boolean field_d;
    volatile boolean field_a;

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          PcmOutputWorker.getVisibleTooltipText(89);
        }
        field_c = null;
        field_b = null;
        field_e = null;
        field_f = null;
    }

    final static String getVisibleTooltipText(int param0) {
        if (param0 != 1) {
          field_e = (NormalMappedSprite) null;
        }
        if (CachedArchiveSource.field_f) {
          return null;
        }
        if (ClientTooltipState.field_a < MusicPatchNode.field_z) {
          return null;
        }
        if (!(MusicPatchNode.field_z + ConfirmedEmailAvailabilityValidator.field_p <= ClientTooltipState.field_a)) {
          return ScreenWipeTransition.field_c;
        }
        return null;
    }

    final static int pollArchiveNetworkConnection(int param0) {
        try {
          int stackIn_14_0 = 0;
          int stackIn_24_0 = 0;
          int stackIn_29_0 = 0;
          int stackIn_34_0 = 0;
          int stackIn_36_0 = 0;
          Throwable decompiledCaughtException = null;
          int var1_int = 0;
          IOException var1 = null;
          PacketBuffer var2 = null;
          if (4 <= Raider.field_a.field_h) {
            if (Raider.field_a.field_c == -1) {
              return 3;
            }
            if (Raider.field_a.field_c == -2) {
              return 4;
            }
            return 1;
          }
          try {
            if (RememberedLoginMethod.field_f == 0) {
              IterableNodeHashTable.field_e = ByteArrayPoolSupport.field_f.requestDirectSocket(param0 ^ -119, MasteryOrbWidget.field_T, MusicPatchEnvelope.field_d);
              RememberedLoginMethod.field_f = RememberedLoginMethod.field_f + 1;
            }
            if (RememberedLoginMethod.field_f == 1) {
              if (IterableNodeHashTable.field_e.status == 2) {
                stackIn_14_0 = KeyboardQueueState.recordArchiveConnectionFailure(-5, -1);
                return stackIn_14_0;
              }
              if (IterableNodeHashTable.field_e.status == 1) {
                RememberedLoginMethod.field_f = RememberedLoginMethod.field_f + 1;
              }
            }
            if (RememberedLoginMethod.field_f == 2) {
              QueuedAchievementQuery.field_l = new BufferedSocket((java.net.Socket) (IterableNodeHashTable.field_e.result), ByteArrayPoolSupport.field_f);
              var2 = new PacketBuffer(13);
              AccountRegistrationPanel.writeClientVersionHeader(AccountNameResponses.field_b, var2, CombatState.field_a, param0 + 127, RadialSelectorWidget.field_J);
              var2.writeByte(6, 15);
              var2.writeInt((byte) 63, ValidationStatusIcon.field_I);
              QueuedAchievementQuery.field_l.queueWrite(var2.payload, false, 0, 13);
              RememberedLoginMethod.field_f = RememberedLoginMethod.field_f + 1;
              FindDragonDialog.field_s = DungeonAssetInitialization.correctedCurrentTimeMillis(param0 - 2456) + 30000L;
            }
            if (RememberedLoginMethod.field_f == 3) {
              if (0 >= QueuedAchievementQuery.field_l.availableBytes(0)) {
                if (DungeonAssetInitialization.correctedCurrentTimeMillis(-2456) > FindDragonDialog.field_s) {
                  stackIn_29_0 = KeyboardQueueState.recordArchiveConnectionFailure(param0 - 5, -2);
                  return stackIn_29_0;
                }
              } else {
                var1_int = QueuedAchievementQuery.field_l.readSingleByte((byte) -108);
                if (0 != var1_int) {
                  stackIn_24_0 = KeyboardQueueState.recordArchiveConnectionFailure(-5, var1_int);
                  return stackIn_24_0;
                }
                RememberedLoginMethod.field_f = RememberedLoginMethod.field_f + 1;
              }
            }
            if (param0 != 0) {
              field_f = (String[]) null;
            }
            if (RememberedLoginMethod.field_f != 4) {
              stackIn_36_0 = -1;
              return stackIn_36_0;
            }
            Raider.field_a.attachSocket(QueuedAchievementQuery.field_l, ByteArrayPoolSupport.field_c, (byte) 118);
            QueuedAchievementQuery.field_l = null;
            RememberedLoginMethod.field_f = 0;
            IterableNodeHashTable.field_e = null;
            stackIn_34_0 = 0;
            return stackIn_34_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (IOException) (Object) decompiledCaughtException;
            return KeyboardQueueState.recordArchiveConnectionFailure(-5, -3);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void updateStartupLogoPieceTransform(int param0, int param1) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        var6 = DungeonAssault.field_K;
        var2 = 0;
        var3 = MouseWheelInput.field_d;
        if (var3 < 5) {
          var2 = 8192 * (var3 * var3) / 1100;
        } else {
          if (var3 < 105) {
            var2 = (-40960 + var3 * 16384) / 220;
          } else {
            if (var3 < 120) {
              var3 = -var3 + 120;
              var2 = -(var3 * (var3 * 8192) / 3300) + 8192;
            }
          }
        }
        var4 = 1;
        var5 = 0;
        if (param1 == 1) {
          var5 = 1;
        }
        if (param1 == 3) {
          var4 = -1;
        }
        if (param1 == 4) {
          var4 = 1;
          var5 = 1;
        }
        if (5 == param1) {
          var4 = -1;
          var5 = 1;
        }
        if (param1 == 6) {
          var4 = 1;
          var5 = -1;
        }
        if (param1 == param0 ||
          param1 == 8) {
          var5 = -1;
          var4 = -1;
        }
        if (param1 == 11) {
          var4 = -1;
        }
        if (12 == param1) {
          var5 = -1;
          var4 = -1;
        }
        if (param1 == 13) {
          var5 = -1;
          var4 = 1;
        }
        if (param1 == 14) {
          var4 = -1;
          var5 = 1;
        }
        if (param1 == 15) {
          var5 = 1;
          var4 = 1;
        }
        CombatState.field_e = ArchiveRequest.createPitchYawTransform(var5 * var2, var2 * var4, (byte) 84);
    }

    public final void run() {
        int var1_int = 0;
        AudioOutput var2 = null;
        int var4 = DungeonAssault.field_K;
        this.field_d = true;
        try {
          while (!this.field_a) {
            for (var1_int = 0; var1_int < 2; var1_int++) {
              var2 = this.field_g[var1_int];
              if (var2 == null) {
              } else {
                var2.serviceOutput();
              }
            }
            CombatState.sleepMillis(0, 10L);
            Object var5 = (Object) null;
            NodeHashTableIterator.postAwtWakeupEvent(this.field_h, (Object) null, (byte) -32);
          }
        } catch (Exception exception) {
          String var6 = (String) null;
          LogoMeshMaterial.reportClientError((Throwable) ((Object) exception), 1, (String) null);
        } finally {
          this.field_d = false;
        }
    }

    final static void configureMenuChoiceFrames(SpriteFrameSkin param0, byte param1, int param2, int param3, int param4, SpriteFrameSkin param5) {
        try {
          TextHotspotBounds.field_j = param4;
          InsetIconLabelRenderer.field_t = param3;
          MembershipBenefitsResources.field_d = param5;
          DungeonImageButton.field_G = param0;
          RaiderDefinition.field_q = param2;
          if (param1 != -40) {
            field_c = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "bk.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    PcmOutputWorker() {
        this.field_g = new AudioOutput[2];
        this.field_a = false;
        this.field_d = false;
    }

    static {
        field_c = "Type your email address again to make sure it's correct";
        field_f = new String[]{null, "<%guardians> require a raider either to <%dodge> (testing against the room's <%snare>), or, more commonly, <%sneak> (against the room's <%detect>)"};
    }
}
