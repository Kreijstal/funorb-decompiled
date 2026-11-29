/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedLruCache {
    static byte[][] field_c;
    private IterableNodeHashTable field_d;
    static boolean field_i;
    static volatile boolean field_f;
    static int[][] field_h;
    private int field_e;
    private SecondaryNodeDeque field_k;
    private int field_j;
    static long field_a;
    static Sprite field_b;
    static Sprite field_g;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 < -90) {
          field_g = null;
          field_h = (int[][]) null;
          field_c = (byte[][]) null;
          return;
        }
        field_h = (int[][]) null;
        field_g = null;
        field_h = (int[][]) null;
        field_c = (byte[][]) null;
    }

    private final void putWeightedValue(int param0, Object param1, int param2, long param3) {
        WeightedCacheEntry var6 = null;
        StrongCacheEntry var6_ref = null;
        int var7 = TorChallenge.field_F ? 1 : 0;
        try {
          if (this.field_e < param2) {
            throw new IllegalStateException();
          }
          this.removeValueByKey(50, param3);
          this.field_j = this.field_j - param2;
          while (this.field_j < 0) {
            var6 = (WeightedCacheEntry) (this.field_k.removeFirst(0));
            this.unlinkCacheEntryAndRestoreCapacity(var6, -27615);
          }
          var6_ref = new StrongCacheEntry(param1, param2);
          this.field_d.put((byte) 31, var6_ref, param3);
          this.field_k.addLast(var6_ref, 2);
          ((WeightedCacheEntry) ((Object) var6_ref)).field_l = (long)param0;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "je.J(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static String reverseString(String param0, int param1) {
        int var4 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        char[] var3 = null;
        int var5 = 0;
        String stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = param0.length();
          var3 = new char[var2_int];
          for (var4 = param1; var2_int > var4; var4++) {
            var3[var2_int + (-1 - var4)] = param0.charAt(var4);
          }
          stackIn_5_0 = new String(var3);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("je.F(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void removeValueByKey(int param0, long param1) {
        WeightedCacheEntry var4 = null;
        WeightedCacheEntry var4Lifetime1;
        if (param0 == 50) {
          var4 = (WeightedCacheEntry) (this.field_d.get(104, param1));
          this.unlinkCacheEntryAndRestoreCapacity(var4, -27615);
          return;
        }
        this.putValue((Object) null, (byte) -11, -42L);
        var4Lifetime1 = (WeightedCacheEntry) (this.field_d.get(104, param1));
        this.unlinkCacheEntryAndRestoreCapacity(var4Lifetime1, -27615);
    }

    final static void removeChildAudioStream(byte param0, RawPcmStream param1) {
        try {
          GameKeyHandler.field_a.removeChildStream(param1);
          if (param0 != 15) {
            field_h = (int[][]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "je.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static int handleArchiveConnectionFailure(int param0, boolean param1) {
        int var2;
        int var3;
        var3 = TorChallenge.field_F ? 1 : 0;
        FullscreenStatusDialog.field_jb = 0;
        ContentTransitionDialog.field_cb = null;
        MarkerSliderWidget.field_V = null;
        var2 = BufferedSocket.field_d;
        BufferedSocket.field_d = MusicPatchPcmStream.field_m;
        if (param0 == 51) {
          ArchiveAndInterfaceSupport.field_d.field_b = 2;
          ArchiveAndInterfaceSupport.field_d.field_h = ArchiveAndInterfaceSupport.field_d.field_h + 1;
          MusicPatchPcmStream.field_m = var2;
          if (!param1) {
            return 25;
          }
          if (ArchiveAndInterfaceSupport.field_d.field_h >= 2 &&
            param0 == 51) {
            return 2;
          }
          if (ArchiveAndInterfaceSupport.field_d.field_h >= 2 &&
            50 == param0) {
            return 5;
          }
        } else {
          if (param0 != 50) {
            ArchiveAndInterfaceSupport.field_d.field_b = 1;
            ArchiveAndInterfaceSupport.field_d.field_h = ArchiveAndInterfaceSupport.field_d.field_h + 1;
            MusicPatchPcmStream.field_m = var2;
            if (!param1) {
              return 25;
            }
            if (ArchiveAndInterfaceSupport.field_d.field_h >= 2 &&
              param0 == 51) {
              return 2;
            }
            if (ArchiveAndInterfaceSupport.field_d.field_h >= 2 &&
              50 == param0) {
              return 5;
            }
            if (4 <= ArchiveAndInterfaceSupport.field_d.field_h) {
              return 1;
            }
            return -1;
          }
          ArchiveAndInterfaceSupport.field_d.field_b = 5;
          ArchiveAndInterfaceSupport.field_d.field_h = ArchiveAndInterfaceSupport.field_d.field_h + 1;
          MusicPatchPcmStream.field_m = var2;
          if (!param1) {
            return 25;
          }
          if (ArchiveAndInterfaceSupport.field_d.field_h >= 2) {
            if (param0 == 51) {
              return 2;
            }
            if (ArchiveAndInterfaceSupport.field_d.field_h >= 2 &&
              50 == param0) {
              return 5;
            }
            if (4 <= ArchiveAndInterfaceSupport.field_d.field_h) {
              return 1;
            }
            return -1;
          }
          if (ArchiveAndInterfaceSupport.field_d.field_h < 2) {
            if (4 <= ArchiveAndInterfaceSupport.field_d.field_h) {
              return 1;
            }
            return -1;
          }
          if (50 == param0) {
            return 5;
          }
        }
        if (4 > ArchiveAndInterfaceSupport.field_d.field_h) {
          return -1;
        }
        return 1;
    }

    private WeightedLruCache() throws Throwable {
        throw new Error();
    }

    final static void updateTooltipState(byte param0, String param1) {
        int stackIn_19_0 = 0;
        RuntimeException stackIn_44_0 = null;
        StringBuilder stackIn_44_1 = null;
        String stackIn_45_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          if (DequeWidgetContainer.field_G == -1 &&
            LoopingSoundAndInputSupport.field_b == -1) {
            DequeWidgetContainer.field_G = ConfirmedEmailAvailabilityValidator.field_u;
            LoopingSoundAndInputSupport.field_b = MarkedSliderRenderer.field_d;
          }
          LevelResultSubmission.field_p = LevelResultSubmission.field_p + 1;
          if (param0 != -109) {
            field_a = 50L;
          }
          boolean decompiledFrameRemainder0 = true;
          if (param1 == null) {
            decompiledFrameRemainder0 = (RasterStateAndInterfaceResources.field_g == null);
          } else {
            decompiledFrameRemainder0 = !(param1.equals(RasterStateAndInterfaceResources.field_g));
          }
          if (decompiledFrameRemainder0) {
            if (!DialogMessagePane.field_R) {
              if (LevelResultSubmission.field_p >= GameConnectionState.field_a) {
                stackIn_19_0 = (AccountServiceResult.field_e + GameConnectionState.field_a > LevelResultSubmission.field_p) ? 1 : 0;
              } else {
                stackIn_19_0 = 0;
              }
            } else {
              stackIn_19_0 = 0;
            }
            var2_int = stackIn_19_0;
            if (param1 == null) {
              LevelResultSubmission.field_p = 0;
            } else {
              if (DialogMessagePane.field_R) {
                LevelResultSubmission.field_p = GameConnectionState.field_a;
              } else {
                if (var2_int != 0) {
                  LevelResultSubmission.field_p = GameConnectionState.field_a;
                } else {
                  LevelResultSubmission.field_p = 0;
                }
              }
            }
            if (param1 != null) {
              DialogMessagePane.field_R = false;
            } else {
              if (var2_int != 0) {
                DialogMessagePane.field_R = true;
              }
            }
            AchievementPopupEntry.field_n = LoopingSoundAndInputSupport.field_b;
            TowerEntityRenderState.field_h = DequeWidgetContainer.field_G;
          }
          if (!DialogMessagePane.field_R &&
            GameConnectionState.field_a > LevelResultSubmission.field_p &&
            StripedProgressWidget.field_P) {
            TowerEntityRenderState.field_h = DequeWidgetContainer.field_G;
            AchievementPopupEntry.field_n = LoopingSoundAndInputSupport.field_b;
            LevelResultSubmission.field_p = 0;
          }
          RasterStateAndInterfaceResources.field_g = param1;
          DequeWidgetContainer.field_G = -1;
          LoopingSoundAndInputSupport.field_b = -1;
          if (DialogMessagePane.field_R) {
            if (LevelResultSubmission.field_p != AppletAndFullscreenState.field_e) {
              return;
            }
            LevelResultSubmission.field_p = 0;
            DialogMessagePane.field_R = false;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_44_0 = var2;
          stackIn_44_1 = new StringBuilder().append("je.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_45_2 = "null";
          } else {
            stackIn_45_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_44_0), ((StringBuilder) (Object) stackIn_44_1).append(stackIn_45_2).append(')').toString());
        }
    }

    private final void unlinkCacheEntryAndRestoreCapacity(WeightedCacheEntry param0, int param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != null) {
            param0.unlink(true);
            param0.unlinkSecondary(12695);
            this.field_j = this.field_j + param0.field_r;
          }
          if (param1 == -27615) {
            return;
          }
          this.field_j = 30;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("je.B(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final void putValue(Object param0, byte param1, long param2) {
        try {
          int var5_int = -44 % ((param1 - 24) / 43);
          this.putWeightedValue(0, param0, 1, param2);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "je.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final Object getValueAndRefreshRecency(long param0, int param1) {
        Object var8 = null;
        StrongCacheEntry var6 = null;
        WeightedCacheEntry var7 = (WeightedCacheEntry) (this.field_d.get(103, param0));
        StrongCacheEntry var6Lifetime1;
        if (var7 == null) {
          return null;
        }
        if (param1 != 0) {
          this.removeValueByKey(28, -88L);
          var8 = var7.getCachedValue((byte) 70);
          if (var8 != null) {
            if (!var7.usesSoftReference(1024)) {
              this.field_k.addLast(var7, 2);
              var7.field_l = 0L;
            } else {
              var6 = new StrongCacheEntry(var8, var7.field_r);
              this.field_d.put((byte) 112, var6, var7.key);
              this.field_k.addLast(var6, 2);
              ((WeightedCacheEntry) ((Object) var6)).field_l = 0L;
              var7.unlink(true);
              var7.unlinkSecondary(12695);
            }
            return var8;
          }
          var7.unlink(true);
          var7.unlinkSecondary(param1 ^ 12695);
          this.field_j = this.field_j + var7.field_r;
          return null;
        }
        Object var9 = var7.getCachedValue((byte) 70);
        if (var9 != null) {
          if (!var7.usesSoftReference(1024)) {
            this.field_k.addLast(var7, 2);
            var7.field_l = 0L;
          } else {
            var6Lifetime1 = new StrongCacheEntry(var9, var7.field_r);
            this.field_d.put((byte) 112, var6Lifetime1, var7.key);
            this.field_k.addLast(var6Lifetime1, 2);
            ((WeightedCacheEntry) ((Object) var6Lifetime1)).field_l = 0L;
            var7.unlink(true);
            var7.unlinkSecondary(12695);
          }
          return var9;
        }
        var7.unlink(true);
        var7.unlinkSecondary(param1 ^ 12695);
        this.field_j = this.field_j + var7.field_r;
        return null;
    }

    static {
        field_i = false;
        field_f = true;
        field_h = new int[][]{new int[]{110, 77}, new int[]{191, 61}, new int[]{194, 69}};
    }
}
