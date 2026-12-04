/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedLruCache {
    private int field_a;
    static String field_f;
    static String[] field_b;
    private SecondaryNodeDeque field_c;
    private int field_e;
    private IterableNodeHashTable field_h;
    static String field_g;
    static int field_d;

    final Object getCachedValue(int param0, long param1) {
        StrongCacheEntry var6 = null;
        WeightedCacheEntry var7 = (WeightedCacheEntry) (this.field_h.get(1, param1));
        StrongCacheEntry var6Lifetime1;
        if (var7 == null) {
          return null;
        }
        if (param0 > -2) {
          return (Object) null;
        }
        Object var5 = var7.getValue(22698);
        if (var5 == null) {
          var7.unlink(false);
          var7.unlinkSecondary((byte) -2);
          this.field_e = this.field_e + var7.field_A;
          return null;
        }
        if (var7.requiresPromotionOnAccess((byte) 21)) {
          var6 = new StrongCacheEntry(var5, var7.field_A);
          this.field_h.put(var7.key, (byte) -128, var6);
          this.field_c.addLast(var6, false);
          ((WeightedCacheEntry) ((Object) var6)).field_o = 0L;
          var7.unlink(false);
          var7.unlinkSecondary((byte) -2);
          return var5;
        }
        this.field_c.addLast(var7, false);
        var7.field_o = 0L;
        if (DungeonAssault.field_K == 0) {
          return var5;
        }
        var6Lifetime1 = new StrongCacheEntry(var5, var7.field_A);
        this.field_h.put(var7.key, (byte) -128, var6Lifetime1);
        this.field_c.addLast(var6Lifetime1, false);
        ((WeightedCacheEntry) ((Object) var6Lifetime1)).field_o = 0L;
        var7.unlink(false);
        var7.unlinkSecondary((byte) -2);
        return var5;
    }

    final static String readIncomingString(int param0) {
        if (param0 > -4) {
          field_d = 71;
          return IntHashTable.field_c.readString(-104);
        }
        return IntHashTable.field_c.readString(-104);
    }

    final static int getClientTicksPerSecond(int param0) {
        if (param0 == 1) {
          return (int)(1000000000L / MeshRenderTables.field_e);
        }
        String var2 = (String) null;
        WeightedLruCache.replaceLiteralText((String) null, (String) null, (String) null, false);
        return (int)(1000000000L / MeshRenderTables.field_e);
    }

    static long bitwiseAnd(long param0, long param1) {
        return param0 & param1;
    }

    final static void configureMembershipChoiceFrames(int param0, int param1, int param2, int param3, int param4, RgbSprite param5, int param6, int param7, int param8, BitmapFont param9, int param10) {
        ColoredTextLineSupport.field_a = param6;
        PlainTextTooltip.field_d = param10;
        PackedBitSet.field_b = param0;
        IntrusiveDeque.field_f = param8;
        HighscoreSubmissionQueue.field_b = param3;
        if (param4 != 5) {
          return;
        }
        try {
          ArchiveSourceManager.field_b = param1;
          MenuScreen.field_z = param5;
          IsometricDungeonViewport.field_m = param7;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "eg.K(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ',' + param6 + ',' + param7 + ',' + param8 + ',' + (param9 != null ? "{...}" : "null") + ',' + param10 + ')');
        }
    }

    private final void removeCachedValue(long param0, byte param1) {
        WeightedCacheEntry var4 = null;
        WeightedCacheEntry var4Lifetime1;
        if (param1 == -110) {
          var4 = (WeightedCacheEntry) (this.field_h.get(1, param0));
          this.removeCacheEntry(var4, (byte) 85);
          return;
        }
        this.field_h = (IterableNodeHashTable) null;
        var4Lifetime1 = (WeightedCacheEntry) (this.field_h.get(1, param0));
        this.removeCacheEntry(var4Lifetime1, (byte) 85);
    }

    private final void removeCacheEntry(WeightedCacheEntry param0, byte param1) {
        try {
          if (param0 != null) {
            param0.unlink(false);
            param0.unlinkSecondary((byte) -2);
            this.field_e = this.field_e + param0.field_A;
          }
          int var3_int = -12 / ((param1 - 44) / 38);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "eg.L(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private WeightedLruCache() throws Throwable {
        throw new Error();
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != -23658) {
          return;
        }
        field_g = null;
        field_f = null;
    }

    final static String replaceLiteralText(String param0, String param1, String param2, boolean param3) {
        int var4 = 0;
        int var5 = 0;
        String stackIn_6_0 = null;
        var5 = DungeonAssault.field_K;
        var4 = param0.indexOf(param1);
        if (!param3) {
          WeightedLruCache.recordMaximumHeapMegabytes(-74);
        }
        while (true) {
          if (var4 == -1) {
            return param0;
          }
          param0 = param0.substring(0, var4) + param2 + param0.substring(var4 + param1.length());
          stackIn_6_0 = (String) (param0);
          if (var5 != 0) {
            return stackIn_6_0;
          }
          var4 = ((String) (Object) stackIn_6_0).indexOf(param1, param2.length() + var4);
        }
    }

    final static void recordMaximumHeapMegabytes(int param0) {
        try {
          Throwable decompiledCaughtException = null;
          java.lang.reflect.Method var1 = null;
          Exception var1_ref = null;
          Runtime var2 = null;
          Throwable var2_ref = null;
          Long var3 = null;
          Object[] var4 = null;
          try {
            var1 = Runtime.class.getMethod("maxMemory", new Class[]{});
            if (var1 != null) {
              try {
                var2 = Runtime.getRuntime();
                var4 = (Object[]) null;
                var3 = (Long) (var1.invoke((Object) (var2), (Object[]) null));
                ResizableModalDialog.field_bb = 1 + (int)(var3.longValue() / 1048576L);
              } catch (java.lang.Throwable decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var2_ref = decompiledCaughtException;
              }
            }
            if (param0 <= 74) {
              WeightedLruCache.clearStaticReferences(92);
              return;
            }
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var1_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void openQuitPage(byte param0, java.applet.Applet param1) {
        try {
          java.net.URL var2 = null;
          int var2_int = 0;
          RuntimeException stackIn_7_0 = null;
          StringBuilder stackIn_7_1 = null;
          String stackIn_8_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          try {
            try {
              var2 = new java.net.URL(param1.getCodeBase(), "quit.ws");
              param1.getAppletContext().showDocument(RadialSelectorWidget.applyAppletContextToNavigationUrl((byte) 93, var2, param1), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            var2_int = -20 % ((18 - param0) / 45);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_7_0 = var2_ref2;
            stackIn_7_1 = new StringBuilder().append("eg.D(").append(param0).append(',');
            if (param1 == null) {
              stackIn_8_2 = "null";
            } else {
              stackIn_8_2 = "{...}";
            }
            throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static boolean sortsAfterSocialContact(SocialContactNode param0, int param1, SocialContactNode param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = DungeonAssault.field_K;
        try {
          if (param1 != 200) {
            WeightedLruCache.recordMaximumHeapMegabytes(47);
          }
          var3_int = -param2.field_Ib + param0.field_Ib;
          if (param0.field_Nb == DungeonProfileState.field_b) {
            var3_int -= 200;
            if ((var4 != 0) &&
              (param0.field_Nb == null)) {
              var3_int += 200;
            }
          } else {
            if (param0.field_Nb == null) {
              var3_int += 200;
            }
          }
          if (param2.field_Nb != DungeonProfileState.field_b) {
            if (param2.field_Nb == null) {
              var3_int -= 200;
              if (var4 != 0) {
                var3_int += 200;
              }
            }
          } else {
            var3_int += 200;
          }
          return !(var3_int <= 0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_20_0 = var3;
          stackIn_20_1 = new StringBuilder().append("eg.J(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    final void putCachedValue(boolean param0, Object param1, long param2) {
        try {
          this.putWeightedCachedValue(param1, 1, (byte) -123, param2);
          if (!param0) {
            String var6 = (String) null;
            WeightedLruCache.replaceLiteralText((String) null, (String) null, (String) null, false);
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "eg.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void processWidgetPointerInput(IntrusiveDeque param0, boolean param1) {
        RuntimeException stackIn_35_0 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        RuntimeException decompiledCaughtException = null;
        DungeonWidget var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        IntrusiveDeque var5 = null;
        DungeonWidget var6 = null;
        var4 = DungeonAssault.field_K;
        try {
          if (!param1) {
            var5 = (IntrusiveDeque) null;
            WeightedLruCache.processWidgetPointerInput((IntrusiveDeque) null, true);
          }
          var6 = ClientOverlayActionSupport.findTopLevelWidgetAt(RaiderSelectionWidget.field_S, SpriteAnimation.field_h, param0, 0);
          var2 = var6;
          if (ProgressDialog.field_ob != var6) {
            if (null != ProgressDialog.field_ob) {
              ProgressDialog.field_ob.field_p = RaidActionResult.field_a;
            }
            ProgressDialog.field_ob = var6;
            if (ProgressDialog.field_ob != null) {
              ProgressDialog.field_ob.field_m = RaidActionResult.field_a;
            }
          }
          boolean decompiledFrameRemainder0 = true;
          boolean decompiledSharedTail0 = (ClientTooltipState.field_d == 1);
          if (!decompiledSharedTail0) {
            if (ChatMessage.field_g == 1) {
              SocketConnector.field_h = SocketConnector.field_h + 1;
              if (DungeonWidgetContainer.field_M == null) {
                var3 = (TutorialScrollResources.field_a - SpriteAnimation.field_h) * (TutorialScrollResources.field_a - SpriteAnimation.field_h) + (-RaiderSelectionWidget.field_S + ClientShutdownSupport.field_c) * (-RaiderSelectionWidget.field_S + ClientShutdownSupport.field_c);
                if (var3 > 5 &&
                  5 < SocketConnector.field_h) {
                  DungeonWidgetContainer.field_M = AppletSessionContext.field_c;
                }
              }
              decompiledFrameRemainder0 = (null != DungeonWidgetContainer.field_M);
              if (decompiledFrameRemainder0) {
                DungeonWidgetContainer.field_M.handleWidgetDrag(-DungeonWidgetContainer.field_M.field_t + RaiderSelectionWidget.field_S, 128, -DungeonWidgetContainer.field_M.field_i + SpriteAnimation.field_h);
                decompiledFrameRemainder0 = (var4 != 0);
              }
            }
            if (decompiledFrameRemainder0) {
              if (DungeonWidgetContainer.field_M != null &&
                SocketConnector.field_h >= 5) {
                DefaultTextWidgetRenderer.field_s = null;
              } else {
                DefaultTextWidgetRenderer.field_s = AppletSessionContext.field_c;
                if (null != DefaultTextWidgetRenderer.field_s) {
                  DefaultTextWidgetRenderer.field_s.handleWidgetClick(-DefaultTextWidgetRenderer.field_s.field_i + SpriteAnimation.field_h, (byte) -98, -DefaultTextWidgetRenderer.field_s.field_t + RaiderSelectionWidget.field_S);
                  if (var4 != 0) {
                    DefaultTextWidgetRenderer.field_s = null;
                  }
                }
              }
              DungeonWidgetContainer.field_M = null;
              AppletSessionContext.field_c = null;
              decompiledSharedTail0 = (var4 != 0);
            }
          }
          if ((decompiledFrameRemainder0) &&
            (decompiledSharedTail0)) {
            SocketConnector.field_h = 0;
            ClientShutdownSupport.field_c = SoundCache.field_c;
            TutorialScrollResources.field_a = AchievementIconEntry.field_k;
            AppletSessionContext.field_c = ClientOverlayActionSupport.findTopLevelWidgetAt(SoundCache.field_c, AchievementIconEntry.field_k, param0, 0);
          }
          if (CombatState.field_r != 0 &&
            null != ProgressDialog.field_ob) {
            ProgressDialog.field_ob.handleWidgetMouseWheel(1, CombatState.field_r);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_35_0 = var2_ref;
          stackIn_35_1 = new StringBuilder().append("eg.I(");
          if (param0 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_35_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void putWeightedCachedValue(Object param0, int param1, byte param2, long param3) {
        RuntimeException runtimeException = null;
        StrongCacheEntry var6 = null;
        int var7 = 0;
        String var8 = null;
        WeightedCacheEntry var9 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = DungeonAssault.field_K;
        try {
          if (this.field_a < param1) {
            throw new IllegalStateException();
          }
          this.removeCachedValue(param3, (byte) -110);
          this.field_e = this.field_e - param1;
          if (param2 >= -28) {
            var8 = (String) null;
            WeightedLruCache.replaceLiteralText((String) null, (String) null, (String) null, true);
          }
          while (0 > this.field_e) {
            var9 = (WeightedCacheEntry) (this.field_c.removeFirst(true));
            this.removeCacheEntry(var9, (byte) 120);
            if (var7 == 0) {
              continue;
            }
            break;
          }
          var6 = new StrongCacheEntry(param0, param1);
          this.field_h.put(param3, (byte) -128, var6);
          this.field_c.addLast(var6, false);
          ((WeightedCacheEntry) ((Object) var6)).field_o = 0L;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_11_0 = runtimeException;
          stackIn_11_1 = new StringBuilder().append("eg.E(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_b = new String[]{"Monster", "<%highlight>You have encountered a Monster in this room!</col> The statistics of a room are displayed in the bottom-right, opposite your raider's. These statistics are slightly different from those of a raider: <%attack>, <%defence>, <%snare> and <%detect>. A <%monster>, such as <%lastroom>, will usually have high <%attack> and <%defence>."};
        field_g = "<%col_detect>Detect +2 to all monsters.</col>";
        field_f = "Detect";
    }
}
