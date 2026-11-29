/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ModalDialogHost extends SingleChildWidgetContainer {
    static int field_G;
    static String field_E;
    static Sprite field_F;
    private IntrusiveDeque field_D;

    final void showDialog(byte param0, UiWidget param1) {
        ModalDialog var3 = null;
        try {
          if (!(param1 instanceof ModalDialog)) {
            throw new IllegalArgumentException();
          }
          if (param0 >= -32) {
            field_F = (Sprite) null;
          }
          var3 = (ModalDialog) (param1);
          this.field_D.addLast(var3, (byte) 13);
          var3.field_z = true;
          var3.takeFocus((UiWidget) (this), false);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "kj.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public ModalDialogHost() {
        super(0, 0, NoticeLayoutAndBrowserLinks.field_b, DiskCacheWorker.field_l, (WidgetRenderer) null, (WidgetEventListener) null);
        this.field_D = new IntrusiveDeque();
    }

    final static void advanceTutorialHintAnimation(boolean param0, int param1) {
        SingleChildWidgetContainer.field_u = SingleChildWidgetContainer.field_u + DiskCacheWorker.field_h;
        if (!(~SingleChildWidgetContainer.field_u <= param1)) {
          DequeCursor.field_b = -1;
        }
        if (SingleChildWidgetContainer.field_u > 30 &&
          0 <= DequeCursor.field_b &&
          param0) {
          DiskCacheWorker.field_h = DiskCacheWorker.field_h * -1;
          SingleChildWidgetContainer.field_u = 30;
        }
    }

    final static Sprite loadFirstRgbSpriteById(int param0, ResourceArchive param1, int param2, int param3) {
        RuntimeException var4 = null;
        ResourceArchive var5 = null;
        Sprite stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 17196) {
            var5 = (ResourceArchive) null;
            ModalDialogHost.loadFirstRgbSpriteById(4, (ResourceArchive) null, 48, 57);
          }
          if (!VineParticle.decodeSpriteSheetFromArchive(param3, param0, param1, -3)) {
            return null;
          }
          stackIn_6_0 = AlternateAccountIdCredentials.buildFirstDecodedRgbSprite(param2 - 17093);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("kj.DA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void closeAllDialogs(int param0) {
        int var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        DequeCursor var2 = new DequeCursor(this.field_D);
        ModalDialog var3 = (ModalDialog) (var2.beginBackward((byte) -37));
        while (var3 != null) {
          var3.field_z = false;
          var3 = (ModalDialog) (var2.nextBackward(true));
        }
        if (param0 <= 43) {
          return;
        }
        this.field_v = null;
    }

    final UiWidget getFocusedChild(int param0) {
        DequeCursor var2;
        ModalDialog var3;
        int var4;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (param0 != -1) {
          return (UiWidget) null;
        }
        var2 = new DequeCursor(this.field_D);
        var3 = (ModalDialog) (var2.beginBackward((byte) -37));
        while (var3 != null) {
          if (var3.field_z) {
            return var3.getFocusedChild(true);
          }
          var3 = (ModalDialog) (var2.nextBackward(true));
        }
        return null;
    }

    final static boolean isFirstReflectionCheckReady(int param0) {
        int var2 = 0;
        ReflectionCheckRequest var1 = null;
        RuntimeException var1_ref = null;
        int var3 = 0;
        ReflectionCheckRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var4 = (ReflectionCheckRequest) (WidgetContainer.field_v.beginBackward((byte) -117));
          var1 = var4;
          if (var1 == null) {
            return false;
          }
          for (var2 = param0; var2 < var1.field_e; var2++) {
            if (null != var4.field_k[var2] &&
              var4.field_k[var2].status == 0) {
              return false;
            }
            if (var4.field_s[var2] != null &&
              0 == var4.field_s[var2].status) {
              return false;
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1_ref), "kj.B(" + param0 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        int var1 = 86 / ((63 - param0) / 57);
        field_E = null;
        field_F = null;
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        int var7 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (param0 != 30) {
          UiWidget var8 = (UiWidget) null;
          this.showDialog((byte) -88, (UiWidget) null);
        }
        if (this.field_h != null) {
          this.field_h.paintWidget(true, (UiWidget) (this), param2, param3, 55);
        }
        DequeCursor var5 = new DequeCursor(this.field_D);
        UiWidget var6 = (UiWidget) (var5.beginForward((byte) -103));
        while (var6 != null) {
          var6.drawWidget(30, param1, this.field_e + param2, param3 + this.field_r);
          var6 = (UiWidget) (var5.nextForward(param0 - 3733));
        }
    }

    final void snapAndPruneDialogs(boolean param0) {
        int var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (!param0) {
          field_F = (Sprite) null;
        }
        DequeCursor var2 = new DequeCursor(this.field_D);
        ModalDialog var3 = (ModalDialog) (var2.beginBackward((byte) -37));
        while (var3 != null) {
          if (var3.snapDialogAnimation(false)) {
            var3.unlink(-19822);
          }
          var3 = (ModalDialog) (var2.nextBackward(true));
        }
    }

    final void advanceDialogs(int param0) {
        int var5 = MonkeyPuzzle2.field_F ? 1 : 0;
        int var4 = -104 / ((75 - param0) / 44);
        DequeCursor var2 = new DequeCursor(this.field_D);
        ModalDialog var3 = (ModalDialog) (var2.beginBackward((byte) -37));
        while (var3 != null) {
          if (var3.advanceDialogAnimation(-23913)) {
            var3.unlink(-19822);
          }
          var3 = (ModalDialog) (var2.nextBackward(true));
        }
        this.field_v = (UiWidget) ((Object) this.getTopOpenDialog(-73));
    }

    final static void configureClientNetwork(int param0, int param1, boolean param2, int param3, int param4, int param5, String param6, long param7, boolean param8, int param9, int param10, byte param11, int param12, PlatformTaskDispatcher param13) {
        try {
          RuntimeException stackIn_15_0 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          StringBuilder stackIn_18_1 = null;
          String stackIn_19_2 = null;
          Throwable decompiledCaughtException = null;
          IOException var15 = null;
          RuntimeException var15_ref = null;
          try {
            MonkeyPuzzle2.field_D = new GamePacketBuffer(param9);
            SectorCacheStore.field_c = new GamePacketBuffer(param3);
            IntrusiveDeque.field_g = param13;
            NoticeAndStartupArtwork.field_a = param10;
            AchievementQueueAndSpriteState.field_c = param2;
            ShortValueWriteRequest.field_e = param8;
            AlternateAccountIdCredentials.field_l = param7;
            LoginCredentials.field_c = param4;
            BytePayloadRequest.field_h = param5;
            SpriteFontAndIntroLayoutSupport.field_a = param0;
            HighscoreSubmissionAndStartupSupport.field_d = param6;
            if (param11 > -105) {
              ModalDialogHost.advanceTutorialHintAnimation(true, -74);
            }
            IntrusiveNodeHashTable.field_g = param12;
            BufferedSocket.field_m = param1;
            if (null != IntrusiveDeque.field_g.field_x) {
              try {
                MonkeyPuzzleGame.field_D = new BufferedRandomAccessFile(IntrusiveDeque.field_g.field_x, 64, 0);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var15 = (IOException) (Object) decompiledCaughtException;
                throw new RuntimeException(var15.toString());
              }
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var15_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_15_0 = var15_ref;
            stackIn_15_1 = new StringBuilder().append("kj.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
            if (param6 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',').append(param12).append(',');
            if (param13 == null) {
              stackIn_19_2 = "null";
            } else {
              stackIn_19_2 = "{...}";
            }
            throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final ModalDialog getTopOpenDialog(int param0) {
        int var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        DequeCursor var2 = new DequeCursor(this.field_D);
        ModalDialog var3 = (ModalDialog) (var2.beginBackward((byte) -37));
        while (var3 != null) {
          if (var3.field_z) {
            return var3;
          }
          var3 = (ModalDialog) (var2.nextBackward(true));
        }
        if (param0 <= -32) {
          return null;
        }
        this.snapAndPruneDialogs(false);
        return null;
    }

    static {
        field_E = "Connection timed out. Please try using a different server.";
    }
}
