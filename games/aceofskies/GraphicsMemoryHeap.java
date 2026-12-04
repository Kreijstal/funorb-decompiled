/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class GraphicsMemoryHeap extends IntrusiveNode {
    protected GraphicsMemoryHeap() {
    }

    final static boolean isAccountNameSeparator(byte param0, char param1) {
        if (param0 != 117) {
          GraphicsMemoryHeap.isAccountNameSeparator((byte) -61, '￑');
          if (160 == param1) {
            return true;
          }
          if (param1 == 32) {
            return true;
          }
          if (param1 == 95) {
            return true;
          }
          if (45 != param1) {
            return false;
          }
          return true;
        }
        if (160 == param1) {
          return true;
        }
        if (param1 == 32) {
          return true;
        }
        if (param1 == 95) {
          return true;
        }
        if (45 != param1) {
          return false;
        }
        return true;
    }

    final static void registerMenuLayout(int rowSpacing, int[] actions, int top, int left, int screenId, int right, byte obfuscationGuard) {
        try {
          OpenGlBuffer.menuActions[screenId] = actions;
          MusicAndSampleBankState.menuLeft[screenId] = left;
          int var7_int = -99 % ((24 - obfuscationGuard) / 63);
          ClientException.menuRight[screenId] = right;
          OpenGlAnimatedTextureProgramEffect.menuTop[screenId] = top;
          ProgressMessageDialog.menuRowSpacing[screenId] = rowSpacing;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "za.B(" + rowSpacing + ',' + (actions != null ? "{...}" : "null") + ',' + top + ',' + left + ',' + screenId + ',' + right + ',' + obfuscationGuard + ')');
        }
    }

    static {
    }
}
