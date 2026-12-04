/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PrivateChatRecipientState {
    static int[] field_a;

    final static boolean canUsePrivateChat(int param0) {
        if (param0 != -19229) {
          return false;
        }
        return ChatVisibilityState.isAvailableChatContact(MoveEvent.field_s, IntrusiveDeque.field_a, 12);
    }

    public static void releaseStatics(boolean param0) {
        if (param0) {
          return;
        }
        field_a = null;
    }

    static {
    }
}
