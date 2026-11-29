/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DualLinkNode extends IntrusiveNode {
    DualLinkNode secondaryNext;
    DualLinkNode secondaryPrevious;
    static boolean field_k;
    long field_j;
    static IntrusiveDeque field_n;
    static long field_h;
    static String field_o;
    static AccountRequestState field_i;

    final static void closeClientServices(boolean param0) {
        FullscreenExitController.exitFullscreen(-56);
        if (param0) {
          field_i = (AccountRequestState) null;
          if (null == CachedArchiveSource.field_y) {
            StartupLogoRenderer.clearKeyboardInputHandler(-124);
            SocialContactEntry.clearMouseInputHandler(249);
            PendingGameSubmission.closeArchiveAndCacheServices(-45);
            if (!IntHashTable.hasLiveGameSocket(1)) {
              ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-60);
              return;
            }
            SpriteGeometry.field_q.writeCipheredByte(1, 0);
            WhirlpoolHasher.flushGameSocketWrites(0, -1);
            ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-60);
            return;
          }
          AppletCanvasSupport.detachCanvasInputListeners(CachedArchiveSource.field_y, 160);
          StartupLogoRenderer.clearKeyboardInputHandler(-124);
          SocialContactEntry.clearMouseInputHandler(249);
          PendingGameSubmission.closeArchiveAndCacheServices(-45);
          if (IntHashTable.hasLiveGameSocket(1)) {
            SpriteGeometry.field_q.writeCipheredByte(1, 0);
            WhirlpoolHasher.flushGameSocketWrites(0, -1);
            ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-60);
            return;
          }
          ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-60);
          return;
        }
        if (null != CachedArchiveSource.field_y) {
          AppletCanvasSupport.detachCanvasInputListeners(CachedArchiveSource.field_y, 160);
          StartupLogoRenderer.clearKeyboardInputHandler(-124);
          SocialContactEntry.clearMouseInputHandler(249);
          PendingGameSubmission.closeArchiveAndCacheServices(-45);
          if (!IntHashTable.hasLiveGameSocket(1)) {
            ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-60);
            return;
          }
          SpriteGeometry.field_q.writeCipheredByte(1, 0);
          WhirlpoolHasher.flushGameSocketWrites(0, -1);
          ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-60);
          return;
        }
        StartupLogoRenderer.clearKeyboardInputHandler(-124);
        SocialContactEntry.clearMouseInputHandler(249);
        PendingGameSubmission.closeArchiveAndCacheServices(-45);
        if (!IntHashTable.hasLiveGameSocket(1)) {
          ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-60);
          return;
        }
        SpriteGeometry.field_q.writeCipheredByte(1, 0);
        WhirlpoolHasher.flushGameSocketWrites(0, -1);
        ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-60);
    }

    final static boolean shouldSendAccountName(byte param0) {
        if (param0 == 81) {
          return MouseWheelInput.field_c == field_i ? true : false;
        }
        field_n = (IntrusiveDeque) null;
        return MouseWheelInput.field_c == field_i ? true : false;
    }

    final static void exitFullscreenFrame(PlatformTaskDispatcher param0, int param1, java.awt.Frame param2) {
        PlatformTask var3 = null;
        int var4 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        IntegerDequeNode var5 = null;
        var4 = Lexicominos.field_L ? 1 : 0;
        try {
          while (true) {
            var3 = param0.requestFullscreenExit(param1 - 15232, param2);
            while (0 == var3.status) {
              BufferedSocket.sleepMillis(0, 10L);
            }
            if (1 != var3.status) {
              BufferedSocket.sleepMillis(0, 100L);
              continue;
            }
            break;
          }
          if (param1 != 15232) {
            var5 = (IntegerDequeNode) null;
            DualLinkNode.decodePackedWordRectangle(23, (int[]) null, (IntegerDequeNode) null);
          }
          param2.setVisible(false);
          param2.dispose();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("ca.O(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        int var1 = -106 % ((42 - param0) / 35);
        field_i = null;
        field_o = null;
        field_n = null;
    }

    final static void pushIntersectedClip(int param0, int param1, int param2, int param3, boolean param4) {
        if (!param4) {
          SoundCache.pushRasterState((byte) -128);
          SoftwareRasterizer.intersectClip(param2, param1, param0, param3);
          return;
        }
        field_o = (String) null;
        SoundCache.pushRasterState((byte) -128);
        SoftwareRasterizer.intersectClip(param2, param1, param0, param3);
    }

    final void unlinkSecondary(int param0) {
        if (this.secondaryPrevious == null) {
          return;
        }
        this.secondaryPrevious.secondaryNext = this.secondaryNext;
        this.secondaryNext.secondaryPrevious = this.secondaryPrevious;
        this.secondaryNext = null;
        if (param0 == 12) {
          this.secondaryPrevious = null;
          return;
        }
        field_o = (String) null;
        this.secondaryPrevious = null;
    }

    protected DualLinkNode() {
    }

    final static int handleAccountServiceConnectionFailure(int param0, int param1) {
        int var2;
        int var3;
        var3 = Lexicominos.field_L ? 1 : 0;
        ClientRasterPresenter.field_b = null;
        ContentTransitionDialog.field_X = null;
        StrongCacheEntry.field_t = 0;
        var2 = MusicPatchEnvelope.field_i;
        MusicPatchEnvelope.field_i = DelegatingCanvas.field_c;
        if (param1 == 51) {
          LoginCredentials.field_b.field_j = 2;
        } else {
          if (50 != param1) {
            LoginCredentials.field_b.field_j = 1;
            DelegatingCanvas.field_c = var2;
            LoginCredentials.field_b.field_p = LoginCredentials.field_b.field_p + 1;
            if (param0 != -51) {
              field_o = (String) null;
            }
            if (LoginCredentials.field_b.field_p >= 2 &&
              param1 == 51) {
              return 2;
            }
            if (LoginCredentials.field_b.field_p >= 2 &&
              param1 == 50) {
              return 5;
            }
            if (LoginCredentials.field_b.field_p >= 4) {
              return 1;
            }
            return -1;
          }
          LoginCredentials.field_b.field_j = 5;
        }
        DelegatingCanvas.field_c = var2;
        LoginCredentials.field_b.field_p = LoginCredentials.field_b.field_p + 1;
        if (param0 != -51) {
          field_o = (String) null;
        }
        if (LoginCredentials.field_b.field_p >= 2 &&
          param1 == 51) {
          return 2;
        }
        if (LoginCredentials.field_b.field_p >= 2 &&
          param1 == 50) {
          return 5;
        }
        if (LoginCredentials.field_b.field_p < 4) {
          return -1;
        }
        return 1;
    }

    final static void decodePackedWordRectangle(int param0, int[] param1, IntegerDequeNode param2) {
        int var3_int = 0;
        try {
          var3_int = param2.field_h;
          param1[3] = var3_int % 18 + 1;
          var3_int = var3_int / 18;
          param1[2] = 1 + var3_int % 12;
          var3_int = var3_int / param0;
          param1[1] = var3_int % 12;
          param1[0] = var3_int / 12;
          param1[1] = -param1[1] + 11;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "ca.M(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean isClientViewAllowed(boolean param0) {
        if (!param0) {
          field_i = (AccountRequestState) null;
          return true;
        }
        return true;
    }

    static {
        field_h = 20000000L;
        field_n = new IntrusiveDeque();
        field_o = "Logging in...";
        field_i = new AccountRequestState();
    }
}
