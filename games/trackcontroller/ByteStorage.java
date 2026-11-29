/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class ByteStorage {
    static AccountServiceResult field_c;
    static EmailValidationResult field_e;
    static byte[] field_a;
    static String field_d;
    static IntrusiveDeque field_b;

    final static Archive openCachedResourceArchive(boolean param0, int param1, boolean param2, boolean param3, int param4, int param5) {
        try {
          Object var6 = null;
          Object var7 = null;
          CachedArchiveSource var8 = null;
          int var9 = 0;
          Archive stackIn_14_0 = null;
          Throwable decompiledCaughtException = null;
          try {
            var6 = null;
            var7 = null;
            if (null != GamePacketAndLoginState.field_d.field_t) {
              DiskCacheWorker.field_c = new BufferedCacheFile(GamePacketAndLoginState.field_d.field_t, 5200, 0);
              GamePacketAndLoginState.field_d.field_t = null;
              var6 = new DiskArchiveStore(255, DiskCacheWorker.field_c, new BufferedCacheFile(GamePacketAndLoginState.field_d.field_v, 12000, 0), 2097152);
            }
            if (null != DiskCacheWorker.field_c) {
              if (null == LoginIdentifier.field_e) {
                LoginIdentifier.field_e = new BufferedCacheFile[GamePacketAndLoginState.field_d.field_q.length];
              }
              if (LoginIdentifier.field_e[param1] == null) {
                LoginIdentifier.field_e[param1] = new BufferedCacheFile(GamePacketAndLoginState.field_d.field_q[param1], 12000, 0);
                GamePacketAndLoginState.field_d.field_q[param1] = null;
              }
              var7 = new DiskArchiveStore(param1, DiskCacheWorker.field_c, LoginIdentifier.field_e[param1], 2097152);
            }
            var8 = CrossMarkCheckboxRenderer.field_d.getOrCreateArchiveSource(103, param1, (DiskArchiveStore) (var6), param3, (DiskArchiveStore) (var7));
            var9 = 71 % ((param5 + 49) / 56);
            if (param2) {
              var8.prefetchAllGroups(6054);
            }
            stackIn_14_0 = new Archive(var8, param0, param4);
            return stackIn_14_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (IOException) (Object) decompiledCaughtException;
            throw new RuntimeException(((IOException) (var6)).toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    abstract byte[] getBytes(byte param0);

    final static int decodeLevelTileCharacter(int param0, int param1) {
        param1 = DraggableWidgetContainer.decodeBase62Digit(param0 ^ -48, param1);
        if (param1 == 32) {
          return 38;
        }
        if (param0 == param1) {
          return 0;
        }
        if (param1 > 32) {
          return 64 | param1 - 26;
        }
        return param1 - 1 + 7;
    }

    abstract void setBytes(byte[] param0, int param1);

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        field_a = null;
        field_c = null;
        field_b = null;
        field_d = null;
        if (param0 < 122) {
          ByteStorage.clearStaticReferences((byte) 65);
        }
    }

    final static boolean readIncomingPacketPayload(int param0) {
        if (param0 != 520) {
          field_e = (EmailValidationResult) null;
          if (-1 == ConfirmedEmailAvailabilityValidator.field_o) {
            if (!DiskArchiveStore.readPendingGameSocketBytes(1, false)) {
              return false;
            }
            ConfirmedEmailAvailabilityValidator.field_o = HyperlinkRenderer.field_a.readUnsignedByte(16383);
            HyperlinkRenderer.field_a.position = 0;
          }
          if (ConfirmedEmailAvailabilityValidator.field_o == -2) {
            if (!DiskArchiveStore.readPendingGameSocketBytes(2, false)) {
              return false;
            }
            ConfirmedEmailAvailabilityValidator.field_o = HyperlinkRenderer.field_a.readUnsignedShort((byte) -76);
            HyperlinkRenderer.field_a.position = 0;
          }
          return DiskArchiveStore.readPendingGameSocketBytes(ConfirmedEmailAvailabilityValidator.field_o, false);
        }
        if (-1 == ConfirmedEmailAvailabilityValidator.field_o) {
          if (!DiskArchiveStore.readPendingGameSocketBytes(1, false)) {
            return false;
          }
          ConfirmedEmailAvailabilityValidator.field_o = HyperlinkRenderer.field_a.readUnsignedByte(16383);
          HyperlinkRenderer.field_a.position = 0;
        }
        if (ConfirmedEmailAvailabilityValidator.field_o == -2) {
          if (!DiskArchiveStore.readPendingGameSocketBytes(2, false)) {
            return false;
          }
          ConfirmedEmailAvailabilityValidator.field_o = HyperlinkRenderer.field_a.readUnsignedShort((byte) -76);
          HyperlinkRenderer.field_a.position = 0;
        }
        return DiskArchiveStore.readPendingGameSocketBytes(ConfirmedEmailAvailabilityValidator.field_o, false);
    }

    static {
        field_a = new byte[520];
        field_e = new EmailValidationResult();
        field_d = "Change display name";
        field_b = new IntrusiveDeque();
    }
}
