/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SceneryObject extends WorldEntity {
    static String field_Q;
    static RgbSprite field_P;
    static int field_R;
    static float field_O;

    final static IndexedSprite loadNamedIndexedSprite(String param0, int param1, String param2, ResourceArchive param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        IndexedSprite stackIn_2_0 = null;
        IndexedSprite stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param3.getGroupIdByName((byte) -2, param0);
          if (param1 != 0) {
            stackIn_2_0 = (IndexedSprite) null;
            return stackIn_2_0;
          }
          var5 = param3.getFileIdByName(var4_int, param2, -1);
          stackIn_4_0 = ByteArrayPoolSupport.loadFirstIndexedSprite((byte) 119, param3, var4_int, var5);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("qm.BA(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_P = null;
        field_Q = null;
        int var1 = -80 % ((param0 - 55) / 38);
    }

    final static void initializeSharedWidgetResources(boolean param0) {
        GamePacketDiagnostics.field_e = MissionStatisticsAndMenuDefaults.getDefaultWidgetTheme(11);
        if (!param0) {
          ModalDialogUiState.field_e = new ModalDialogHost();
          RoutefindingAndMeshBuckets.openAccountLoginForm(true, true, param0);
          return;
        }
        SceneryObject.clearDeclaredStaticReferences(46);
        ModalDialogUiState.field_e = new ModalDialogHost();
        RoutefindingAndMeshBuckets.openAccountLoginForm(true, true, param0);
    }

    SceneryObject() {
    }

    SceneryObject(MissionMap param0, GridPoint param1, int param2, int param3, int param4, boolean param5) {
        RuntimeException var7 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.initializeEntity(param5, param4, 21963, param2, param3, param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_5_0 = var7;
          stackIn_5_1 = new StringBuilder().append("qm.<init>(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          stackIn_8_1 = ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static ResourceArchive openGameplayResourceArchive(int param0, int param1) {
        if (param0 == 1) {
          return WhirlpoolHasher.openCachedResourceArchive(false, true, param1, 1, false, 84);
        }
        field_P = (RgbSprite) null;
        return WhirlpoolHasher.openCachedResourceArchive(false, true, param1, 1, false, 84);
    }

    static {
        field_O = 0.0f;
        field_Q = "This entry doesn't match";
    }
}
