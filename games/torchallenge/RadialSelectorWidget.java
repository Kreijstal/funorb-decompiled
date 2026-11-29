/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RadialSelectorWidget extends InteractiveWidget {
    int field_S;
    int field_P;
    int field_V;
    static int field_X;
    static String field_T;
    static String field_R;
    static int field_Y;
    int field_O;
    int field_Q;
    int field_W;
    static int field_U;

    final static void playMusicTrack(MusicTrack param0, int param1, boolean param2, int param3) {
        Object var4 = null;
        MusicTrack var6 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        Throwable decompiledCaughtException = null;
        RuntimeException var4_ref = null;
        try {
          if (SectorCacheStore.field_d != null) {
            LoginAndClientSupport.transitionToMusicTrack(false, param3, param0, param2, 1048576);
          }
          if (SectorCacheStore.field_a != null) {
            var4 = PasswordValidator.field_o;
            synchronized (var4) {
              SectorCacheStore.field_a.setMidiChannelVolumeScale(param1 + 298, param3, -1);
              if (SpriteState.field_t == param0) {
                return;
              }
              SectorCacheStore.field_a.stopPlayback((byte) 31);
              PasswordValidator.field_o.flushAndMarkDrainCheck();
              SpriteState.field_t = param0;
              if (SpriteState.field_t != null) {
                SectorCacheStore.field_a.playTrack(-8126, SpriteState.field_t, param2);
              }
            }
          }
          if (param1 != -3560) {
            var6 = (MusicTrack) null;
            RadialSelectorWidget.playMusicTrack((MusicTrack) null, 88, true, 73);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_22_0 = var4_ref;
          stackIn_22_1 = new StringBuilder().append("uc.C(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_R = null;
        field_T = null;
        if (param0 != -15087) {
          field_R = (String) null;
        }
    }

    final static DisplayMode[] enumerateDisplayModes(int param0, PlatformTaskDispatcher param1) {
        int var5 = 0;
        DisplayMode[] stackIn_3_0 = null;
        DisplayMode[] stackIn_12_0 = null;
        DisplayMode[] stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int[] var3 = null;
        DisplayMode[] var4 = null;
        DisplayMode var6 = null;
        int var7 = 0;
        PlatformTask var8 = null;
        int[] var9 = null;
        int[] var10 = null;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          if (!param1.isFullscreenAvailable((byte) -81)) {
            stackIn_3_0 = new DisplayMode[]{};
            return stackIn_3_0;
          }
          var8 = param1.requestDisplayModes(5);
          while (var8.status == 0) {
            LoadingDialogAndSpriteEffects.sleepMillis(46, 10L);
          }
          if (param0 >= -75) {
            RadialSelectorWidget.clearDeclaredStaticReferences(-124);
          }
          if (2 == var8.status) {
            stackIn_12_0 = new DisplayMode[]{};
            return stackIn_12_0;
          }
          var10 = (int[]) (var8.result);
          var9 = var10;
          var3 = var9;
          var4 = new DisplayMode[var10.length >> 2];
          for (var5 = 0; var5 < var4.length; var5++) {
            var6 = new DisplayMode();
            var4[var5] = var6;
            var6.field_h = var3[var5 << 2];
            var6.field_d = var3[1 + (var5 << 2)];
            var6.field_i = var3[(var5 << 2) + 2];
            var6.field_c = var3[(var5 << 2) + 3];
          }
          stackIn_17_0 = var4;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_20_0 = var2;
          stackIn_20_1 = new StringBuilder().append("uc.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final boolean pointerPressed(int param0, int param1, int param2, int param3, int param4, int param5, UiComponent param6) {
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        double var10 = 0.0;
        int var12 = 0;
        var12 = TorChallenge.field_F ? 1 : 0;
        try {
          if (!super.pointerPressed(param0, param1, param2, param3, param4, param5, param6)) {
            return false;
          }
          var8_int = -param4 - (this.field_m + this.field_S - param1);
          var9 = -this.field_W - param3 + (-this.field_i + param0);
          if (var8_int * var8_int + var9 * var9 < this.field_V * this.field_V) {
            var10 = Math.atan2((double)var9, (double)var8_int) - ArchiveAndInterfaceSupport.field_a;
            if (0.0 > var10) {
              var10 = var10 - 3.141592653589793 / (double)this.field_Q;
            } else {
              if (var10 > 0.0) {
                var10 = var10 + 3.141592653589793 / (double)this.field_Q;
              }
            }
            this.field_P = (int)(var10 * (double)this.field_Q / 6.283185307179586);
            while (this.field_Q <= this.field_P) {
              this.field_P = this.field_P - this.field_Q;
            }
            while (this.field_P < 0) {
              this.field_P = this.field_P + this.field_Q;
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_18_0 = var8;
          stackIn_18_1 = new StringBuilder().append("uc.CA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final static void startPositionalSoundLoop(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, boolean param8, int param9) {
        PcmSample var12 = null;
        int var10 = ContactEntry.getDistanceAttenuatedVolume(param4, param1, param2, param5, 120, param3, param7, param6);
        if (!param8) {
          field_T = (String) null;
        }
        int var11 = ProxyAuthenticationRequiredException.computeTowerStereoPan(param6, !param8 ? true : false, param3, param2, param1);
        if (0 == var10 ||
          var11 < 0) {
          LoopingSoundAndInputSupport.stopPositionalSoundLoop(127);
          return;
        }
        if (!CheckboxWidget.field_Q) {
          CheckboxWidget.field_Q = true;
          var12 = TextHotspotBounds.field_i[param4][AccountRegistrationPanel.field_T[4]][0];
          var12.field_l = var12.field_k.length;
          NoticeTextAndSoundState.field_d = RawPcmStream.createForPlaybackRateWithScaledVolumeAndPan(var12, 100, var10, var11);
          NoticeTextAndSoundState.field_d.setLoopCount(-1);
          NoticeTextAndSoundState.field_d.setLoopBounds(0, var12.field_k.length);
          AsyncUrlDownload.registerSoundEffectStream(NoticeTextAndSoundState.field_d, 6222);
          IntrusiveDequeCursor.field_g = var10;
          QuickChatPhrase.field_s = param0;
          BenefitsAndTileCollisionState.field_n = param9;
        }
    }

    private RadialSelectorWidget() throws Throwable {
        throw new Error();
    }

    static {
        field_X = -1;
        field_T = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled.";
        field_R = "IO error - unable to communicate reliably with the data server. Please check any firewall/antivirus/filtering software.";
    }
}
