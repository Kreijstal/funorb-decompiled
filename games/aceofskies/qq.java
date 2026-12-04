/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class qq {
    int field_f;
    static AircraftDefinition field_g;
    static SpriteData[] upgradeSpriteData;
    String field_c;
    String field_a;
    String field_b;
    ResourceArchive field_d;

    final static int a(int param0, int param1) {
        if (param0 != 20) {
          upgradeSpriteData = (SpriteData[]) null;
          return GameKeyHandler.a(-1, OpenGlFoamWaterReflectionEffect.gameRandom, param1);
        }
        return GameKeyHandler.a(-1, OpenGlFoamWaterReflectionEffect.gameRandom, param1);
    }

    public static void clearStaticReferences(byte param0) {
        field_g = null;
        if (param0 < 35) {
          field_g = (AircraftDefinition) null;
          upgradeSpriteData = null;
          return;
        }
        upgradeSpriteData = null;
    }

    final static void a(byte param0) {
        if (null != VertexDataBuffer.menuActionLabels) {
          return;
        }
        VertexDataBuffer.menuActionLabels = new String[23];
        VertexDataBuffer.menuActionLabels[4] = DiskCacheWorker.field_b;
        VertexDataBuffer.menuActionLabels[11] = OpenGlReflectionCubeMapEffect.field_h;
        VertexDataBuffer.menuActionLabels[0] = HighscoreNameEntry.field_c;
        VertexDataBuffer.menuActionLabels[16] = LegacyOpenGlCubeTexture.field_l;
        VertexDataBuffer.menuActionLabels[1] = s.field_h;
        VertexDataBuffer.menuActionLabels[12] = ByteStorage.field_a;
        VertexDataBuffer.menuActionLabels[6] = ViewportSizingController.field_i;
        VertexDataBuffer.menuActionLabels[5] = ViewportSizingController.field_i;
        VertexDataBuffer.menuActionLabels[14] = so.field_a;
        VertexDataBuffer.menuActionLabels[15] = iu.field_e;
        VertexDataBuffer.menuActionLabels[7] = ic.field_a;
        VertexDataBuffer.menuActionLabels[3] = me.field_a;
        VertexDataBuffer.menuActionLabels[13] = NetworkGameClient.field_C;
        VertexDataBuffer.menuActionLabels[2] = OpenGlRidgedNoiseVolume.field_v;
        VertexDataBuffer.menuActionLabels[17] = ve.field_a;
        VertexDataBuffer.menuActionLabels[19] = iu.field_f;
        VertexDataBuffer.menuActionLabels[8] = tq.field_e[0];
        VertexDataBuffer.menuActionLabels[20] = ArchiveSourceManager.field_i;
        if (param0 <= -83) {
          VertexDataBuffer.menuActionLabels[18] = so.field_c;
          VertexDataBuffer.menuActionLabels[10] = tq.field_e[2];
          VertexDataBuffer.menuActionLabels[21] = NameBasedLoginCredentials.field_c;
          VertexDataBuffer.menuActionLabels[22] = ConfirmedEmailAvailabilityValidator.field_l;
          VertexDataBuffer.menuActionLabels[9] = tq.field_e[1];
          return;
        }
        upgradeSpriteData = (SpriteData[]) null;
        VertexDataBuffer.menuActionLabels[18] = so.field_c;
        VertexDataBuffer.menuActionLabels[10] = tq.field_e[2];
        VertexDataBuffer.menuActionLabels[21] = NameBasedLoginCredentials.field_c;
        VertexDataBuffer.menuActionLabels[22] = ConfirmedEmailAvailabilityValidator.field_l;
        VertexDataBuffer.menuActionLabels[9] = tq.field_e[1];
    }

    private qq() throws Throwable {
        throw new Error();
    }

    static {
        field_g = new AircraftDefinition(1.2, 2, 2, 300, 3, 7.0, 10.0, 16, 1);
    }
}
