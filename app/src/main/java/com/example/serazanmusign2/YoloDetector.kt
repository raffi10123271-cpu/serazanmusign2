package com.example.app // <-- SESUAIKAN DENGAN PACKAGE ANDA

import android.content.Context
import android.graphics.*
import org.tensorflow.lite.Interpreter
import org.tensorflow.lite.support.image.ImageProcessor
import org.tensorflow.lite.support.image.TensorImage
import org.tensorflow.lite.support.image.ops.ResizeOp
import java.io.FileInputStream
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel
import kotlin.math.max
import kotlin.math.min

// Data class untuk menyimpan hasil deteksi
data class DetectionResult(
    val box: RectF,
    val confidence: Float,
    val classIndex: Int,
    val label: String
)

class YoloDetector(
    private val context: Context,
    private val modelFileName: String, // Misal: "model.tflite"
    private val labels: List<String>    // Daftar nama kelas dari Roboflow
) {
    private var interpreter: Interpreter? = null
    private val inputSize = 640 // Ukuran standar input YOLO

    init {
        val modelBuffer = loadModelFile(modelFileName)
        val options = Interpreter.Options().apply { setNumThreads(4) }
        interpreter = Interpreter(modelBuffer, options)
    }

    private fun loadModelFile(modelName: String): MappedByteBuffer {
        val fileDescriptor = context.assets.openFd(modelName)
        val inputStream = FileInputStream(fileDescriptor.fileDescriptor)
        val fileChannel = inputStream.channel
        return fileChannel.map(
            FileChannel.MapMode.READ_ONLY,
            fileDescriptor.startOffset,
            fileDescriptor.declaredLength
        )
    }

    fun detectAndDraw(inputBitmap: Bitmap, threshold: Float = 0.4f): Bitmap {
        // 1. Buat salinan Bitmap yang bisa digambari
        val mutableBitmap = inputBitmap.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(mutableBitmap)

        // 2. Preprocess Gambar
        val imageProcessor = ImageProcessor.Builder()
            .add(ResizeOp(inputSize, inputSize, ResizeOp.ResizeMethod.BILINEAR))
            .build()

        var tensorImage = TensorImage(org.tensorflow.lite.DataType.FLOAT32)
        tensorImage.load(mutableBitmap)
        tensorImage = imageProcessor.process(tensorImage)

        // 3. Output Buffer [1, 84, 8400]
        val numClasses = labels.size
        val outputBuffer = Array(1) { Array(4 + numClasses) { FloatArray(8400) } }

        interpreter?.run(tensorImage.buffer, outputBuffer)

        // 4. Parsing Hasil & Skala Ulang Bounding Box
        val results = mutableListOf<DetectionResult>()
        val output = outputBuffer[0]
        val scaleX = mutableBitmap.width.toFloat() / inputSize
        val scaleY = mutableBitmap.height.toFloat() / inputSize

        for (i in 0 until 8400) {
            // Cari skor akurasi tertinggi di antara kelas
            var maxScore = 0f
            var maxClassIndex = -1
            for (c in 0 until numClasses) {
                val score = output[4 + c][i]
                if (score > maxScore) {
                    maxScore = score
                    maxClassIndex = c
                }
            }

            // Filter berdasarkan nilai threshold (minimal akurasi)
            if (maxScore >= threshold && maxClassIndex != -1) {
                val cx = output[0][i] * scaleX
                val cy = output[1][i] * scaleY
                val w = output[2][i] * scaleX
                val h = output[3][i] * scaleY

                val left = max(0f, cx - w / 2)
                val top = max(0f, cy - h / 2)
                val right = min(mutableBitmap.width.toFloat(), cx + w / 2)
                val bottom = min(mutableBitmap.height.toFloat(), cy + h / 2)

                val labelName = labels.getOrElse(maxClassIndex) { "Class $maxClassIndex" }
                results.add(DetectionResult(RectF(left, top, right, bottom), maxScore, maxClassIndex, labelName))
            }
        }

        // 5. Gambar Kotak (Bounding Box) dan Teks Nama Objek ke Atas Gambar
        val boxPaint = Paint().apply {
            color = Color.RED
            style = Paint.Style.STROKE
            strokeWidth = 6f
        }

        val textPaint = Paint().apply {
            color = Color.WHITE
            textSize = 36f
            style = Paint.Style.FILL
        }

        val textBgPaint = Paint().apply {
            color = Color.RED
            style = Paint.Style.FILL
        }

        for (res in results) {
            canvas.drawRect(res.box, boxPaint)
            val text = "${res.label} ${(res.confidence * 100).toInt()}%"
            val textWidth = textPaint.measureText(text)

            canvas.drawRect(
                res.box.left,
                res.box.top - 40f,
                res.box.left + textWidth + 10f,
                res.box.top,
                textBgPaint
            )
            canvas.drawRect(res.box, boxPaint)
            canvas.drawText(text, res.box.left + 5f, res.box.top - 10f, textPaint)
        }

        return mutableBitmap
    }
}