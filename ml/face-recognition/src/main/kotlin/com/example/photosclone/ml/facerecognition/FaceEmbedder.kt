package com.example.photosclone.ml.facerecognition

/**
 * Produces a fixed-length embedding vector for a detected, aligned face crop.
 *
 * Phase 3 wires a real TensorFlow Lite MobileFaceNet implementation (512-D output).
 * The model file (MobileFaceNet.tflite) is git-ignored; see module README for the
 * public source URL and the expected assets path.
 */
interface FaceEmbedder {
    /** Length of the embedding vector produced by [embed]. */
    val embeddingSize: Int

    /**
     * @param facePixels ARGB pixels of the aligned face crop.
     * @param width crop width in pixels.
     * @param height crop height in pixels.
     * @return L2-normalized embedding vector.
     */
    fun embed(facePixels: IntArray, width: Int, height: Int): FloatArray
}
