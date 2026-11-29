/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DirectByteStorage extends ByteStorage {
    static PlatformTaskDispatcher field_f;
    private java.nio.ByteBuffer buffer;

    final static void resetMembershipSlideshow(int param0, boolean param1) {
        IntrusiveDeque.field_a = ByteStorage.field_a;
        NetworkGameClient.field_o = 0;
        PcmOutputWorker.field_f = 0;
        Bzip2State.field_a = param0;
        EventQueueAndGameDataSupport.field_a = new MenuSelectionInput(2);
        EventQueueAndGameDataSupport.field_a.initializeSelection(false, param1, -1, BufferedRandomAccessFile.findMembershipSlideshowActionAt(AgeAndAchievementMenuResources.field_d, PowerupGuideAndOverlaySupport.field_c, true));
    }

    final void setBytes(int param0, byte[] param1) {
        try {
          this.buffer = java.nio.ByteBuffer.allocateDirect(param1.length);
          if (param0 != -5361) {
            field_f = (PlatformTaskDispatcher) null;
          }
          this.buffer.position(0);
          this.buffer.put(param1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ij.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static AccountValidationResult getOrStartEmailValidation(String param0, byte param1) {
        RuntimeException var2 = null;
        AccountValidationResult stackIn_5_0 = null;
        AccountValidationResult stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (LoadingTextAndDialogState.field_a.hasValidationResponse(false) &&
            !param0.equals(LoadingTextAndDialogState.field_a.getValidatedIdentifier((byte) 2))) {
            LoadingTextAndDialogState.field_a = SectorCacheStore.createAccountValidationState(param0, 17);
          }
          if (param1 == -51) {
            stackIn_7_0 = LoadingTextAndDialogState.field_a;
            return stackIn_7_0;
          }
          stackIn_5_0 = (AccountValidationResult) null;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("ij.J(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 20756) {
          return;
        }
        field_f = null;
    }

    final byte[] getBytes(int param0) {
        byte[] var3 = null;
        if (param0 == 4208) {
          var3 = new byte[this.buffer.capacity()];
          byte[] var2 = var3;
          this.buffer.position(0);
          this.buffer.get(var3);
          return var3;
        }
        return (byte[]) null;
    }

    DirectByteStorage() {
    }

    final static void clearSessionCookieAndReload(int param0, java.applet.Applet param1) {
        try {
          DelegatingCanvas.writeAppletSessionCookie(0, "", param1);
          if (param0 != 18065) {
            field_f = (PlatformTaskDispatcher) null;
          }
          LoginAccountCreationResources.reloadAppletPage(param1, 0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ij.K(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
