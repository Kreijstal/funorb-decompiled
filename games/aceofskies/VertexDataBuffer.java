/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class VertexDataBuffer extends PacketBuffer {
    static OpenGlTextureCombineMode field_l;
    static String field_n;
    static String[] field_o;
    static BufferedSocket field_m;
    static String[] menuActionLabels;

    final static void initializeStartupLogoResources(int param0, int param1, PcmStreamMixer param2, ResourceArchive param3) {
        try {
          BufferElementType.field_k = SectorCacheStore.getFrameRateLimit(113) * param0 / 1000;
          LoginCredentialsAndLogoAudio.loadPublisherLogoSound(20786, param3);
          AchievementDescriptionsAndLogoMeshes.loadStartupLogoMeshes(param3, true);
          SavedGameListAndBlendState.loadStartupFinalFrameSlices(param3, (byte) -88);
          FramePresentationException.initializeLogoRasterization(false);
          if (param1 <= 17) {
            field_l = (OpenGlTextureCombineMode) null;
          }
          OpenGlRendererShader.buildStartupLogoGlowSprite(540);
          SoftwareRendererThreadContext.field_c = 0 - BufferElementType.field_k;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "du.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static void initializePunctuationKeyMappings(int param0) {
        AchievementsAndPreviousLabels.field_d[61] = 27;
        AchievementsAndPreviousLabels.field_d[47] = 73;
        AchievementsAndPreviousLabels.field_d[192] = 28;
        AchievementsAndPreviousLabels.field_d[520] = 59;
        AchievementsAndPreviousLabels.field_d[222] = 58;
        AchievementsAndPreviousLabels.field_d[92] = 74;
        AchievementsAndPreviousLabels.field_d[91] = 42;
        AchievementsAndPreviousLabels.field_d[46] = 72;
        AchievementsAndPreviousLabels.field_d[59] = 57;
        AchievementsAndPreviousLabels.field_d[44] = 71;
        AchievementsAndPreviousLabels.field_d[93] = 43;
        AchievementsAndPreviousLabels.field_d[45] = 26;
        if (param0 >= -119) {
          menuActionLabels = (String[]) null;
        }
    }

    final void writeLittleEndianFloat(byte param0, float param1) {
        if (param0 == -90) {
          int var3 = jaclib.memory.Stream.floatToRawIntBits(param1);
          int fieldTemp$0 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$0] = (byte)var3;
          int fieldTemp$1 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$1] = (byte)(var3 >> 8);
          int fieldTemp$2 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$2] = (byte)(var3 >> 16);
          int fieldTemp$3 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$3] = (byte)(var3 >> 24);
          return;
        }
        VertexDataBuffer.initializePunctuationKeyMappings(67);
        int var3Lifetime1 = jaclib.memory.Stream.floatToRawIntBits(param1);
        int fieldTemp$4 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$4] = (byte)var3Lifetime1;
        int fieldTemp$5 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$5] = (byte)(var3Lifetime1 >> 8);
        int fieldTemp$6 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$6] = (byte)(var3Lifetime1 >> 16);
        int fieldTemp$7 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$7] = (byte)(var3Lifetime1 >> 24);
    }

    VertexDataBuffer(int param0) {
        super(param0);
    }

    public static void clearStaticReferences(int param0) {
        menuActionLabels = null;
        field_n = null;
        int var1 = -10 % ((8 - param0) / 50);
        field_m = null;
        field_l = null;
        field_o = null;
    }

    final void writeBigEndianFloat(byte param0, float param1) {
        int var3 = jaclib.memory.Stream.floatToRawIntBits(param1);
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(var3 >> 24);
        if (param0 >= 59) {
          int fieldTemp$1 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$1] = (byte)(var3 >> 16);
          int fieldTemp$2 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$2] = (byte)(var3 >> 8);
          int fieldTemp$3 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$3] = (byte)var3;
          return;
        }
        VertexDataBuffer.initializePunctuationKeyMappings(97);
        int fieldTemp$4 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$4] = (byte)(var3 >> 16);
        int fieldTemp$5 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$5] = (byte)(var3 >> 8);
        int fieldTemp$6 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$6] = (byte)var3;
    }

    static {
        field_o = new String[]{"Waiting for text", "Warte auf Text", "En attente du texte", "Aguardando textos", "Op tekst wachten", "Esperando a texto"};
        field_n = "Accept";
        field_l = new OpenGlTextureCombineMode();
    }
}
