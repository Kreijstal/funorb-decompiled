/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DualLinkNodeDeque {
    private DualLinkNode field_d;
    static boolean[] field_c;
    static boolean field_b;
    private DualLinkNode field_e;
    static String field_f;
    static long[] field_a;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_f = null;
        if (param0 != 54) {
          field_c = (boolean[]) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    final void clear(int param0) {
        DualLinkNode var2;
        int var3;
        String var4;
        var3 = MonkeyPuzzle2.field_F ? 1 : 0;
        while (true) {
          var2 = this.field_d.field_g;
          if (this.field_d != var2) {
            var2.unlinkSecondary(7847);
            continue;
          }
          break;
        }
        this.field_e = null;
        if (param0 == 32) {
          return;
        }
        var4 = (String) null;
        DualLinkNodeDeque.getCookieValue((java.applet.Applet) null, 95, (String) null);
        return;
    }

    final DualLinkNode beginForward(boolean param0) {
        DualLinkNode var2 = this.field_d.field_g;
        if (this.field_d == var2) {
          this.field_e = null;
          return null;
        }
        if (param0) {
          this.field_e = var2.field_g;
          return var2;
        }
        return (DualLinkNode) null;
    }

    final DualLinkNode nextForward(byte param0) {
        DualLinkNode var2 = null;
        DualLinkNode var2Lifetime1;
        if (param0 != -75) {
          this.clear(82);
          var2 = this.field_e;
          if (this.field_d == var2) {
            this.field_e = null;
            return null;
          }
          this.field_e = var2.field_g;
          return var2;
        }
        var2Lifetime1 = this.field_e;
        if (this.field_d == var2Lifetime1) {
          this.field_e = null;
          return null;
        }
        this.field_e = var2Lifetime1.field_g;
        return var2Lifetime1;
    }

    final void addLast(DualLinkNode param0, byte param1) {
        try {
          if (param0.field_e != null) {
            param0.unlinkSecondary(7847);
          }
          param0.field_g = this.field_d;
          param0.field_e = this.field_d.field_e;
          param0.field_e.field_g = param0;
          int var3_int = 73 % ((param1 - 44) / 45);
          param0.field_g.field_e = param0;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "dl.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final int size(int param0) {
        DualLinkNode var3 = null;
        int var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        int var2 = 0;
        DualLinkNode var3Lifetime1;
        if (param0 < -68) {
          var3 = this.field_d.field_g;
          while (var3 != this.field_d) {
            var3 = var3.field_g;
            var2++;
          }
          return var2;
        }
        String var5 = (String) null;
        DualLinkNodeDeque.getCookieValue((java.applet.Applet) null, -12, (String) null);
        var3Lifetime1 = this.field_d.field_g;
        while (var3Lifetime1 != this.field_d) {
          var3Lifetime1 = var3Lifetime1.field_g;
          var2++;
        }
        return var2;
    }

    final static String getCookieValue(java.applet.Applet param0, int param1, String param2) {
        try {
          String var3 = null;
          String[] var4 = null;
          int var5 = 0;
          int var6 = 0;
          int var7 = 0;
          String stackIn_8_0 = null;
          Object stackIn_13_0 = null;
          RuntimeException stackIn_16_0 = null;
          StringBuilder stackIn_16_1 = null;
          String stackIn_17_2 = null;
          StringBuilder stackIn_19_1 = null;
          String stackIn_20_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var3_ref = null;
          RuntimeException var3_ref2 = null;
          var7 = MonkeyPuzzle2.field_F ? 1 : 0;
          try {
            try {
              var3 = (String) (JavaScriptBridge.callWithoutArguments(param1 ^ -20969, "getcookies", param0));
              var4 = SceneDistortionAndSpriteSupport.splitOnCharacter(127, ';', var3);
              var5 = 0;
              if (param1 != 14278) {
                field_c = (boolean[]) null;
              }
              while (var4.length > var5) {
                var6 = var4[var5].indexOf('=');
                if (var6 >= 0 &&
                  var4[var5].substring(0, var6).trim().equals(param2)) {
                  stackIn_8_0 = var4[var5].substring(var6 + 1).trim();
                  return stackIn_8_0;
                }
                var5++;
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3_ref = decompiledCaughtException;
            }
            stackIn_13_0 = null;
            return (String) (stackIn_13_0);
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var3_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_16_0 = var3_ref2;
            stackIn_16_1 = new StringBuilder().append("dl.G(");
            if (param0 == null) {
              stackIn_17_2 = "null";
            } else {
              stackIn_17_2 = "{...}";
            }
            stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_20_2 = "null";
            } else {
              stackIn_20_2 = "{...}";
            }
            throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static AccountServiceResult pollAccountCreationResult(int param0) {
        if (param0 != 0) {
          return (AccountServiceResult) null;
        }
        if (HighscoreSubmissionAndStartupSupport.field_a == BufferedRandomAccessFile.field_d) {
          throw new IllegalStateException();
        }
        if (AccountIdCredentials.field_i == BufferedRandomAccessFile.field_d) {
          BufferedRandomAccessFile.field_d = HighscoreSubmissionAndStartupSupport.field_a;
          return IntrusiveNodeHashTable.field_a;
        }
        return null;
    }

    public DualLinkNodeDeque() {
        this.field_d = new DualLinkNode();
        this.field_d.field_e = this.field_d;
        this.field_d.field_g = this.field_d;
    }

    final DualLinkNode removeFirst(byte param0) {
        DualLinkNode var2 = this.field_d.field_g;
        if (param0 != -120) {
          return (DualLinkNode) null;
        }
        if (this.field_d != var2) {
          var2.unlinkSecondary(7847);
          return var2;
        }
        return null;
    }

    final void addFirst(int param0, DualLinkNode param1) {
        try {
          if (null != param1.field_e) {
            param1.unlinkSecondary(7847);
          }
          param1.field_g = this.field_d.field_g;
          if (param0 > -104) {
            field_a = (long[]) null;
          }
          param1.field_e = this.field_d;
          param1.field_e.field_g = param1;
          param1.field_g.field_e = param1;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "dl.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void loadStartupFinalFrameSlices(int param0, ResourceArchive param1) {
        Sprite var2 = null;
        int var3 = 0;
        int var4 = 0;
        try {
          if (param0 != 11405) {
            field_b = false;
          }
          var2 = new Sprite(param1.getFileByName("", "final_frame.jpg", 25), (java.awt.Component) ((Object) IntHashTable.field_e));
          var3 = var2.field_k;
          var4 = var2.field_j;
          RasterStateSupport.pushRasterState((byte) 127);
          PuzzlePiece.field_H = new Sprite(var3, var4 * 3 / 4);
          PuzzlePiece.field_H.bindAsRenderTarget();
          var2.drawOpaque(0, 0);
          StartupStatusAndSpriteResources.field_b = new Sprite(var3, -PuzzlePiece.field_H.field_j + var4);
          StartupStatusAndSpriteResources.field_b.bindAsRenderTarget();
          var2.drawOpaque(0, -PuzzlePiece.field_H.field_j);
          StartupStatusAndSpriteResources.field_b.field_q = PuzzlePiece.field_H.field_j;
          RasterRestoreAndSpriteSupport.popRasterState(653);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "dl.I(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_c = new boolean[112];
        field_b = false;
        field_a = new long[32];
        field_f = "Music: ";
    }
}
