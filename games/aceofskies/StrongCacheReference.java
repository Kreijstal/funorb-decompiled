/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StrongCacheReference extends CacheReference {
    static int[] field_t;
    static Boolean field_r;
    static String field_s;
    private Object field_q;

    public static void clearStaticReferences(byte param0) {
        field_t = null;
        if (param0 > -87) {
          field_s = (String) null;
          field_r = null;
          field_s = null;
          return;
        }
        field_r = null;
        field_s = null;
    }

    final static MouseWheelInput createMouseWheelInput(int param0) {
        try {
          if (param0 != 8192) {
            return (MouseWheelInput) null;
          }
          try {
            MouseWheelInput stackIn_3_0 = (MouseWheelInput) (Class.forName("AwtMouseWheelListener").newInstance());
            return stackIn_3_0;
          } catch (java.lang.Throwable decompiledCaughtParameter0) {
            Throwable decompiledCaughtException = decompiledCaughtParameter0;
            Throwable var1 = decompiledCaughtException;
            return null;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final boolean isSoftReference(int param0) {
        if (param0 != 0) {
          field_t = (int[]) null;
          return false;
        }
        return false;
    }

    final static void leaveOfflineEntryForLogin(byte param0) {
        if (QuickChatParameterTypes.field_b) {
          int var1 = 71 % ((param0 + 64) / 57);
          ConfirmPasswordLabelState.field_a = true;
          DisplayNameSelectionPanel.showLoginForDisplayNameSelection(true, 0);
          SoundCache.field_d = 0;
          return;
        }
        throw new IllegalStateException();
    }

    StrongCacheReference(Object param0, int param1) {
        super(param1);
        try {
          this.field_q = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "qj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void initializeMouseWheelAdapterGuard(int param0) {
        if (param0 <= 28) {
          StrongCacheReference.createMouseWheelInput(-8);
        }
    }

    final Object getCachedValue(byte param0) {
        if (param0 != 74) {
          return (Object) null;
        }
        return this.field_q;
    }

    static {
        field_t = new int[8192];
        field_s = null;
    }
}
