# :ml:face-recognition

On-device face pipeline: ML Kit detection -> aligned crop -> TFLite MobileFaceNet
512-D embedding -> greedy cosine-similarity clustering -> Person mapping.

## Model asset (not committed)

The embedding model binary is git-ignored. Download a MobileFaceNet `.tflite`
(512-D output, 112x112 input) and place it at:

```
ml/face-recognition/src/main/assets/mobile_facenet.tflite
```

Sources:
- MobileFaceNet TF (Apache-2.0): https://github.com/sirius-ai/MobileFaceNet_TF
- Prebuilt Android mirrors: https://github.com/NaumanHSA/Android-Face-Recognition-MTCNN-FaceNet

The Gradle config sets `androidResources.noCompress += ["tflite","lite"]` so the
model is memory-mapped efficiently at runtime.
