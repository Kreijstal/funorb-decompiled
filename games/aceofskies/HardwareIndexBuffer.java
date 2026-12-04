/*
 * Decompiled by CFR-JS 0.4.0.
 */
interface HardwareIndexBuffer extends HardwareBuffer {
    public abstract void ensureBufferCapacity(int param0, int param1);

    public abstract void releaseBuffer(int param0);

    public abstract jaclib.memory.Buffer lockIndexBuffer(boolean param0, int param1);

    public abstract boolean unlockIndexBuffer(byte param0);
}
