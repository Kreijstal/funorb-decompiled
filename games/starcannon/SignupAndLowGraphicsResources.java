/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SignupAndLowGraphicsResources {
    static String field_c;
    static String field_d;
    static int field_a;
    static int field_b;

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_c = null;
        if (param0 != 82) {
          SignupAndLowGraphicsResources.clearStaticReferences(39);
        }
    }

    final static int getCommonUiLoadProgress(byte param0) {
        int var1;
        var1 = -49 % ((param0 + 82) / 43);
        if (2 > IntrusiveDeque.field_d) {
          return 0;
        }
        if (InstructionsAndAchievementResources.field_b == 0) {
          if (!PlayfieldEntity.field_y.ensureIndexLoaded((byte) 99)) {
            return 20;
          }
          if (!PlayfieldEntity.field_y.tryLoadGroupByName("commonui", -9883)) {
            return 40;
          }
          if (!Bzip2State.field_k.ensureIndexLoaded((byte) 89)) {
            return 50;
          }
          if (!Bzip2State.field_k.tryLoadGroupByName("commonui", -9883)) {
            return 60;
          }
          if (!SpriteAlignmentAndEntityQueue.field_b.ensureIndexLoaded((byte) 101)) {
            return 70;
          }
          if (!SpriteAlignmentAndEntityQueue.field_b.tryLoadAllGroups(29741)) {
            return 80;
          }
          return 100;
        }
        if (LastLoginAndArchiveState.field_b != null) {
          if (!LastLoginAndArchiveState.field_b.ensureIndexLoaded((byte) 100)) {
            return 14;
          }
          if (!LastLoginAndArchiveState.field_b.hasGroupName(-20955, "")) {
            return 29;
          }
          if (!LastLoginAndArchiveState.field_b.tryLoadGroupByName("", -9883)) {
            return 29;
          }
        }
        if (!PlayfieldEntity.field_y.ensureIndexLoaded((byte) 125)) {
          return 43;
        }
        if (!PlayfieldEntity.field_y.tryLoadGroupByName("commonui", -9883)) {
          return 57;
        }
        if (!Bzip2State.field_k.ensureIndexLoaded((byte) 89)) {
          return 71;
        }
        if (!Bzip2State.field_k.tryLoadGroupByName("commonui", -9883)) {
          return 80;
        }
        if (!SpriteAlignmentAndEntityQueue.field_b.ensureIndexLoaded((byte) 115)) {
          return 82;
        }
        if (!SpriteAlignmentAndEntityQueue.field_b.tryLoadAllGroups(29741)) {
          return 86;
        }
        return 100;
    }

    final static void closeGameSocket(byte param0) {
        if (null != StartupAndTriangleRenderingSupport.field_b) {
          StartupAndTriangleRenderingSupport.field_b.close((byte) -52);
          StartupAndTriangleRenderingSupport.field_b = null;
          if (param0 != 27) {
            SignupAndLowGraphicsResources.clearStaticReferences(72);
            return;
          }
          return;
        }
        if (param0 == 27) {
          return;
        }
        SignupAndLowGraphicsResources.clearStaticReferences(72);
    }

    static {
        field_c = "Creating a Jagex account is simple and free. Your account will remember your progress, highscores and achievements in every game. You can also use it to play some of our multiplayer games - and Jagex's other games!<br><br><col=2164A2>Please note - if you have a RuneScape account, you can click 'Go Back' and use your existing account to log in!</col>";
        field_d = "GFX - LOW";
        field_a = 0;
    }
}
