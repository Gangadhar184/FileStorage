package com.example.FileStorage.dto;


import com.example.FileStorage.model.FileMetaData;

/**
 * contorller recives http req -> service performs businesslogic -> service returns filemetadta
 * -> dto converts internal mode -> spring serializes dto into json -> client recives json res
 */

import java.time.Instant;
import java.util.List;

public final class ApiDtos {
    private ApiDtos(){}; //should never instantiated, prevents obje creation & inheritance

    public record UploadResponse(boolean success, String message, FileInfo file) {
        public static UploadResponse ok(FileInfo file) {
            return new UploadResponse(true, "file uploaded successfully", file);
        }
    }

    public record FileInfo(
            String id,
            String originalFileName,
            String contentType,
            String size,
            long sizeBytes,
            String downloadUrl,
            Instant uploadedAt
    ){
        public static FileInfo from(FileMetaData meta) {
            return new FileInfo(
                    meta.id(),
                    meta.originalFileName(),
                    meta.contentType(),
                    meta.formattedSize(),
                    meta.sizeBytes(),
                    meta.downloadUrl(),
                    meta.uploadedAt()
            );
        }

    }

    public record FileListResponse(
            int count,
            long totalSizeBytes,
            String totalSize,
            List<FileInfo> files
    ) {
        public static FileListResponse of(List<FileInfo> files) {
            long totalBytes = files.stream().mapToLong(FileInfo::sizeBytes).sum();
            String formatted = formateBytes(totalBytes);
            return new FileListResponse(files.size(), totalBytes, formatted, files);
        }

        private static String formateBytes(long bytes) {
            if (bytes < 1024) return bytes + " B";
            if (bytes < 1024 * 1024) return String.format("%.1f KB", bytes / 1024.0);
            return String.format("%.1f MB", bytes / (1024.0 * 1024));
        }
    }

    public record DeleteResponse(
            boolean success,
            String message,
            String deletedFileId
    ) {
        public static DeleteResponse ok(String id) {
            return new DeleteResponse(true, "File deleted successfully", id);
        }
    }

    public record ErrorResponse(
            boolean success,
            String error,
            String details,
            Instant timestamp
    ) {
        public static ErrorResponse of(String error, String details) {
            return new ErrorResponse(false, error, details, Instant.now());
        }
    }

    public record StorageStats(
            int totalFiles,
            long totalSizeBytes,
            String totalSize,
            String storagePath
    ){}

}
