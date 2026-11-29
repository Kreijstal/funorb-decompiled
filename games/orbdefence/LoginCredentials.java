/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LoginCredentials {
    abstract LoginCredentialKind getCredentialKind(int param0);

    abstract void writeCredentialPayload(PacketBuffer param0, int param1);
}
