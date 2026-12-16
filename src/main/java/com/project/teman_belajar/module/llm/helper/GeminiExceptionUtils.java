package com.project.teman_belajar.module.llm.helper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class GeminiExceptionUtils {

    /**
     * Helper method untuk mengidentifikasi error dari Gemini AI
     * dan mengembalikan RuntimeException dengan pesan yang ramah.
     */
    public static RuntimeException buildGeminiException(Exception e, String contextMessage) {
        String errorMessage = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
        Throwable cause = e.getCause();
        if (cause != null && cause.getMessage() != null) {
            errorMessage += " " + cause.getMessage().toLowerCase();
        }

        log.error("Error calling Gemini AI during [{}]: {}", contextMessage, e.getMessage(), e);

        if (errorMessage.contains("429") ||
                errorMessage.contains("quota") ||
                errorMessage.contains("resource_exhausted") ||
                errorMessage.contains("rate limit")) {

            return new RuntimeException("Kuota layanan AI telah habis atau batas permintaan terlampaui. Silakan coba beberapa saat lagi.");
        }

        // Default error
        return new RuntimeException("Gagal " + contextMessage + ". Layanan AI sedang sibuk atau terjadi kesalahan.");
    }

}
