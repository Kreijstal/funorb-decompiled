/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ByteArrayPoolSupport {
    static PlatformTaskDispatcher field_a;

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          ByteArrayPoolSupport.clearStaticReferences(false);
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static void flushGamePackets(int param0, boolean param1) {
        try {
          IOException iOException = null;
          Throwable decompiledCaughtException = null;
          if (!param1) {
            field_a = (PlatformTaskDispatcher) null;
          }
          if (NodeHashTableIterator.field_a != null && (param0 < 0 ||
            CheckboxStyle.field_a == GameLoginHandshake.field_b)) {
            if (0 == ReflectionCheck.field_p.position &&
              ClientClock.correctedCurrentTimeMillis(101) > (10000L + RasterStateStack.field_e)) {
              ReflectionCheck.field_p.writeCipheredByte(true, param0);
            }
            if (0 < ReflectionCheck.field_p.position) {
              try {
                NodeHashTableIterator.field_a.queueWrite(ReflectionCheck.field_p.position, ReflectionCheck.field_p.payload, 0, 0);
                RasterStateStack.field_e = ClientClock.correctedCurrentTimeMillis(-76);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
                ClientConnectionSupport.closeGameConnection((byte) 18);
              }
              ReflectionCheck.field_p.position = 0;
            }
            return;
          }
          ReflectionCheck.field_p.position = 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static FrameTimer createFrameTimer(int param0) {
        if (param0 != 10000) {
          field_a = (PlatformTaskDispatcher) null;
          return (FrameTimer) ((Object) new NanoFrameTimer());
        }
        return (FrameTimer) ((Object) new NanoFrameTimer());
    }

    final synchronized static byte[] acquireByteArray(int param0, int param1) {
        int fieldTemp$27 = 0;
        int fieldTemp$28 = 0;
        int dupTemp$29 = 0;
        byte[][] arrayValue$30 = null;
        int fieldTemp$19 = 0;
        int fieldTemp$24 = 0;
        int dupTemp$25 = 0;
        byte[][] arrayValue$26 = null;
        int fieldTemp$20 = 0;
        int fieldTemp$21 = 0;
        int dupTemp$22 = 0;
        byte[][] arrayValue$23 = null;
        int fieldTemp$2 = 0;
        int dupTemp$3 = 0;
        byte[][] arrayValue$4 = null;
        int fieldTemp$5 = 0;
        int fieldTemp$6 = 0;
        int dupTemp$7 = 0;
        byte[][] arrayValue$8 = null;
        int fieldTemp$18 = 0;
        int fieldTemp$17 = 0;
        int fieldTemp$14 = 0;
        int dupTemp$15 = 0;
        byte[][] arrayValue$16 = null;
        int dupTemp$12 = 0;
        byte[][] arrayValue$13 = null;
        int fieldTemp$9 = 0;
        int dupTemp$10 = 0;
        byte[][] arrayValue$11 = null;
        byte[] var2_ref_byte__;
        int var2;
        byte[] var3;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var2Lifetime4;
        int var2Lifetime5;
        int var2Lifetime6;
        int var2Lifetime1Lifetime1;
        byte[] var2_ref_byte__Lifetime1;
        byte[] var2_ref_byte__Lifetime2;
        byte[] var2_ref_byte__Lifetime3;
        byte[] var2_ref_byte__Lifetime4;
        byte[] var3Lifetime1;
        byte[] var3Lifetime2;
        byte[] var3Lifetime3;
        byte[] var3Lifetime4;
        byte[] var2_ref_byte__Lifetime5;
        byte[] var2_ref_byte__Lifetime6;
        byte[] var2_ref_byte__Lifetime7;
        byte[] var2_ref_byte__Lifetime8;
        byte[] var3Lifetime5;
        byte[] var3Lifetime6;
        byte[] var2_ref_byte__Lifetime1Lifetime1;
        byte[] var2_ref_byte__Lifetime1Lifetime2;
        byte[] var2_ref_byte__Lifetime3Lifetime1;
        byte[] var3Lifetime1Lifetime1;
        if (param0 != 10000) {
          field_a = (PlatformTaskDispatcher) null;
          if (100 != param1) {
            if (param1 == 5000 &&
              SoftwareMeshFaceRenderer.field_b > 0) {
              fieldTemp$27 = SoftwareMeshFaceRenderer.field_b - 1;
              SoftwareMeshFaceRenderer.field_b = SoftwareMeshFaceRenderer.field_b - 1;
              var2_ref_byte__ = SpriteButtonStyle.field_r[fieldTemp$27];
              SpriteButtonStyle.field_r[SoftwareMeshFaceRenderer.field_b] = null;
              return var2_ref_byte__;
            }
            if (30000 == param1 &&
              MusicPatchEnvelope.field_a > 0) {
              fieldTemp$28 = MusicPatchEnvelope.field_a - 1;
              MusicPatchEnvelope.field_a = MusicPatchEnvelope.field_a - 1;
              var2_ref_byte__ = ReflectionCheck.field_r[fieldTemp$28];
              ReflectionCheck.field_r[MusicPatchEnvelope.field_a] = null;
              return var2_ref_byte__;
            }
            if (ModalDialog.field_B == null) {
              return new byte[param1];
            }
            for (var2 = 0; BoundedRandomAccessFile.field_c.length > var2; var2++) {
              if (param1 == BoundedRandomAccessFile.field_c[var2] &&
                DirectByteStorage.field_e[var2] > 0) {
                dupTemp$29 = DirectByteStorage.field_e[var2] - 1;
                arrayValue$30 = ModalDialog.field_B[var2];
                DirectByteStorage.field_e[var2] = dupTemp$29;
                var3 = arrayValue$30[dupTemp$29];
                ModalDialog.field_B[var2][DirectByteStorage.field_e[var2]] = null;
                return var3;
              }
            }
            return new byte[param1];
          }
          if (CredentialPacketEncoder.field_a > 0) {
            fieldTemp$19 = CredentialPacketEncoder.field_a - 1;
            CredentialPacketEncoder.field_a = CredentialPacketEncoder.field_a - 1;
            var2_ref_byte__Lifetime5 = NameCheckRequest.field_b[fieldTemp$19];
            NameCheckRequest.field_b[CredentialPacketEncoder.field_a] = null;
            return var2_ref_byte__Lifetime5;
          }
          if (param1 != 5000) {
            if (30000 == param1 &&
              MusicPatchEnvelope.field_a > 0) {
              fieldTemp$24 = MusicPatchEnvelope.field_a - 1;
              MusicPatchEnvelope.field_a = MusicPatchEnvelope.field_a - 1;
              var2_ref_byte__Lifetime6 = ReflectionCheck.field_r[fieldTemp$24];
              ReflectionCheck.field_r[MusicPatchEnvelope.field_a] = null;
              return var2_ref_byte__Lifetime6;
            }
            if (ModalDialog.field_B == null) {
              return new byte[param1];
            }
            for (var2Lifetime5 = 0; BoundedRandomAccessFile.field_c.length > var2Lifetime5; var2Lifetime5++) {
              if (param1 == BoundedRandomAccessFile.field_c[var2Lifetime5] &&
                DirectByteStorage.field_e[var2Lifetime5] > 0) {
                dupTemp$25 = DirectByteStorage.field_e[var2Lifetime5] - 1;
                arrayValue$26 = ModalDialog.field_B[var2Lifetime5];
                DirectByteStorage.field_e[var2Lifetime5] = dupTemp$25;
                var3Lifetime5 = arrayValue$26[dupTemp$25];
                ModalDialog.field_B[var2Lifetime5][DirectByteStorage.field_e[var2Lifetime5]] = null;
                return var3Lifetime5;
              }
            }
            return new byte[param1];
          }
          if (SoftwareMeshFaceRenderer.field_b > 0) {
            fieldTemp$20 = SoftwareMeshFaceRenderer.field_b - 1;
            SoftwareMeshFaceRenderer.field_b = SoftwareMeshFaceRenderer.field_b - 1;
            var2_ref_byte__Lifetime7 = SpriteButtonStyle.field_r[fieldTemp$20];
            SpriteButtonStyle.field_r[SoftwareMeshFaceRenderer.field_b] = null;
            return var2_ref_byte__Lifetime7;
          }
          if (30000 == param1 &&
            MusicPatchEnvelope.field_a > 0) {
            fieldTemp$21 = MusicPatchEnvelope.field_a - 1;
            MusicPatchEnvelope.field_a = MusicPatchEnvelope.field_a - 1;
            var2_ref_byte__Lifetime8 = ReflectionCheck.field_r[fieldTemp$21];
            ReflectionCheck.field_r[MusicPatchEnvelope.field_a] = null;
            return var2_ref_byte__Lifetime8;
          }
          if (ModalDialog.field_B == null) {
            return new byte[param1];
          }
          for (var2Lifetime6 = 0; BoundedRandomAccessFile.field_c.length > var2Lifetime6; var2Lifetime6++) {
            if (param1 == BoundedRandomAccessFile.field_c[var2Lifetime6] &&
              DirectByteStorage.field_e[var2Lifetime6] > 0) {
              dupTemp$22 = DirectByteStorage.field_e[var2Lifetime6] - 1;
              arrayValue$23 = ModalDialog.field_B[var2Lifetime6];
              DirectByteStorage.field_e[var2Lifetime6] = dupTemp$22;
              var3Lifetime6 = arrayValue$23[dupTemp$22];
              ModalDialog.field_B[var2Lifetime6][DirectByteStorage.field_e[var2Lifetime6]] = null;
              return var3Lifetime6;
            }
          }
          return new byte[param1];
        }
        if (100 != param1) {
          if (param1 != 5000) {
            if (30000 == param1 &&
              MusicPatchEnvelope.field_a > 0) {
              fieldTemp$2 = MusicPatchEnvelope.field_a - 1;
              MusicPatchEnvelope.field_a = MusicPatchEnvelope.field_a - 1;
              var2_ref_byte__Lifetime1 = ReflectionCheck.field_r[fieldTemp$2];
              ReflectionCheck.field_r[MusicPatchEnvelope.field_a] = null;
              return var2_ref_byte__Lifetime1;
            }
            if (ModalDialog.field_B == null) {
              return new byte[param1];
            }
            for (var2Lifetime1 = 0; BoundedRandomAccessFile.field_c.length > var2Lifetime1; var2Lifetime1++) {
              if (param1 == BoundedRandomAccessFile.field_c[var2Lifetime1] &&
                DirectByteStorage.field_e[var2Lifetime1] > 0) {
                dupTemp$3 = DirectByteStorage.field_e[var2Lifetime1] - 1;
                arrayValue$4 = ModalDialog.field_B[var2Lifetime1];
                DirectByteStorage.field_e[var2Lifetime1] = dupTemp$3;
                var3Lifetime1 = arrayValue$4[dupTemp$3];
                ModalDialog.field_B[var2Lifetime1][DirectByteStorage.field_e[var2Lifetime1]] = null;
                return var3Lifetime1;
              }
            }
            return new byte[param1];
          }
          if (SoftwareMeshFaceRenderer.field_b > 0) {
            fieldTemp$5 = SoftwareMeshFaceRenderer.field_b - 1;
            SoftwareMeshFaceRenderer.field_b = SoftwareMeshFaceRenderer.field_b - 1;
            var2_ref_byte__Lifetime1Lifetime1 = SpriteButtonStyle.field_r[fieldTemp$5];
            SpriteButtonStyle.field_r[SoftwareMeshFaceRenderer.field_b] = null;
            return var2_ref_byte__Lifetime1Lifetime1;
          }
          if (30000 == param1 &&
            MusicPatchEnvelope.field_a > 0) {
            fieldTemp$6 = MusicPatchEnvelope.field_a - 1;
            MusicPatchEnvelope.field_a = MusicPatchEnvelope.field_a - 1;
            var2_ref_byte__Lifetime1Lifetime2 = ReflectionCheck.field_r[fieldTemp$6];
            ReflectionCheck.field_r[MusicPatchEnvelope.field_a] = null;
            return var2_ref_byte__Lifetime1Lifetime2;
          }
          if (ModalDialog.field_B == null) {
            return new byte[param1];
          }
          for (var2Lifetime1Lifetime1 = 0; BoundedRandomAccessFile.field_c.length > var2Lifetime1Lifetime1; var2Lifetime1Lifetime1++) {
            if (param1 == BoundedRandomAccessFile.field_c[var2Lifetime1Lifetime1] &&
              DirectByteStorage.field_e[var2Lifetime1Lifetime1] > 0) {
              dupTemp$7 = DirectByteStorage.field_e[var2Lifetime1Lifetime1] - 1;
              arrayValue$8 = ModalDialog.field_B[var2Lifetime1Lifetime1];
              DirectByteStorage.field_e[var2Lifetime1Lifetime1] = dupTemp$7;
              var3Lifetime1Lifetime1 = arrayValue$8[dupTemp$7];
              ModalDialog.field_B[var2Lifetime1Lifetime1][DirectByteStorage.field_e[var2Lifetime1Lifetime1]] = null;
              return var3Lifetime1Lifetime1;
            }
          }
          return new byte[param1];
        }
        if (CredentialPacketEncoder.field_a > 0) {
          fieldTemp$18 = CredentialPacketEncoder.field_a - 1;
          CredentialPacketEncoder.field_a = CredentialPacketEncoder.field_a - 1;
          var2_ref_byte__Lifetime2 = NameCheckRequest.field_b[fieldTemp$18];
          NameCheckRequest.field_b[CredentialPacketEncoder.field_a] = null;
          return var2_ref_byte__Lifetime2;
        }
        if (param1 == 5000) {
          if (SoftwareMeshFaceRenderer.field_b > 0) {
            fieldTemp$17 = SoftwareMeshFaceRenderer.field_b - 1;
            SoftwareMeshFaceRenderer.field_b = SoftwareMeshFaceRenderer.field_b - 1;
            var2_ref_byte__Lifetime3 = SpriteButtonStyle.field_r[fieldTemp$17];
            SpriteButtonStyle.field_r[SoftwareMeshFaceRenderer.field_b] = null;
            return var2_ref_byte__Lifetime3;
          }
          if (30000 == param1 &&
            MusicPatchEnvelope.field_a > 0) {
            fieldTemp$14 = MusicPatchEnvelope.field_a - 1;
            MusicPatchEnvelope.field_a = MusicPatchEnvelope.field_a - 1;
            var2_ref_byte__Lifetime3Lifetime1 = ReflectionCheck.field_r[fieldTemp$14];
            ReflectionCheck.field_r[MusicPatchEnvelope.field_a] = null;
            return var2_ref_byte__Lifetime3Lifetime1;
          }
          if (ModalDialog.field_B == null) {
            return new byte[param1];
          }
          for (var2Lifetime2 = 0; BoundedRandomAccessFile.field_c.length > var2Lifetime2; var2Lifetime2++) {
            if (param1 == BoundedRandomAccessFile.field_c[var2Lifetime2] &&
              DirectByteStorage.field_e[var2Lifetime2] > 0) {
              dupTemp$15 = DirectByteStorage.field_e[var2Lifetime2] - 1;
              arrayValue$16 = ModalDialog.field_B[var2Lifetime2];
              DirectByteStorage.field_e[var2Lifetime2] = dupTemp$15;
              var3Lifetime2 = arrayValue$16[dupTemp$15];
              ModalDialog.field_B[var2Lifetime2][DirectByteStorage.field_e[var2Lifetime2]] = null;
              return var3Lifetime2;
            }
          }
          return new byte[param1];
        }
        if (30000 != param1) {
          if (ModalDialog.field_B == null) {
            return new byte[param1];
          }
          for (var2Lifetime3 = 0; BoundedRandomAccessFile.field_c.length > var2Lifetime3; var2Lifetime3++) {
            if (param1 == BoundedRandomAccessFile.field_c[var2Lifetime3] &&
              DirectByteStorage.field_e[var2Lifetime3] > 0) {
              dupTemp$12 = DirectByteStorage.field_e[var2Lifetime3] - 1;
              arrayValue$13 = ModalDialog.field_B[var2Lifetime3];
              DirectByteStorage.field_e[var2Lifetime3] = dupTemp$12;
              var3Lifetime3 = arrayValue$13[dupTemp$12];
              ModalDialog.field_B[var2Lifetime3][DirectByteStorage.field_e[var2Lifetime3]] = null;
              return var3Lifetime3;
            }
          }
          return new byte[param1];
        }
        if (MusicPatchEnvelope.field_a > 0) {
          fieldTemp$9 = MusicPatchEnvelope.field_a - 1;
          MusicPatchEnvelope.field_a = MusicPatchEnvelope.field_a - 1;
          var2_ref_byte__Lifetime4 = ReflectionCheck.field_r[fieldTemp$9];
          ReflectionCheck.field_r[MusicPatchEnvelope.field_a] = null;
          return var2_ref_byte__Lifetime4;
        }
        if (ModalDialog.field_B == null) {
          return new byte[param1];
        }
        for (var2Lifetime4 = 0; BoundedRandomAccessFile.field_c.length > var2Lifetime4; var2Lifetime4++) {
          if (param1 == BoundedRandomAccessFile.field_c[var2Lifetime4] &&
            DirectByteStorage.field_e[var2Lifetime4] > 0) {
            dupTemp$10 = DirectByteStorage.field_e[var2Lifetime4] - 1;
            arrayValue$11 = ModalDialog.field_B[var2Lifetime4];
            DirectByteStorage.field_e[var2Lifetime4] = dupTemp$10;
            var3Lifetime4 = arrayValue$11[dupTemp$10];
            ModalDialog.field_B[var2Lifetime4][DirectByteStorage.field_e[var2Lifetime4]] = null;
            return var3Lifetime4;
          }
        }
        return new byte[param1];
    }

    final static String readInboundPacketString(byte param0) {
        if (param0 != -54) {
          ByteArrayPoolSupport.readInboundPacketString((byte) -57);
          return TaggedServerDataRequest.field_g.readString(true);
        }
        return TaggedServerDataRequest.field_g.readString(true);
    }

    static {
    }
}
