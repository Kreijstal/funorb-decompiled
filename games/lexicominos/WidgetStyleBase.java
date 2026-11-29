/*
 * Decompiled by CFR-JS 0.4.0.
 */
class WidgetStyleBase extends DualLinkNode {
    final static boolean isAccountNameSeparator(char param0, byte param1) {
        if (param1 != 78) {
          WidgetStyleBase.getPendingAccountPagePath(5);
          if (160 == param0) {
            return true;
          }
          if (param0 == 32) {
            return true;
          }
          if (param0 == 95) {
            return true;
          }
          if (param0 != 45) {
            return false;
          }
          return true;
        }
        if (160 == param0) {
          return true;
        }
        if (param0 == 32) {
          return true;
        }
        if (param0 == 95) {
          return true;
        }
        if (param0 != 45) {
          return false;
        }
        return true;
    }

    final static void dropUnsupportedBoardTiles(WordBoard param0, byte param1) {
        try {
          NodeHashTableIterator.calculateAndApplyTileDropOffsets(param0.field_w, 0, param0.field_F);
          if (param1 != 50) {
            WordBoard var3 = (WordBoard) null;
            WidgetStyleBase.dropUnsupportedBoardTiles((WordBoard) null, (byte) -22);
          }
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "cf.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static String getPendingAccountPagePath(int param0) {
        if (param0 != 32) {
          return (String) null;
        }
        return ArchiveRequest.field_q;
    }

    WidgetStyleBase() {
    }

    static {
    }
}
