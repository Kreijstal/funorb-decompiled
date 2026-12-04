/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ScoreTallyStep {
    static String field_c;
    static String field_b;
    static int field_a;

    abstract ScoreTallyStep nextTallyStep(byte param0);

    public static void clearStaticReferences(int param0) {
        if (param0 != -31237) {
          return;
        }
        field_b = null;
        field_c = null;
    }

    abstract int getPlayerTallyItemCount(int param0, int param1);

    abstract void advanceTallyBoardCursor(boolean param0, AnimatedScoreTallyPhase param1, boolean param2);

    void applyRemainingTallyPoints(boolean param0, int param1, int param2, int param3) {
        if (!param0) {
          field_c = (String) null;
        }
    }

    void startTallyStep(byte param0, AnimatedScoreTallyPhase param1) {
        try {
          if (param0 != 19) {
            field_a = 19;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pb.L(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    void playQueuedTallySounds(byte param0) {
        int var2 = -66 % ((29 - param0) / 42);
    }

    abstract int getTallyStepDelay(byte param0, boolean param1);

    final static void initializeArchiveNetworkServices(int param0, PlatformTaskDispatcher param1, int param2, int param3, int param4, int param5, String param6, int param7, int param8) {
        try {
          StyledWidgetRenderer.field_v = param5;
          PlayerElectrocutionAnimation.field_g = param6;
          WallTile.field_x = param8;
          EarthTile.field_q = param2;
          WhirlpoolHasher.field_e = param7;
          TeleportTile.field_m = param0;
          MembershipOfferSupport.field_a = param1;
          CrazyCrystals.field_D = param3;
          if (param4 != 1843275042) {
            field_b = (String) null;
          }
          FieldValidationState.field_d = (ArchiveNetworkClient) ((Object) new SocketArchiveNetworkClient());
          LevelRestartAndClientServices.field_a = new DiskCacheWorker(param1);
          GrowableIntArray.field_d = new ArchiveSourceManager(FieldValidationState.field_d, LevelRestartAndClientServices.field_a);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pb.S(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ',' + param8 + ')');
        }
    }

    abstract void tallyPlayerItem(int param0, int param1, AnimatedScoreTallyPhase param2);

    final static int roundUpPowerOfTwo(int param0, byte param1) {
        param0--;
        param0 = param0 | param0 >>> 1;
        param0 = param0 | param0 >>> 2;
        param0 = param0 | param0 >>> 4;
        param0 = param0 | param0 >>> 8;
        if (param1 <= -41) {
          param0 = param0 | param0 >>> 16;
          return 1 + param0;
        }
        ScoreTallyStep.clearStaticReferences(73);
        param0 = param0 | param0 >>> 16;
        return 1 + param0;
    }

    static {
        field_c = "Passwords can only contain letters and numbers";
    }
}
