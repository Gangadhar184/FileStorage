package com.example.FileStorage.model;

import java.time.Instant;

/**
 * Meta data describibg other data
 * after storing a file system needs to remember info about it
 *
 * a phyical file on disk is only raw bytes. ex;: 0101001010101...
 * THe OS doesnt know who uploaded it, whats it origin name, what size , what url should acces it
 *
 * FLOW:
 * user uploads file
 * service stores file on disk
 * service creates FILEMETADAT object
 * metadata returned to controller
 * DTO covnerts metadata into API responce
 *
 * IMP: file itself != metadata,
 *      File: raw bytes
 *      Metadata: structured description of file
 *
 * @param id
 * @param originalFileName
 * @param storedName
 * @param contentType
 * @param sizeBytes
 * @param downloadUrl
 * @param uploadedAt
 */

public record FileMetaData(
        String id,
        String originalFileName,
        String storedName,
        String contentType,
        long sizeBytes,
        String downloadUrl,
        Instant uploadedAt
) {


    /**
     * computer uses bytes, humans dont think in bytes , hard for humans to read quicky
     * wo convert into KB MB
     * 1024 = 1KB
     * 1024 * 1024 = 1MB
     * Why divide by 1024.0?
     *
     *         .0 forces floating point division.
     *
     *         Otherwise:
     *             integer division truncates decimals.
     * @return
     */
    public String formattedSize() {
        if (sizeBytes < 1024) return sizeBytes + " B";
        if (sizeBytes < 1024 * 1024) return String.format("%.1f KB", sizeBytes / 1024.0);
        return String.format("%.1f MB", sizeBytes / (1024.0 * 1024));
    }
}
