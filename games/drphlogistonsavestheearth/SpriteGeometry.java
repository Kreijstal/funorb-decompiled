/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class SpriteGeometry extends DualLinkNode {
    int field_C;
    int field_y;
    int field_v;
    int field_w;
    static String field_u;
    static int[] field_x;
    static LoginMethod field_A;
    int field_D;
    static int field_F;
    static int[] field_E;
    int field_z;

    abstract void drawRotatedAboutNearest(int param0, int param1, int param2, int param3, int param4, int param5);

    public static void clearLevelAndLoginSupportReferences(int param0) {
        if (param0 < -44) {
          field_x = null;
          field_E = null;
          field_u = null;
          field_A = null;
          return;
        }
        SpriteGeometry.advanceToNextLevel(-109);
        field_x = null;
        field_E = null;
        field_u = null;
        field_A = null;
    }

    final void drawTransformedAboutCenter(int param0, int param1, int param2, int param3, int param4) {
        int var6 = 0;
        int var7 = 0;
        int var6Lifetime1;
        int var7Lifetime1;
        if (param0 == 5) {
          var6 = this.field_z << 3;
          param4 = (param4 << 4) + (15 & var6);
          var7 = this.field_C << 3;
          param1 = (param1 << 4) + (15 & var7);
          this.drawRotatedAboutNearest(var6, var7, param4, param1, param3, param2);
          return;
        }
        this.field_z = 65;
        var6Lifetime1 = this.field_z << 3;
        param4 = (param4 << 4) + (15 & var6Lifetime1);
        var7Lifetime1 = this.field_C << 3;
        param1 = (param1 << 4) + (15 & var7Lifetime1);
        this.drawRotatedAboutNearest(var6Lifetime1, var7Lifetime1, param4, param1, param3, param2);
    }

    final static void advanceToNextLevel(int param0) {
        int var1;
        int var2;
        var2 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        GameplayPresentationSupport.field_e = null;
        ValidationStatusIcon.field_J = 0;
        GameMenuLayout.field_d = 0;
        ParticleTrail.field_j = new LevelImpactEffect[3];
        if (param0 == -8372) {
          DisplayNameSupport.field_c = -100;
          LoginMethod.field_a.setPlayerShieldStrength(255, 0);
          LoginMethod.field_a.field_N = (double)(-MusicPatchPcmStream.field_l);
          LoginMethod.field_a.field_D = 190.0;
          LoginMethod.field_a.levelNumber = LoginMethod.field_a.levelNumber + 1;
          LoginMethod.field_a.field_j = 0.0;
          LoginMethod.field_a.field_c = 0.0;
          if (!CheckboxWidget.field_J[LoginMethod.field_a.levelNumber][PowerUpPickup.field_t]) {
            PowerUpPickup.field_t = 0;
          }
          LoginMethod.field_a.field_T = 0;
          LoginMethod.field_a.field_R = 0;
          var1 = LoginMethod.field_a.levelNumber;
          if (var1 != 0 &&
            var1 != 3 &&
            var1 != 6) {
            GouraudRasterizer.field_d = 7;
            IterableNodeHashTable.field_d = -1;
          } else {
            IterableNodeHashTable.field_d = -1;
            GouraudRasterizer.field_d = 6;
          }
          LoginMethod.field_a.field_X = 0;
          var1 = LoginMethod.field_a.levelNumber;
          switch (var1) {
            case 0:
              ByteArrayPoolSupport.switchMusicTrack(-1, true, DelimiterTextSupport.field_c);
              break;
            case 3:
              ByteArrayPoolSupport.switchMusicTrack(-1, true, ActorParticleTrail.field_l);
              break;
            case 4:
              ByteArrayPoolSupport.switchMusicTrack(-1, true, ActorParticleTrail.field_l);
              break;
            default:
              if (7 != var1 &&
                var1 != 8) {
                break;
              }
              ByteArrayPoolSupport.switchMusicTrack(param0 + 8371, true, GameLoginPacketSupport.field_e);
              if (LoginMethod.field_a.levelNumber >= 3) {
                if (GuestSessionSupport.isGuestSession(param0 ^ -8372)) {
                  LoginMethod.field_a.returnToMenuWithRunResults((byte) 69);
                } else {
                  if (0 >= CheckboxPainter.field_g) {
                    LoginMethod.field_a.returnToMenuWithRunResults((byte) 69);
                  }
                }
              }
              if (!CheckboxWidget.field_J[LoginMethod.field_a.levelNumber][PowerUpPickup.field_t]) {
                PowerUpPickup.field_t = 0;
              }
              if (DiskArchiveRequest.field_K.length <= LoginMethod.field_a.levelNumber) {
                ByteArrayPoolSupport.switchMusicTrack(param0 ^ 8371, false, TrackedSoundEffect.field_l);
                LoginMethod.field_a.returnToMenuWithRunResults((byte) 98);
              } else {
                LoginMethod.field_a.field_G = DiskArchiveRequest.field_K[LoginMethod.field_a.levelNumber];
              }
              BufferedSocket.field_a = -150;
              LoginMethod.field_a.field_J = 0;
              LoginMethod.field_a.resetLevelSession(86);
              return;
            case 6:
              ByteArrayPoolSupport.switchMusicTrack(param0 + 8371, true, GameLoginPacketSupport.field_e);
              break;
            case 5:
              ByteArrayPoolSupport.switchMusicTrack(-1, true, ActorParticleTrail.field_l);
              break;
            case 2:
              ByteArrayPoolSupport.switchMusicTrack(-1, true, DelimiterTextSupport.field_c);
              break;
            case 1:
              ByteArrayPoolSupport.switchMusicTrack(-1, true, DelimiterTextSupport.field_c);
              break;
          }
          boolean decompiledFrameRemainder0 = true;
          if (LoginMethod.field_a.levelNumber >= 3) {
            if (GuestSessionSupport.isGuestSession(param0 ^ -8372)) {
              LoginMethod.field_a.returnToMenuWithRunResults((byte) 69);
              if (!CheckboxWidget.field_J[LoginMethod.field_a.levelNumber][PowerUpPickup.field_t]) {
                PowerUpPickup.field_t = 0;
              }
              if (DiskArchiveRequest.field_K.length <= LoginMethod.field_a.levelNumber) {
                ByteArrayPoolSupport.switchMusicTrack(param0 ^ 8371, false, TrackedSoundEffect.field_l);
                LoginMethod.field_a.returnToMenuWithRunResults((byte) 98);
              } else {
                LoginMethod.field_a.field_G = DiskArchiveRequest.field_K[LoginMethod.field_a.levelNumber];
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              if (0 >= CheckboxPainter.field_g) {
                LoginMethod.field_a.returnToMenuWithRunResults((byte) 69);
                if (!CheckboxWidget.field_J[LoginMethod.field_a.levelNumber][PowerUpPickup.field_t]) {
                  PowerUpPickup.field_t = 0;
                }
                if (DiskArchiveRequest.field_K.length <= LoginMethod.field_a.levelNumber) {
                  ByteArrayPoolSupport.switchMusicTrack(param0 ^ 8371, false, TrackedSoundEffect.field_l);
                  LoginMethod.field_a.returnToMenuWithRunResults((byte) 98);
                } else {
                  LoginMethod.field_a.field_G = DiskArchiveRequest.field_K[LoginMethod.field_a.levelNumber];
                }
                decompiledFrameRemainder0 = false;
              }
            }
          }
          if (decompiledFrameRemainder0) {
            if (!CheckboxWidget.field_J[LoginMethod.field_a.levelNumber][PowerUpPickup.field_t]) {
              PowerUpPickup.field_t = 0;
              if (DiskArchiveRequest.field_K.length <= LoginMethod.field_a.levelNumber) {
                ByteArrayPoolSupport.switchMusicTrack(param0 ^ 8371, false, TrackedSoundEffect.field_l);
                LoginMethod.field_a.returnToMenuWithRunResults((byte) 98);
              } else {
                LoginMethod.field_a.field_G = DiskArchiveRequest.field_K[LoginMethod.field_a.levelNumber];
              }
            } else {
              if (DiskArchiveRequest.field_K.length > LoginMethod.field_a.levelNumber) {
                LoginMethod.field_a.field_G = DiskArchiveRequest.field_K[LoginMethod.field_a.levelNumber];
              } else {
                ByteArrayPoolSupport.switchMusicTrack(param0 ^ 8371, false, TrackedSoundEffect.field_l);
                LoginMethod.field_a.returnToMenuWithRunResults((byte) 98);
              }
            }
          }
        } else {
          SpriteGeometry.advanceToNextLevel(85);
          DisplayNameSupport.field_c = -100;
          LoginMethod.field_a.setPlayerShieldStrength(255, 0);
          LoginMethod.field_a.field_N = (double)(-MusicPatchPcmStream.field_l);
          LoginMethod.field_a.field_D = 190.0;
          LoginMethod.field_a.levelNumber = LoginMethod.field_a.levelNumber + 1;
          LoginMethod.field_a.field_j = 0.0;
          LoginMethod.field_a.field_c = 0.0;
          if (!CheckboxWidget.field_J[LoginMethod.field_a.levelNumber][PowerUpPickup.field_t]) {
            PowerUpPickup.field_t = 0;
          }
          LoginMethod.field_a.field_T = 0;
          LoginMethod.field_a.field_R = 0;
          var1 = LoginMethod.field_a.levelNumber;
          if (var1 != 0 &&
            var1 != 3 &&
            var1 != 6) {
            GouraudRasterizer.field_d = 7;
            IterableNodeHashTable.field_d = -1;
          } else {
            IterableNodeHashTable.field_d = -1;
            GouraudRasterizer.field_d = 6;
          }
          LoginMethod.field_a.field_X = 0;
          var1 = LoginMethod.field_a.levelNumber;
          switch (var1) {
            case 0:
              ByteArrayPoolSupport.switchMusicTrack(-1, true, DelimiterTextSupport.field_c);
              break;
            case 3:
              ByteArrayPoolSupport.switchMusicTrack(-1, true, ActorParticleTrail.field_l);
              if (LoginMethod.field_a.levelNumber >= 3) {
                if (GuestSessionSupport.isGuestSession(param0 ^ -8372)) {
                  LoginMethod.field_a.returnToMenuWithRunResults((byte) 69);
                  if (!CheckboxWidget.field_J[LoginMethod.field_a.levelNumber][PowerUpPickup.field_t]) {
                    PowerUpPickup.field_t = 0;
                  }
                  if (DiskArchiveRequest.field_K.length <= LoginMethod.field_a.levelNumber) {
                    ByteArrayPoolSupport.switchMusicTrack(param0 ^ 8371, false, TrackedSoundEffect.field_l);
                    LoginMethod.field_a.returnToMenuWithRunResults((byte) 98);
                  } else {
                    LoginMethod.field_a.field_G = DiskArchiveRequest.field_K[LoginMethod.field_a.levelNumber];
                  }
                  BufferedSocket.field_a = -150;
                  LoginMethod.field_a.field_J = 0;
                  LoginMethod.field_a.resetLevelSession(86);
                  return;
                }
                if (0 >= CheckboxPainter.field_g) {
                  LoginMethod.field_a.returnToMenuWithRunResults((byte) 69);
                  if (!CheckboxWidget.field_J[LoginMethod.field_a.levelNumber][PowerUpPickup.field_t]) {
                    PowerUpPickup.field_t = 0;
                  }
                  if (DiskArchiveRequest.field_K.length <= LoginMethod.field_a.levelNumber) {
                    ByteArrayPoolSupport.switchMusicTrack(param0 ^ 8371, false, TrackedSoundEffect.field_l);
                    LoginMethod.field_a.returnToMenuWithRunResults((byte) 98);
                  } else {
                    LoginMethod.field_a.field_G = DiskArchiveRequest.field_K[LoginMethod.field_a.levelNumber];
                  }
                  BufferedSocket.field_a = -150;
                  LoginMethod.field_a.field_J = 0;
                  LoginMethod.field_a.resetLevelSession(86);
                  return;
                }
              }
              if (!CheckboxWidget.field_J[LoginMethod.field_a.levelNumber][PowerUpPickup.field_t]) {
                PowerUpPickup.field_t = 0;
                if (DiskArchiveRequest.field_K.length <= LoginMethod.field_a.levelNumber) {
                  ByteArrayPoolSupport.switchMusicTrack(param0 ^ 8371, false, TrackedSoundEffect.field_l);
                  LoginMethod.field_a.returnToMenuWithRunResults((byte) 98);
                } else {
                  LoginMethod.field_a.field_G = DiskArchiveRequest.field_K[LoginMethod.field_a.levelNumber];
                }
                BufferedSocket.field_a = -150;
                LoginMethod.field_a.field_J = 0;
                LoginMethod.field_a.resetLevelSession(86);
                return;
              }
              if (DiskArchiveRequest.field_K.length > LoginMethod.field_a.levelNumber) {
                LoginMethod.field_a.field_G = DiskArchiveRequest.field_K[LoginMethod.field_a.levelNumber];
                BufferedSocket.field_a = -150;
                LoginMethod.field_a.field_J = 0;
                LoginMethod.field_a.resetLevelSession(86);
                return;
              }
              ByteArrayPoolSupport.switchMusicTrack(param0 ^ 8371, false, TrackedSoundEffect.field_l);
              LoginMethod.field_a.returnToMenuWithRunResults((byte) 98);
              BufferedSocket.field_a = -150;
              LoginMethod.field_a.field_J = 0;
              LoginMethod.field_a.resetLevelSession(86);
              return;
            case 4:
              ByteArrayPoolSupport.switchMusicTrack(-1, true, ActorParticleTrail.field_l);
              break;
            default:
              if (7 != var1 &&
                var1 != 8) {
                break;
              }
              ByteArrayPoolSupport.switchMusicTrack(param0 + 8371, true, GameLoginPacketSupport.field_e);
              if (LoginMethod.field_a.levelNumber >= 3) {
                if (GuestSessionSupport.isGuestSession(param0 ^ -8372)) {
                  LoginMethod.field_a.returnToMenuWithRunResults((byte) 69);
                } else {
                  if (0 >= CheckboxPainter.field_g) {
                    LoginMethod.field_a.returnToMenuWithRunResults((byte) 69);
                  }
                }
              }
              if (!CheckboxWidget.field_J[LoginMethod.field_a.levelNumber][PowerUpPickup.field_t]) {
                PowerUpPickup.field_t = 0;
              }
              if (DiskArchiveRequest.field_K.length <= LoginMethod.field_a.levelNumber) {
                ByteArrayPoolSupport.switchMusicTrack(param0 ^ 8371, false, TrackedSoundEffect.field_l);
                LoginMethod.field_a.returnToMenuWithRunResults((byte) 98);
              } else {
                LoginMethod.field_a.field_G = DiskArchiveRequest.field_K[LoginMethod.field_a.levelNumber];
              }
              BufferedSocket.field_a = -150;
              LoginMethod.field_a.field_J = 0;
              LoginMethod.field_a.resetLevelSession(86);
              return;
            case 6:
              ByteArrayPoolSupport.switchMusicTrack(param0 + 8371, true, GameLoginPacketSupport.field_e);
              break;
            case 5:
              ByteArrayPoolSupport.switchMusicTrack(-1, true, ActorParticleTrail.field_l);
              break;
            case 2:
              ByteArrayPoolSupport.switchMusicTrack(-1, true, DelimiterTextSupport.field_c);
              break;
            case 1:
              ByteArrayPoolSupport.switchMusicTrack(-1, true, DelimiterTextSupport.field_c);
              break;
          }
          if (LoginMethod.field_a.levelNumber >= 3) {
            if (GuestSessionSupport.isGuestSession(param0 ^ -8372)) {
              LoginMethod.field_a.returnToMenuWithRunResults((byte) 69);
            } else {
              if (0 >= CheckboxPainter.field_g) {
                LoginMethod.field_a.returnToMenuWithRunResults((byte) 69);
              }
            }
          }
          if (!CheckboxWidget.field_J[LoginMethod.field_a.levelNumber][PowerUpPickup.field_t]) {
            PowerUpPickup.field_t = 0;
          }
          if (DiskArchiveRequest.field_K.length > LoginMethod.field_a.levelNumber) {
            LoginMethod.field_a.field_G = DiskArchiveRequest.field_K[LoginMethod.field_a.levelNumber];
          } else {
            ByteArrayPoolSupport.switchMusicTrack(param0 ^ 8371, false, TrackedSoundEffect.field_l);
            LoginMethod.field_a.returnToMenuWithRunResults((byte) 98);
          }
        }
        BufferedSocket.field_a = -150;
        LoginMethod.field_a.field_J = 0;
        LoginMethod.field_a.resetLevelSession(86);
    }

    SpriteGeometry() {
    }

    static {
        field_u = null;
        field_A = new LoginMethod("");
    }
}
