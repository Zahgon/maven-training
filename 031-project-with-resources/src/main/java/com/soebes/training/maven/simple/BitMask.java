package com.soebes.training.maven.simple;

import org.apache.log4j.Logger;

/**
 * XXX.
 *
 * @author Karl Heinz Marbaise
 */
public class BitMask {

    private static Logger LOGGER = Logger.getLogger(BitMask.class);

    private long bitMaskValue;

    public long getBitMaskValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitMask() {
        bitMaskValue = 0;
    }

    public BitMask(long currentValue) {
        this.bitMaskValue = currentValue;
    }

    public void setBit(int bit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void unsetBit(int bit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBitSet(int bit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
