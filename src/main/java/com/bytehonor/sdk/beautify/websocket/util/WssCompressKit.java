package com.bytehonor.sdk.beautify.websocket.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

import org.apache.commons.compress.compressors.deflate64.Deflate64CompressorInputStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author lijianqiang
 *
 */
public class WssCompressKit {

     private static final Logger LOG = LoggerFactory.getLogger(WssCompressKit.class);

    /**
     * 解压函数 Decompression function
     * 
     * api('org.apache.commons:commons-compress:1.28.0')
     * @param bytes
     * @return
     */
    public static String uncompress(final byte[] bytes) {
        Deflate64CompressorInputStream zin = null;
        try {
            final ByteArrayOutputStream out = new ByteArrayOutputStream();
            final ByteArrayInputStream in = new ByteArrayInputStream(bytes);
            zin = new Deflate64CompressorInputStream(in);
            final byte[] buffer = new byte[1024];
            int offset;
            while (-1 != (offset = zin.read(buffer))) {
                out.write(buffer, 0, offset);
            }
            return out.toString();
        } catch (final IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (zin != null) {
                    zin.close();
                }
            } catch (IOException e) {
                LOG.error("close", e);
            }
        }
    }
}
